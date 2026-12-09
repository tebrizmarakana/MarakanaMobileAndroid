package az.marakana.mobile;

import android.app.*;
import android.content.*;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.FirebaseApp;
import android.os.Handler;
import android.os.Looper;
import org.json.JSONObject;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.util.UUID;
import java.util.concurrent.*;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

final class MarakanaPush {
    static final String PREFS="marakana_native_mobile", API="/wp-json/marakana-push/v1";
    static final String APPROVAL="/wp-json/marakana-branches/v1/admin-approvals";
    static final String CHANNEL_EVENT="marakana_operations_v190", CHANNEL_APPROVAL="marakana_approvals_v190";
    static final ExecutorService IO=Executors.newSingleThreadExecutor();
    private static volatile String lastRegistration="";
    private static volatile long lastRegistrationAt=0;
    private static volatile long lastTokenRequestAt=0;
    private static volatile int retryCount=0;
    private static final Handler RETRY=new Handler(Looper.getMainLooper());
    private static boolean enabledForAny(Context c){return allowed(c,"debt")||allowed(c,"rental")||allowed(c,"approval");}
    static void status(Context c,String text){prefs(c).edit().putString("push_registration_status",text).apply();}
    private static String firebaseError(Exception e){
        String m=e==null?"":String.valueOf(e.getMessage());
        for(String code:new String[]{"SERVICE_NOT_AVAILABLE","AUTHENTICATION_FAILED","FIS_AUTH_ERROR","API_KEY_SERVICE_BLOCKED","TOO_MANY_REGISTRATIONS","INTERNAL_SERVER_ERROR","INVALID_ARGUMENT","API_KEY_INVALID"})if(m.contains(code))return code;
        return e==null?"naməlum xəta":e.getClass().getSimpleName();
    }
    private static void retry(Context c){
        if(!enabledForAny(c)||retryCount>=2)return;
        int n=++retryCount;
        RETRY.postDelayed(()->{if(enabledForAny(c))requestToken(c,false);},n*15000L);
    }
    static void refresh(Context c){retryCount=0;requestToken(c.getApplicationContext(),true);}
    private static synchronized void requestToken(Context app,boolean force){
        if(!enabledForAny(app))return;
        long now=System.currentTimeMillis();
        if(!force && now-lastTokenRequestAt<10000)return;
        lastTokenRequestAt=now;
        if(force){lastRegistration="";lastRegistrationAt=0;}
        final String scope=prefs(app).getString("push_scope","");
        try {
            FirebaseApp fb=FirebaseApp.getInstance();
            if(!"marakana-mobile".equals(fb.getOptions().getProjectId())){status(app,"Firebase layihəsi uyğun deyil");return;}
            if(!"Aktiv".equals(prefs(app).getString("push_registration_status",""))||force)status(app,"Firebase tokeni alınır…");
            FirebaseMessaging.getInstance().getToken()
                .addOnSuccessListener(t->{if(enabledForAny(app)&&scope.equals(prefs(app).getString("push_scope",""))){if(t==null||t.isEmpty()){status(app,"Firebase boş token qaytardı");retry(app);}else register(app,t);}})
                .addOnFailureListener(e->{if(enabledForAny(app)&&scope.equals(prefs(app).getString("push_scope",""))){status(app,"Firebase: "+firebaseError(e));retry(app);}});
        }catch(Exception e){status(app,"Firebase başlanmadı: "+firebaseError(e));retry(app);}
    }
    static SharedPreferences prefs(Context c){return c.getSharedPreferences(PREFS,Context.MODE_PRIVATE);}
    static String master(Context c){
        try {
            SharedPreferences p=prefs(c);
            String enc=p.getString("remote_master_token_enc", ""), iv=p.getString("remote_master_token_iv", "");
            if(enc.isEmpty() || iv.isEmpty()) return "";
            KeyStore ks=KeyStore.getInstance("AndroidKeyStore"); ks.load(null);
            SecretKey key=((KeyStore.SecretKeyEntry)ks.getEntry("marakana_mobile_login_key",null)).getSecretKey();
            Cipher cipher=Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE,key,new GCMParameterSpec(128,Base64.decode(iv,Base64.NO_WRAP)));
            return new String(cipher.doFinal(Base64.decode(enc,Base64.NO_WRAP)),StandardCharsets.UTF_8).trim();
        } catch(Exception e){return "";}
    }
    static String hash(String value){try {byte[] b=MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8)); StringBuilder s=new StringBuilder(); for(byte x:b)s.append(String.format(java.util.Locale.ROOT,"%02x",x&255)); return s.toString();}catch(Exception e){return "";}}
    static boolean allowed(Context c,String kind){
        SharedPreferences p=prefs(c); String token=master(c);
        return p.getBoolean("push_enabled",false) && "online".equals(p.getString("connection_mode",""))
                && "admin".equals(p.getString("role","")) && token.startsWith("MFM-")
                && hash(token).equals(p.getString("push_scope","")) && p.getBoolean("push_"+kind,false);
    }
    static synchronized String device(Context c){SharedPreferences p=prefs(c);String id=p.getString("push_install_id","");if(id.isEmpty()){id=UUID.randomUUID().toString();p.edit().putString("push_install_id",id).commit();}return id;}
    static void enable(Context c,boolean debt,boolean rental,boolean approval){
        Context app=c.getApplicationContext();String token=master(app);if(!token.startsWith("MFM-"))return;
        prefs(app).edit().putBoolean("push_enabled",true).putString("push_scope",hash(token))
                .putBoolean("push_debt",debt).putBoolean("push_rental",rental).putBoolean("push_approval",approval).apply();
        channels(app);
        requestToken(app,false);
    }
    static void register(Context c,String fcm){
        Context app=c.getApplicationContext(); IO.execute(()->{
            try {
                boolean debt=allowed(app,"debt"),rental=allowed(app,"rental"),approval=allowed(app,"approval");
                if(!(debt||rental||approval) || fcm==null || fcm.isEmpty())return;
                String master=master(app);String key=hash(master+fcm+debt+rental+approval);
                if(key.equals(lastRegistration)&&System.currentTimeMillis()-lastRegistrationAt<60000)return;
                status(app,"Firebase tokeni hazırdır • Server qeydiyyatı…");
                JSONObject p=new JSONObject().put("device_id",device(app)).put("fcm_token",fcm)
                        .put("debt",debt).put("rental",rental).put("approval",approval);
                call(API+"/register",p,master);lastRegistration=key;lastRegistrationAt=System.currentTimeMillis();
                if(enabledForAny(app)&&master.equals(master(app))){retryCount=0;status(app,"Aktiv");}
            }catch(Exception e){if(enabledForAny(app)){String m=String.valueOf(e.getMessage());String detail=m.matches("HTTP [0-9]{3}")?m:e.getClass().getSimpleName();status(app,"Server qeydiyyatı: "+detail);retry(app);}}
        });
    }
    static void disable(Context c){
        Context app=c.getApplicationContext();SharedPreferences p=prefs(app);boolean was=p.getBoolean("push_enabled",false);String token=master(app);
        lastTokenRequestAt=0; retryCount=0; RETRY.removeCallbacksAndMessages(null);
        p.edit().putBoolean("push_enabled",false).remove("push_scope").remove("push_debt").remove("push_rental").remove("push_approval").remove("push_registration_status").apply();
        NotificationManager nm=app.getSystemService(NotificationManager.class);
        if(nm!=null)for(android.service.notification.StatusBarNotification n:nm.getActiveNotifications())if("marakana_push".equals(n.getTag()))nm.cancel(n.getTag(),n.getId());
        if(was && token.startsWith("MFM-"))IO.execute(()->{lastRegistration="";try{call(API+"/unregister",new JSONObject().put("device_id",device(app)),token);}catch(Exception ignored){}});
    }
    static JSONObject call(String path,JSONObject payload,String master)throws Exception{
        HttpURLConnection c=(HttpURLConnection)new URL("https://marakana.az"+path).openConnection();
        try{c.setInstanceFollowRedirects(false);c.setConnectTimeout(6000);c.setReadTimeout(9000);c.setRequestMethod(payload==null?"GET":"POST");c.setRequestProperty("Accept","application/json");c.setRequestProperty("Authorization","Bearer "+master);c.setRequestProperty("X-Marakana-Master-Token",master);c.setRequestProperty("X-Marakana-Branch-Token",master);c.setRequestProperty("Cache-Control","no-cache");if(payload!=null){c.setDoOutput(true);c.setRequestProperty("Content-Type","application/json");try(OutputStream os=c.getOutputStream()){os.write(payload.toString().getBytes(StandardCharsets.UTF_8));}}
            int code=c.getResponseCode();if(code<200||code>=300)throw new IOException("HTTP "+code);StringBuilder b=new StringBuilder();try(BufferedReader r=new BufferedReader(new InputStreamReader(c.getInputStream(),StandardCharsets.UTF_8))){String line;while((line=r.readLine())!=null)b.append(line);}JSONObject x=new JSONObject(b.toString());if(!x.optBoolean("ok",false))throw new IOException("Server cavabı qəbul edilmədi");return x;
        }finally{c.disconnect();}
    }
    static void channels(Context c){NotificationManager n=c.getSystemService(NotificationManager.class);if(n==null)return;n.createNotificationChannel(new NotificationChannel(CHANNEL_EVENT,"Borc Dəftəri və İcarə",NotificationManager.IMPORTANCE_HIGH));n.createNotificationChannel(new NotificationChannel(CHANNEL_APPROVAL,"Admin təsdiqi",NotificationManager.IMPORTANCE_HIGH));}
    static boolean mayNotify(Context c){return Build.VERSION.SDK_INT<33 || c.checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)==PackageManager.PERMISSION_GRANTED;}
}

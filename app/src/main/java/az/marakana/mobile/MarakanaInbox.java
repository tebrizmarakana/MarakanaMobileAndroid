package az.marakana.mobile;
import android.content.Context;
import android.app.KeyguardManager;
import org.json.JSONObject;
import java.util.concurrent.*;

final class MarakanaInbox {
    static final ExecutorService IO=Executors.newSingleThreadExecutor();
    static boolean authorized(Context c){
        KeyguardManager k=c.getSystemService(KeyguardManager.class);
        return (k==null||!k.isDeviceLocked())&&(MarakanaPush.allowed(c,"debt")||MarakanaPush.allowed(c,"rental")||MarakanaPush.allowed(c,"approval"));
    }
    static JSONObject request(Context c,String mode,String event)throws Exception{
        if(!authorized(c))throw new SecurityException("Admin səlahiyyəti tələb olunur");
        String master=MarakanaPush.master(c);
        JSONObject p=new JSONObject().put("device_id",MarakanaPush.device(c)).put("mode",mode);
        if(event!=null)p.put("event_id",event);
        JSONObject result=MarakanaPush.call(MarakanaPush.API+"/inbox",p,master);
        if(!authorized(c)||!master.equals(MarakanaPush.master(c)))throw new SecurityException("Sessiya dəyişdi");
        return result;
    }
    static void changed(Context c){MarakanaPush.prefs(c).edit().putLong("push_inbox_changed",System.currentTimeMillis()).apply();}
    static void readAsync(Context c,String event){
        if(event==null||!event.matches("[a-f0-9]{64}"))return;
        Context app=c.getApplicationContext();
        String scope=MarakanaPush.hash(MarakanaPush.master(app));
        IO.execute(()->{try{if(!scope.equals(MarakanaPush.hash(MarakanaPush.master(app))))return;request(app,"read",event);changed(app);}catch(Exception ignored){}});
    }
}

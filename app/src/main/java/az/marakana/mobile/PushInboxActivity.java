package az.marakana.mobile;

import android.app.*;
import android.os.*;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import org.json.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class PushInboxActivity extends Activity {
    private final int INK=Color.rgb(31,50,69), MUTED=Color.rgb(100,116,139), BLUE=Color.rgb(37,99,235);
    private LinearLayout list;private TextView status;private Button all,refresh;private String scope;private boolean busy=false;
    private final Handler handler=new Handler(Looper.getMainLooper());
    private final Runnable poll=new Runnable(){public void run(){if(!busy)load("list",null,null);handler.postDelayed(this,15000);}};
    private int dp(int v){return Math.round(v*getResources().getDisplayMetrics().density);}
    private TextView label(String value,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(value);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;}
    private GradientDrawable bg(int fill,int radius,int border){GradientDrawable d=new GradientDrawable();d.setColor(fill);d.setCornerRadius(dp(radius));d.setStroke(dp(1),border);return d;}
    private boolean allowed(){return MarakanaInbox.authorized(this)&&scope.equals(MarakanaPush.hash(MarakanaPush.master(this)));}
    @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);scope=MarakanaPush.hash(MarakanaPush.master(this));
        if(!allowed()){finish();return;}
        LinearLayout base=new LinearLayout(this);base.setOrientation(LinearLayout.VERTICAL);base.setBackgroundColor(Color.rgb(240,245,250));base.setPadding(dp(16),dp(16),dp(16),dp(12));
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(base,(v,insets)->{androidx.core.graphics.Insets bars=insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.systemBars());v.setPadding(dp(16),dp(12)+bars.top,dp(16),dp(12)+bars.bottom);return insets;});
        setContentView(base);
        LinearLayout header=new LinearLayout(this);header.setGravity(Gravity.CENTER_VERTICAL);base.addView(header);
        TextView back=label("‹",34,INK,true);back.setGravity(Gravity.CENTER);header.addView(back,new LinearLayout.LayoutParams(dp(40),dp(52)));back.setContentDescription("Geri");back.setOnClickListener(v->finish());
        TextView title=label("Bildirişlər",24,INK,true);header.addView(title,new LinearLayout.LayoutParams(0,dp(52),1));title.setGravity(Gravity.CENTER_VERTICAL);
        refresh=new Button(this);refresh.setText("↻");refresh.setContentDescription("Yenilə");header.addView(refresh,new LinearLayout.LayoutParams(dp(54),dp(50)));refresh.setOnClickListener(v->load("list",null,null));
        status=label("Bildirişlər yüklənir…",13,MUTED,false);base.addView(status);all=new Button(this);all.setText("Hamısını oxunmuş et");base.addView(all);all.setOnClickListener(v->load("read_all",null,null));
        ScrollView scroll=new ScrollView(this);base.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));list=new LinearLayout(this);list.setOrientation(LinearLayout.VERTICAL);scroll.addView(list);
        String event=getIntent().getStringExtra("event_id");load(event!=null&&event.matches("[a-f0-9]{64}")?"read":"list",event,null);
    }
    @Override public void onResume(){super.onResume();if(scope!=null&&!allowed()){finish();return;}handler.removeCallbacks(poll);handler.postDelayed(poll,15000);}
    @Override public void onPause(){handler.removeCallbacks(poll);super.onPause();}
    private void load(String mode,String event,String request){
        if(busy||!allowed())return;busy=true;all.setEnabled(false);refresh.setEnabled(false);
        MarakanaInbox.IO.execute(()->{try{JSONObject x=MarakanaInbox.request(this,mode,event);runOnUiThread(()->{if(isFinishing()||isDestroyed())return;busy=false;if(!allowed()){finish();return;}refresh.setEnabled(true);render(x);if(!"list".equals(mode))MarakanaInbox.changed(this);if(request!=null)startActivity(new Intent(this,PushApprovalActivity.class).putExtra("request_id",request));});}
            catch(Exception e){runOnUiThread(()->{if(isFinishing()||isDestroyed())return;busy=false;refresh.setEnabled(true);all.setEnabled(true);status.setText("Bildirişlər alınmadı • Yenidən yoxlayın");if(!allowed())finish();});}});
    }
    private String when(long seconds){if(seconds<=0)return "";SimpleDateFormat f=new SimpleDateFormat("dd.MM.yyyy • HH:mm",new Locale("az"));f.setTimeZone(TimeZone.getTimeZone("Asia/Baku"));return f.format(new Date(seconds*1000L));}
    private void render(JSONObject result){
        int unread=result.optInt("unread",0);status.setText(unread+" oxunmamış • Son 30 gün / 200 bildiriş");all.setEnabled(unread>0);list.removeAllViews();JSONArray items=result.optJSONArray("items");
        if(items==null||items.length()==0){TextView empty=label("Hələ bildiriş yoxdur.",15,MUTED,false);empty.setPadding(0,dp(24),0,0);list.addView(empty);return;}
        for(int i=0;i<items.length();i++){JSONObject x=items.optJSONObject(i);if(x==null)continue;String kind=x.optString("kind"),id=x.optString("event_id");boolean read=x.optBoolean("read");
            String section="debt".equals(kind)?"Borc Dəftəri V2":"rental".equals(kind)?"İcarə Paneli V2":"Admin təsdiqi";
            LinearLayout card=new LinearLayout(this);card.setOrientation(LinearLayout.VERTICAL);card.setPadding(dp(14),dp(12),dp(14),dp(12));card.setBackground(bg(read?Color.WHITE:Color.rgb(235,244,255),14,read?Color.rgb(216,227,238):Color.rgb(147,197,253)));
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=dp(9);list.addView(card,lp);
            LinearLayout top=new LinearLayout(this);top.setGravity(Gravity.CENTER_VERTICAL);card.addView(top);TextView title=label(section,14,BLUE,true);top.addView(title,new LinearLayout.LayoutParams(0,-2,1));if(!read){TextView dot=label("●",13,Color.rgb(220,38,38),true);top.addView(dot);}
            TextView time=label(when(x.optLong("created_at")),12,MUTED,false);time.setPadding(0,dp(5),0,dp(6));card.addView(time);card.addView(label(x.optString("body","Yeni əməliyyat"),15,INK,false));
            String req=x.optString("request_id");boolean canOpen="approval".equals(kind)&&req.matches("[a-f0-9]{48}")&&x.optLong("expires_at")>System.currentTimeMillis()/1000L;
            if(canOpen){TextView action=label("Sorğunu aç ›",14,BLUE,true);action.setPadding(0,dp(10),0,0);card.addView(action);}else if("approval".equals(kind)){card.addView(label("Sorğunun müddəti bitib",12,MUTED,false));}
            final String open=canOpen?req:null;card.setOnClickListener(v->{if(!allowed())return;if(open!=null||!read)load("read",id,open);});
        }
    }
}

package az.marakana.mobile;
import android.app.*;
import android.content.*;
import android.net.Uri;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Map;

public class MarakanaPushService extends FirebaseMessagingService {
    @Override public void onNewToken(String token){MarakanaPush.register(this,token);}
    @Override public void onMessageReceived(RemoteMessage msg){
        Map<String,String> d=msg.getData();String kind=d.get("kind"),event=d.get("event_id");
        if(kind==null || event==null || !event.matches("[a-f0-9]{64}") || !MarakanaPush.allowed(this,kind))return;
        if(!kind.equals("debt")&&!kind.equals("rental")&&!kind.equals("approval"))return;
        boolean approval=kind.equals("approval");String request=d.get("request_id");long expires=0;
        if(approval){try{expires=Long.parseLong(d.get("expires_at"));}catch(Exception e){return;}if(request==null||!request.matches("[a-f0-9]{48}")||expires<=System.currentTimeMillis()/1000L)return;}
        MarakanaInbox.changed(this);
        if(!MarakanaPush.mayNotify(this))return;
        MarakanaPush.channels(this);NotificationManager nm=getSystemService(NotificationManager.class);if(nm==null)return;
        Intent open=new Intent(this,approval?PushApprovalActivity.class:PushInboxActivity.class).setData(Uri.parse("marakana-push://event/"+event)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);
        open.putExtra("event_id",event);
        if(approval)open.putExtra("request_id",request);
        PendingIntent pi=PendingIntent.getActivity(this,0,open,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        String title=approval?"Admin təsdiqi tələb olunur":kind.equals("debt")?"Borc Dəftəri V2":"İcarə Paneli V2";
        String body=d.get("body");if(body==null||body.isEmpty())body="Yeni əməliyyat qeydə alındı.";
        Notification publicVersion=new Notification.Builder(this,approval?MarakanaPush.CHANNEL_APPROVAL:MarakanaPush.CHANNEL_EVENT).setSmallIcon(R.drawable.ic_push_bell).setContentTitle("Marakana").setContentText("Yeni bildiriş").build();
        Notification.Builder b=new Notification.Builder(this,approval?MarakanaPush.CHANNEL_APPROVAL:MarakanaPush.CHANNEL_EVENT).setSmallIcon(R.drawable.ic_push_bell).setContentTitle(title).setContentText(body).setStyle(new Notification.BigTextStyle().bigText(body)).setContentIntent(pi).setAutoCancel(true).setVisibility(Notification.VISIBILITY_PRIVATE).setPublicVersion(publicVersion).setOnlyAlertOnce(true);
        if(approval){b.setTimeoutAfter(Math.max(1000,expires*1000-System.currentTimeMillis()));b.addAction(new Notification.Action.Builder(null,"Sorğunu aç",pi).build());}
        nm.notify("marakana_push",event.hashCode(),b.build());
    }
}

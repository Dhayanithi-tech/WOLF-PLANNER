package com.wolfplanner.app;
import android.app.*;import android.content.*;import android.os.Build;
public class ReminderReceiver extends BroadcastReceiver {
 public void onReceive(Context c,Intent i){String kind=i.getStringExtra("kind");if(kind==null)kind="daily";String channel="wolf_reminders";
  if(Build.VERSION.SDK_INT>=26){NotificationManager nm=(NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE);nm.createNotificationChannel(new NotificationChannel(channel,"Wolf Planner reminders",NotificationManager.IMPORTANCE_HIGH));}
  String title="daily".equals(kind)?"🐺 WOLF PLANNER — Daily mission":"🐺 WOLF PLANNER — Weekly review";
  String msg="daily".equals(kind)?"Plan your day. One focused step at a time. / இன்றைய இலக்குகளைத் தொடங்கு.":ReportPoster.create(c)+" Open WOLF PLANNER to review next week. / அடுத்த வாரத்தைத் திட்டமிடு.";
  Notification n=new Notification.Builder(c,channel).setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle(title).setContentText(msg).setStyle(new Notification.BigTextStyle().bigText(msg)).setAutoCancel(true).build();((NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE)).notify("daily".equals(kind)?101:102,n);
  ReminderScheduler.rescheduleOne(c,kind);
 }
}

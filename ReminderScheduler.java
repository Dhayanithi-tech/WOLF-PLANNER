package com.wolfplanner.app;

import android.app.*;
import android.content.*;
import android.os.Build;
import java.util.Calendar;

public class ReminderScheduler {
    static final int DAILY=101, WEEKLY=102;
    static void schedule(Context c){
        if(Build.VERSION.SDK_INT>=31){ AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE); if(!am.canScheduleExactAlarms()) { scheduleInexact(c); return; } }
        scheduleExact(c,DAILY,6,0,"daily"); scheduleExact(c,WEEKLY,20,Calendar.SUNDAY,"weekly");
    }
    private static void scheduleInexact(Context c){ scheduleExact(c,DAILY,6,0,"daily"); scheduleExact(c,WEEKLY,20,Calendar.SUNDAY,"weekly"); }
    private static void scheduleExact(Context c,int id,int hour,int day,String kind){
        Calendar now=Calendar.getInstance(), next=Calendar.getInstance(); next.set(Calendar.SECOND,0);next.set(Calendar.MILLISECOND,0);next.set(Calendar.HOUR_OF_DAY,hour);next.set(Calendar.MINUTE,0);
        if(id==WEEKLY){next.set(Calendar.DAY_OF_WEEK,day);if(!next.after(now))next.add(Calendar.WEEK_OF_YEAR,1);}else if(!next.after(now))next.add(Calendar.DAY_OF_YEAR,1);
        Intent i=new Intent(c,ReminderReceiver.class);i.putExtra("kind",kind);PendingIntent pi=PendingIntent.getBroadcast(c,id,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);
        if(Build.VERSION.SDK_INT>=23){if(Build.VERSION.SDK_INT<31||am.canScheduleExactAlarms())am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,next.getTimeInMillis(),pi);else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,next.getTimeInMillis(),pi);}else am.setExact(AlarmManager.RTC_WAKEUP,next.getTimeInMillis(),pi);
    }
    static void rescheduleOne(Context c,String kind){ if("daily".equals(kind))scheduleExact(c,DAILY,6,0,kind);else scheduleExact(c,WEEKLY,20,Calendar.SUNDAY,kind); }
}

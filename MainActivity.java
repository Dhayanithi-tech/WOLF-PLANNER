package com.wolfplanner.app;

import android.app.*;import android.os.*;import android.content.*;import android.database.Cursor;import android.graphics.*;import android.provider.MediaStore;import android.view.*;import android.widget.*;import java.text.*;import java.util.*;

public class MainActivity extends Activity {
 private TaskStore store; private LinearLayout list; private TextView score,dateText; private ProgressBar progress;
 @Override public void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_main);getWindow().setStatusBarColor(Color.rgb(10,16,27));getWindow().setNavigationBarColor(Color.rgb(10,16,27));store=new TaskStore(this);list=findViewById(R.id.taskList);score=findViewById(R.id.score);dateText=findViewById(R.id.dateText);progress=findViewById(R.id.progress);
  dateText.setText(new SimpleDateFormat("EEEE, dd MMMM yyyy",Locale.getDefault()).format(new Date()).toUpperCase(Locale.getDefault()));
  findViewById(R.id.addButton).setOnClickListener(v->{EditText e=findViewById(R.id.newTask);String s=e.getText().toString().trim();if(!s.isEmpty()){store.add(s);e.setText("");render();}});
  findViewById(R.id.reportButton).setOnClickListener(v->createReport());
  requestNotifications(); ReminderScheduler.schedule(this); render();
 }
 @Override protected void onResume(){super.onResume();if(store!=null)ReminderScheduler.schedule(this);}
 private void requestNotifications(){if(Build.VERSION.SDK_INT>=33&&checkSelfPermission("android.permission.POST_NOTIFICATIONS")!=0)requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},9);if(Build.VERSION.SDK_INT>=31){try{AlarmManager am=(AlarmManager)getSystemService(ALARM_SERVICE);if(!am.canScheduleExactAlarms()){Intent x=new Intent(android.provider.Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);startActivity(x);}}catch(Exception ignored){}}}
 private void render(){list.removeAllViews();Cursor c=store.all();while(c.moveToNext()){long id=c.getLong(0);String title=c.getString(1);boolean done=c.getInt(2)==1;CheckBox cb=new CheckBox(this);cb.setText(title);cb.setTextColor(Color.rgb(232,239,249));cb.setTextSize(15);cb.setButtonTintList(android.content.res.ColorStateList.valueOf(Color.rgb(115,164,238)));cb.setPadding(10,10,10,10);cb.setChecked(done);cb.setOnCheckedChangeListener((button,checked)->{store.toggle(id,checked);render();});list.addView(cb,new LinearLayout.LayoutParams(-1,-2));}c.close();int total=store.total(),done=store.done(),pct=total==0?0:(done*100/total);score.setText(pct+"%  DAILY PROGRESS  •  "+done+" / "+total+" DONE");progress.setProgress(pct);}
 private void createReport(){String result=ReportPoster.create(this);new AlertDialog.Builder(this).setTitle("Weekly report created / வார அறிக்கை").setMessage(result).setPositiveButton("OK",null).show();}
}

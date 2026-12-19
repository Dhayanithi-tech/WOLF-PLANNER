package com.wolfplanner.app;

import android.content.*;
import android.database.*;
import android.database.sqlite.*;
import java.util.*;

public class TaskStore extends SQLiteOpenHelper {
    public TaskStore(Context c){ super(c,"wolfplanner.db",null,1); }
    public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE tasks(id INTEGER PRIMARY KEY AUTOINCREMENT,title TEXT NOT NULL,done INTEGER NOT NULL DEFAULT 0,created TEXT NOT NULL)");
        String d=new java.text.SimpleDateFormat("yyyy-MM-dd",Locale.US).format(new Date());
        String[] starter={"Review today's college subjects","Practise C++ / Java for 30 minutes","Revise one arrear topic","Walk or stretch for 15 minutes","Track spending and savings"};
        for(String t:starter){ContentValues v=new ContentValues();v.put("title",t);v.put("created",d);db.insert("tasks",null,v);}
    }
    public void onUpgrade(SQLiteDatabase db,int oldV,int newV){}
    public long add(String title){ ContentValues v=new ContentValues();v.put("title",title);v.put("created",new java.text.SimpleDateFormat("yyyy-MM-dd",Locale.US).format(new Date()));return getWritableDatabase().insert("tasks",null,v); }
    public void toggle(long id,boolean done){ ContentValues v=new ContentValues();v.put("done",done?1:0);getWritableDatabase().update("tasks",v,"id=?",new String[]{String.valueOf(id)}); }
    public Cursor all(){return getReadableDatabase().rawQuery("SELECT id,title,done FROM tasks ORDER BY done ASC,id DESC",null);}
    public int total(){Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM tasks",null);c.moveToFirst();int n=c.getInt(0);c.close();return n;}
    public int done(){Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM tasks WHERE done=1",null);c.moveToFirst();int n=c.getInt(0);c.close();return n;}
}

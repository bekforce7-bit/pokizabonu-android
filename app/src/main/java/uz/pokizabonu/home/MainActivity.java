package uz.baraka.home;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.*;
import org.json.*;

public class MainActivity extends Activity {
    private LinearLayout page, content;
    private android.content.SharedPreferences prefs;
    private int bg = Color.rgb(250,246,238), ink = Color.rgb(65,57,49), accent = Color.rgb(137,115,88);
    private String section = "Bosh sahifa";
    private final String[] sections = {"Bosh sahifa","Farzandlar","Vitaminlar","Emlashlar","Tikuvchilik","Budilniklar","Xaridlar","Budjet","Uy ishlari","Retseptlar","Kundalik","Dizayn"};
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("baraka", MODE_PRIVATE);
        applyTheme();
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0)
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 44);
        show();
    }
    private void applyTheme() {
        String t=prefs.getString("theme","Bej");
        if(t.equals("Pushti")){bg=Color.rgb(255,241,246);accent=Color.rgb(185,105,137);}
        else if(t.equals("Yashil")){bg=Color.rgb(239,247,239);accent=Color.rgb(78,127,91);}
        else if(t.equals("Qora")){bg=Color.rgb(37,39,43);ink=Color.WHITE;accent=Color.rgb(205,174,115);}
        else {bg=Color.rgb(250,246,238);ink=Color.rgb(65,57,49);accent=Color.rgb(137,115,88);}
    }
    private TextView text(String s,int size, boolean bold) {
        TextView v=new TextView(this); v.setText(s); v.setTextSize(size); v.setTextColor(ink);
        if(bold)v.setTypeface(null,1); v.setPadding(12,10,12,10); return v;
    }
    private Button button(String s, Runnable r) {
        Button b=new Button(this); b.setText(s); b.setTextColor(Color.WHITE); b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(accent));
        b.setOnClickListener(v->r.run()); return b;
    }
    private void show() {
        applyTheme();
        ScrollView scroll=new ScrollView(this);
        page=new LinearLayout(this); page.setOrientation(1); page.setPadding(16,18,16,24); page.setBackgroundColor(bg);
        scroll.addView(page); setContentView(scroll);
        page.addView(text("BARAKA  🏡",28,true));
        page.addView(text("Uy bekasi yordamchisi • Offline",14,false));
        HorizontalScrollView hsv=new HorizontalScrollView(this);
        LinearLayout nav=new LinearLayout(this); nav.setOrientation(0);
        for(String s:sections) nav.addView(button(s,()->{section=s;show();}));
        hsv.addView(nav); page.addView(hsv);
        page.addView(text(section,22,true));
        if(section.equals("Bosh sahifa")) {
            page.addView(text("Xonadoningiz, farzandlaringiz va buyurtmalaringizni bir joyda boshqaring.",16,false));
            for(String s:sections) if(!s.equals("Bosh sahifa")) page.addView(button("➜ "+s,()->{section=s;show();}));
            page.addView(text("Ma’lumotlar ushbu telefonda saqlanadi. Internet kerak emas.",13,false));
        } else if(section.equals("Farzandlar")) {
            addEntry("Farzand qo‘shish","Ismi | Tug‘ilgan sana | Izoh","children");
        } else if(section.equals("Vitaminlar")) {
            addEntry("Vitamin qayd etish","Farzand | Vitamin nomi | Doza | Sana/vaqt | Izoh","vitamins");
            addReminderButton("Vitamin uchun budilnik");
            list("vitamins");
        } else if(section.equals("Emlashlar")) {
            addEntry("Emlash qayd etish","Farzand | Emlash nomi | Qilingan sana | Keyingi sana | Izoh","vaccines");
            list("vaccines");
        } else if(section.equals("Tikuvchilik")) {
            addEntry("Yangi buyurtma","Mijoz | Telefon | Kiyim/buyurtma | O‘lchamlar | Soni | Bir dona narxi | Oldindan to‘lov | Boshlangan sana | Topshirish muddati | Izoh","orders");
            addReminderButton("Tikuv buyurtmasi uchun budilnik");
            list("orders");
        } else if(section.equals("Budilniklar")) {
            addReminderButton("Yangi umumiy eslatma");
            list("reminders");
        } else if(section.equals("Dizayn")) {
            for(String t:new String[]{"Bej","Pushti","Yashil","Qora"}) page.addView(button(t+" dizayn",()->{prefs.edit().putString("theme",t).apply();show();}));
        } else {
            String key=section.toLowerCase(Locale.ROOT).replace(" ","_");
            addEntry("Yangi yozuv","Nomi | Tafsilotlar | Sana | Narx/miqdor | Izoh",key);
            list(key);
        }
    }
    private void addEntry(String title,String hint,String key) {
        page.addView(button("+ "+title,()->entryDialog(title,hint,key)));
    }
    private void entryDialog(String title,String hint,String key) {
        LinearLayout box=new LinearLayout(this); box.setPadding(12,4,12,4); box.setOrientation(1);
        EditText input=new EditText(this); input.setHint(hint+" (har bir maydonni | bilan ajrating)"); input.setMinLines(3); input.setGravity(Gravity.TOP);
        box.addView(input);
        new AlertDialog.Builder(this).setTitle(title).setView(box).setNegativeButton("Bekor qilish",null)
            .setPositiveButton("Saqlash",(d,w)->{String val=input.getText().toString().trim(); if(!val.isEmpty()){save(key,val);show();}}).show();
    }
    private void save(String key,String value) {
        try {
            JSONArray a=new JSONArray(prefs.getString(key,"[]")); JSONObject o=new JSONObject();
            o.put("value",value); o.put("created",new SimpleDateFormat("dd.MM.yyyy HH:mm",Locale.getDefault()).format(new Date()));
            a.put(o); prefs.edit().putString(key,a.toString()).apply();
        } catch(Exception ignored){}
    }
    private void list(String key) {
        try {
            JSONArray a=new JSONArray(prefs.getString(key,"[]"));
            for(int i=a.length()-1;i>=0;i--){
                JSONObject o=a.getJSONObject(i);
                page.addView(text("• "+o.optString("value")+"\n"+o.optString("created"),15,false));
            }
            if(a.length()==0)page.addView(text("Hozircha yozuv yo‘q.",14,false));
        }catch(Exception e){page.addView(text("Yozuvlarni o‘qib bo‘lmadi.",14,false));}
    }
    private void addReminderButton(String label) { page.addView(button("⏰ "+label,()->reminderDialog(label))); }
    private void reminderDialog(String label) {
        EditText title=new EditText(this); title.setHint("Eslatma nomi");
        TimePicker time=new TimePicker(this); time.setIs24HourView(true);
        Calendar cal=Calendar.getInstance(); DatePicker date=new DatePicker(this); date.setMinDate(System.currentTimeMillis()-1000);
        LinearLayout box=new LinearLayout(this); box.setOrientation(1); box.addView(title); box.addView(date); box.addView(time);
        new AlertDialog.Builder(this).setTitle(label).setView(box).setNegativeButton("Bekor",null).setPositiveButton("Saqlash",(d,w)->{
            Calendar c=Calendar.getInstance(); c.set(date.getYear(),date.getMonth(),date.getDayOfMonth(),time.getHour(),time.getMinute(),0); c.set(Calendar.MILLISECOND,0);
            if(c.getTimeInMillis()<=System.currentTimeMillis()){Toast.makeText(this,"Kelajakdagi vaqtni tanlang",Toast.LENGTH_LONG).show();return;}
            schedule(c.getTimeInMillis(),title.getText().toString().trim().isEmpty()?label:title.getText().toString());
            save("reminders",label+" — "+title.getText().toString()+" — "+new SimpleDateFormat("dd.MM.yyyy HH:mm",Locale.getDefault()).format(c.getTime()));
            Toast.makeText(this,"Eslatma saqlandi",Toast.LENGTH_LONG).show(); show();
        }).show();
    }
    private void schedule(long at,String title) {
        AlarmManager am=(AlarmManager)getSystemService(ALARM_SERVICE);
        Intent i=new Intent(this,AlarmReceiver.class); i.putExtra("title",title);
        int id=(int)(at & 0x7fffffff);
        PendingIntent pi=PendingIntent.getBroadcast(this,id,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        if(Build.VERSION.SDK_INT>=31 && !am.canScheduleExactAlarms()){
            Intent settings=new Intent(android.provider.Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);
            try{startActivity(settings);}catch(Exception e){am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,pi);}
            Toast.makeText(this,"Aniq budilnik uchun Alarms & reminders ruxsatini yoqing, so‘ng eslatmani qayta yarating.",Toast.LENGTH_LONG).show();
            return;
        }
        if(Build.VERSION.SDK_INT>=23) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,pi);
        else am.setExact(AlarmManager.RTC_WAKEUP,at,pi);
    }
}

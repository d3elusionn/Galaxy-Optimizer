package cl.galaxyoptimizer;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Bundle;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.DocumentsContract;
import android.provider.Settings;
import android.view.View;
import android.widget.*;
import java.io.File;
import java.util.*;

public final class MainActivity extends Activity {
    private int BG, PANEL, INK, MUTED, ACCENT, BUTTON;
    private String profile="equilibrio", theme="oscuro";
    private void palette(){
        boolean light="claro".equals(theme);
        BG=light?0xfff1f5fb:0xff101726; PANEL=light?0xffffffff:0xff1d2a41;
        INK=light?0xff152238:0xffedf4ff; MUTED=light?0xff47566f:0xffb3c4dc;
        ACCENT=light?0xff174f9c:0xff8ab4ff; BUTTON=light?0xffdbe8ff:0xff263b60;
        getWindow().setStatusBarColor(BG);getWindow().setNavigationBarColor(BG);
        int flags=light?View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR:0;
        if(light&&Build.VERSION.SDK_INT>=26)flags|=View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
        getWindow().getDecorView().setSystemUiVisibility(flags);
    }
    private void save(){getPreferences(MODE_PRIVATE).edit().putString("profile",profile).putString("theme",theme).apply();}
    private ActivityManager.MemoryInfo memory(){ActivityManager am=(ActivityManager)getSystemService(ACTIVITY_SERVICE);ActivityManager.MemoryInfo m=new ActivityManager.MemoryInfo();am.getMemoryInfo(m);return m;}
    private String model(){
        String m=Build.MODEL.toUpperCase(Locale.ROOT);
        if(m.contains("J260")||m.contains("J2 CORE"))return "Galaxy J2 Core";
        if(m.contains("G532")||m.contains("J2 PRIME"))return "Galaxy J2 Prime";
        if(m.contains("A022")||m.endsWith("A02"))return "Galaxy A02";
        if(m.contains("A115")||m.endsWith("A11"))return "Galaxy A11";
        return Build.MANUFACTURER+" "+Build.MODEL;
    }
    private String advice(ActivityManager.MemoryInfo m,long free,long total){
        if(free<Math.max(500*MB,total/10))return "Prioridad: liberar almacenamiento sin borrar datos importantes.";
        if(m.lowMemory||m.totalMem<1600*MB)return "Prioridad: reducir aplicaciones pesadas y preferir versiones ligeras.";
        if("autonomia".equals(profile))return "Prioridad: brillo moderado y ahorro de batería cuando sea necesario.";
        if("rendimiento".equals(profile))return "Prioridad: animaciones más cortas y espacio de almacenamiento libre.";
        return "Prioridad: mantener espacio libre y revisar aplicaciones que no uses.";
    }
    private String profileName(){return "autonomia".equals(profile)?"Autonomía":"rendimiento".equals(profile)?"Rendimiento":"Equilibrio";}
    private void profiles(){
        base("profiles","Perfiles de optimización","Elige recomendaciones. No cambia CPU, RAM ni ajustes del sistema automáticamente.");
        String[] ids={"rendimiento","equilibrio","autonomia"};
        String[] names={"Rendimiento","Equilibrio","Autonomía"};
        String[] notes={"Menos animaciones y aplicaciones innecesarias; conserva espacio libre.","Mantenimiento seguro sin limitar notificaciones ni rendimiento.","Brillo moderado, revisión de consumo y acceso al ahorro de batería."};
        for(int i=0;i<ids.length;i++){final String id=ids[i];LinearLayout p=card();text(p,names[i]+(profile.equals(id)?" · Activo":""),19,INK,true);text(p,notes[i],14,MUTED,false);button(p,"Seleccionar",()->{profile=id;save();profiles();});}
        button(body,"Ver recomendaciones",()->guide());
    }
    private void preferences(){base("preferences","Personalización","La configuración se guarda solo en este dispositivo.");
        button(body,"Tema oscuro"+("oscuro".equals(theme)?" · Activo":""),()->{theme="oscuro";save();palette();preferences();});
        button(body,"Tema claro"+("claro".equals(theme)?" · Activo":""),()->{theme="claro";save();palette();preferences();});
        text(body,"Galaxy Optimizer v1.0 · Desarrollada con ChatGPT (GPT-6.2).",14,MUTED,false);
    }
    private LinearLayout body;
    private String screen="home";
    private volatile int generation=0;
    private Uri selectedTree;
    private static final int PICK_FOLDER=100;
    private static final long MB=1024L*1024;
    private int dp(float n){return Math.round(n*getResources().getDisplayMetrics().density);}
    @Override public void onCreate(Bundle b){super.onCreate(b);profile=getPreferences(MODE_PRIVATE).getString("profile","equilibrio");theme=getPreferences(MODE_PRIVATE).getString("theme","oscuro");palette();}
    @Override protected void onResume(){super.onResume();if("home".equals(screen))home();}
    @Override protected void onDestroy(){generation++;super.onDestroy();}
    @Override public void onBackPressed(){if(!"home".equals(screen))home();else super.onBackPressed();}
    private GradientDrawable bg(int color,int radius){GradientDrawable g=new GradientDrawable();g.setColor(color);g.setCornerRadius(dp(radius));return g;}
    private void base(String page,String title,String subtitle){
        generation++;screen=page; ScrollView scroll=new ScrollView(this);scroll.setFillViewport(true);scroll.setFitsSystemWindows(true);scroll.setBackgroundColor(BG);
        body=new LinearLayout(this);body.setOrientation(LinearLayout.VERTICAL);body.setPadding(dp(16),dp(18),dp(16),dp(24));scroll.addView(body);setContentView(scroll);
        if(!"home".equals(page))button(body,"‹  Inicio",()->home());
        text(body,title,27,INK,true);text(body,subtitle,14,MUTED,false);space(body,12);
    }
    private TextView text(LinearLayout target,String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setLineSpacing(dp(2),1f);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);target.addView(t,new LinearLayout.LayoutParams(-1,-2));return t;}
    private void space(LinearLayout p,int n){View v=new View(this);p.addView(v,new LinearLayout.LayoutParams(1,dp(n)));}
    private LinearLayout card(){LinearLayout p=new LinearLayout(this);p.setOrientation(LinearLayout.VERTICAL);p.setPadding(dp(14),dp(14),dp(14),dp(14));p.setBackground(bg(PANEL,14));body.addView(p,new LinearLayout.LayoutParams(-1,-2));space(body,10);return p;}
    private void button(LinearLayout target,String name,Runnable run){Button b=new Button(this);b.setText(name);b.setAllCaps(false);b.setTextSize(14);b.setTextColor(ACCENT);b.setGravity(android.view.Gravity.CENTER_VERTICAL|android.view.Gravity.START);b.setPadding(dp(14),dp(6),dp(12),dp(6));b.setBackground(bg(BUTTON,9));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=dp(7);b.setMinHeight(dp(48));target.addView(b,lp);b.setOnClickListener(v->run.run());}
    private void meter(String name,String detail,int percent,String note){LinearLayout p=card();text(p,name,16,INK,true);text(p,detail,23,ACCENT,true);ProgressBar bar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);bar.setMax(100);bar.setProgress(Math.max(0,Math.min(100,percent)));p.addView(bar,new LinearLayout.LayoutParams(-1,dp(12)));text(p,note,13,MUTED,false);}
    private String bytes(long x){if(x<0)return "Desconocido";if(x>=1024L*MB)return String.format(Locale.US,"%.2f GB",x/(1024.0*MB));if(x>=MB)return String.format(Locale.US,"%.0f MB",x/(double)MB);return String.format(Locale.US,"%.0f KB",x/1024.0);}
    private int pct(long a,long b){return b<=0?0:(int)Math.min(100,Math.max(0,Math.round(100.0*a/b)));}
    private void home(){
        base("home","Galaxy Optimizer","Diagnóstico adaptativo · Sin root");
        LinearLayout device=card();text(device,model(),21,INK,true);text(device,"Android "+Build.VERSION.RELEASE+" · API "+Build.VERSION.SDK_INT+" · "+Build.MODEL,13,MUTED,false);text(device,"Perfil: "+profileName(),14,ACCENT,true);button(device,"Cambiar perfil",()->profiles());
        ActivityManager am=(ActivityManager)getSystemService(ACTIVITY_SERVICE);ActivityManager.MemoryInfo mem=new ActivityManager.MemoryInfo();am.getMemoryInfo(mem);
        text(device,"RAM utilizable por Android: "+bytes(mem.totalMem),13,MUTED,false);
        meter("Memoria RAM",bytes(mem.availMem)+" disponibles",pct(mem.totalMem-mem.availMem,mem.totalMem),mem.lowMemory?"Android informa presión de memoria.":"Memoria utilizada incluye memoria que Android puede recuperar.");
        StatFs fs=new StatFs(Environment.getDataDirectory().getPath());long total=fs.getTotalBytes(),free=fs.getAvailableBytes();
        text(device,advice(mem,free,total),14,MUTED,false);
        meter("Almacenamiento",bytes(free)+" libres",pct(total-free,total),free<500*MB?"Espacio escaso. Revisa archivos grandes y aplicaciones.":"Total de la partición de datos: "+bytes(total));
        Intent battery=registerReceiver(null,new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        if(battery!=null){int level=battery.getIntExtra(BatteryManager.EXTRA_LEVEL,-1),scale=battery.getIntExtra(BatteryManager.EXTRA_SCALE,-1),temp=battery.getIntExtra(BatteryManager.EXTRA_TEMPERATURE,Integer.MIN_VALUE);String t=temp==Integer.MIN_VALUE?"Temperatura no disponible":String.format(Locale.US,"Temperatura de batería: %.1f °C",temp/10.0);if(level>=0&&scale>0)meter("Batería",pct(level,scale)+" %",pct(level,scale),t);}
        button(body,"Revisar y optimizar",()->guide());button(body,"Administrar aplicaciones",()->apps());button(body,"Buscar archivos grandes",()->pick());button(body,"Ajustes de batería",()->open(Settings.ACTION_BATTERY_SAVER_SETTINGS,Settings.ACTION_SETTINGS));button(body,"Actualizar diagnóstico",()->home());button(body,"Personalización",()->preferences());
        space(body,12);text(body,"No funciona en segundo plano ni modifica archivos sin confirmación.",12,MUTED,false);
    }
    private void guide(){base("guide","Optimización segura","Perfil "+profileName()+" · "+model()+". Cada cambio es opcional.");
        StatFs fs=new StatFs(Environment.getDataDirectory().getPath());LinearLayout summary=card();text(summary,advice(memory(),fs.getAvailableBytes(),fs.getTotalBytes()),17,ACCENT,true);if("autonomia".equals(profile))button(summary,"Abrir ahorro de batería",()->open(Settings.ACTION_BATTERY_SAVER_SETTINGS,Settings.ACTION_SETTINGS));if("rendimiento".equals(profile))button(summary,"Ajustar animaciones",()->open(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS,Settings.ACTION_DEVICE_INFO_SETTINGS));
        LinearLayout a=card();text(a,"1 · Liberar almacenamiento",19,INK,true);text(a,"Deja espacio libre eliminando archivos innecesarios. En las aplicaciones, elige Borrar caché, no Borrar datos si quieres conservar tu información.",14,MUTED,false);button(a,"Abrir administrador de almacenamiento",()->open("android.os.storage.action.MANAGE_STORAGE",Settings.ACTION_INTERNAL_STORAGE_SETTINGS));button(a,"Buscar archivos grandes",()->pick());
        LinearLayout b=card();text(b,"2 · Reducir carga de aplicaciones",19,INK,true);text(b,"Desinstala aplicaciones que no utilizas. En los ajustes de cada app, revisa las opciones de batería o desactivación si están disponibles. Evita cerrar todos los procesos repetidamente.",14,MUTED,false);button(b,"Ver aplicaciones instaladas",()->apps());
        LinearLayout c=card();text(c,"3 · Animaciones y pantalla",19,INK,true);text(c,"Para una interfaz más ágil, en Opciones de desarrollador cambia las tres escalas de animación a 0,5x o desactívalas. Si no aparecen, activa el menú tocando siete veces Número de compilación en Información de software. No cambies otros ajustes.",14,MUTED,false);button(c,"Opciones de desarrollador",()->open(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS,Settings.ACTION_DEVICE_INFO_SETTINGS));button(c,"Ajustes de pantalla",()->open(Settings.ACTION_DISPLAY_SETTINGS,Settings.ACTION_SETTINGS));
        LinearLayout d=card();text(d,"4 · Batería",19,INK,true);text(d,"Reduce brillo y limita la actividad innecesaria. El ahorro de batería puede reducir el rendimiento y retrasar notificaciones: úsalo cuando necesites autonomía.",14,MUTED,false);button(d,"Abrir ahorro de batería",()->open(Settings.ACTION_BATTERY_SAVER_SETTINGS,Settings.ACTION_SETTINGS));
    }
    private void open(String action,String fallback){try{startActivity(new Intent(action));}catch(Exception e){try{startActivity(new Intent(fallback));}catch(Exception x){toast("Este ajuste no está disponible en tu versión de Android.");}}}
    private void toast(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}
    private static final class AppRow{String name,pkg;long size;AppRow(String n,String p,long s){name=n;pkg=p;size=s;}}
    private void apps(){base("apps","Aplicaciones","Aplicaciones visibles, ordenadas por tamaño del APK. No incluye datos ni caché. Toca una para abrir sus ajustes.");text(body,"Cargando…",14,MUTED,false);final int gen=generation;
        new Thread(()->{List<AppRow> rows=new ArrayList<>();PackageManager pm=getPackageManager();try{for(ApplicationInfo app:pm.getInstalledApplications(0)){if((app.flags&ApplicationInfo.FLAG_SYSTEM)!=0&&(app.flags&ApplicationInfo.FLAG_UPDATED_SYSTEM_APP)==0)continue;if(app.packageName.equals(getPackageName()))continue;long s=app.sourceDir==null?0:new File(app.sourceDir).length();if(app.splitSourceDirs!=null)for(String path:app.splitSourceDirs)s+=new File(path).length();rows.add(new AppRow(app.loadLabel(pm).toString(),app.packageName,s));}Collections.sort(rows,(a,b)->Long.compare(b.size,a.size));}catch(Exception ignored){}
            runOnUiThread(()->{if(gen!=generation||isFinishing())return;body.removeViewAt(body.getChildCount()-1);text(body,rows.size()+" aplicaciones de usuario o actualizadas visibles",13,MUTED,false);for(AppRow app:rows){button(body,app.name+" · "+bytes(app.size),()->{try{startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,Uri.parse("package:"+app.pkg)));}catch(Exception e){toast("No se pudieron abrir los ajustes.");}});}});
        }).start();}
    private void pick(){try{startActivityForResult(new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_GRANT_WRITE_URI_PERMISSION),PICK_FOLDER);}catch(Exception e){toast("No se encontró el selector de carpetas de Android.");}}
    @Override protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);if(request==PICK_FOLDER&&result==RESULT_OK&&data!=null&&data.getData()!=null){selectedTree=data.getData();scan(selectedTree);}}
    private static final class Doc{String id,name;long size;int flags;Doc(String i,String n,long s,int f){id=i;name=n;size=s;flags=f;}}
    private void scan(Uri tree){base("files","Archivos grandes","Solo se revisa la carpeta que seleccionaste. No se elimina nada automáticamente.");text(body,"Analizando archivos de 5 MB o más…",14,MUTED,false);final int gen=generation;
        new Thread(()->{ArrayList<Doc> found=new ArrayList<>();ArrayDeque<String> pending=new ArrayDeque<>();HashSet<String> seen=new HashSet<>();int visited=0;boolean partial=false;try{pending.add(DocumentsContract.getTreeDocumentId(tree));while(!pending.isEmpty()&&visited<3000){if(gen!=generation)return;String parent=pending.removeFirst();if(!seen.add(parent))continue;Uri children=DocumentsContract.buildChildDocumentsUriUsingTree(tree,parent);String[] columns={DocumentsContract.Document.COLUMN_DOCUMENT_ID,DocumentsContract.Document.COLUMN_DISPLAY_NAME,DocumentsContract.Document.COLUMN_MIME_TYPE,DocumentsContract.Document.COLUMN_SIZE,DocumentsContract.Document.COLUMN_FLAGS};try(Cursor cursor=getContentResolver().query(children,columns,null,null,null)){if(cursor==null){partial=true;continue;}while(cursor.moveToNext()){if(gen!=generation)return;if(visited>=3000){partial=true;break;}visited++;String id=cursor.getString(0),name=cursor.getString(1),mime=cursor.getString(2);if(id==null)continue;if(DocumentsContract.Document.MIME_TYPE_DIR.equals(mime)){pending.addLast(id);continue;}long size=cursor.isNull(3)?-1:cursor.getLong(3);if(size>=5*MB)found.add(new Doc(id,name==null?"Archivo":name,size,cursor.getInt(4)));}}catch(Exception ex){partial=true;}}if(!pending.isEmpty())partial=true;}catch(Exception e){partial=true;}Collections.sort(found,(a,b)->Long.compare(b.size,a.size));final boolean incomplete=partial;final int count=visited;runOnUiThread(()->{if(gen!=generation||isFinishing())return;body.removeViewAt(body.getChildCount()-1);text(body,count+" elementos revisados · "+found.size()+" archivos grandes",14,INK,true);if(incomplete)text(body,"Revisión parcial: límite de 3000 elementos o acceso restringido.",13,MUTED,false);if(found.isEmpty())text(body,"No se encontraron archivos grandes accesibles.",14,MUTED,false);if(found.size()>100)text(body,"Se muestran los 100 archivos más grandes.",13,MUTED,false);for(int i=0;i<Math.min(100,found.size());i++){Doc doc=found.get(i);button(body,doc.name+" · "+bytes(doc.size),()->document(tree,doc));}button(body,"Elegir otra carpeta",()->pick());});}).start();}
    private void document(Uri tree,Doc doc){Uri uri=DocumentsContract.buildDocumentUriUsingTree(tree,doc.id);AlertDialog.Builder b=new AlertDialog.Builder(this).setTitle(doc.name).setMessage("Tamaño: "+bytes(doc.size)+"\nPuedes abrirlo para comprobar su contenido antes de eliminarlo.").setNegativeButton("Cancelar",null).setNeutralButton("Abrir",(d,w)->{try{String type=getContentResolver().getType(uri);Intent i=new Intent(Intent.ACTION_VIEW).setDataAndType(uri,type==null?"*/*":type).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);startActivity(i);}catch(Exception e){toast("No se pudo abrir el archivo.");}});if((doc.flags&DocumentsContract.Document.FLAG_SUPPORTS_DELETE)!=0)b.setPositiveButton("Eliminar…",(d,w)->new AlertDialog.Builder(this).setTitle("¿Eliminar definitivamente?").setMessage(doc.name+"\nLa eliminación puede ser irreversible.").setNegativeButton("Cancelar",null).setPositiveButton("Eliminar",(a,c)->{try{if(DocumentsContract.deleteDocument(getContentResolver(),uri)){toast("Archivo eliminado.");scan(tree);}else toast("No se pudo eliminar.");}catch(Exception e){toast("No hay permiso para eliminar el archivo.");}}).show());b.show();}
}

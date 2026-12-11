package com.example.gamingbooster;

import android.app.*;
import android.content.*;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.*;
import android.widget.*;
import com.example.gamingbooster.booster.BoostCoordinator;
import com.example.gamingbooster.data.GameProfileRepository;
import com.example.gamingbooster.data.GameProfileRepository.Profile;
import com.example.gamingbooster.system.BatteryMonitor;
import com.example.gamingbooster.system.MemoryMonitor;
import com.example.gamingbooster.system.ThermalMonitor;
import java.util.*;

public class MainActivity extends Activity {
    private LinearLayout content; private String page="home"; private boolean resumed;
    private final Handler handler=new Handler(Looper.getMainLooper());
    private final MemoryMonitor memory=new MemoryMonitor(); private final BatteryMonitor battery=new BatteryMonitor();
    private final ThermalMonitor thermal=new ThermalMonitor(); private GameProfileRepository profiles; private BoostCoordinator booster;
    private int blue,white,muted,cyan; private String graphics="Équilibré";
    private final Runnable refresh=new Runnable(){public void run(){if(!isFinishing()&&(page.equals("home")||page.equals("performance"))){render();handler.postDelayed(this,20000);}}};

    @Override public void onCreate(Bundle state){super.onCreate(state);graphics=getPreferences(0).getString("graphics","Équilibré");getWindow().setStatusBarColor(Color.rgb(11,16,32));getWindow().setNavigationBarColor(Color.rgb(11,16,32));setContentView(R.layout.activity_main);content=findViewById(R.id.content);profiles=new GameProfileRepository(this);booster=new BoostCoordinator();blue=getColor(R.color.blue);white=getColor(R.color.white);muted=getColor(R.color.muted);cyan=getColor(R.color.cyan);
        findViewById(R.id.nav_home).setOnClickListener(v->show("home"));findViewById(R.id.nav_performance).setOnClickListener(v->show("performance"));findViewById(R.id.nav_games).setOnClickListener(v->show("games"));findViewById(R.id.nav_settings).setOnClickListener(v->show("settings"));render(); }
    @Override protected void onResume(){super.onResume();resumed=true;handler.removeCallbacks(refresh);if(monitorsVisible())handler.postDelayed(refresh,20000);}
    @Override protected void onPause(){resumed=false;handler.removeCallbacks(refresh);super.onPause();}
    private boolean monitorsVisible(){return page.equals("home")||page.equals("performance");}
    private void show(String p){handler.removeCallbacks(refresh);page=p;render();if(resumed&&monitorsVisible())handler.postDelayed(refresh,20000);}
    private void render(){if(content==null)return;content.removeAllViews();switch(page){case"performance":performance();break;case"games":games();break;case"graphics":graphics();break;case"settings":settings();break;default:home();}updateNavigation();}
    private void updateNavigation(){int active=Color.rgb(79,140,255);((TextView)findViewById(R.id.nav_home)).setTextColor(page.equals("home")?active:muted);((TextView)findViewById(R.id.nav_performance)).setTextColor(page.equals("performance")?active:muted);((TextView)findViewById(R.id.nav_games)).setTextColor(page.equals("games")||page.equals("graphics")?active:muted);((TextView)findViewById(R.id.nav_settings)).setTextColor(page.equals("settings")?active:muted);}
    private TextView text(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);t.setGravity(Gravity.CENTER_VERTICAL);return t;}
    private void title(String kicker,String heading,String sub){TextView k=text(kicker.toUpperCase(Locale.ROOT),11,cyan,true);k.setLetterSpacing(.1f);add(k,0,0,0,10);TextView h=text(heading,30,white,true);add(h,0,0,0,5);add(text(sub,14,muted,false),0,0,0,22);}
    private void add(View v,int left,int top,int right,int bottom){LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(left,top,right,bottom);content.addView(v,lp);}
    private View card(String title,String value,String detail){View v=getLayoutInflater().inflate(R.layout.component_card,content,false);((TextView)v.findViewById(R.id.card_title)).setText(title);((TextView)v.findViewById(R.id.card_value)).setText(value);((TextView)v.findViewById(R.id.card_detail)).setText(detail);return v;}
    private void button(String label,Runnable action,boolean primary){TextView b=text(label,15,primary?white:cyan,true);b.setGravity(Gravity.CENTER);b.setMinHeight(52);b.setPadding(16,12,16,12);b.setBackgroundResource(primary?R.drawable.button_primary:R.drawable.button_secondary);b.setOnClickListener(v->action.run());add(b,0,0,0,12);}
    private void actionPair(String first,Runnable firstAction,String second,Runnable secondAction){LinearLayout row=new LinearLayout(this);row.setOrientation(LinearLayout.HORIZONTAL);row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(0,0,0,10);row.addView(actionTile(first,firstAction),new LinearLayout.LayoutParams(0,52,1));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,52,1);p.leftMargin=8;row.addView(actionTile(second,secondAction),p);content.addView(row);}
    private View actionTile(String label,Runnable action){TextView v=text(label,13,cyan,true);v.setGravity(Gravity.CENTER);v.setMinHeight(48);v.setPadding(8,8,8,8);v.setBackgroundResource(R.drawable.button_secondary);v.setOnClickListener(x->action.run());return v;}
    private void choiceRow(String[] choices,String selected,java.util.function.Consumer<String> onChoose){LinearLayout row=new LinearLayout(this);row.setOrientation(LinearLayout.HORIZONTAL);for(int i=0;i<choices.length;i++){String choice=choices[i];boolean active=choice.equals(selected);TextView v=text(choice,14,active?white:cyan,true);v.setGravity(Gravity.CENTER);v.setMinHeight(48);v.setBackgroundResource(active?R.drawable.button_primary:R.drawable.button_secondary);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,52,1);if(i>0)p.leftMargin=8;row.addView(v,p);v.setOnClickListener(x->onChoose.accept(choice));}add(row,0,0,0,18);}
    private void home(){title("Gaming Booster  /  ACCUEIL","Prêt pour la partie ?","Votre espace de préparation, pensé pour votre appareil.");
        View session=card("SESSION DE JEU","Ta prochaine session","Les contrôles restent transparents. Rien n’est changé sans ton action.");add(session,0,0,0,4);
        List<Profile> list=profiles.all();String game=list.isEmpty()?"Aucun jeu sélectionné":list.get(0).name;((TextView)session.findViewById(R.id.card_value)).setText(game);
        button("Préparer le jeu  →",this::prepare,true);
        LinearLayout row=new LinearLayout(this);row.setOrientation(LinearLayout.HORIZONTAL);
        BatteryMonitor.Battery b=battery.read(this);MemoryMonitor.Memory m=memory.read(this);
        row.addView(smallMetric("BATTERIE",b.percent<0?"Indisponible":b.percent+"%",b.charging?"En charge":"État actuel"),new LinearLayout.LayoutParams(0,-2,1));
        row.addView(smallMetric("MÉMOIRE",m.availableMb+" Mo","disponibles sur "+m.totalMb+" Mo"),new LinearLayout.LayoutParams(0,-2,1));add(row,0,0,0,12);
        String temp=b.hasTemperature?b.temperatureC+" °C":"Indisponible";add(card("TEMPÉRATURE BATTERIE",temp,b.hasTemperature?"Source : capteur batterie · pas le CPU":"Ce capteur n’est pas exposé par l’appareil"),0,0,0,12);
        actionPair("Mesures",()->show("performance"),"Mes jeux",()->show("games"));actionPair("Conseils graphiques",()->show("graphics"),"Réglages",()->show("settings"));
    }
    private View smallMetric(String label,String value,String detail){LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);box.setPadding(14,16,10,16);box.setBackgroundResource(R.drawable.card_background);TextView l=text(label,10,muted,true),v=text(value,20,white,true),d=text(detail,10,muted,false);box.addView(l);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=6;box.addView(v,p);p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=4;box.addView(d,p);LinearLayout.LayoutParams outer=new LinearLayout.LayoutParams(0,-2,1);outer.setMargins(0,0,8,0);box.setLayoutParams(outer);return box;}
    private void performance(){title("INDICATEURS","Performance","Valeurs lues sur l’appareil · actualisation toutes les 20 s.");MemoryMonitor.Memory m=memory.read(this);BatteryMonitor.Battery b=battery.read(this);
        add(card("MÉMOIRE SYSTÈME DISPONIBLE",m.availableMb+" Mo", "Sur "+m.totalMb+" Mo · source : ActivityManager"),0,0,0,12);
        add(card("TEMPÉRATURE BATTERIE",b.hasTemperature?b.temperatureC+" °C":"Non disponible sur cet appareil",b.hasTemperature?"Source : BatteryManager · ce n’est pas la température CPU":"BatteryManager ne fournit pas ce capteur"),0,0,0,12);
        add(card("ÉTAT THERMIQUE",thermal.read(this),android.os.Build.VERSION.SDK_INT>=29?"Source : PowerManager":"API thermique requiert Android 10 ou plus"),0,0,0,12);
        add(card("BATTERIE",b.percent<0?"Non disponible":b.percent+"%",b.charging?"En charge":"Niveau fourni par Android"),0,0,0,12);
        add(card("CPU & FPS","Non disponibles sur cet appareil","Android ne fournit pas de mesure globale fiable à cette application."),0,0,0,12);
    }
    private void games(){title("BIBLIOTHÈQUE","Mes jeux","Profils privés, enregistrés sur cet appareil.");button("＋  Ajouter un jeu",this::chooseGame,true);List<Profile> list=profiles.all();if(list.isEmpty()){add(card("COMMENCE ICI","Ajoute ton premier jeu","Choisis une application installée pour créer son profil."),0,0,0,12);}for(Profile p:list){View c=card(p.mode+"  ·  "+p.graphics,p.name,p.packageName);add(c,0,0,0,4);actionPair("▶  Lancer",()->launch(p),"Modifier",()->editProfile(p));}}
    private void editProfile(Profile p){String[] modes={"Performance","Équilibré","Économie"};new AlertDialog.Builder(this).setTitle("Mode pour "+p.name).setItems(modes,(d,which)->{String mode=modes[which];String[] choices={"Faible","Équilibré","Élevé","Fluidité maximale"};new AlertDialog.Builder(this).setTitle("Préférence graphique").setItems(choices,(dialog,index)->{profiles.update(new Profile(p.name,p.packageName,mode,choices[index]));render();}).setNegativeButton("Annuler",null).show();}).setNegativeButton("Annuler",null).show();}
    private void chooseGame(){Intent query=new Intent(Intent.ACTION_MAIN);query.addCategory(Intent.CATEGORY_LAUNCHER);List<ResolveInfo> found=getPackageManager().queryIntentActivities(query,0);List<ResolveInfo> usable=new ArrayList<>();List<String> names=new ArrayList<>();for(ResolveInfo r:found){if(!getPackageName().equals(r.activityInfo.packageName)){usable.add(r);names.add(r.loadLabel(getPackageManager()).toString());}}
        if(usable.isEmpty()){new AlertDialog.Builder(this).setTitle("Aucun jeu détecté").setMessage("Aucune application lançable n’est disponible.").setPositiveButton("OK",null).show();return;}
        new AlertDialog.Builder(this).setTitle("Choisir une application").setItems(names.toArray(new String[0]),(d,which)->{ResolveInfo r=usable.get(which);profiles.add(new Profile(r.loadLabel(getPackageManager()).toString(),r.activityInfo.packageName,"Équilibré"));render();}).setNegativeButton("Annuler",null).show();}
    private void launch(Profile p){Intent i=getPackageManager().getLaunchIntentForPackage(p.packageName);if(i==null){new AlertDialog.Builder(this).setMessage("Ce jeu n’est plus installé.").setPositiveButton("OK",null).show();return;}try{startActivity(i);}catch(Exception e){new AlertDialog.Builder(this).setMessage("Impossible d’ouvrir ce jeu.").setPositiveButton("OK",null).show();}}
    private void graphics(){title("GUIDE DE RÉGLAGE","Réglages du jeu","Choisis tes préférences, puis applique-les dans le menu du jeu.");add(card("QUALITÉ GRAPHIQUE",graphics,"Conseil enregistré sur cet appareil."),0,0,0,12);
        choiceRow(new String[]{"Faible","Équilibré","Élevé"},graphics,mode->{graphics=mode;getPreferences(0).edit().putString("graphics",mode).apply();render();});
        button("Fluidité maximale  ✦",()->{graphics="Faible";getPreferences(0).edit().putString("graphics","Faible").apply();new AlertDialog.Builder(this).setTitle("Profil Fluidité maximale").setMessage("Recommandation enregistrée : qualité, ombres, foule et effets au minimum ; choisissez une fréquence d’images stable dans le jeu. Gaming Booster ne peut pas imposer ces réglages.").setPositiveButton("Compris",(d,w)->render()).show();},true);
        String resolution=getPreferences(0).getString("game_resolution","360");add(card("RÉSOLUTION DANS LE JEU",resolution,"Choix indicatif · à sélectionner dans le jeu s’il le propose."),0,0,0,12);
        choiceRow(new String[]{"120","360","420"},resolution,value->{getPreferences(0).edit().putString("game_resolution",value).apply();render();});
        add(card("À SAVOIR","Réglage manuel","Cette sélection ne change pas la résolution du téléphone ni celle du jeu. Les options disponibles dépendent du jeu et de l’appareil."),0,0,0,12);
        add(card("FLUIDITÉ","Images stables","Baisse les ombres et effets dans le jeu, puis choisis la fréquence d’images la plus stable."),0,0,0,12);}
    private void settings(){title("APPAREIL","Réglages","Contrôle local et options Android utiles.");add(card("CONFIDENTIALITÉ","Tout reste sur l’appareil","Aucun compte, réseau, serveur, publicité ni télémétrie."),0,0,0,12);button("Autoriser l’accès Ne pas déranger",()->{try{startActivity(booster.notificationAccessIntent());}catch(Exception e){openSettings(new Intent(Settings.ACTION_SETTINGS));}},false);button("Réglages de batterie Android",()->openSettings(new Intent(Settings.ACTION_BATTERY_SAVER_SETTINGS)),false);button("Réglages des applications",()->openSettings(new Intent(Settings.ACTION_MANAGE_APPLICATIONS_SETTINGS)),false);button("Réglages d’affichage",()->openSettings(new Intent(Settings.ACTION_DISPLAY_SETTINGS)),false);button("Réglages son & notifications",()->openSettings(new Intent(Settings.ACTION_SOUND_SETTINGS)),false);add(card("EN ARRIÈRE-PLAN","Gaming Booster se met en pause","Ses actualisations s’arrêtent quand l’application est masquée. Android gère les autres applications ; leurs limites batterie se règlent dans les paramètres système."),0,8,0,12);add(card("VERSION","Gaming Booster 1.0","Android 8.0 minimum · Java · fonctionnement hors ligne"),0,0,0,12);}
    private void openSettings(Intent i){try{startActivity(i);}catch(Exception e){new AlertDialog.Builder(this).setMessage("Ce réglage n’est pas disponible sur cet appareil.").setPositiveButton("OK",null).show();}}
    private void prepare(){List<String> actions=booster.prepare(this);StringBuilder message=new StringBuilder();for(String a:actions)message.append("• ").append(a).append("\n\n");message.append("Ouvrir les réglages utiles maintenant ?");new AlertDialog.Builder(this).setTitle("Préparation de session").setMessage(message.toString()).setNegativeButton("Terminer",null).setPositiveButton("Réglages",(d,w)->show("settings")).show();}
}

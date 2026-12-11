package com.example.gamingbooster.data;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public final class GameProfileRepository {
    public static final class Profile { public final String name, packageName, mode, graphics;
        public Profile(String n,String p,String m){this(n,p,m,"Équilibré");}
        public Profile(String n,String p,String m,String g){name=n;packageName=p;mode=m;graphics=g;} }
    private final SharedPreferences prefs;
    public GameProfileRepository(Context c){prefs=c.getSharedPreferences("game_profiles",Context.MODE_PRIVATE);}
    public List<Profile> all(){List<Profile> out=new ArrayList<>();try{JSONArray a=new JSONArray(prefs.getString("items","[]"));for(int i=0;i<a.length();i++){JSONObject o=a.getJSONObject(i);out.add(new Profile(o.optString("name"),o.optString("package"),o.optString("mode","Équilibré"),o.optString("graphics","Équilibré")));}}catch(Exception ignored){}return out;}
    public void add(Profile p){List<Profile> list=all();for(Profile old:list)if(old.packageName.equals(p.packageName))return;list.add(p);save(list);}
    public void update(Profile profile){List<Profile> list=all();for(int i=0;i<list.size();i++)if(list.get(i).packageName.equals(profile.packageName)){list.set(i,profile);break;}save(list);}
    public void save(List<Profile> list){JSONArray a=new JSONArray();for(Profile p:list){JSONObject o=new JSONObject();try{o.put("name",p.name);o.put("package",p.packageName);o.put("mode",p.mode);o.put("graphics",p.graphics);a.put(o);}catch(Exception ignored){}}prefs.edit().putString("items",a.toString()).apply();}
}

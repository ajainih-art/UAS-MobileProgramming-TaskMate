package com.example.taskmate.session;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private SharedPreferences pref;

    private SharedPreferences.Editor editor;

    Context context;

    int PRIVATE_MODE=0;

    private static final String PREF_NAME="TaskMate";

    public static final String IS_LOGIN="isLogin";

    public static final String ID="id";

    public static final String NAMA="nama";

    public static final String EMAIL="email";

    public SessionManager(Context context){

        this.context=context;

        pref=context.getSharedPreferences(PREF_NAME,PRIVATE_MODE);

        editor=pref.edit();

    }

    public void createSession(String id,String nama,String email){

        editor.putBoolean(IS_LOGIN,true);

        editor.putString(ID,id);

        editor.putString(NAMA,nama);

        editor.putString(EMAIL,email);

        editor.commit();

    }

    public boolean isLogin(){

        return pref.getBoolean(IS_LOGIN,false);

    }

    public String getId(){

        return pref.getString(ID,null);

    }

    public String getNama(){

        return pref.getString(NAMA,null);

    }

    public String getEmail(){

        return pref.getString(EMAIL,null);

    }

    public void logout(){

        editor.clear();

        editor.commit();

    }

}
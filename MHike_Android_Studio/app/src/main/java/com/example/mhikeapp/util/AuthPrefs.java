package com.example.mhikeapp.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.security.MessageDigest;

public class AuthPrefs {
    private static final String FILE = "auth_prefs";
    private static final String K_NAME = "name";
    private static final String K_EMAIL = "email";
    private static final String K_PASS = "pass";
    private static final String K_LOGGED = "logged";

    private final SharedPreferences sp;
    public AuthPrefs(Context ctx){ sp = ctx.getSharedPreferences(FILE, Context.MODE_PRIVATE); }

    public static String sha256(String s){
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] b = md.digest(s.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for(byte x: b) sb.append(String.format("%02x", x));
            return sb.toString();
        } catch (Exception e){ return ""; }
    }

    public void register(String name, String email, String pass){
        sp.edit().putString(K_NAME, name).putString(K_EMAIL, email).putString(K_PASS, sha256(pass)).putBoolean(K_LOGGED, true).apply();
    }
    public boolean login(String email, String pass){
        String e = sp.getString(K_EMAIL, ""); String p = sp.getString(K_PASS, "");
        boolean ok = e.equals(email) && p.equals(sha256(pass));
        if (ok) sp.edit().putBoolean(K_LOGGED, true).apply();
        return ok;
    }
    public void logout(){ sp.edit().putBoolean(K_LOGGED, false).apply(); }
    public boolean isLogged(){ return sp.getBoolean(K_LOGGED, false); }
    public String getEmail(){ return sp.getString(K_EMAIL, ""); }
    public String getName(){ return sp.getString(K_NAME, ""); }
    public void setName(String name){ sp.edit().putString(K_NAME, name).apply(); }
}
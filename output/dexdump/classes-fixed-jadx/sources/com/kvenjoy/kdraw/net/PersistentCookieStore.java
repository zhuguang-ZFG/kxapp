package com.kvenjoy.kdraw.net;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import k4.j;
import k4.q;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PersistentCookieStore {
    private static final String COOKIE_PREFS = "Cookies_Prefs";
    private static final String LOG_TAG = "PersistentCookieStore";
    private final SharedPreferences cookiePrefs;
    private final Map<String, ConcurrentHashMap<String, j>> cookies = new HashMap();

    public PersistentCookieStore(Context context) {
        this.cookiePrefs = context.getSharedPreferences(COOKIE_PREFS, 0);
    }

    public String byteArrayToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b6 : bArr) {
            int i5 = b6 & 255;
            if (i5 < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i5));
        }
        return sb.toString().toUpperCase(Locale.US);
    }

    public j decodeCookie(String str) {
        String str2;
        try {
            return ((SerializableOkHttpCookies) new ObjectInputStream(new ByteArrayInputStream(hexStringToByteArray(str))).readObject()).getCookies();
        } catch (IOException e5) {
            e = e5;
            str2 = "IOException in decodeCookie";
            Log.d(LOG_TAG, str2, e);
            return null;
        } catch (ClassNotFoundException e6) {
            e = e6;
            str2 = "ClassNotFoundException in decodeCookie";
            Log.d(LOG_TAG, str2, e);
            return null;
        }
    }

    public String encodeCookie(SerializableOkHttpCookies serializableOkHttpCookies) {
        if (serializableOkHttpCookies == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream).writeObject(serializableOkHttpCookies);
            return byteArrayToHexString(byteArrayOutputStream.toByteArray());
        } catch (IOException e5) {
            Log.d(LOG_TAG, "IOException in encodeCookie", e5);
            return null;
        }
    }

    public List<j> getCookies() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.cookies.keySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(this.cookies.get(it.next()).values());
        }
        return arrayList;
    }

    public byte[] hexStringToByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i5 = 0; i5 < length; i5 += 2) {
            bArr[i5 / 2] = (byte) (Character.digit(str.charAt(i5 + 1), 16) + (Character.digit(str.charAt(i5), 16) << 4));
        }
        return bArr;
    }

    public void load() {
        j jVarDecodeCookie;
        for (Map.Entry<String, ?> entry : this.cookiePrefs.getAll().entrySet()) {
            for (String str : TextUtils.split((String) entry.getValue(), ",")) {
                String string = this.cookiePrefs.getString(str, null);
                if (string != null && (jVarDecodeCookie = decodeCookie(string)) != null) {
                    if (!this.cookies.containsKey(entry.getKey())) {
                        this.cookies.put(entry.getKey(), new ConcurrentHashMap<>());
                    }
                    this.cookies.get(entry.getKey()).put(str, jVarDecodeCookie);
                }
            }
        }
    }

    public boolean removeAll() {
        SharedPreferences.Editor editorEdit = this.cookiePrefs.edit();
        editorEdit.clear();
        editorEdit.apply();
        this.cookies.clear();
        return true;
    }

    public void save() {
        SharedPreferences.Editor editorEdit = this.cookiePrefs.edit();
        for (String str : this.cookies.keySet()) {
            Set<String> setKeySet = this.cookies.get(str).keySet();
            editorEdit.putString(str, TextUtils.join(",", setKeySet));
            for (String str2 : setKeySet) {
                editorEdit.putString(str2, encodeCookie(new SerializableOkHttpCookies(this.cookies.get(str).get(str2))));
            }
        }
        editorEdit.apply();
    }

    public List<j> get(q qVar) {
        ArrayList arrayList = new ArrayList();
        if (this.cookies.containsKey(qVar.f3672d)) {
            arrayList.addAll(this.cookies.get(qVar.f3672d).values());
        }
        return arrayList;
    }

    public String getCookieToken(j jVar) {
        return jVar.f3638a + "@" + jVar.f3641d;
    }

    public void add(q qVar, j jVar) {
        String cookieToken = getCookieToken(jVar);
        if (!jVar.f3644h) {
            boolean zContainsKey = this.cookies.containsKey(qVar.f3672d);
            String str = qVar.f3672d;
            if (!zContainsKey) {
                this.cookies.put(str, new ConcurrentHashMap<>());
            }
            this.cookies.get(str).put(cookieToken, jVar);
            return;
        }
        if (this.cookies.containsKey(qVar.f3672d)) {
            this.cookies.get(qVar.f3672d).remove(cookieToken);
        }
    }

    public boolean remove(q qVar, j jVar) {
        String cookieToken = getCookieToken(jVar);
        if (this.cookies.containsKey(qVar.f3672d)) {
            Map<String, ConcurrentHashMap<String, j>> map = this.cookies;
            String str = qVar.f3672d;
            if (map.get(str).containsKey(cookieToken)) {
                this.cookies.get(str).remove(cookieToken);
                SharedPreferences.Editor editorEdit = this.cookiePrefs.edit();
                if (this.cookiePrefs.contains(cookieToken)) {
                    editorEdit.remove(cookieToken);
                }
                editorEdit.putString(str, TextUtils.join(",", this.cookies.get(str).keySet()));
                editorEdit.apply();
                return true;
            }
            return false;
        }
        return false;
    }
}

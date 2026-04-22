package com.kvenjoy.kdraw.net;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.hoho.android.usbserial.driver.FtdiSerialDriver;
import com.kvenjoy.drawsoft.lib.data.LoginData;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import d4.b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import k4.a0;
import k4.d;
import k4.e;
import k4.j;
import k4.k;
import k4.q;
import k4.s;
import k4.u;
import k4.w;
import k4.x;
import k4.y;
import k4.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NetUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int ACT_AI_WRITER = 5;
    public static final int ACT_BITMAP_TO_SVG = 4;
    public static final int ACT_BUG_SUBMIT = 2;
    public static final int ACT_CREATE_GCODE = 1;
    public static final int BAD_REQUEST = 400;
    public static final String HOST = com.kvenjoy.drawsoft.lib.data.a.f2507a.getString("url", Constants.host);
    private static final s JSON = s.b("application/json; charset=utf-8");
    public static final String SAVE_FILE_NAME = "system.properties";
    private final PersistentCookieStore cookieStore;
    private final u httpClient;
    private final int[] key;
    private long offsetTime;
    private final Properties properties;
    private int requestId;
    private final Map<Integer, d> requestMap;
    private String uin;

    public interface DataCallback {
        void httpCallback(Object obj);
    }

    public interface JsonCallback {
        void httpCallback(JSONObject jSONObject);
    }

    public static String encodeUrl(String str) {
        int iLastIndexOf = str.lastIndexOf(47);
        try {
            return str.substring(0, iLastIndexOf) + "/" + URLEncoder.encode(str.substring(iLastIndexOf + 1), "UTF-8");
        } catch (UnsupportedEncodingException e5) {
            e5.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$asyncLogin$0(String str, JsonCallback jsonCallback, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("token")) {
            setServerTime(jSONObject.optLong("serverTime"));
            this.uin = str;
            updateToken(jSONObject.optString("token"));
        }
        jsonCallback.httpCallback(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCloudId$1(DataCallback dataCallback, Object obj) {
        String string;
        JSONObject jSONObject;
        if (obj != null) {
            try {
                jSONObject = new JSONObject((String) obj);
            } catch (JSONException e5) {
                e5.printStackTrace();
                dataCallback.httpCallback(e5.getMessage());
                jSONObject = null;
            }
            if (!jSONObject.has("error")) {
                Settings.getInst().cloudOssuid = jSONObject.optString("ossid");
                dataCallback.httpCallback(null);
                return;
            }
            string = jSONObject.optString("error");
        } else {
            string = KDrawApp.getContext().getString(R.string.check_network);
        }
        dataCallback.httpCallback(string);
    }

    private void removeToken() {
        this.properties.remove("token_" + this.uin);
        save();
    }

    public int asyncLogin(String str, String str2, String str3, JsonCallback jsonCallback) {
        String property = this.properties.getProperty("token_" + str, null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("uin", str);
            jSONObject.put("psw", str2);
            jSONObject.put("code", str3);
            jSONObject.put("act", "login");
            jSONObject.put("platform", "android");
            if (property != null) {
                jSONObject.put("token", property);
            }
        } catch (JSONException e5) {
            e5.printStackTrace();
        }
        return asyncPost("kvenjoyweb/cgi_bin", jSONObject, new a(this, str, jsonCallback, 0));
    }

    public void cancel(int i5) {
        d dVar;
        if (!this.requestMap.containsKey(Integer.valueOf(i5)) || (dVar = this.requestMap.get(Integer.valueOf(i5))) == null) {
            return;
        }
        dVar.cancel();
    }

    public String get(String str, Map<String, Object> map, DataCallback dataCallback) {
        return (String) get(str, map, false, true, dataCallback);
    }

    public void getCloudId(DataCallback dataCallback) {
        HashMap map = new HashMap();
        map.put("username", Settings.getInst().cloudUsername);
        map.put("password", Settings.getInst().cloudPassword);
        map.put("act", "1");
        map.put("client", "mobile");
        map.put("v", Integer.valueOf(Utils.getVersionCode(KDrawApp.getContext())));
        get("/kvenjoyweb/drawsoftdo", map, new s2.d(dataCallback));
    }

    public u getHttpClient() {
        return this.httpClient;
    }

    public long getServerTime() {
        if (this.offsetTime == 0) {
            this.offsetTime = ((LoginData) Storage.getStore(LoginData.class)).offsetTime;
        }
        return (System.currentTimeMillis() / 1000) + this.offsetTime;
    }

    public String getUin() {
        return this.uin;
    }

    public boolean isLogin() {
        return this.uin != null;
    }

    public void loadCookies() {
        this.cookieStore.load();
    }

    public int logout(JsonCallback jsonCallback) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("act", "logout");
        } catch (JSONException e5) {
            e5.printStackTrace();
        }
        return asyncPost("kvenjoyweb/cgi_bin", jSONObject, jsonCallback);
    }

    public void lostLogin() {
        this.uin = null;
    }

    public void saveCookies() {
        this.cookieStore.save();
    }

    public void setServerTime(long j5) {
        this.offsetTime = j5 - (System.currentTimeMillis() / 1000);
        if (((LoginData) Storage.getStore(LoginData.class)).offsetTime != this.offsetTime) {
            ((LoginData) Storage.getStore(LoginData.class)).offsetTime = this.offsetTime;
        }
    }

    public void updateToken(String str) {
        this.properties.setProperty("token_" + this.uin, str);
        save();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject decode(String str) {
        b bVar = new b();
        int[] iArr = new int[4];
        int[] iArr2 = new int[3];
        int i5 = 0;
        for (int i6 = 0; i6 < str.length(); i6 += 4) {
            for (int i7 = 0; i7 < 4; i7++) {
                int i8 = i6 + i7;
                if (i8 >= str.length()) {
                    break;
                }
                iArr[i7] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=".indexOf(str.charAt(i8));
            }
            int i9 = iArr[0] << 2;
            int i10 = iArr[1];
            iArr2[0] = i9 + ((i10 & 48) >> 4);
            int i11 = (i10 & 15) << 4;
            int i12 = iArr[2];
            iArr2[1] = i11 + ((i12 & 60) >> 2);
            iArr2[2] = ((i12 & 3) << 6) + iArr[3];
            int i13 = 0;
            while (i13 < 3) {
                int i14 = i13 + 1;
                if (iArr[i14] == 64) {
                    break;
                }
                bVar.h((byte) iArr2[i13]);
                i13 = i14;
            }
        }
        bVar.a();
        int[] iArr3 = new int[bVar.b()];
        while (bVar.b() - bVar.f2962a.m() > 0) {
            iArr3[i5] = bVar.f2962a.j();
            i5++;
        }
        try {
            b bVarDecrypt = EncryptHandler.decrypt(iArr3, this.key);
            int iB = bVarDecrypt.b();
            Charset charsetForName = Charset.forName("utf-8");
            int iK = bVarDecrypt.f2962a.k();
            ByteBuffer byteBufferA = bVarDecrypt.f2962a.a();
            byteBufferA.limit(byteBufferA.position() + iB);
            String string = charsetForName.decode(byteBufferA).toString();
            bVarDecrypt.f2962a.l(iK);
            try {
                return new JSONObject(string);
            } catch (JSONException e5) {
                e5.printStackTrace();
                return null;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object parseResponse(z zVar, boolean z5) throws IOException {
        if (!z5) {
            a0 a0Var = zVar.f3780h;
            if (a0Var == null) {
                return null;
            }
            String strString = a0Var.string();
            zVar.close();
            return strString;
        }
        b bVar = new b();
        InputStream inputStreamByteStream = zVar.f3780h.byteStream();
        byte[] bArr = new byte[128];
        while (true) {
            int i5 = inputStreamByteStream.read(bArr);
            if (i5 == -1) {
                bVar.c();
                zVar.close();
                return bVar.g();
            }
            bVar.i(i5, bArr);
        }
    }

    private void save() {
        try {
            this.properties.store(new FileOutputStream(new File(k2.b.f3558a.getSettingsDirectory(), SAVE_FILE_NAME)), GcodePreprocessorUtils.EMPTY);
        } catch (IOException e5) {
            e5.printStackTrace();
        }
    }

    public int asyncPost(String str, JSONObject jSONObject, final JsonCallback jsonCallback) {
        x.a aVar = new x.a();
        y yVarCreate = y.create(JSON, encode(jSONObject));
        aVar.d(HOST + "/" + str);
        aVar.b("POST", yVarCreate);
        x xVarA = aVar.a();
        u uVar = this.httpClient;
        uVar.getClass();
        w wVarD = w.d(uVar, xVarA, false);
        wVarD.a(new e() { // from class: com.kvenjoy.kdraw.net.NetUtils.2
            @Override // k4.e
            public void onFailure(d dVar, IOException iOException) {
                jsonCallback.httpCallback(null);
            }

            @Override // k4.e
            public void onResponse(d dVar, z zVar) {
                if (!zVar.b()) {
                    jsonCallback.httpCallback(null);
                } else {
                    jsonCallback.httpCallback(NetUtils.this.decode(zVar.f3780h.string()));
                    zVar.close();
                }
            }
        });
        int i5 = this.requestId + 1;
        this.requestId = i5;
        this.requestMap.put(Integer.valueOf(i5), wVarD);
        return i5;
    }

    public String encode(JSONObject jSONObject) {
        b bVar = new b();
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < 16; i5++) {
            String strValueOf = String.valueOf(Character.toChars(this.key[i5]));
            if (i5 < 8) {
                sb.append(strValueOf);
            } else {
                bVar.f2962a.q(Charset.forName("utf-8").encode(strValueOf));
            }
        }
        bVar.f2962a.q(Charset.forName("utf-8").encode(sb.toString()));
        byte[] bArrEncrypt = EncryptHandler.encrypt(c.a.o0(jSONObject.toString().getBytes(StandardCharsets.UTF_8)), this.key);
        bVar.i(bArrEncrypt.length, bArrEncrypt);
        bVar.a();
        int[] iArr = new int[bVar.b()];
        int iB = bVar.b();
        int iCeil = ((int) Math.ceil(iB / 3.0f)) * 4;
        int[] iArr2 = new int[iCeil];
        for (int i6 = 0; i6 < iB; i6++) {
            iArr[i6] = bVar.f2962a.j();
        }
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < iB; i9 += 3) {
            int i10 = iB - i9;
            if (i10 > 2) {
                int i11 = i8 + 0;
                iArr2[i7 + 0] = iArr[i11] >> 2;
                int i12 = i8 + 1;
                iArr2[i7 + 1] = ((iArr[i11] & 3) << 4) | ((iArr[i12] & 240) >> 4);
                int i13 = i8 + 2;
                iArr2[i7 + 2] = ((iArr[i12] & 15) << 2) | ((iArr[i13] & FtdiSerialDriver.FtdiSerialPort.FTDI_DEVICE_IN_REQTYPE) >> 6);
                iArr2[i7 + 3] = iArr[i13] & 63;
                i8 += 3;
            } else if (i10 == 2) {
                int i14 = i8 + 0;
                iArr2[i7 + 0] = iArr[i14] >>> 2;
                int i15 = i8 + 1;
                iArr2[i7 + 1] = ((iArr[i14] & 3) << 4) | ((iArr[i15] & 240) >> 4);
                iArr2[i7 + 2] = (iArr[i15] & 15) << 2;
                iArr2[i7 + 3] = 64;
                i8 += 2;
            } else {
                int i16 = i8 + 0;
                iArr2[i7 + 0] = iArr[i16] >> 2;
                iArr2[i7 + 1] = (iArr[i16] & 3) << 4;
                iArr2[i7 + 2] = 64;
                iArr2[i7 + 3] = 64;
                i8++;
            }
            i7 += 4;
        }
        String str = GcodePreprocessorUtils.EMPTY;
        for (int i17 = 0; i17 < iCeil; i17++) {
            str = String.valueOf(str) + "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=".charAt(iArr2[i17]);
        }
        return str;
    }

    public Object get(String str, Map<String, Object> map, final boolean z5, boolean z6, final DataCallback dataCallback) {
        if (z6) {
            str = androidx.activity.b.m(new StringBuilder(), HOST, str);
        }
        StringBuilder sb = new StringBuilder(str);
        if (map != null && map.keySet().size() > 0) {
            sb.append("?");
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                Object obj = map.get(next);
                sb.append(next);
                sb.append("=");
                sb.append(obj);
                if (it.hasNext()) {
                    sb.append("&");
                }
            }
        }
        x.a aVar = new x.a();
        aVar.d(sb.toString());
        aVar.b("GET", null);
        x xVarA = aVar.a();
        try {
            u uVar = this.httpClient;
            uVar.getClass();
            w wVarD = w.d(uVar, xVarA, false);
            if (dataCallback != null) {
                wVarD.a(new e() { // from class: com.kvenjoy.kdraw.net.NetUtils.3
                    @Override // k4.e
                    public void onFailure(d dVar, IOException iOException) {
                        dataCallback.httpCallback(null);
                    }

                    @Override // k4.e
                    public void onResponse(d dVar, z zVar) throws IOException {
                        DataCallback dataCallback2;
                        Object response;
                        if (zVar.b()) {
                            dataCallback2 = dataCallback;
                            response = NetUtils.this.parseResponse(zVar, z5);
                        } else {
                            dataCallback2 = dataCallback;
                            response = null;
                        }
                        dataCallback2.httpCallback(response);
                    }
                });
            } else {
                z zVarB = wVarD.b();
                if (zVarB.b()) {
                    return parseResponse(zVarB, z5);
                }
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        }
        return null;
    }

    public byte[] getVeryImage() {
        x.a aVar = new x.a();
        aVar.d(HOST + "/veriycode");
        aVar.b("GET", null);
        x xVarA = aVar.a();
        try {
            u uVar = this.httpClient;
            uVar.getClass();
            z zVarB = w.d(uVar, xVarA, false).b();
            if (zVarB.b()) {
                return zVarB.f3780h.bytes();
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        }
        return null;
    }

    public void loadToken() {
        try {
            this.properties.load(new FileInputStream(new File(k2.b.f3558a.getSettingsDirectory(), SAVE_FILE_NAME)));
        } catch (IOException unused) {
        }
    }

    public JSONObject post(String str, JSONObject jSONObject) {
        a0 a0Var;
        x.a aVar = new x.a();
        y yVarCreate = y.create(JSON, encode(jSONObject));
        aVar.d(HOST + "/" + str);
        aVar.b("POST", yVarCreate);
        x xVarA = aVar.a();
        try {
            u uVar = this.httpClient;
            uVar.getClass();
            z zVarB = w.d(uVar, xVarA, false).b();
            if (!zVarB.b() || (a0Var = zVarB.f3780h) == null) {
                return null;
            }
            return decode(a0Var.string());
        } catch (IOException e5) {
            e5.printStackTrace();
            return null;
        }
    }

    public void submitBug(String str, String str2, File file, Bitmap bitmap, final DataCallback dataCallback) {
        byte[] bArrB;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("act", 2);
        jSONObject.put("serverTime", getServerTime());
        jSONObject.put("versionName", "Android" + Utils.getVersionName(KDrawApp.getContext()));
        jSONObject.put("content", str);
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("email", str2);
        }
        byte[] byteArray = null;
        if (file != null) {
            FileInputStream fileInputStream = new FileInputStream(file);
            int i5 = a5.e.f79a;
            b5.a aVar = new b5.a();
            a5.e.b(fileInputStream, aVar);
            bArrB = aVar.b();
            jSONObject.put("ext", bArrB.length);
            jSONObject.put("ext_name", file.getName());
        } else {
            bArrB = null;
        }
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
            jSONObject.put("screenshot", byteArray.length);
        }
        b bVar = new b();
        bVar.m(encode(jSONObject));
        if (bArrB != null) {
            bVar.j(bArrB);
        }
        if (byteArray != null) {
            bVar.j(byteArray);
        }
        bVar.a();
        y yVarCreate = y.create(s.b(OSSConstants.DEFAULT_OBJECT_CONTENT_TYPE), bVar.g());
        x.a aVar2 = new x.a();
        aVar2.d(HOST + Constants.APP_URL);
        aVar2.b("POST", yVarCreate);
        x xVarA = aVar2.a();
        u uVar = this.httpClient;
        uVar.getClass();
        w.d(uVar, xVarA, false).a(new e() { // from class: com.kvenjoy.kdraw.net.NetUtils.4
            @Override // k4.e
            public void onFailure(d dVar, IOException iOException) {
                dataCallback.httpCallback(null);
            }

            @Override // k4.e
            public void onResponse(d dVar, z zVar) {
                dataCallback.httpCallback(Boolean.valueOf(zVar.b()));
            }
        });
    }

    public NetUtils(Context context) {
        String upperCase = UUID.randomUUID().toString().toUpperCase();
        b bVar = new b();
        bVar.f2962a.q(d4.a.f2961a.encode(upperCase));
        bVar.a();
        int[] iArr = new int[16];
        int i5 = 0;
        while (i5 < 16 && bVar.b() - bVar.f2962a.m() > 0) {
            iArr[i5] = bVar.f2962a.j();
            i5++;
        }
        while (i5 < 16) {
            iArr[i5] = ((int) Math.floor(Math.random() * 127.0d)) + 1;
            i5++;
        }
        this.key = iArr;
        this.requestMap = new HashMap();
        this.cookieStore = new PersistentCookieStore(context);
        u.b bVar2 = new u.b();
        bVar2.f3727i = new k() { // from class: com.kvenjoy.kdraw.net.NetUtils.1
            @Override // k4.k
            public List<j> loadForRequest(q qVar) {
                return NetUtils.this.cookieStore.get(qVar);
            }

            @Override // k4.k
            public void saveFromResponse(q qVar, List<j> list) {
                if (list.size() > 0) {
                    Iterator<j> it = list.iterator();
                    while (it.hasNext()) {
                        NetUtils.this.cookieStore.add(qVar, it.next());
                    }
                }
            }
        };
        bVar2.f3739w = l4.e.c(20L, TimeUnit.SECONDS);
        bVar2.f3740x = l4.e.c(2L, TimeUnit.MINUTES);
        this.httpClient = new u(bVar2);
        this.properties = new Properties();
        loadToken();
    }
}

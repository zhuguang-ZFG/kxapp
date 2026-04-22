package com.kvenjoy.kdraw.gcode;

import b2.i;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.kvenjoy.drawsoft.lib.CreaterParameters;
import com.kvenjoy.drawsoft.lib.PathParameters;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.gcode.GcodeCreaterDialog;
import com.kvenjoy.kdraw.machine.machines.Machine;
import com.kvenjoy.kdraw.net.NetUtils;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import k4.a0;
import k4.s;
import k4.u;
import k4.w;
import k4.x;
import k4.y;
import k4.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NetGcodeGenerator implements j2.a {
    private boolean cannabled;
    private CreaterParameters createrParameters;
    private final Machine machine;
    private String name;
    private OutputStream outputStream;
    private final List<j> paths;
    private j2.b progressListener;
    private int status;
    private byte[] buffer = new byte[128];
    private final s mediaType = s.b(OSSConstants.DEFAULT_OBJECT_CONTENT_TYPE);
    private PathParameters pathParameters = new PathParameters();

    public NetGcodeGenerator(Machine machine, List<j> list, boolean z5) {
        this.paths = list;
        this.machine = machine;
        this.createrParameters = machine.getMachineSettings().toParams();
        Settings inst = Settings.getInst();
        PathParameters pathParameters = this.pathParameters;
        pathParameters.nearDst = inst.nearDst;
        pathParameters.offsetX = inst.offsetX;
        pathParameters.offsetY = inst.offsetY;
        pathParameters.notAutoReturn = inst.notAutoReturn;
        pathParameters.optimizePaths = z5;
        pathParameters.startGcode = inst.startGcode;
        pathParameters.endGcode = inst.endGcode;
    }

    private void writeData(d4.b bVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        i iVar = new i();
        jSONObject.put("act", 1);
        jSONObject.put("serverTime", KDrawApp.getInst().getNetUtils().getServerTime());
        jSONObject.put("machineType", KDrawApp.getInst().getMachineConfig().type.name());
        jSONObject.put("pathParam", iVar.i(this.pathParameters));
        jSONObject.put("createrClazzName", this.machine.getCommandCreater());
        jSONObject.put("createrParamClazz", this.createrParameters.getClass().getName());
        jSONObject.put("createrParam", iVar.i(this.createrParameters));
        jSONObject.put("machine", this.machine.getName());
        o2.i iVarH = c.a.H(this.paths);
        jSONObject.put("pathsBoundsLeft", iVarH.f4110a);
        jSONObject.put("pathsBoundsRight", iVarH.f4112c);
        jSONObject.put("pathsBoundsTop", iVarH.f4111b);
        jSONObject.put("pathsBoundsBottom", iVarH.f4113d);
        bVar.m(KDrawApp.getInst().getNetUtils().encode(jSONObject));
    }

    public void cancel() {
        this.cannabled = true;
    }

    public void destroy() {
        this.cannabled = true;
        for (j jVar : this.paths) {
            jVar.f2537c = null;
            jVar.f2538d = null;
            jVar.f2540g = null;
        }
        this.paths.clear();
        this.pathParameters = null;
        this.createrParameters = null;
        this.progressListener = null;
        OutputStream outputStream = this.outputStream;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            this.outputStream = null;
        }
        this.buffer = null;
    }

    public void genernal() {
        this.status = 0;
        if (!KDrawApp.getInst().getNetUtils().isLogin()) {
            this.status = 2;
            return;
        }
        d4.b bVar = new d4.b();
        try {
            writeData(bVar);
            writePaths(bVar);
            bVar.a();
            u httpClient = KDrawApp.getInst().getNetUtils().getHttpClient();
            y yVarCreate = y.create(this.mediaType, bVar.g());
            x.a aVar = new x.a();
            aVar.d(NetUtils.HOST + Constants.APP_URL);
            aVar.b("POST", yVarCreate);
            x xVarA = aVar.a();
            try {
                httpClient.getClass();
                z zVarB = w.d(httpClient, xVarA, false).b();
                if (!zVarB.b()) {
                    if (zVarB.f3777d != 400) {
                        this.status = 1;
                        return;
                    } else {
                        KDrawApp.getInst().getNetUtils().lostLogin();
                        this.status = 2;
                        return;
                    }
                }
                a0 a0Var = zVarB.f3780h;
                if (a0Var == null) {
                    this.status = 1;
                    return;
                }
                InputStream inputStreamByteStream = a0Var.byteStream();
                int i5 = new DataInputStream(inputStreamByteStream).readInt();
                GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStreamByteStream);
                if (this.outputStream == null) {
                    this.outputStream = new ByteArrayOutputStream();
                }
                float f = 0.0f;
                while (true) {
                    int i6 = gZIPInputStream.read(this.buffer);
                    if (i6 == -1 || this.cannabled) {
                        break;
                    }
                    this.outputStream.write(this.buffer, 0, i6);
                    f += i6;
                    j2.b bVar2 = this.progressListener;
                    if (bVar2 != null) {
                        GcodeCreaterDialog.GeneratorTask.lambda$doInBackground$0(((b) bVar2).f2669a, Float.valueOf(f / i5));
                    }
                }
                OutputStream outputStream = this.outputStream;
                if (outputStream != null) {
                    outputStream.close();
                }
                gZIPInputStream.close();
            } catch (IOException unused) {
                this.status = 1;
            }
        } catch (IOException | JSONException unused2) {
            this.status = 1;
        }
    }

    @Override // j2.a
    public void genernal(OutputStream outputStream) {
        this.outputStream = outputStream;
        genernal();
    }

    public String getGcode() {
        OutputStream outputStream = this.outputStream;
        if (!(outputStream instanceof ByteArrayOutputStream)) {
            return null;
        }
        try {
            return ((ByteArrayOutputStream) outputStream).toString("utf-8");
        } catch (UnsupportedEncodingException e5) {
            e5.printStackTrace();
            return null;
        }
    }

    public String getName() {
        return this.name;
    }

    @Override // j2.a
    public int getStatus() {
        return this.status;
    }

    public void setName(String str) {
        this.name = str;
    }

    @Override // j2.a
    public void setProcessListener(j2.b bVar) {
        this.progressListener = bVar;
    }

    private void writePaths(d4.b bVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        for (j jVar : this.paths) {
            jVar.getClass();
            d4.b bVar2 = new d4.b();
            bVar2.l(jVar.f2535a);
            float[] fArr = new float[6];
            j.c cVarJ = jVar.j();
            int i5 = 0;
            while (!cVarJ.c()) {
                byte b6 = cVarJ.b(fArr);
                int i6 = 2;
                if (b6 != 0 && b6 != 1) {
                    i6 = b6 != 2 ? 0 : 6;
                }
                for (int i7 = 0; i7 < i6; i7++) {
                    bVar2.k(fArr[i7]);
                }
                i5 += i6;
                cVarJ.d();
            }
            while (jVar.f2535a - i5 > 0) {
                i5++;
                bVar2.k(0.0f);
            }
            bVar2.l(jVar.f2536b);
            bVar2.i(jVar.f2536b, jVar.f2538d);
            bVar2.a();
            gZIPOutputStream.write(bVar2.g());
        }
        gZIPOutputStream.close();
        byteArrayOutputStream.close();
        bVar.j(byteArrayOutputStream.toByteArray());
    }
}

package com.kvenjoy.kdraw.font;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Message;
import android.widget.BaseAdapter;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.net.NetUtils;
import com.kvenjoy.kdraw.w;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NetGcodeFont extends com.kvenjoy.drawsoft.lib.font.c {
    private BaseAdapter adapter;
    private Handler handler;
    private final int num;
    private Bitmap previewImage;
    private final int ver;

    public NetGcodeFont(JSONObject jSONObject) {
        this.name = jSONObject.optString("name");
        this.num = jSONObject.optInt("num");
        this.author = jSONObject.optString("author");
        this.desc = jSONObject.optString("desc");
        this.ver = jSONObject.optInt("version");
        this.fileName = jSONObject.optString("fileUrl");
        loadPreviewImage(jSONObject.optString("previewUrl"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initHandler$0(Message message) {
        BaseAdapter baseAdapter = this.adapter;
        if (baseAdapter == null) {
            return false;
        }
        baseAdapter.notifyDataSetChanged();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadPreviewImage$1(Object obj) {
        if (obj != null) {
            byte[] bArr = (byte[]) obj;
            this.previewImage = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            Handler handler = this.handler;
            if (handler != null) {
                handler.sendEmptyMessage(1);
            }
        }
    }

    private void loadPreviewImage(String str) {
        KDrawApp.getInst().getNetUtils().get(NetUtils.encodeUrl(str), null, true, false, new w(2, this));
    }

    @Override // com.kvenjoy.drawsoft.lib.font.c
    public void destroy() {
        super.destroy();
        Bitmap bitmap = this.previewImage;
        if (bitmap != null) {
            bitmap.recycle();
            this.previewImage = null;
        }
        this.adapter = null;
    }

    public Bitmap getPreviewImage() {
        return this.previewImage;
    }

    @Override // com.kvenjoy.drawsoft.lib.font.c
    public int getSize() {
        return this.num;
    }

    @Override // com.kvenjoy.drawsoft.lib.font.c
    public int getVersion() {
        return this.ver;
    }

    public void initHandler() {
        this.handler = new Handler(new Handler.Callback() { // from class: com.kvenjoy.kdraw.font.m
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f2661a.lambda$initHandler$0(message);
            }
        });
    }

    public void setNotifiyAdapter(BaseAdapter baseAdapter) {
        this.adapter = baseAdapter;
    }
}

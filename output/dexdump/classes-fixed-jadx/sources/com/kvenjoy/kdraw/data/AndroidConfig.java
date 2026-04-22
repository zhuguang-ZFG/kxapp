package com.kvenjoy.kdraw.data;

import android.content.Context;
import com.kvenjoy.drawsoft.lib.data.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class AndroidConfig implements a.InterfaceC0030a {
    private final Context context;

    public AndroidConfig(Context context) {
        this.context = context;
    }

    private int getResId(String str, String str2) {
        return this.context.getResources().getIdentifier(str, str2, this.context.getPackageName());
    }

    @Override // com.kvenjoy.drawsoft.lib.data.a.InterfaceC0030a
    public boolean getBoolean(String str, boolean z5) {
        int resId = getResId(str, "boolean");
        return resId == 0 ? z5 : this.context.getResources().getBoolean(resId);
    }

    @Override // com.kvenjoy.drawsoft.lib.data.a.InterfaceC0030a
    public float getFloat(String str, float f) {
        int resId = getResId(str, "string");
        if (resId == 0) {
            return f;
        }
        try {
            return Float.parseFloat(this.context.getResources().getString(resId));
        } catch (NumberFormatException unused) {
            return f;
        }
    }

    @Override // com.kvenjoy.drawsoft.lib.data.a.InterfaceC0030a
    public int getInteger(String str, int i5) {
        int resId = getResId(str, "int");
        return resId == 0 ? i5 : this.context.getResources().getInteger(resId);
    }

    @Override // com.kvenjoy.drawsoft.lib.data.a.InterfaceC0030a
    public String getString(String str, String str2) {
        int resId = getResId(str, "string");
        return resId == 0 ? str2 : this.context.getResources().getString(resId);
    }
}

package com.kvenjoy.kdraw.editor;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.kvenjoy.kdraw.Utils;
import java.io.FileInputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class LoadTask extends AsyncTask<StringBuffer, Float, Boolean> {
    private final Callback callback;
    private final com.kvenjoy.drawsoft.lib.font.c gcodeFont;
    private final Map<String, com.kvenjoy.drawsoft.lib.font.a> items = new LinkedHashMap();

    public interface Callback {
        void onLoaded(Map<String, com.kvenjoy.drawsoft.lib.font.a> map, boolean z5);
    }

    public LoadTask(com.kvenjoy.drawsoft.lib.font.c cVar, Callback callback) {
        this.gcodeFont = cVar;
        this.callback = callback;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Boolean bool) {
        this.callback.onLoaded(this.items, bool.booleanValue());
    }

    @Override // android.os.AsyncTask
    public Boolean doInBackground(StringBuffer[] stringBufferArr) {
        this.items.clear();
        try {
            this.gcodeFont.read(new FileInputStream(k2.b.f3558a.getFontFile(this.gcodeFont)));
            List<com.kvenjoy.drawsoft.lib.font.a> allItems = this.gcodeFont.getAllItems();
            int size = allItems.size();
            for (int i5 = 0; i5 < size; i5++) {
                com.kvenjoy.drawsoft.lib.font.a aVar = allItems.get(i5);
                this.items.put(aVar.f2508a, aVar);
            }
            StringBuffer defaultDir = Utils.getDefaultDir(this.gcodeFont);
            String customChars = this.gcodeFont.getCustomChars();
            if (!TextUtils.isEmpty(customChars)) {
                defaultDir.append(customChars);
            }
            boolean z5 = this.gcodeFont.type == com.kvenjoy.drawsoft.lib.font.b.en_default;
            StringBuilder sb = new StringBuilder();
            int length = defaultDir.length();
            for (int i6 = 0; i6 < length; i6++) {
                char cCharAt = defaultDir.charAt(i6);
                if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t' && cCharAt != '\f') {
                    if (z5) {
                        if (!com.kvenjoy.drawsoft.lib.font.c.isWordSpliter(cCharAt)) {
                            sb.append(cCharAt);
                        }
                        if (com.kvenjoy.drawsoft.lib.font.c.isWordSpliter(cCharAt) || i6 == length - 1) {
                            if (sb.length() != 0 && !this.items.containsKey(sb.toString())) {
                                com.kvenjoy.drawsoft.lib.font.a aVar2 = new com.kvenjoy.drawsoft.lib.font.a(sb.toString(), 9);
                                this.items.put(aVar2.f2508a, aVar2);
                            } else if (cCharAt != ' ' && !this.items.containsKey(String.valueOf(cCharAt))) {
                                com.kvenjoy.drawsoft.lib.font.a aVar3 = new com.kvenjoy.drawsoft.lib.font.a(cCharAt);
                                this.items.put(aVar3.f2508a, aVar3);
                            }
                            sb = new StringBuilder();
                        }
                    } else if (cCharAt != ' ') {
                        String strValueOf = String.valueOf(cCharAt);
                        if (!this.items.containsKey(strValueOf)) {
                            this.items.put(strValueOf, new com.kvenjoy.drawsoft.lib.font.a(strValueOf, 9));
                        }
                    }
                }
            }
            return Boolean.TRUE;
        } catch (Exception e5) {
            e5.printStackTrace();
            return Boolean.FALSE;
        }
    }
}

package com.kvenjoy.kdraw.svg.text;

import android.graphics.Bitmap;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.NativeLib;
import com.kvenjoy.kdraw.svg.SVG;
import java.util.List;
import o2.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class BorderTextCreater extends ImageTextCreater {
    @Override // com.kvenjoy.kdraw.svg.text.TextCreater
    public List<j> createSpan(String str, b bVar, float f, String str2, SVG.Style.TextAnchor textAnchor) {
        Bitmap image = toImage(str, f, str2, 0);
        if (image == null) {
            return null;
        }
        List<j> listTraceImageToPaths = NativeLib.traceImageToPaths(image, 2, 0.2f, null);
        float f5 = this.scale;
        if (f5 != 1.0f) {
            c.a.k0(listTraceImageToPaths, 1.0f / f5, 1.0f / f5);
        }
        c.a.j(listTraceImageToPaths, bVar);
        applyAnchor(listTraceImageToPaths, textAnchor);
        return listTraceImageToPaths;
    }
}

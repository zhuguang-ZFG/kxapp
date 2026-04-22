package com.kvenjoy.kdraw.svg.text;

import com.kvenjoy.kdraw.svg.SVG;
import java.util.List;
import o2.b;
import o2.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class a {
    public static void b(TextCreater textCreater) {
    }

    public static void c(TextCreater textCreater, String str, float f, b bVar) {
    }

    public static void a(TextCreater textCreater, List list, SVG.Style.TextAnchor textAnchor) {
        float f;
        SVG.Style.TextAnchor textAnchor2 = SVG.Style.TextAnchor.Start;
        if (textAnchor == textAnchor2 || textAnchor == SVG.Style.TextAnchor.Middle) {
            i iVarH = c.a.H(list);
            if (textAnchor == textAnchor2) {
                f = -(iVarH.f4112c - iVarH.f4110a);
            } else if (textAnchor != SVG.Style.TextAnchor.Middle) {
                return;
            } else {
                f = (-(iVarH.f4112c - iVarH.f4110a)) / 2.0f;
            }
            c.a.q0(list, f, 0.0f);
        }
    }
}

package androidx.activity;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.HomeActivity;
import java.util.HashMap;
import k4.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class b implements androidx.activity.result.b, j.b, k4.b, m {
    public static int[] _values() {
        return p.f.e(11);
    }

    public static final void b(int i5, View view) {
        int i6;
        if (i5 == 0) {
            throw null;
        }
        int i7 = i5 - 1;
        if (i7 == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (w.G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (i7 == 1) {
            if (w.G(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            i6 = 0;
        } else if (i7 == 2) {
            if (w.G(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            i6 = 8;
        } else {
            if (i7 != 3) {
                return;
            }
            if (w.G(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
            }
            i6 = 4;
        }
        view.setVisibility(i6);
    }

    public static int d(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return c(view.getVisibility());
    }

    public static /* synthetic */ int e(int i5) {
        if (i5 == 1) {
            return 0;
        }
        if (i5 == 2) {
            return 33;
        }
        if (i5 == 3) {
            return 322;
        }
        if (i5 == 4) {
            return 197;
        }
        if (i5 == 5) {
            return 550;
        }
        if (i5 == 6) {
            return 1607;
        }
        if (i5 == 7) {
            return 1736;
        }
        throw null;
    }

    public static /* synthetic */ int f(int i5) {
        if (i5 == 1) {
            return 0;
        }
        if (i5 == 2) {
            return 1;
        }
        if (i5 == 3) {
            return 2;
        }
        if (i5 == 4) {
            return 3;
        }
        if (i5 == 5) {
            return 7;
        }
        if (i5 == 6) {
            return 8;
        }
        if (i5 == 7) {
            return 9;
        }
        if (i5 == 8) {
            return 10;
        }
        if (i5 == 9) {
            return 11;
        }
        if (i5 == 10) {
            return 12;
        }
        if (i5 == 11) {
            return 13;
        }
        throw null;
    }

    public static float g(float f, float f5, float f6, float f7) {
        return ((f - f5) * f6) + f7;
    }

    public static int h(int i5, int i6, int i7, int i8) {
        return n3.j.f(i5 + i6 + i7, i8);
    }

    public static /* bridge */ /* synthetic */ void n(int i5, int i6, Class cls) {
        throw null;
    }

    public static /* bridge */ /* synthetic */ void p(Object obj) {
        throw null;
    }

    public static /* bridge */ /* synthetic */ void q(Object obj, int i5, int i6, int i7) {
        throw null;
    }

    public static /* synthetic */ String r(int i5) {
        return i5 == 1 ? "NONE" : i5 == 2 ? "ADDING" : i5 == 3 ? "REMOVING" : "null";
    }

    public static /* synthetic */ String s(int i5) {
        return i5 == 1 ? "REMOVED" : i5 == 2 ? "VISIBLE" : i5 == 3 ? "GONE" : i5 == 4 ? "INVISIBLE" : "null";
    }

    public static /* synthetic */ String t(int i5) {
        return i5 == 1 ? "BEGIN_ARRAY" : i5 == 2 ? "END_ARRAY" : i5 == 3 ? "BEGIN_OBJECT" : i5 == 4 ? "END_OBJECT" : i5 == 5 ? "NAME" : i5 == 6 ? "STRING" : i5 == 7 ? "NUMBER" : i5 == 8 ? "BOOLEAN" : i5 == 9 ? "NULL" : i5 == 10 ? "END_DOCUMENT" : "null";
    }

    public static /* synthetic */ String u(int i5) {
        return i5 == 1 ? "ALIVE" : i5 == 2 ? "BYEBYE" : i5 == 3 ? "UPDATE" : "null";
    }

    public static /* synthetic */ String v(int i5) {
        return i5 == 1 ? "UNINITIATED" : i5 == 2 ? "CHALLENGE_RECEIVED" : i5 == 3 ? "MSG_TYPE1_GENERATED" : i5 == 4 ? "MSG_TYPE2_RECEVIED" : i5 == 5 ? "MSG_TYPE3_GENERATED" : i5 == 6 ? "FAILED" : "null";
    }

    public static /* synthetic */ String w(int i5) {
        return i5 == 1 ? "NO_ERROR" : i5 == 2 ? "PROTOCOL_ERROR" : i5 == 3 ? "INTERNAL_ERROR" : i5 == 4 ? "FLOW_CONTROL_ERROR" : i5 == 5 ? "REFUSED_STREAM" : i5 == 6 ? "CANCEL" : i5 == 7 ? "COMPRESSION_ERROR" : i5 == 8 ? "CONNECT_ERROR" : i5 == 9 ? "ENHANCE_YOUR_CALM" : i5 == 10 ? "INADEQUATE_SECURITY" : i5 == 11 ? "HTTP_1_1_REQUIRED" : "null";
    }

    public static /* synthetic */ String x(int i5) {
        return i5 == 1 ? "UNKNOWN" : i5 == 2 ? "HORIZONTAL_DIMENSION" : i5 == 3 ? "VERTICAL_DIMENSION" : i5 == 4 ? "LEFT" : i5 == 5 ? "RIGHT" : i5 == 6 ? "TOP" : i5 == 7 ? "BOTTOM" : i5 == 8 ? "BASELINE" : "null";
    }

    public static /* synthetic */ String y(int i5) {
        return i5 == 1 ? "UNCHALLENGED" : i5 == 2 ? "CHALLENGED" : i5 == 3 ? "HANDSHAKE" : i5 == 4 ? "FAILURE" : i5 == 5 ? "SUCCESS" : "null";
    }

    public static /* synthetic */ String z(int i5) {
        return i5 == 1 ? "Unknown" : i5 == 2 ? "Point" : i5 == 3 ? "Line" : i5 == 4 ? "Envelope" : i5 == 5 ? "MultiPoint" : i5 == 6 ? "Polyline" : i5 == 7 ? "Polygon" : "null";
    }

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        HomeActivity.lambda$onCreate$1((androidx.activity.result.a) obj);
    }

    public static int c(int i5) {
        if (i5 == 0) {
            return 2;
        }
        if (i5 == 4) {
            return 4;
        }
        if (i5 == 8) {
            return 3;
        }
        throw new IllegalArgumentException(i("Unknown visibility ", i5));
    }

    public static String i(String str, int i5) {
        return str + i5;
    }

    public static String j(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static String l(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String m(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static void o(int i5, HashMap map, String str, int i6, String str2, int i7, String str3, int i8, String str4) {
        map.put(str, Integer.valueOf(i5));
        map.put(str2, Integer.valueOf(i6));
        map.put(str3, Integer.valueOf(i7));
        map.put(str4, Integer.valueOf(i8));
    }
}

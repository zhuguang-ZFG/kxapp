package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.widget.p0;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f812b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j f813c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p0 f814a;

    public static synchronized j a() {
        if (f813c == null) {
            d();
        }
        return f813c;
    }

    public static synchronized PorterDuffColorFilter c(int i5, PorterDuff.Mode mode) {
        return p0.h(i5, mode);
    }

    public static synchronized void d() {
        if (f813c == null) {
            j jVar = new j();
            f813c = jVar;
            jVar.f814a = p0.d();
            f813c.f814a.l(new a());
        }
    }

    public final synchronized Drawable b(Context context, int i5) {
        return this.f814a.f(context, i5);
    }

    public class a implements p0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f815a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f816b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f817c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f818d = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f819e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        public final int[] f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        public static boolean a(int i5, int[] iArr) {
            for (int i6 : iArr) {
                if (i6 == i5) {
                    return true;
                }
            }
            return false;
        }

        public static ColorStateList b(Context context, int i5) {
            int iC = u0.c(context, R.attr.colorControlHighlight);
            return new ColorStateList(new int[][]{u0.f929b, u0.f931d, u0.f930c, u0.f}, new int[]{u0.b(context, R.attr.colorButtonNormal), z.a.a(iC, i5), z.a.a(iC, i5), i5});
        }

        public static void d(Drawable drawable, int i5, PorterDuff.Mode mode) {
            if (g0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f812b;
            }
            drawable.setColorFilter(j.c(i5, mode));
        }

        public final ColorStateList c(Context context, int i5) {
            if (i5 == 2131230747) {
                return d.a.b(context, R.color.abc_tint_edittext);
            }
            if (i5 == 2131230793) {
                return d.a.b(context, R.color.abc_tint_switch_track);
            }
            if (i5 == 2131230792) {
                int[][] iArr = new int[3][];
                int[] iArr2 = new int[3];
                ColorStateList colorStateListD = u0.d(context, R.attr.colorSwitchThumbNormal);
                if (colorStateListD != null && colorStateListD.isStateful()) {
                    int[] iArr3 = u0.f929b;
                    iArr[0] = iArr3;
                    iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
                    iArr[1] = u0.f932e;
                    iArr2[1] = u0.c(context, R.attr.colorControlActivated);
                    iArr[2] = u0.f;
                    iArr2[2] = colorStateListD.getDefaultColor();
                } else {
                    iArr[0] = u0.f929b;
                    iArr2[0] = u0.b(context, R.attr.colorSwitchThumbNormal);
                    iArr[1] = u0.f932e;
                    iArr2[1] = u0.c(context, R.attr.colorControlActivated);
                    iArr[2] = u0.f;
                    iArr2[2] = u0.c(context, R.attr.colorSwitchThumbNormal);
                }
                return new ColorStateList(iArr, iArr2);
            }
            if (i5 == 2131230735) {
                return b(context, u0.c(context, R.attr.colorButtonNormal));
            }
            if (i5 == 2131230729) {
                return b(context, 0);
            }
            if (i5 == 2131230734) {
                return b(context, u0.c(context, R.attr.colorAccent));
            }
            if (i5 != 2131230788 && i5 != 2131230789) {
                if (a(i5, this.f816b)) {
                    return u0.d(context, R.attr.colorControlNormal);
                }
                if (a(i5, this.f819e)) {
                    return d.a.b(context, R.color.abc_tint_default);
                }
                if (a(i5, this.f)) {
                    return d.a.b(context, R.color.abc_tint_btn_checkable);
                }
                if (i5 == 2131230785) {
                    return d.a.b(context, R.color.abc_tint_seek_thumb);
                }
                return null;
            }
            return d.a.b(context, R.color.abc_tint_spinner);
        }
    }

    public static void e(Drawable drawable, x0 x0Var, int[] iArr) {
        PorterDuff.Mode mode = p0.f886h;
        if (g0.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z5 = x0Var.f947d;
        if (z5 || x0Var.f946c) {
            PorterDuffColorFilter porterDuffColorFilterH = null;
            ColorStateList colorStateList = z5 ? x0Var.f944a : null;
            PorterDuff.Mode mode2 = x0Var.f946c ? x0Var.f945b : p0.f886h;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilterH = p0.h(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilterH);
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }
}

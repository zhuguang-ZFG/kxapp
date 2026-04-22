package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.z0;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import g0.p;
import g0.v;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f349a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RadioButton f351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f352e;
    public CheckBox f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinearLayout f356j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Drawable f357k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f358l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Context f359m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f360n;
    public final Drawable o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f361p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LayoutInflater f362q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f363r;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        z0 z0VarM = z0.m(getContext(), attributeSet, c.a.f1948q, R.attr.listMenuViewStyle);
        this.f357k = z0VarM.e(5);
        this.f358l = z0VarM.i(1, -1);
        this.f360n = z0VarM.a(7, false);
        this.f359m = context;
        this.o = z0VarM.e(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f361p = typedArrayObtainStyledAttributes.hasValue(0);
        z0VarM.n();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f362q == null) {
            this.f362q = LayoutInflater.from(getContext());
        }
        return this.f362q;
    }

    private void setSubMenuArrowVisible(boolean z5) {
        ImageView imageView = this.f354h;
        if (imageView != null) {
            imageView.setVisibility(z5 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f355i;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f355i.getLayoutParams();
        rect.top = this.f355i.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f349a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        if (this.f350c != null && this.f360n) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f350c.getLayoutParams();
            int i7 = layoutParams.height;
            if (i7 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i7;
            }
        }
        super.onMeasure(i5, i6);
    }

    public void setForceShowIcon(boolean z5) {
        this.f363r = z5;
        this.f360n = z5;
    }

    public void setGroupDividerEnabled(boolean z5) {
        ImageView imageView = this.f355i;
        if (imageView != null) {
            imageView.setVisibility((this.f361p || !z5) ? 8 : 0);
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i5;
        TextView textView;
        if (charSequence != null) {
            this.f352e.setText(charSequence);
            if (this.f352e.getVisibility() == 0) {
                return;
            }
            textView = this.f352e;
            i5 = 0;
        } else {
            i5 = 8;
            if (this.f352e.getVisibility() == 8) {
                return;
            } else {
                textView = this.f352e;
            }
        }
        textView.setVisibility(i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    @Override // androidx.appcompat.view.menu.k.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(h hVar) {
        boolean z5;
        int i5;
        int i6;
        String string;
        boolean z6;
        this.f349a = hVar;
        setVisibility(hVar.isVisible() ? 0 : 8);
        setTitle(hVar.f444e);
        setCheckable(hVar.isCheckable());
        f fVar = hVar.f452n;
        if (fVar.o()) {
            if ((fVar.n() ? hVar.f448j : hVar.f446h) != 0) {
                z5 = true;
            }
        } else {
            z5 = false;
        }
        fVar.n();
        if (z5) {
            h hVar2 = this.f349a;
            f fVar2 = hVar2.f452n;
            if (fVar2.o()) {
                if ((fVar2.n() ? hVar2.f448j : hVar2.f446h) != 0) {
                    z6 = true;
                }
                if (z6) {
                }
            } else {
                z6 = false;
                i5 = z6 ? 0 : 8;
            }
        }
        if (i5 == 0) {
            TextView textView = this.f353g;
            h hVar3 = this.f349a;
            char c6 = hVar3.f452n.n() ? hVar3.f448j : hVar3.f446h;
            if (c6 == 0) {
                string = GcodePreprocessorUtils.EMPTY;
            } else {
                f fVar3 = hVar3.f452n;
                Resources resources = fVar3.f416a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(fVar3.f416a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i7 = fVar3.n() ? hVar3.f449k : hVar3.f447i;
                h.c(sb, i7, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                h.c(sb, i7, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                h.c(sb, i7, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                h.c(sb, i7, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                h.c(sb, i7, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                h.c(sb, i7, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (c6 == '\b') {
                    i6 = R.string.abc_menu_delete_shortcut_label;
                } else if (c6 == '\n') {
                    i6 = R.string.abc_menu_enter_shortcut_label;
                } else if (c6 != ' ') {
                    sb.append(c6);
                    string = sb.toString();
                } else {
                    i6 = R.string.abc_menu_space_shortcut_label;
                }
                sb.append(resources.getString(i6));
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f353g.getVisibility() != i5) {
            this.f353g.setVisibility(i5);
        }
        setIcon(hVar.getIcon());
        setEnabled(hVar.isEnabled());
        setSubMenuArrowVisible(hVar.hasSubMenu());
        setContentDescription(hVar.f454q);
    }

    public void setCheckable(boolean z5) {
        CompoundButton compoundButton;
        View view;
        if (!z5 && this.f351d == null && this.f == null) {
            return;
        }
        if ((this.f349a.f460x & 4) != 0) {
            if (this.f351d == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f351d = radioButton;
                LinearLayout linearLayout = this.f356j;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f351d;
            view = this.f;
        } else {
            if (this.f == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f = checkBox;
                LinearLayout linearLayout2 = this.f356j;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f;
            view = this.f351d;
        }
        if (z5) {
            compoundButton.setChecked(this.f349a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f351d;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z5) {
        CompoundButton compoundButton;
        if ((this.f349a.f460x & 4) != 0) {
            if (this.f351d == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f351d = radioButton;
                LinearLayout linearLayout = this.f356j;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f351d;
        } else {
            if (this.f == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f = checkBox;
                LinearLayout linearLayout2 = this.f356j;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f;
        }
        compoundButton.setChecked(z5);
    }

    public void setIcon(Drawable drawable) {
        this.f349a.f452n.getClass();
        boolean z5 = this.f363r;
        if (z5 || this.f360n) {
            ImageView imageView = this.f350c;
            if (imageView == null && drawable == null && !this.f360n) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f350c = imageView2;
                LinearLayout linearLayout = this.f356j;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f360n) {
                this.f350c.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f350c;
            if (!z5) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f350c.getVisibility() != 0) {
                this.f350c.setVisibility(0);
            }
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        setBackground(this.f357k);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f352e = textView;
        int i5 = this.f358l;
        if (i5 != -1) {
            textView.setTextAppearance(this.f359m, i5);
        }
        this.f353g = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f354h = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.o);
        }
        this.f355i = (ImageView) findViewById(R.id.group_divider);
        this.f356j = (LinearLayout) findViewById(R.id.content);
    }
}

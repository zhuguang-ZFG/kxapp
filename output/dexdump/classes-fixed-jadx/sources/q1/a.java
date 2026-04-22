package q1;

import a1.a;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.c1;
import g0.o;
import g0.p;
import g0.v;
import h0.d;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a extends FrameLayout implements k.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f4454r = {R.attr.state_checked};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4455a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4458e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f4460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ViewGroup f4461i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f4462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f4463k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4464l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f4465m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f4466n;
    public Drawable o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f4467p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a1.a f4468q;

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    public class ViewOnLayoutChangeListenerC0061a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f4469a;

        public ViewOnLayoutChangeListenerC0061a(d1.a aVar) {
            this.f4469a = aVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
            a aVar = this.f4469a;
            if (aVar.f4460h.getVisibility() == 0) {
                a1.a aVar2 = aVar.f4468q;
                if (aVar2 != null) {
                    Rect rect = new Rect();
                    ImageView imageView = aVar.f4460h;
                    imageView.getDrawingRect(rect);
                    aVar2.setBounds(rect);
                    aVar2.f(imageView, null);
                }
            }
        }
    }

    public static void b(ImageView imageView, int i5, int i6) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.topMargin = i5;
        layoutParams.gravity = i6;
        imageView.setLayoutParams(layoutParams);
    }

    public static void d(float f, float f5, int i5, TextView textView) {
        textView.setScaleX(f);
        textView.setScaleY(f5);
        textView.setVisibility(i5);
    }

    public static void e(ViewGroup viewGroup, int i5) {
        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), i5);
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i5 = 0;
        for (int i6 = 0; i6 < iIndexOfChild; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if ((childAt instanceof a) && childAt.getVisibility() == 0) {
                i5++;
            }
        }
        return i5;
    }

    private int getSuggestedIconHeight() {
        a1.a aVar = this.f4468q;
        int minimumHeight = aVar != null ? aVar.getMinimumHeight() / 2 : 0;
        ImageView imageView = this.f4460h;
        return imageView.getMeasuredWidth() + Math.max(minimumHeight, ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin) + minimumHeight;
    }

    public final void a(float f, float f5) {
        this.f4456c = f - f5;
        this.f4457d = (f5 * 1.0f) / f;
        this.f4458e = (f * 1.0f) / f5;
    }

    public a1.a getBadge() {
        return this.f4468q;
    }

    public int getItemBackgroundResId() {
        return com.kvenjoy.kdraw.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f4465m;
    }

    public int getItemDefaultMarginResId() {
        return com.kvenjoy.kdraw.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f4464l;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.f4461i;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.f4461i;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i5) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i5 + 1);
        h hVar = this.f4465m;
        if (hVar != null && hVar.isCheckable() && this.f4465m.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4454r);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z5) {
        refreshDrawableState();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setChecked(boolean z5) {
        TextView textView = this.f4463k;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.f4462j;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        int i5 = this.f;
        ViewGroup viewGroup = this.f4461i;
        int i6 = this.f4455a;
        ImageView imageView = this.f4460h;
        if (i5 != -1) {
            if (i5 == 0) {
                if (z5) {
                    b(imageView, i6, 49);
                    e(viewGroup, ((Integer) viewGroup.getTag(com.kvenjoy.kdraw.R.id.mtrl_view_tag_bottom_padding)).intValue());
                    textView.setVisibility(0);
                } else {
                    b(imageView, i6, 17);
                    e(viewGroup, 0);
                    textView.setVisibility(4);
                }
                textView2.setVisibility(4);
            } else if (i5 == 1) {
                e(viewGroup, ((Integer) viewGroup.getTag(com.kvenjoy.kdraw.R.id.mtrl_view_tag_bottom_padding)).intValue());
                if (z5) {
                    b(imageView, (int) (i6 + this.f4456c), 49);
                    d(1.0f, 1.0f, 0, textView);
                    float f = this.f4457d;
                    d(f, f, 4, textView2);
                } else {
                    b(imageView, i6, 49);
                    float f5 = this.f4458e;
                    d(f5, f5, 4, textView);
                    d(1.0f, 1.0f, 0, textView2);
                }
            } else if (i5 == 2) {
                b(imageView, i6, 17);
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (this.f4459g) {
            if (z5) {
            }
            textView2.setVisibility(4);
        } else {
            e(viewGroup, ((Integer) viewGroup.getTag(com.kvenjoy.kdraw.R.id.mtrl_view_tag_bottom_padding)).intValue());
            if (z5) {
            }
        }
        refreshDrawableState();
        setSelected(z5);
    }

    public void setIconSize(int i5) {
        ImageView imageView = this.f4460h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i5;
        layoutParams.height = i5;
        imageView.setLayoutParams(layoutParams);
    }

    public void setItemBackground(int i5) {
        Drawable drawable;
        if (i5 == 0) {
            drawable = null;
        } else {
            Context context = getContext();
            Object obj = x.a.f5997a;
            drawable = context.getDrawable(i5);
        }
        setItemBackground(drawable);
    }

    public void setItemPosition(int i5) {
        this.f4464l = i5;
    }

    public void setLabelVisibilityMode(int i5) {
        if (this.f != i5) {
            this.f = i5;
            h hVar = this.f4465m;
            if (hVar != null) {
                setChecked(hVar.isChecked());
            }
        }
    }

    public void setShifting(boolean z5) {
        if (this.f4459g != z5) {
            this.f4459g = z5;
            h hVar = this.f4465m;
            if (hVar != null) {
                setChecked(hVar.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i5) {
        TextView textView = this.f4463k;
        j0.f.e(textView, i5);
        a(this.f4462j.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceInactive(int i5) {
        TextView textView = this.f4462j;
        j0.f.e(textView, i5);
        a(textView.getTextSize(), this.f4463k.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f4462j.setTextColor(colorStateList);
            this.f4463k.setTextColor(colorStateList);
        }
    }

    private int getSuggestedIconWidth() {
        a1.a aVar = this.f4468q;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.f4468q.f23i.f40l;
        ImageView imageView = this.f4460h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + imageView.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void c(h hVar) {
        this.f4465m = hVar;
        setCheckable(hVar.isCheckable());
        setChecked(hVar.isChecked());
        setEnabled(hVar.isEnabled());
        setIcon(hVar.getIcon());
        setTitle(hVar.f444e);
        setId(hVar.f440a);
        if (!TextUtils.isEmpty(hVar.f454q)) {
            setContentDescription(hVar.f454q);
        }
        CharSequence charSequence = !TextUtils.isEmpty(hVar.f455r) ? hVar.f455r : hVar.f444e;
        if (Build.VERSION.SDK_INT > 23) {
            c1.a(charSequence, this);
        }
        setVisibility(hVar.isVisible() ? 0 : 8);
    }

    public void setBadge(a1.a aVar) {
        this.f4468q = aVar;
        ImageView imageView = this.f4460h;
        if (imageView != null) {
            if (aVar != null) {
                setClipChildren(false);
                setClipToPadding(false);
                a1.a aVar2 = this.f4468q;
                Rect rect = new Rect();
                imageView.getDrawingRect(rect);
                aVar2.setBounds(rect);
                aVar2.f(imageView, null);
                if (aVar2.c() != null) {
                    aVar2.c().setForeground(aVar2);
                } else {
                    imageView.getOverlay().add(aVar2);
                }
            }
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.o) {
            return;
        }
        this.o = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = a0.b.g(drawable).mutate();
            this.f4467p = drawable;
            ColorStateList colorStateList = this.f4466n;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.f4460h.setImageDrawable(drawable);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f4466n = colorStateList;
        if (this.f4465m == null || (drawable = this.f4467p) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.f4467p.invalidateSelf();
    }

    public void setTitle(CharSequence charSequence) {
        this.f4462j.setText(charSequence);
        this.f4463k.setText(charSequence);
        h hVar = this.f4465m;
        if (hVar == null || TextUtils.isEmpty(hVar.f454q)) {
            setContentDescription(charSequence);
        }
        h hVar2 = this.f4465m;
        if (hVar2 != null && !TextUtils.isEmpty(hVar2.f455r)) {
            charSequence = this.f4465m.f455r;
        }
        if (Build.VERSION.SDK_INT > 23) {
            c1.a(charSequence, this);
        }
    }

    public a(Context context) {
        super(context);
        this.f4464l = -1;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(com.kvenjoy.kdraw.R.id.navigation_bar_item_icon_view);
        this.f4460h = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(com.kvenjoy.kdraw.R.id.navigation_bar_item_labels_group);
        this.f4461i = viewGroup;
        TextView textView = (TextView) findViewById(com.kvenjoy.kdraw.R.id.navigation_bar_item_small_label_view);
        this.f4462j = textView;
        TextView textView2 = (TextView) findViewById(com.kvenjoy.kdraw.R.id.navigation_bar_item_large_label_view);
        this.f4463k = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f4455a = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        viewGroup.setTag(com.kvenjoy.kdraw.R.id.mtrl_view_tag_bottom_padding, Integer.valueOf(viewGroup.getPaddingBottom()));
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0061a((d1.a) this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        a1.a aVar = this.f4468q;
        if (aVar != null && aVar.isVisible()) {
            h hVar = this.f4465m;
            CharSequence charSequence = hVar.f444e;
            if (!TextUtils.isEmpty(hVar.f454q)) {
                charSequence = this.f4465m.f454q;
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) charSequence);
            sb.append(", ");
            a1.a aVar2 = this.f4468q;
            if (aVar2.isVisible()) {
                boolean zE = aVar2.e();
                a.C0000a c0000a = aVar2.f23i;
                if (zE) {
                    if (c0000a.f36h > 0 && (context = aVar2.f17a.get()) != null) {
                        int iD = aVar2.d();
                        int i5 = aVar2.f26l;
                        if (iD <= i5) {
                            string = context.getResources().getQuantityString(c0000a.f36h, aVar2.d(), Integer.valueOf(aVar2.d()));
                        } else {
                            string = context.getString(c0000a.f37i, Integer.valueOf(i5));
                        }
                    }
                } else {
                    string = c0000a.f35g;
                }
                sb.append((Object) string);
                accessibilityNodeInfo.setContentDescription(sb.toString());
            } else {
                string = null;
                sb.append((Object) string);
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) d.b.a(0, 1, getItemVisiblePosition(), 1, isSelected()).f3359a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) d.a.f3348e.f3355a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.kvenjoy.kdraw.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
        this.f4462j.setEnabled(z5);
        this.f4463k.setEnabled(z5);
        this.f4460h.setEnabled(z5);
        o oVar = null;
        if (z5) {
            Context context = getContext();
            if (Build.VERSION.SDK_INT >= 24) {
                oVar = new o(PointerIcon.getSystemIcon(context, 1002));
            } else {
                oVar = new o(null);
            }
        }
        p.o(this, oVar);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        setBackground(drawable);
    }
}

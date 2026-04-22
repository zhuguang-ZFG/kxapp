package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class AlertController {
    public TextView A;
    public TextView B;
    public View C;
    public ListAdapter D;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final boolean J;
    public final c K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f146e;
    public CharSequence f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RecycleListView f147g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f149i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Button f151k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f152l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Message f153m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f154n;
    public Button o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f155p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f156q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f157r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Button f158s;
    public CharSequence t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Message f159u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f160v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public NestedScrollView f161w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f163y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ImageView f164z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f150j = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f162x = 0;
    public int E = -1;
    public final a L = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f165a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f166c;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f1950s);
            this.f166c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.f165a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Message message;
            Message message2;
            AlertController alertController = AlertController.this;
            Message messageObtain = ((view != alertController.f151k || (message2 = alertController.f153m) == null) && (view != alertController.o || (message2 = alertController.f156q) == null)) ? (view != alertController.f158s || (message = alertController.f159u) == null) ? null : Message.obtain(message) : Message.obtain(message2);
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            alertController.K.obtainMessage(1, alertController.f143b).sendToTarget();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f169b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f171d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CharSequence f172e;
        public View f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CharSequence f173g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f174h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public DialogInterface.OnClickListener f175i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f176j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f177k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f178l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public DialogInterface.OnClickListener f179m;
        public DialogInterface.OnKeyListener o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public CharSequence[] f181p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public ListAdapter f182q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public DialogInterface.OnClickListener f183r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public View f184s;
        public boolean t;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f170c = 0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f185u = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f180n = true;

        public b(ContextThemeWrapper contextThemeWrapper) {
            this.f168a = contextThemeWrapper;
            this.f169b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
        }
    }

    public static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<DialogInterface> f186a;

        public c(DialogInterface dialogInterface) {
            this.f186a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i5 = message.what;
            if (i5 == -3 || i5 == -2 || i5 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f186a.get(), message.what);
            } else {
                if (i5 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    public static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i5, CharSequence[] charSequenceArr) {
            super(context, i5, R.id.text1, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final long getItemId(int i5) {
            return i5;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, s sVar, Window window) {
        this.f142a = context;
        this.f143b = sVar;
        this.f144c = window;
        this.K = new c(sVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, c.a.f1933e, com.kvenjoy.kdraw.R.attr.alertDialogStyle, 0);
        this.F = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.G = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.H = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.I = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.J = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f145d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        sVar.supportRequestWindowFeature(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void b(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    public static ViewGroup c(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void d(int i5, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.K.obtainMessage(i5, onClickListener) : null;
        if (i5 == -3) {
            this.t = charSequence;
            this.f159u = messageObtainMessage;
            this.f160v = null;
        } else if (i5 == -2) {
            this.f155p = charSequence;
            this.f156q = messageObtainMessage;
            this.f157r = null;
        } else {
            if (i5 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f152l = charSequence;
            this.f153m = messageObtainMessage;
            this.f154n = null;
        }
    }
}

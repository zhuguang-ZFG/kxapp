package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.widget.k0;
import androidx.core.widget.NestedScrollView;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.kvenjoy.kdraw.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h extends s implements DialogInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AlertController f200a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AlertController.b f201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f202b;

        public a(Context context) {
            this(context, h.a(context, 0));
        }

        public a(Context context, int i5) {
            this.f201a = new AlertController.b(new ContextThemeWrapper(context, h.a(context, i5)));
            this.f202b = i5;
        }

        public final void b(int i5) {
            AlertController.b bVar = this.f201a;
            bVar.f173g = bVar.f168a.getText(i5);
        }

        public final void c(int i5, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f201a;
            bVar.f176j = bVar.f168a.getText(i5);
            bVar.f177k = onClickListener;
        }

        public final void d(int i5, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f201a;
            bVar.f178l = bVar.f168a.getText(i5);
            bVar.f179m = onClickListener;
        }

        public final void e(int i5, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f201a;
            bVar.f174h = bVar.f168a.getText(i5);
            bVar.f175i = onClickListener;
        }

        public final void f(int i5) {
            AlertController.b bVar = this.f201a;
            bVar.f172e = bVar.f168a.getText(i5);
        }

        public final h a() {
            AlertController.b bVar = this.f201a;
            h hVar = new h(bVar.f168a, this.f202b);
            View view = bVar.f;
            AlertController alertController = hVar.f200a;
            if (view != null) {
                alertController.C = view;
            } else {
                CharSequence charSequence = bVar.f172e;
                if (charSequence != null) {
                    alertController.f146e = charSequence;
                    TextView textView = alertController.A;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.f171d;
                if (drawable != null) {
                    alertController.f163y = drawable;
                    alertController.f162x = 0;
                    ImageView imageView = alertController.f164z;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.f164z.setImageDrawable(drawable);
                    }
                }
                int i5 = bVar.f170c;
                if (i5 != 0) {
                    alertController.f163y = null;
                    alertController.f162x = i5;
                    ImageView imageView2 = alertController.f164z;
                    if (imageView2 != null) {
                        if (i5 != 0) {
                            imageView2.setVisibility(0);
                            alertController.f164z.setImageResource(alertController.f162x);
                        } else {
                            imageView2.setVisibility(8);
                        }
                    }
                }
            }
            CharSequence charSequence2 = bVar.f173g;
            if (charSequence2 != null) {
                alertController.f = charSequence2;
                TextView textView2 = alertController.B;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = bVar.f174h;
            if (charSequence3 != null) {
                alertController.d(-1, charSequence3, bVar.f175i);
            }
            CharSequence charSequence4 = bVar.f176j;
            if (charSequence4 != null) {
                alertController.d(-2, charSequence4, bVar.f177k);
            }
            CharSequence charSequence5 = bVar.f178l;
            if (charSequence5 != null) {
                alertController.d(-3, charSequence5, bVar.f179m);
            }
            if (bVar.f181p != null || bVar.f182q != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.f169b.inflate(alertController.G, (ViewGroup) null);
                int i6 = bVar.t ? alertController.H : alertController.I;
                ListAdapter dVar = bVar.f182q;
                if (dVar == null) {
                    dVar = new AlertController.d(bVar.f168a, i6, bVar.f181p);
                }
                alertController.D = dVar;
                alertController.E = bVar.f185u;
                if (bVar.f183r != null) {
                    recycleListView.setOnItemClickListener(new g(bVar, alertController));
                }
                if (bVar.t) {
                    recycleListView.setChoiceMode(1);
                }
                alertController.f147g = recycleListView;
            }
            View view2 = bVar.f184s;
            if (view2 != null) {
                alertController.f148h = view2;
                alertController.f149i = 0;
                alertController.f150j = false;
            }
            hVar.setCancelable(bVar.f180n);
            if (bVar.f180n) {
                hVar.setCanceledOnTouchOutside(true);
            }
            hVar.setOnCancelListener(null);
            hVar.setOnDismissListener(null);
            DialogInterface.OnKeyListener onKeyListener = bVar.o;
            if (onKeyListener != null) {
                hVar.setOnKeyListener(onKeyListener);
            }
            return hVar;
        }
    }

    public h(Context context, int i5) {
        super(context, a(context, i5));
        this.f200a = new AlertController(getContext(), this, getWindow());
    }

    public static int a(Context context, int i5) {
        if (((i5 >>> 24) & 255) >= 1) {
            return i5;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i5, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f200a.f161w;
        if (nestedScrollView != null && nestedScrollView.f(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i5, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i5, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f200a.f161w;
        if (nestedScrollView != null && nestedScrollView.f(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i5, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02da A[PHI: r4
  0x02da: PHI (r4v5 android.view.View) = (r4v4 android.view.View), (r4v12 android.view.View) binds: [B:129:0x02d8, B:126:0x02ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0309  */
    @Override // androidx.appcompat.app.s, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        boolean z5;
        int i5;
        View view;
        boolean z6;
        boolean z7;
        View viewFindViewById;
        boolean z8;
        int i6;
        boolean z9;
        View viewFindViewById2;
        AlertController.RecycleListView recycleListView;
        AlertController.RecycleListView recycleListView2;
        ListAdapter listAdapter;
        View view2;
        View view3;
        Runnable fVar;
        int paddingTop;
        int paddingBottom;
        View viewFindViewById3;
        Button button;
        super.onCreate(bundle);
        AlertController alertController = this.f200a;
        alertController.f143b.setContentView(alertController.F);
        Window window = alertController.f144c;
        View viewFindViewById4 = window.findViewById(R.id.parentPanel);
        View viewFindViewById5 = viewFindViewById4.findViewById(R.id.topPanel);
        View viewFindViewById6 = viewFindViewById4.findViewById(R.id.contentPanel);
        View viewFindViewById7 = viewFindViewById4.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById4.findViewById(R.id.customPanel);
        View viewInflate = alertController.f148h;
        int i7 = 0;
        Context context = alertController.f142a;
        if (viewInflate == null) {
            if (alertController.f149i != 0) {
                viewInflate = LayoutInflater.from(context).inflate(alertController.f149i, viewGroup, false);
            } else {
                viewInflate = null;
            }
        }
        if (viewInflate != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5 || !AlertController.a(viewInflate)) {
            window.setFlags(OSSConstants.DEFAULT_STREAM_BUFFER_SIZE, OSSConstants.DEFAULT_STREAM_BUFFER_SIZE);
        }
        if (z5) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.f150j) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (alertController.f147g != null) {
                ((LinearLayout.LayoutParams) ((k0.a) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById8 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById9 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById10 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupC = AlertController.c(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupC2 = AlertController.c(viewFindViewById9, viewFindViewById6);
        ViewGroup viewGroupC3 = AlertController.c(viewFindViewById10, viewFindViewById7);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        alertController.f161w = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.f161w.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupC2.findViewById(android.R.id.message);
        alertController.B = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.f161w.removeView(alertController.B);
                if (alertController.f147g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.f161w.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.f161w);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.f147g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupC2.setVisibility(8);
                }
            }
        }
        Button button2 = (Button) viewGroupC3.findViewById(android.R.id.button1);
        alertController.f151k = button2;
        AlertController.a aVar = alertController.L;
        button2.setOnClickListener(aVar);
        boolean zIsEmpty = TextUtils.isEmpty(alertController.f152l);
        int i8 = alertController.f145d;
        if (zIsEmpty && alertController.f154n == null) {
            alertController.f151k.setVisibility(8);
            i5 = 0;
        } else {
            alertController.f151k.setText(alertController.f152l);
            Drawable drawable = alertController.f154n;
            if (drawable != null) {
                drawable.setBounds(0, 0, i8, i8);
                alertController.f151k.setCompoundDrawables(alertController.f154n, null, null, null);
            }
            alertController.f151k.setVisibility(0);
            i5 = 1;
        }
        Button button3 = (Button) viewGroupC3.findViewById(android.R.id.button2);
        alertController.o = button3;
        button3.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.f155p) && alertController.f157r == null) {
            alertController.o.setVisibility(8);
        } else {
            alertController.o.setText(alertController.f155p);
            Drawable drawable2 = alertController.f157r;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i8, i8);
                alertController.o.setCompoundDrawables(alertController.f157r, null, null, null);
            }
            alertController.o.setVisibility(0);
            i5 |= 2;
        }
        Button button4 = (Button) viewGroupC3.findViewById(android.R.id.button3);
        alertController.f158s = button4;
        button4.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.t) && alertController.f160v == null) {
            alertController.f158s.setVisibility(8);
            view = null;
        } else {
            alertController.f158s.setText(alertController.t);
            Drawable drawable3 = alertController.f160v;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, i8, i8);
                view = null;
                alertController.f158s.setCompoundDrawables(alertController.f160v, null, null, null);
            } else {
                view = null;
            }
            alertController.f158s.setVisibility(0);
            i5 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            if (i5 == 1) {
                button = alertController.f151k;
            } else if (i5 == 2) {
                button = alertController.o;
            } else if (i5 == 4) {
                button = alertController.f158s;
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
            layoutParams.gravity = 1;
            layoutParams.weight = 0.5f;
            button.setLayoutParams(layoutParams);
        }
        if (i5 != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (!z7) {
            viewGroupC3.setVisibility(8);
        }
        if (alertController.C != null) {
            viewGroupC.addView(alertController.C, 0, new ViewGroup.LayoutParams(-1, -2));
            viewFindViewById = window.findViewById(R.id.title_template);
        } else {
            alertController.f164z = (ImageView) window.findViewById(android.R.id.icon);
            if ((!TextUtils.isEmpty(alertController.f146e)) && alertController.J) {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                alertController.A = textView2;
                textView2.setText(alertController.f146e);
                int i9 = alertController.f162x;
                if (i9 != 0) {
                    alertController.f164z.setImageResource(i9);
                } else {
                    Drawable drawable4 = alertController.f163y;
                    if (drawable4 != null) {
                        alertController.f164z.setImageDrawable(drawable4);
                    } else {
                        alertController.A.setPadding(alertController.f164z.getPaddingLeft(), alertController.f164z.getPaddingTop(), alertController.f164z.getPaddingRight(), alertController.f164z.getPaddingBottom());
                        alertController.f164z.setVisibility(8);
                    }
                }
                if (viewGroup.getVisibility() == 8) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (viewGroupC == null && viewGroupC.getVisibility() != 8) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                if (viewGroupC3.getVisibility() == 8) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z9 && (viewFindViewById3 = viewGroupC2.findViewById(R.id.textSpacerNoButtons)) != null) {
                    viewFindViewById3.setVisibility(0);
                }
                if (i6 == 0) {
                    NestedScrollView nestedScrollView2 = alertController.f161w;
                    if (nestedScrollView2 != null) {
                        nestedScrollView2.setClipToPadding(true);
                    }
                    if (alertController.f == null && alertController.f147g == null) {
                        viewFindViewById2 = view;
                    } else {
                        viewFindViewById2 = viewGroupC.findViewById(R.id.titleDividerNoCustom);
                    }
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(0);
                    }
                } else {
                    viewFindViewById2 = viewGroupC2.findViewById(R.id.textSpacerNoTitle);
                    if (viewFindViewById2 != null) {
                    }
                }
                recycleListView = alertController.f147g;
                if (recycleListView instanceof AlertController.RecycleListView) {
                    recycleListView.getClass();
                    if (!z9 || i6 == 0) {
                        int paddingLeft = recycleListView.getPaddingLeft();
                        if (i6 != 0) {
                            paddingTop = recycleListView.getPaddingTop();
                        } else {
                            paddingTop = recycleListView.f165a;
                        }
                        int paddingRight = recycleListView.getPaddingRight();
                        if (z9) {
                            paddingBottom = recycleListView.getPaddingBottom();
                        } else {
                            paddingBottom = recycleListView.f166c;
                        }
                        recycleListView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                    }
                }
                if (!z8) {
                    ViewGroup viewGroup3 = alertController.f147g;
                    if (viewGroup3 == null) {
                        viewGroup3 = alertController.f161w;
                    }
                    if (viewGroup3 != null) {
                        if (z9) {
                            i7 = 2;
                        }
                        int i10 = i6 | i7;
                        View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                        View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                        int i11 = Build.VERSION.SDK_INT;
                        if (i11 >= 23) {
                            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                            if (i11 >= 23) {
                                viewGroup3.setScrollIndicators(i10, 3);
                            }
                            if (viewFindViewById11 != null) {
                                viewGroupC2.removeView(viewFindViewById11);
                            }
                            if (viewFindViewById12 != null) {
                                viewGroupC2.removeView(viewFindViewById12);
                            }
                        } else {
                            if (viewFindViewById11 != null && (i10 & 1) == 0) {
                                viewGroupC2.removeView(viewFindViewById11);
                                viewFindViewById11 = view;
                            }
                            if (viewFindViewById12 != null && (i10 & 2) == 0) {
                                viewGroupC2.removeView(viewFindViewById12);
                                view2 = view;
                            } else {
                                view2 = viewFindViewById12;
                            }
                            if (viewFindViewById11 != null || view2 != null) {
                                if (alertController.f != null) {
                                    alertController.f161w.setOnScrollChangeListener(new c(viewFindViewById11, view2));
                                    view3 = alertController.f161w;
                                    fVar = new d(alertController, viewFindViewById11, view2);
                                } else {
                                    AlertController.RecycleListView recycleListView3 = alertController.f147g;
                                    if (recycleListView3 != null) {
                                        recycleListView3.setOnScrollListener(new e(viewFindViewById11, view2));
                                        view3 = alertController.f147g;
                                        fVar = new f(alertController, viewFindViewById11, view2);
                                    } else {
                                        if (viewFindViewById11 != null) {
                                            viewGroupC2.removeView(viewFindViewById11);
                                        }
                                        if (view2 != null) {
                                            viewFindViewById12 = view2;
                                            viewGroupC2.removeView(viewFindViewById12);
                                        }
                                    }
                                }
                                view3.post(fVar);
                            }
                        }
                    }
                }
                recycleListView2 = alertController.f147g;
                if (recycleListView2 == null && (listAdapter = alertController.D) != null) {
                    recycleListView2.setAdapter(listAdapter);
                    int i12 = alertController.E;
                    if (i12 > -1) {
                        recycleListView2.setItemChecked(i12, true);
                        recycleListView2.setSelection(i12);
                        return;
                    }
                    return;
                }
            }
            window.findViewById(R.id.title_template).setVisibility(8);
            alertController.f164z.setVisibility(8);
            viewFindViewById = viewGroupC;
        }
        viewFindViewById.setVisibility(8);
        if (viewGroup.getVisibility() == 8) {
        }
        if (viewGroupC == null) {
            i6 = 0;
        }
        if (viewGroupC3.getVisibility() == 8) {
        }
        if (!z9) {
            viewFindViewById3.setVisibility(0);
        }
        if (i6 == 0) {
        }
        recycleListView = alertController.f147g;
        if (recycleListView instanceof AlertController.RecycleListView) {
        }
        if (!z8) {
        }
        recycleListView2 = alertController.f147g;
        if (recycleListView2 == null) {
        }
    }

    @Override // androidx.appcompat.app.s, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f200a;
        alertController.f146e = charSequence;
        TextView textView = alertController.A;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}

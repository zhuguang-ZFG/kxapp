package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f1384a;

    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c0 f1385a;

        public a(c0 c0Var) {
            this.f1385a = c0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            c0 c0Var = this.f1385a;
            Fragment fragment = c0Var.f1265c;
            c0Var.k();
            p0.f((ViewGroup) fragment.mView.getParent(), u.this.f1384a).e();
        }
    }

    public u(w wVar) {
        this.f1384a = wVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        c0 c0VarG;
        StringBuilder sb;
        String str2;
        boolean zEquals = q.class.getName().equals(str);
        w wVar = this.f1384a;
        if (zEquals) {
            return new q(context, attributeSet, wVar);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.I);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                zIsAssignableFrom = Fragment.class.isAssignableFrom(s.a(context.getClassLoader(), attributeValue));
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                Fragment fragmentB = resourceId != -1 ? wVar.B(resourceId) : null;
                if (fragmentB == null && string != null) {
                    d0 d0Var = wVar.f1391c;
                    ArrayList<Fragment> arrayList = d0Var.f1274a;
                    int size = arrayList.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            Iterator<c0> it = d0Var.f1275b.values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    fragmentB = null;
                                    break;
                                }
                                c0 next = it.next();
                                if (next != null) {
                                    Fragment fragment = next.f1265c;
                                    if (string.equals(fragment.mTag)) {
                                        fragmentB = fragment;
                                        break;
                                    }
                                }
                            }
                        } else {
                            Fragment fragment2 = arrayList.get(size);
                            if (fragment2 != null && string.equals(fragment2.mTag)) {
                                fragmentB = fragment2;
                                break;
                            }
                        }
                    }
                }
                if (fragmentB == null && id != -1) {
                    fragmentB = wVar.B(id);
                }
                if (fragmentB == null) {
                    s sVarD = wVar.D();
                    context.getClassLoader();
                    fragmentB = Fragment.instantiate(w.this.f1401n.f1381c, attributeValue, null);
                    fragmentB.mFromLayout = true;
                    fragmentB.mFragmentId = resourceId != 0 ? resourceId : id;
                    fragmentB.mContainerId = id;
                    fragmentB.mTag = string;
                    fragmentB.mInLayout = true;
                    fragmentB.mFragmentManager = wVar;
                    t<?> tVar = wVar.f1401n;
                    fragmentB.mHost = tVar;
                    fragmentB.onInflate(tVar.f1381c, attributeSet, fragmentB.mSavedFragmentState);
                    c0VarG = wVar.a(fragmentB);
                    if (w.G(2)) {
                        sb = new StringBuilder("Fragment ");
                        sb.append(fragmentB);
                        str2 = " has been inflated via the <fragment> tag: id=0x";
                        sb.append(str2);
                        sb.append(Integer.toHexString(resourceId));
                        Log.v("FragmentManager", sb.toString());
                    }
                } else {
                    if (fragmentB.mInLayout) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    fragmentB.mInLayout = true;
                    fragmentB.mFragmentManager = wVar;
                    t<?> tVar2 = wVar.f1401n;
                    fragmentB.mHost = tVar2;
                    fragmentB.onInflate(tVar2.f1381c, attributeSet, fragmentB.mSavedFragmentState);
                    c0VarG = wVar.g(fragmentB);
                    if (w.G(2)) {
                        sb = new StringBuilder("Retained Fragment ");
                        sb.append(fragmentB);
                        str2 = " has been re-attached via the <fragment> tag: id=0x";
                        sb.append(str2);
                        sb.append(Integer.toHexString(resourceId));
                        Log.v("FragmentManager", sb.toString());
                    }
                }
                fragmentB.mContainer = (ViewGroup) view;
                c0VarG.k();
                c0VarG.j();
                View view2 = fragmentB.mView;
                if (view2 == null) {
                    throw new IllegalStateException(androidx.activity.b.l("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (fragmentB.mView.getTag() == null) {
                    fragmentB.mView.setTag(string);
                }
                fragmentB.mView.addOnAttachStateChangeListener(new a(c0VarG));
                return fragmentB.mView;
            }
        }
        return null;
    }
}

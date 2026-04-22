package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import com.hoho.android.usbserial.driver.FtdiSerialDriver;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SearchView extends k0 implements h.b {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final n f586h0;
    public final Rect A;
    public final Rect B;
    public final int[] C;
    public final int[] D;
    public final ImageView E;
    public final Drawable F;
    public final int G;
    public final int H;
    public final Intent I;
    public final Intent J;
    public final CharSequence K;
    public View.OnFocusChangeListener L;
    public View.OnClickListener M;
    public boolean N;
    public boolean O;
    public k0.a P;
    public boolean Q;
    public CharSequence R;
    public boolean S;
    public boolean T;
    public int U;
    public boolean V;
    public CharSequence W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f587a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f588b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public SearchableInfo f589c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Bundle f590d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f591e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final c f592f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final WeakHashMap<String, Drawable.ConstantState> f593g0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final SearchAutoComplete f594q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final View f595r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f596s;
    public final View t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f597u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f598v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f599w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ImageView f600x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final View f601y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public p f602z;

    public static class SearchAutoComplete extends androidx.appcompat.widget.d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f603e;
        public SearchView f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f604g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final a f605h;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                SearchAutoComplete searchAutoComplete = SearchAutoComplete.this;
                if (searchAutoComplete.f604g) {
                    ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
                    searchAutoComplete.f604g = false;
                }
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet, 0);
            this.f605h = new a();
            this.f603e = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i5 = configuration.screenWidthDp;
            int i6 = configuration.screenHeightDp;
            if (i5 >= 960 && i6 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i5 >= 600) {
                return FtdiSerialDriver.FtdiSerialPort.FTDI_DEVICE_IN_REQTYPE;
            }
            if (i5 < 640 || i6 < 480) {
                return 160;
            }
            return FtdiSerialDriver.FtdiSerialPort.FTDI_DEVICE_IN_REQTYPE;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f603e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.d, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f604g) {
                a aVar = this.f605h;
                removeCallbacks(aVar);
                post(aVar);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i5, KeyEvent keyEvent) {
            if (i5 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i5, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z5) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            a aVar = this.f605h;
            if (!z5) {
                this.f604g = false;
                removeCallbacks(aVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f604g = true;
                    return;
                }
                this.f604g = false;
                removeCallbacks(aVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i5) {
            super.setThreshold(i5);
            this.f603e = i5;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                setInputMethodMode(1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            n nVar = SearchView.f586h0;
            nVar.getClass();
            n.a();
            Method method = nVar.f619c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z5, int i5, Rect rect) {
            super.onFocusChanged(z5, i5, rect);
            SearchView searchView = this.f;
            searchView.w(searchView.O);
            searchView.post(searchView.f591e0);
            if (searchView.f594q.hasFocus()) {
                searchView.l();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z5) {
            super.onWindowFocusChanged(z5);
            if (z5 && this.f.hasFocus() && getVisibility() == 0) {
                boolean z6 = true;
                this.f604g = true;
                Context context = getContext();
                n nVar = SearchView.f586h0;
                if (context.getResources().getConfiguration().orientation != 2) {
                    z6 = false;
                }
                if (z6) {
                    a();
                }
            }
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
            SearchView searchView = SearchView.this;
            Editable text = searchView.f594q.getText();
            searchView.W = text;
            boolean z5 = !TextUtils.isEmpty(text);
            searchView.v(z5);
            boolean z6 = !z5;
            int i8 = 8;
            if (searchView.V && !searchView.O && z6) {
                searchView.f598v.setVisibility(8);
                i8 = 0;
            }
            searchView.f600x.setVisibility(i8);
            searchView.r();
            searchView.u();
            charSequence.toString();
            searchView.getClass();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SearchView.this.s();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            k0.a aVar = SearchView.this.P;
            if (aVar instanceof t0) {
                aVar.c(null);
            }
        }
    }

    public class d implements View.OnFocusChangeListener {
        public d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z5) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.L;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z5);
            }
        }
    }

    public class e implements View.OnLayoutChangeListener {
        public e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
            SearchView searchView = SearchView.this;
            View view2 = searchView.f601y;
            if (view2.getWidth() > 1) {
                Resources resources = searchView.getContext().getResources();
                int paddingLeft = searchView.f596s.getPaddingLeft();
                Rect rect = new Rect();
                boolean zA = g1.a(searchView);
                int dimensionPixelSize = searchView.N ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
                SearchAutoComplete searchAutoComplete = searchView.f594q;
                searchAutoComplete.getDropDownBackground().getPadding(rect);
                searchAutoComplete.setDropDownHorizontalOffset(zA ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
                searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SearchView searchView = SearchView.this;
            ImageView imageView = searchView.f597u;
            SearchAutoComplete searchAutoComplete = searchView.f594q;
            if (view == imageView) {
                searchView.w(false);
                searchAutoComplete.requestFocus();
                searchAutoComplete.setImeVisibility(true);
                View.OnClickListener onClickListener = searchView.M;
                if (onClickListener != null) {
                    onClickListener.onClick(searchView);
                    return;
                }
                return;
            }
            if (view == searchView.f599w) {
                searchView.m();
                return;
            }
            if (view == searchView.f598v) {
                searchView.q();
                return;
            }
            if (view != searchView.f600x) {
                if (view == searchAutoComplete) {
                    searchView.l();
                    return;
                }
                return;
            }
            SearchableInfo searchableInfo = searchView.f589c0;
            if (searchableInfo == null) {
                return;
            }
            try {
                if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                        searchView.getContext().startActivity(searchView.k(searchView.J, searchableInfo));
                    }
                } else {
                    Intent intent = new Intent(searchView.I);
                    ComponentName searchActivity = searchableInfo.getSearchActivity();
                    intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                    searchView.getContext().startActivity(intent);
                }
            } catch (ActivityNotFoundException unused) {
                Log.w("SearchView", "Could not find voice search activity");
            }
        }
    }

    public class g implements View.OnKeyListener {
        public g() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i5, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f589c0 == null) {
                return false;
            }
            SearchAutoComplete searchAutoComplete = searchView.f594q;
            if (!searchAutoComplete.isPopupShowing() || searchAutoComplete.getListSelection() == -1) {
                if ((TextUtils.getTrimmedLength(searchAutoComplete.getText()) == 0) || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i5 != 66) {
                    return false;
                }
                view.cancelLongPress();
                searchView.getContext().startActivity(searchView.j("android.intent.action.SEARCH", null, null, searchAutoComplete.getText().toString()));
                return true;
            }
            if (searchView.f589c0 == null || searchView.P == null || keyEvent.getAction() != 0 || !keyEvent.hasNoModifiers()) {
                return false;
            }
            if (i5 == 66 || i5 == 84 || i5 == 61) {
                searchView.n(searchAutoComplete.getListSelection());
            } else {
                if (i5 != 21 && i5 != 22) {
                    if (i5 != 19) {
                        return false;
                    }
                    searchAutoComplete.getListSelection();
                    return false;
                }
                searchAutoComplete.setSelection(i5 == 21 ? 0 : searchAutoComplete.length());
                searchAutoComplete.setListSelection(0);
                searchAutoComplete.clearListSelection();
                searchAutoComplete.a();
            }
            return true;
        }
    }

    public class h implements TextView.OnEditorActionListener {
        public h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
            SearchView.this.q();
            return true;
        }
    }

    public class i implements AdapterView.OnItemClickListener {
        public i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
            SearchView.this.n(i5);
        }
    }

    public class j implements AdapterView.OnItemSelectedListener {
        public j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j5) {
            SearchView.this.o(i5);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public interface k {
    }

    public interface l {
    }

    public interface m {
    }

    public static class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f619c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        public n() {
            this.f617a = null;
            this.f618b = null;
            this.f619c = null;
            a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f617a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f618b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f619c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        public static void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }
    }

    public static class o extends l0.a {
        public static final Parcelable.Creator<o> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f620d;

        public class a implements Parcelable.ClassLoaderCreator<o> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new o(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i5) {
                return new o[i5];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final o createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new o(parcel, classLoader);
            }
        }

        public o(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f620d = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public o(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f620d + "}";
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeParcelable(this.f3800a, i5);
            parcel.writeValue(Boolean.valueOf(this.f620d));
        }
    }

    static {
        f586h0 = Build.VERSION.SDK_INT < 29 ? new n() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f594q;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.T = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f594q;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.T = false;
    }

    public int getImeOptions() {
        return this.f594q.getImeOptions();
    }

    public int getInputType() {
        return this.f594q.getInputType();
    }

    public int getMaxWidth() {
        return this.U;
    }

    public CharSequence getQuery() {
        return this.f594q.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.R;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f589c0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.K : getContext().getText(this.f589c0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.H;
    }

    public int getSuggestionRowLayout() {
        return this.G;
    }

    public k0.a getSuggestionsAdapter() {
        return this.P;
    }

    public final Intent j(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.W);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f590d0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f589c0.getSearchActivity());
        return intent;
    }

    public final Intent k(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f590d0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void m() {
        SearchAutoComplete searchAutoComplete = this.f594q;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText(GcodePreprocessorUtils.EMPTY);
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.N) {
            clearFocus();
            w(true);
        }
    }

    @Override // h.b
    public final void onActionViewExpanded() {
        if (this.f587a0) {
            return;
        }
        this.f587a0 = true;
        SearchAutoComplete searchAutoComplete = this.f594q;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f588b0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText(GcodePreprocessorUtils.EMPTY);
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f591e0);
        post(this.f592f0);
        super.onDetachedFromWindow();
    }

    public final void p(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void r() {
        boolean z5 = true;
        boolean z6 = !TextUtils.isEmpty(this.f594q.getText());
        if (!z6 && (!this.N || this.f587a0)) {
            z5 = false;
        }
        int i5 = z5 ? 0 : 8;
        ImageView imageView = this.f599w;
        imageView.setVisibility(i5);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(z6 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void s() {
        int[] iArr = this.f594q.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f596s.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.t.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public void setAppSearchData(Bundle bundle) {
        this.f590d0 = bundle;
    }

    public void setIconifiedByDefault(boolean z5) {
        if (this.N == z5) {
            return;
        }
        this.N = z5;
        w(z5);
        t();
    }

    public void setImeOptions(int i5) {
        this.f594q.setImeOptions(i5);
    }

    public void setInputType(int i5) {
        this.f594q.setInputType(i5);
    }

    public void setMaxWidth(int i5) {
        this.U = i5;
        requestLayout();
    }

    public void setOnCloseListener(k kVar) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.L = onFocusChangeListener;
    }

    public void setOnQueryTextListener(l lVar) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.M = onClickListener;
    }

    public void setOnSuggestionListener(m mVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.R = charSequence;
        t();
    }

    public void setSuggestionsAdapter(k0.a aVar) {
        this.P = aVar;
        this.f594q.setAdapter(aVar);
    }

    public static class p extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rect f623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Rect f624d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f625e;
        public boolean f;

        @Override // android.view.TouchDelegate
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z5;
            float width;
            int height;
            boolean z6;
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z7 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z6 = this.f;
                    if (z6 && !this.f624d.contains(x5, y5)) {
                        z7 = z6;
                        z5 = false;
                    }
                } else {
                    if (action == 3) {
                        z6 = this.f;
                        this.f = false;
                    }
                    z5 = true;
                    z7 = false;
                }
                z7 = z6;
                z5 = true;
            } else {
                if (this.f622b.contains(x5, y5)) {
                    this.f = true;
                    z5 = true;
                }
                z5 = true;
                z7 = false;
            }
            if (!z7) {
                return false;
            }
            Rect rect = this.f623c;
            View view = this.f621a;
            if (!z5 || rect.contains(x5, y5)) {
                width = x5 - rect.left;
                height = y5 - rect.top;
            } else {
                width = view.getWidth() / 2;
                height = view.getHeight() / 2;
            }
            motionEvent.setLocation(width, height);
            return view.dispatchTouchEvent(motionEvent);
        }

        public p(Rect rect, Rect rect2, SearchAutoComplete searchAutoComplete) {
            super(rect, searchAutoComplete);
            int scaledTouchSlop = ViewConfiguration.get(searchAutoComplete.getContext()).getScaledTouchSlop();
            this.f625e = scaledTouchSlop;
            Rect rect3 = new Rect();
            this.f622b = rect3;
            Rect rect4 = new Rect();
            this.f624d = rect4;
            Rect rect5 = new Rect();
            this.f623c = rect5;
            rect3.set(rect);
            rect4.set(rect);
            int i5 = -scaledTouchSlop;
            rect4.inset(i5, i5);
            rect5.set(rect2);
            this.f621a = searchAutoComplete;
        }
    }

    public SearchView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.A = new Rect();
        this.B = new Rect();
        this.C = new int[2];
        this.D = new int[2];
        this.f591e0 = new b();
        this.f592f0 = new c();
        this.f593g0 = new WeakHashMap<>();
        f fVar = new f();
        g gVar = new g();
        h hVar = new h();
        i iVar = new i();
        j jVar = new j();
        a aVar = new a();
        z0 z0Var = new z0(context, context.obtainStyledAttributes(attributeSet, c.a.t, i5, 0));
        LayoutInflater.from(context).inflate(z0Var.i(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f594q = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f595r = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f596s = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.t = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f597u = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f598v = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f599w = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f600x = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.E = imageView5;
        Drawable drawableE = z0Var.e(10);
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        viewFindViewById.setBackground(drawableE);
        viewFindViewById2.setBackground(z0Var.e(14));
        imageView.setImageDrawable(z0Var.e(13));
        imageView2.setImageDrawable(z0Var.e(7));
        imageView3.setImageDrawable(z0Var.e(4));
        imageView4.setImageDrawable(z0Var.e(16));
        imageView5.setImageDrawable(z0Var.e(13));
        this.F = z0Var.e(12);
        c1.a(getResources().getString(R.string.abc_searchview_description_search), imageView);
        this.G = z0Var.i(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.H = z0Var.i(5, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(aVar);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(gVar);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(z0Var.a(8, true));
        int iD = z0Var.d(1, -1);
        if (iD != -1) {
            setMaxWidth(iD);
        }
        this.K = z0Var.k(6);
        this.R = z0Var.k(11);
        int iH = z0Var.h(3, -1);
        if (iH != -1) {
            setImeOptions(iH);
        }
        int iH2 = z0Var.h(2, -1);
        if (iH2 != -1) {
            setInputType(iH2);
        }
        setFocusable(z0Var.a(0, true));
        z0Var.n();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.I = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.J = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f601y = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        w(this.N);
        t();
    }

    public final void l() {
        int i5 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f594q;
        if (i5 >= 29) {
            searchAutoComplete.refreshAutoCompleteResults();
            return;
        }
        n nVar = f586h0;
        nVar.getClass();
        n.a();
        Method method = nVar.f617a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused) {
            }
        }
        nVar.getClass();
        n.a();
        Method method2 = nVar.f618b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    public final void n(int i5) {
        int position;
        String strI;
        Cursor cursor = this.P.f3546d;
        if (cursor != null && cursor.moveToPosition(i5)) {
            Intent intentJ = null;
            try {
                int i6 = t0.f910y;
                String strI2 = t0.i(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strI2 == null) {
                    strI2 = this.f589c0.getSuggestIntentAction();
                }
                if (strI2 == null) {
                    strI2 = "android.intent.action.SEARCH";
                }
                String strI3 = t0.i(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strI3 == null) {
                    strI3 = this.f589c0.getSuggestIntentData();
                }
                if (strI3 != null && (strI = t0.i(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strI3 = strI3 + "/" + Uri.encode(strI);
                }
                intentJ = j(strI2, strI3 == null ? null : Uri.parse(strI3), t0.i(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), t0.i(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e5) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e5);
            }
            if (intentJ != null) {
                try {
                    getContext().startActivity(intentJ);
                } catch (RuntimeException e6) {
                    Log.e("SearchView", "Failed launch activity: " + intentJ, e6);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f594q;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void o(int i5) {
        String strD;
        Editable text = this.f594q.getText();
        Cursor cursor = this.P.f3546d;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i5) || (strD = this.P.d(cursor)) == null) {
            setQuery(text);
        } else {
            setQuery(strD);
        }
    }

    @Override // h.b
    public final void onActionViewCollapsed() {
        SearchAutoComplete searchAutoComplete = this.f594q;
        searchAutoComplete.setText(GcodePreprocessorUtils.EMPTY);
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.W = GcodePreprocessorUtils.EMPTY;
        clearFocus();
        w(true);
        searchAutoComplete.setImeOptions(this.f588b0);
        this.f587a0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // androidx.appcompat.widget.k0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i5, int i6) {
        int preferredWidth;
        int mode;
        if (this.O) {
            super.onMeasure(i5, i6);
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size = this.U;
                if (size <= 0) {
                    size = getPreferredWidth();
                }
            } else if (mode2 == 1073741824 && (preferredWidth = this.U) > 0) {
            }
            mode = View.MeasureSpec.getMode(i6);
            int size2 = View.MeasureSpec.getSize(i6);
            if (mode != Integer.MIN_VALUE) {
                size2 = Math.min(getPreferredHeight(), size2);
            } else if (mode == 0) {
                size2 = getPreferredHeight();
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        preferredWidth = this.U;
        if (preferredWidth <= 0) {
            preferredWidth = getPreferredWidth();
        }
        size = Math.min(preferredWidth, size);
        mode = View.MeasureSpec.getMode(i6);
        int size22 = View.MeasureSpec.getSize(i6);
        if (mode != Integer.MIN_VALUE) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size22, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof o)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        o oVar = (o) parcelable;
        super.onRestoreInstanceState(oVar.f3800a);
        w(oVar.f620d);
        requestLayout();
    }

    public final void q() {
        SearchAutoComplete searchAutoComplete = this.f594q;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f589c0 != null) {
            getContext().startActivity(j("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i5, Rect rect) {
        if (this.T || !isFocusable()) {
            return false;
        }
        if (this.O) {
            return super.requestFocus(i5, rect);
        }
        boolean zRequestFocus = this.f594q.requestFocus(i5, rect);
        if (zRequestFocus) {
            w(false);
        }
        return zRequestFocus;
    }

    public void setIconified(boolean z5) {
        if (z5) {
            m();
            return;
        }
        w(false);
        SearchAutoComplete searchAutoComplete = this.f594q;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.M;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setQueryRefinementEnabled(boolean z5) {
        this.S = z5;
        k0.a aVar = this.P;
        if (aVar instanceof t0) {
            ((t0) aVar).f915q = z5 ? 2 : 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f589c0 = searchableInfo;
        SearchAutoComplete searchAutoComplete = this.f594q;
        boolean z5 = true;
        Intent intent = null;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f589c0.getImeOptions());
            int inputType = this.f589c0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f589c0.getSuggestAuthority() != null) {
                    inputType = inputType | 65536 | 524288;
                }
            }
            searchAutoComplete.setInputType(inputType);
            k0.a aVar = this.P;
            if (aVar != null) {
                aVar.c(null);
            }
            if (this.f589c0.getSuggestAuthority() != null) {
                t0 t0Var = new t0(getContext(), this, this.f589c0, this.f593g0);
                this.P = t0Var;
                searchAutoComplete.setAdapter(t0Var);
                ((t0) this.P).f915q = this.S ? 2 : 1;
            }
            t();
        }
        SearchableInfo searchableInfo2 = this.f589c0;
        if (searchableInfo2 == null || !searchableInfo2.getVoiceSearchEnabled()) {
            z5 = false;
        } else {
            if (this.f589c0.getVoiceSearchLaunchWebSearch()) {
                intent = this.I;
            } else if (this.f589c0.getVoiceSearchLaunchRecognizer()) {
                intent = this.J;
            }
            if (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) {
            }
        }
        this.V = z5;
        if (z5) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        w(this.O);
    }

    public void setSubmitButtonEnabled(boolean z5) {
        this.Q = z5;
        w(this.O);
    }

    public final void u() {
        int i5 = 0;
        if (!((this.Q || this.V) && !this.O) || (this.f598v.getVisibility() != 0 && this.f600x.getVisibility() != 0)) {
            i5 = 8;
        }
        this.t.setVisibility(i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z5) {
        int i5;
        boolean z6 = this.Q;
        if (z6) {
            i5 = 0;
            if (!((z6 || this.V) && !this.O) || !hasFocus() || (!z5 && this.V)) {
                i5 = 8;
            }
        }
        this.f598v.setVisibility(i5);
    }

    public final void w(boolean z5) {
        this.O = z5;
        int i5 = 8;
        int i6 = z5 ? 0 : 8;
        boolean z6 = !TextUtils.isEmpty(this.f594q.getText());
        this.f597u.setVisibility(i6);
        v(z6);
        this.f595r.setVisibility(z5 ? 8 : 0);
        ImageView imageView = this.E;
        imageView.setVisibility((imageView.getDrawable() == null || this.N) ? 8 : 0);
        r();
        boolean z7 = !z6;
        if (this.V && !this.O && z7) {
            this.f598v.setVisibility(8);
            i5 = 0;
        }
        this.f600x.setVisibility(i5);
        u();
    }

    @Override // androidx.appcompat.widget.k0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        if (z5) {
            SearchAutoComplete searchAutoComplete = this.f594q;
            int[] iArr = this.C;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.D;
            getLocationInWindow(iArr2);
            int i9 = iArr[1] - iArr2[1];
            int i10 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i10;
            int height = searchAutoComplete.getHeight() + i9;
            Rect rect = this.A;
            rect.set(i10, i9, width, height);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = i8 - i6;
            Rect rect2 = this.B;
            rect2.set(i11, 0, i12, i13);
            p pVar = this.f602z;
            if (pVar == null) {
                p pVar2 = new p(rect2, rect, searchAutoComplete);
                this.f602z = pVar2;
                setTouchDelegate(pVar2);
            } else {
                pVar.f622b.set(rect2);
                Rect rect3 = pVar.f624d;
                rect3.set(rect2);
                int i14 = -pVar.f625e;
                rect3.inset(i14, i14);
                pVar.f623c.set(rect);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        o oVar = new o(super.onSaveInstanceState());
        oVar.f620d = this.O;
        return oVar;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z5) {
        super.onWindowFocusChanged(z5);
        post(this.f591e0);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void t() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = GcodePreprocessorUtils.EMPTY;
        }
        boolean z5 = this.N;
        SearchAutoComplete searchAutoComplete = this.f594q;
        CharSequence charSequence2 = charSequence;
        if (z5) {
            Drawable drawable = this.F;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }
}

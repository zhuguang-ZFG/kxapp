package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class t0 extends k0.c implements View.OnClickListener {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f910y = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SearchView f911l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SearchableInfo f912m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Context f913n;
    public final WeakHashMap<String, Drawable.ConstantState> o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f914p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f915q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ColorStateList f916r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f917s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f918u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f919v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f920w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f921x;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f925d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f926e;

        public a(View view) {
            this.f922a = (TextView) view.findViewById(R.id.text1);
            this.f923b = (TextView) view.findViewById(R.id.text2);
            this.f924c = (ImageView) view.findViewById(R.id.icon1);
            this.f925d = (ImageView) view.findViewById(R.id.icon2);
            this.f926e = (ImageView) view.findViewById(com.kvenjoy.kdraw.R.id.edit_query);
        }
    }

    public t0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout());
        this.f915q = 1;
        this.f917s = -1;
        this.t = -1;
        this.f918u = -1;
        this.f919v = -1;
        this.f920w = -1;
        this.f921x = -1;
        this.f911l = searchView;
        this.f912m = searchableInfo;
        this.f914p = searchView.getSuggestionCommitIconResId();
        this.f913n = context;
        this.o = weakHashMap;
    }

    public static String i(Cursor cursor, int i5) {
        if (i5 == -1) {
            return null;
        }
        try {
            return cursor.getString(i5);
        } catch (Exception e5) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e5);
            return null;
        }
    }

    @Override // k0.a
    public final void c(Cursor cursor) {
        try {
            super.c(cursor);
            if (cursor != null) {
                this.f917s = cursor.getColumnIndex("suggest_text_1");
                this.t = cursor.getColumnIndex("suggest_text_2");
                this.f918u = cursor.getColumnIndex("suggest_text_2_url");
                this.f919v = cursor.getColumnIndex("suggest_icon_1");
                this.f920w = cursor.getColumnIndex("suggest_icon_2");
                this.f921x = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e5) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e5);
        }
    }

    @Override // k0.a
    public final String d(Cursor cursor) {
        String strI;
        String strI2;
        if (cursor == null) {
            return null;
        }
        String strI3 = i(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strI3 != null) {
            return strI3;
        }
        SearchableInfo searchableInfo = this.f912m;
        if (searchableInfo.shouldRewriteQueryFromData() && (strI2 = i(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strI2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (strI = i(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strI;
    }

    public final Drawable f(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f913n.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    public final Cursor h(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query(GcodePreprocessorUtils.EMPTY).fragment(GcodePreprocessorUtils.EMPTY);
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f913n.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr, null);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f911l.p((CharSequence) tag);
        }
    }

    @Override // k0.a
    public final void b(View view, Cursor cursor) throws FileNotFoundException {
        Drawable drawableG;
        String string;
        Drawable drawable;
        ActivityInfo activityInfo;
        int iconResource;
        CharSequence charSequenceI;
        a aVar = (a) view.getTag();
        int i5 = this.f921x;
        int i6 = i5 != -1 ? cursor.getInt(i5) : 0;
        TextView textView = aVar.f922a;
        if (textView != null) {
            String strI = i(cursor, this.f917s);
            textView.setText(strI);
            textView.setVisibility(TextUtils.isEmpty(strI) ? 8 : 0);
        }
        Context context = this.f913n;
        TextView textView2 = aVar.f923b;
        if (textView2 != null) {
            String strI2 = i(cursor, this.f918u);
            if (strI2 != null) {
                if (this.f916r == null) {
                    TypedValue typedValue = new TypedValue();
                    context.getTheme().resolveAttribute(com.kvenjoy.kdraw.R.attr.textColorSearchUrl, typedValue, true);
                    this.f916r = context.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strI2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f916r, null), 0, strI2.length(), 33);
                charSequenceI = spannableString;
            } else {
                charSequenceI = i(cursor, this.t);
            }
            if (TextUtils.isEmpty(charSequenceI)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(charSequenceI);
            textView2.setVisibility(TextUtils.isEmpty(charSequenceI) ? 8 : 0);
        }
        ImageView imageView = aVar.f924c;
        if (imageView != null) {
            int i7 = this.f919v;
            if (i7 == -1) {
                drawableG = null;
            } else {
                drawableG = g(cursor.getString(i7));
                if (drawableG == null) {
                    ComponentName searchActivity = this.f912m.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.o;
                    if (weakHashMap.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = weakHashMap.get(strFlattenToShortString);
                        drawableG = constantState == null ? null : constantState.newDrawable(context.getResources());
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            iconResource = activityInfo.getIconResource();
                        } catch (PackageManager.NameNotFoundException e5) {
                            string = e5.toString();
                        }
                        if (iconResource != 0) {
                            drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                            if (drawable == null) {
                                string = "Invalid icon resource " + iconResource + " for " + searchActivity.flattenToShortString();
                                Log.w("SuggestionsAdapter", string);
                                drawable = null;
                            }
                        } else {
                            drawable = null;
                        }
                        weakHashMap.put(strFlattenToShortString, drawable == null ? null : drawable.getConstantState());
                        drawableG = drawable;
                    }
                    if (drawableG == null) {
                        drawableG = context.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(drawableG);
            if (drawableG == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableG.setVisible(false, false);
                drawableG.setVisible(true, false);
            }
        }
        ImageView imageView2 = aVar.f925d;
        if (imageView2 != null) {
            int i8 = this.f920w;
            Drawable drawableG2 = i8 == -1 ? null : g(cursor.getString(i8));
            imageView2.setImageDrawable(drawableG2);
            if (drawableG2 == null) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                drawableG2.setVisible(false, false);
                drawableG2.setVisible(true, false);
            }
        }
        int i9 = this.f915q;
        ImageView imageView3 = aVar.f926e;
        if (i9 != 2 && (i9 != 1 || (i6 & 1) == 0)) {
            imageView3.setVisibility(8);
            return;
        }
        imageView3.setVisibility(0);
        imageView3.setTag(textView.getText());
        imageView3.setOnClickListener(this);
    }

    @Override // k0.a
    public final View e(ViewGroup viewGroup) {
        View viewInflate = this.f3555k.inflate(this.f3553i, viewGroup, false);
        viewInflate.setTag(new a(viewInflate));
        ((ImageView) viewInflate.findViewById(com.kvenjoy.kdraw.R.id.edit_query)).setImageResource(this.f914p);
        return viewInflate;
    }

    public final Drawable g(String str) throws FileNotFoundException {
        WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.o;
        Context context = this.f913n;
        Drawable drawableF = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i5 = Integer.parseInt(str);
                String str2 = "android.resource://" + context.getPackageName() + "/" + i5;
                Drawable.ConstantState constantState = weakHashMap.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Object obj = x.a.f5997a;
                Drawable drawable = context.getDrawable(i5);
                if (drawable != null) {
                    weakHashMap.put(str2, drawable.getConstantState());
                }
                return drawable;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: ".concat(str));
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = weakHashMap.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableF = f(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            drawableF = Drawable.createFromStream(inputStreamOpenInputStream, null);
                        } finally {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e5) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e5);
                            }
                        }
                    }
                } catch (FileNotFoundException e6) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e6.getMessage());
                }
                if (drawableF != null) {
                    weakHashMap.put(str, drawableF.getConstantState());
                }
            }
        }
        return drawableF;
    }

    @Override // k0.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i5, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i5, view, viewGroup);
        } catch (RuntimeException e5) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e5);
            View viewInflate = this.f3555k.inflate(this.f3554j, viewGroup, false);
            if (viewInflate != null) {
                ((a) viewInflate.getTag()).f922a.setText(e5.toString());
            }
            return viewInflate;
        }
    }

    @Override // k0.a, android.widget.Adapter
    public final View getView(int i5, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i5, view, viewGroup);
        } catch (RuntimeException e5) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e5);
            View viewE = e(viewGroup);
            ((a) viewE.getTag()).f922a.setText(e5.toString());
            return viewE;
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        Bundle extras;
        super.notifyDataSetChanged();
        Cursor cursor = this.f3546d;
        if (cursor != null) {
            extras = cursor.getExtras();
        } else {
            extras = null;
        }
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        Bundle extras;
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f3546d;
        if (cursor != null) {
            extras = cursor.getExtras();
        } else {
            extras = null;
        }
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }
}

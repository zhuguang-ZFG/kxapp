package k0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import k0.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k0.b f3549h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3545c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Cursor f3546d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3544a = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3547e = -1;
    public C0051a f = new C0051a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f3548g = new b();

    /* JADX INFO: renamed from: k0.a$a, reason: collision with other inner class name */
    public class C0051a extends ContentObserver {
        public C0051a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z5) {
            Cursor cursor;
            a aVar = a.this;
            if (!aVar.f3545c || (cursor = aVar.f3546d) == null || cursor.isClosed()) {
                return;
            }
            aVar.f3544a = aVar.f3546d.requery();
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            a aVar = a.this;
            aVar.f3544a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            a aVar = a.this;
            aVar.f3544a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public abstract void b(View view, Cursor cursor);

    public abstract String d(Cursor cursor);

    public abstract View e(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f3544a || (cursor = this.f3546d) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f3549h == null) {
            this.f3549h = new k0.b(this);
        }
        return this.f3549h;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i5) {
        Cursor cursor;
        if (!this.f3544a || (cursor = this.f3546d) == null) {
            return null;
        }
        cursor.moveToPosition(i5);
        return this.f3546d;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i5) {
        Cursor cursor;
        if (this.f3544a && (cursor = this.f3546d) != null && cursor.moveToPosition(i5)) {
            return this.f3546d.getLong(this.f3547e);
        }
        return 0L;
    }

    public void c(Cursor cursor) {
        Cursor cursor2 = this.f3546d;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0051a c0051a = this.f;
                if (c0051a != null) {
                    cursor2.unregisterContentObserver(c0051a);
                }
                b bVar = this.f3548g;
                if (bVar != null) {
                    cursor2.unregisterDataSetObserver(bVar);
                }
            }
            this.f3546d = cursor;
            if (cursor != null) {
                C0051a c0051a2 = this.f;
                if (c0051a2 != null) {
                    cursor.registerContentObserver(c0051a2);
                }
                b bVar2 = this.f3548g;
                if (bVar2 != null) {
                    cursor.registerDataSetObserver(bVar2);
                }
                this.f3547e = cursor.getColumnIndexOrThrow("_id");
                this.f3544a = true;
                notifyDataSetChanged();
            } else {
                this.f3547e = -1;
                this.f3544a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i5, View view, ViewGroup viewGroup) {
        if (!this.f3544a) {
            return null;
        }
        this.f3546d.moveToPosition(i5);
        if (view == null) {
            c cVar = (c) this;
            view = cVar.f3555k.inflate(cVar.f3554j, viewGroup, false);
        }
        b(view, this.f3546d);
        return view;
    }

    @Override // android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        if (!this.f3544a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f3546d.moveToPosition(i5)) {
            throw new IllegalStateException(androidx.activity.b.i("couldn't move cursor to position ", i5));
        }
        if (view == null) {
            view = e(viewGroup);
        }
        b(view, this.f3546d);
        return view;
    }

    public a(Context context) {
    }
}

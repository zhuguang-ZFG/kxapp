package k0;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.t0;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3552a;

    public interface a {
    }

    public b(a aVar) {
        this.f3552a = aVar;
    }

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((t0) this.f3552a).d((Cursor) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    @Override // android.widget.Filter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String string;
        Cursor cursorH;
        t0 t0Var = (t0) this.f3552a;
        if (charSequence == null) {
            string = GcodePreprocessorUtils.EMPTY;
        } else {
            t0Var.getClass();
            string = charSequence.toString();
        }
        SearchView searchView = t0Var.f911l;
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursorH = t0Var.h(t0Var.f912m, string);
                if (cursorH != null) {
                    cursorH.getCount();
                }
            } catch (RuntimeException e5) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e5);
            }
        } else {
            cursorH = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorH != null) {
            filterResults.count = cursorH.getCount();
            filterResults.values = cursorH;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        a aVar = this.f3552a;
        Cursor cursor = ((k0.a) aVar).f3546d;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((t0) aVar).c((Cursor) obj);
    }
}

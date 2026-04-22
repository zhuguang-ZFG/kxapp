package com.kvenjoy.kdraw.grid;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.kvenjoy.kdraw.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GridAdapter extends BaseAdapter {
    private final Context context;
    private final List<String> list = new ArrayList();
    private int selectedIndex = -1;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.grid.GridAdapter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class Holder {
        private TextView tvText;

        private Holder() {
        }

        public /* synthetic */ Holder(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public GridAdapter(Context context, String[][] strArr, int i5, int i6) {
        this.context = context;
        for (int i7 = 0; i7 < i6; i7++) {
            this.list.addAll(Arrays.asList(strArr[i7]));
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i5) {
        return this.list.get(i5);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        return 0L;
    }

    public int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override // android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        Holder holder;
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(R.layout.layout_grid_item, viewGroup, false);
            holder = new Holder(null);
            holder.tvText = (TextView) view.findViewById(R.id.tvContent);
            view.setTag(holder);
        } else {
            holder = (Holder) view.getTag();
        }
        holder.tvText.setText(this.list.get(i5));
        return view;
    }

    public void setSelectedIndex(int i5) {
        this.selectedIndex = i5;
    }

    public void setText(int i5, String str) {
        this.list.set(i5, str);
        notifyDataSetChanged();
    }
}

package com.kvenjoy.kdraw.editor;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.draw.PathView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CharAdapter extends BaseAdapter {
    private int cols;
    private final Context context;
    private int fontSize;
    private final List<com.kvenjoy.drawsoft.lib.font.a> displayItems = new ArrayList();
    private final List<com.kvenjoy.drawsoft.lib.font.a> items = new ArrayList();
    private String filterChars = null;

    public static class Holder {
        private PathView pathView;
        private TextView textView;
    }

    public CharAdapter(Context context) {
        this.context = context;
    }

    public void add(com.kvenjoy.drawsoft.lib.font.a aVar) {
        this.items.add(aVar);
    }

    public void addAll(Collection<com.kvenjoy.drawsoft.lib.font.a> collection) {
        this.items.addAll(collection);
    }

    public void clear() {
        Iterator<com.kvenjoy.drawsoft.lib.font.a> it = this.items.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        this.items.clear();
        filter(this.filterChars);
    }

    public boolean containers(char c6) {
        return containers(String.valueOf(c6));
    }

    public boolean containers(String str) {
        return getItem(str) != null;
    }

    public void filter(String str) {
        this.filterChars = str;
        this.displayItems.clear();
        if (TextUtils.isEmpty(str)) {
            this.displayItems.addAll(this.items);
        } else {
            int i5 = 0;
            if (str.contains(" ")) {
                String[] strArrSplit = str.split(" ");
                int length = strArrSplit.length;
                while (i5 < length) {
                    com.kvenjoy.drawsoft.lib.font.a item = getItem(strArrSplit[i5]);
                    if (item != null && !this.displayItems.contains(item)) {
                        this.displayItems.add(item);
                    }
                    i5++;
                }
            } else {
                while (i5 < str.length()) {
                    com.kvenjoy.drawsoft.lib.font.a item2 = getItem(String.valueOf(str.charAt(i5)));
                    if (item2 != null && !this.displayItems.contains(item2)) {
                        this.displayItems.add(item2);
                    }
                    i5++;
                }
                com.kvenjoy.drawsoft.lib.font.a item3 = getItem(str);
                if (item3 != null && !this.displayItems.contains(item3)) {
                    this.displayItems.add(item3);
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.displayItems.size();
    }

    public com.kvenjoy.drawsoft.lib.font.a getItem(String str) {
        for (com.kvenjoy.drawsoft.lib.font.a aVar : this.items) {
            if (aVar.f2508a.equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i5) {
        return this.displayItems.get(i5);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        Holder holder;
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(R.layout.layout_char_item, viewGroup, false);
            holder = new Holder();
            holder.pathView = (PathView) view.findViewById(R.id.pathView);
            holder.textView = (TextView) view.findViewById(R.id.textView);
            view.setTag(holder);
        } else {
            holder = (Holder) view.getTag();
        }
        com.kvenjoy.drawsoft.lib.font.a aVar = (com.kvenjoy.drawsoft.lib.font.a) getItem(i5);
        aVar.f2514h = i5;
        holder.pathView.setPath(aVar.e(), this.fontSize);
        holder.textView.setText(String.valueOf(aVar.f2508a));
        int i6 = (i5 / this.cols) % 2;
        int i7 = i5 % 2;
        holder.pathView.setBgColor((i6 != 0 ? i7 == 0 : i7 != 0) ? -1118482 : -1);
        return view;
    }

    public void importItems(Collection<com.kvenjoy.drawsoft.lib.font.a> collection) {
        for (com.kvenjoy.drawsoft.lib.font.a aVar : collection) {
            boolean z5 = false;
            int i5 = 0;
            while (true) {
                if (i5 >= this.items.size()) {
                    break;
                }
                if (aVar.f2508a.equals(this.items.get(i5).f2508a)) {
                    this.items.set(i5, aVar);
                    z5 = true;
                    break;
                }
                i5++;
            }
            if (!z5) {
                this.items.add(aVar);
            }
        }
    }

    public void setFontSize(int i5) {
        this.fontSize = i5;
    }

    public void setNumColumns(int i5) {
        this.cols = i5;
    }
}

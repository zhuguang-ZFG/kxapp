package com.kvenjoy.kdraw.font;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.draw.PathView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FontAdapter extends BaseAdapter {
    private final Context context;
    private FontLocation location;
    private final List<com.kvenjoy.drawsoft.lib.font.c> fonts = new ArrayList();
    private int choosePos = -1;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.font.FontAdapter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class Holder {
        private ImageView ivSelected;
        private LinearLayout layout;
        private PathView preView;
        private TextView tvAuthor;
        private TextView tvDesc;
        private TextView tvName;

        private Holder() {
        }

        public /* synthetic */ Holder(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public FontAdapter(Context context) {
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$sort$0(com.kvenjoy.drawsoft.lib.font.c cVar, com.kvenjoy.drawsoft.lib.font.c cVar2) {
        Settings inst = Settings.getInst();
        boolean zIsFontSelected = inst.isFontSelected(cVar.fileName);
        return zIsFontSelected == inst.isFontSelected(cVar2.fileName) ? cVar.toString().compareTo(cVar2.toString()) : zIsFontSelected ? -1 : 1;
    }

    public void addItems(List<com.kvenjoy.drawsoft.lib.font.c> list) {
        this.fonts.addAll(list);
        notifyDataSetChanged();
        if (this.location == FontLocation.Internet) {
            Iterator<com.kvenjoy.drawsoft.lib.font.c> it = list.iterator();
            while (it.hasNext()) {
                ((NetGcodeFont) it.next()).setNotifiyAdapter(this);
            }
        }
    }

    public void clear() {
        Iterator<com.kvenjoy.drawsoft.lib.font.c> it = this.fonts.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        this.fonts.clear();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.fonts.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i5) {
        return this.fonts.get(i5);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        return 0L;
    }

    public FontLocation getLocation() {
        return this.location;
    }

    @Override // android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        Holder holder;
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(R.layout.layout_font_item, viewGroup, false);
            holder = new Holder(null);
            holder.preView = (PathView) view.findViewById(R.id.paintView);
            holder.tvName = (TextView) view.findViewById(R.id.tvName);
            holder.tvAuthor = (TextView) view.findViewById(R.id.tvAuthor);
            holder.tvDesc = (TextView) view.findViewById(R.id.tvDesc);
            holder.ivSelected = (ImageView) view.findViewById(R.id.ivSelected);
            holder.layout = (LinearLayout) view.findViewById(R.id.layoutBg);
            view.setTag(holder);
        } else {
            holder = (Holder) view.getTag();
        }
        com.kvenjoy.drawsoft.lib.font.c cVar = this.fonts.get(i5);
        holder.preView.clear();
        if (cVar instanceof NetGcodeFont) {
            Bitmap previewImage = ((NetGcodeFont) cVar).getPreviewImage();
            if (previewImage != null) {
                holder.preView.setImage(previewImage);
            }
        } else if (cVar.getSize() > 0 && !cVar.isBadFont) {
            holder.preView.setPath(cVar.getFirstChar().e(), cVar.fontSize);
        }
        String string = this.context.getString(R.string.font_list_item_name, cVar.name, Integer.valueOf(cVar.getSize()));
        holder.tvAuthor.setText(cVar.author);
        if (cVar.isBadFont) {
            holder.tvDesc.setText(R.string.bad_font);
        } else {
            holder.tvDesc.setText(cVar.desc);
        }
        holder.ivSelected.setVisibility(4);
        if (this.location == FontLocation.Local) {
            boolean zIsFontSelected = Settings.getInst().isFontSelected(cVar.fileName);
            if (zIsFontSelected) {
                string = string + "\n(" + this.context.getString(R.string.pri) + ":" + Settings.getInst().getSelectedFontLevel(cVar.fileName) + ")";
            }
            holder.ivSelected.setVisibility(zIsFontSelected ? 0 : 4);
        }
        holder.tvName.setText(string);
        if (this.choosePos == i5) {
            holder.layout.setBackgroundColor(this.context.getResources().getColor(android.R.color.holo_blue_dark));
        } else {
            holder.layout.setBackgroundColor(0);
        }
        return view;
    }

    public com.kvenjoy.drawsoft.lib.font.c remove(int i5) {
        com.kvenjoy.drawsoft.lib.font.c cVarRemove = this.fonts.remove(i5);
        cVarRemove.destroy();
        notifyDataSetChanged();
        return cVarRemove;
    }

    public void remove(com.kvenjoy.drawsoft.lib.font.c cVar) {
        this.fonts.remove(cVar);
        cVar.destroy();
        notifyDataSetChanged();
    }

    public void setChoosePos(int i5) {
        this.choosePos = i5;
        notifyDataSetChanged();
    }

    public void setLocation(FontLocation fontLocation) {
        if (this.location != fontLocation) {
            clear();
        }
        this.location = fontLocation;
        this.choosePos = -1;
    }

    public void sort() {
        Collections.sort(this.fonts, new com.kvenjoy.kdraw.fileBrowser.a(1));
        notifyDataSetChanged();
    }

    public boolean deleteFormDisk(com.kvenjoy.drawsoft.lib.font.c cVar) {
        boolean zE = a5.c.e(k2.b.f3558a.getFontFile(cVar));
        if (zE) {
            this.choosePos = -1;
            this.fonts.remove(cVar);
            cVar.destroy();
            notifyDataSetChanged();
            a5.c.e(new File(k2.b.f3558a.getGcodeFontsPath(), androidx.activity.b.m(new StringBuilder(), cVar.fileName, ".back")));
        }
        return zE;
    }
}

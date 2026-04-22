package com.kvenjoy.kdraw.fileBrowser;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.kvenjoy.kdraw.R;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FileAdapter extends BaseAdapter {
    private final FileBrowserDialog fileBrowserDialog;
    private String suffix;
    private final Comparator<FileItem> sortFiles = new a(0);
    private final List<FileItem> fileItems = new LinkedList();

    public static class Holder {
        ImageView ivIcon;
        TextView tvDesc;
        TextView tvName;
    }

    public FileAdapter(FileBrowserDialog fileBrowserDialog) {
        this.fileBrowserDialog = fileBrowserDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$0(FileItem fileItem, FileItem fileItem2) {
        if ((fileItem.isDir() && fileItem2.isDir()) || (!fileItem.isDir() && !fileItem2.isDir())) {
            return fileItem.toString().compareToIgnoreCase(fileItem2.toString());
        }
        if (fileItem.isDir()) {
            return -1;
        }
        return fileItem2.isDir() ? 1 : 0;
    }

    public void delete(int i5) {
        if (this.fileItems.remove(i5).getFile().delete()) {
            notifyDataSetChanged();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.fileItems.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i5) {
        return this.fileItems.get(i5);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        return 0L;
    }

    public void setFilter(String str) {
        this.suffix = str;
    }

    public void setPath(File file) {
        String str;
        this.fileItems.clear();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                String suffix = new FileItem(file2, false).getSuffix();
                if (suffix == null || (str = this.suffix) == null || suffix.equalsIgnoreCase(str)) {
                    this.fileItems.add(new FileItem(file2, false));
                }
            }
            Collections.sort(this.fileItems, this.sortFiles);
            File parentFile = file.getParentFile();
            if (parentFile != null && parentFile.list() != null) {
                this.fileItems.add(0, new FileItem(file.getParentFile(), true));
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        Holder holder;
        if (view == null) {
            view = this.fileBrowserDialog.getLayoutInflater().inflate(R.layout.layout_file_item, viewGroup, false);
            holder = new Holder();
            holder.ivIcon = (ImageView) view.findViewById(R.id.imageViewIcon);
            holder.tvName = (TextView) view.findViewById(R.id.textViewName);
            holder.tvDesc = (TextView) view.findViewById(R.id.textViewDesc);
            view.setTag(holder);
        } else {
            holder = (Holder) view.getTag();
        }
        FileItem fileItem = this.fileItems.get(i5);
        holder.tvName.setText(fileItem.toString());
        if (fileItem.isDir()) {
            holder.ivIcon.setImageDrawable(this.fileBrowserDialog.getResources().getDrawable(R.drawable.ic_folder, null));
            holder.tvDesc.setText((CharSequence) null);
        } else {
            holder.ivIcon.setImageDrawable(this.fileBrowserDialog.getResources().getDrawable(R.drawable.ic_file, null));
            holder.tvDesc.setText(fileItem.getDesc());
        }
        return view;
    }
}

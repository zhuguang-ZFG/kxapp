package com.kvenjoy.kdraw.machine.connectFragment;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class AddressAdapter extends BaseAdapter {
    private final List<AddressItem> addressList = new ArrayList();
    private final Context context;

    public AddressAdapter(Context context) {
        this.context = context;
    }

    public void addItem(AddressItem addressItem) {
        int iIndexOf = this.addressList.indexOf(addressItem);
        if (iIndexOf != -1) {
            AddressItem addressItem2 = this.addressList.get(iIndexOf);
            if (!TextUtils.isEmpty(addressItem.getName())) {
                addressItem2.setName(addressItem.getName());
            }
            addressItem2.setType(addressItem.getType());
        } else {
            this.addressList.add(addressItem);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.addressList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i5) {
        return this.addressList.get(i5);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        return i5;
    }

    @Override // android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(R.layout.simple_list_item_2, viewGroup, false);
        }
        TextView textView = (TextView) view.findViewById(R.id.text1);
        TextView textView2 = (TextView) view.findViewById(R.id.text2);
        AddressItem addressItem = this.addressList.get(i5);
        textView.setText(addressItem.getTitle());
        textView2.setText(addressItem.getDescId() > 0 ? this.context.getString(addressItem.getDescId()) : null);
        return view;
    }

    public void removeItem(int i5) {
        this.addressList.remove(i5);
        notifyDataSetChanged();
    }
}

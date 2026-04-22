package com.kvenjoy.kdraw.machine.connectFragment;

import android.text.TextUtils;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class AddressItem {
    private final String address;
    private String name;
    private final int port;
    private Type type;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.machine.connectFragment.AddressItem$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$kdraw$machine$connectFragment$AddressItem$Type;

        static {
            int[] iArr = new int[Type.values().length];
            $SwitchMap$com$kvenjoy$kdraw$machine$connectFragment$AddressItem$Type = iArr;
            try {
                iArr[Type.History.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$machine$connectFragment$AddressItem$Type[Type.Search.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum Type {
        History,
        Search
    }

    public AddressItem(String str, String str2, int i5, Type type) {
        this.address = str2;
        this.name = str;
        this.port = i5;
        this.type = type;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return ((AddressItem) obj).address.equals(this.address);
    }

    public String getAddress() {
        return this.address;
    }

    public int getDescId() {
        int i5 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$machine$connectFragment$AddressItem$Type[this.type.ordinal()];
        if (i5 == 1) {
            return R.string.history;
        }
        if (i5 != 2) {
            return -1;
        }
        return R.string.search;
    }

    public String getName() {
        return this.name;
    }

    public int getPort() {
        return this.port;
    }

    public String getTitle() {
        StringBuilder sb;
        if (TextUtils.isEmpty(this.name)) {
            sb = new StringBuilder();
        } else {
            sb = new StringBuilder();
            sb.append(this.name);
            sb.append(":");
        }
        sb.append(this.address);
        sb.append(":");
        sb.append(this.port);
        return sb.toString();
    }

    public Type getType() {
        return this.type;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(Type type) {
        this.type = type;
    }
}

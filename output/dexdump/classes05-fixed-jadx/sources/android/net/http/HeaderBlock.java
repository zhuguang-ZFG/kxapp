package android.net.http;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public abstract class HeaderBlock {
    public abstract List<Map.Entry<String, String>> getAsList();

    public abstract Map<String, List<String>> getAsMap();
}

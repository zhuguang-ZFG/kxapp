package android.net.connectivity.org.chromium.net.impl;

import android.net.http.HeaderBlock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class HeaderBlockImpl extends HeaderBlock {
    private final List<Map.Entry<String, String>> mAllHeadersList;
    private Map<String, List<String>> mHeadersMap;

    public HeaderBlockImpl(List<Map.Entry<String, String>> allHeadersList) {
        this.mAllHeadersList = Collections.unmodifiableList(allHeadersList);
    }

    @Override // android.net.http.HeaderBlock
    public List<Map.Entry<String, String>> getAsList() {
        return this.mAllHeadersList;
    }

    @Override // android.net.http.HeaderBlock
    public Map<String, List<String>> getAsMap() {
        Map<String, List<String>> map = this.mHeadersMap;
        if (map != null) {
            return map;
        }
        Map<String, List<String>> map2 = new TreeMap<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
        for (Map.Entry<String, String> entry : this.mAllHeadersList) {
            List<String> values = map2.computeIfAbsent(entry.getKey(), new Function() { // from class: android.net.connectivity.org.chromium.net.impl.HeaderBlockImpl$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return HeaderBlockImpl.lambda$getAsMap$0((String) obj);
                }
            });
            values.add(entry.getValue());
        }
        map2.replaceAll(new BiFunction() { // from class: android.net.connectivity.org.chromium.net.impl.HeaderBlockImpl$$ExternalSyntheticLambda1
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return Collections.unmodifiableList((List) obj2);
            }
        });
        Map<String, List<String>> mapUnmodifiableMap = Collections.unmodifiableMap(map2);
        this.mHeadersMap = mapUnmodifiableMap;
        return mapUnmodifiableMap;
    }

    static /* synthetic */ List lambda$getAsMap$0(String key) {
        return new ArrayList();
    }
}

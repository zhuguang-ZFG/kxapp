package k4;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3654a = new a();

    public class a implements k {
        @Override // k4.k
        public final List<j> loadForRequest(q qVar) {
            return Collections.emptyList();
        }

        @Override // k4.k
        public final void saveFromResponse(q qVar, List<j> list) {
        }
    }

    List<j> loadForRequest(q qVar);

    void saveFromResponse(q qVar, List<j> list);
}

package s2;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.EditText;
import com.kvenjoy.kdraw.draw.DrawFragment;
import com.kvenjoy.kdraw.machine.MachineFragment;
import com.kvenjoy.kdraw.machine.machines.Machine;
import com.kvenjoy.kdraw.settings.SoftwareHandler;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class f implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4824a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4826d;

    public /* synthetic */ f(int i5, Object obj, Object obj2) {
        this.f4824a = i5;
        this.f4825c = obj;
        this.f4826d = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f4824a;
        Object obj = this.f4826d;
        Object obj2 = this.f4825c;
        switch (i6) {
            case 0:
                ((DrawFragment) obj2).lambda$onCreateView$0((EditText) obj, dialogInterface, i5);
                break;
            case 1:
                ((MachineFragment) obj2).lambda$clickConnect$0((Machine) obj, dialogInterface, i5);
                break;
            default:
                ((SoftwareHandler) obj2).lambda$new$0((Context) obj, dialogInterface, i5);
                break;
        }
    }
}

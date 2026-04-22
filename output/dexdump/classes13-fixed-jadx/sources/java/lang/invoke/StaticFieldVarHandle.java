package java.lang.invoke;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
final class StaticFieldVarHandle extends FieldVarHandle {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Class declaringClass;

    private StaticFieldVarHandle(Field staticField) {
        super(staticField);
        this.declaringClass = staticField.getDeclaringClass();
    }

    static StaticFieldVarHandle create(Field staticField) {
        return new StaticFieldVarHandle(staticField);
    }
}

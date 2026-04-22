package java.lang.invoke;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
class FieldVarHandle extends VarHandle {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final long artField;

    private FieldVarHandle(Field field, Class<?> coordinateType0) {
        super(field.getType(), Modifier.isFinal(field.getModifiers()), coordinateType0);
        this.artField = field.getArtField();
    }

    protected FieldVarHandle(Field field) {
        super(field.getType(), Modifier.isFinal(field.getModifiers()));
        this.artField = field.getArtField();
    }

    static FieldVarHandle create(Field field) {
        return new FieldVarHandle(field, field.getDeclaringClass());
    }
}

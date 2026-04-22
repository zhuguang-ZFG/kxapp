package java.lang.invoke;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
final class ArrayElementVarHandle extends VarHandle {
    private ArrayElementVarHandle(Class<?> arrayClass) {
        super(arrayClass.getComponentType(), arrayClass, false, arrayClass, Integer.TYPE);
    }

    static ArrayElementVarHandle create(Class<?> arrayClass) {
        return new ArrayElementVarHandle(arrayClass);
    }
}

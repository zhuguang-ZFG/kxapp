package libcore.util;

import com.android.i18n.timezone.ZoneInfoData;
import dalvik.bytecode.Opcodes;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.lang.reflect.Field;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class ZoneInfo extends TimeZone {
    private static final long MILLISECONDS_PER_400_YEARS = 12622780800000L;
    private static final long MILLISECONDS_PER_DAY = 86400000;
    private static final long UNIX_OFFSET = 62167219200000L;
    private static final ObjectStreamField[] serialPersistentFields;
    static final long serialVersionUID = -4598738130123921552L;
    private transient ZoneInfoData mDelegate;
    private final int mDstSavings;
    private final long[] mTransitions;
    private final boolean mUseDst;
    private static final int[] NORMAL = {0, 31, 59, 90, Opcodes.OP_INVOKE_INTERFACE_RANGE, Opcodes.OP_XOR_INT, Opcodes.OP_AND_INT_2ADDR, Opcodes.OP_REM_INT_LIT16, Opcodes.OP_IGET_WIDE_QUICK, 273, 304, 334};
    private static final int[] LEAP = {0, 31, 60, 91, 121, Opcodes.OP_SHL_INT, Opcodes.OP_OR_INT_2ADDR, Opcodes.OP_AND_INT_LIT16, Opcodes.OP_IGET_OBJECT_QUICK, 274, 305, 335};

    /* JADX INFO: Access modifiers changed from: private */
    interface FieldSetter {
        void set(Field field) throws IllegalAccessException, IllegalArgumentException;
    }

    static {
        int srcLen = ZoneInfoData.ZONEINFO_SERIALIZED_FIELDS.length;
        ObjectStreamField[] objectStreamFieldArr = new ObjectStreamField[srcLen + 2];
        serialPersistentFields = objectStreamFieldArr;
        objectStreamFieldArr[0] = new ObjectStreamField("mDstSavings", Integer.TYPE);
        objectStreamFieldArr[1] = new ObjectStreamField("mUseDst", Boolean.TYPE);
        System.arraycopy(ZoneInfoData.ZONEINFO_SERIALIZED_FIELDS, 0, objectStreamFieldArr, 2, srcLen);
    }

    public static ZoneInfo createZoneInfo(ZoneInfoData delegate) {
        return createZoneInfo(delegate, System.currentTimeMillis());
    }

    public static ZoneInfo createZoneInfo(ZoneInfoData delegate, long timeInMillis) {
        Integer latestDstSavings = delegate.getLatestDstSavingsMillis(timeInMillis);
        boolean useDst = latestDstSavings != null;
        int dstSavings = latestDstSavings != null ? latestDstSavings.intValue() : 0;
        return new ZoneInfo(delegate, dstSavings, useDst);
    }

    private ZoneInfo(ZoneInfoData delegate, int dstSavings, boolean useDst) {
        this.mDelegate = delegate;
        this.mDstSavings = dstSavings;
        this.mUseDst = useDst;
        this.mTransitions = delegate.getTransitions();
        setID(delegate.getID());
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        ObjectInputStream.GetField getField = in.readFields();
        this.mDelegate = ZoneInfoData.createFromSerializationFields(getID(), getField);
        final boolean useDst = getField.get("mUseDst", false);
        int dstSavings = getField.get("mDstSavings", 0);
        final long[] transitions = this.mDelegate.getTransitions();
        if (!useDst && dstSavings != 0) {
            dstSavings = 0;
        }
        final int finalDstSavings = dstSavings;
        setFinalField("mDstSavings", new FieldSetter() { // from class: libcore.util.ZoneInfo$$ExternalSyntheticLambda0
            @Override // libcore.util.ZoneInfo.FieldSetter
            public final void set(Field field) throws IllegalAccessException {
                this.f$0.lambda$readObject$0(finalDstSavings, field);
            }
        });
        setFinalField("mUseDst", new FieldSetter() { // from class: libcore.util.ZoneInfo$$ExternalSyntheticLambda1
            @Override // libcore.util.ZoneInfo.FieldSetter
            public final void set(Field field) throws IllegalAccessException {
                this.f$0.lambda$readObject$1(useDst, field);
            }
        });
        setFinalField("mTransitions", new FieldSetter() { // from class: libcore.util.ZoneInfo$$ExternalSyntheticLambda2
            @Override // libcore.util.ZoneInfo.FieldSetter
            public final void set(Field field) throws IllegalAccessException {
                this.f$0.lambda$readObject$2(transitions, field);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readObject$0(int finalDstSavings, Field f) throws IllegalAccessException, IllegalArgumentException {
        f.setInt(this, finalDstSavings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readObject$1(boolean useDst, Field f) throws IllegalAccessException, IllegalArgumentException {
        f.setBoolean(this, useDst);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readObject$2(long[] transitions, Field f) throws IllegalAccessException, IllegalArgumentException {
        f.set(this, transitions);
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        ObjectOutputStream.PutField putField = out.putFields();
        putField.put("mUseDst", this.mUseDst);
        putField.put("mDstSavings", this.mDstSavings);
        this.mDelegate.writeToSerializationFields(putField);
        out.writeFields();
    }

    private static void setFinalField(String field, FieldSetter setter) {
        try {
            Field mTransitionsField = ZoneInfo.class.getDeclaredField(field);
            mTransitionsField.setAccessible(true);
            setter.set(mTransitionsField);
        } catch (ReflectiveOperationException e) {
        }
    }

    @Override // java.util.TimeZone
    public int getOffset(int era, int year, int month, int day, int dayOfWeek, int millis) {
        long calc = ((long) (year / 400)) * MILLISECONDS_PER_400_YEARS;
        int year2 = year % 400;
        long calc2 = calc + (((long) year2) * 31536000000L) + (((long) ((year2 + 3) / 4)) * MILLISECONDS_PER_DAY);
        if (year2 > 0) {
            calc2 -= ((long) ((year2 - 1) / 100)) * MILLISECONDS_PER_DAY;
        }
        boolean isLeap = year2 == 0 || (year2 % 4 == 0 && year2 % 100 != 0);
        int[] mlen = isLeap ? LEAP : NORMAL;
        return this.mDelegate.getOffset(((((calc2 + (((long) mlen[month]) * MILLISECONDS_PER_DAY)) + (((long) (day - 1)) * MILLISECONDS_PER_DAY)) + ((long) millis)) - ((long) this.mDelegate.getRawOffset())) - UNIX_OFFSET);
    }

    @Override // java.util.TimeZone
    public int getOffset(long when) {
        return this.mDelegate.getOffset(when);
    }

    @Override // java.util.TimeZone
    public boolean inDaylightTime(Date time) {
        return this.mDelegate.isInDaylightTime(time.getTime());
    }

    @Override // java.util.TimeZone
    public int getRawOffset() {
        return this.mDelegate.getRawOffset();
    }

    @Override // java.util.TimeZone
    public void setRawOffset(int off) {
        this.mDelegate = this.mDelegate.createCopyWithRawOffset(off);
    }

    @Override // java.util.TimeZone
    public int getDSTSavings() {
        return this.mDstSavings;
    }

    @Override // java.util.TimeZone
    public boolean useDaylightTime() {
        return this.mUseDst;
    }

    @Override // java.util.TimeZone
    public boolean hasSameRules(TimeZone timeZone) {
        if (!(timeZone instanceof ZoneInfo)) {
            return false;
        }
        ZoneInfo other = (ZoneInfo) timeZone;
        boolean z = this.mUseDst;
        if (z != other.mUseDst) {
            return false;
        }
        if (z) {
            return this.mDelegate.hasSameRules(other.mDelegate);
        }
        return this.mDelegate.getRawOffset() == other.getRawOffset();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ZoneInfo)) {
            return false;
        }
        ZoneInfo other = (ZoneInfo) obj;
        return getID().equals(other.getID()) && hasSameRules(other);
    }

    public int hashCode() {
        return java.util.Objects.hash(Boolean.valueOf(this.mUseDst), this.mDelegate);
    }

    public String toString() {
        return getClass().getName() + "[mDstSavings=" + this.mDstSavings + ",mUseDst=" + this.mUseDst + ",mDelegate=" + this.mDelegate.toString() + "]";
    }

    @Override // java.util.TimeZone
    public Object clone() {
        return new ZoneInfo(this.mDelegate, this.mDstSavings, this.mUseDst);
    }

    public int getOffsetsByUtcTime(long utcTimeInMillis, int[] offsets) {
        return this.mDelegate.getOffsetsByUtcTime(utcTimeInMillis, offsets);
    }
}

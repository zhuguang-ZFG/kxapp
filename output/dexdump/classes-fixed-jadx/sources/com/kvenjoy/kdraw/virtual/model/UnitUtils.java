package com.kvenjoy.kdraw.virtual.model;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class UnitUtils {

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.virtual.model.UnitUtils$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$kdraw$virtual$model$UnitUtils$Units;

        static {
            int[] iArr = new int[Units.values().length];
            $SwitchMap$com$kvenjoy$kdraw$virtual$model$UnitUtils$Units = iArr;
            try {
                iArr[Units.MM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$virtual$model$UnitUtils$Units[Units.INCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum Units {
        MM("mm"),
        INCH("\""),
        UNKNOWN(GcodePreprocessorUtils.EMPTY);

        public final String abbreviation;

        Units(String str) {
            this.abbreviation = str;
        }

        public static Units getUnit(String str) {
            for (Units units : values()) {
                if (units.abbreviation.equals(str)) {
                    return units;
                }
            }
            return null;
        }
    }

    public static float scaleUnits(Units units, Units units2) {
        int[] iArr = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$virtual$model$UnitUtils$Units;
        int i5 = iArr[units.ordinal()];
        if (i5 != 1) {
            if (i5 == 2) {
            }
        }
        int i6 = iArr[units2.ordinal()];
        if (i6 == 1) {
            return 1.0f;
        }
        if (i6 == 2) {
            return 0.03937008f;
        }
        return iArr[units2.ordinal()] != 1 ? 1.0f : 25.4f;
    }
}

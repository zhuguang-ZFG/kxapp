package org.jdom.input;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import org.jdom.Verifier;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class TextBuffer {
    private static final String CVS_ID = "@(#) $RCSfile: TextBuffer.java,v $ $Revision: 1.10 $ $Date: 2007/11/10 05:29:00 $ $Name: jdom_1_1 $";
    private char[] array = new char[4096];
    private int arraySize = 0;
    private String prefixString;

    private void ensureCapacity(int i5) {
        char[] cArr = this.array;
        int length = cArr.length;
        if (i5 > length) {
            int i6 = length;
            while (i5 > i6) {
                i6 += length / 2;
            }
            char[] cArr2 = new char[i6];
            this.array = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.arraySize);
        }
    }

    public void append(char[] cArr, int i5, int i6) {
        if (this.prefixString == null) {
            this.prefixString = new String(cArr, i5, i6);
            return;
        }
        ensureCapacity(this.arraySize + i6);
        System.arraycopy(cArr, i5, this.array, this.arraySize, i6);
        this.arraySize += i6;
    }

    public void clear() {
        this.arraySize = 0;
        this.prefixString = null;
    }

    public boolean isAllWhitespace() {
        String str = this.prefixString;
        if (str != null && str.length() != 0) {
            int length = this.prefixString.length();
            for (int i5 = 0; i5 < length; i5++) {
                if (!Verifier.isXMLWhitespace(this.prefixString.charAt(i5))) {
                    return false;
                }
            }
            for (int i6 = 0; i6 < this.arraySize; i6++) {
                if (!Verifier.isXMLWhitespace(this.array[i6])) {
                    return false;
                }
            }
        }
        return true;
    }

    public int size() {
        String str = this.prefixString;
        if (str == null) {
            return 0;
        }
        return str.length() + this.arraySize;
    }

    public String toString() {
        String str = this.prefixString;
        if (str == null) {
            return GcodePreprocessorUtils.EMPTY;
        }
        if (this.arraySize == 0) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str.length() + this.arraySize);
        stringBuffer.append(this.prefixString);
        stringBuffer.append(this.array, 0, this.arraySize);
        return stringBuffer.toString();
    }
}

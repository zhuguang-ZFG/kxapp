package org.jdom;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CDATA extends Text {
    private static final String CVS_ID = "@(#) $RCSfile: CDATA.java,v $ $Revision: 1.32 $ $Date: 2007/11/10 05:28:58 $ $Name: jdom_1_1 $";

    public CDATA() {
    }

    public CDATA(String str) {
        setText(str);
    }

    @Override // org.jdom.Text
    public void append(String str) {
        String string;
        if (str == null || GcodePreprocessorUtils.EMPTY.equals(str)) {
            return;
        }
        if (this.value == GcodePreprocessorUtils.EMPTY) {
            string = str;
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.value);
            stringBuffer.append(str);
            string = stringBuffer.toString();
        }
        String strCheckCDATASection = Verifier.checkCDATASection(string);
        if (strCheckCDATASection != null) {
            throw new IllegalDataException(str, "CDATA section", strCheckCDATASection);
        }
        this.value = string;
    }

    @Override // org.jdom.Text
    public void append(Text text) {
        if (text == null) {
            return;
        }
        append(text.getText());
    }

    @Override // org.jdom.Text
    public Text setText(String str) {
        if (str == null || GcodePreprocessorUtils.EMPTY.equals(str)) {
            this.value = GcodePreprocessorUtils.EMPTY;
            return this;
        }
        String strCheckCDATASection = Verifier.checkCDATASection(str);
        if (strCheckCDATASection != null) {
            throw new IllegalDataException(str, "CDATA section", strCheckCDATASection);
        }
        this.value = str;
        return this;
    }

    @Override // org.jdom.Text
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(64);
        stringBuffer.append("[CDATA: ");
        stringBuffer.append(getText());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}

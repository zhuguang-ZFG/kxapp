package org.jdom;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class IllegalDataException extends IllegalArgumentException {
    private static final String CVS_ID = "@(#) $RCSfile: IllegalDataException.java,v $ $Revision: 1.14 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";

    public IllegalDataException(String str) {
        super(str);
    }

    public IllegalDataException(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer("The data \"");
        stringBuffer.append(str);
        stringBuffer.append("\" is not legal for a JDOM ");
        stringBuffer.append(str2);
        stringBuffer.append(".");
        super(stringBuffer.toString());
    }

    public IllegalDataException(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer("The data \"");
        stringBuffer.append(str);
        stringBuffer.append("\" is not legal for a JDOM ");
        stringBuffer.append(str2);
        stringBuffer.append(": ");
        stringBuffer.append(str3);
        stringBuffer.append(".");
        super(stringBuffer.toString());
    }
}

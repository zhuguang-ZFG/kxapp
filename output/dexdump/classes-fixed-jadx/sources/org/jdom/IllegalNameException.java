package org.jdom;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class IllegalNameException extends IllegalArgumentException {
    private static final String CVS_ID = "@(#) $RCSfile: IllegalNameException.java,v $ $Revision: 1.14 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";

    public IllegalNameException(String str) {
        super(str);
    }

    public IllegalNameException(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer("The name \"");
        stringBuffer.append(str);
        stringBuffer.append("\" is not legal for JDOM/XML ");
        stringBuffer.append(str2);
        stringBuffer.append("s.");
        super(stringBuffer.toString());
    }

    public IllegalNameException(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer("The name \"");
        stringBuffer.append(str);
        stringBuffer.append("\" is not legal for JDOM/XML ");
        stringBuffer.append(str2);
        stringBuffer.append("s: ");
        stringBuffer.append(str3);
        stringBuffer.append(".");
        super(stringBuffer.toString());
    }
}

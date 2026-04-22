package org.jdom;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class IllegalTargetException extends IllegalArgumentException {
    private static final String CVS_ID = "@(#) $RCSfile: IllegalTargetException.java,v $ $Revision: 1.15 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";

    public IllegalTargetException(String str) {
        super(str);
    }

    public IllegalTargetException(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer("The target \"");
        stringBuffer.append(str);
        stringBuffer.append("\" is not legal for JDOM/XML Processing Instructions: ");
        stringBuffer.append(str2);
        stringBuffer.append(".");
        super(stringBuffer.toString());
    }
}

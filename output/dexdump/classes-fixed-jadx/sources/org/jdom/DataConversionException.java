package org.jdom;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class DataConversionException extends JDOMException {
    private static final String CVS_ID = "@(#) $RCSfile: DataConversionException.java,v $ $Revision: 1.14 $ $Date: 2007/11/10 05:28:58 $ $Name: jdom_1_1 $";

    public DataConversionException(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer("The XML construct ");
        stringBuffer.append(str);
        stringBuffer.append(" could not be converted to a ");
        stringBuffer.append(str2);
        super(stringBuffer.toString());
    }
}

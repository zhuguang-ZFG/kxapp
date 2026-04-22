package org.jdom;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import org.jdom.output.XMLOutputter;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class DocType extends Content {
    private static final String CVS_ID = "@(#) $RCSfile: DocType.java,v $ $Revision: 1.32 $ $Date: 2007/11/10 05:28:58 $ $Name: jdom_1_1 $";
    protected String elementName;
    protected String internalSubset;
    protected String publicID;
    protected String systemID;

    public DocType() {
    }

    public DocType(String str) {
        this(str, null, null);
    }

    public DocType(String str, String str2) {
        this(str, null, str2);
    }

    public DocType(String str, String str2, String str3) {
        setElementName(str);
        setPublicID(str2);
        setSystemID(str3);
    }

    public String getElementName() {
        return this.elementName;
    }

    public String getInternalSubset() {
        return this.internalSubset;
    }

    public String getPublicID() {
        return this.publicID;
    }

    public String getSystemID() {
        return this.systemID;
    }

    @Override // org.jdom.Content
    public String getValue() {
        return GcodePreprocessorUtils.EMPTY;
    }

    public DocType setElementName(String str) {
        String strCheckXMLName = Verifier.checkXMLName(str);
        if (strCheckXMLName != null) {
            throw new IllegalNameException(str, "DocType", strCheckXMLName);
        }
        this.elementName = str;
        return this;
    }

    public void setInternalSubset(String str) {
        this.internalSubset = str;
    }

    public DocType setPublicID(String str) {
        String strCheckPublicID = Verifier.checkPublicID(str);
        if (strCheckPublicID != null) {
            throw new IllegalDataException(str, "DocType", strCheckPublicID);
        }
        this.publicID = str;
        return this;
    }

    public DocType setSystemID(String str) {
        String strCheckSystemLiteral = Verifier.checkSystemLiteral(str);
        if (strCheckSystemLiteral != null) {
            throw new IllegalDataException(str, "DocType", strCheckSystemLiteral);
        }
        this.systemID = str;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[DocType: ");
        stringBuffer.append(new XMLOutputter().outputString(this));
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}

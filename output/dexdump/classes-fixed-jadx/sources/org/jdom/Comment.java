package org.jdom;

import org.jdom.output.XMLOutputter;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Comment extends Content {
    private static final String CVS_ID = "@(#) $RCSfile: Comment.java,v $ $Revision: 1.33 $ $Date: 2007/11/10 05:28:58 $ $Name: jdom_1_1 $";
    protected String text;

    public Comment() {
    }

    public Comment(String str) {
        setText(str);
    }

    public String getText() {
        return this.text;
    }

    @Override // org.jdom.Content
    public String getValue() {
        return this.text;
    }

    public Comment setText(String str) {
        String strCheckCommentData = Verifier.checkCommentData(str);
        if (strCheckCommentData != null) {
            throw new IllegalDataException(str, "comment", strCheckCommentData);
        }
        this.text = str;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[Comment: ");
        stringBuffer.append(new XMLOutputter().outputString(this));
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}

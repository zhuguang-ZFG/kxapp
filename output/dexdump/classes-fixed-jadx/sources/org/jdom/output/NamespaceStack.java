package org.jdom.output;

import java.util.Stack;
import org.jdom.Namespace;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class NamespaceStack {
    private static final String CVS_ID = "@(#) $RCSfile: NamespaceStack.java,v $ $Revision: 1.14 $ $Date: 2007/11/10 05:29:01 $ $Name: jdom_1_1 $";
    private Stack prefixes = new Stack();
    private Stack uris = new Stack();

    public String getURI(String str) {
        int iLastIndexOf = this.prefixes.lastIndexOf(str);
        if (iLastIndexOf == -1) {
            return null;
        }
        return (String) this.uris.elementAt(iLastIndexOf);
    }

    public String pop() {
        String str = (String) this.prefixes.pop();
        this.uris.pop();
        return str;
    }

    public void push(Namespace namespace) {
        this.prefixes.push(namespace.getPrefix());
        this.uris.push(namespace.getURI());
    }

    public int size() {
        return this.prefixes.size();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String property = System.getProperty("line.separator");
        StringBuffer stringBuffer2 = new StringBuffer("Stack: ");
        stringBuffer2.append(this.prefixes.size());
        stringBuffer2.append(property);
        stringBuffer.append(stringBuffer2.toString());
        for (int i5 = 0; i5 < this.prefixes.size(); i5++) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(this.prefixes.elementAt(i5));
            stringBuffer3.append("&");
            stringBuffer3.append(this.uris.elementAt(i5));
            stringBuffer3.append(property);
            stringBuffer.append(stringBuffer3.toString());
        }
        return stringBuffer.toString();
    }
}

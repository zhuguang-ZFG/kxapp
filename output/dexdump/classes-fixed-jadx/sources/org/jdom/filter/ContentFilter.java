package org.jdom.filter;

import org.jdom.CDATA;
import org.jdom.Comment;
import org.jdom.DocType;
import org.jdom.Document;
import org.jdom.Element;
import org.jdom.EntityRef;
import org.jdom.ProcessingInstruction;
import org.jdom.Text;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ContentFilter extends AbstractFilter {
    public static final int CDATA = 2;
    public static final int COMMENT = 8;
    private static final String CVS_ID = "@(#) $RCSfile: ContentFilter.java,v $ $Revision: 1.15 $ $Date: 2007/11/10 05:29:00 $ $Name: jdom_1_1 $";
    public static final int DOCTYPE = 128;
    public static final int DOCUMENT = 64;
    public static final int ELEMENT = 1;
    public static final int ENTITYREF = 32;
    public static final int PI = 16;
    public static final int TEXT = 4;
    private int filterMask;

    public ContentFilter() {
        setDefaultMask();
    }

    public ContentFilter(int i5) {
        setFilterMask(i5);
    }

    public ContentFilter(boolean z5) {
        if (z5) {
            setDefaultMask();
        } else {
            int i5 = this.filterMask;
            this.filterMask = i5 & (~i5);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ContentFilter) && this.filterMask == ((ContentFilter) obj).filterMask;
    }

    public int getFilterMask() {
        return this.filterMask;
    }

    public int hashCode() {
        return this.filterMask;
    }

    @Override // org.jdom.filter.Filter
    public boolean matches(Object obj) {
        return obj instanceof Element ? (this.filterMask & 1) != 0 : obj instanceof CDATA ? (this.filterMask & 2) != 0 : obj instanceof Text ? (this.filterMask & 4) != 0 : obj instanceof Comment ? (this.filterMask & 8) != 0 : obj instanceof ProcessingInstruction ? (this.filterMask & 16) != 0 : obj instanceof EntityRef ? (this.filterMask & 32) != 0 : obj instanceof Document ? (this.filterMask & 64) != 0 : (obj instanceof DocType) && (this.filterMask & 128) != 0;
    }

    public void setCDATAVisible(boolean z5) {
        this.filterMask = z5 ? this.filterMask | 2 : this.filterMask & (-3);
    }

    public void setCommentVisible(boolean z5) {
        this.filterMask = z5 ? this.filterMask | 8 : this.filterMask & (-9);
    }

    public void setDefaultMask() {
        this.filterMask = 255;
    }

    public void setDocTypeVisible(boolean z5) {
        this.filterMask = z5 ? this.filterMask | 128 : this.filterMask & (-129);
    }

    public void setDocumentContent() {
        this.filterMask = 153;
    }

    public void setElementContent() {
        this.filterMask = 63;
    }

    public void setElementVisible(boolean z5) {
        this.filterMask = z5 ? this.filterMask | 1 : this.filterMask & (-2);
    }

    public void setEntityRefVisible(boolean z5) {
        this.filterMask = z5 ? this.filterMask | 32 : this.filterMask & (-33);
    }

    public void setFilterMask(int i5) {
        setDefaultMask();
        this.filterMask = i5 & this.filterMask;
    }

    public void setPIVisible(boolean z5) {
        this.filterMask = z5 ? this.filterMask | 16 : this.filterMask & (-17);
    }

    public void setTextVisible(boolean z5) {
        this.filterMask = z5 ? this.filterMask | 4 : this.filterMask & (-5);
    }
}

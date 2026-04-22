package org.jdom;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import org.jdom.filter.Filter;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface Parent extends Cloneable, Serializable {
    Object clone();

    List cloneContent();

    List getContent();

    List getContent(Filter filter);

    Content getContent(int i5);

    int getContentSize();

    Iterator getDescendants();

    Iterator getDescendants(Filter filter);

    Document getDocument();

    Parent getParent();

    int indexOf(Content content);

    List removeContent();

    List removeContent(Filter filter);

    Content removeContent(int i5);

    boolean removeContent(Content content);
}

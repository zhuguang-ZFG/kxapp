package org.jdom;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.jdom.filter.Filter;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Document implements Parent {
    private static final String CVS_ID = "@(#) $RCSfile: Document.java,v $ $Revision: 1.85 $ $Date: 2007/11/10 05:28:58 $ $Name: jdom_1_1 $";
    protected String baseURI;
    ContentList content;
    private HashMap propertyMap;

    public Document() {
        this.content = new ContentList(this);
        this.baseURI = null;
        this.propertyMap = null;
    }

    public Document(List list) {
        this.content = new ContentList(this);
        this.baseURI = null;
        this.propertyMap = null;
        setContent(list);
    }

    public Document(Element element) {
        this(element, null, null);
    }

    public Document(Element element, DocType docType) {
        this(element, docType, null);
    }

    public Document(Element element, DocType docType, String str) {
        this.content = new ContentList(this);
        this.baseURI = null;
        this.propertyMap = null;
        if (element != null) {
            setRootElement(element);
        }
        if (docType != null) {
            setDocType(docType);
        }
        if (str != null) {
            setBaseURI(str);
        }
    }

    public Document addContent(int i5, Collection collection) {
        this.content.addAll(i5, collection);
        return this;
    }

    public Document addContent(int i5, Content content) {
        this.content.add(i5, content);
        return this;
    }

    public Document addContent(Collection collection) {
        this.content.addAll(collection);
        return this;
    }

    public Document addContent(Content content) {
        this.content.add(content);
        return this;
    }

    @Override // org.jdom.Parent
    public Object clone() {
        Document document;
        Cloneable cloneable;
        try {
            document = (Document) super.clone();
        } catch (CloneNotSupportedException unused) {
            document = null;
        }
        document.content = new ContentList(document);
        for (int i5 = 0; i5 < this.content.size(); i5++) {
            Object obj = this.content.get(i5);
            if (obj instanceof Element) {
                cloneable = (Element) ((Element) obj).clone();
            } else if (obj instanceof Comment) {
                cloneable = (Comment) ((Comment) obj).clone();
            } else if (obj instanceof ProcessingInstruction) {
                cloneable = (ProcessingInstruction) ((ProcessingInstruction) obj).clone();
            } else if (obj instanceof DocType) {
                cloneable = (DocType) ((DocType) obj).clone();
            }
            document.content.add(cloneable);
        }
        return document;
    }

    @Override // org.jdom.Parent
    public List cloneContent() {
        int contentSize = getContentSize();
        ArrayList arrayList = new ArrayList(contentSize);
        for (int i5 = 0; i5 < contentSize; i5++) {
            arrayList.add(getContent(i5).clone());
        }
        return arrayList;
    }

    public Element detachRootElement() {
        int iIndexOfFirstElement = this.content.indexOfFirstElement();
        if (iIndexOfFirstElement < 0) {
            return null;
        }
        return (Element) removeContent(iIndexOfFirstElement);
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final String getBaseURI() {
        return this.baseURI;
    }

    @Override // org.jdom.Parent
    public List getContent() {
        if (hasRootElement()) {
            return this.content;
        }
        throw new IllegalStateException("Root element not set");
    }

    @Override // org.jdom.Parent
    public List getContent(Filter filter) {
        if (hasRootElement()) {
            return this.content.getView(filter);
        }
        throw new IllegalStateException("Root element not set");
    }

    @Override // org.jdom.Parent
    public Content getContent(int i5) {
        return (Content) this.content.get(i5);
    }

    @Override // org.jdom.Parent
    public int getContentSize() {
        return this.content.size();
    }

    @Override // org.jdom.Parent
    public Iterator getDescendants() {
        return new DescendantIterator(this);
    }

    @Override // org.jdom.Parent
    public Iterator getDescendants(Filter filter) {
        return new FilterIterator(new DescendantIterator(this), filter);
    }

    public DocType getDocType() {
        int iIndexOfDocType = this.content.indexOfDocType();
        if (iIndexOfDocType < 0) {
            return null;
        }
        return (DocType) this.content.get(iIndexOfDocType);
    }

    @Override // org.jdom.Parent
    public Document getDocument() {
        return this;
    }

    @Override // org.jdom.Parent
    public Parent getParent() {
        return null;
    }

    public Object getProperty(String str) {
        HashMap map = this.propertyMap;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public Element getRootElement() {
        int iIndexOfFirstElement = this.content.indexOfFirstElement();
        if (iIndexOfFirstElement >= 0) {
            return (Element) this.content.get(iIndexOfFirstElement);
        }
        throw new IllegalStateException("Root element not set");
    }

    public boolean hasRootElement() {
        return this.content.indexOfFirstElement() >= 0;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // org.jdom.Parent
    public int indexOf(Content content) {
        return this.content.indexOf(content);
    }

    @Override // org.jdom.Parent
    public List removeContent() {
        ArrayList arrayList = new ArrayList(this.content);
        this.content.clear();
        return arrayList;
    }

    @Override // org.jdom.Parent
    public List removeContent(Filter filter) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.content.getView(filter).iterator();
        while (it.hasNext()) {
            arrayList.add((Content) it.next());
            it.remove();
        }
        return arrayList;
    }

    @Override // org.jdom.Parent
    public Content removeContent(int i5) {
        return (Content) this.content.remove(i5);
    }

    @Override // org.jdom.Parent
    public boolean removeContent(Content content) {
        return this.content.remove(content);
    }

    public final void setBaseURI(String str) {
        this.baseURI = str;
    }

    public Document setContent(int i5, Collection collection) {
        this.content.remove(i5);
        this.content.addAll(i5, collection);
        return this;
    }

    public Document setContent(int i5, Content content) {
        this.content.set(i5, content);
        return this;
    }

    public Document setContent(Collection collection) {
        this.content.clearAndSet(collection);
        return this;
    }

    public Document setContent(Content content) {
        this.content.clear();
        this.content.add(content);
        return this;
    }

    public Document setDocType(DocType docType) {
        if (docType == null) {
            int iIndexOfDocType = this.content.indexOfDocType();
            if (iIndexOfDocType >= 0) {
                this.content.remove(iIndexOfDocType);
            }
            return this;
        }
        if (docType.getParent() != null) {
            throw new IllegalAddException(docType, "The DocType already is attached to a document");
        }
        int iIndexOfDocType2 = this.content.indexOfDocType();
        if (iIndexOfDocType2 < 0) {
            this.content.add(0, (Content) docType);
        } else {
            this.content.set(iIndexOfDocType2, docType);
        }
        return this;
    }

    public void setProperty(String str, Object obj) {
        if (this.propertyMap == null) {
            this.propertyMap = new HashMap();
        }
        this.propertyMap.put(str, obj);
    }

    public Document setRootElement(Element element) {
        int iIndexOfFirstElement = this.content.indexOfFirstElement();
        if (iIndexOfFirstElement < 0) {
            this.content.add(element);
        } else {
            this.content.set(iIndexOfFirstElement, element);
        }
        return this;
    }

    public String toString() {
        String str;
        String string;
        StringBuffer stringBuffer = new StringBuffer("[Document: ");
        DocType docType = getDocType();
        if (docType != null) {
            stringBuffer.append(docType.toString());
            str = ", ";
        } else {
            str = " No DOCTYPE declaration, ";
        }
        stringBuffer.append(str);
        Element rootElement = getRootElement();
        if (rootElement != null) {
            stringBuffer.append("Root is ");
            string = rootElement.toString();
        } else {
            string = " No root element";
        }
        stringBuffer.append(string);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}

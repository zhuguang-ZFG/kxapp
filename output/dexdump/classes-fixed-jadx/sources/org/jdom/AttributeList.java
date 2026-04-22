package org.jdom;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class AttributeList extends AbstractList implements List, Serializable {
    private static final String CVS_ID = "@(#) $RCSfile: AttributeList.java,v $ $Revision: 1.24 $ $Date: 2007/11/10 05:28:58 $ $Name: jdom_1_1 $";
    private static final int INITIAL_ARRAY_SIZE = 5;
    private Attribute[] elementData;
    private Element parent;
    private int size;

    private AttributeList() {
    }

    public AttributeList(Element element) {
        this.parent = element;
    }

    private void ensureCapacity(int i5) {
        Attribute[] attributeArr = this.elementData;
        if (attributeArr == null) {
            this.elementData = new Attribute[Math.max(i5, 5)];
            return;
        }
        int length = attributeArr.length;
        if (i5 > length) {
            int i6 = ((length * 3) / 2) + 1;
            if (i6 >= i5) {
                i5 = i6;
            }
            Attribute[] attributeArr2 = new Attribute[i5];
            this.elementData = attributeArr2;
            System.arraycopy(attributeArr, 0, attributeArr2, 0, this.size);
        }
    }

    private int indexOfDuplicate(Attribute attribute) {
        return indexOf(attribute.getName(), attribute.getNamespace());
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i5, Object obj) {
        if (obj instanceof Attribute) {
            Attribute attribute = (Attribute) obj;
            if (indexOfDuplicate(attribute) >= 0) {
                throw new IllegalAddException("Cannot add duplicate attribute");
            }
            add(i5, attribute);
            ((AbstractList) this).modCount++;
            return;
        }
        if (obj == null) {
            throw new IllegalAddException("Cannot add null attribute");
        }
        StringBuffer stringBuffer = new StringBuffer("Class ");
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append(" is not an attribute");
        throw new IllegalAddException(stringBuffer.toString());
    }

    public void add(int i5, Attribute attribute) {
        if (attribute.getParent() != null) {
            StringBuffer stringBuffer = new StringBuffer("The attribute already has an existing parent \"");
            stringBuffer.append(attribute.getParent().getQualifiedName());
            stringBuffer.append("\"");
            throw new IllegalAddException(stringBuffer.toString());
        }
        String strCheckNamespaceCollision = Verifier.checkNamespaceCollision(attribute, this.parent);
        if (strCheckNamespaceCollision != null) {
            throw new IllegalAddException(this.parent, attribute, strCheckNamespaceCollision);
        }
        if (i5 < 0 || i5 > this.size) {
            StringBuffer stringBuffer2 = new StringBuffer("Index: ");
            stringBuffer2.append(i5);
            stringBuffer2.append(" Size: ");
            stringBuffer2.append(size());
            throw new IndexOutOfBoundsException(stringBuffer2.toString());
        }
        attribute.setParent(this.parent);
        ensureCapacity(this.size + 1);
        int i6 = this.size;
        if (i5 == i6) {
            Attribute[] attributeArr = this.elementData;
            this.size = i6 + 1;
            attributeArr[i6] = attribute;
        } else {
            Attribute[] attributeArr2 = this.elementData;
            System.arraycopy(attributeArr2, i5, attributeArr2, i5 + 1, i6 - i5);
            this.elementData[i5] = attribute;
            this.size++;
        }
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        if (!(obj instanceof Attribute)) {
            if (obj == null) {
                throw new IllegalAddException("Cannot add null attribute");
            }
            StringBuffer stringBuffer = new StringBuffer("Class ");
            stringBuffer.append(obj.getClass().getName());
            stringBuffer.append(" is not an attribute");
            throw new IllegalAddException(stringBuffer.toString());
        }
        Attribute attribute = (Attribute) obj;
        int iIndexOfDuplicate = indexOfDuplicate(attribute);
        if (iIndexOfDuplicate < 0) {
            add(size(), attribute);
            return true;
        }
        set(iIndexOfDuplicate, attribute);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i5, Collection collection) {
        int i6;
        if (i5 < 0 || i5 > this.size) {
            StringBuffer stringBuffer = new StringBuffer("Index: ");
            stringBuffer.append(i5);
            stringBuffer.append(" Size: ");
            stringBuffer.append(size());
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        if (collection == null || collection.size() == 0) {
            return false;
        }
        ensureCapacity(collection.size() + size());
        try {
            Iterator it = collection.iterator();
            i6 = 0;
            while (it.hasNext()) {
                try {
                    add(i5 + i6, it.next());
                    i6++;
                } catch (RuntimeException e5) {
                    e = e5;
                    for (int i7 = 0; i7 < i6; i7++) {
                        remove(i5);
                    }
                    throw e;
                }
            }
            return true;
        } catch (RuntimeException e6) {
            e = e6;
            i6 = 0;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (this.elementData != null) {
            for (int i5 = 0; i5 < this.size; i5++) {
                this.elementData[i5].setParent(null);
            }
            this.elementData = null;
            this.size = 0;
        }
        ((AbstractList) this).modCount++;
    }

    public void clearAndSet(Collection collection) {
        Attribute[] attributeArr = this.elementData;
        int i5 = this.size;
        this.elementData = null;
        this.size = 0;
        if (collection != null && collection.size() != 0) {
            ensureCapacity(collection.size());
            try {
                addAll(0, collection);
            } catch (RuntimeException e5) {
                this.elementData = attributeArr;
                this.size = i5;
                throw e5;
            }
        }
        if (attributeArr != null) {
            for (int i6 = 0; i6 < i5; i6++) {
                attributeArr[i6].setParent(null);
            }
        }
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i5) {
        if (i5 >= 0 && i5 < this.size) {
            return this.elementData[i5];
        }
        StringBuffer stringBuffer = new StringBuffer("Index: ");
        stringBuffer.append(i5);
        stringBuffer.append(" Size: ");
        stringBuffer.append(size());
        throw new IndexOutOfBoundsException(stringBuffer.toString());
    }

    public Object get(String str, Namespace namespace) {
        int iIndexOf = indexOf(str, namespace);
        if (iIndexOf < 0) {
            return null;
        }
        return this.elementData[iIndexOf];
    }

    public int indexOf(String str, Namespace namespace) {
        String uri = namespace.getURI();
        if (this.elementData == null) {
            return -1;
        }
        for (int i5 = 0; i5 < this.size; i5++) {
            Attribute attribute = this.elementData[i5];
            String namespaceURI = attribute.getNamespaceURI();
            String name = attribute.getName();
            if (namespaceURI.equals(uri) && name.equals(str)) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i5) {
        if (i5 < 0 || i5 >= this.size) {
            StringBuffer stringBuffer = new StringBuffer("Index: ");
            stringBuffer.append(i5);
            stringBuffer.append(" Size: ");
            stringBuffer.append(size());
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        Attribute attribute = this.elementData[i5];
        attribute.setParent(null);
        int i6 = (this.size - i5) - 1;
        if (i6 > 0) {
            Attribute[] attributeArr = this.elementData;
            System.arraycopy(attributeArr, i5 + 1, attributeArr, i5, i6);
        }
        Attribute[] attributeArr2 = this.elementData;
        int i7 = this.size - 1;
        this.size = i7;
        attributeArr2[i7] = null;
        ((AbstractList) this).modCount++;
        return attribute;
    }

    public boolean remove(String str, Namespace namespace) {
        int iIndexOf = indexOf(str, namespace);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i5, Object obj) {
        if (obj instanceof Attribute) {
            Attribute attribute = (Attribute) obj;
            int iIndexOfDuplicate = indexOfDuplicate(attribute);
            if (iIndexOfDuplicate < 0 || iIndexOfDuplicate == i5) {
                return set(i5, attribute);
            }
            throw new IllegalAddException("Cannot set duplicate attribute");
        }
        if (obj == null) {
            throw new IllegalAddException("Cannot add null attribute");
        }
        StringBuffer stringBuffer = new StringBuffer("Class ");
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append(" is not an attribute");
        throw new IllegalAddException(stringBuffer.toString());
    }

    public Object set(int i5, Attribute attribute) {
        if (i5 < 0 || i5 >= this.size) {
            StringBuffer stringBuffer = new StringBuffer("Index: ");
            stringBuffer.append(i5);
            stringBuffer.append(" Size: ");
            stringBuffer.append(size());
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        if (attribute.getParent() != null) {
            StringBuffer stringBuffer2 = new StringBuffer("The attribute already has an existing parent \"");
            stringBuffer2.append(attribute.getParent().getQualifiedName());
            stringBuffer2.append("\"");
            throw new IllegalAddException(stringBuffer2.toString());
        }
        String strCheckNamespaceCollision = Verifier.checkNamespaceCollision(attribute, this.parent);
        if (strCheckNamespaceCollision != null) {
            throw new IllegalAddException(this.parent, attribute, strCheckNamespaceCollision);
        }
        Attribute attribute2 = this.elementData[i5];
        attribute2.setParent(null);
        this.elementData[i5] = attribute;
        attribute.setParent(this.parent);
        return attribute2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return super.toString();
    }

    public final void uncheckedAddAttribute(Attribute attribute) {
        attribute.parent = this.parent;
        ensureCapacity(this.size + 1);
        Attribute[] attributeArr = this.elementData;
        int i5 = this.size;
        this.size = i5 + 1;
        attributeArr[i5] = attribute;
        ((AbstractList) this).modCount++;
    }
}

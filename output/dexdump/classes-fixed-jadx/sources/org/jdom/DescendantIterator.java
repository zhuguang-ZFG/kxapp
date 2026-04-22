package org.jdom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class DescendantIterator implements Iterator {
    private static final String CVS_ID = "@(#) $RCSfile: DescendantIterator.java,v $ $Revision: 1.6 $ $Date: 2007/11/10 05:28:58 $ $Name: jdom_1_1 $";
    private Iterator iterator;
    private Iterator nextIterator;
    private List stack = new ArrayList();

    public DescendantIterator(Parent parent) {
        if (parent == null) {
            throw new IllegalArgumentException("parent parameter was null");
        }
        this.iterator = parent.getContent().iterator();
    }

    private Iterator pop() {
        int size = this.stack.size();
        if (size != 0) {
            return (Iterator) this.stack.remove(size - 1);
        }
        throw new NoSuchElementException("empty stack");
    }

    private void push(Iterator it) {
        this.stack.add(it);
    }

    private boolean stackHasAnyNext() {
        int size = this.stack.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (((Iterator) this.stack.get(i5)).hasNext()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Iterator it = this.iterator;
        if (it != null && it.hasNext()) {
            return true;
        }
        Iterator it2 = this.nextIterator;
        return (it2 != null && it2.hasNext()) || stackHasAnyNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        if (this.nextIterator != null) {
            push(this.iterator);
            this.iterator = this.nextIterator;
            this.nextIterator = null;
        }
        while (!this.iterator.hasNext()) {
            if (this.stack.size() <= 0) {
                throw new NoSuchElementException("Somehow we lost our iterator");
            }
            this.iterator = pop();
        }
        Content content = (Content) this.iterator.next();
        if (content instanceof Element) {
            this.nextIterator = ((Element) content).getContent().iterator();
        }
        return content;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iterator.remove();
    }
}

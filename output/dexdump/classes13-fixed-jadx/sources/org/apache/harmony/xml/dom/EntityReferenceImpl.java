package org.apache.harmony.xml.dom;

import org.w3c.dom.EntityReference;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public class EntityReferenceImpl extends LeafNodeImpl implements EntityReference {
    private String name;

    EntityReferenceImpl(DocumentImpl document, String name) {
        super(document);
        this.name = name;
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public String getNodeName() {
        return this.name;
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public short getNodeType() {
        return (short) 5;
    }
}

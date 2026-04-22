package org.jdom.input;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import org.jdom.Content;
import org.jdom.DefaultJDOMFactory;
import org.jdom.DocType;
import org.jdom.Document;
import org.jdom.Element;
import org.jdom.JDOMFactory;
import org.jdom.Namespace;
import org.w3c.dom.Attr;
import org.w3c.dom.DocumentType;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class DOMBuilder {
    private static final String CVS_ID = "@(#) $RCSfile: DOMBuilder.java,v $ $Revision: 1.60 $ $Date: 2007/11/10 05:29:00 $ $Name: jdom_1_1 $";
    private String adapterClass;
    private JDOMFactory factory = new DefaultJDOMFactory();

    public DOMBuilder() {
    }

    public DOMBuilder(String str) {
        this.adapterClass = str;
    }

    private void buildTree(Node node, Document document, Element element, boolean z5) {
        String strSubstring;
        String strSubstring2;
        JDOMFactory jDOMFactory;
        Content contentText;
        JDOMFactory jDOMFactory2;
        Content contentProcessingInstruction;
        switch (node.getNodeType()) {
            case 1:
                String nodeName = node.getNodeName();
                int iIndexOf = nodeName.indexOf(58);
                if (iIndexOf >= 0) {
                    strSubstring = nodeName.substring(0, iIndexOf);
                    nodeName = nodeName.substring(iIndexOf + 1);
                } else {
                    strSubstring = GcodePreprocessorUtils.EMPTY;
                }
                String namespaceURI = node.getNamespaceURI();
                Element element2 = this.factory.element(nodeName, namespaceURI == null ? element == null ? Namespace.NO_NAMESPACE : element.getNamespace(strSubstring) : Namespace.getNamespace(strSubstring, namespaceURI));
                if (z5) {
                    document.setRootElement(element2);
                } else {
                    this.factory.addContent(element, element2);
                }
                NamedNodeMap attributes = node.getAttributes();
                int length = attributes.getLength();
                for (int i5 = 0; i5 < length; i5++) {
                    Attr attr = (Attr) attributes.item(i5);
                    String name = attr.getName();
                    if (name.startsWith("xmlns")) {
                        int iIndexOf2 = name.indexOf(58);
                        String strSubstring3 = iIndexOf2 >= 0 ? name.substring(iIndexOf2 + 1) : GcodePreprocessorUtils.EMPTY;
                        Namespace namespace = Namespace.getNamespace(strSubstring3, attr.getValue());
                        if (strSubstring.equals(strSubstring3)) {
                            element2.setNamespace(namespace);
                        } else {
                            this.factory.addNamespaceDeclaration(element2, namespace);
                        }
                    }
                }
                for (int i6 = 0; i6 < length; i6++) {
                    Attr attr2 = (Attr) attributes.item(i6);
                    String name2 = attr2.getName();
                    if (!name2.startsWith("xmlns")) {
                        int iIndexOf3 = name2.indexOf(58);
                        if (iIndexOf3 >= 0) {
                            strSubstring2 = name2.substring(0, iIndexOf3);
                            name2 = name2.substring(iIndexOf3 + 1);
                        } else {
                            strSubstring2 = GcodePreprocessorUtils.EMPTY;
                        }
                        this.factory.setAttribute(element2, this.factory.attribute(name2, attr2.getValue(), GcodePreprocessorUtils.EMPTY.equals(strSubstring2) ? Namespace.NO_NAMESPACE : element2.getNamespace(strSubstring2)));
                    }
                }
                NodeList childNodes = node.getChildNodes();
                if (childNodes != null) {
                    int length2 = childNodes.getLength();
                    for (int i7 = 0; i7 < length2; i7++) {
                        Node nodeItem = childNodes.item(i7);
                        if (nodeItem != null) {
                            buildTree(nodeItem, document, element2, false);
                        }
                    }
                    return;
                }
                return;
            case 2:
            case 6:
            default:
                return;
            case 3:
                String nodeValue = node.getNodeValue();
                jDOMFactory = this.factory;
                contentText = jDOMFactory.text(nodeValue);
                break;
            case 4:
                String nodeValue2 = node.getNodeValue();
                jDOMFactory = this.factory;
                contentText = jDOMFactory.cdata(nodeValue2);
                break;
            case 5:
                contentText = this.factory.entityRef(node.getNodeName());
                jDOMFactory = this.factory;
                break;
            case 7:
                if (z5) {
                    JDOMFactory jDOMFactory3 = this.factory;
                    contentProcessingInstruction = jDOMFactory3.processingInstruction(node.getNodeName(), node.getNodeValue());
                    jDOMFactory2 = jDOMFactory3;
                    jDOMFactory2.addContent(document, contentProcessingInstruction);
                    return;
                }
                jDOMFactory = this.factory;
                contentText = jDOMFactory.processingInstruction(node.getNodeName(), node.getNodeValue());
                break;
                break;
            case 8:
                if (z5) {
                    JDOMFactory jDOMFactory4 = this.factory;
                    contentProcessingInstruction = jDOMFactory4.comment(node.getNodeValue());
                    jDOMFactory2 = jDOMFactory4;
                    jDOMFactory2.addContent(document, contentProcessingInstruction);
                    return;
                }
                jDOMFactory = this.factory;
                contentText = jDOMFactory.comment(node.getNodeValue());
                break;
                break;
            case 9:
                NodeList childNodes2 = node.getChildNodes();
                int length3 = childNodes2.getLength();
                for (int i8 = 0; i8 < length3; i8++) {
                    buildTree(childNodes2.item(i8), document, element, true);
                }
                return;
            case 10:
                DocumentType documentType = (DocumentType) node;
                String publicId = documentType.getPublicId();
                String systemId = documentType.getSystemId();
                String internalSubset = documentType.getInternalSubset();
                DocType docType = this.factory.docType(documentType.getName());
                docType.setPublicID(publicId);
                docType.setSystemID(systemId);
                docType.setInternalSubset(internalSubset);
                contentProcessingInstruction = docType;
                jDOMFactory2 = this.factory;
                jDOMFactory2.addContent(document, contentProcessingInstruction);
                return;
        }
        jDOMFactory.addContent(element, contentText);
    }

    public Document build(org.w3c.dom.Document document) {
        Document document2 = this.factory.document(null);
        buildTree(document, document2, null, true);
        return document2;
    }

    public Element build(org.w3c.dom.Element element) {
        Document document = this.factory.document(null);
        buildTree(element, document, null, true);
        return document.getRootElement();
    }

    public JDOMFactory getFactory() {
        return this.factory;
    }

    public void setFactory(JDOMFactory jDOMFactory) {
        this.factory = jDOMFactory;
    }
}

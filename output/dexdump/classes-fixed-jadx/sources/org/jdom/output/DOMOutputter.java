package org.jdom.output;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import org.jdom.Attribute;
import org.jdom.CDATA;
import org.jdom.Comment;
import org.jdom.DocType;
import org.jdom.EntityRef;
import org.jdom.JDOMException;
import org.jdom.Namespace;
import org.jdom.ProcessingInstruction;
import org.jdom.Text;
import org.jdom.adapters.DOMAdapter;
import org.jdom.adapters.JAXPDOMAdapter;
import org.jdom.adapters.XercesDOMAdapter;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class DOMOutputter {
    private static final String CVS_ID = "@(#) $RCSfile: DOMOutputter.java,v $ $Revision: 1.43 $ $Date: 2007/11/10 05:29:01 $ $Name: jdom_1_1 $";
    private static final String DEFAULT_ADAPTER_CLASS = "org.jdom.adapters.XercesDOMAdapter";
    private String adapterClass;
    private boolean forceNamespaceAware;

    public DOMOutputter() {
    }

    public DOMOutputter(String str) {
        this.adapterClass = str;
    }

    private Document createDOMDocument(DocType docType) throws JDOMException {
        String str = this.adapterClass;
        try {
            try {
                return str != null ? ((DOMAdapter) Class.forName(str).newInstance()).createDocument(docType) : ((DOMAdapter) JAXPDOMAdapter.class.newInstance()).createDocument(docType);
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
                return ((DOMAdapter) XercesDOMAdapter.class.newInstance()).createDocument(docType);
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException unused2) {
            throw new JDOMException("No JAXP or default parser available");
        }
    }

    private static String getXmlnsTagFor(Namespace namespace) {
        if (namespace.getPrefix().equals(GcodePreprocessorUtils.EMPTY)) {
            return "xmlns";
        }
        StringBuffer stringBuffer = new StringBuffer("xmlns:");
        stringBuffer.append(namespace.getPrefix());
        return stringBuffer.toString();
    }

    private Attr output(Attribute attribute, Document document) throws JDOMException {
        try {
            Attr attrCreateAttributeNS = attribute.getNamespace() == Namespace.NO_NAMESPACE ? this.forceNamespaceAware ? document.createAttributeNS(null, attribute.getQualifiedName()) : document.createAttribute(attribute.getQualifiedName()) : document.createAttributeNS(attribute.getNamespaceURI(), attribute.getQualifiedName());
            attrCreateAttributeNS.setValue(attribute.getValue());
            return attrCreateAttributeNS;
        } catch (Exception e5) {
            StringBuffer stringBuffer = new StringBuffer("Exception outputting Attribute ");
            stringBuffer.append(attribute.getQualifiedName());
            throw new JDOMException(stringBuffer.toString(), e5);
        }
    }

    private Element output(org.jdom.Element element, Document document, NamespaceStack namespaceStack) throws JDOMException {
        Node nodeCreateEntityReference;
        try {
            int size = namespaceStack.size();
            Namespace namespace = element.getNamespace();
            Namespace namespace2 = Namespace.NO_NAMESPACE;
            Element elementCreateElementNS = namespace == namespace2 ? this.forceNamespaceAware ? document.createElementNS(null, element.getQualifiedName()) : document.createElement(element.getQualifiedName()) : document.createElementNS(element.getNamespaceURI(), element.getQualifiedName());
            Namespace namespace3 = element.getNamespace();
            if (namespace3 != Namespace.XML_NAMESPACE && (namespace3 != namespace2 || namespaceStack.getURI(GcodePreprocessorUtils.EMPTY) != null)) {
                if (!namespace3.getURI().equals(namespaceStack.getURI(namespace3.getPrefix()))) {
                    namespaceStack.push(namespace3);
                    elementCreateElementNS.setAttribute(getXmlnsTagFor(namespace3), namespace3.getURI());
                }
            }
            for (Namespace namespace4 : element.getAdditionalNamespaces()) {
                if (!namespace4.getURI().equals(namespaceStack.getURI(namespace4.getPrefix()))) {
                    elementCreateElementNS.setAttribute(getXmlnsTagFor(namespace4), namespace4.getURI());
                    namespaceStack.push(namespace4);
                }
            }
            for (Attribute attribute : element.getAttributes()) {
                elementCreateElementNS.setAttributeNode(output(attribute, document));
                Namespace namespace5 = attribute.getNamespace();
                Namespace namespace6 = Namespace.NO_NAMESPACE;
                if (namespace5 != namespace6 && namespace5 != Namespace.XML_NAMESPACE) {
                    if (!namespace5.getURI().equals(namespaceStack.getURI(namespace5.getPrefix()))) {
                        elementCreateElementNS.setAttribute(getXmlnsTagFor(namespace5), namespace5.getURI());
                        namespaceStack.push(namespace5);
                    }
                }
                if (attribute.getNamespace() != namespace6) {
                    elementCreateElementNS.setAttributeNS(attribute.getNamespaceURI(), attribute.getQualifiedName(), attribute.getValue());
                } else if (this.forceNamespaceAware) {
                    elementCreateElementNS.setAttributeNS(null, attribute.getQualifiedName(), attribute.getValue());
                } else {
                    elementCreateElementNS.setAttribute(attribute.getQualifiedName(), attribute.getValue());
                }
            }
            for (Object obj : element.getContent()) {
                if (obj instanceof org.jdom.Element) {
                    nodeCreateEntityReference = output((org.jdom.Element) obj, document, namespaceStack);
                } else if (obj instanceof String) {
                    nodeCreateEntityReference = document.createTextNode((String) obj);
                } else if (obj instanceof CDATA) {
                    nodeCreateEntityReference = document.createCDATASection(((CDATA) obj).getText());
                } else if (obj instanceof Text) {
                    nodeCreateEntityReference = document.createTextNode(((Text) obj).getText());
                } else if (obj instanceof Comment) {
                    nodeCreateEntityReference = document.createComment(((Comment) obj).getText());
                } else if (obj instanceof ProcessingInstruction) {
                    ProcessingInstruction processingInstruction = (ProcessingInstruction) obj;
                    nodeCreateEntityReference = document.createProcessingInstruction(processingInstruction.getTarget(), processingInstruction.getData());
                } else {
                    if (!(obj instanceof EntityRef)) {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("Element contained content with type:");
                        stringBuffer.append(obj.getClass().getName());
                        throw new JDOMException(stringBuffer.toString());
                    }
                    nodeCreateEntityReference = document.createEntityReference(((EntityRef) obj).getName());
                }
                elementCreateElementNS.appendChild(nodeCreateEntityReference);
            }
            while (namespaceStack.size() > size) {
                namespaceStack.pop();
            }
            return elementCreateElementNS;
        } catch (Exception e5) {
            StringBuffer stringBuffer2 = new StringBuffer("Exception outputting Element ");
            stringBuffer2.append(element.getQualifiedName());
            throw new JDOMException(stringBuffer2.toString(), e5);
        }
    }

    public boolean getForceNamespaceAware() {
        return this.forceNamespaceAware;
    }

    public Document output(org.jdom.Document document) throws JDOMException {
        Node nodeOutput;
        NamespaceStack namespaceStack = new NamespaceStack();
        try {
            Document documentCreateDOMDocument = createDOMDocument(document.getDocType());
            for (Object obj : document.getContent()) {
                if (obj instanceof org.jdom.Element) {
                    nodeOutput = output((org.jdom.Element) obj, documentCreateDOMDocument, namespaceStack);
                    Element documentElement = documentCreateDOMDocument.getDocumentElement();
                    if (documentElement == null) {
                        documentCreateDOMDocument.appendChild(nodeOutput);
                    } else {
                        documentCreateDOMDocument.replaceChild(nodeOutput, documentElement);
                    }
                } else {
                    if (obj instanceof Comment) {
                        nodeOutput = documentCreateDOMDocument.createComment(((Comment) obj).getText());
                    } else if (obj instanceof ProcessingInstruction) {
                        ProcessingInstruction processingInstruction = (ProcessingInstruction) obj;
                        nodeOutput = documentCreateDOMDocument.createProcessingInstruction(processingInstruction.getTarget(), processingInstruction.getData());
                    } else if (!(obj instanceof DocType)) {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("Document contained top-level content with type:");
                        stringBuffer.append(obj.getClass().getName());
                        throw new JDOMException(stringBuffer.toString());
                    }
                    documentCreateDOMDocument.appendChild(nodeOutput);
                }
            }
            return documentCreateDOMDocument;
        } catch (Throwable th) {
            throw new JDOMException("Exception outputting Document", th);
        }
    }

    public void setForceNamespaceAware(boolean z5) {
        this.forceNamespaceAware = z5;
    }
}

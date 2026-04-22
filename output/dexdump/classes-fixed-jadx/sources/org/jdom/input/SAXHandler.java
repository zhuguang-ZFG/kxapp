package org.jdom.input;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jdom.Comment;
import org.jdom.DefaultJDOMFactory;
import org.jdom.Document;
import org.jdom.Element;
import org.jdom.JDOMFactory;
import org.jdom.Namespace;
import org.jdom.Parent;
import org.jdom.ProcessingInstruction;
import org.jdom.Text;
import org.xml.sax.Attributes;
import org.xml.sax.DTDHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.ext.DeclHandler;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SAXHandler extends DefaultHandler implements LexicalHandler, DeclHandler, DTDHandler {
    private static final String CVS_ID = "@(#) $RCSfile: SAXHandler.java,v $ $Revision: 1.73 $ $Date: 2007/11/10 05:29:00 $ $Name: jdom_1_1 $";
    private static final Map attrNameToTypeMap;
    private boolean atRoot;
    private Element currentElement;
    private List declaredNamespaces;
    private Document document;
    private int entityDepth;
    private boolean expand;
    private Map externalEntities;
    private JDOMFactory factory;
    private boolean ignoringBoundaryWhite;
    private boolean ignoringWhite;
    private boolean inCDATA;
    private boolean inDTD;
    private boolean inInternalSubset;
    private StringBuffer internalSubset;
    private Locator locator;
    private boolean previousCDATA;
    private boolean suppress;
    private TextBuffer textBuffer;

    static {
        HashMap map = new HashMap(13);
        attrNameToTypeMap = map;
        map.put("CDATA", new Integer(1));
        map.put("ID", new Integer(2));
        map.put("IDREF", new Integer(3));
        map.put("IDREFS", new Integer(4));
        map.put("ENTITY", new Integer(5));
        map.put("ENTITIES", new Integer(6));
        map.put("NMTOKEN", new Integer(7));
        map.put("NMTOKENS", new Integer(8));
        map.put("NOTATION", new Integer(9));
        map.put("ENUMERATION", new Integer(10));
    }

    public SAXHandler() {
        this(null);
    }

    public SAXHandler(JDOMFactory jDOMFactory) {
        this.inDTD = false;
        this.inInternalSubset = false;
        this.previousCDATA = false;
        this.inCDATA = false;
        this.expand = true;
        this.suppress = false;
        this.entityDepth = 0;
        this.internalSubset = new StringBuffer();
        this.textBuffer = new TextBuffer();
        this.ignoringWhite = false;
        this.ignoringBoundaryWhite = false;
        this.factory = jDOMFactory == null ? new DefaultJDOMFactory() : jDOMFactory;
        this.atRoot = true;
        this.declaredNamespaces = new ArrayList();
        this.externalEntities = new HashMap();
        this.document = this.factory.document(null);
    }

    private void appendExternalId(String str, String str2) {
        if (str != null) {
            StringBuffer stringBuffer = this.internalSubset;
            stringBuffer.append(" PUBLIC \"");
            stringBuffer.append(str);
            stringBuffer.append('\"');
        }
        if (str2 != null) {
            if (str == null) {
                this.internalSubset.append(" SYSTEM ");
            } else {
                this.internalSubset.append(' ');
            }
            StringBuffer stringBuffer2 = this.internalSubset;
            stringBuffer2.append('\"');
            stringBuffer2.append(str2);
            stringBuffer2.append('\"');
        }
    }

    private static int getAttributeType(String str) {
        Integer num = (Integer) attrNameToTypeMap.get(str);
        return num == null ? (str == null || str.length() <= 0 || str.charAt(0) != '(') ? 0 : 10 : num.intValue();
    }

    private void transferNamespaces(Element element) {
        for (Namespace namespace : this.declaredNamespaces) {
            if (namespace != element.getNamespace()) {
                element.addNamespaceDeclaration(namespace);
            }
        }
        this.declaredNamespaces.clear();
    }

    @Override // org.xml.sax.ext.DeclHandler
    public void attributeDecl(String str, String str2, String str3, String str4, String str5) {
        if (this.inInternalSubset) {
            StringBuffer stringBuffer = this.internalSubset;
            stringBuffer.append("  <!ATTLIST ");
            stringBuffer.append(str);
            stringBuffer.append(' ');
            stringBuffer.append(str2);
            stringBuffer.append(' ');
            stringBuffer.append(str3);
            stringBuffer.append(' ');
            StringBuffer stringBuffer2 = this.internalSubset;
            if (str4 != null) {
                stringBuffer2.append(str4);
            } else {
                stringBuffer2.append('\"');
                stringBuffer2.append(str5);
                stringBuffer2.append('\"');
            }
            if (str4 != null && str4.equals("#FIXED")) {
                StringBuffer stringBuffer3 = this.internalSubset;
                stringBuffer3.append(" \"");
                stringBuffer3.append(str5);
                stringBuffer3.append('\"');
            }
            this.internalSubset.append(">\n");
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i5, int i6) throws SAXException {
        if (this.suppress || i6 == 0) {
            return;
        }
        if (this.previousCDATA != this.inCDATA) {
            flushCharacters();
        }
        this.textBuffer.append(cArr, i5, i6);
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void comment(char[] cArr, int i5, int i6) throws SAXException {
        JDOMFactory jDOMFactory;
        Parent currentElement;
        Comment comment;
        if (this.suppress) {
            return;
        }
        flushCharacters();
        String str = new String(cArr, i5, i6);
        boolean z5 = this.inDTD;
        if (z5 && this.inInternalSubset && !this.expand) {
            StringBuffer stringBuffer = this.internalSubset;
            stringBuffer.append("  <!--");
            stringBuffer.append(str);
            stringBuffer.append("-->\n");
            return;
        }
        if (z5 || str.equals(GcodePreprocessorUtils.EMPTY)) {
            return;
        }
        if (this.atRoot) {
            jDOMFactory = this.factory;
            currentElement = this.document;
            comment = jDOMFactory.comment(str);
        } else {
            jDOMFactory = this.factory;
            currentElement = getCurrentElement();
            comment = this.factory.comment(str);
        }
        jDOMFactory.addContent(currentElement, comment);
    }

    @Override // org.xml.sax.ext.DeclHandler
    public void elementDecl(String str, String str2) {
        if (this.inInternalSubset) {
            StringBuffer stringBuffer = this.internalSubset;
            stringBuffer.append("  <!ELEMENT ");
            stringBuffer.append(str);
            stringBuffer.append(' ');
            stringBuffer.append(str2);
            stringBuffer.append(">\n");
        }
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endCDATA() {
        if (this.suppress) {
            return;
        }
        this.previousCDATA = true;
        this.inCDATA = false;
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endDTD() {
        this.document.getDocType().setInternalSubset(this.internalSubset.toString());
        this.inDTD = false;
        this.inInternalSubset = false;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) throws SAXException {
        if (this.suppress) {
            return;
        }
        flushCharacters();
        if (this.atRoot) {
            StringBuffer stringBuffer = new StringBuffer("Ill-formed XML document (missing opening tag for ");
            stringBuffer.append(str2);
            stringBuffer.append(")");
            throw new SAXException(stringBuffer.toString());
        }
        Parent parent = this.currentElement.getParent();
        if (parent instanceof Document) {
            this.atRoot = true;
        } else {
            this.currentElement = (Element) parent;
        }
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endEntity(String str) {
        int i5 = this.entityDepth - 1;
        this.entityDepth = i5;
        if (i5 == 0) {
            this.suppress = false;
        }
        if (str.equals("[dtd]")) {
            this.inInternalSubset = true;
        }
    }

    @Override // org.xml.sax.ext.DeclHandler
    public void externalEntityDecl(String str, String str2, String str3) {
        this.externalEntities.put(str, new String[]{str2, str3});
        if (this.inInternalSubset) {
            StringBuffer stringBuffer = this.internalSubset;
            stringBuffer.append("  <!ENTITY ");
            stringBuffer.append(str);
            appendExternalId(str2, str3);
            this.internalSubset.append(">\n");
        }
    }

    public void flushCharacters() throws SAXException {
        if (!this.ignoringBoundaryWhite || !this.textBuffer.isAllWhitespace()) {
            flushCharacters(this.textBuffer.toString());
        }
        this.textBuffer.clear();
    }

    public void flushCharacters(String str) throws SAXException {
        JDOMFactory jDOMFactory;
        Element currentElement;
        Text text;
        if (str.length() != 0) {
            if (this.previousCDATA) {
                jDOMFactory = this.factory;
                currentElement = getCurrentElement();
                text = this.factory.cdata(str);
            } else {
                jDOMFactory = this.factory;
                currentElement = getCurrentElement();
                text = this.factory.text(str);
            }
            jDOMFactory.addContent(currentElement, text);
        }
        this.previousCDATA = this.inCDATA;
    }

    public Element getCurrentElement() throws SAXException {
        Element element = this.currentElement;
        if (element != null) {
            return element;
        }
        throw new SAXException("Ill-formed XML document (multiple root elements detected)");
    }

    public Document getDocument() {
        return this.document;
    }

    public Locator getDocumentLocator() {
        return this.locator;
    }

    public boolean getExpandEntities() {
        return this.expand;
    }

    public JDOMFactory getFactory() {
        return this.factory;
    }

    public boolean getIgnoringBoundaryWhitespace() {
        return this.ignoringBoundaryWhite;
    }

    public boolean getIgnoringElementContentWhitespace() {
        return this.ignoringWhite;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] cArr, int i5, int i6) throws SAXException {
        if (this.ignoringWhite) {
            return;
        }
        characters(cArr, i5, i6);
    }

    @Override // org.xml.sax.ext.DeclHandler
    public void internalEntityDecl(String str, String str2) {
        StringBuffer stringBuffer;
        if (this.inInternalSubset) {
            this.internalSubset.append("  <!ENTITY ");
            if (str.startsWith("%")) {
                stringBuffer = this.internalSubset;
                stringBuffer.append("% ");
                str = str.substring(1);
            } else {
                stringBuffer = this.internalSubset;
            }
            stringBuffer.append(str);
            StringBuffer stringBuffer2 = this.internalSubset;
            stringBuffer2.append(" \"");
            stringBuffer2.append(str2);
            stringBuffer2.append("\">\n");
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.DTDHandler
    public void notationDecl(String str, String str2, String str3) {
        if (this.inInternalSubset) {
            StringBuffer stringBuffer = this.internalSubset;
            stringBuffer.append("  <!NOTATION ");
            stringBuffer.append(str);
            appendExternalId(str2, str3);
            this.internalSubset.append(">\n");
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void processingInstruction(String str, String str2) throws SAXException {
        JDOMFactory jDOMFactory;
        Parent currentElement;
        ProcessingInstruction processingInstruction;
        if (this.suppress) {
            return;
        }
        flushCharacters();
        if (this.atRoot) {
            jDOMFactory = this.factory;
            currentElement = this.document;
            processingInstruction = jDOMFactory.processingInstruction(str, str2);
        } else {
            jDOMFactory = this.factory;
            currentElement = getCurrentElement();
            processingInstruction = this.factory.processingInstruction(str, str2);
        }
        jDOMFactory.addContent(currentElement, processingInstruction);
    }

    public void pushElement(Element element) {
        if (this.atRoot) {
            this.document.setRootElement(element);
            this.atRoot = false;
        } else {
            this.factory.addContent(this.currentElement, element);
        }
        this.currentElement = element;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
        this.locator = locator;
    }

    public void setExpandEntities(boolean z5) {
        this.expand = z5;
    }

    public void setIgnoringBoundaryWhitespace(boolean z5) {
        this.ignoringBoundaryWhite = z5;
    }

    public void setIgnoringElementContentWhitespace(boolean z5) {
        this.ignoringWhite = z5;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void skippedEntity(String str) throws SAXException {
        if (str.startsWith("%")) {
            return;
        }
        flushCharacters();
        this.factory.addContent(getCurrentElement(), this.factory.entityRef(str));
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void startCDATA() {
        if (this.suppress) {
            return;
        }
        this.inCDATA = true;
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void startDTD(String str, String str2, String str3) throws SAXException {
        flushCharacters();
        JDOMFactory jDOMFactory = this.factory;
        jDOMFactory.addContent(this.document, jDOMFactory.docType(str, str2, str3));
        this.inDTD = true;
        this.inInternalSubset = true;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() {
        Locator locator = this.locator;
        if (locator != null) {
            this.document.setBaseURI(locator.getSystemId());
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        if (this.suppress) {
            return;
        }
        Element element = (str == null || str.equals(GcodePreprocessorUtils.EMPTY)) ? this.factory.element(str2) : this.factory.element(str2, Namespace.getNamespace(!str3.equals(str2) ? str3.substring(0, str3.indexOf(":")) : GcodePreprocessorUtils.EMPTY, str));
        if (this.declaredNamespaces.size() > 0) {
            transferNamespaces(element);
        }
        int length = attributes.getLength();
        for (int i5 = 0; i5 < length; i5++) {
            String localName = attributes.getLocalName(i5);
            String qName = attributes.getQName(i5);
            int attributeType = getAttributeType(attributes.getType(i5));
            if (!qName.startsWith("xmlns:") && !qName.equals("xmlns")) {
                this.factory.setAttribute(element, (GcodePreprocessorUtils.EMPTY.equals(localName) && qName.indexOf(":") == -1) ? this.factory.attribute(qName, attributes.getValue(i5), attributeType) : !qName.equals(localName) ? this.factory.attribute(localName, attributes.getValue(i5), attributeType, Namespace.getNamespace(qName.substring(0, qName.indexOf(":")), attributes.getURI(i5))) : this.factory.attribute(localName, attributes.getValue(i5), attributeType));
            }
        }
        flushCharacters();
        if (this.atRoot) {
            this.document.setRootElement(element);
            this.atRoot = false;
        } else {
            this.factory.addContent(getCurrentElement(), element);
        }
        this.currentElement = element;
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void startEntity(String str) throws SAXException {
        String str2;
        String str3;
        int i5 = this.entityDepth + 1;
        this.entityDepth = i5;
        if (this.expand || i5 > 1) {
            return;
        }
        if (str.equals("[dtd]")) {
            this.inInternalSubset = false;
            return;
        }
        if (this.inDTD || str.equals("amp") || str.equals("lt") || str.equals("gt") || str.equals("apos") || str.equals("quot") || this.expand) {
            return;
        }
        String[] strArr = (String[]) this.externalEntities.get(str);
        if (strArr != null) {
            str2 = strArr[0];
            str3 = strArr[1];
        } else {
            str2 = null;
            str3 = null;
        }
        if (!this.atRoot) {
            flushCharacters();
            this.factory.addContent(getCurrentElement(), this.factory.entityRef(str, str2, str3));
        }
        this.suppress = true;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startPrefixMapping(String str, String str2) {
        if (this.suppress) {
            return;
        }
        this.declaredNamespaces.add(Namespace.getNamespace(str, str2));
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.DTDHandler
    public void unparsedEntityDecl(String str, String str2, String str3, String str4) {
        if (this.inInternalSubset) {
            StringBuffer stringBuffer = this.internalSubset;
            stringBuffer.append("  <!ENTITY ");
            stringBuffer.append(str);
            appendExternalId(str2, str3);
            StringBuffer stringBuffer2 = this.internalSubset;
            stringBuffer2.append(" NDATA ");
            stringBuffer2.append(str4);
            this.internalSubset.append(">\n");
        }
    }
}

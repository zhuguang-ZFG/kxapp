package org.jdom.output;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.jdom.Attribute;
import org.jdom.CDATA;
import org.jdom.Comment;
import org.jdom.Content;
import org.jdom.DocType;
import org.jdom.Document;
import org.jdom.Element;
import org.jdom.EntityRef;
import org.jdom.JDOMException;
import org.jdom.Namespace;
import org.jdom.ProcessingInstruction;
import org.jdom.Text;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.DTDHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.SAXParseException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DeclHandler;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.XMLReaderFactory;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SAXOutputter {
    private static final String CVS_ID = "@(#) $RCSfile: SAXOutputter.java,v $ $Revision: 1.40 $ $Date: 2007/11/10 05:29:01 $ $Name: jdom_1_1 $";
    private static final String DECL_HANDLER_ALT_PROPERTY = "http://xml.org/sax/handlers/DeclHandler";
    private static final String DECL_HANDLER_SAX_PROPERTY = "http://xml.org/sax/properties/declaration-handler";
    private static final String LEXICAL_HANDLER_ALT_PROPERTY = "http://xml.org/sax/handlers/LexicalHandler";
    private static final String LEXICAL_HANDLER_SAX_PROPERTY = "http://xml.org/sax/properties/lexical-handler";
    private static final String NAMESPACES_SAX_FEATURE = "http://xml.org/sax/features/namespaces";
    private static final String NS_PREFIXES_SAX_FEATURE = "http://xml.org/sax/features/namespace-prefixes";
    private static final String VALIDATION_SAX_FEATURE = "http://xml.org/sax/features/validation";
    private static final String[] attrTypeToNameMap = {"CDATA", "CDATA", "ID", "IDREF", "IDREFS", "ENTITY", "ENTITIES", "NMTOKEN", "NMTOKENS", "NOTATION", "NMTOKEN"};
    private ContentHandler contentHandler;
    private DeclHandler declHandler;
    private boolean declareNamespaces;
    private DTDHandler dtdHandler;
    private EntityResolver entityResolver;
    private ErrorHandler errorHandler;
    private LexicalHandler lexicalHandler;
    private JDOMLocator locator;
    private boolean reportDtdEvents;

    public SAXOutputter() {
        this.declareNamespaces = false;
        this.reportDtdEvents = true;
        this.locator = null;
    }

    public SAXOutputter(ContentHandler contentHandler) {
        this(contentHandler, null, null, null, null);
    }

    public SAXOutputter(ContentHandler contentHandler, ErrorHandler errorHandler, DTDHandler dTDHandler, EntityResolver entityResolver) {
        this(contentHandler, errorHandler, dTDHandler, entityResolver, null);
    }

    public SAXOutputter(ContentHandler contentHandler, ErrorHandler errorHandler, DTDHandler dTDHandler, EntityResolver entityResolver, LexicalHandler lexicalHandler) {
        this.declareNamespaces = false;
        this.reportDtdEvents = true;
        this.locator = null;
        this.contentHandler = contentHandler;
        this.errorHandler = errorHandler;
        this.dtdHandler = dTDHandler;
        this.entityResolver = entityResolver;
        this.lexicalHandler = lexicalHandler;
    }

    private AttributesImpl addNsAttribute(AttributesImpl attributesImpl, Namespace namespace) {
        String string;
        if (this.declareNamespaces) {
            if (attributesImpl == null) {
                attributesImpl = new AttributesImpl();
            }
            if (namespace.getPrefix().equals(GcodePreprocessorUtils.EMPTY)) {
                string = "xmlns";
            } else {
                StringBuffer stringBuffer = new StringBuffer("xmlns:");
                stringBuffer.append(namespace.getPrefix());
                string = stringBuffer.toString();
            }
            attributesImpl.addAttribute(GcodePreprocessorUtils.EMPTY, GcodePreprocessorUtils.EMPTY, string, "CDATA", namespace.getURI());
        }
        return attributesImpl;
    }

    private void cdata(String str) throws JDOMException {
        try {
            LexicalHandler lexicalHandler = this.lexicalHandler;
            if (lexicalHandler == null) {
                characters(str);
                return;
            }
            lexicalHandler.startCDATA();
            characters(str);
            this.lexicalHandler.endCDATA();
        } catch (SAXException e5) {
            throw new JDOMException("Exception in CDATA", e5);
        }
    }

    private void characters(String str) throws JDOMException {
        char[] charArray = str.toCharArray();
        try {
            this.contentHandler.characters(charArray, 0, charArray.length);
        } catch (SAXException e5) {
            throw new JDOMException("Exception in characters", e5);
        }
    }

    private void comment(String str) throws JDOMException {
        if (this.lexicalHandler != null) {
            char[] charArray = str.toCharArray();
            try {
                this.lexicalHandler.comment(charArray, 0, charArray.length);
            } catch (SAXException e5) {
                throw new JDOMException("Exception in comment", e5);
            }
        }
    }

    private XMLReader createDTDParser() throws JDOMException {
        try {
            XMLReader xMLReaderCreateParser = createParser();
            if (getDTDHandler() != null) {
                xMLReaderCreateParser.setDTDHandler(getDTDHandler());
            }
            if (getEntityResolver() != null) {
                xMLReaderCreateParser.setEntityResolver(getEntityResolver());
            }
            if (getLexicalHandler() != null) {
                try {
                    try {
                        xMLReaderCreateParser.setProperty(LEXICAL_HANDLER_SAX_PROPERTY, getLexicalHandler());
                    } catch (SAXException unused) {
                    }
                } catch (SAXException unused2) {
                    xMLReaderCreateParser.setProperty(LEXICAL_HANDLER_ALT_PROPERTY, getLexicalHandler());
                }
            }
            if (getDeclHandler() != null) {
                try {
                    try {
                        xMLReaderCreateParser.setProperty(DECL_HANDLER_SAX_PROPERTY, getDeclHandler());
                    } catch (SAXException unused3) {
                    }
                } catch (SAXException unused4) {
                    xMLReaderCreateParser.setProperty(DECL_HANDLER_ALT_PROPERTY, getDeclHandler());
                }
            }
            xMLReaderCreateParser.setErrorHandler(new DefaultHandler());
            return xMLReaderCreateParser;
        } catch (Exception e5) {
            throw new JDOMException("Error in SAX parser allocation", e5);
        }
    }

    private void documentLocator(Document document) {
        String publicID;
        String systemID;
        DocType docType;
        this.locator = new JDOMLocator();
        if (document == null || (docType = document.getDocType()) == null) {
            publicID = null;
            systemID = null;
        } else {
            publicID = docType.getPublicID();
            systemID = docType.getSystemID();
        }
        this.locator.setPublicId(publicID);
        this.locator.setSystemId(systemID);
        this.locator.setLineNumber(-1);
        this.locator.setColumnNumber(-1);
        this.contentHandler.setDocumentLocator(this.locator);
    }

    private void dtdEvents(Document document) throws JDOMException {
        DocType docType = document.getDocType();
        if (docType != null) {
            if (this.dtdHandler == null && this.declHandler == null) {
                return;
            }
            try {
                createDTDParser().parse(new InputSource(new StringReader(new XMLOutputter().outputString(docType))));
            } catch (IOException e5) {
                throw new JDOMException("DTD parsing error", e5);
            } catch (SAXParseException unused) {
            } catch (SAXException e6) {
                throw new JDOMException("DTD parsing error", e6);
            }
        }
    }

    private void element(Element element, NamespaceStack namespaceStack) throws JDOMException {
        int size = namespaceStack.size();
        startElement(element, startPrefixMapping(element, namespaceStack));
        elementContent(element.getContent(), namespaceStack);
        JDOMLocator jDOMLocator = this.locator;
        if (jDOMLocator != null) {
            jDOMLocator.setNode(element);
        }
        endElement(element);
        endPrefixMapping(namespaceStack, size);
    }

    private void elementContent(List list, NamespaceStack namespaceStack) throws JDOMException {
        for (Object obj : list) {
            if (obj instanceof Content) {
                elementContent((Content) obj, namespaceStack);
            } else {
                StringBuffer stringBuffer = new StringBuffer("Invalid element content: ");
                stringBuffer.append(obj);
                handleError(new JDOMException(stringBuffer.toString()));
            }
        }
    }

    private void elementContent(Content content, NamespaceStack namespaceStack) throws JDOMException {
        JDOMLocator jDOMLocator = this.locator;
        if (jDOMLocator != null) {
            jDOMLocator.setNode(content);
        }
        if (content instanceof Element) {
            element((Element) content, namespaceStack);
            return;
        }
        if (content instanceof CDATA) {
            cdata(((CDATA) content).getText());
            return;
        }
        if (content instanceof Text) {
            characters(((Text) content).getText());
            return;
        }
        if (content instanceof ProcessingInstruction) {
            processingInstruction((ProcessingInstruction) content);
            return;
        }
        if (content instanceof Comment) {
            comment(((Comment) content).getText());
        } else {
            if (content instanceof EntityRef) {
                entityRef((EntityRef) content);
                return;
            }
            StringBuffer stringBuffer = new StringBuffer("Invalid element content: ");
            stringBuffer.append(content);
            handleError(new JDOMException(stringBuffer.toString()));
        }
    }

    private void endDocument() throws JDOMException {
        try {
            this.contentHandler.endDocument();
            this.locator = null;
        } catch (SAXException e5) {
            throw new JDOMException("Exception in endDocument", e5);
        }
    }

    private void endElement(Element element) throws JDOMException {
        try {
            this.contentHandler.endElement(element.getNamespaceURI(), element.getName(), element.getQualifiedName());
        } catch (SAXException e5) {
            throw new JDOMException("Exception in endElement", e5);
        }
    }

    private void endPrefixMapping(NamespaceStack namespaceStack, int i5) throws JDOMException {
        while (namespaceStack.size() > i5) {
            try {
                this.contentHandler.endPrefixMapping(namespaceStack.pop());
            } catch (SAXException e5) {
                throw new JDOMException("Exception in endPrefixMapping", e5);
            }
        }
    }

    private void entityRef(EntityRef entityRef) throws JDOMException {
        if (entityRef != null) {
            try {
                this.contentHandler.skippedEntity(entityRef.getName());
            } catch (SAXException e5) {
                throw new JDOMException("Exception in entityRef", e5);
            }
        }
    }

    private static String getAttributeTypeName(int i5) {
        if (i5 < 0 || i5 >= attrTypeToNameMap.length) {
            i5 = 0;
        }
        return attrTypeToNameMap[i5];
    }

    private void handleError(JDOMException jDOMException) throws JDOMException {
        ErrorHandler errorHandler = this.errorHandler;
        if (errorHandler == null) {
            throw jDOMException;
        }
        try {
            errorHandler.error(new SAXParseException(jDOMException.getMessage(), null, jDOMException));
        } catch (SAXException e5) {
            if (!(e5.getException() instanceof JDOMException)) {
                throw new JDOMException(e5.getMessage(), e5);
            }
            throw ((JDOMException) e5.getException());
        }
    }

    private void processingInstruction(ProcessingInstruction processingInstruction) throws JDOMException {
        if (processingInstruction != null) {
            try {
                this.contentHandler.processingInstruction(processingInstruction.getTarget(), processingInstruction.getData());
            } catch (SAXException e5) {
                throw new JDOMException("Exception in processingInstruction", e5);
            }
        }
    }

    private void startDocument() throws JDOMException {
        try {
            this.contentHandler.startDocument();
        } catch (SAXException e5) {
            throw new JDOMException("Exception in startDocument", e5);
        }
    }

    private void startElement(Element element, Attributes attributes) throws JDOMException {
        String namespaceURI = element.getNamespaceURI();
        String name = element.getName();
        String qualifiedName = element.getQualifiedName();
        AttributesImpl attributesImpl = attributes != null ? new AttributesImpl(attributes) : new AttributesImpl();
        for (Attribute attribute : element.getAttributes()) {
            attributesImpl.addAttribute(attribute.getNamespaceURI(), attribute.getName(), attribute.getQualifiedName(), getAttributeTypeName(attribute.getAttributeType()), attribute.getValue());
        }
        try {
            this.contentHandler.startElement(namespaceURI, name, qualifiedName, attributesImpl);
        } catch (SAXException e5) {
            throw new JDOMException("Exception in startElement", e5);
        }
    }

    private Attributes startPrefixMapping(Element element, NamespaceStack namespaceStack) throws JDOMException {
        Namespace namespace = element.getNamespace();
        AttributesImpl attributesImplAddNsAttribute = null;
        if (namespace != Namespace.XML_NAMESPACE) {
            String prefix = namespace.getPrefix();
            if (!namespace.getURI().equals(namespaceStack.getURI(prefix))) {
                namespaceStack.push(namespace);
                attributesImplAddNsAttribute = addNsAttribute(null, namespace);
                try {
                    this.contentHandler.startPrefixMapping(prefix, namespace.getURI());
                } catch (SAXException e5) {
                    throw new JDOMException("Exception in startPrefixMapping", e5);
                }
            }
        }
        List<Namespace> additionalNamespaces = element.getAdditionalNamespaces();
        if (additionalNamespaces != null) {
            for (Namespace namespace2 : additionalNamespaces) {
                String prefix2 = namespace2.getPrefix();
                if (!namespace2.getURI().equals(namespaceStack.getURI(prefix2))) {
                    namespaceStack.push(namespace2);
                    attributesImplAddNsAttribute = addNsAttribute(attributesImplAddNsAttribute, namespace2);
                    try {
                        this.contentHandler.startPrefixMapping(prefix2, namespace2.getURI());
                    } catch (SAXException e6) {
                        throw new JDOMException("Exception in startPrefixMapping", e6);
                    }
                }
            }
        }
        return attributesImplAddNsAttribute;
    }

    public XMLReader createParser() {
        XMLReader xMLReader = null;
        try {
            Class<?> cls = Class.forName("javax.xml.parsers.SAXParserFactory");
            Object objInvoke = cls.getMethod("newSAXParser", null).invoke(cls.getMethod("newInstance", null).invoke(null, null), null);
            xMLReader = (XMLReader) objInvoke.getClass().getMethod("getXMLReader", null).invoke(objInvoke, null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return xMLReader == null ? XMLReaderFactory.createXMLReader("org.apache.xerces.parsers.SAXParser") : xMLReader;
    }

    public ContentHandler getContentHandler() {
        return this.contentHandler;
    }

    public DTDHandler getDTDHandler() {
        return this.dtdHandler;
    }

    public DeclHandler getDeclHandler() {
        return this.declHandler;
    }

    public EntityResolver getEntityResolver() {
        return this.entityResolver;
    }

    public ErrorHandler getErrorHandler() {
        return this.errorHandler;
    }

    public boolean getFeature(String str) throws SAXNotRecognizedException {
        if (NS_PREFIXES_SAX_FEATURE.equals(str)) {
            return this.declareNamespaces;
        }
        if (NAMESPACES_SAX_FEATURE.equals(str)) {
            return true;
        }
        if (VALIDATION_SAX_FEATURE.equals(str)) {
            return this.reportDtdEvents;
        }
        throw new SAXNotRecognizedException(str);
    }

    public LexicalHandler getLexicalHandler() {
        return this.lexicalHandler;
    }

    public JDOMLocator getLocator() {
        if (this.locator != null) {
            return new JDOMLocator(this.locator);
        }
        return null;
    }

    public Object getProperty(String str) throws SAXNotRecognizedException {
        if (LEXICAL_HANDLER_SAX_PROPERTY.equals(str) || LEXICAL_HANDLER_ALT_PROPERTY.equals(str)) {
            return getLexicalHandler();
        }
        if (DECL_HANDLER_SAX_PROPERTY.equals(str) || DECL_HANDLER_ALT_PROPERTY.equals(str)) {
            return getDeclHandler();
        }
        throw new SAXNotRecognizedException(str);
    }

    public boolean getReportDTDEvents() {
        return this.reportDtdEvents;
    }

    public boolean getReportNamespaceDeclarations() {
        return this.declareNamespaces;
    }

    public void output(List list) throws JDOMException {
        if (list == null || list.size() == 0) {
            return;
        }
        documentLocator(null);
        startDocument();
        elementContent(list, new NamespaceStack());
        endDocument();
    }

    public void output(Document document) throws JDOMException {
        if (document == null) {
            return;
        }
        documentLocator(document);
        startDocument();
        if (this.reportDtdEvents) {
            dtdEvents(document);
        }
        for (Object obj : document.getContent()) {
            this.locator.setNode(obj);
            if (obj instanceof Element) {
                element(document.getRootElement(), new NamespaceStack());
            } else if (obj instanceof ProcessingInstruction) {
                processingInstruction((ProcessingInstruction) obj);
            } else if (obj instanceof Comment) {
                comment(((Comment) obj).getText());
            }
        }
        endDocument();
    }

    public void output(Element element) throws JDOMException {
        if (element == null) {
            return;
        }
        documentLocator(null);
        startDocument();
        elementContent(element, new NamespaceStack());
        endDocument();
    }

    public void outputFragment(List list) throws JDOMException {
        if (list == null || list.size() == 0) {
            return;
        }
        elementContent(list, new NamespaceStack());
    }

    public void outputFragment(Content content) throws JDOMException {
        if (content == null) {
            return;
        }
        elementContent(content, new NamespaceStack());
    }

    public void setContentHandler(ContentHandler contentHandler) {
        this.contentHandler = contentHandler;
    }

    public void setDTDHandler(DTDHandler dTDHandler) {
        this.dtdHandler = dTDHandler;
    }

    public void setDeclHandler(DeclHandler declHandler) {
        this.declHandler = declHandler;
    }

    public void setEntityResolver(EntityResolver entityResolver) {
        this.entityResolver = entityResolver;
    }

    public void setErrorHandler(ErrorHandler errorHandler) {
        this.errorHandler = errorHandler;
    }

    public void setFeature(String str, boolean z5) throws SAXNotRecognizedException, SAXNotSupportedException {
        if (NS_PREFIXES_SAX_FEATURE.equals(str)) {
            setReportNamespaceDeclarations(z5);
            return;
        }
        if (NAMESPACES_SAX_FEATURE.equals(str)) {
            if (!z5) {
                throw new SAXNotSupportedException(str);
            }
        } else {
            if (!VALIDATION_SAX_FEATURE.equals(str)) {
                throw new SAXNotRecognizedException(str);
            }
            setReportDTDEvents(z5);
        }
    }

    public void setLexicalHandler(LexicalHandler lexicalHandler) {
        this.lexicalHandler = lexicalHandler;
    }

    public void setProperty(String str, Object obj) throws SAXNotRecognizedException {
        if (LEXICAL_HANDLER_SAX_PROPERTY.equals(str) || LEXICAL_HANDLER_ALT_PROPERTY.equals(str)) {
            setLexicalHandler((LexicalHandler) obj);
        } else {
            if (!DECL_HANDLER_SAX_PROPERTY.equals(str) && !DECL_HANDLER_ALT_PROPERTY.equals(str)) {
                throw new SAXNotRecognizedException(str);
            }
            setDeclHandler((DeclHandler) obj);
        }
    }

    public void setReportDTDEvents(boolean z5) {
        this.reportDtdEvents = z5;
    }

    public void setReportNamespaceDeclarations(boolean z5) {
        this.declareNamespaces = z5;
    }
}

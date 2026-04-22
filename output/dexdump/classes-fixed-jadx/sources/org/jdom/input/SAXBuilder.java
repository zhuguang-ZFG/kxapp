package org.jdom.input;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.File;
import java.io.InputStream;
import java.io.Reader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import org.jdom.DefaultJDOMFactory;
import org.jdom.Document;
import org.jdom.JDOMException;
import org.jdom.JDOMFactory;
import org.xml.sax.DTDHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.SAXParseException;
import org.xml.sax.XMLFilter;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.XMLReaderFactory;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SAXBuilder {
    private static final String CVS_ID = "@(#) $RCSfile: SAXBuilder.java,v $ $Revision: 1.92 $ $Date: 2007/11/10 05:29:00 $ $Name: jdom_1_1 $";
    private static final String DEFAULT_SAX_DRIVER = "org.apache.xerces.parsers.SAXParser";
    static /* synthetic */ Class class$java$util$Map;
    private boolean expand;
    private JDOMFactory factory;
    private HashMap features;
    private boolean ignoringBoundaryWhite;
    private boolean ignoringWhite;
    private HashMap properties;
    private boolean reuseParser;
    private DTDHandler saxDTDHandler;
    private String saxDriverClass;
    private EntityResolver saxEntityResolver;
    private ErrorHandler saxErrorHandler;
    private XMLReader saxParser;
    private XMLFilter saxXMLFilter;
    private boolean validate;

    public SAXBuilder() {
        this(false);
    }

    public SAXBuilder(String str) {
        this(str, false);
    }

    public SAXBuilder(String str, boolean z5) {
        this.expand = true;
        this.saxErrorHandler = null;
        this.saxEntityResolver = null;
        this.saxDTDHandler = null;
        this.saxXMLFilter = null;
        this.factory = new DefaultJDOMFactory();
        this.ignoringWhite = false;
        this.ignoringBoundaryWhite = false;
        this.features = new HashMap(5);
        this.properties = new HashMap(5);
        this.reuseParser = true;
        this.saxParser = null;
        this.saxDriverClass = str;
        this.validate = z5;
    }

    public SAXBuilder(boolean z5) {
        this.expand = true;
        this.saxErrorHandler = null;
        this.saxEntityResolver = null;
        this.saxDTDHandler = null;
        this.saxXMLFilter = null;
        this.factory = new DefaultJDOMFactory();
        this.ignoringWhite = false;
        this.ignoringBoundaryWhite = false;
        this.features = new HashMap(5);
        this.properties = new HashMap(5);
        this.reuseParser = true;
        this.saxParser = null;
        this.validate = z5;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e5) {
            throw new NoClassDefFoundError(e5.getMessage());
        }
    }

    private static URL fileToURL(File file) {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        String absolutePath = file.getAbsolutePath();
        char c6 = File.separatorChar;
        if (c6 != '/') {
            absolutePath = absolutePath.replace(c6, '/');
        }
        if (!absolutePath.startsWith("/")) {
            stringBuffer.append('/');
        }
        int length = absolutePath.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = absolutePath.charAt(i5);
            if (cCharAt == ' ') {
                str = "%20";
            } else if (cCharAt == '#') {
                str = "%23";
            } else if (cCharAt == '%') {
                str = "%25";
            } else if (cCharAt == '&') {
                str = "%26";
            } else if (cCharAt == ';') {
                str = "%3B";
            } else if (cCharAt == '<') {
                str = "%3C";
            } else if (cCharAt == '=') {
                str = "%3D";
            } else if (cCharAt == '>') {
                str = "%3E";
            } else if (cCharAt == '?') {
                str = "%3F";
            } else if (cCharAt == '~') {
                str = "%7E";
            } else {
                stringBuffer.append(cCharAt);
            }
            stringBuffer.append(str);
        }
        if (!absolutePath.endsWith("/") && file.isDirectory()) {
            stringBuffer.append('/');
        }
        return new URL("file", GcodePreprocessorUtils.EMPTY, stringBuffer.toString());
    }

    private void internalSetFeature(XMLReader xMLReader, String str, boolean z5, String str2) throws JDOMException {
        try {
            xMLReader.setFeature(str, z5);
        } catch (SAXNotRecognizedException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str2);
            stringBuffer.append(" feature not recognized for SAX driver ");
            stringBuffer.append(xMLReader.getClass().getName());
            throw new JDOMException(stringBuffer.toString());
        } catch (SAXNotSupportedException unused2) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str2);
            stringBuffer2.append(" feature not supported for SAX driver ");
            stringBuffer2.append(xMLReader.getClass().getName());
            throw new JDOMException(stringBuffer2.toString());
        }
    }

    private void internalSetProperty(XMLReader xMLReader, String str, Object obj, String str2) throws JDOMException {
        try {
            xMLReader.setProperty(str, obj);
        } catch (SAXNotRecognizedException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str2);
            stringBuffer.append(" property not recognized for SAX driver ");
            stringBuffer.append(xMLReader.getClass().getName());
            throw new JDOMException(stringBuffer.toString());
        } catch (SAXNotSupportedException unused2) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str2);
            stringBuffer2.append(" property not supported for SAX driver ");
            stringBuffer2.append(xMLReader.getClass().getName());
            throw new JDOMException(stringBuffer2.toString());
        }
    }

    private void setFeaturesAndProperties(XMLReader xMLReader, boolean z5) throws JDOMException {
        for (String str : this.features.keySet()) {
            internalSetFeature(xMLReader, str, ((Boolean) this.features.get(str)).booleanValue(), str);
        }
        for (String str2 : this.properties.keySet()) {
            internalSetProperty(xMLReader, str2, this.properties.get(str2), str2);
        }
        if (z5) {
            try {
                internalSetFeature(xMLReader, "http://xml.org/sax/features/validation", this.validate, "Validation");
            } catch (JDOMException e5) {
                if (this.validate) {
                    throw e5;
                }
            }
            internalSetFeature(xMLReader, "http://xml.org/sax/features/namespaces", true, "Namespaces");
            internalSetFeature(xMLReader, "http://xml.org/sax/features/namespace-prefixes", true, "Namespace prefixes");
        }
        try {
            boolean feature = xMLReader.getFeature("http://xml.org/sax/features/external-general-entities");
            boolean z6 = this.expand;
            if (feature != z6) {
                xMLReader.setFeature("http://xml.org/sax/features/external-general-entities", z6);
            }
        } catch (SAXNotRecognizedException | SAXNotSupportedException unused) {
        }
    }

    public Document build(File file) throws JDOMException {
        try {
            return build(fileToURL(file));
        } catch (MalformedURLException e5) {
            throw new JDOMException("Error in building", e5);
        }
    }

    public Document build(InputStream inputStream) {
        return build(new InputSource(inputStream));
    }

    public Document build(InputStream inputStream, String str) {
        InputSource inputSource = new InputSource(inputStream);
        inputSource.setSystemId(str);
        return build(inputSource);
    }

    public Document build(Reader reader) {
        return build(new InputSource(reader));
    }

    public Document build(Reader reader, String str) {
        InputSource inputSource = new InputSource(reader);
        inputSource.setSystemId(str);
        return build(inputSource);
    }

    public Document build(String str) {
        return build(new InputSource(str));
    }

    public Document build(URL url) {
        return build(new InputSource(url.toExternalForm()));
    }

    public Document build(InputSource inputSource) {
        SAXHandler sAXHandlerCreateContentHandler;
        SAXHandler sAXHandler = null;
        Document document = null;
        try {
            sAXHandlerCreateContentHandler = createContentHandler();
        } catch (SAXParseException e5) {
            e = e5;
            sAXHandlerCreateContentHandler = null;
        } catch (SAXException e6) {
            e = e6;
        }
        try {
            configureContentHandler(sAXHandlerCreateContentHandler);
            XMLReader xMLReaderCreateParser = this.saxParser;
            if (xMLReaderCreateParser == null) {
                xMLReaderCreateParser = createParser();
                XMLFilter xMLFilter = this.saxXMLFilter;
                if (xMLFilter != null) {
                    while (xMLFilter.getParent() instanceof XMLFilter) {
                        xMLFilter = (XMLFilter) xMLFilter.getParent();
                    }
                    xMLFilter.setParent(xMLReaderCreateParser);
                    xMLReaderCreateParser = this.saxXMLFilter;
                }
                configureParser(xMLReaderCreateParser, sAXHandlerCreateContentHandler);
                if (this.reuseParser) {
                    this.saxParser = xMLReaderCreateParser;
                }
            } else {
                configureParser(xMLReaderCreateParser, sAXHandlerCreateContentHandler);
            }
            xMLReaderCreateParser.parse(inputSource);
            return sAXHandlerCreateContentHandler.getDocument();
        } catch (SAXParseException e7) {
            e = e7;
            Document document2 = sAXHandlerCreateContentHandler.getDocument();
            if (document2.hasRootElement()) {
                document = document2;
            }
            String systemId = e.getSystemId();
            if (systemId == null) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Error on line ");
                stringBuffer.append(e.getLineNumber());
                throw new JDOMParseException(stringBuffer.toString(), e, document);
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Error on line ");
            stringBuffer2.append(e.getLineNumber());
            stringBuffer2.append(" of document ");
            stringBuffer2.append(systemId);
            throw new JDOMParseException(stringBuffer2.toString(), e, document);
        } catch (SAXException e8) {
            e = e8;
            sAXHandler = sAXHandlerCreateContentHandler;
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Error in building: ");
            stringBuffer3.append(e.getMessage());
            throw new JDOMParseException(stringBuffer3.toString(), e, sAXHandler.getDocument());
        }
    }

    public void configureContentHandler(SAXHandler sAXHandler) {
        sAXHandler.setExpandEntities(this.expand);
        sAXHandler.setIgnoringElementContentWhitespace(this.ignoringWhite);
        sAXHandler.setIgnoringBoundaryWhitespace(this.ignoringBoundaryWhite);
    }

    public void configureParser(XMLReader xMLReader, SAXHandler sAXHandler) {
        boolean z5;
        xMLReader.setContentHandler(sAXHandler);
        EntityResolver entityResolver = this.saxEntityResolver;
        if (entityResolver != null) {
            xMLReader.setEntityResolver(entityResolver);
        }
        DTDHandler dTDHandler = this.saxDTDHandler;
        if (dTDHandler != null) {
            xMLReader.setDTDHandler(dTDHandler);
        } else {
            xMLReader.setDTDHandler(sAXHandler);
        }
        ErrorHandler builderErrorHandler = this.saxErrorHandler;
        if (builderErrorHandler == null) {
            builderErrorHandler = new BuilderErrorHandler();
        }
        xMLReader.setErrorHandler(builderErrorHandler);
        try {
            xMLReader.setProperty("http://xml.org/sax/handlers/LexicalHandler", sAXHandler);
            z5 = true;
        } catch (SAXNotRecognizedException | SAXNotSupportedException unused) {
            z5 = false;
        }
        if (!z5) {
            try {
                xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", sAXHandler);
            } catch (SAXNotRecognizedException | SAXNotSupportedException unused2) {
            }
        }
        if (this.expand) {
            return;
        }
        try {
            xMLReader.setProperty("http://xml.org/sax/properties/declaration-handler", sAXHandler);
        } catch (SAXNotRecognizedException | SAXNotSupportedException unused3) {
        }
    }

    public SAXHandler createContentHandler() {
        return new SAXHandler(this.factory);
    }

    public XMLReader createParser() throws JDOMException {
        XMLReader xMLReaderCreateXMLReader;
        String str = this.saxDriverClass;
        if (str != null) {
            try {
                xMLReaderCreateXMLReader = XMLReaderFactory.createXMLReader(str);
                setFeaturesAndProperties(xMLReaderCreateXMLReader, true);
            } catch (SAXException e5) {
                StringBuffer stringBuffer = new StringBuffer("Could not load ");
                stringBuffer.append(this.saxDriverClass);
                throw new JDOMException(stringBuffer.toString(), e5);
            }
        } else {
            xMLReaderCreateXMLReader = null;
            try {
                try {
                    Class[] clsArr = new Class[3];
                    clsArr[0] = Boolean.TYPE;
                    Class clsClass$ = class$java$util$Map;
                    if (clsClass$ == null) {
                        clsClass$ = class$("java.util.Map");
                        class$java$util$Map = clsClass$;
                    }
                    clsArr[1] = clsClass$;
                    Class clsClass$2 = class$java$util$Map;
                    if (clsClass$2 == null) {
                        clsClass$2 = class$("java.util.Map");
                        class$java$util$Map = clsClass$2;
                    }
                    clsArr[2] = clsClass$2;
                    XMLReader xMLReader = (XMLReader) JAXPParserFactory.class.getMethod("createParser", clsArr).invoke(null, new Boolean(this.validate), this.features, this.properties);
                    try {
                        setFeaturesAndProperties(xMLReader, false);
                    } catch (Exception | NoClassDefFoundError unused) {
                    }
                    xMLReaderCreateXMLReader = xMLReader;
                } catch (JDOMException e6) {
                    throw e6;
                }
            } catch (Exception | NoClassDefFoundError unused2) {
            }
        }
        if (xMLReaderCreateXMLReader != null) {
            return xMLReaderCreateXMLReader;
        }
        try {
            XMLReader xMLReaderCreateXMLReader2 = XMLReaderFactory.createXMLReader(DEFAULT_SAX_DRIVER);
            this.saxDriverClass = xMLReaderCreateXMLReader2.getClass().getName();
            setFeaturesAndProperties(xMLReaderCreateXMLReader2, true);
            return xMLReaderCreateXMLReader2;
        } catch (SAXException e7) {
            throw new JDOMException("Could not load default SAX parser: org.apache.xerces.parsers.SAXParser", e7);
        }
    }

    public DTDHandler getDTDHandler() {
        return this.saxDTDHandler;
    }

    public String getDriverClass() {
        return this.saxDriverClass;
    }

    public EntityResolver getEntityResolver() {
        return this.saxEntityResolver;
    }

    public ErrorHandler getErrorHandler() {
        return this.saxErrorHandler;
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

    public boolean getReuseParser() {
        return this.reuseParser;
    }

    public boolean getValidation() {
        return this.validate;
    }

    public XMLFilter getXMLFilter() {
        return this.saxXMLFilter;
    }

    public void setDTDHandler(DTDHandler dTDHandler) {
        this.saxDTDHandler = dTDHandler;
    }

    public void setEntityResolver(EntityResolver entityResolver) {
        this.saxEntityResolver = entityResolver;
    }

    public void setErrorHandler(ErrorHandler errorHandler) {
        this.saxErrorHandler = errorHandler;
    }

    public void setExpandEntities(boolean z5) {
        this.expand = z5;
    }

    public void setFactory(JDOMFactory jDOMFactory) {
        this.factory = jDOMFactory;
    }

    public void setFeature(String str, boolean z5) {
        this.features.put(str, new Boolean(z5));
    }

    public void setIgnoringBoundaryWhitespace(boolean z5) {
        this.ignoringBoundaryWhite = z5;
    }

    public void setIgnoringElementContentWhitespace(boolean z5) {
        this.ignoringWhite = z5;
    }

    public void setProperty(String str, Object obj) {
        this.properties.put(str, obj);
    }

    public void setReuseParser(boolean z5) {
        this.reuseParser = z5;
        this.saxParser = null;
    }

    public void setValidation(boolean z5) {
        this.validate = z5;
    }

    public void setXMLFilter(XMLFilter xMLFilter) {
        this.saxXMLFilter = xMLFilter;
    }
}

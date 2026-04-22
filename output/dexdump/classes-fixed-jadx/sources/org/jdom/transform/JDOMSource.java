package org.jdom.transform;

import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import javax.xml.transform.sax.SAXSource;
import org.jdom.Document;
import org.jdom.Element;
import org.jdom.JDOMException;
import org.jdom.output.SAXOutputter;
import org.jdom.output.XMLOutputter;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.XMLFilter;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class JDOMSource extends SAXSource {
    private static final String CVS_ID = "@(#) $RCSfile: JDOMSource.java,v $ $Revision: 1.20 $ $Date: 2007/11/10 05:29:02 $ $Name: jdom_1_1 $";
    public static final String JDOM_FEATURE = "http://org.jdom.transform.JDOMSource/feature";
    private EntityResolver resolver;
    private XMLReader xmlReader;

    public static class DocumentReader extends SAXOutputter implements XMLReader {
        @Override // org.xml.sax.XMLReader
        public void parse(String str) throws SAXNotSupportedException {
            throw new SAXNotSupportedException("Only JDOM Documents are supported as input");
        }

        @Override // org.xml.sax.XMLReader
        public void parse(InputSource inputSource) throws SAXException {
            if (!(inputSource instanceof JDOMInputSource)) {
                throw new SAXNotSupportedException("Only JDOM Documents are supported as input");
            }
            try {
                Object source = ((JDOMInputSource) inputSource).getSource();
                if (source instanceof Document) {
                    output((Document) source);
                } else {
                    output((List) source);
                }
            } catch (JDOMException e5) {
                throw new SAXException(e5.getMessage(), e5);
            }
        }
    }

    public static class JDOMInputSource extends InputSource {
        private Object source;

        public JDOMInputSource(List list) {
            this.source = list;
        }

        public JDOMInputSource(Document document) {
            this.source = document;
        }

        @Override // org.xml.sax.InputSource
        public Reader getCharacterStream() {
            Object source = getSource();
            if (source instanceof Document) {
                return new StringReader(new XMLOutputter().outputString((Document) source));
            }
            if (source instanceof List) {
                return new StringReader(new XMLOutputter().outputString((List) source));
            }
            return null;
        }

        public Object getSource() {
            return this.source;
        }

        @Override // org.xml.sax.InputSource
        public void setCharacterStream(Reader reader) {
            throw new UnsupportedOperationException();
        }
    }

    public JDOMSource(List list) {
        this.xmlReader = null;
        this.resolver = null;
        setNodes(list);
    }

    public JDOMSource(Document document) {
        this.xmlReader = null;
        this.resolver = null;
        setDocument(document);
    }

    public JDOMSource(Document document, EntityResolver entityResolver) {
        this.xmlReader = null;
        this.resolver = null;
        setDocument(document);
        this.resolver = entityResolver;
    }

    public JDOMSource(Element element) {
        this.xmlReader = null;
        this.resolver = null;
        ArrayList arrayList = new ArrayList();
        arrayList.add(element);
        setNodes(arrayList);
    }

    private XMLReader buildDocumentReader() {
        DocumentReader documentReader = new DocumentReader();
        EntityResolver entityResolver = this.resolver;
        if (entityResolver != null) {
            documentReader.setEntityResolver(entityResolver);
        }
        return documentReader;
    }

    public Document getDocument() {
        Object source = ((JDOMInputSource) getInputSource()).getSource();
        if (source instanceof Document) {
            return (Document) source;
        }
        return null;
    }

    public List getNodes() {
        Object source = ((JDOMInputSource) getInputSource()).getSource();
        if (source instanceof List) {
            return (List) source;
        }
        return null;
    }

    @Override // javax.xml.transform.sax.SAXSource
    public XMLReader getXMLReader() {
        if (this.xmlReader == null) {
            this.xmlReader = buildDocumentReader();
        }
        return this.xmlReader;
    }

    public void setDocument(Document document) {
        super.setInputSource(new JDOMInputSource(document));
    }

    @Override // javax.xml.transform.sax.SAXSource
    public void setInputSource(InputSource inputSource) {
        throw new UnsupportedOperationException();
    }

    public void setNodes(List list) {
        super.setInputSource(new JDOMInputSource(list));
    }

    @Override // javax.xml.transform.sax.SAXSource
    public void setXMLReader(XMLReader xMLReader) {
        if (!(xMLReader instanceof XMLFilter)) {
            throw new UnsupportedOperationException();
        }
        XMLReader parent = xMLReader;
        while (true) {
            XMLFilter xMLFilter = (XMLFilter) parent;
            if (!(xMLFilter.getParent() instanceof XMLFilter)) {
                xMLFilter.setParent(buildDocumentReader());
                this.xmlReader = xMLReader;
                return;
            }
            parent = xMLFilter.getParent();
        }
    }
}

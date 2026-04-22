package org.jdom.input;

import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.jdom.JDOMException;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class JAXPParserFactory {
    private static final String CVS_ID = "@(#) $RCSfile: JAXPParserFactory.java,v $ $Revision: 1.6 $ $Date: 2007/11/10 05:29:00 $ $Name: jdom_1_1 $";
    private static final String JAXP_SCHEMA_LANGUAGE_PROPERTY = "http://java.sun.com/xml/jaxp/properties/schemaLanguage";
    private static final String JAXP_SCHEMA_LOCATION_PROPERTY = "http://java.sun.com/xml/jaxp/properties/schemaSource";

    private JAXPParserFactory() {
    }

    public static XMLReader createParser(boolean z5, Map map, Map map2) throws JDOMException {
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setValidating(z5);
            sAXParserFactoryNewInstance.setNamespaceAware(true);
            try {
                SAXParser sAXParserNewSAXParser = sAXParserFactoryNewInstance.newSAXParser();
                setProperty(sAXParserNewSAXParser, map2, JAXP_SCHEMA_LANGUAGE_PROPERTY);
                setProperty(sAXParserNewSAXParser, map2, JAXP_SCHEMA_LOCATION_PROPERTY);
                return sAXParserNewSAXParser.getXMLReader();
            } catch (ParserConfigurationException e5) {
                throw new JDOMException("Could not allocate JAXP SAX Parser", e5);
            }
        } catch (SAXException e6) {
            throw new JDOMException("Could not allocate JAXP SAX Parser", e6);
        }
    }

    private static void setProperty(SAXParser sAXParser, Map map, String str) throws JDOMException {
        try {
            if (map.containsKey(str)) {
                sAXParser.setProperty(str, map.get(str));
            }
        } catch (SAXNotRecognizedException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append(" property not recognized for JAXP parser ");
            stringBuffer.append(sAXParser.getClass().getName());
            throw new JDOMException(stringBuffer.toString());
        } catch (SAXNotSupportedException unused2) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str);
            stringBuffer2.append(" property not supported for JAXP parser ");
            stringBuffer2.append(sAXParser.getClass().getName());
            throw new JDOMException(stringBuffer2.toString());
        }
    }
}

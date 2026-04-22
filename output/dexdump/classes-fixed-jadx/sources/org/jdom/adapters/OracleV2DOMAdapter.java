package org.jdom.adapters;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import org.jdom.JDOMException;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXParseException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class OracleV2DOMAdapter extends AbstractDOMAdapter {
    private static final String CVS_ID = "@(#) $RCSfile: OracleV2DOMAdapter.java,v $ $Revision: 1.19 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";
    static /* synthetic */ Class class$org$xml$sax$InputSource;

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e5) {
            throw new NoClassDefFoundError(e5.getMessage());
        }
    }

    @Override // org.jdom.adapters.AbstractDOMAdapter, org.jdom.adapters.DOMAdapter
    public Document createDocument() throws JDOMException {
        try {
            return (Document) Class.forName("oracle.xml.parser.v2.XMLDocument").newInstance();
        } catch (Exception e5) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(e5.getClass().getName());
            stringBuffer.append(": ");
            stringBuffer.append(e5.getMessage());
            stringBuffer.append(" when creating document");
            throw new JDOMException(stringBuffer.toString(), e5);
        }
    }

    @Override // org.jdom.adapters.AbstractDOMAdapter, org.jdom.adapters.DOMAdapter
    public Document getDocument(InputStream inputStream, boolean z5) throws JDOMException, IOException {
        try {
            Class<?> cls = Class.forName("oracle.xml.parser.v2.DOMParser");
            Object objNewInstance = cls.newInstance();
            Class<?>[] clsArr = new Class[1];
            Class<?> clsClass$ = class$org$xml$sax$InputSource;
            if (clsClass$ == null) {
                clsClass$ = class$("org.xml.sax.InputSource");
                class$org$xml$sax$InputSource = clsClass$;
            }
            clsArr[0] = clsClass$;
            cls.getMethod("parse", clsArr).invoke(objNewInstance, new InputSource(inputStream));
            return (Document) cls.getMethod("getDocument", null).invoke(objNewInstance, null);
        } catch (InvocationTargetException e5) {
            Throwable targetException = e5.getTargetException();
            if (!(targetException instanceof SAXParseException)) {
                if (targetException instanceof IOException) {
                    throw ((IOException) targetException);
                }
                throw new JDOMException(targetException.getMessage(), targetException);
            }
            SAXParseException sAXParseException = (SAXParseException) targetException;
            StringBuffer stringBuffer = new StringBuffer("Error on line ");
            stringBuffer.append(sAXParseException.getLineNumber());
            stringBuffer.append(" of XML document: ");
            stringBuffer.append(sAXParseException.getMessage());
            throw new JDOMException(stringBuffer.toString(), sAXParseException);
        } catch (Exception e6) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(e6.getClass().getName());
            stringBuffer2.append(": ");
            stringBuffer2.append(e6.getMessage());
            throw new JDOMException(stringBuffer2.toString(), e6);
        }
    }
}

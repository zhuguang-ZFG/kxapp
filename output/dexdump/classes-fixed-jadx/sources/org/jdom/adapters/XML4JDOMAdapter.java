package org.jdom.adapters;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.jdom.JDOMException;
import org.jdom.input.BuilderErrorHandler;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXParseException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class XML4JDOMAdapter extends AbstractDOMAdapter {
    private static final String CVS_ID = "@(#) $RCSfile: XML4JDOMAdapter.java,v $ $Revision: 1.18 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";
    static /* synthetic */ Class class$java$lang$String;
    static /* synthetic */ Class class$org$xml$sax$ErrorHandler;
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
            return (Document) Class.forName("org.apache.xerces.dom.DocumentImpl").newInstance();
        } catch (Exception e5) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(e5.getClass().getName());
            stringBuffer.append(": ");
            stringBuffer.append(e5.getMessage());
            stringBuffer.append(" while creating document");
            throw new JDOMException(stringBuffer.toString(), e5);
        }
    }

    @Override // org.jdom.adapters.AbstractDOMAdapter, org.jdom.adapters.DOMAdapter
    public Document getDocument(InputStream inputStream, boolean z5) throws JDOMException, IOException {
        try {
            Class<?> cls = Class.forName("org.apache.xerces.parsers.DOMParser");
            Object objNewInstance = cls.newInstance();
            Class<?>[] clsArr = new Class[2];
            Class<?> clsClass$ = class$java$lang$String;
            if (clsClass$ == null) {
                clsClass$ = class$("java.lang.String");
                class$java$lang$String = clsClass$;
            }
            clsArr[0] = clsClass$;
            clsArr[1] = Boolean.TYPE;
            Method method = cls.getMethod("setFeature", clsArr);
            method.invoke(objNewInstance, "http://xml.org/sax/features/validation", new Boolean(z5));
            method.invoke(objNewInstance, "http://xml.org/sax/features/namespaces", new Boolean(false));
            if (z5) {
                Class<?>[] clsArr2 = new Class[1];
                Class<?> clsClass$2 = class$org$xml$sax$ErrorHandler;
                if (clsClass$2 == null) {
                    clsClass$2 = class$("org.xml.sax.ErrorHandler");
                    class$org$xml$sax$ErrorHandler = clsClass$2;
                }
                clsArr2[0] = clsClass$2;
                cls.getMethod("setErrorHandler", clsArr2).invoke(objNewInstance, new BuilderErrorHandler());
            }
            Class<?>[] clsArr3 = new Class[1];
            Class<?> clsClass$3 = class$org$xml$sax$InputSource;
            if (clsClass$3 == null) {
                clsClass$3 = class$("org.xml.sax.InputSource");
                class$org$xml$sax$InputSource = clsClass$3;
            }
            clsArr3[0] = clsClass$3;
            cls.getMethod("parse", clsArr3).invoke(objNewInstance, new InputSource(inputStream));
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

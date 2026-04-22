package org.jdom.adapters;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import org.jdom.JDOMException;
import org.jdom.input.BuilderErrorHandler;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class JAXPDOMAdapter extends AbstractDOMAdapter {
    private static final String CVS_ID = "@(#) $RCSfile: JAXPDOMAdapter.java,v $ $Revision: 1.13 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";
    static /* synthetic */ Class class$java$io$InputStream;
    static /* synthetic */ Class class$org$xml$sax$ErrorHandler;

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
            Class.forName("javax.xml.transform.Transformer");
            Class<?> cls = Class.forName("javax.xml.parsers.DocumentBuilderFactory");
            Object objInvoke = cls.getMethod("newDocumentBuilder", null).invoke(cls.getMethod("newInstance", null).invoke(null, null), null);
            return (Document) objInvoke.getClass().getMethod("newDocument", null).invoke(objInvoke, null);
        } catch (Exception e5) {
            throw new JDOMException("Reflection failed while creating new JAXP document", e5);
        }
    }

    @Override // org.jdom.adapters.AbstractDOMAdapter, org.jdom.adapters.DOMAdapter
    public Document getDocument(InputStream inputStream, boolean z5) throws JDOMException, IOException {
        try {
            Class.forName("javax.xml.transform.Transformer");
            Class<?> cls = Class.forName("javax.xml.parsers.DocumentBuilderFactory");
            Object objInvoke = cls.getMethod("newInstance", null).invoke(null, null);
            Class<?> cls2 = Boolean.TYPE;
            cls.getMethod("setValidating", cls2).invoke(objInvoke, new Boolean(z5));
            cls.getMethod("setNamespaceAware", cls2).invoke(objInvoke, Boolean.TRUE);
            Object objInvoke2 = cls.getMethod("newDocumentBuilder", null).invoke(objInvoke, null);
            Class<?> cls3 = objInvoke2.getClass();
            Class<?>[] clsArr = new Class[1];
            Class<?> clsClass$ = class$org$xml$sax$ErrorHandler;
            if (clsClass$ == null) {
                clsClass$ = class$("org.xml.sax.ErrorHandler");
                class$org$xml$sax$ErrorHandler = clsClass$;
            }
            clsArr[0] = clsClass$;
            cls3.getMethod("setErrorHandler", clsArr).invoke(objInvoke2, new BuilderErrorHandler());
            Class<?>[] clsArr2 = new Class[1];
            Class<?> clsClass$2 = class$java$io$InputStream;
            if (clsClass$2 == null) {
                clsClass$2 = class$("java.io.InputStream");
                class$java$io$InputStream = clsClass$2;
            }
            clsArr2[0] = clsClass$2;
            return (Document) cls3.getMethod("parse", clsArr2).invoke(objInvoke2, inputStream);
        } catch (InvocationTargetException e5) {
            Throwable targetException = e5.getTargetException();
            if (targetException instanceof IOException) {
                throw ((IOException) targetException);
            }
            throw new JDOMException(targetException.getMessage(), targetException);
        } catch (Exception e6) {
            throw new JDOMException("Reflection failed while parsing a document with JAXP", e6);
        }
    }
}

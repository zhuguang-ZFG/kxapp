package org.jdom.xpath;

import java.io.InvalidObjectException;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import org.jdom.JDOMException;
import org.jdom.Namespace;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class XPath implements Serializable {
    private static final String CVS_ID = "@(#) $RCSfile: XPath.java,v $ $Revision: 1.17 $ $Date: 2007/11/10 05:29:02 $ $Name: jdom_1_1 $";
    private static final String DEFAULT_XPATH_CLASS = "org.jdom.xpath.JaxenXPath";
    public static final String JDOM_OBJECT_MODEL_URI = "http://jdom.org/jaxp/xpath/jdom";
    private static final String XPATH_CLASS_PROPERTY = "org.jdom.xpath.class";
    static /* synthetic */ Class class$java$lang$String;
    static /* synthetic */ Class class$org$jdom$xpath$XPath;
    private static Constructor constructor;

    public static final class XPathString implements Serializable {
        private String xPath;

        public XPathString(String str) {
            this.xPath = str;
        }

        private Object readResolve() throws InvalidObjectException {
            try {
                return XPath.newInstance(this.xPath);
            } catch (JDOMException e5) {
                StringBuffer stringBuffer = new StringBuffer("Can't create XPath object for expression \"");
                stringBuffer.append(this.xPath);
                stringBuffer.append("\": ");
                stringBuffer.append(e5.toString());
                throw new InvalidObjectException(stringBuffer.toString());
            }
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e5) {
            throw new NoClassDefFoundError(e5.getMessage());
        }
    }

    public static XPath newInstance(String str) throws JDOMException {
        String property = DEFAULT_XPATH_CLASS;
        try {
            if (constructor == null) {
                try {
                    property = System.getProperty(XPATH_CLASS_PROPERTY, DEFAULT_XPATH_CLASS);
                } catch (SecurityException unused) {
                }
                setXPathClass(Class.forName(property));
            }
            return (XPath) constructor.newInstance(str);
        } catch (InvocationTargetException e5) {
            Throwable targetException = e5.getTargetException();
            if (targetException instanceof JDOMException) {
                throw ((JDOMException) targetException);
            }
            throw new JDOMException(targetException.toString(), targetException);
        } catch (JDOMException e6) {
            throw e6;
        } catch (Exception e7) {
            throw new JDOMException(e7.toString(), e7);
        }
    }

    public static List selectNodes(Object obj, String str) {
        return newInstance(str).selectNodes(obj);
    }

    public static Object selectSingleNode(Object obj, String str) {
        return newInstance(str).selectSingleNode(obj);
    }

    public static void setXPathClass(Class cls) throws JDOMException {
        if (cls == null) {
            throw new IllegalArgumentException("aClass");
        }
        try {
            Class clsClass$ = class$org$jdom$xpath$XPath;
            if (clsClass$ == null) {
                clsClass$ = class$("org.jdom.xpath.XPath");
                class$org$jdom$xpath$XPath = clsClass$;
            }
            if (!clsClass$.isAssignableFrom(cls) || Modifier.isAbstract(cls.getModifiers())) {
                throw new JDOMException(cls.getName().concat(" is not a concrete JDOM XPath implementation"));
            }
            Class<?>[] clsArr = new Class[1];
            Class<?> clsClass$2 = class$java$lang$String;
            if (clsClass$2 == null) {
                clsClass$2 = class$("java.lang.String");
                class$java$lang$String = clsClass$2;
            }
            clsArr[0] = clsClass$2;
            constructor = cls.getConstructor(clsArr);
        } catch (JDOMException e5) {
            throw e5;
        } catch (Exception e6) {
            throw new JDOMException(e6.toString(), e6);
        }
    }

    public void addNamespace(String str, String str2) {
        addNamespace(Namespace.getNamespace(str, str2));
    }

    public abstract void addNamespace(Namespace namespace);

    public abstract String getXPath();

    public abstract Number numberValueOf(Object obj);

    public abstract List selectNodes(Object obj);

    public abstract Object selectSingleNode(Object obj);

    public abstract void setVariable(String str, Object obj);

    public abstract String valueOf(Object obj);

    public final Object writeReplace() {
        return new XPathString(getXPath());
    }
}

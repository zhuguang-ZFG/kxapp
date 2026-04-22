package org.jdom.xpath;

import java.util.List;
import org.jaxen.JaxenException;
import org.jaxen.SimpleNamespaceContext;
import org.jaxen.SimpleVariableContext;
import org.jaxen.jdom.JDOMXPath;
import org.jdom.Attribute;
import org.jdom.Content;
import org.jdom.Document;
import org.jdom.Element;
import org.jdom.JDOMException;
import org.jdom.Namespace;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class JaxenXPath extends XPath {
    private static final String CVS_ID = "@(#) $RCSfile: JaxenXPath.java,v $ $Revision: 1.20 $ $Date: 2007/11/10 05:29:02 $ $Name: jdom_1_1 $";
    private Object currentContext;
    private transient JDOMXPath xPath;

    public class NSContext extends SimpleNamespaceContext {
        public NSContext() {
        }

        public String translateNamespacePrefixToUri(String str) {
            Object obj;
            Namespace namespace;
            Element rootElement = null;
            if (str == null || str.length() == 0) {
                return null;
            }
            String strTranslateNamespacePrefixToUri = super.translateNamespacePrefixToUri(str);
            if (strTranslateNamespacePrefixToUri != null || (obj = JaxenXPath.this.currentContext) == null) {
                return strTranslateNamespacePrefixToUri;
            }
            if (obj instanceof Element) {
                rootElement = (Element) obj;
            } else if (obj instanceof Attribute) {
                rootElement = ((Attribute) obj).getParent();
            } else if (obj instanceof Content) {
                rootElement = ((Content) obj).getParentElement();
            } else if (obj instanceof Document) {
                rootElement = ((Document) obj).getRootElement();
            }
            return (rootElement == null || (namespace = rootElement.getNamespace(str)) == null) ? strTranslateNamespacePrefixToUri : namespace.getURI();
        }
    }

    public JaxenXPath(String str) throws JDOMException {
        setXPath(str);
    }

    private void setXPath(String str) throws JDOMException {
        try {
            JDOMXPath jDOMXPath = new JDOMXPath(str);
            this.xPath = jDOMXPath;
            jDOMXPath.setNamespaceContext(new NSContext());
        } catch (Exception e5) {
            StringBuffer stringBuffer = new StringBuffer("Invalid XPath expression: \"");
            stringBuffer.append(str);
            stringBuffer.append("\"");
            throw new JDOMException(stringBuffer.toString(), e5);
        }
    }

    @Override // org.jdom.xpath.XPath
    public void addNamespace(Namespace namespace) {
        try {
            this.xPath.addNamespace(namespace.getPrefix(), namespace.getURI());
        } catch (JaxenException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof JaxenXPath) {
            return super.equals(obj) && this.xPath.toString().equals(((JaxenXPath) obj).xPath.toString());
        }
        return false;
    }

    @Override // org.jdom.xpath.XPath
    public String getXPath() {
        return this.xPath.toString();
    }

    public int hashCode() {
        return this.xPath.hashCode();
    }

    @Override // org.jdom.xpath.XPath
    public Number numberValueOf(Object obj) {
        try {
            try {
                this.currentContext = obj;
                return this.xPath.numberValueOf(obj);
            } catch (JaxenException e5) {
                StringBuffer stringBuffer = new StringBuffer("XPath error while evaluating \"");
                stringBuffer.append(this.xPath.toString());
                stringBuffer.append("\": ");
                stringBuffer.append(e5.getMessage());
                throw new JDOMException(stringBuffer.toString(), e5);
            }
        } finally {
            this.currentContext = null;
        }
    }

    @Override // org.jdom.xpath.XPath
    public List selectNodes(Object obj) {
        try {
            try {
                this.currentContext = obj;
                return this.xPath.selectNodes(obj);
            } catch (JaxenException e5) {
                StringBuffer stringBuffer = new StringBuffer("XPath error while evaluating \"");
                stringBuffer.append(this.xPath.toString());
                stringBuffer.append("\": ");
                stringBuffer.append(e5.getMessage());
                throw new JDOMException(stringBuffer.toString(), e5);
            }
        } finally {
            this.currentContext = null;
        }
    }

    @Override // org.jdom.xpath.XPath
    public Object selectSingleNode(Object obj) {
        try {
            try {
                this.currentContext = obj;
                return this.xPath.selectSingleNode(obj);
            } catch (JaxenException e5) {
                StringBuffer stringBuffer = new StringBuffer("XPath error while evaluating \"");
                stringBuffer.append(this.xPath.toString());
                stringBuffer.append("\": ");
                stringBuffer.append(e5.getMessage());
                throw new JDOMException(stringBuffer.toString(), e5);
            }
        } finally {
            this.currentContext = null;
        }
    }

    @Override // org.jdom.xpath.XPath
    public void setVariable(String str, Object obj) {
        SimpleVariableContext variableContext = this.xPath.getVariableContext();
        if (variableContext instanceof SimpleVariableContext) {
            variableContext.setVariableValue((String) null, str, obj);
        }
    }

    public String toString() {
        return this.xPath.toString();
    }

    @Override // org.jdom.xpath.XPath
    public String valueOf(Object obj) {
        try {
            try {
                this.currentContext = obj;
                return this.xPath.stringValueOf(obj);
            } catch (JaxenException e5) {
                StringBuffer stringBuffer = new StringBuffer("XPath error while evaluating \"");
                stringBuffer.append(this.xPath.toString());
                stringBuffer.append("\": ");
                stringBuffer.append(e5.getMessage());
                throw new JDOMException(stringBuffer.toString(), e5);
            }
        } finally {
            this.currentContext = null;
        }
    }
}

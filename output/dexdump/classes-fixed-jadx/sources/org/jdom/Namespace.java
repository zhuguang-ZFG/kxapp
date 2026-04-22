package org.jdom;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class Namespace {
    private static final String CVS_ID = "@(#) $RCSfile: Namespace.java,v $ $Revision: 1.43 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";
    public static final Namespace NO_NAMESPACE;
    public static final Namespace XML_NAMESPACE;
    private static HashMap namespaces;
    private String prefix;
    private String uri;

    static {
        Namespace namespace = new Namespace(GcodePreprocessorUtils.EMPTY, GcodePreprocessorUtils.EMPTY);
        NO_NAMESPACE = namespace;
        Namespace namespace2 = new Namespace("xml", "http://www.w3.org/XML/1998/namespace");
        XML_NAMESPACE = namespace2;
        HashMap map = new HashMap(16);
        namespaces = map;
        map.put(new NamespaceKey(namespace), namespace);
        namespaces.put(new NamespaceKey(namespace2), namespace2);
    }

    private Namespace(String str, String str2) {
        this.prefix = str;
        this.uri = str2;
    }

    public static Namespace getNamespace(String str) {
        return getNamespace(GcodePreprocessorUtils.EMPTY, str);
    }

    public static Namespace getNamespace(String str, String str2) {
        if (str == null || str.trim().equals(GcodePreprocessorUtils.EMPTY)) {
            if (str2 == null || str2.trim().equals(GcodePreprocessorUtils.EMPTY)) {
                return NO_NAMESPACE;
            }
            str = GcodePreprocessorUtils.EMPTY;
        } else if (str2 == null || str2.trim().equals(GcodePreprocessorUtils.EMPTY)) {
            str2 = GcodePreprocessorUtils.EMPTY;
        }
        NamespaceKey namespaceKey = new NamespaceKey(str, str2);
        Namespace namespace = (Namespace) namespaces.get(namespaceKey);
        if (namespace != null) {
            return namespace;
        }
        String strCheckNamespacePrefix = Verifier.checkNamespacePrefix(str);
        if (strCheckNamespacePrefix != null) {
            throw new IllegalNameException(str, "Namespace prefix", strCheckNamespacePrefix);
        }
        String strCheckNamespaceURI = Verifier.checkNamespaceURI(str2);
        if (strCheckNamespaceURI != null) {
            throw new IllegalNameException(str2, "Namespace URI", strCheckNamespaceURI);
        }
        if (!str.equals(GcodePreprocessorUtils.EMPTY) && str2.equals(GcodePreprocessorUtils.EMPTY)) {
            throw new IllegalNameException(GcodePreprocessorUtils.EMPTY, "namespace", "Namespace URIs must be non-null and non-empty Strings");
        }
        if (str.equals("xml")) {
            throw new IllegalNameException(str, "Namespace prefix", "The xml prefix can only be bound to http://www.w3.org/XML/1998/namespace");
        }
        if (str2.equals("http://www.w3.org/XML/1998/namespace")) {
            throw new IllegalNameException(str2, "Namespace URI", "The http://www.w3.org/XML/1998/namespace must be bound to the xml prefix.");
        }
        Namespace namespace2 = new Namespace(str, str2);
        namespaces.put(namespaceKey, namespace2);
        return namespace2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Namespace) {
            return this.uri.equals(((Namespace) obj).uri);
        }
        return false;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getURI() {
        return this.uri;
    }

    public int hashCode() {
        return this.uri.hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[Namespace: prefix \"");
        stringBuffer.append(this.prefix);
        stringBuffer.append("\" is mapped to URI \"");
        stringBuffer.append(this.uri);
        stringBuffer.append("\"]");
        return stringBuffer.toString();
    }
}

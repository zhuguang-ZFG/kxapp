package org.jdom;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class Verifier {
    private static final String CVS_ID = "@(#) $RCSfile: Verifier.java,v $ $Revision: 1.55 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";

    private Verifier() {
    }

    public static String checkAttributeName(String str) {
        String strCheckXMLName = checkXMLName(str);
        if (strCheckXMLName != null) {
            return strCheckXMLName;
        }
        if (str.indexOf(":") != -1) {
            return "Attribute names cannot contain colons";
        }
        if (str.equals("xmlns")) {
            return "An Attribute name may not be \"xmlns\"; use the Namespace class to manage namespaces";
        }
        return null;
    }

    public static String checkCDATASection(String str) {
        String strCheckCharacterData = checkCharacterData(str);
        if (strCheckCharacterData != null) {
            return strCheckCharacterData;
        }
        if (str.indexOf("]]>") != -1) {
            return "CDATA cannot internally contain a CDATA ending delimiter (]]>)";
        }
        return null;
    }

    public static String checkCharacterData(String str) {
        if (str == null) {
            return "A null is not a legal XML value";
        }
        int length = str.length();
        int i5 = 0;
        while (i5 < length) {
            int iCharAt = str.charAt(i5);
            if (iCharAt >= 55296 && iCharAt <= 56319) {
                i5++;
                if (i5 >= length) {
                    return "Surrogate Pair Truncated";
                }
                char cCharAt = str.charAt(i5);
                if (cCharAt < 56320 || cCharAt > 57343) {
                    return "Illegal Surrogate Pair";
                }
                iCharAt = ((iCharAt - 55296) * 1024) + 65536 + (cCharAt - 56320);
            }
            if (!isXMLCharacter(iCharAt)) {
                StringBuffer stringBuffer = new StringBuffer("0x");
                stringBuffer.append(Integer.toHexString(iCharAt));
                stringBuffer.append(" is not a legal XML character");
                return stringBuffer.toString();
            }
            i5++;
        }
        return null;
    }

    public static String checkCommentData(String str) {
        String strCheckCharacterData = checkCharacterData(str);
        if (strCheckCharacterData != null) {
            return strCheckCharacterData;
        }
        if (str.indexOf("--") != -1) {
            return "Comments cannot contain double hyphens (--)";
        }
        if (str.endsWith("-")) {
            return "Comment data cannot end with a hyphen.";
        }
        return null;
    }

    public static String checkElementName(String str) {
        String strCheckXMLName = checkXMLName(str);
        if (strCheckXMLName != null) {
            return strCheckXMLName;
        }
        if (str.indexOf(":") != -1) {
            return "Element names cannot contain colons";
        }
        return null;
    }

    public static String checkNamespaceCollision(Attribute attribute, Element element) {
        Namespace namespace = attribute.getNamespace();
        if (GcodePreprocessorUtils.EMPTY.equals(namespace.getPrefix())) {
            return null;
        }
        return checkNamespaceCollision(namespace, element);
    }

    public static String checkNamespaceCollision(Namespace namespace, List list) {
        String strCheckNamespaceCollision = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (strCheckNamespaceCollision == null && it.hasNext()) {
            Object next = it.next();
            if (next instanceof Attribute) {
                strCheckNamespaceCollision = checkNamespaceCollision(namespace, (Attribute) next);
            } else if (next instanceof Element) {
                strCheckNamespaceCollision = checkNamespaceCollision(namespace, (Element) next);
            } else if ((next instanceof Namespace) && (strCheckNamespaceCollision = checkNamespaceCollision(namespace, (Namespace) next)) != null) {
                strCheckNamespaceCollision = strCheckNamespaceCollision.concat(" with an additional namespace declared by the element");
            }
        }
        return strCheckNamespaceCollision;
    }

    public static String checkNamespaceCollision(Namespace namespace, Attribute attribute) {
        String strCheckNamespaceCollision = checkNamespaceCollision(namespace, attribute.getNamespace());
        return strCheckNamespaceCollision != null ? strCheckNamespaceCollision.concat(" with an attribute namespace prefix on the element") : strCheckNamespaceCollision;
    }

    public static String checkNamespaceCollision(Namespace namespace, Element element) {
        String strCheckNamespaceCollision = checkNamespaceCollision(namespace, element.getNamespace());
        if (strCheckNamespaceCollision != null) {
            return strCheckNamespaceCollision.concat(" with the element namespace prefix");
        }
        String strCheckNamespaceCollision2 = checkNamespaceCollision(namespace, element.getAdditionalNamespaces());
        if (strCheckNamespaceCollision2 != null) {
            return strCheckNamespaceCollision2;
        }
        String strCheckNamespaceCollision3 = checkNamespaceCollision(namespace, element.getAttributes());
        if (strCheckNamespaceCollision3 != null) {
            return strCheckNamespaceCollision3;
        }
        return null;
    }

    public static String checkNamespaceCollision(Namespace namespace, Namespace namespace2) {
        String prefix = namespace.getPrefix();
        String uri = namespace.getURI();
        String prefix2 = namespace2.getPrefix();
        String uri2 = namespace2.getURI();
        if (!prefix.equals(prefix2) || uri.equals(uri2)) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer("The namespace prefix \"");
        stringBuffer.append(prefix);
        stringBuffer.append("\" collides");
        return stringBuffer.toString();
    }

    public static String checkNamespacePrefix(String str) {
        if (str != null && !str.equals(GcodePreprocessorUtils.EMPTY)) {
            char cCharAt = str.charAt(0);
            if (isXMLDigit(cCharAt)) {
                return "Namespace prefixes cannot begin with a number";
            }
            if (cCharAt == '$') {
                return "Namespace prefixes cannot begin with a dollar sign ($)";
            }
            if (cCharAt == '-') {
                return "Namespace prefixes cannot begin with a hyphen (-)";
            }
            if (cCharAt == '.') {
                return "Namespace prefixes cannot begin with a period (.)";
            }
            if (str.toLowerCase().startsWith("xml")) {
                return "Namespace prefixes cannot begin with \"xml\" in any combination of case";
            }
            int length = str.length();
            for (int i5 = 0; i5 < length; i5++) {
                char cCharAt2 = str.charAt(i5);
                if (!isXMLNameCharacter(cCharAt2)) {
                    StringBuffer stringBuffer = new StringBuffer("Namespace prefixes cannot contain the character \"");
                    stringBuffer.append(cCharAt2);
                    stringBuffer.append("\"");
                    return stringBuffer.toString();
                }
            }
            if (str.indexOf(":") != -1) {
                return "Namespace prefixes cannot contain colons";
            }
        }
        return null;
    }

    public static String checkNamespaceURI(String str) {
        if (str != null && !str.equals(GcodePreprocessorUtils.EMPTY)) {
            char cCharAt = str.charAt(0);
            if (Character.isDigit(cCharAt)) {
                return "Namespace URIs cannot begin with a number";
            }
            if (cCharAt == '$') {
                return "Namespace URIs cannot begin with a dollar sign ($)";
            }
            if (cCharAt == '-') {
                return "Namespace URIs cannot begin with a hyphen (-)";
            }
        }
        return null;
    }

    public static String checkProcessingInstructionData(String str) {
        String strCheckCharacterData = checkCharacterData(str);
        return (strCheckCharacterData != null || str.indexOf("?>") < 0) ? strCheckCharacterData : "Processing instructions cannot contain the string \"?>\"";
    }

    public static String checkProcessingInstructionTarget(String str) {
        String strCheckXMLName = checkXMLName(str);
        if (strCheckXMLName != null) {
            return strCheckXMLName;
        }
        if (str.indexOf(":") != -1) {
            return "Processing instruction targets cannot contain colons";
        }
        if (str.equalsIgnoreCase("xml")) {
            return "Processing instructions cannot have a target of \"xml\" in any combination of case. (Note that the \"<?xml ... ?>\" declaration at the beginning of a document is not a processing instruction and should not be added as one; it is written automatically during output, e.g. by XMLOutputter.)";
        }
        return null;
    }

    public static String checkPublicID(String str) {
        if (str == null) {
            return null;
        }
        for (int i5 = 0; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (!isXMLPublicIDCharacter(cCharAt)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(cCharAt);
                stringBuffer.append(" is not a legal character in public IDs");
                return stringBuffer.toString();
            }
        }
        return null;
    }

    public static String checkSystemLiteral(String str) {
        if (str == null) {
            return null;
        }
        return (str.indexOf(39) == -1 || str.indexOf(34) == -1) ? checkCharacterData(str) : "System literals cannot simultaneously contain both single and double quotes.";
    }

    public static String checkURI(String str) {
        char cCharAt;
        char cCharAt2;
        if (str != null && !str.equals(GcodePreprocessorUtils.EMPTY)) {
            for (int i5 = 0; i5 < str.length(); i5++) {
                char cCharAt3 = str.charAt(i5);
                if (!isURICharacter(cCharAt3)) {
                    StringBuffer stringBuffer = new StringBuffer("0x");
                    stringBuffer.append(Integer.toHexString(cCharAt3));
                    String string = stringBuffer.toString();
                    if (cCharAt3 <= '\t') {
                        StringBuffer stringBuffer2 = new StringBuffer("0x0");
                        stringBuffer2.append(Integer.toHexString(cCharAt3));
                        string = stringBuffer2.toString();
                    }
                    StringBuffer stringBuffer3 = new StringBuffer("URIs cannot contain ");
                    stringBuffer3.append(string);
                    return stringBuffer3.toString();
                }
                if (cCharAt3 == '%') {
                    try {
                        cCharAt = str.charAt(i5 + 1);
                        cCharAt2 = str.charAt(i5 + 2);
                    } catch (StringIndexOutOfBoundsException unused) {
                    }
                    if (!isHexDigit(cCharAt) || !isHexDigit(cCharAt2)) {
                        return "Percent signs in URIs must be followed by exactly two hexadecimal digits.";
                    }
                }
            }
        }
        return null;
    }

    public static String checkXMLName(String str) {
        StringBuffer stringBuffer;
        if (str == null || str.length() == 0 || str.trim().equals(GcodePreprocessorUtils.EMPTY)) {
            return "XML names cannot be null or empty";
        }
        char cCharAt = str.charAt(0);
        if (isXMLNameStartCharacter(cCharAt)) {
            int length = str.length();
            for (int i5 = 1; i5 < length; i5++) {
                char cCharAt2 = str.charAt(i5);
                if (!isXMLNameCharacter(cCharAt2)) {
                    stringBuffer = new StringBuffer("XML names cannot contain the character \"");
                    stringBuffer.append(cCharAt2);
                }
            }
            return null;
        }
        stringBuffer = new StringBuffer("XML names cannot begin with the character \"");
        stringBuffer.append(cCharAt);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }

    public static boolean isHexDigit(char c6) {
        if (c6 >= '0' && c6 <= '9') {
            return true;
        }
        if (c6 < 'A' || c6 > 'F') {
            return c6 >= 'a' && c6 <= 'f';
        }
        return true;
    }

    public static boolean isURICharacter(char c6) {
        if (c6 >= 'a' && c6 <= 'z') {
            return true;
        }
        if (c6 < 'A' || c6 > 'Z') {
            return (c6 >= '0' && c6 <= '9') || c6 == '/' || c6 == '-' || c6 == '.' || c6 == '?' || c6 == ':' || c6 == '@' || c6 == '&' || c6 == '=' || c6 == '+' || c6 == '$' || c6 == ',' || c6 == '%' || c6 == '_' || c6 == '!' || c6 == '~' || c6 == '*' || c6 == '\'' || c6 == '(' || c6 == ')';
        }
        return true;
    }

    public static boolean isXMLCharacter(int i5) {
        if (i5 == 10 || i5 == 13 || i5 == 9) {
            return true;
        }
        if (i5 < 32) {
            return false;
        }
        if (i5 <= 55295) {
            return true;
        }
        if (i5 < 57344) {
            return false;
        }
        if (i5 <= 65533) {
            return true;
        }
        return i5 >= 65536 && i5 <= 1114111;
    }

    public static boolean isXMLCombiningChar(char c6) {
        if (c6 < 768) {
            return false;
        }
        if (c6 <= 837) {
            return true;
        }
        if (c6 < 864) {
            return false;
        }
        if (c6 <= 865) {
            return true;
        }
        if (c6 < 1155) {
            return false;
        }
        if (c6 <= 1158) {
            return true;
        }
        if (c6 < 1425) {
            return false;
        }
        if (c6 <= 1441) {
            return true;
        }
        if (c6 < 1443) {
            return false;
        }
        if (c6 <= 1465) {
            return true;
        }
        if (c6 < 1467) {
            return false;
        }
        if (c6 <= 1469 || c6 == 1471) {
            return true;
        }
        if (c6 < 1473) {
            return false;
        }
        if (c6 <= 1474 || c6 == 1476) {
            return true;
        }
        if (c6 < 1611) {
            return false;
        }
        if (c6 <= 1618 || c6 == 1648) {
            return true;
        }
        if (c6 < 1750) {
            return false;
        }
        if (c6 <= 1756) {
            return true;
        }
        if (c6 < 1757) {
            return false;
        }
        if (c6 <= 1759) {
            return true;
        }
        if (c6 < 1760) {
            return false;
        }
        if (c6 <= 1764) {
            return true;
        }
        if (c6 < 1767) {
            return false;
        }
        if (c6 <= 1768) {
            return true;
        }
        if (c6 < 1770) {
            return false;
        }
        if (c6 <= 1773) {
            return true;
        }
        if (c6 < 2305) {
            return false;
        }
        if (c6 <= 2307 || c6 == 2364) {
            return true;
        }
        if (c6 < 2366) {
            return false;
        }
        if (c6 <= 2380 || c6 == 2381) {
            return true;
        }
        if (c6 < 2385) {
            return false;
        }
        if (c6 <= 2388) {
            return true;
        }
        if (c6 < 2402) {
            return false;
        }
        if (c6 <= 2403) {
            return true;
        }
        if (c6 < 2433) {
            return false;
        }
        if (c6 <= 2435 || c6 == 2492 || c6 == 2494 || c6 == 2495) {
            return true;
        }
        if (c6 < 2496) {
            return false;
        }
        if (c6 <= 2500) {
            return true;
        }
        if (c6 < 2503) {
            return false;
        }
        if (c6 <= 2504) {
            return true;
        }
        if (c6 < 2507) {
            return false;
        }
        if (c6 <= 2509 || c6 == 2519) {
            return true;
        }
        if (c6 < 2530) {
            return false;
        }
        if (c6 <= 2531 || c6 == 2562 || c6 == 2620 || c6 == 2622 || c6 == 2623) {
            return true;
        }
        if (c6 < 2624) {
            return false;
        }
        if (c6 <= 2626) {
            return true;
        }
        if (c6 < 2631) {
            return false;
        }
        if (c6 <= 2632) {
            return true;
        }
        if (c6 < 2635) {
            return false;
        }
        if (c6 <= 2637) {
            return true;
        }
        if (c6 < 2672) {
            return false;
        }
        if (c6 <= 2673) {
            return true;
        }
        if (c6 < 2689) {
            return false;
        }
        if (c6 <= 2691 || c6 == 2748) {
            return true;
        }
        if (c6 < 2750) {
            return false;
        }
        if (c6 <= 2757) {
            return true;
        }
        if (c6 < 2759) {
            return false;
        }
        if (c6 <= 2761) {
            return true;
        }
        if (c6 < 2763) {
            return false;
        }
        if (c6 <= 2765) {
            return true;
        }
        if (c6 < 2817) {
            return false;
        }
        if (c6 <= 2819 || c6 == 2876) {
            return true;
        }
        if (c6 < 2878) {
            return false;
        }
        if (c6 <= 2883) {
            return true;
        }
        if (c6 < 2887) {
            return false;
        }
        if (c6 <= 2888) {
            return true;
        }
        if (c6 < 2891) {
            return false;
        }
        if (c6 <= 2893) {
            return true;
        }
        if (c6 < 2902) {
            return false;
        }
        if (c6 <= 2903) {
            return true;
        }
        if (c6 < 2946) {
            return false;
        }
        if (c6 <= 2947) {
            return true;
        }
        if (c6 < 3006) {
            return false;
        }
        if (c6 <= 3010) {
            return true;
        }
        if (c6 < 3014) {
            return false;
        }
        if (c6 <= 3016) {
            return true;
        }
        if (c6 < 3018) {
            return false;
        }
        if (c6 <= 3021 || c6 == 3031) {
            return true;
        }
        if (c6 < 3073) {
            return false;
        }
        if (c6 <= 3075) {
            return true;
        }
        if (c6 < 3134) {
            return false;
        }
        if (c6 <= 3140) {
            return true;
        }
        if (c6 < 3142) {
            return false;
        }
        if (c6 <= 3144) {
            return true;
        }
        if (c6 < 3146) {
            return false;
        }
        if (c6 <= 3149) {
            return true;
        }
        if (c6 < 3157) {
            return false;
        }
        if (c6 <= 3158) {
            return true;
        }
        if (c6 < 3202) {
            return false;
        }
        if (c6 <= 3203) {
            return true;
        }
        if (c6 < 3262) {
            return false;
        }
        if (c6 <= 3268) {
            return true;
        }
        if (c6 < 3270) {
            return false;
        }
        if (c6 <= 3272) {
            return true;
        }
        if (c6 < 3274) {
            return false;
        }
        if (c6 <= 3277) {
            return true;
        }
        if (c6 < 3285) {
            return false;
        }
        if (c6 <= 3286) {
            return true;
        }
        if (c6 < 3330) {
            return false;
        }
        if (c6 <= 3331) {
            return true;
        }
        if (c6 < 3390) {
            return false;
        }
        if (c6 <= 3395) {
            return true;
        }
        if (c6 < 3398) {
            return false;
        }
        if (c6 <= 3400) {
            return true;
        }
        if (c6 < 3402) {
            return false;
        }
        if (c6 <= 3405 || c6 == 3415 || c6 == 3633) {
            return true;
        }
        if (c6 < 3636) {
            return false;
        }
        if (c6 <= 3642) {
            return true;
        }
        if (c6 < 3655) {
            return false;
        }
        if (c6 <= 3662 || c6 == 3761) {
            return true;
        }
        if (c6 < 3764) {
            return false;
        }
        if (c6 <= 3769) {
            return true;
        }
        if (c6 < 3771) {
            return false;
        }
        if (c6 <= 3772) {
            return true;
        }
        if (c6 < 3784) {
            return false;
        }
        if (c6 <= 3789) {
            return true;
        }
        if (c6 < 3864) {
            return false;
        }
        if (c6 <= 3865 || c6 == 3893 || c6 == 3895 || c6 == 3897 || c6 == 3902 || c6 == 3903) {
            return true;
        }
        if (c6 < 3953) {
            return false;
        }
        if (c6 <= 3972) {
            return true;
        }
        if (c6 < 3974) {
            return false;
        }
        if (c6 <= 3979) {
            return true;
        }
        if (c6 < 3984) {
            return false;
        }
        if (c6 <= 3989 || c6 == 3991) {
            return true;
        }
        if (c6 < 3993) {
            return false;
        }
        if (c6 <= 4013) {
            return true;
        }
        if (c6 < 4017) {
            return false;
        }
        if (c6 <= 4023 || c6 == 4025) {
            return true;
        }
        if (c6 < 8400) {
            return false;
        }
        if (c6 <= 8412 || c6 == 8417) {
            return true;
        }
        if (c6 < 12330) {
            return false;
        }
        return c6 <= 12335 || c6 == 12441 || c6 == 12442;
    }

    public static boolean isXMLDigit(char c6) {
        if (c6 < '0') {
            return false;
        }
        if (c6 <= '9') {
            return true;
        }
        if (c6 < 1632) {
            return false;
        }
        if (c6 <= 1641) {
            return true;
        }
        if (c6 < 1776) {
            return false;
        }
        if (c6 <= 1785) {
            return true;
        }
        if (c6 < 2406) {
            return false;
        }
        if (c6 <= 2415) {
            return true;
        }
        if (c6 < 2534) {
            return false;
        }
        if (c6 <= 2543) {
            return true;
        }
        if (c6 < 2662) {
            return false;
        }
        if (c6 <= 2671) {
            return true;
        }
        if (c6 < 2790) {
            return false;
        }
        if (c6 <= 2799) {
            return true;
        }
        if (c6 < 2918) {
            return false;
        }
        if (c6 <= 2927) {
            return true;
        }
        if (c6 < 3047) {
            return false;
        }
        if (c6 <= 3055) {
            return true;
        }
        if (c6 < 3174) {
            return false;
        }
        if (c6 <= 3183) {
            return true;
        }
        if (c6 < 3302) {
            return false;
        }
        if (c6 <= 3311) {
            return true;
        }
        if (c6 < 3430) {
            return false;
        }
        if (c6 <= 3439) {
            return true;
        }
        if (c6 < 3664) {
            return false;
        }
        if (c6 <= 3673) {
            return true;
        }
        if (c6 < 3792) {
            return false;
        }
        if (c6 <= 3801) {
            return true;
        }
        return c6 >= 3872 && c6 <= 3881;
    }

    public static boolean isXMLExtender(char c6) {
        if (c6 < 182) {
            return false;
        }
        if (c6 == 183 || c6 == 720 || c6 == 721 || c6 == 903 || c6 == 1600 || c6 == 3654 || c6 == 3782 || c6 == 12293) {
            return true;
        }
        if (c6 < 12337) {
            return false;
        }
        if (c6 <= 12341) {
            return true;
        }
        if (c6 < 12445) {
            return false;
        }
        if (c6 <= 12446) {
            return true;
        }
        return c6 >= 12540 && c6 <= 12542;
    }

    public static boolean isXMLLetter(char c6) {
        if (c6 < 'A') {
            return false;
        }
        if (c6 <= 'Z') {
            return true;
        }
        if (c6 < 'a') {
            return false;
        }
        if (c6 <= 'z') {
            return true;
        }
        if (c6 < 192) {
            return false;
        }
        if (c6 <= 214) {
            return true;
        }
        if (c6 < 216) {
            return false;
        }
        if (c6 <= 246) {
            return true;
        }
        if (c6 < 248) {
            return false;
        }
        if (c6 <= 255) {
            return true;
        }
        if (c6 < 256) {
            return false;
        }
        if (c6 <= 305) {
            return true;
        }
        if (c6 < 308) {
            return false;
        }
        if (c6 <= 318) {
            return true;
        }
        if (c6 < 321) {
            return false;
        }
        if (c6 <= 328) {
            return true;
        }
        if (c6 < 330) {
            return false;
        }
        if (c6 <= 382) {
            return true;
        }
        if (c6 < 384) {
            return false;
        }
        if (c6 <= 451) {
            return true;
        }
        if (c6 < 461) {
            return false;
        }
        if (c6 <= 496) {
            return true;
        }
        if (c6 < 500) {
            return false;
        }
        if (c6 <= 501) {
            return true;
        }
        if (c6 < 506) {
            return false;
        }
        if (c6 <= 535) {
            return true;
        }
        if (c6 < 592) {
            return false;
        }
        if (c6 <= 680) {
            return true;
        }
        if (c6 < 699) {
            return false;
        }
        if (c6 <= 705 || c6 == 902) {
            return true;
        }
        if (c6 < 904) {
            return false;
        }
        if (c6 <= 906 || c6 == 908) {
            return true;
        }
        if (c6 < 910) {
            return false;
        }
        if (c6 <= 929) {
            return true;
        }
        if (c6 < 931) {
            return false;
        }
        if (c6 <= 974) {
            return true;
        }
        if (c6 < 976) {
            return false;
        }
        if (c6 <= 982 || c6 == 986 || c6 == 988 || c6 == 990 || c6 == 992) {
            return true;
        }
        if (c6 < 994) {
            return false;
        }
        if (c6 <= 1011) {
            return true;
        }
        if (c6 < 1025) {
            return false;
        }
        if (c6 <= 1036) {
            return true;
        }
        if (c6 < 1038) {
            return false;
        }
        if (c6 <= 1103) {
            return true;
        }
        if (c6 < 1105) {
            return false;
        }
        if (c6 <= 1116) {
            return true;
        }
        if (c6 < 1118) {
            return false;
        }
        if (c6 <= 1153) {
            return true;
        }
        if (c6 < 1168) {
            return false;
        }
        if (c6 <= 1220) {
            return true;
        }
        if (c6 < 1223) {
            return false;
        }
        if (c6 <= 1224) {
            return true;
        }
        if (c6 < 1227) {
            return false;
        }
        if (c6 <= 1228) {
            return true;
        }
        if (c6 < 1232) {
            return false;
        }
        if (c6 <= 1259) {
            return true;
        }
        if (c6 < 1262) {
            return false;
        }
        if (c6 <= 1269) {
            return true;
        }
        if (c6 < 1272) {
            return false;
        }
        if (c6 <= 1273) {
            return true;
        }
        if (c6 < 1329) {
            return false;
        }
        if (c6 <= 1366 || c6 == 1369) {
            return true;
        }
        if (c6 < 1377) {
            return false;
        }
        if (c6 <= 1414) {
            return true;
        }
        if (c6 < 1488) {
            return false;
        }
        if (c6 <= 1514) {
            return true;
        }
        if (c6 < 1520) {
            return false;
        }
        if (c6 <= 1522) {
            return true;
        }
        if (c6 < 1569) {
            return false;
        }
        if (c6 <= 1594) {
            return true;
        }
        if (c6 < 1601) {
            return false;
        }
        if (c6 <= 1610) {
            return true;
        }
        if (c6 < 1649) {
            return false;
        }
        if (c6 <= 1719) {
            return true;
        }
        if (c6 < 1722) {
            return false;
        }
        if (c6 <= 1726) {
            return true;
        }
        if (c6 < 1728) {
            return false;
        }
        if (c6 <= 1742) {
            return true;
        }
        if (c6 < 1744) {
            return false;
        }
        if (c6 <= 1747 || c6 == 1749) {
            return true;
        }
        if (c6 < 1765) {
            return false;
        }
        if (c6 <= 1766) {
            return true;
        }
        if (c6 < 2309) {
            return false;
        }
        if (c6 <= 2361 || c6 == 2365) {
            return true;
        }
        if (c6 < 2392) {
            return false;
        }
        if (c6 <= 2401) {
            return true;
        }
        if (c6 < 2437) {
            return false;
        }
        if (c6 <= 2444) {
            return true;
        }
        if (c6 < 2447) {
            return false;
        }
        if (c6 <= 2448) {
            return true;
        }
        if (c6 < 2451) {
            return false;
        }
        if (c6 <= 2472) {
            return true;
        }
        if (c6 < 2474) {
            return false;
        }
        if (c6 <= 2480 || c6 == 2482) {
            return true;
        }
        if (c6 < 2486) {
            return false;
        }
        if (c6 <= 2489) {
            return true;
        }
        if (c6 < 2524) {
            return false;
        }
        if (c6 <= 2525) {
            return true;
        }
        if (c6 < 2527) {
            return false;
        }
        if (c6 <= 2529) {
            return true;
        }
        if (c6 < 2544) {
            return false;
        }
        if (c6 <= 2545) {
            return true;
        }
        if (c6 < 2565) {
            return false;
        }
        if (c6 <= 2570) {
            return true;
        }
        if (c6 < 2575) {
            return false;
        }
        if (c6 <= 2576) {
            return true;
        }
        if (c6 < 2579) {
            return false;
        }
        if (c6 <= 2600) {
            return true;
        }
        if (c6 < 2602) {
            return false;
        }
        if (c6 <= 2608) {
            return true;
        }
        if (c6 < 2610) {
            return false;
        }
        if (c6 <= 2611) {
            return true;
        }
        if (c6 < 2613) {
            return false;
        }
        if (c6 <= 2614) {
            return true;
        }
        if (c6 < 2616) {
            return false;
        }
        if (c6 <= 2617) {
            return true;
        }
        if (c6 < 2649) {
            return false;
        }
        if (c6 <= 2652 || c6 == 2654) {
            return true;
        }
        if (c6 < 2674) {
            return false;
        }
        if (c6 <= 2676) {
            return true;
        }
        if (c6 < 2693) {
            return false;
        }
        if (c6 <= 2699 || c6 == 2701) {
            return true;
        }
        if (c6 < 2703) {
            return false;
        }
        if (c6 <= 2705) {
            return true;
        }
        if (c6 < 2707) {
            return false;
        }
        if (c6 <= 2728) {
            return true;
        }
        if (c6 < 2730) {
            return false;
        }
        if (c6 <= 2736) {
            return true;
        }
        if (c6 < 2738) {
            return false;
        }
        if (c6 <= 2739) {
            return true;
        }
        if (c6 < 2741) {
            return false;
        }
        if (c6 <= 2745 || c6 == 2749 || c6 == 2784) {
            return true;
        }
        if (c6 < 2821) {
            return false;
        }
        if (c6 <= 2828) {
            return true;
        }
        if (c6 < 2831) {
            return false;
        }
        if (c6 <= 2832) {
            return true;
        }
        if (c6 < 2835) {
            return false;
        }
        if (c6 <= 2856) {
            return true;
        }
        if (c6 < 2858) {
            return false;
        }
        if (c6 <= 2864) {
            return true;
        }
        if (c6 < 2866) {
            return false;
        }
        if (c6 <= 2867) {
            return true;
        }
        if (c6 < 2870) {
            return false;
        }
        if (c6 <= 2873 || c6 == 2877) {
            return true;
        }
        if (c6 < 2908) {
            return false;
        }
        if (c6 <= 2909) {
            return true;
        }
        if (c6 < 2911) {
            return false;
        }
        if (c6 <= 2913) {
            return true;
        }
        if (c6 < 2949) {
            return false;
        }
        if (c6 <= 2954) {
            return true;
        }
        if (c6 < 2958) {
            return false;
        }
        if (c6 <= 2960) {
            return true;
        }
        if (c6 < 2962) {
            return false;
        }
        if (c6 <= 2965) {
            return true;
        }
        if (c6 < 2969) {
            return false;
        }
        if (c6 <= 2970 || c6 == 2972) {
            return true;
        }
        if (c6 < 2974) {
            return false;
        }
        if (c6 <= 2975) {
            return true;
        }
        if (c6 < 2979) {
            return false;
        }
        if (c6 <= 2980) {
            return true;
        }
        if (c6 < 2984) {
            return false;
        }
        if (c6 <= 2986) {
            return true;
        }
        if (c6 < 2990) {
            return false;
        }
        if (c6 <= 2997) {
            return true;
        }
        if (c6 < 2999) {
            return false;
        }
        if (c6 <= 3001) {
            return true;
        }
        if (c6 < 3077) {
            return false;
        }
        if (c6 <= 3084) {
            return true;
        }
        if (c6 < 3086) {
            return false;
        }
        if (c6 <= 3088) {
            return true;
        }
        if (c6 < 3090) {
            return false;
        }
        if (c6 <= 3112) {
            return true;
        }
        if (c6 < 3114) {
            return false;
        }
        if (c6 <= 3123) {
            return true;
        }
        if (c6 < 3125) {
            return false;
        }
        if (c6 <= 3129) {
            return true;
        }
        if (c6 < 3168) {
            return false;
        }
        if (c6 <= 3169) {
            return true;
        }
        if (c6 < 3205) {
            return false;
        }
        if (c6 <= 3212) {
            return true;
        }
        if (c6 < 3214) {
            return false;
        }
        if (c6 <= 3216) {
            return true;
        }
        if (c6 < 3218) {
            return false;
        }
        if (c6 <= 3240) {
            return true;
        }
        if (c6 < 3242) {
            return false;
        }
        if (c6 <= 3251) {
            return true;
        }
        if (c6 < 3253) {
            return false;
        }
        if (c6 <= 3257 || c6 == 3294) {
            return true;
        }
        if (c6 < 3296) {
            return false;
        }
        if (c6 <= 3297) {
            return true;
        }
        if (c6 < 3333) {
            return false;
        }
        if (c6 <= 3340) {
            return true;
        }
        if (c6 < 3342) {
            return false;
        }
        if (c6 <= 3344) {
            return true;
        }
        if (c6 < 3346) {
            return false;
        }
        if (c6 <= 3368) {
            return true;
        }
        if (c6 < 3370) {
            return false;
        }
        if (c6 <= 3385) {
            return true;
        }
        if (c6 < 3424) {
            return false;
        }
        if (c6 <= 3425) {
            return true;
        }
        if (c6 < 3585) {
            return false;
        }
        if (c6 <= 3630 || c6 == 3632) {
            return true;
        }
        if (c6 < 3634) {
            return false;
        }
        if (c6 <= 3635) {
            return true;
        }
        if (c6 < 3648) {
            return false;
        }
        if (c6 <= 3653) {
            return true;
        }
        if (c6 < 3713) {
            return false;
        }
        if (c6 <= 3714 || c6 == 3716) {
            return true;
        }
        if (c6 < 3719) {
            return false;
        }
        if (c6 <= 3720 || c6 == 3722 || c6 == 3725) {
            return true;
        }
        if (c6 < 3732) {
            return false;
        }
        if (c6 <= 3735) {
            return true;
        }
        if (c6 < 3737) {
            return false;
        }
        if (c6 <= 3743) {
            return true;
        }
        if (c6 < 3745) {
            return false;
        }
        if (c6 <= 3747 || c6 == 3749 || c6 == 3751) {
            return true;
        }
        if (c6 < 3754) {
            return false;
        }
        if (c6 <= 3755) {
            return true;
        }
        if (c6 < 3757) {
            return false;
        }
        if (c6 <= 3758 || c6 == 3760) {
            return true;
        }
        if (c6 < 3762) {
            return false;
        }
        if (c6 <= 3763 || c6 == 3773) {
            return true;
        }
        if (c6 < 3776) {
            return false;
        }
        if (c6 <= 3780) {
            return true;
        }
        if (c6 < 3904) {
            return false;
        }
        if (c6 <= 3911) {
            return true;
        }
        if (c6 < 3913) {
            return false;
        }
        if (c6 <= 3945) {
            return true;
        }
        if (c6 < 4256) {
            return false;
        }
        if (c6 <= 4293) {
            return true;
        }
        if (c6 < 4304) {
            return false;
        }
        if (c6 <= 4342 || c6 == 4352) {
            return true;
        }
        if (c6 < 4354) {
            return false;
        }
        if (c6 <= 4355) {
            return true;
        }
        if (c6 < 4357) {
            return false;
        }
        if (c6 <= 4359 || c6 == 4361) {
            return true;
        }
        if (c6 < 4363) {
            return false;
        }
        if (c6 <= 4364) {
            return true;
        }
        if (c6 < 4366) {
            return false;
        }
        if (c6 <= 4370 || c6 == 4412 || c6 == 4414 || c6 == 4416 || c6 == 4428 || c6 == 4430 || c6 == 4432) {
            return true;
        }
        if (c6 < 4436) {
            return false;
        }
        if (c6 <= 4437 || c6 == 4441) {
            return true;
        }
        if (c6 < 4447) {
            return false;
        }
        if (c6 <= 4449 || c6 == 4451 || c6 == 4453 || c6 == 4455 || c6 == 4457) {
            return true;
        }
        if (c6 < 4461) {
            return false;
        }
        if (c6 <= 4462) {
            return true;
        }
        if (c6 < 4466) {
            return false;
        }
        if (c6 <= 4467 || c6 == 4469 || c6 == 4510 || c6 == 4520 || c6 == 4523) {
            return true;
        }
        if (c6 < 4526) {
            return false;
        }
        if (c6 <= 4527) {
            return true;
        }
        if (c6 < 4535) {
            return false;
        }
        if (c6 <= 4536 || c6 == 4538) {
            return true;
        }
        if (c6 < 4540) {
            return false;
        }
        if (c6 <= 4546 || c6 == 4587 || c6 == 4592 || c6 == 4601) {
            return true;
        }
        if (c6 < 7680) {
            return false;
        }
        if (c6 <= 7835) {
            return true;
        }
        if (c6 < 7840) {
            return false;
        }
        if (c6 <= 7929) {
            return true;
        }
        if (c6 < 7936) {
            return false;
        }
        if (c6 <= 7957) {
            return true;
        }
        if (c6 < 7960) {
            return false;
        }
        if (c6 <= 7965) {
            return true;
        }
        if (c6 < 7968) {
            return false;
        }
        if (c6 <= 8005) {
            return true;
        }
        if (c6 < 8008) {
            return false;
        }
        if (c6 <= 8013) {
            return true;
        }
        if (c6 < 8016) {
            return false;
        }
        if (c6 <= 8023 || c6 == 8025 || c6 == 8027 || c6 == 8029) {
            return true;
        }
        if (c6 < 8031) {
            return false;
        }
        if (c6 <= 8061) {
            return true;
        }
        if (c6 < 8064) {
            return false;
        }
        if (c6 <= 8116) {
            return true;
        }
        if (c6 < 8118) {
            return false;
        }
        if (c6 <= 8124 || c6 == 8126) {
            return true;
        }
        if (c6 < 8130) {
            return false;
        }
        if (c6 <= 8132) {
            return true;
        }
        if (c6 < 8134) {
            return false;
        }
        if (c6 <= 8140) {
            return true;
        }
        if (c6 < 8144) {
            return false;
        }
        if (c6 <= 8147) {
            return true;
        }
        if (c6 < 8150) {
            return false;
        }
        if (c6 <= 8155) {
            return true;
        }
        if (c6 < 8160) {
            return false;
        }
        if (c6 <= 8172) {
            return true;
        }
        if (c6 < 8178) {
            return false;
        }
        if (c6 <= 8180) {
            return true;
        }
        if (c6 < 8182) {
            return false;
        }
        if (c6 <= 8188 || c6 == 8486) {
            return true;
        }
        if (c6 < 8490) {
            return false;
        }
        if (c6 <= 8491 || c6 == 8494) {
            return true;
        }
        if (c6 < 8576) {
            return false;
        }
        if (c6 <= 8578 || c6 == 12295) {
            return true;
        }
        if (c6 < 12321) {
            return false;
        }
        if (c6 <= 12329) {
            return true;
        }
        if (c6 < 12353) {
            return false;
        }
        if (c6 <= 12436) {
            return true;
        }
        if (c6 < 12449) {
            return false;
        }
        if (c6 <= 12538) {
            return true;
        }
        if (c6 < 12549) {
            return false;
        }
        if (c6 <= 12588) {
            return true;
        }
        if (c6 < 19968) {
            return false;
        }
        if (c6 <= 40869) {
            return true;
        }
        return c6 >= 44032 && c6 <= 55203;
    }

    public static boolean isXMLLetterOrDigit(char c6) {
        return isXMLLetter(c6) || isXMLDigit(c6);
    }

    public static boolean isXMLNameCharacter(char c6) {
        return isXMLLetter(c6) || isXMLDigit(c6) || c6 == '.' || c6 == '-' || c6 == '_' || c6 == ':' || isXMLCombiningChar(c6) || isXMLExtender(c6);
    }

    public static boolean isXMLNameStartCharacter(char c6) {
        return isXMLLetter(c6) || c6 == '_' || c6 == ':';
    }

    public static boolean isXMLPublicIDCharacter(char c6) {
        if (c6 >= 'a' && c6 <= 'z') {
            return true;
        }
        if (c6 < '?' || c6 > 'Z') {
            return (c6 >= '\'' && c6 <= ';') || c6 == ' ' || c6 == '!' || c6 == '=' || c6 == '#' || c6 == '$' || c6 == '_' || c6 == '%' || c6 == '\n' || c6 == '\r' || c6 == '\t';
        }
        return true;
    }

    public static boolean isXMLWhitespace(char c6) {
        return c6 == ' ' || c6 == '\n' || c6 == '\t' || c6 == '\r';
    }
}

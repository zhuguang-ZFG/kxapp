package com.android.org.kxml2.io;

import dalvik.bytecode.Opcodes;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import javax.xml.XMLConstants;
import javax.xml.transform.OutputKeys;
import libcore.internal.StringPool;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public class KXmlParser implements XmlPullParser, Closeable {
    private static final char[] ANY;
    private static final int ATTLISTDECL = 13;
    private static final char[] COMMENT_DOUBLE_DASH;
    private static final Map<String, String> DEFAULT_ENTITIES;
    private static final char[] DOUBLE_QUOTE;
    private static final int ELEMENTDECL = 11;
    private static final char[] EMPTY;
    private static final char[] END_CDATA;
    private static final char[] END_COMMENT;
    private static final char[] END_PROCESSING_INSTRUCTION;
    private static final int ENTITYDECL = 12;
    private static final String FEATURE_RELAXED = "http://xmlpull.org/v1/doc/features.html#relaxed";
    private static final char[] FIXED;
    private static final String ILLEGAL_TYPE = "Wrong event type";
    private static final char[] IMPLIED;
    private static final char[] NDATA;
    private static final char[] NOTATION;
    private static final int NOTATIONDECL = 14;
    private static final int PARAMETER_ENTITY_REF = 15;
    private static final String PROPERTY_LOCATION = "http://xmlpull.org/v1/doc/properties.html#location";
    private static final String PROPERTY_XMLDECL_STANDALONE = "http://xmlpull.org/v1/doc/properties.html#xmldecl-standalone";
    private static final String PROPERTY_XMLDECL_VERSION = "http://xmlpull.org/v1/doc/properties.html#xmldecl-version";
    private static final char[] PUBLIC;
    private static final char[] REQUIRED;
    private static final char[] SINGLE_QUOTE;
    private static final char[] START_ATTLIST;
    private static final char[] START_CDATA;
    private static final char[] START_COMMENT;
    private static final char[] START_DOCTYPE;
    private static final char[] START_ELEMENT;
    private static final char[] START_ENTITY;
    private static final char[] START_NOTATION;
    private static final char[] START_PROCESSING_INSTRUCTION;
    private static final char[] SYSTEM;
    private static final String UNEXPECTED_EOF = "Unexpected EOF";
    private static final int XML_DECLARATION = 998;
    private int attributeCount;
    private StringBuilder bufferCapture;
    private int bufferStartColumn;
    private int bufferStartLine;
    private Map<String, Map<String, String>> defaultAttributes;
    private boolean degenerated;
    private int depth;
    private Map<String, char[]> documentEntities;
    private String encoding;
    private String error;
    private boolean isWhitespace;
    private boolean keepNamespaceAttributes;
    private String location;
    private String name;
    private String namespace;
    private ContentSource nextContentSource;
    private boolean parsedTopLevelStartTag;
    private String prefix;
    private boolean processDocDecl;
    private boolean processNsp;
    private String publicId;
    private Reader reader;
    private boolean relaxed;
    private String rootElementName;
    private Boolean standalone;
    private String systemId;
    private String text;
    private int type;
    private boolean unresolved;
    private String version;
    private String[] elementStack = new String[16];
    private String[] nspStack = new String[8];
    private int[] nspCounts = new int[4];
    private char[] buffer = new char[8192];
    private int position = 0;
    private int limit = 0;
    private String[] attributes = new String[16];
    public final StringPool stringPool = new StringPool();

    enum ValueContext {
        ATTRIBUTE,
        TEXT,
        ENTITY_DECLARATION
    }

    static {
        HashMap map = new HashMap();
        DEFAULT_ENTITIES = map;
        map.put("lt", "<");
        map.put("gt", ">");
        map.put("amp", "&");
        map.put("apos", "'");
        map.put("quot", "\"");
        START_COMMENT = new char[]{'<', '!', '-', '-'};
        END_COMMENT = new char[]{'-', '-', '>'};
        COMMENT_DOUBLE_DASH = new char[]{'-', '-'};
        START_CDATA = new char[]{'<', '!', '[', 'C', 'D', 'A', 'T', 'A', '['};
        END_CDATA = new char[]{']', ']', '>'};
        START_PROCESSING_INSTRUCTION = new char[]{'<', '?'};
        END_PROCESSING_INSTRUCTION = new char[]{'?', '>'};
        START_DOCTYPE = new char[]{'<', '!', 'D', 'O', 'C', 'T', 'Y', 'P', 'E'};
        SYSTEM = new char[]{'S', 'Y', 'S', 'T', 'E', 'M'};
        PUBLIC = new char[]{'P', 'U', 'B', 'L', 'I', 'C'};
        START_ELEMENT = new char[]{'<', '!', 'E', 'L', 'E', 'M', 'E', 'N', 'T'};
        START_ATTLIST = new char[]{'<', '!', 'A', 'T', 'T', 'L', 'I', 'S', 'T'};
        START_ENTITY = new char[]{'<', '!', 'E', 'N', 'T', 'I', 'T', 'Y'};
        START_NOTATION = new char[]{'<', '!', 'N', 'O', 'T', 'A', 'T', 'I', 'O', 'N'};
        EMPTY = new char[]{'E', 'M', 'P', 'T', 'Y'};
        ANY = new char[]{'A', 'N', 'Y'};
        NDATA = new char[]{'N', 'D', 'A', 'T', 'A'};
        NOTATION = new char[]{'N', 'O', 'T', 'A', 'T', 'I', 'O', 'N'};
        REQUIRED = new char[]{'R', 'E', 'Q', 'U', 'I', 'R', 'E', 'D'};
        IMPLIED = new char[]{'I', 'M', 'P', 'L', 'I', 'E', 'D'};
        FIXED = new char[]{'F', 'I', 'X', 'E', 'D'};
        SINGLE_QUOTE = new char[]{'\''};
        DOUBLE_QUOTE = new char[]{'\"'};
    }

    public void keepNamespaceAttributes() {
        this.keepNamespaceAttributes = true;
    }

    private boolean adjustNsp() throws XmlPullParserException {
        int i;
        String prefix;
        String attrName;
        boolean any = false;
        int i2 = 0;
        while (true) {
            i = this.attributeCount;
            if (i2 >= (i << 2)) {
                break;
            }
            String attrName2 = this.attributes[i2 + 2];
            int cut = attrName2.indexOf(58);
            if (cut != -1) {
                prefix = attrName2.substring(0, cut);
                attrName = attrName2.substring(cut + 1);
            } else if (!attrName2.equals(XMLConstants.XMLNS_ATTRIBUTE)) {
                i2 += 4;
            } else {
                prefix = attrName2;
                attrName = null;
            }
            if (!prefix.equals(XMLConstants.XMLNS_ATTRIBUTE)) {
                any = true;
            } else {
                int[] iArr = this.nspCounts;
                int i3 = this.depth;
                int i4 = iArr[i3];
                iArr[i3] = i4 + 1;
                int j = i4 << 1;
                String[] strArrEnsureCapacity = ensureCapacity(this.nspStack, j + 2);
                this.nspStack = strArrEnsureCapacity;
                strArrEnsureCapacity[j] = attrName;
                String[] strArr = this.attributes;
                strArrEnsureCapacity[j + 1] = strArr[i2 + 3];
                if (attrName != null && strArr[i2 + 3].isEmpty()) {
                    checkRelaxed("illegal empty namespace");
                }
                if (this.keepNamespaceAttributes) {
                    this.attributes[i2] = XMLConstants.XMLNS_ATTRIBUTE_NS_URI;
                    any = true;
                } else {
                    String[] strArr2 = this.attributes;
                    int i5 = this.attributeCount - 1;
                    this.attributeCount = i5;
                    System.arraycopy(strArr2, i2 + 4, strArr2, i2, (i5 << 2) - i2);
                    i2 -= 4;
                }
            }
            i2 += 4;
        }
        if (any) {
            for (int i6 = (i << 2) - 4; i6 >= 0; i6 -= 4) {
                String attrName3 = this.attributes[i6 + 2];
                int cut2 = attrName3.indexOf(58);
                if (cut2 == 0 && !this.relaxed) {
                    throw new RuntimeException("illegal attribute name: " + attrName3 + " at " + this);
                }
                if (cut2 != -1) {
                    String attrPrefix = attrName3.substring(0, cut2);
                    String attrName4 = attrName3.substring(cut2 + 1);
                    String attrNs = getNamespace(attrPrefix);
                    if (attrNs == null && !this.relaxed) {
                        throw new RuntimeException("Undefined Prefix: " + attrPrefix + " in " + this);
                    }
                    String[] strArr3 = this.attributes;
                    strArr3[i6] = attrNs;
                    strArr3[i6 + 1] = attrPrefix;
                    strArr3[i6 + 2] = attrName4;
                }
            }
        }
        int cut3 = this.name.indexOf(58);
        if (cut3 == 0) {
            checkRelaxed("illegal tag name: " + this.name);
        }
        if (cut3 != -1) {
            this.prefix = this.name.substring(0, cut3);
            this.name = this.name.substring(cut3 + 1);
        }
        String namespace = getNamespace(this.prefix);
        this.namespace = namespace;
        if (namespace == null) {
            if (this.prefix != null) {
                checkRelaxed("undefined prefix: " + this.prefix);
            }
            this.namespace = "";
        }
        return any;
    }

    private String[] ensureCapacity(String[] arr, int required) {
        if (arr.length >= required) {
            return arr;
        }
        String[] bigger = new String[required + 16];
        System.arraycopy(arr, 0, bigger, 0, arr.length);
        return bigger;
    }

    private void checkRelaxed(String errorMessage) throws XmlPullParserException {
        if (!this.relaxed) {
            throw new XmlPullParserException(errorMessage, this, null);
        }
        if (this.error == null) {
            this.error = "Error: " + errorMessage;
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int next() throws XmlPullParserException, IOException {
        return next(false);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextToken() throws XmlPullParserException, IOException {
        return next(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ce, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("Unexpected token", r9, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00d1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int next(boolean r10) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.kxml2.io.KXmlParser.next(boolean):int");
    }

    private String readUntil(char[] delimiter, boolean returnText) throws XmlPullParserException, IOException {
        int i;
        int start = this.position;
        StringBuilder result = null;
        if (returnText && this.text != null) {
            result = new StringBuilder();
            result.append(this.text);
        }
        while (true) {
            int i2 = this.position;
            if (delimiter.length + i2 > this.limit) {
                if (start < i2 && returnText) {
                    if (result == null) {
                        result = new StringBuilder();
                    }
                    result.append(this.buffer, start, this.position - start);
                }
                if (!fillBuffer(delimiter.length)) {
                    checkRelaxed(UNEXPECTED_EOF);
                    this.type = 9;
                    return null;
                }
                start = this.position;
            }
            for (int i3 = 0; i3 < delimiter.length; i3++) {
                char[] cArr = this.buffer;
                i = this.position;
                if (cArr[i + i3] != delimiter[i3]) {
                    break;
                }
            }
            int end = this.position;
            this.position += delimiter.length;
            if (!returnText) {
                return null;
            }
            if (result == null) {
                return this.stringPool.get(this.buffer, start, end - start);
            }
            result.append(this.buffer, start, end - start);
            return result.toString();
            this.position = i + 1;
        }
    }

    private void readXmlDeclaration() throws XmlPullParserException, IOException {
        if (this.bufferStartLine != 0 || this.bufferStartColumn != 0 || this.position != 0) {
            checkRelaxed("processing instructions must not start with xml");
        }
        read(START_PROCESSING_INSTRUCTION);
        parseStartTag(true, true);
        if (this.attributeCount < 1 || !OutputKeys.VERSION.equals(this.attributes[2])) {
            checkRelaxed("version expected");
        }
        String[] strArr = this.attributes;
        this.version = strArr[3];
        int pos = 1;
        if (1 < this.attributeCount && OutputKeys.ENCODING.equals(strArr[6])) {
            this.encoding = this.attributes[7];
            pos = 1 + 1;
        }
        if (pos < this.attributeCount && OutputKeys.STANDALONE.equals(this.attributes[(pos * 4) + 2])) {
            String st = this.attributes[(pos * 4) + 3];
            if ("yes".equals(st)) {
                this.standalone = Boolean.TRUE;
            } else if ("no".equals(st)) {
                this.standalone = Boolean.FALSE;
            } else {
                checkRelaxed("illegal standalone value: " + st);
            }
            pos++;
        }
        if (pos != this.attributeCount) {
            checkRelaxed("unexpected attributes in XML declaration");
        }
        this.isWhitespace = true;
        this.text = null;
    }

    private String readComment(boolean returnText) throws XmlPullParserException, IOException {
        read(START_COMMENT);
        if (this.relaxed) {
            return readUntil(END_COMMENT, returnText);
        }
        String commentText = readUntil(COMMENT_DOUBLE_DASH, returnText);
        if (peekCharacter() != 62) {
            throw new XmlPullParserException("Comments may not contain --", this, null);
        }
        this.position++;
        return commentText;
    }

    private void readDoctype(boolean saveDtdText) throws XmlPullParserException, IOException {
        read(START_DOCTYPE);
        int startPosition = -1;
        if (saveDtdText) {
            this.bufferCapture = new StringBuilder();
            startPosition = this.position;
        }
        try {
            skip();
            this.rootElementName = readName();
            readExternalId(true, true);
            skip();
            if (peekCharacter() == 91) {
                readInternalSubset();
            }
            skip();
            read('>');
            skip();
        } finally {
            if (saveDtdText) {
                this.bufferCapture.append(this.buffer, 0, this.position);
                this.bufferCapture.delete(0, startPosition);
                this.text = this.bufferCapture.toString();
                this.bufferCapture = null;
            }
        }
    }

    private boolean readExternalId(boolean requireSystemName, boolean assignFields) throws XmlPullParserException, IOException {
        int delimiter;
        skip();
        int c = peekCharacter();
        if (c == 83) {
            read(SYSTEM);
        } else {
            if (c != 80) {
                return false;
            }
            read(PUBLIC);
            skip();
            if (assignFields) {
                this.publicId = readQuotedId(true);
            } else {
                readQuotedId(false);
            }
        }
        skip();
        if (!requireSystemName && (delimiter = peekCharacter()) != 34 && delimiter != 39) {
            return true;
        }
        if (assignFields) {
            this.systemId = readQuotedId(true);
        } else {
            readQuotedId(false);
        }
        return true;
    }

    private String readQuotedId(boolean returnText) throws XmlPullParserException, IOException {
        char[] delimiter;
        int quote = peekCharacter();
        if (quote == 34) {
            delimiter = DOUBLE_QUOTE;
        } else if (quote == 39) {
            delimiter = SINGLE_QUOTE;
        } else {
            throw new XmlPullParserException("Expected a quoted string", this, null);
        }
        this.position++;
        return readUntil(delimiter, returnText);
    }

    private void readInternalSubset() throws XmlPullParserException, IOException {
        read('[');
        while (true) {
            skip();
            if (peekCharacter() == 93) {
                this.position++;
                return;
            }
            int declarationType = peekType(true);
            switch (declarationType) {
                case 8:
                    read(START_PROCESSING_INSTRUCTION);
                    readUntil(END_PROCESSING_INSTRUCTION, false);
                    break;
                case 9:
                    readComment(false);
                    break;
                case 10:
                default:
                    throw new XmlPullParserException("Unexpected token", this, null);
                case 11:
                    readElementDeclaration();
                    break;
                case 12:
                    readEntityDeclaration();
                    break;
                case 13:
                    readAttributeListDeclaration();
                    break;
                case 14:
                    readNotationDeclaration();
                    break;
                case 15:
                    throw new XmlPullParserException("Parameter entity references are not supported", this, null);
            }
        }
    }

    private void readElementDeclaration() throws XmlPullParserException, IOException {
        read(START_ELEMENT);
        skip();
        readName();
        readContentSpec();
        skip();
        read('>');
    }

    private void readContentSpec() throws XmlPullParserException, IOException {
        skip();
        int c = peekCharacter();
        if (c == 40) {
            int depth = 0;
            do {
                if (c == 40) {
                    depth++;
                } else if (c == 41) {
                    depth--;
                } else if (c == -1) {
                    throw new XmlPullParserException("Unterminated element content spec", this, null);
                }
                this.position++;
                c = peekCharacter();
            } while (depth > 0);
            if (c == 42 || c == 63 || c == 43) {
                this.position++;
                return;
            }
            return;
        }
        char[] cArr = EMPTY;
        if (c == cArr[0]) {
            read(cArr);
            return;
        }
        char[] cArr2 = ANY;
        if (c == cArr2[0]) {
            read(cArr2);
            return;
        }
        throw new XmlPullParserException("Expected element content spec", this, null);
    }

    private void readAttributeListDeclaration() throws XmlPullParserException, IOException {
        read(START_ATTLIST);
        skip();
        String elementName = readName();
        while (true) {
            skip();
            int c = peekCharacter();
            if (c == 62) {
                this.position++;
                return;
            }
            String attributeName = readName();
            skip();
            if (this.position + 1 >= this.limit && !fillBuffer(2)) {
                throw new XmlPullParserException("Malformed attribute list", this, null);
            }
            char[] cArr = this.buffer;
            int i = this.position;
            char c2 = cArr[i];
            char[] cArr2 = NOTATION;
            if (c2 == cArr2[0] && cArr[i + 1] == cArr2[1]) {
                read(cArr2);
                skip();
            }
            int c3 = peekCharacter();
            if (c3 == 40) {
                this.position++;
                while (true) {
                    skip();
                    readName();
                    skip();
                    int c4 = peekCharacter();
                    if (c4 == 41) {
                        this.position++;
                        break;
                    } else if (c4 == 124) {
                        this.position++;
                    } else {
                        throw new XmlPullParserException("Malformed attribute type", this, null);
                    }
                }
            } else {
                readName();
            }
            skip();
            int c5 = peekCharacter();
            if (c5 == 35) {
                this.position++;
                int c6 = peekCharacter();
                if (c6 == 82) {
                    read(REQUIRED);
                } else if (c6 == 73) {
                    read(IMPLIED);
                } else if (c6 == 70) {
                    read(FIXED);
                } else {
                    throw new XmlPullParserException("Malformed attribute type", this, null);
                }
                skip();
                c5 = peekCharacter();
            }
            if (c5 == 34 || c5 == 39) {
                this.position++;
                String value = readValue((char) c5, true, true, ValueContext.ATTRIBUTE);
                if (peekCharacter() == c5) {
                    this.position++;
                }
                defineAttributeDefault(elementName, attributeName, value);
            }
        }
    }

    private void defineAttributeDefault(String elementName, String attributeName, String value) {
        if (this.defaultAttributes == null) {
            this.defaultAttributes = new HashMap();
        }
        Map<String, String> elementAttributes = this.defaultAttributes.get(elementName);
        if (elementAttributes == null) {
            elementAttributes = new HashMap();
            this.defaultAttributes.put(elementName, elementAttributes);
        }
        elementAttributes.put(attributeName, value);
    }

    private void readEntityDeclaration() throws XmlPullParserException, IOException {
        String entityValue;
        read(START_ENTITY);
        boolean generalEntity = true;
        skip();
        if (peekCharacter() == 37) {
            generalEntity = false;
            this.position++;
            skip();
        }
        String name = readName();
        skip();
        int quote = peekCharacter();
        if (quote == 34 || quote == 39) {
            this.position++;
            String entityValue2 = readValue((char) quote, true, false, ValueContext.ENTITY_DECLARATION);
            if (peekCharacter() == quote) {
                this.position++;
            }
            entityValue = entityValue2;
        } else if (readExternalId(true, false)) {
            entityValue = "";
            skip();
            int iPeekCharacter = peekCharacter();
            char[] cArr = NDATA;
            if (iPeekCharacter == cArr[0]) {
                read(cArr);
                skip();
                readName();
            }
        } else {
            throw new XmlPullParserException("Expected entity value or external ID", this, null);
        }
        if (generalEntity && this.processDocDecl) {
            if (this.documentEntities == null) {
                this.documentEntities = new HashMap();
            }
            this.documentEntities.put(name, entityValue.toCharArray());
        }
        skip();
        read('>');
    }

    private void readNotationDeclaration() throws XmlPullParserException, IOException {
        read(START_NOTATION);
        skip();
        readName();
        if (!readExternalId(false, false)) {
            throw new XmlPullParserException("Expected external ID or public ID for notation", this, null);
        }
        skip();
        read('>');
    }

    private void readEndTag() throws XmlPullParserException, IOException {
        read('<');
        read('/');
        this.name = readName();
        skip();
        read('>');
        int i = this.depth;
        int sp = (i - 1) * 4;
        if (i == 0) {
            checkRelaxed("read end tag " + this.name + " with no tags open");
            this.type = 9;
        } else {
            if (this.name.equals(this.elementStack[sp + 3])) {
                String[] strArr = this.elementStack;
                this.namespace = strArr[sp];
                this.prefix = strArr[sp + 1];
                this.name = strArr[sp + 2];
                return;
            }
            if (!this.relaxed) {
                throw new XmlPullParserException("expected: /" + this.elementStack[sp + 3] + " read: " + this.name, this, null);
            }
        }
    }

    private int peekType(boolean inDeclaration) throws XmlPullParserException, IOException {
        if (this.position >= this.limit && !fillBuffer(1)) {
            return 1;
        }
        char[] cArr = this.buffer;
        int i = this.position;
        switch (cArr[i]) {
            case Opcodes.OP_FILLED_NEW_ARRAY_RANGE /* 37 */:
                return inDeclaration ? 15 : 4;
            case Opcodes.OP_FILL_ARRAY_DATA /* 38 */:
                return 6;
            case Opcodes.OP_IF_GTZ /* 60 */:
                if (i + 3 >= this.limit && !fillBuffer(4)) {
                    throw new XmlPullParserException("Dangling <", this, null);
                }
                char[] cArr2 = this.buffer;
                int i2 = this.position;
                switch (cArr2[i2 + 1]) {
                    case '!':
                        switch (cArr2[i2 + 2]) {
                            case Opcodes.OP_CMPL_FLOAT /* 45 */:
                                return 9;
                            case 'A':
                                return 13;
                            case Opcodes.OP_AGET /* 68 */:
                                return 10;
                            case Opcodes.OP_AGET_WIDE /* 69 */:
                                switch (cArr2[i2 + 3]) {
                                    case Opcodes.OP_APUT_WIDE /* 76 */:
                                        return 11;
                                    case Opcodes.OP_APUT_BOOLEAN /* 78 */:
                                        return 12;
                                }
                            case Opcodes.OP_APUT_BOOLEAN /* 78 */:
                                return 14;
                            case Opcodes.OP_IPUT_OBJECT /* 91 */:
                                return 5;
                        }
                        throw new XmlPullParserException("Unexpected <!", this, null);
                    case Opcodes.OP_CMPL_DOUBLE /* 47 */:
                        return 3;
                    case '?':
                        if (i2 + 5 >= this.limit && !fillBuffer(6)) {
                            return 8;
                        }
                        char[] cArr3 = this.buffer;
                        int i3 = this.position;
                        if (cArr3[i3 + 2] != 'x' && cArr3[i3 + 2] != 'X') {
                            return 8;
                        }
                        if (cArr3[i3 + 3] != 'm' && cArr3[i3 + 3] != 'M') {
                            return 8;
                        }
                        if ((cArr3[i3 + 4] == 'l' || cArr3[i3 + 4] == 'L') && cArr3[i3 + 5] == ' ') {
                            return XML_DECLARATION;
                        }
                        return 8;
                    default:
                        return 2;
                }
            default:
                return 4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        r1 = r10.depth;
        r2 = r1 + 1;
        r10.depth = r2;
        r1 = r1 * 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (r2 != 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        r10.parsedTopLevelStartTag = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        r2 = ensureCapacity(r10.elementStack, r1 + 4);
        r10.elementStack = r2;
        r2[r1 + 3] = r10.name;
        r2 = r10.depth;
        r3 = r10.nspCounts;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        if (r2 < r3.length) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        r2 = new int[r2 + 4];
        java.lang.System.arraycopy(r3, 0, r2, 0, r3.length);
        r10.nspCounts = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0081, code lost:
    
        r0 = r10.nspCounts;
        r2 = r10.depth;
        r0[r2] = r0[r2 - 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008d, code lost:
    
        if (r10.processNsp == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        adjustNsp();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        r10.namespace = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0095, code lost:
    
        r0 = r10.defaultAttributes;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0097, code lost:
    
        if (r0 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0099, code lost:
    
        r0 = r0.get(r10.name);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a1, code lost:
    
        if (r0 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a3, code lost:
    
        r2 = r0.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00af, code lost:
    
        if (r2.hasNext() == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b1, code lost:
    
        r3 = r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c1, code lost:
    
        if (getAttributeValue(null, r3.getKey()) == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c4, code lost:
    
        r4 = r10.attributeCount;
        r10.attributeCount = r4 + 1;
        r4 = r4 * 4;
        r6 = ensureCapacity(r10.attributes, r4 + 4);
        r10.attributes = r6;
        r6[r4] = "";
        r6[r4 + 1] = null;
        r6[r4 + 2] = r3.getKey();
        r10.attributes[r4 + 3] = r3.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f3, code lost:
    
        r0 = r10.elementStack;
        r0[r1] = r10.namespace;
        r0[r1 + 1] = r10.prefix;
        r0[r1 + 2] = r10.name;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0105, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void parseStartTag(boolean r11, boolean r12) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.kxml2.io.KXmlParser.parseStartTag(boolean, boolean):void");
    }

    private void readEntity(StringBuilder out, boolean isEntityToken, boolean throwOnResolveFailure, ValueContext valueContext) throws XmlPullParserException, IOException {
        int c;
        char[] resolved;
        int start = out.length();
        char[] cArr = this.buffer;
        int i = this.position;
        this.position = i + 1;
        if (cArr[i] != '&') {
            throw new AssertionError();
        }
        out.append('&');
        while (true) {
            int c2 = peekCharacter();
            if (c2 == 59) {
                out.append(';');
                this.position++;
                String code = out.substring(start + 1, out.length() - 1);
                if (isEntityToken) {
                    this.name = code;
                }
                if (code.startsWith("#")) {
                    try {
                        if (code.startsWith("#x")) {
                            c = Integer.parseInt(code.substring(2), 16);
                        } else {
                            c = Integer.parseInt(code.substring(1));
                        }
                        out.delete(start, out.length());
                        out.appendCodePoint(c);
                        this.unresolved = false;
                        return;
                    } catch (NumberFormatException e) {
                        throw new XmlPullParserException("Invalid character reference: &" + code);
                    } catch (IllegalArgumentException e2) {
                        throw new XmlPullParserException("Invalid character reference: &" + code);
                    }
                }
                if (valueContext == ValueContext.ENTITY_DECLARATION) {
                    return;
                }
                String defaultEntity = DEFAULT_ENTITIES.get(code);
                if (defaultEntity != null) {
                    out.delete(start, out.length());
                    this.unresolved = false;
                    out.append(defaultEntity);
                    return;
                }
                Map<String, char[]> map = this.documentEntities;
                if (map != null && (resolved = map.get(code)) != null) {
                    out.delete(start, out.length());
                    this.unresolved = false;
                    if (this.processDocDecl) {
                        pushContentSource(resolved);
                        return;
                    } else {
                        out.append(resolved);
                        return;
                    }
                }
                if (this.systemId != null) {
                    out.delete(start, out.length());
                    return;
                }
                this.unresolved = true;
                if (throwOnResolveFailure) {
                    checkRelaxed("unresolved: &" + code + ";");
                    return;
                }
                return;
            }
            if (c2 >= 128 || ((c2 >= 48 && c2 <= 57) || ((c2 >= 97 && c2 <= 122) || ((c2 >= 65 && c2 <= 90) || c2 == 95 || c2 == 45 || c2 == 35)))) {
                this.position++;
                out.append((char) c2);
            } else if (this.relaxed) {
                return;
            } else {
                throw new XmlPullParserException("unterminated entity ref", this, null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x013f, code lost:
    
        if (r4 != null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0148, code lost:
    
        return r16.stringPool.get(r5, r3, r6 - r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0149, code lost:
    
        r4.append(r5, r3, r6 - r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0151, code lost:
    
        return r4.toString();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String readValue(char r17, boolean r18, boolean r19, com.android.org.kxml2.io.KXmlParser.ValueContext r20) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.kxml2.io.KXmlParser.readValue(char, boolean, boolean, com.android.org.kxml2.io.KXmlParser$ValueContext):java.lang.String");
    }

    private void read(char expected) throws XmlPullParserException, IOException {
        int c = peekCharacter();
        if (c != expected) {
            checkRelaxed("expected: '" + expected + "' actual: '" + ((char) c) + "'");
            if (c == -1) {
                return;
            }
        }
        this.position++;
    }

    private void read(char[] chars) throws XmlPullParserException, IOException {
        if (this.position + chars.length > this.limit && !fillBuffer(chars.length)) {
            checkRelaxed("expected: '" + new String(chars) + "' but was EOF");
            return;
        }
        for (int i = 0; i < chars.length; i++) {
            if (this.buffer[this.position + i] != chars[i]) {
                checkRelaxed("expected: \"" + new String(chars) + "\" but was \"" + new String(this.buffer, this.position, chars.length) + "...\"");
            }
        }
        int i2 = this.position;
        this.position = i2 + chars.length;
    }

    private int peekCharacter() throws XmlPullParserException, IOException {
        if (this.position < this.limit || fillBuffer(1)) {
            return this.buffer[this.position];
        }
        return -1;
    }

    private boolean fillBuffer(int minimum) throws XmlPullParserException, IOException {
        int i;
        int i2;
        while (this.nextContentSource != null) {
            if (this.position < this.limit) {
                throw new XmlPullParserException("Unbalanced entity!", this, null);
            }
            popContentSource();
            if (this.limit - this.position >= minimum) {
                return true;
            }
        }
        int i3 = 0;
        while (true) {
            i = this.position;
            if (i3 >= i) {
                break;
            }
            if (this.buffer[i3] == '\n') {
                this.bufferStartLine++;
                this.bufferStartColumn = 0;
            } else {
                this.bufferStartColumn++;
            }
            i3++;
        }
        StringBuilder sb = this.bufferCapture;
        if (sb != null) {
            sb.append(this.buffer, 0, i);
        }
        int i4 = this.limit;
        int i5 = this.position;
        if (i4 != i5) {
            int i6 = i4 - i5;
            this.limit = i6;
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i5, cArr, 0, i6);
        } else {
            this.limit = 0;
        }
        this.position = 0;
        do {
            Reader reader = this.reader;
            char[] cArr2 = this.buffer;
            int i7 = this.limit;
            int total = reader.read(cArr2, i7, cArr2.length - i7);
            if (total == -1) {
                return false;
            }
            i2 = this.limit + total;
            this.limit = i2;
        } while (i2 < minimum);
        return true;
    }

    private String readName() throws XmlPullParserException, IOException {
        if (this.position >= this.limit && !fillBuffer(1)) {
            checkRelaxed("name expected");
            return "";
        }
        int start = this.position;
        StringBuilder result = null;
        char[] cArr = this.buffer;
        int i = this.position;
        char c = cArr[i];
        if ((c >= 'a' && c <= 'z') || ((c >= 'A' && c <= 'Z') || c == '_' || c == ':' || c >= 192 || this.relaxed)) {
            this.position = i + 1;
            while (true) {
                if (this.position >= this.limit) {
                    if (result == null) {
                        result = new StringBuilder();
                    }
                    result.append(this.buffer, start, this.position - start);
                    if (!fillBuffer(1)) {
                        return result.toString();
                    }
                    start = this.position;
                }
                char[] cArr2 = this.buffer;
                int i2 = this.position;
                char c2 = cArr2[i2];
                if ((c2 >= 'a' && c2 <= 'z') || ((c2 >= 'A' && c2 <= 'Z') || ((c2 >= '0' && c2 <= '9') || c2 == '_' || c2 == '-' || c2 == ':' || c2 == '.' || c2 >= 183))) {
                    this.position = i2 + 1;
                } else {
                    if (result == null) {
                        return this.stringPool.get(cArr2, start, i2 - start);
                    }
                    result.append(cArr2, start, i2 - start);
                    return result.toString();
                }
            }
        } else {
            checkRelaxed("name expected");
            return "";
        }
    }

    private void skip() throws XmlPullParserException, IOException {
        while (true) {
            if (this.position < this.limit || fillBuffer(1)) {
                char[] cArr = this.buffer;
                int i = this.position;
                if (cArr[i] <= ' ') {
                    this.position = i + 1;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(Reader reader) throws XmlPullParserException {
        this.reader = reader;
        this.type = 0;
        this.parsedTopLevelStartTag = false;
        this.name = null;
        this.namespace = null;
        this.degenerated = false;
        this.attributeCount = -1;
        this.encoding = null;
        this.version = null;
        this.standalone = null;
        if (reader == null) {
            return;
        }
        this.position = 0;
        this.limit = 0;
        this.bufferStartLine = 0;
        this.bufferStartColumn = 0;
        this.depth = 0;
        this.documentEntities = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(InputStream is, String charset) throws XmlPullParserException {
        boolean detectCharset;
        int i;
        this.position = 0;
        this.limit = 0;
        if (charset != null) {
            detectCharset = false;
        } else {
            detectCharset = true;
        }
        if (is == null) {
            throw new IllegalArgumentException("is == null");
        }
        if (detectCharset) {
            int firstFourBytes = 0;
            while (this.limit < 4 && (i = is.read()) != -1) {
                try {
                    firstFourBytes = (firstFourBytes << 8) | i;
                    char[] cArr = this.buffer;
                    int i2 = this.limit;
                    this.limit = i2 + 1;
                    cArr[i2] = (char) i;
                } catch (Exception e) {
                    throw new XmlPullParserException("Invalid stream or encoding: " + e, this, e);
                }
            }
            if (this.limit == 4) {
                switch (firstFourBytes) {
                    case -131072:
                        charset = "UTF-32LE";
                        this.limit = 0;
                        break;
                    case Opcodes.OP_IF_GTZ /* 60 */:
                        charset = "UTF-32BE";
                        this.buffer[0] = '<';
                        this.limit = 1;
                        break;
                    case 65279:
                        charset = "UTF-32BE";
                        this.limit = 0;
                        break;
                    case 3932223:
                        charset = "UTF-16BE";
                        char[] cArr2 = this.buffer;
                        cArr2[0] = '<';
                        cArr2[1] = '?';
                        this.limit = 2;
                        break;
                    case 1006632960:
                        charset = "UTF-32LE";
                        this.buffer[0] = '<';
                        this.limit = 1;
                        break;
                    case 1006649088:
                        charset = "UTF-16LE";
                        char[] cArr3 = this.buffer;
                        cArr3[0] = '<';
                        cArr3[1] = '?';
                        this.limit = 2;
                        break;
                    case 1010792557:
                        while (true) {
                            int i3 = is.read();
                            if (i3 == -1) {
                                break;
                            } else {
                                char[] cArr4 = this.buffer;
                                int i4 = this.limit;
                                int i5 = i4 + 1;
                                this.limit = i5;
                                cArr4[i4] = (char) i3;
                                if (i3 == 62) {
                                    String s = new String(cArr4, 0, i5);
                                    int i0 = s.indexOf(OutputKeys.ENCODING);
                                    if (i0 != -1) {
                                        while (s.charAt(i0) != '\"' && s.charAt(i0) != '\'') {
                                            i0++;
                                        }
                                        int i02 = i0 + 1;
                                        char deli = s.charAt(i0);
                                        int i1 = s.indexOf(deli, i02);
                                        charset = s.substring(i02, i1);
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        if ((firstFourBytes & (-65536)) == -16842752) {
                            charset = "UTF-16BE";
                            char[] cArr5 = this.buffer;
                            cArr5[0] = (char) ((cArr5[2] << '\b') | cArr5[3]);
                            this.limit = 1;
                        } else if (((-65536) & firstFourBytes) == -131072) {
                            charset = "UTF-16LE";
                            char[] cArr6 = this.buffer;
                            cArr6[0] = (char) ((cArr6[3] << '\b') | cArr6[2]);
                            this.limit = 1;
                        } else if ((firstFourBytes & (-256)) == -272908544) {
                            charset = "UTF-8";
                            char[] cArr7 = this.buffer;
                            cArr7[0] = cArr7[3];
                            this.limit = 1;
                        }
                        break;
                }
            }
        }
        if (charset == null) {
            charset = "UTF-8";
        }
        int savedLimit = this.limit;
        setInput(new InputStreamReader(is, charset));
        this.encoding = charset;
        this.limit = savedLimit;
        if (!detectCharset && peekCharacter() == 65279) {
            int i6 = this.limit - 1;
            this.limit = i6;
            char[] cArr8 = this.buffer;
            System.arraycopy(cArr8, 1, cArr8, 0, i6);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Reader reader = this.reader;
        if (reader != null) {
            reader.close();
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean getFeature(String feature) {
        if (XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(feature)) {
            return this.processNsp;
        }
        if (FEATURE_RELAXED.equals(feature)) {
            return this.relaxed;
        }
        if (XmlPullParser.FEATURE_PROCESS_DOCDECL.equals(feature)) {
            return this.processDocDecl;
        }
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getInputEncoding() {
        return this.encoding;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void defineEntityReplacementText(String entity, String value) throws XmlPullParserException {
        if (this.processDocDecl) {
            throw new IllegalStateException("Entity replacement text may not be defined with DOCTYPE processing enabled.");
        }
        if (this.reader == null) {
            throw new IllegalStateException("Entity replacement text must be defined after setInput()");
        }
        if (this.documentEntities == null) {
            this.documentEntities = new HashMap();
        }
        this.documentEntities.put(entity, value.toCharArray());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public Object getProperty(String property) {
        if (property.equals(PROPERTY_XMLDECL_VERSION)) {
            return this.version;
        }
        if (property.equals(PROPERTY_XMLDECL_STANDALONE)) {
            return this.standalone;
        }
        if (property.equals(PROPERTY_LOCATION)) {
            String str = this.location;
            return str != null ? str : this.reader.toString();
        }
        return null;
    }

    public String getRootElementName() {
        return this.rootElementName;
    }

    public String getSystemId() {
        return this.systemId;
    }

    public String getPublicId() {
        return this.publicId;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getNamespaceCount(int depth) {
        if (depth > this.depth) {
            throw new IndexOutOfBoundsException();
        }
        return this.nspCounts[depth];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespacePrefix(int pos) {
        return this.nspStack[pos * 2];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespaceUri(int pos) {
        return this.nspStack[(pos * 2) + 1];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespace(String prefix) {
        if (XMLConstants.XML_NS_PREFIX.equals(prefix)) {
            return "http://www.w3.org/XML/1998/namespace";
        }
        if (XMLConstants.XMLNS_ATTRIBUTE.equals(prefix)) {
            return XMLConstants.XMLNS_ATTRIBUTE_NS_URI;
        }
        for (int i = (getNamespaceCount(this.depth) << 1) - 2; i >= 0; i -= 2) {
            if (prefix == null) {
                String[] strArr = this.nspStack;
                if (strArr[i] == null) {
                    return strArr[i + 1];
                }
            } else if (prefix.equals(this.nspStack[i])) {
                return this.nspStack[i + 1];
            }
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getDepth() {
        return this.depth;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getPositionDescription() {
        StringBuilder buf = new StringBuilder(this.type < TYPES.length ? TYPES[this.type] : "unknown");
        buf.append(' ');
        int i = this.type;
        if (i == 2 || i == 3) {
            if (this.degenerated) {
                buf.append("(empty) ");
            }
            buf.append('<');
            if (this.type == 3) {
                buf.append('/');
            }
            if (this.prefix != null) {
                buf.append("{" + this.namespace + "}" + this.prefix + ":");
            }
            buf.append(this.name);
            int cnt = this.attributeCount * 4;
            for (int i2 = 0; i2 < cnt; i2 += 4) {
                buf.append(' ');
                if (this.attributes[i2 + 1] != null) {
                    buf.append("{" + this.attributes[i2] + "}" + this.attributes[i2 + 1] + ":");
                }
                buf.append(this.attributes[i2 + 2] + "='" + this.attributes[i2 + 3] + "'");
            }
            buf.append('>');
        } else if (i != 7) {
            if (i != 4) {
                buf.append(getText());
            } else if (this.isWhitespace) {
                buf.append("(whitespace)");
            } else {
                String text = getText();
                if (text.length() > 16) {
                    text = text.substring(0, 16) + "...";
                }
                buf.append(text);
            }
        }
        buf.append("@" + getLineNumber() + ":" + getColumnNumber());
        if (this.location != null) {
            buf.append(" in ");
            buf.append(this.location);
        } else if (this.reader != null) {
            buf.append(" in ");
            buf.append(this.reader.toString());
        }
        return buf.toString();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getLineNumber() {
        int result = this.bufferStartLine;
        for (int i = 0; i < this.position; i++) {
            if (this.buffer[i] == '\n') {
                result++;
            }
        }
        int i2 = result + 1;
        return i2;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getColumnNumber() {
        int result = this.bufferStartColumn;
        for (int i = 0; i < this.position; i++) {
            if (this.buffer[i] == '\n') {
                result = 0;
            } else {
                result++;
            }
        }
        int i2 = result + 1;
        return i2;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isWhitespace() throws XmlPullParserException {
        int i = this.type;
        if (i != 4 && i != 7 && i != 5) {
            throw new XmlPullParserException(ILLEGAL_TYPE, this, null);
        }
        return this.isWhitespace;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getText() {
        int i = this.type;
        if (i < 4) {
            return null;
        }
        if (i == 6 && this.unresolved) {
            return null;
        }
        String str = this.text;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public char[] getTextCharacters(int[] poslen) {
        String text = getText();
        if (text == null) {
            poslen[0] = -1;
            poslen[1] = -1;
            return null;
        }
        char[] result = text.toCharArray();
        poslen[0] = 0;
        poslen[1] = result.length;
        return result;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespace() {
        return this.namespace;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getName() {
        return this.name;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getPrefix() {
        return this.prefix;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isEmptyElementTag() throws XmlPullParserException {
        if (this.type != 2) {
            throw new XmlPullParserException(ILLEGAL_TYPE, this, null);
        }
        return this.degenerated;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getAttributeCount() {
        return this.attributeCount;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeType(int index) {
        return "CDATA";
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isAttributeDefault(int index) {
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeNamespace(int index) {
        if (index >= this.attributeCount) {
            throw new IndexOutOfBoundsException();
        }
        return this.attributes[index * 4];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeName(int index) {
        if (index >= this.attributeCount) {
            throw new IndexOutOfBoundsException();
        }
        return this.attributes[(index * 4) + 2];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributePrefix(int index) {
        if (index >= this.attributeCount) {
            throw new IndexOutOfBoundsException();
        }
        return this.attributes[(index * 4) + 1];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeValue(int index) {
        if (index >= this.attributeCount) {
            throw new IndexOutOfBoundsException();
        }
        return this.attributes[(index * 4) + 3];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeValue(String namespace, String name) {
        for (int i = (this.attributeCount * 4) - 4; i >= 0; i -= 4) {
            if (this.attributes[i + 2].equals(name) && (namespace == null || this.attributes[i].equals(namespace))) {
                return this.attributes[i + 3];
            }
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getEventType() throws XmlPullParserException {
        return this.type;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextTag() throws XmlPullParserException, IOException {
        next();
        if (this.type == 4 && this.isWhitespace) {
            next();
        }
        int i = this.type;
        if (i != 3 && i != 2) {
            throw new XmlPullParserException("unexpected type", this, null);
        }
        return i;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void require(int type, String namespace, String name) throws XmlPullParserException, IOException {
        if (type != this.type || ((namespace != null && !namespace.equals(getNamespace())) || (name != null && !name.equals(getName())))) {
            throw new XmlPullParserException("expected: " + TYPES[type] + " {" + namespace + "}" + name, this, null);
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String nextText() throws XmlPullParserException, IOException {
        String result;
        if (this.type != 2) {
            throw new XmlPullParserException("precondition: START_TAG", this, null);
        }
        next();
        if (this.type == 4) {
            result = getText();
            next();
        } else {
            result = "";
        }
        if (this.type != 3) {
            throw new XmlPullParserException("END_TAG expected", this, null);
        }
        return result;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setFeature(String feature, boolean value) throws XmlPullParserException {
        if (XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(feature)) {
            this.processNsp = value;
        } else if (XmlPullParser.FEATURE_PROCESS_DOCDECL.equals(feature)) {
            this.processDocDecl = value;
        } else {
            if (FEATURE_RELAXED.equals(feature)) {
                this.relaxed = value;
                return;
            }
            throw new XmlPullParserException("unsupported feature: " + feature, this, null);
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setProperty(String property, Object value) throws XmlPullParserException {
        if (property.equals(PROPERTY_LOCATION)) {
            this.location = String.valueOf(value);
            return;
        }
        throw new XmlPullParserException("unsupported property: " + property);
    }

    static class ContentSource {
        private final char[] buffer;
        private final int limit;
        private final ContentSource next;
        private final int position;

        ContentSource(ContentSource next, char[] buffer, int position, int limit) {
            this.next = next;
            this.buffer = buffer;
            this.position = position;
            this.limit = limit;
        }
    }

    private void pushContentSource(char[] newBuffer) {
        this.nextContentSource = new ContentSource(this.nextContentSource, this.buffer, this.position, this.limit);
        this.buffer = newBuffer;
        this.position = 0;
        this.limit = newBuffer.length;
    }

    private void popContentSource() {
        this.buffer = this.nextContentSource.buffer;
        this.position = this.nextContentSource.position;
        this.limit = this.nextContentSource.limit;
        this.nextContentSource = this.nextContentSource.next;
    }
}

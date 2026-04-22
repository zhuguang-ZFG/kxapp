package com.kvenjoy.kdraw.svg;

import androidx.activity.b;
import com.kvenjoy.kdraw.svg.SVG;
import com.kvenjoy.kdraw.svg.SVGParser;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CSSParser {
    private static final String CLASS = "class";
    private static final String ID = "id";
    private boolean inMediaRule = false;
    private MediaType rendererMediaType;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.svg.CSSParser$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$kdraw$svg$CSSParser$AttribOp;

        static {
            int[] iArr = new int[AttribOp.values().length];
            $SwitchMap$com$kvenjoy$kdraw$svg$CSSParser$AttribOp = iArr;
            try {
                iArr[AttribOp.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$CSSParser$AttribOp[AttribOp.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$CSSParser$AttribOp[AttribOp.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class Attrib {
        public String name;
        public AttribOp operation;
        public String value;

        public Attrib(String str, AttribOp attribOp, String str2) {
            this.name = str;
            this.operation = attribOp;
            this.value = str2;
        }
    }

    public enum AttribOp {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    public static class CSSTextScanner extends SVGParser.TextScanner {
        public CSSTextScanner(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", GcodePreprocessorUtils.EMPTY));
        }

        private String nextAttribValue() {
            if (empty()) {
                return null;
            }
            String strNextQuotedString = nextQuotedString();
            return strNextQuotedString != null ? strNextQuotedString : nextIdentifier();
        }

        private int scanForIdentifier() {
            int i5;
            if (empty()) {
                return this.position;
            }
            int i6 = this.position;
            int iCharAt = this.input.charAt(i6);
            if (iCharAt == 45) {
                iCharAt = advanceChar();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i5 = i6;
            } else {
                while (true) {
                    int iAdvanceChar = advanceChar();
                    if (iAdvanceChar < 65 || iAdvanceChar > 90) {
                        if (iAdvanceChar < 97 || iAdvanceChar > 122) {
                            if (iAdvanceChar < 48 || iAdvanceChar > 57) {
                                if (iAdvanceChar != 45 && iAdvanceChar != 95) {
                                    break;
                                }
                            }
                        }
                    }
                }
                i5 = this.position;
            }
            this.position = i6;
            return i5;
        }

        public String nextIdentifier() {
            int iScanForIdentifier = scanForIdentifier();
            int i5 = this.position;
            if (iScanForIdentifier == i5) {
                return null;
            }
            String strSubstring = this.input.substring(i5, iScanForIdentifier);
            this.position = iScanForIdentifier;
            return strSubstring;
        }

        public String nextPropertyValue() {
            if (empty()) {
                return null;
            }
            int i5 = this.position;
            int iCharAt = this.input.charAt(i5);
            int i6 = i5;
            while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && !isEOL(iCharAt)) {
                if (!isWhitespace(iCharAt)) {
                    i6 = this.position + 1;
                }
                iCharAt = advanceChar();
            }
            if (this.position > i5) {
                return this.input.substring(i5, i6);
            }
            this.position = i5;
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:87:0x014e, code lost:
        
            if (r4 == null) goto L90;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0150, code lost:
        
            r11.add(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x0153, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x0154, code lost:
        
            r10.position = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x0156, code lost:
        
            return false;
         */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0140  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean nextSimpleSelector(Selector selector) throws SAXException {
            Combinator combinator;
            SimpleSelector simpleSelector;
            String strNextAttribValue;
            if (empty()) {
                return false;
            }
            int i5 = this.position;
            if (selector.isEmpty()) {
                combinator = null;
            } else {
                if (consume('>')) {
                    combinator = Combinator.CHILD;
                } else {
                    if (consume('+')) {
                        combinator = Combinator.FOLLOWS;
                    }
                    combinator = null;
                }
                skipWhitespace();
            }
            if (consume('*')) {
                simpleSelector = new SimpleSelector(combinator, null);
            } else {
                String strNextIdentifier = nextIdentifier();
                if (strNextIdentifier != null) {
                    SimpleSelector simpleSelector2 = new SimpleSelector(combinator, strNextIdentifier);
                    selector.addedElement();
                    simpleSelector = simpleSelector2;
                } else {
                    simpleSelector = null;
                }
            }
            while (true) {
                if (empty()) {
                    break;
                }
                if (!consume('.')) {
                    if (consume('#')) {
                        if (simpleSelector == null) {
                            simpleSelector = new SimpleSelector(combinator, null);
                        }
                        String strNextIdentifier2 = nextIdentifier();
                        if (strNextIdentifier2 == null) {
                            throw new SAXException("Invalid \"#id\" selector in <style> element");
                        }
                        simpleSelector.addAttrib(CSSParser.ID, AttribOp.EQUALS, strNextIdentifier2);
                        selector.addedIdAttribute();
                    }
                    if (simpleSelector == null) {
                        break;
                    }
                    if (consume('[')) {
                        skipWhitespace();
                        String strNextIdentifier3 = nextIdentifier();
                        if (strNextIdentifier3 == null) {
                            throw new SAXException("Invalid attribute selector in <style> element");
                        }
                        skipWhitespace();
                        AttribOp attribOp = consume('=') ? AttribOp.EQUALS : consume("~=") ? AttribOp.INCLUDES : consume("|=") ? AttribOp.DASHMATCH : null;
                        if (attribOp != null) {
                            skipWhitespace();
                            strNextAttribValue = nextAttribValue();
                            if (strNextAttribValue == null) {
                                throw new SAXException("Invalid attribute selector in <style> element");
                            }
                            skipWhitespace();
                        } else {
                            strNextAttribValue = null;
                        }
                        if (!consume(']')) {
                            throw new SAXException("Invalid attribute selector in <style> element");
                        }
                        if (attribOp == null) {
                            attribOp = AttribOp.EXISTS;
                        }
                        simpleSelector.addAttrib(strNextIdentifier3, attribOp, strNextAttribValue);
                    } else if (consume(':')) {
                        int i6 = this.position;
                        if (nextIdentifier() != null) {
                            if (consume('(')) {
                                skipWhitespace();
                                if (nextIdentifier() != null) {
                                    skipWhitespace();
                                    if (consume(')')) {
                                        simpleSelector.addPseudo(this.input.substring(i6, this.position));
                                        selector.addedAttributeOrPseudo();
                                    } else {
                                        this.position = i6 - 1;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (simpleSelector == null) {
                        simpleSelector = new SimpleSelector(combinator, null);
                    }
                    String strNextIdentifier4 = nextIdentifier();
                    if (strNextIdentifier4 == null) {
                        throw new SAXException("Invalid \".class\" selector in <style> element");
                    }
                    simpleSelector.addAttrib(CSSParser.CLASS, AttribOp.EQUALS, strNextIdentifier4);
                }
                selector.addedAttributeOrPseudo();
            }
        }
    }

    public enum Combinator {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    public enum MediaType {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        tty,
        tv
    }

    public static class Rule {
        public Selector selector;
        public SVG.Style style;

        public Rule(Selector selector, SVG.Style style) {
            this.selector = selector;
            this.style = style;
        }

        public String toString() {
            return this.selector + " {}";
        }
    }

    public static class Ruleset {
        private List<Rule> rules = null;

        public void add(Rule rule) {
            if (this.rules == null) {
                this.rules = new ArrayList();
            }
            for (int i5 = 0; i5 < this.rules.size(); i5++) {
                if (this.rules.get(i5).selector.specificity > rule.selector.specificity) {
                    this.rules.add(i5, rule);
                    return;
                }
            }
            this.rules.add(rule);
        }

        public void addAll(Ruleset ruleset) {
            if (ruleset.rules == null) {
                return;
            }
            if (this.rules == null) {
                this.rules = new ArrayList(ruleset.rules.size());
            }
            Iterator<Rule> it = ruleset.rules.iterator();
            while (it.hasNext()) {
                this.rules.add(it.next());
            }
        }

        public List<Rule> getRules() {
            return this.rules;
        }

        public boolean isEmpty() {
            List<Rule> list = this.rules;
            return list == null || list.isEmpty();
        }

        public String toString() {
            if (this.rules == null) {
                return GcodePreprocessorUtils.EMPTY;
            }
            StringBuilder sb = new StringBuilder();
            Iterator<Rule> it = this.rules.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toString());
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    public static class Selector {
        public List<SimpleSelector> selector = null;
        public int specificity = 0;

        public void add(SimpleSelector simpleSelector) {
            if (this.selector == null) {
                this.selector = new ArrayList();
            }
            this.selector.add(simpleSelector);
        }

        public void addedAttributeOrPseudo() {
            this.specificity += 100;
        }

        public void addedElement() {
            this.specificity++;
        }

        public void addedIdAttribute() {
            this.specificity += 10000;
        }

        public SimpleSelector get(int i5) {
            return this.selector.get(i5);
        }

        public boolean isEmpty() {
            List<SimpleSelector> list = this.selector;
            if (list == null) {
                return true;
            }
            return list.isEmpty();
        }

        public int size() {
            List<SimpleSelector> list = this.selector;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator<SimpleSelector> it = this.selector.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(' ');
            }
            sb.append('(');
            sb.append(this.specificity);
            sb.append(')');
            return sb.toString();
        }
    }

    public static class SimpleSelector {
        public Combinator combinator;
        public String tag;
        public List<Attrib> attribs = null;
        public List<String> pseudos = null;

        public SimpleSelector(Combinator combinator, String str) {
            this.combinator = null;
            this.tag = null;
            this.combinator = combinator == null ? Combinator.DESCENDANT : combinator;
            this.tag = str;
        }

        public void addAttrib(String str, AttribOp attribOp, String str2) {
            if (this.attribs == null) {
                this.attribs = new ArrayList();
            }
            this.attribs.add(new Attrib(str, attribOp, str2));
        }

        public void addPseudo(String str) {
            if (this.pseudos == null) {
                this.pseudos = new ArrayList();
            }
            this.pseudos.add(str);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            String str;
            List<Attrib> list;
            List<String> list2;
            String str2;
            String str3;
            StringBuilder sb = new StringBuilder();
            Combinator combinator = this.combinator;
            if (combinator != Combinator.CHILD) {
                str3 = combinator == Combinator.FOLLOWS ? "+ " : "> ";
                str = this.tag;
                if (str == null) {
                    str = "*";
                }
                sb.append(str);
                list = this.attribs;
                if (list != null) {
                    for (Attrib attrib : list) {
                        sb.append('[');
                        sb.append(attrib.name);
                        int i5 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$CSSParser$AttribOp[attrib.operation.ordinal()];
                        if (i5 != 1) {
                            if (i5 == 2) {
                                str2 = "~=";
                            } else if (i5 != 3) {
                                sb.append(']');
                            } else {
                                str2 = "|=";
                            }
                            sb.append(str2);
                        } else {
                            sb.append('=');
                        }
                        sb.append(attrib.value);
                        sb.append(']');
                    }
                }
                list2 = this.pseudos;
                if (list2 != null) {
                    for (String str4 : list2) {
                        sb.append(':');
                        sb.append(str4);
                    }
                }
                return sb.toString();
            }
            sb.append(str3);
            str = this.tag;
            if (str == null) {
            }
            sb.append(str);
            list = this.attribs;
            if (list != null) {
            }
            list2 = this.pseudos;
            if (list2 != null) {
            }
            return sb.toString();
        }
    }

    public CSSParser(MediaType mediaType) {
        this.rendererMediaType = mediaType;
    }

    private static int getChildPosition(List<SVG.SvgContainer> list, int i5, SVG.SvgElementBase svgElementBase) {
        if (i5 < 0) {
            return -1;
        }
        SVG.SvgContainer svgContainer = list.get(i5);
        SVG.SvgContainer svgContainer2 = svgElementBase.parent;
        if (svgContainer != svgContainer2) {
            return -1;
        }
        Iterator<SVG.SvgObject> it = svgContainer2.getChildren().iterator();
        int i6 = 0;
        while (it.hasNext()) {
            if (it.next() == svgElementBase) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    public static boolean mediaMatches(String str, MediaType mediaType) throws SAXException {
        CSSTextScanner cSSTextScanner = new CSSTextScanner(str);
        cSSTextScanner.skipWhitespace();
        List<MediaType> mediaList = parseMediaList(cSSTextScanner);
        if (cSSTextScanner.empty()) {
            return mediaMatches(mediaList, mediaType);
        }
        throw new SAXException("Invalid @media type list");
    }

    private static boolean mediaMatches(List<MediaType> list, MediaType mediaType) {
        for (MediaType mediaType2 : list) {
            if (mediaType2 == MediaType.all || mediaType2 == mediaType) {
                return true;
            }
        }
        return false;
    }

    private void parseAtRule(Ruleset ruleset, CSSTextScanner cSSTextScanner) throws SAXException {
        String strNextIdentifier = cSSTextScanner.nextIdentifier();
        cSSTextScanner.skipWhitespace();
        if (strNextIdentifier == null) {
            throw new SAXException("Invalid '@' rule in <style> element");
        }
        if (this.inMediaRule || !strNextIdentifier.equals("media")) {
            warn("Ignoring @%s rule", strNextIdentifier);
            skipAtRule(cSSTextScanner);
        } else {
            List<MediaType> mediaList = parseMediaList(cSSTextScanner);
            if (!cSSTextScanner.consume('{')) {
                throw new SAXException("Invalid @media rule: missing rule set");
            }
            cSSTextScanner.skipWhitespace();
            if (mediaMatches(mediaList, this.rendererMediaType)) {
                this.inMediaRule = true;
                ruleset.addAll(parseRuleset(cSSTextScanner));
                this.inMediaRule = false;
            } else {
                parseRuleset(cSSTextScanner);
            }
            if (!cSSTextScanner.consume('}')) {
                throw new SAXException("Invalid @media rule: expected '}' at end of rule set");
            }
        }
        cSSTextScanner.skipWhitespace();
    }

    private SVG.Style parseDeclarations(CSSTextScanner cSSTextScanner) throws SAXException {
        SVG.Style style = new SVG.Style();
        do {
            String strNextIdentifier = cSSTextScanner.nextIdentifier();
            cSSTextScanner.skipWhitespace();
            if (!cSSTextScanner.consume(':')) {
                break;
            }
            cSSTextScanner.skipWhitespace();
            String strNextPropertyValue = cSSTextScanner.nextPropertyValue();
            if (strNextPropertyValue == null) {
                break;
            }
            cSSTextScanner.skipWhitespace();
            if (cSSTextScanner.consume('!')) {
                cSSTextScanner.skipWhitespace();
                if (!cSSTextScanner.consume("important")) {
                    throw new SAXException("Malformed rule set in <style> element: found unexpected '!'");
                }
                cSSTextScanner.skipWhitespace();
            }
            cSSTextScanner.consume(';');
            SVGParser.processStyleProperty(style, strNextIdentifier, strNextPropertyValue);
            cSSTextScanner.skipWhitespace();
            if (cSSTextScanner.consume('}')) {
                return style;
            }
        } while (!cSSTextScanner.empty());
        throw new SAXException("Malformed rule set in <style> element");
    }

    private static List<MediaType> parseMediaList(CSSTextScanner cSSTextScanner) throws SAXException {
        ArrayList arrayList = new ArrayList();
        while (!cSSTextScanner.empty()) {
            try {
                arrayList.add(MediaType.valueOf(cSSTextScanner.nextToken(',')));
                if (!cSSTextScanner.skipCommaWhitespace()) {
                    break;
                }
            } catch (IllegalArgumentException unused) {
                throw new SAXException("Invalid @media type list");
            }
        }
        return arrayList;
    }

    private boolean parseRule(Ruleset ruleset, CSSTextScanner cSSTextScanner) throws SAXException {
        List<Selector> selectorGroup = parseSelectorGroup(cSSTextScanner);
        if (selectorGroup == null || selectorGroup.isEmpty()) {
            return false;
        }
        if (!cSSTextScanner.consume('{')) {
            throw new SAXException("Malformed rule block in <style> element: missing '{'");
        }
        cSSTextScanner.skipWhitespace();
        SVG.Style declarations = parseDeclarations(cSSTextScanner);
        cSSTextScanner.skipWhitespace();
        Iterator<Selector> it = selectorGroup.iterator();
        while (it.hasNext()) {
            ruleset.add(new Rule(it.next(), declarations));
        }
        return true;
    }

    private Ruleset parseRuleset(CSSTextScanner cSSTextScanner) throws SAXException {
        Ruleset ruleset = new Ruleset();
        while (!cSSTextScanner.empty()) {
            if (!cSSTextScanner.consume("<!--") && !cSSTextScanner.consume("-->")) {
                if (!cSSTextScanner.consume('@')) {
                    if (!parseRule(ruleset, cSSTextScanner)) {
                        break;
                    }
                } else {
                    parseAtRule(ruleset, cSSTextScanner);
                }
            }
        }
        return ruleset;
    }

    private List<Selector> parseSelectorGroup(CSSTextScanner cSSTextScanner) {
        if (cSSTextScanner.empty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        Selector selector = new Selector();
        while (!cSSTextScanner.empty() && cSSTextScanner.nextSimpleSelector(selector)) {
            if (cSSTextScanner.skipCommaWhitespace()) {
                arrayList.add(selector);
                selector = new Selector();
            }
        }
        if (!selector.isEmpty()) {
            arrayList.add(selector);
        }
        return arrayList;
    }

    private static boolean ruleMatch(Selector selector, int i5, List<SVG.SvgContainer> list, int i6, SVG.SvgElementBase svgElementBase) {
        SimpleSelector simpleSelector = selector.get(i5);
        if (!selectorMatch(simpleSelector, list, i6, svgElementBase)) {
            return false;
        }
        Combinator combinator = simpleSelector.combinator;
        if (combinator == Combinator.DESCENDANT) {
            if (i5 == 0) {
                return true;
            }
            while (i6 >= 0) {
                if (ruleMatchOnAncestors(selector, i5 - 1, list, i6)) {
                    return true;
                }
                i6--;
            }
            return false;
        }
        if (combinator == Combinator.CHILD) {
            return ruleMatchOnAncestors(selector, i5 - 1, list, i6);
        }
        int childPosition = getChildPosition(list, i6, svgElementBase);
        if (childPosition <= 0) {
            return false;
        }
        return ruleMatch(selector, i5 - 1, list, i6, (SVG.SvgElementBase) svgElementBase.parent.getChildren().get(childPosition - 1));
    }

    public static boolean ruleMatch(Selector selector, SVG.SvgElementBase svgElementBase) {
        ArrayList arrayList = new ArrayList();
        for (Object obj = svgElementBase.parent; obj != null; obj = ((SVG.SvgObject) obj).parent) {
            arrayList.add(0, obj);
        }
        int size = arrayList.size() - 1;
        return selector.size() == 1 ? selectorMatch(selector.get(0), arrayList, size, svgElementBase) : ruleMatch(selector, selector.size() - 1, arrayList, size, svgElementBase);
    }

    private static boolean ruleMatchOnAncestors(Selector selector, int i5, List<SVG.SvgContainer> list, int i6) {
        SimpleSelector simpleSelector = selector.get(i5);
        SVG.SvgElementBase svgElementBase = (SVG.SvgElementBase) list.get(i6);
        if (!selectorMatch(simpleSelector, list, i6, svgElementBase)) {
            return false;
        }
        Combinator combinator = simpleSelector.combinator;
        if (combinator == Combinator.DESCENDANT) {
            if (i5 == 0) {
                return true;
            }
            while (i6 > 0) {
                i6--;
                if (ruleMatchOnAncestors(selector, i5 - 1, list, i6)) {
                    return true;
                }
            }
            return false;
        }
        if (combinator == Combinator.CHILD) {
            return ruleMatchOnAncestors(selector, i5 - 1, list, i6 - 1);
        }
        int childPosition = getChildPosition(list, i6, svgElementBase);
        if (childPosition <= 0) {
            return false;
        }
        return ruleMatch(selector, i5 - 1, list, i6, (SVG.SvgElementBase) svgElementBase.parent.getChildren().get(childPosition - 1));
    }

    private static boolean selectorMatch(SimpleSelector simpleSelector, List<SVG.SvgContainer> list, int i5, SVG.SvgElementBase svgElementBase) {
        List<String> list2;
        String str = simpleSelector.tag;
        if (str != null) {
            if (str.equalsIgnoreCase("G")) {
                if (!(svgElementBase instanceof SVG.Group)) {
                    return false;
                }
            } else if (!simpleSelector.tag.equals(svgElementBase.getClass().getSimpleName().toLowerCase(Locale.US))) {
                return false;
            }
        }
        List<Attrib> list3 = simpleSelector.attribs;
        if (list3 != null) {
            for (Attrib attrib : list3) {
                String str2 = attrib.name;
                if (str2 == ID) {
                    if (!attrib.value.equals(svgElementBase.id)) {
                        return false;
                    }
                } else if (str2 != CLASS || (list2 = svgElementBase.classNames) == null || !list2.contains(attrib.value)) {
                    return false;
                }
            }
        }
        List<String> list4 = simpleSelector.pseudos;
        if (list4 == null) {
            return true;
        }
        Iterator<String> it = list4.iterator();
        while (it.hasNext()) {
            if (!it.next().equals("first-child") || getChildPosition(list, i5, svgElementBase) != 0) {
                return false;
            }
        }
        return true;
    }

    private void skipAtRule(CSSTextScanner cSSTextScanner) {
        int i5 = 0;
        while (!cSSTextScanner.empty()) {
            int iIntValue = cSSTextScanner.nextChar().intValue();
            if (iIntValue == 59 && i5 == 0) {
                return;
            }
            if (iIntValue == 123) {
                i5++;
            } else if (iIntValue == 125 && i5 > 0 && i5 - 1 == 0) {
                return;
            }
        }
    }

    private static void warn(String str, Object... objArr) {
        System.out.println(String.format(str, objArr));
    }

    public Ruleset parse(String str) {
        CSSTextScanner cSSTextScanner = new CSSTextScanner(str);
        cSSTextScanner.skipWhitespace();
        return parseRuleset(cSSTextScanner);
    }

    public static List<String> parseClassAttribute(String str) throws SAXException {
        CSSTextScanner cSSTextScanner = new CSSTextScanner(str);
        ArrayList arrayList = null;
        while (!cSSTextScanner.empty()) {
            String strNextIdentifier = cSSTextScanner.nextIdentifier();
            if (strNextIdentifier == null) {
                throw new SAXException(b.k("Invalid value for \"class\" attribute: ", str));
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strNextIdentifier);
            cSSTextScanner.skipWhitespace();
        }
        return arrayList;
    }
}

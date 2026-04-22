package org.jdom.output;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Format implements Cloneable {
    private static final String CVS_ID = "@(#) $RCSfile: Format.java,v $ $Revision: 1.13 $ $Date: 2007/11/10 05:29:01 $ $Name: jdom_1_1 $";
    private static final String STANDARD_ENCODING = "UTF-8";
    private static final String STANDARD_INDENT = "  ";
    private static final String STANDARD_LINE_SEPARATOR = "\r\n";
    static /* synthetic */ Class class$java$lang$String;
    String indent = null;
    String lineSeparator = STANDARD_LINE_SEPARATOR;
    String encoding = STANDARD_ENCODING;
    boolean omitDeclaration = false;
    boolean omitEncoding = false;
    boolean expandEmptyElements = false;
    boolean ignoreTrAXEscapingPIs = false;
    TextMode mode = TextMode.PRESERVE;
    EscapeStrategy escapeStrategy = new DefaultEscapeStrategy(STANDARD_ENCODING);

    public class DefaultEscapeStrategy implements EscapeStrategy {
        private int bits;
        Method canEncode;
        Object encoder;

        public DefaultEscapeStrategy(String str) {
            int i5;
            if (Format.STANDARD_ENCODING.equalsIgnoreCase(str) || "UTF-16".equalsIgnoreCase(str)) {
                i5 = 16;
            } else if ("ISO-8859-1".equalsIgnoreCase(str) || "Latin1".equalsIgnoreCase(str)) {
                i5 = 8;
            } else {
                if (!"US-ASCII".equalsIgnoreCase(str) && !"ASCII".equalsIgnoreCase(str)) {
                    this.bits = 0;
                    try {
                        Class<?> cls = Class.forName("java.nio.charset.Charset");
                        Class<?> cls2 = Class.forName("java.nio.charset.CharsetEncoder");
                        Class<?>[] clsArr = new Class[1];
                        Class<?> clsClass$ = Format.class$java$lang$String;
                        if (clsClass$ == null) {
                            clsClass$ = Format.class$("java.lang.String");
                            Format.class$java$lang$String = clsClass$;
                        }
                        clsArr[0] = clsClass$;
                        this.encoder = cls.getMethod("newEncoder", null).invoke(cls.getMethod("forName", clsArr).invoke(null, str), null);
                        this.canEncode = cls2.getMethod("canEncode", Character.TYPE);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                i5 = 7;
            }
            this.bits = i5;
        }

        @Override // org.jdom.output.EscapeStrategy
        public boolean shouldEscape(char c6) {
            Object obj;
            int i5 = this.bits;
            if (i5 == 16) {
                return false;
            }
            if (i5 == 8) {
                return c6 > 255;
            }
            if (i5 == 7) {
                return c6 > 127;
            }
            if (this.canEncode != null && (obj = this.encoder) != null) {
                try {
                    return !((Boolean) r0.invoke(obj, new Character(c6))).booleanValue();
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }

    public static class TextMode {
        private final String name;
        public static final TextMode PRESERVE = new TextMode("PRESERVE");
        public static final TextMode TRIM = new TextMode("TRIM");
        public static final TextMode NORMALIZE = new TextMode("NORMALIZE");
        public static final TextMode TRIM_FULL_WHITE = new TextMode("TRIM_FULL_WHITE");

        private TextMode(String str) {
            this.name = str;
        }

        public String toString() {
            return this.name;
        }
    }

    private Format() {
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e5) {
            throw new NoClassDefFoundError(e5.getMessage());
        }
    }

    public static Format getCompactFormat() {
        Format format = new Format();
        format.setTextMode(TextMode.NORMALIZE);
        return format;
    }

    public static Format getPrettyFormat() {
        Format format = new Format();
        format.setIndent(STANDARD_INDENT);
        format.setTextMode(TextMode.TRIM);
        return format;
    }

    public static Format getRawFormat() {
        return new Format();
    }

    public Object clone() {
        try {
            return (Format) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public String getEncoding() {
        return this.encoding;
    }

    public EscapeStrategy getEscapeStrategy() {
        return this.escapeStrategy;
    }

    public boolean getExpandEmptyElements() {
        return this.expandEmptyElements;
    }

    public boolean getIgnoreTrAXEscapingPIs() {
        return this.ignoreTrAXEscapingPIs;
    }

    public String getIndent() {
        return this.indent;
    }

    public String getLineSeparator() {
        return this.lineSeparator;
    }

    public boolean getOmitDeclaration() {
        return this.omitDeclaration;
    }

    public boolean getOmitEncoding() {
        return this.omitEncoding;
    }

    public TextMode getTextMode() {
        return this.mode;
    }

    public Format setEncoding(String str) {
        this.encoding = str;
        this.escapeStrategy = new DefaultEscapeStrategy(str);
        return this;
    }

    public Format setEscapeStrategy(EscapeStrategy escapeStrategy) {
        this.escapeStrategy = escapeStrategy;
        return this;
    }

    public Format setExpandEmptyElements(boolean z5) {
        this.expandEmptyElements = z5;
        return this;
    }

    public void setIgnoreTrAXEscapingPIs(boolean z5) {
        this.ignoreTrAXEscapingPIs = z5;
    }

    public Format setIndent(String str) {
        this.indent = str;
        return this;
    }

    public Format setLineSeparator(String str) {
        this.lineSeparator = str;
        return this;
    }

    public Format setOmitDeclaration(boolean z5) {
        this.omitDeclaration = z5;
        return this;
    }

    public Format setOmitEncoding(boolean z5) {
        this.omitEncoding = z5;
        return this;
    }

    public Format setTextMode(TextMode textMode) {
        this.mode = textMode;
        return this;
    }
}

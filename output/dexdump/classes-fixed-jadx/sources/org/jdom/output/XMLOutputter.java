package org.jdom.output;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import org.jdom.Attribute;
import org.jdom.CDATA;
import org.jdom.Comment;
import org.jdom.DocType;
import org.jdom.Document;
import org.jdom.Element;
import org.jdom.EntityRef;
import org.jdom.Namespace;
import org.jdom.ProcessingInstruction;
import org.jdom.Text;
import org.jdom.Verifier;
import org.jdom.output.Format;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class XMLOutputter implements Cloneable {
    private static final String CVS_ID = "@(#) $RCSfile: XMLOutputter.java,v $ $Revision: 1.116 $ $Date: 2007/11/10 05:29:01 $ $Name: jdom_1_1 $";
    protected static final Format preserveFormat = Format.getRawFormat();
    protected Format currentFormat;
    private boolean escapeOutput;
    private Format userFormat;

    public class NamespaceStack extends org.jdom.output.NamespaceStack {
        public NamespaceStack() {
        }
    }

    public XMLOutputter() {
        Format rawFormat = Format.getRawFormat();
        this.userFormat = rawFormat;
        this.currentFormat = rawFormat;
        this.escapeOutput = true;
    }

    public XMLOutputter(Format format) {
        Format rawFormat = Format.getRawFormat();
        this.userFormat = rawFormat;
        this.currentFormat = rawFormat;
        this.escapeOutput = true;
        Format format2 = (Format) format.clone();
        this.userFormat = format2;
        this.currentFormat = format2;
    }

    public XMLOutputter(XMLOutputter xMLOutputter) {
        Format rawFormat = Format.getRawFormat();
        this.userFormat = rawFormat;
        this.currentFormat = rawFormat;
        this.escapeOutput = true;
        Format format = (Format) xMLOutputter.userFormat.clone();
        this.userFormat = format;
        this.currentFormat = format;
    }

    private NamespaceStack createNamespaceStack() {
        return new NamespaceStack();
    }

    private boolean endsWithWhite(String str) {
        return str != null && str.length() > 0 && Verifier.isXMLWhitespace(str.charAt(str.length() - 1));
    }

    private void indent(Writer writer, int i5) throws IOException {
        String str = this.currentFormat.indent;
        if (str == null || str.equals(GcodePreprocessorUtils.EMPTY)) {
            return;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            writer.write(this.currentFormat.indent);
        }
    }

    private boolean isAllWhitespace(Object obj) {
        String text;
        if (obj instanceof String) {
            text = (String) obj;
        } else {
            if (!(obj instanceof Text)) {
                boolean z5 = obj instanceof EntityRef;
                return false;
            }
            text = ((Text) obj).getText();
        }
        for (int i5 = 0; i5 < text.length(); i5++) {
            if (!Verifier.isXMLWhitespace(text.charAt(i5))) {
                return false;
            }
        }
        return true;
    }

    private Writer makeWriter(OutputStream outputStream) {
        return makeWriter(outputStream, this.userFormat.encoding);
    }

    private static Writer makeWriter(OutputStream outputStream, String str) {
        if ("UTF-8".equals(str)) {
            str = "UTF8";
        }
        return new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(outputStream), str));
    }

    private void newline(Writer writer) throws IOException {
        Format format = this.currentFormat;
        if (format.indent != null) {
            writer.write(format.lineSeparator);
        }
    }

    private static int nextNonText(List list, int i5) {
        if (i5 < 0) {
            i5 = 0;
        }
        int size = list.size();
        while (i5 < size) {
            Object obj = list.get(i5);
            if (!(obj instanceof Text) && !(obj instanceof EntityRef)) {
                return i5;
            }
            i5++;
        }
        return size;
    }

    private void printAdditionalNamespaces(Writer writer, Element element, NamespaceStack namespaceStack) throws IOException {
        List additionalNamespaces = element.getAdditionalNamespaces();
        if (additionalNamespaces != null) {
            for (int i5 = 0; i5 < additionalNamespaces.size(); i5++) {
                printNamespace(writer, (Namespace) additionalNamespaces.get(i5), namespaceStack);
            }
        }
    }

    private void printContentRange(Writer writer, List list, int i5, int i6, int i7, NamespaceStack namespaceStack) throws IOException {
        int i8 = i5;
        while (i8 < i6) {
            boolean z5 = i8 == i5;
            Object obj = list.get(i8);
            if ((obj instanceof Text) || (obj instanceof EntityRef)) {
                int iSkipLeadingWhite = skipLeadingWhite(list, i8);
                int iNextNonText = nextNonText(list, iSkipLeadingWhite);
                if (iSkipLeadingWhite < iNextNonText) {
                    if (!z5) {
                        newline(writer);
                    }
                    indent(writer, i7);
                    printTextRange(writer, list, iSkipLeadingWhite, iNextNonText);
                }
                i8 = iNextNonText;
            } else {
                if (!z5) {
                    newline(writer);
                }
                indent(writer, i7);
                if (obj instanceof Comment) {
                    printComment(writer, (Comment) obj);
                } else if (obj instanceof Element) {
                    printElement(writer, (Element) obj, i7, namespaceStack);
                } else if (obj instanceof ProcessingInstruction) {
                    printProcessingInstruction(writer, (ProcessingInstruction) obj);
                }
                i8++;
            }
        }
    }

    private void printElementNamespace(Writer writer, Element element, NamespaceStack namespaceStack) throws IOException {
        Namespace namespace = element.getNamespace();
        if (namespace == Namespace.XML_NAMESPACE) {
            return;
        }
        if (namespace == Namespace.NO_NAMESPACE && namespaceStack.getURI(GcodePreprocessorUtils.EMPTY) == null) {
            return;
        }
        printNamespace(writer, namespace, namespaceStack);
    }

    private void printNamespace(Writer writer, Namespace namespace, NamespaceStack namespaceStack) throws IOException {
        String prefix = namespace.getPrefix();
        String uri = namespace.getURI();
        if (uri.equals(namespaceStack.getURI(prefix))) {
            return;
        }
        writer.write(" xmlns");
        if (!prefix.equals(GcodePreprocessorUtils.EMPTY)) {
            writer.write(":");
            writer.write(prefix);
        }
        writer.write("=\"");
        writer.write(escapeAttributeEntities(uri));
        writer.write("\"");
        namespaceStack.push(namespace);
    }

    private void printQualifiedName(Writer writer, Attribute attribute) throws IOException {
        String prefix = attribute.getNamespace().getPrefix();
        if (prefix != null && !prefix.equals(GcodePreprocessorUtils.EMPTY)) {
            writer.write(prefix);
            writer.write(58);
        }
        writer.write(attribute.getName());
    }

    private void printQualifiedName(Writer writer, Element element) throws IOException {
        if (element.getNamespace().getPrefix().length() != 0) {
            writer.write(element.getNamespace().getPrefix());
            writer.write(58);
        }
        writer.write(element.getName());
    }

    private void printString(Writer writer, String str) throws IOException {
        Format.TextMode textMode = this.currentFormat.mode;
        if (textMode == Format.TextMode.NORMALIZE) {
            str = Text.normalizeString(str);
        } else if (textMode == Format.TextMode.TRIM) {
            str = str.trim();
        }
        writer.write(escapeElementEntities(str));
    }

    private void printTextRange(Writer writer, List list, int i5, int i6) throws IOException {
        String string;
        Format.TextMode textMode;
        int iSkipLeadingWhite = skipLeadingWhite(list, i5);
        if (iSkipLeadingWhite < list.size()) {
            int iSkipTrailingWhite = skipTrailingWhite(list, i6);
            String str = null;
            while (iSkipLeadingWhite < iSkipTrailingWhite) {
                Object obj = list.get(iSkipLeadingWhite);
                if (obj instanceof Text) {
                    string = ((Text) obj).getText();
                } else {
                    if (!(obj instanceof EntityRef)) {
                        throw new IllegalStateException("Should see only CDATA, Text, or EntityRef");
                    }
                    StringBuffer stringBuffer = new StringBuffer("&");
                    stringBuffer.append(((EntityRef) obj).getValue());
                    stringBuffer.append(";");
                    string = stringBuffer.toString();
                }
                if (string != null && !GcodePreprocessorUtils.EMPTY.equals(string)) {
                    if (str != null && (((textMode = this.currentFormat.mode) == Format.TextMode.NORMALIZE || textMode == Format.TextMode.TRIM) && (endsWithWhite(str) || startsWithWhite(string)))) {
                        writer.write(" ");
                    }
                    if (obj instanceof CDATA) {
                        printCDATA(writer, (CDATA) obj);
                    } else if (obj instanceof EntityRef) {
                        printEntityRef(writer, (EntityRef) obj);
                    } else {
                        printString(writer, string);
                    }
                    str = string;
                }
                iSkipLeadingWhite++;
            }
        }
    }

    private int skipLeadingWhite(List list, int i5) {
        if (i5 < 0) {
            i5 = 0;
        }
        int size = list.size();
        Format.TextMode textMode = this.currentFormat.mode;
        if (textMode == Format.TextMode.TRIM_FULL_WHITE || textMode == Format.TextMode.NORMALIZE || textMode == Format.TextMode.TRIM) {
            while (i5 < size) {
                if (!isAllWhitespace(list.get(i5))) {
                    return i5;
                }
                i5++;
            }
        }
        return i5;
    }

    private int skipTrailingWhite(List list, int i5) {
        int size = list.size();
        if (i5 > size) {
            i5 = size;
        }
        Format.TextMode textMode = this.currentFormat.mode;
        if (textMode == Format.TextMode.TRIM_FULL_WHITE || textMode == Format.TextMode.NORMALIZE || textMode == Format.TextMode.TRIM) {
            while (i5 >= 0 && isAllWhitespace(list.get(i5 - 1))) {
                i5--;
            }
        }
        return i5;
    }

    private boolean startsWithWhite(String str) {
        return str != null && str.length() > 0 && Verifier.isXMLWhitespace(str.charAt(0));
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e5) {
            throw new RuntimeException(e5.toString());
        }
    }

    public String escapeAttributeEntities(String str) {
        String string;
        EscapeStrategy escapeStrategy = this.currentFormat.escapeStrategy;
        StringBuffer stringBuffer = null;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt == '\t') {
                string = "&#x9;";
            } else if (cCharAt == '\n') {
                string = "&#xA;";
            } else if (cCharAt == '\r') {
                string = "&#xD;";
            } else if (cCharAt == '\"') {
                string = "&quot;";
            } else if (cCharAt == '&') {
                string = "&amp;";
            } else if (cCharAt == '<') {
                string = "&lt;";
            } else if (cCharAt == '>') {
                string = "&gt;";
            } else if (escapeStrategy.shouldEscape(cCharAt)) {
                StringBuffer stringBuffer2 = new StringBuffer("&#x");
                stringBuffer2.append(Integer.toHexString(cCharAt));
                stringBuffer2.append(";");
                string = stringBuffer2.toString();
            } else {
                string = null;
            }
            if (stringBuffer == null) {
                if (string != null) {
                    stringBuffer = new StringBuffer(str.length() + 20);
                    stringBuffer.append(str.substring(0, i5));
                    stringBuffer.append(string);
                }
            } else if (string == null) {
                stringBuffer.append(cCharAt);
            } else {
                stringBuffer.append(string);
            }
        }
        return stringBuffer == null ? str : stringBuffer.toString();
    }

    public String escapeElementEntities(String str) {
        String string;
        if (!this.escapeOutput) {
            return str;
        }
        EscapeStrategy escapeStrategy = this.currentFormat.escapeStrategy;
        StringBuffer stringBuffer = null;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt == '\n') {
                string = this.currentFormat.lineSeparator;
            } else if (cCharAt == '\r') {
                string = "&#xD;";
            } else if (cCharAt == '&') {
                string = "&amp;";
            } else if (cCharAt == '<') {
                string = "&lt;";
            } else if (cCharAt == '>') {
                string = "&gt;";
            } else if (escapeStrategy.shouldEscape(cCharAt)) {
                StringBuffer stringBuffer2 = new StringBuffer("&#x");
                stringBuffer2.append(Integer.toHexString(cCharAt));
                stringBuffer2.append(";");
                string = stringBuffer2.toString();
            } else {
                string = null;
            }
            if (stringBuffer == null) {
                if (string != null) {
                    stringBuffer = new StringBuffer(str.length() + 20);
                    stringBuffer.append(str.substring(0, i5));
                    stringBuffer.append(string);
                }
            } else if (string == null) {
                stringBuffer.append(cCharAt);
            } else {
                stringBuffer.append(string);
            }
        }
        return stringBuffer == null ? str : stringBuffer.toString();
    }

    public Format getFormat() {
        return (Format) this.userFormat.clone();
    }

    public void output(List list, OutputStream outputStream) throws IOException {
        output(list, makeWriter(outputStream));
    }

    public void output(List list, Writer writer) throws IOException {
        printContentRange(writer, list, 0, list.size(), 0, createNamespaceStack());
        writer.flush();
    }

    public void output(CDATA cdata, OutputStream outputStream) throws IOException {
        output(cdata, makeWriter(outputStream));
    }

    public void output(CDATA cdata, Writer writer) throws IOException {
        printCDATA(writer, cdata);
        writer.flush();
    }

    public void output(Comment comment, OutputStream outputStream) throws IOException {
        output(comment, makeWriter(outputStream));
    }

    public void output(Comment comment, Writer writer) throws IOException {
        printComment(writer, comment);
        writer.flush();
    }

    public void output(DocType docType, OutputStream outputStream) throws IOException {
        output(docType, makeWriter(outputStream));
    }

    public void output(DocType docType, Writer writer) throws IOException {
        printDocType(writer, docType);
        writer.flush();
    }

    public void output(Document document, OutputStream outputStream) throws IOException {
        output(document, makeWriter(outputStream));
    }

    public void output(Document document, Writer writer) throws IOException {
        printDeclaration(writer, document, this.userFormat.encoding);
        List content = document.getContent();
        int size = content.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = content.get(i5);
            if (obj instanceof Element) {
                printElement(writer, document.getRootElement(), 0, createNamespaceStack());
            } else if (obj instanceof Comment) {
                printComment(writer, (Comment) obj);
            } else if (obj instanceof ProcessingInstruction) {
                printProcessingInstruction(writer, (ProcessingInstruction) obj);
            } else if (obj instanceof DocType) {
                printDocType(writer, document.getDocType());
                writer.write(this.currentFormat.lineSeparator);
            }
            newline(writer);
            indent(writer, 0);
        }
        writer.write(this.currentFormat.lineSeparator);
        writer.flush();
    }

    public void output(Element element, OutputStream outputStream) throws IOException {
        output(element, makeWriter(outputStream));
    }

    public void output(Element element, Writer writer) throws IOException {
        printElement(writer, element, 0, createNamespaceStack());
        writer.flush();
    }

    public void output(EntityRef entityRef, OutputStream outputStream) throws IOException {
        output(entityRef, makeWriter(outputStream));
    }

    public void output(EntityRef entityRef, Writer writer) throws IOException {
        printEntityRef(writer, entityRef);
        writer.flush();
    }

    public void output(ProcessingInstruction processingInstruction, OutputStream outputStream) throws IOException {
        output(processingInstruction, makeWriter(outputStream));
    }

    public void output(ProcessingInstruction processingInstruction, Writer writer) throws IOException {
        Format format = this.currentFormat;
        boolean z5 = format.ignoreTrAXEscapingPIs;
        format.setIgnoreTrAXEscapingPIs(true);
        printProcessingInstruction(writer, processingInstruction);
        this.currentFormat.setIgnoreTrAXEscapingPIs(z5);
        writer.flush();
    }

    public void output(Text text, OutputStream outputStream) throws IOException {
        output(text, makeWriter(outputStream));
    }

    public void output(Text text, Writer writer) throws IOException {
        printText(writer, text);
        writer.flush();
    }

    public void outputElementContent(Element element, OutputStream outputStream) throws IOException {
        outputElementContent(element, makeWriter(outputStream));
    }

    public void outputElementContent(Element element, Writer writer) throws IOException {
        List content = element.getContent();
        printContentRange(writer, content, 0, content.size(), 0, createNamespaceStack());
        writer.flush();
    }

    public String outputString(List list) {
        StringWriter stringWriter = new StringWriter();
        try {
            output(list, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public String outputString(CDATA cdata) {
        StringWriter stringWriter = new StringWriter();
        try {
            output(cdata, (Writer) stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public String outputString(Comment comment) {
        StringWriter stringWriter = new StringWriter();
        try {
            output(comment, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public String outputString(DocType docType) {
        StringWriter stringWriter = new StringWriter();
        try {
            output(docType, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public String outputString(Document document) {
        StringWriter stringWriter = new StringWriter();
        try {
            output(document, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public String outputString(Element element) {
        StringWriter stringWriter = new StringWriter();
        try {
            output(element, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public String outputString(EntityRef entityRef) {
        StringWriter stringWriter = new StringWriter();
        try {
            output(entityRef, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public String outputString(ProcessingInstruction processingInstruction) {
        StringWriter stringWriter = new StringWriter();
        try {
            output(processingInstruction, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public String outputString(Text text) {
        StringWriter stringWriter = new StringWriter();
        try {
            output(text, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public void printAttributes(Writer writer, List list, Element element, NamespaceStack namespaceStack) throws IOException {
        for (int i5 = 0; i5 < list.size(); i5++) {
            Attribute attribute = (Attribute) list.get(i5);
            Namespace namespace = attribute.getNamespace();
            if (namespace != Namespace.NO_NAMESPACE && namespace != Namespace.XML_NAMESPACE) {
                printNamespace(writer, namespace, namespaceStack);
            }
            writer.write(" ");
            printQualifiedName(writer, attribute);
            writer.write("=");
            writer.write("\"");
            writer.write(escapeAttributeEntities(attribute.getValue()));
            writer.write("\"");
        }
    }

    public void printCDATA(Writer writer, CDATA cdata) throws IOException {
        String text;
        Format.TextMode textMode = this.currentFormat.mode;
        if (textMode == Format.TextMode.NORMALIZE) {
            text = cdata.getTextNormalize();
        } else {
            Format.TextMode textMode2 = Format.TextMode.TRIM;
            text = cdata.getText();
            if (textMode == textMode2) {
                text = text.trim();
            }
        }
        writer.write("<![CDATA[");
        writer.write(text);
        writer.write("]]>");
    }

    public void printComment(Writer writer, Comment comment) throws IOException {
        writer.write("<!--");
        writer.write(comment.getText());
        writer.write("-->");
    }

    public void printDeclaration(Writer writer, Document document, String str) throws IOException {
        if (this.userFormat.omitDeclaration) {
            return;
        }
        writer.write("<?xml version=\"1.0\"");
        if (!this.userFormat.omitEncoding) {
            StringBuffer stringBuffer = new StringBuffer(" encoding=\"");
            stringBuffer.append(str);
            stringBuffer.append("\"");
            writer.write(stringBuffer.toString());
        }
        writer.write("?>");
        writer.write(this.currentFormat.lineSeparator);
    }

    public void printDocType(Writer writer, DocType docType) throws IOException {
        boolean z5;
        String publicID = docType.getPublicID();
        String systemID = docType.getSystemID();
        String internalSubset = docType.getInternalSubset();
        writer.write("<!DOCTYPE ");
        writer.write(docType.getElementName());
        if (publicID != null) {
            writer.write(" PUBLIC \"");
            writer.write(publicID);
            writer.write("\"");
            z5 = true;
        } else {
            z5 = false;
        }
        if (systemID != null) {
            if (!z5) {
                writer.write(" SYSTEM");
            }
            writer.write(" \"");
            writer.write(systemID);
            writer.write("\"");
        }
        if (internalSubset != null && !internalSubset.equals(GcodePreprocessorUtils.EMPTY)) {
            writer.write(" [");
            writer.write(this.currentFormat.lineSeparator);
            writer.write(docType.getInternalSubset());
            writer.write("]");
        }
        writer.write(">");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091 A[LOOP:0: B:28:0x008b->B:30:0x0091, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void printElement(Writer writer, Element element, int i5, NamespaceStack namespaceStack) throws IOException {
        Format format;
        int size;
        int iSkipLeadingWhite;
        int size2;
        String str;
        List attributes = element.getAttributes();
        List content = element.getContent();
        String attributeValue = attributes != null ? element.getAttributeValue("space", Namespace.XML_NAMESPACE) : null;
        Format format2 = this.currentFormat;
        if (!"default".equals(attributeValue)) {
            if ("preserve".equals(attributeValue)) {
                format = preserveFormat;
            }
            writer.write("<");
            printQualifiedName(writer, element);
            size = namespaceStack.size();
            printElementNamespace(writer, element, namespaceStack);
            printAdditionalNamespaces(writer, element, namespaceStack);
            if (attributes != null) {
                printAttributes(writer, attributes, element, namespaceStack);
            }
            iSkipLeadingWhite = skipLeadingWhite(content, 0);
            size2 = content.size();
            if (iSkipLeadingWhite >= size2) {
                writer.write(">");
                if (nextNonText(content, iSkipLeadingWhite) < size2) {
                    newline(writer);
                    printContentRange(writer, content, iSkipLeadingWhite, size2, i5 + 1, namespaceStack);
                    newline(writer);
                    indent(writer, i5);
                } else {
                    printTextRange(writer, content, iSkipLeadingWhite, size2);
                }
                str = "</";
            } else {
                if (!this.currentFormat.expandEmptyElements) {
                    writer.write(" />");
                    while (namespaceStack.size() > size) {
                        namespaceStack.pop();
                    }
                    this.currentFormat = format2;
                }
                str = "></";
            }
            writer.write(str);
            printQualifiedName(writer, element);
            writer.write(">");
            while (namespaceStack.size() > size) {
            }
            this.currentFormat = format2;
        }
        format = this.userFormat;
        this.currentFormat = format;
        writer.write("<");
        printQualifiedName(writer, element);
        size = namespaceStack.size();
        printElementNamespace(writer, element, namespaceStack);
        printAdditionalNamespaces(writer, element, namespaceStack);
        if (attributes != null) {
        }
        iSkipLeadingWhite = skipLeadingWhite(content, 0);
        size2 = content.size();
        if (iSkipLeadingWhite >= size2) {
        }
        writer.write(str);
        printQualifiedName(writer, element);
        writer.write(">");
        while (namespaceStack.size() > size) {
        }
        this.currentFormat = format2;
    }

    public void printEntityRef(Writer writer, EntityRef entityRef) throws IOException {
        writer.write("&");
        writer.write(entityRef.getName());
        writer.write(";");
    }

    public void printProcessingInstruction(Writer writer, ProcessingInstruction processingInstruction) throws IOException {
        String target = processingInstruction.getTarget();
        boolean z5 = false;
        if (!this.currentFormat.ignoreTrAXEscapingPIs) {
            if (target.equals("javax.xml.transform.disable-output-escaping")) {
                this.escapeOutput = false;
            } else if (target.equals("javax.xml.transform.enable-output-escaping")) {
                this.escapeOutput = true;
            }
            z5 = true;
        }
        if (z5) {
            return;
        }
        String data = processingInstruction.getData();
        boolean zEquals = GcodePreprocessorUtils.EMPTY.equals(data);
        writer.write("<?");
        writer.write(target);
        if (!zEquals) {
            writer.write(" ");
            writer.write(data);
        }
        writer.write("?>");
    }

    public void printText(Writer writer, Text text) throws IOException {
        String text2;
        Format.TextMode textMode = this.currentFormat.mode;
        if (textMode == Format.TextMode.NORMALIZE) {
            text2 = text.getTextNormalize();
        } else {
            Format.TextMode textMode2 = Format.TextMode.TRIM;
            text2 = text.getText();
            if (textMode == textMode2) {
                text2 = text2.trim();
            }
        }
        writer.write(escapeElementEntities(text2));
    }

    public void setFormat(Format format) {
        Format format2 = (Format) format.clone();
        this.userFormat = format2;
        this.currentFormat = format2;
    }

    public String toString() {
        String string;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i5 = 0; i5 < this.userFormat.lineSeparator.length(); i5++) {
            char cCharAt = this.userFormat.lineSeparator.charAt(i5);
            if (cCharAt == '\t') {
                string = "\\t";
            } else if (cCharAt == '\n') {
                string = "\\n";
            } else if (cCharAt != '\r') {
                StringBuffer stringBuffer2 = new StringBuffer("[");
                stringBuffer2.append((int) cCharAt);
                stringBuffer2.append("]");
                string = stringBuffer2.toString();
            } else {
                string = "\\r";
            }
            stringBuffer.append(string);
        }
        StringBuffer stringBuffer3 = new StringBuffer("XMLOutputter[omitDeclaration = ");
        stringBuffer3.append(this.userFormat.omitDeclaration);
        stringBuffer3.append(", encoding = ");
        stringBuffer3.append(this.userFormat.encoding);
        stringBuffer3.append(", omitEncoding = ");
        stringBuffer3.append(this.userFormat.omitEncoding);
        stringBuffer3.append(", indent = '");
        stringBuffer3.append(this.userFormat.indent);
        stringBuffer3.append("', expandEmptyElements = ");
        stringBuffer3.append(this.userFormat.expandEmptyElements);
        stringBuffer3.append(", lineSeparator = '");
        stringBuffer3.append(stringBuffer.toString());
        stringBuffer3.append("', textMode = ");
        stringBuffer3.append(this.userFormat.mode);
        stringBuffer3.append("]");
        return stringBuffer3.toString();
    }
}

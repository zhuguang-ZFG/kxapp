package org.jdom;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class IllegalAddException extends IllegalArgumentException {
    private static final String CVS_ID = "@(#) $RCSfile: IllegalAddException.java,v $ $Revision: 1.26 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";

    public IllegalAddException(String str) {
        super(str);
    }

    public IllegalAddException(Comment comment, String str) {
        StringBuffer stringBuffer = new StringBuffer("The comment \"");
        stringBuffer.append(comment.getText());
        stringBuffer.append("\" could not be added to the top level of the document: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(DocType docType, String str) {
        StringBuffer stringBuffer = new StringBuffer("The DOCTYPE ");
        stringBuffer.append(docType.toString());
        stringBuffer.append(" could not be added to the document: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(Element element, String str) {
        StringBuffer stringBuffer = new StringBuffer("The element \"");
        stringBuffer.append(element.getQualifiedName());
        stringBuffer.append("\" could not be added as the root of the document: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(Element element, Attribute attribute, String str) {
        StringBuffer stringBuffer = new StringBuffer("The attribute \"");
        stringBuffer.append(attribute.getQualifiedName());
        stringBuffer.append("\" could not be added to the element \"");
        stringBuffer.append(element.getQualifiedName());
        stringBuffer.append("\": ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(Element element, CDATA cdata, String str) {
        StringBuffer stringBuffer = new StringBuffer("The CDATA \"");
        stringBuffer.append(cdata.getText());
        stringBuffer.append("\" could not be added as content to \"");
        stringBuffer.append(element.getQualifiedName());
        stringBuffer.append("\": ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(Element element, Comment comment, String str) {
        StringBuffer stringBuffer = new StringBuffer("The comment \"");
        stringBuffer.append(comment.getText());
        stringBuffer.append("\" could not be added as content to \"");
        stringBuffer.append(element.getQualifiedName());
        stringBuffer.append("\": ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(Element element, Element element2, String str) {
        StringBuffer stringBuffer = new StringBuffer("The element \"");
        stringBuffer.append(element2.getQualifiedName());
        stringBuffer.append("\" could not be added as a child of \"");
        stringBuffer.append(element.getQualifiedName());
        stringBuffer.append("\": ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(Element element, EntityRef entityRef, String str) {
        StringBuffer stringBuffer = new StringBuffer("The entity reference\"");
        stringBuffer.append(entityRef.getName());
        stringBuffer.append("\" could not be added as content to \"");
        stringBuffer.append(element.getQualifiedName());
        stringBuffer.append("\": ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(Element element, Namespace namespace, String str) {
        StringBuffer stringBuffer = new StringBuffer("The namespace xmlns");
        String string = "=";
        if (namespace.getPrefix() != null && !namespace.getPrefix().equals(GcodePreprocessorUtils.EMPTY)) {
            StringBuffer stringBuffer2 = new StringBuffer(":");
            stringBuffer2.append(namespace.getPrefix());
            stringBuffer2.append("=");
            string = stringBuffer2.toString();
        }
        stringBuffer.append(string);
        stringBuffer.append("\"");
        stringBuffer.append(namespace.getURI());
        stringBuffer.append("\" could not be added as a namespace to \"");
        stringBuffer.append(element.getQualifiedName());
        stringBuffer.append("\": ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(Element element, ProcessingInstruction processingInstruction, String str) {
        StringBuffer stringBuffer = new StringBuffer("The PI \"");
        stringBuffer.append(processingInstruction.getTarget());
        stringBuffer.append("\" could not be added as content to \"");
        stringBuffer.append(element.getQualifiedName());
        stringBuffer.append("\": ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(Element element, Text text, String str) {
        StringBuffer stringBuffer = new StringBuffer("The Text \"");
        stringBuffer.append(text.getText());
        stringBuffer.append("\" could not be added as content to \"");
        stringBuffer.append(element.getQualifiedName());
        stringBuffer.append("\": ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(ProcessingInstruction processingInstruction, String str) {
        StringBuffer stringBuffer = new StringBuffer("The PI \"");
        stringBuffer.append(processingInstruction.getTarget());
        stringBuffer.append("\" could not be added to the top level of the document: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }
}

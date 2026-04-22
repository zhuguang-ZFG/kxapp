package org.jdom;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Text extends Content {
    private static final String CVS_ID = "@(#) $RCSfile: Text.java,v $ $Revision: 1.25 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";
    static final String EMPTY_STRING = "";
    protected String value;

    public Text() {
    }

    public Text(String str) {
        setText(str);
    }

    public static String normalizeString(String str) {
        if (str == null) {
            return "";
        }
        char[] charArray = str.toCharArray();
        char[] cArr = new char[charArray.length];
        boolean z5 = true;
        int i5 = 0;
        for (int i6 = 0; i6 < charArray.length; i6++) {
            if (" \t\n\r".indexOf(charArray[i6]) == -1) {
                cArr[i5] = charArray[i6];
                i5++;
                z5 = false;
            } else if (!z5) {
                cArr[i5] = ' ';
                i5++;
                z5 = true;
            }
        }
        if (z5 && i5 > 0) {
            i5--;
        }
        return new String(cArr, 0, i5);
    }

    public void append(String str) {
        if (str == null) {
            return;
        }
        String strCheckCharacterData = Verifier.checkCharacterData(str);
        if (strCheckCharacterData != null) {
            throw new IllegalDataException(str, "character content", strCheckCharacterData);
        }
        if (str != "") {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.value);
            stringBuffer.append(str);
            str = stringBuffer.toString();
        }
        this.value = str;
    }

    public void append(Text text) {
        if (text == null) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.value);
        stringBuffer.append(text.getText());
        this.value = stringBuffer.toString();
    }

    @Override // org.jdom.Content, org.jdom.Parent
    public Object clone() {
        Text text = (Text) super.clone();
        text.value = this.value;
        return text;
    }

    public String getText() {
        return this.value;
    }

    public String getTextNormalize() {
        return normalizeString(getText());
    }

    public String getTextTrim() {
        return getText().trim();
    }

    @Override // org.jdom.Content
    public String getValue() {
        return this.value;
    }

    public Text setText(String str) {
        if (str == null) {
            this.value = "";
            return this;
        }
        String strCheckCharacterData = Verifier.checkCharacterData(str);
        if (strCheckCharacterData != null) {
            throw new IllegalDataException(str, "character content", strCheckCharacterData);
        }
        this.value = str;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(64);
        stringBuffer.append("[Text: ");
        stringBuffer.append(getText());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}

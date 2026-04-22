package org.jdom;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jdom.output.XMLOutputter;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ProcessingInstruction extends Content {
    private static final String CVS_ID = "@(#) $RCSfile: ProcessingInstruction.java,v $ $Revision: 1.47 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";
    protected Map mapData;
    protected String rawData;
    protected String target;

    public ProcessingInstruction() {
    }

    public ProcessingInstruction(String str, String str2) {
        setTarget(str);
        setData(str2);
    }

    public ProcessingInstruction(String str, Map map) {
        setTarget(str);
        setData(map);
    }

    private static int[] extractQuotedString(String str) {
        boolean z5 = false;
        char c6 = '\"';
        int i5 = 0;
        for (int i6 = 0; i6 < str.length(); i6++) {
            char cCharAt = str.charAt(i6);
            if (cCharAt == '\"' || cCharAt == '\'') {
                if (!z5) {
                    i5 = i6 + 1;
                    c6 = cCharAt;
                    z5 = true;
                } else if (c6 == cCharAt) {
                    return new int[]{i5, i6};
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        r10 = r10.substring(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        if (r2.length() <= 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (r1 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        r0.put(r2, r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Map parseData(String str) {
        String strSubstring;
        HashMap map = new HashMap();
        String strTrim = str.trim();
        while (true) {
            String strTrim2 = strTrim.trim();
            String strTrim3 = GcodePreprocessorUtils.EMPTY;
            if (!strTrim2.equals(GcodePreprocessorUtils.EMPTY)) {
                char cCharAt = strTrim.charAt(0);
                int i5 = 1;
                int i6 = 0;
                while (true) {
                    if (i5 >= strTrim.length()) {
                        strSubstring = GcodePreprocessorUtils.EMPTY;
                        break;
                    }
                    char cCharAt2 = strTrim.charAt(i5);
                    if (cCharAt2 == '=') {
                        strTrim3 = strTrim.substring(i6, i5).trim();
                        int[] iArrExtractQuotedString = extractQuotedString(strTrim.substring(i5 + 1));
                        if (iArrExtractQuotedString == null) {
                            return new HashMap();
                        }
                        strSubstring = strTrim.substring(iArrExtractQuotedString[0] + i5 + 1, iArrExtractQuotedString[1] + i5 + 1);
                        i5 += iArrExtractQuotedString[1] + 1;
                    } else {
                        if (Character.isWhitespace(cCharAt) && !Character.isWhitespace(cCharAt2)) {
                            i6 = i5;
                        }
                        i5++;
                        cCharAt = cCharAt2;
                    }
                }
            } else {
                return map;
            }
        }
    }

    private String toString(Map map) {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : map.keySet()) {
            String str2 = (String) map.get(str);
            stringBuffer.append(str);
            stringBuffer.append("=\"");
            stringBuffer.append(str2);
            stringBuffer.append("\" ");
        }
        if (stringBuffer.length() > 0) {
            stringBuffer.setLength(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }

    @Override // org.jdom.Content, org.jdom.Parent
    public Object clone() {
        ProcessingInstruction processingInstruction = (ProcessingInstruction) super.clone();
        if (this.mapData != null) {
            processingInstruction.mapData = parseData(this.rawData);
        }
        return processingInstruction;
    }

    public String getData() {
        return this.rawData;
    }

    public List getPseudoAttributeNames() {
        Set setEntrySet = this.mapData.entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            String string = it.next().toString();
            arrayList.add(string.substring(0, string.indexOf("=")));
        }
        return arrayList;
    }

    public String getPseudoAttributeValue(String str) {
        return (String) this.mapData.get(str);
    }

    public String getTarget() {
        return this.target;
    }

    @Override // org.jdom.Content
    public String getValue() {
        return this.rawData;
    }

    public boolean removePseudoAttribute(String str) {
        if (this.mapData.remove(str) == null) {
            return false;
        }
        this.rawData = toString(this.mapData);
        return true;
    }

    public ProcessingInstruction setData(String str) {
        String strCheckProcessingInstructionData = Verifier.checkProcessingInstructionData(str);
        if (strCheckProcessingInstructionData != null) {
            throw new IllegalDataException(str, strCheckProcessingInstructionData);
        }
        this.rawData = str;
        this.mapData = parseData(str);
        return this;
    }

    public ProcessingInstruction setData(Map map) {
        String string = toString(map);
        String strCheckProcessingInstructionData = Verifier.checkProcessingInstructionData(string);
        if (strCheckProcessingInstructionData != null) {
            throw new IllegalDataException(string, strCheckProcessingInstructionData);
        }
        this.rawData = string;
        this.mapData = map;
        return this;
    }

    public ProcessingInstruction setPseudoAttribute(String str, String str2) {
        String strCheckProcessingInstructionData = Verifier.checkProcessingInstructionData(str);
        if (strCheckProcessingInstructionData != null) {
            throw new IllegalDataException(str, strCheckProcessingInstructionData);
        }
        String strCheckProcessingInstructionData2 = Verifier.checkProcessingInstructionData(str2);
        if (strCheckProcessingInstructionData2 != null) {
            throw new IllegalDataException(str2, strCheckProcessingInstructionData2);
        }
        this.mapData.put(str, str2);
        this.rawData = toString(this.mapData);
        return this;
    }

    public ProcessingInstruction setTarget(String str) {
        String strCheckProcessingInstructionTarget = Verifier.checkProcessingInstructionTarget(str);
        if (strCheckProcessingInstructionTarget != null) {
            throw new IllegalTargetException(str, strCheckProcessingInstructionTarget);
        }
        this.target = str;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[ProcessingInstruction: ");
        stringBuffer.append(new XMLOutputter().outputString(this));
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}

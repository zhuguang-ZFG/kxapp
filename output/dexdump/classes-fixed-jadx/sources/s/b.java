package s;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<a> f4782a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<androidx.constraintlayout.widget.b> f4783b = new SparseArray<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<C0067b> f4785b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4786c;

        public a(Context context, XmlResourceParser xmlResourceParser) {
            this.f4786c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), c.a.Z);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == 0) {
                    this.f4784a = typedArrayObtainStyledAttributes.getResourceId(index, this.f4784a);
                } else if (index == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f4786c);
                    this.f4786c = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    if ("layout".equals(resourceTypeName)) {
                        new androidx.constraintlayout.widget.b().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: s.b$b, reason: collision with other inner class name */
    public static class C0067b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f4787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f4788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f4789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f4790d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4791e;

        public C0067b(Context context, XmlResourceParser xmlResourceParser) {
            this.f4787a = Float.NaN;
            this.f4788b = Float.NaN;
            this.f4789c = Float.NaN;
            this.f4790d = Float.NaN;
            this.f4791e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), c.a.f1928b0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == 0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f4791e);
                    this.f4791e = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    if ("layout".equals(resourceTypeName)) {
                        new androidx.constraintlayout.widget.b().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                    }
                } else if (index == 1) {
                    this.f4790d = typedArrayObtainStyledAttributes.getDimension(index, this.f4790d);
                } else if (index == 2) {
                    this.f4788b = typedArrayObtainStyledAttributes.getDimension(index, this.f4788b);
                } else if (index == 3) {
                    this.f4789c = typedArrayObtainStyledAttributes.getDimension(index, this.f4789c);
                } else if (index == 4) {
                    this.f4787a = typedArrayObtainStyledAttributes.getDimension(index, this.f4787a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x01ce, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Context context, XmlResourceParser xmlResourceParser) {
        int eventType;
        b.a aVar;
        b.a aVarD;
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i5 = 0; i5 < attributeCount; i5++) {
            if ("id".equals(xmlResourceParser.getAttributeName(i5))) {
                String attributeValue = xmlResourceParser.getAttributeValue(i5);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    eventType = xmlResourceParser.getEventType();
                    aVar = null;
                } catch (IOException e5) {
                    e5.printStackTrace();
                } catch (XmlPullParserException e6) {
                    e6.printStackTrace();
                }
                while (eventType != 1) {
                    if (eventType != 0) {
                        byte b6 = 3;
                        if (eventType == 2) {
                            String name = xmlResourceParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    b6 = name.equals("Layout") ? (byte) 5 : (byte) -1;
                                    break;
                                case -1984451626:
                                    if (name.equals("Motion")) {
                                        b6 = 6;
                                        break;
                                    }
                                    break;
                                case -1269513683:
                                    if (name.equals("PropertySet")) {
                                        break;
                                    }
                                    break;
                                case -1238332596:
                                    if (name.equals("Transform")) {
                                        b6 = 4;
                                        break;
                                    }
                                    break;
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        b6 = 1;
                                        break;
                                    }
                                    break;
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        b6 = 2;
                                        break;
                                    }
                                    break;
                                case 1791837707:
                                    if (name.equals("CustomAttribute")) {
                                        b6 = 7;
                                        break;
                                    }
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        b6 = 0;
                                        break;
                                    }
                                    break;
                                default:
                                    break;
                            }
                            switch (b6) {
                                case 0:
                                    aVarD = androidx.constraintlayout.widget.b.d(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                case 1:
                                    aVarD = androidx.constraintlayout.widget.b.d(context, Xml.asAttributeSet(xmlResourceParser));
                                    aVarD.f1046d.f1049a = true;
                                    break;
                                case 2:
                                    aVarD = androidx.constraintlayout.widget.b.d(context, Xml.asAttributeSet(xmlResourceParser));
                                    aVarD.f1046d.f1054c0 = 1;
                                    break;
                                case 3:
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    aVar.f1044b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    continue;
                                    break;
                                case 4:
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    aVar.f1047e.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    continue;
                                    break;
                                case 5:
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    aVar.f1046d.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    continue;
                                    break;
                                case 6:
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    aVar.f1045c.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    continue;
                                    break;
                                case 7:
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    s.a.a(context, xmlResourceParser, aVar.f);
                                    continue;
                                    break;
                            }
                            aVar = aVarD;
                        } else if (eventType != 3) {
                            continue;
                        } else {
                            String name2 = xmlResourceParser.getName();
                            if ("ConstraintSet".equals(name2)) {
                                this.f4783b.put(identifier, bVar);
                                return;
                            } else if (name2.equalsIgnoreCase("Constraint")) {
                                bVar.f1042c.put(Integer.valueOf(aVar.f1043a), aVar);
                                aVar = null;
                            }
                        }
                    } else {
                        xmlResourceParser.getName();
                    }
                    eventType = xmlResourceParser.next();
                }
                this.f4783b.put(identifier, bVar);
                return;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b(Context context, int i5) {
        byte b6;
        XmlResourceParser xml = context.getResources().getXml(i5);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        String name = xml.getName();
                        switch (name.hashCode()) {
                            case -1349929691:
                                if (name.equals("ConstraintSet")) {
                                    b6 = 4;
                                } else {
                                    b6 = -1;
                                }
                                break;
                            case 80204913:
                                if (name.equals("State")) {
                                    b6 = 2;
                                    break;
                                }
                                break;
                            case 1382829617:
                                if (name.equals("StateSet")) {
                                    b6 = 1;
                                    break;
                                }
                                break;
                            case 1657696882:
                                if (name.equals("layoutDescription")) {
                                    b6 = 0;
                                    break;
                                }
                                break;
                            case 1901439077:
                                if (name.equals("Variant")) {
                                    b6 = 3;
                                    break;
                                }
                                break;
                            default:
                                b6 = -1;
                                break;
                        }
                        if (b6 != 0 && b6 != 1) {
                            if (b6 != 2) {
                                if (b6 != 3) {
                                    if (b6 != 4) {
                                        Log.v("ConstraintLayoutStates", "unknown tag " + name);
                                    } else {
                                        a(context, xml);
                                    }
                                } else {
                                    C0067b c0067b = new C0067b(context, xml);
                                    if (aVar != null) {
                                        aVar.f4785b.add(c0067b);
                                    }
                                }
                            } else {
                                a aVar2 = new a(context, xml);
                                this.f4782a.put(aVar2.f4784a, aVar2);
                                aVar = aVar2;
                            }
                        }
                    }
                } else {
                    xml.getName();
                }
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        } catch (XmlPullParserException e6) {
            e6.printStackTrace();
        }
    }
}

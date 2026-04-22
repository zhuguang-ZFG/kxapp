package org.jdom.adapters;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import org.jdom.DocType;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class AbstractDOMAdapter implements DOMAdapter {
    private static final String CVS_ID = "@(#) $RCSfile: AbstractDOMAdapter.java,v $ $Revision: 1.21 $ $Date: 2007/11/10 05:28:59 $ $Name: jdom_1_1 $";
    static /* synthetic */ Class class$java$lang$String;

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e5) {
            throw new NoClassDefFoundError(e5.getMessage());
        }
    }

    @Override // org.jdom.adapters.DOMAdapter
    public abstract Document createDocument();

    @Override // org.jdom.adapters.DOMAdapter
    public Document createDocument(DocType docType) {
        if (docType == null) {
            return createDocument();
        }
        DOMImplementation implementation = createDocument().getImplementation();
        DocumentType documentTypeCreateDocumentType = implementation.createDocumentType(docType.getElementName(), docType.getPublicID(), docType.getSystemID());
        setInternalSubset(documentTypeCreateDocumentType, docType.getInternalSubset());
        return implementation.createDocument("http://temporary", docType.getElementName(), documentTypeCreateDocumentType);
    }

    @Override // org.jdom.adapters.DOMAdapter
    public Document getDocument(File file, boolean z5) {
        return getDocument(new FileInputStream(file), z5);
    }

    @Override // org.jdom.adapters.DOMAdapter
    public abstract Document getDocument(InputStream inputStream, boolean z5);

    public void setInternalSubset(DocumentType documentType, String str) {
        if (documentType == null || str == null) {
            return;
        }
        try {
            Class<?> cls = documentType.getClass();
            Class<?>[] clsArr = new Class[1];
            Class<?> clsClass$ = class$java$lang$String;
            if (clsClass$ == null) {
                clsClass$ = class$("java.lang.String");
                class$java$lang$String = clsClass$;
            }
            clsArr[0] = clsClass$;
            cls.getMethod("setInternalSubset", clsArr).invoke(documentType, str);
        } catch (Exception unused) {
        }
    }
}

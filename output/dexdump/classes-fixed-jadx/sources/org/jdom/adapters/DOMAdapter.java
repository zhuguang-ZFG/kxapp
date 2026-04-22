package org.jdom.adapters;

import java.io.File;
import java.io.InputStream;
import org.jdom.DocType;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface DOMAdapter {
    Document createDocument();

    Document createDocument(DocType docType);

    Document getDocument(File file, boolean z5);

    Document getDocument(InputStream inputStream, boolean z5);
}

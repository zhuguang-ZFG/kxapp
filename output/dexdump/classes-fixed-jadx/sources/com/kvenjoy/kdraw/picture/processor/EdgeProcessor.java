package com.kvenjoy.kdraw.picture.processor;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.NativeLib;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class EdgeProcessor extends ImageProcessor {
    private static int turdSize = 1;
    private EditText etTurdSize;

    @Override // com.kvenjoy.kdraw.picture.processor.ImageProcessor
    public void applyParams() {
        super.applyParams();
        turdSize = Utils.getIntValue(this.etTurdSize);
    }

    @Override // com.kvenjoy.kdraw.picture.processor.ImageProcessor
    public void createViewContent(Dialog dialog, ViewGroup viewGroup) {
        super.createViewContent(dialog, viewGroup);
        View viewInflate = dialog.getLayoutInflater().inflate(R.layout.layout_edge_processor, viewGroup, false);
        EditText editText = (EditText) viewInflate.findViewById(R.id.etTurdSize);
        this.etTurdSize = editText;
        editText.setText(String.valueOf(turdSize));
        viewGroup.addView(viewInflate);
    }

    @Override // com.kvenjoy.kdraw.picture.processor.ImageProcessor
    public List<j> process(Bitmap bitmap) {
        List<j> listTraceImageToPaths = NativeLib.traceImageToPaths(bitmap, turdSize, 0.2f, null);
        postProcess(listTraceImageToPaths);
        return listTraceImageToPaths;
    }

    @Override // com.kvenjoy.kdraw.picture.processor.ImageProcessor
    public void reset() {
        super.reset();
        turdSize = 1;
    }
}

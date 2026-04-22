package com.kvenjoy.kdraw.picture.processor;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.NativeLib;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CenterLineProcessor extends ImageProcessor {
    private static int smooth;
    private static int threshold;
    private SeekBar sbSmooth;
    private SeekBar sbThreshold;

    static {
        defaultValue();
    }

    private static void defaultValue() {
        smooth = 2;
        threshold = 128;
    }

    @Override // com.kvenjoy.kdraw.picture.processor.ImageProcessor
    public void applyParams() {
        super.applyParams();
        smooth = this.sbSmooth.getProgress();
        threshold = this.sbThreshold.getProgress();
    }

    @Override // com.kvenjoy.kdraw.picture.processor.ImageProcessor
    public void createViewContent(Dialog dialog, ViewGroup viewGroup) {
        super.createViewContent(dialog, viewGroup);
        View viewInflate = dialog.getLayoutInflater().inflate(R.layout.layout_centerline_processor, viewGroup, false);
        this.sbSmooth = (SeekBar) viewInflate.findViewById(R.id.sbSmooth);
        this.sbThreshold = (SeekBar) viewInflate.findViewById(R.id.sbThreshold);
        viewGroup.addView(viewInflate);
        this.sbSmooth.setProgress(smooth);
        this.sbThreshold.setProgress(threshold);
    }

    @Override // com.kvenjoy.kdraw.picture.processor.ImageProcessor
    public List<j> process(Bitmap bitmap) {
        List<j> listCreatePath = NativeLib.createPath(NativeLib.thinning(NativeLib.binaryzation(Utils.getPixels(bitmap), threshold), bitmap.getWidth(), 100), bitmap.getWidth(), 1, smooth, 0.01f);
        postProcess(listCreatePath);
        return listCreatePath;
    }

    @Override // com.kvenjoy.kdraw.picture.processor.ImageProcessor
    public void reset() {
        super.reset();
        defaultValue();
    }
}

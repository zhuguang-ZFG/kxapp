package com.kvenjoy.kdraw.picture;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Spinner;
import androidx.appcompat.app.s;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.font.j;
import com.kvenjoy.kdraw.picture.processor.CenterLineProcessor;
import com.kvenjoy.kdraw.picture.processor.EdgeProcessor;
import com.kvenjoy.kdraw.picture.processor.ImageProcessor;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ProcessorDialog extends s {
    private ImageProcessor imageProcessor;

    public interface Callback {
        void onSetProcessor(ImageProcessor imageProcessor);
    }

    public ProcessorDialog(Context context, int i5, Callback callback) {
        super(context);
        this.imageProcessor = null;
        setOwnerActivity((Activity) context);
        setContentView(R.layout.layout_image_processor);
        setTitle(R.string.processor);
        Spinner spinner = (Spinner) findViewById(R.id.spinnerType);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.kvenjoy.kdraw.picture.ProcessorDialog.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j5) {
                ProcessorDialog.this.imageProcessor = ProcessorDialog.getProcessor(i6);
                if (ProcessorDialog.this.imageProcessor != null) {
                    ViewGroup viewGroup = (ViewGroup) ProcessorDialog.this.findViewById(R.id.processorContainer);
                    viewGroup.removeAllViews();
                    ProcessorDialog.this.imageProcessor.createViewContent(ProcessorDialog.this, viewGroup);
                }
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
        spinner.setSelection(i5);
        findViewById(R.id.btnOk).setOnClickListener(new j(this, callback, 1));
    }

    public static ImageProcessor getProcessor(int i5) {
        if (i5 == 0) {
            return new EdgeProcessor();
        }
        if (i5 != 1) {
            return null;
        }
        return new CenterLineProcessor();
    }

    public static int getProcessorIndex(ImageProcessor imageProcessor) {
        return (!(imageProcessor instanceof EdgeProcessor) && (imageProcessor instanceof CenterLineProcessor)) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Callback callback, View view) {
        this.imageProcessor.applyParams();
        callback.onSetProcessor(this.imageProcessor);
        dismiss();
    }
}

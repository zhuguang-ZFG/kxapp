package com.kvenjoy.kdraw;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class LoseCharsDialog extends androidx.fragment.app.m {
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.layout_lose_chars, viewGroup, false);
        EditText editText = (EditText) viewInflate.findViewById(R.id.etChars);
        EditText editText2 = (EditText) viewInflate.findViewById(R.id.etWord);
        Button button = (Button) viewInflate.findViewById(R.id.btnExport);
        Button button2 = (Button) viewInflate.findViewById(R.id.btnExportWord);
        StringBuilder sb = new StringBuilder();
        Iterator<Character> it = LoseCharsHandler.getInstance().getCharsList().iterator();
        while (it.hasNext()) {
            sb.append(it.next().charValue());
        }
        editText.setText(sb.toString());
        int length = sb.length();
        int i6 = 1;
        button.setEnabled(length > 0);
        if (LoseCharsHandler.getInstance().getWordsList().isEmpty()) {
            button2.setEnabled(false);
            editText2.setText(GcodePreprocessorUtils.EMPTY);
        } else {
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it2 = LoseCharsHandler.getInstance().getWordsList().iterator();
            while (it2.hasNext()) {
                sb2.append(it2.next());
                sb2.append(' ');
            }
            editText2.setText(sb2.toString());
            button2.setEnabled(true);
        }
        button.setOnClickListener(new z(i6, this));
        button2.setOnClickListener(new b0(i5, this));
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreateView$0(View view) {
        File file = new File(k2.b.f3558a.getAppPath(), "缺失字符集.txt");
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8);
            Iterator<Character> it = LoseCharsHandler.getInstance().getCharsList().iterator();
            while (it.hasNext()) {
                outputStreamWriter.append(it.next().charValue());
            }
            outputStreamWriter.close();
            Toast.makeText(getContext(), getString(R.string.export_done, file.getPath()), 0).show();
        } catch (IOException e5) {
            e5.printStackTrace();
            Toast.makeText(getContext(), R.string.export_failed, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreateView$1(View view) {
        File file = new File(k2.b.f3558a.getAppPath(), "缺失单词.txt");
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8);
            Iterator<String> it = LoseCharsHandler.getInstance().getWordsList().iterator();
            while (it.hasNext()) {
                outputStreamWriter.append((CharSequence) it.next());
                outputStreamWriter.append(' ');
            }
            outputStreamWriter.close();
            Toast.makeText(getContext(), getString(R.string.export_done, file.getPath()), 0).show();
        } catch (IOException e5) {
            e5.printStackTrace();
            Toast.makeText(getContext(), R.string.export_failed, 0).show();
        }
    }
}

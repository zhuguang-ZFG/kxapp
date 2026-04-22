package j0;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import g0.l;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g implements l {
    public static void b(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // g0.l
    public final g0.c a(View view, g0.c cVar) {
        CharSequence charSequenceCoerceToStyledText;
        CharSequence charSequenceCoerceToStyledText2;
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + cVar);
        }
        int i5 = cVar.f3183b;
        if (i5 == 2) {
            return cVar;
        }
        TextView textView = (TextView) view;
        int i6 = 0;
        int i7 = cVar.f3184c;
        ClipData clipData = cVar.f3182a;
        if (i5 == 3) {
            Context context = textView.getContext();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            while (i6 < clipData.getItemCount()) {
                ClipData.Item itemAt = clipData.getItemAt(i6);
                if ((i7 & 1) != 0) {
                    charSequenceCoerceToStyledText2 = itemAt.coerceToText(context);
                    if (charSequenceCoerceToStyledText2 instanceof Spanned) {
                        charSequenceCoerceToStyledText2 = charSequenceCoerceToStyledText2.toString();
                    }
                } else {
                    charSequenceCoerceToStyledText2 = itemAt.coerceToStyledText(context);
                }
                if (charSequenceCoerceToStyledText2 != null) {
                    spannableStringBuilder.append(charSequenceCoerceToStyledText2);
                }
                i6++;
            }
            b((Editable) textView.getText(), spannableStringBuilder);
            return null;
        }
        Editable editable = (Editable) textView.getText();
        Context context2 = textView.getContext();
        boolean z5 = false;
        while (i6 < clipData.getItemCount()) {
            ClipData.Item itemAt2 = clipData.getItemAt(i6);
            if ((i7 & 1) != 0) {
                charSequenceCoerceToStyledText = itemAt2.coerceToText(context2);
                if (charSequenceCoerceToStyledText instanceof Spanned) {
                    charSequenceCoerceToStyledText = charSequenceCoerceToStyledText.toString();
                }
            } else {
                charSequenceCoerceToStyledText = itemAt2.coerceToStyledText(context2);
            }
            if (charSequenceCoerceToStyledText != null) {
                if (z5) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceCoerceToStyledText);
                } else {
                    b(editable, charSequenceCoerceToStyledText);
                    z5 = true;
                }
            }
            i6++;
        }
        return null;
    }
}

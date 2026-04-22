package com.kvenjoy.kdraw;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kvenjoy.kdraw.grid.GridFragment;
import com.kvenjoy.kdraw.note.NoteFragment;
import com.kvenjoy.kdraw.picture.PictureFragment;
import com.kvenjoy.kdraw.teach.TeachFragment;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ToolsFragment extends BasicFragment {
    /* JADX INFO: Access modifiers changed from: private */
    public void clickGrid(View view) {
        this.homeActivity.setContent(GridFragment.newInstance(GcodePreprocessorUtils.EMPTY));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickImage(View view) {
        this.homeActivity.setContent(new PictureFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickNote(View view) {
        this.homeActivity.setContent(NoteFragment.newInstance(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickTeach(View view) {
        this.homeActivity.setContent(new TeachFragment());
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_word, viewGroup, false);
        viewInflate.findViewById(R.id.btnNote).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.j0

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ToolsFragment f2708c;

            {
                this.f2708c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                ToolsFragment toolsFragment = this.f2708c;
                switch (i6) {
                    case 0:
                        toolsFragment.clickNote(view);
                        break;
                    default:
                        toolsFragment.clickImage(view);
                        break;
                }
            }
        });
        final int i6 = 1;
        viewInflate.findViewById(R.id.btnGrid).setOnClickListener(new b0(i6, this));
        viewInflate.findViewById(R.id.btnTeach).setOnClickListener(new t(2, this));
        viewInflate.findViewById(R.id.btnImage).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.j0

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ToolsFragment f2708c;

            {
                this.f2708c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                ToolsFragment toolsFragment = this.f2708c;
                switch (i62) {
                    case 0:
                        toolsFragment.clickNote(view);
                        break;
                    default:
                        toolsFragment.clickImage(view);
                        break;
                }
            }
        });
        return viewInflate;
    }
}

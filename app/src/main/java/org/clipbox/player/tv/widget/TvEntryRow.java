package org.clipbox.player.tv.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.xv1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvEntryRow extends LinearLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvEntryRow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xv1.f(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        xv1.f(arrayList, "views");
        if ((i == 33 || i == 130) && !hasFocus()) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && childAt.isFocusable()) {
                    arrayList.add(childAt);
                    return;
                }
            }
        }
        super.addFocusables(arrayList, i, i2);
    }
}

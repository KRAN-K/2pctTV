package org.clipbox.player.tv.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import defpackage.bf3;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class MaxHeightScrollView extends ScrollView {
    public int R;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxHeightScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        xv1.f(context, "context");
    }

    public final int getMaxHeightPx() {
        return this.R;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.R;
        if (i3 > 0) {
            int iMin = Math.min(i3, View.MeasureSpec.getSize(i2));
            if (iMin < 0) {
                iMin = 0;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }

    public final void setMaxHeightPx(int i) {
        this.R = i;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxHeightScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        xv1.f(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bf3.a);
        xv1.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            setMaxHeightPx(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}

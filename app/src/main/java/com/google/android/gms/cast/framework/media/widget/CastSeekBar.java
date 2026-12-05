package com.google.android.gms.cast.framework.media.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import defpackage.gu1;
import defpackage.hn5;
import defpackage.ze3;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class CastSeekBar extends View {
    public static final /* synthetic */ int d0 = 0;
    public final hn5 R;
    public final ArrayList S;
    public final float T;
    public final float U;
    public final float V;
    public final Paint W;
    public final int a0;
    public final int b0;
    public final int c0;

    public CastSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.S = new ArrayList();
        setAccessibilityDelegate(new gu1(this, 1));
        Paint paint = new Paint(1);
        this.W = paint;
        paint.setStyle(Paint.Style.FILL);
        this.T = context.getResources().getDimension(R.dimen.cast_seek_bar_minimum_width);
        this.U = context.getResources().getDimension(R.dimen.cast_seek_bar_minimum_height);
        this.V = context.getResources().getDimension(R.dimen.cast_seek_bar_progress_height) / 2.0f;
        context.getResources().getDimension(R.dimen.cast_seek_bar_thumb_size);
        context.getResources().getDimension(R.dimen.cast_seek_bar_ad_break_minimum_width);
        this.R = new hn5();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, ze3.a, R.attr.castExpandedControllerStyle, R.style.CastExpandedController);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(18, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(20, 0);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(23, 0);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.a0 = context.getResources().getColor(resourceId);
        context.getResources().getColor(resourceId2);
        this.b0 = context.getResources().getColor(resourceId3);
        this.c0 = context.getResources().getColor(resourceId4);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(Canvas canvas, int i, int i2, int i3, int i4) {
        Paint paint = this.W;
        paint.setColor(i4);
        float f = 1;
        float f2 = i3;
        float f3 = this.V;
        canvas.drawRect((i / f) * f2, -f3, (i2 / f) * f2, f3, paint);
    }

    public int getMaxProgress() {
        this.R.getClass();
        return 1;
    }

    public int getProgress() {
        this.R.getClass();
        return 0;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        CastSeekBar castSeekBar;
        Canvas canvas2;
        int i;
        int i2;
        int iSave = canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int progress = getProgress();
        int iSave2 = canvas.save();
        canvas.translate(0.0f, measuredHeight / 2);
        this.R.getClass();
        int i3 = 0;
        int iMax = Math.max(0, 0);
        if (iMax > 0) {
            i = iMax;
            castSeekBar = this;
            canvas2 = canvas;
            castSeekBar.a(canvas2, 0, i, measuredWidth, this.b0);
        } else {
            castSeekBar = this;
            canvas2 = canvas;
            i = iMax;
        }
        if (progress > i) {
            castSeekBar.a(canvas2, i, progress, measuredWidth, castSeekBar.a0);
            i2 = progress;
        } else {
            i2 = progress;
        }
        if (1 > i2) {
            castSeekBar.a(canvas2, i2, 1, measuredWidth, castSeekBar.b0);
        }
        canvas2.restoreToCount(iSave2);
        ArrayList arrayList = castSeekBar.S;
        if (arrayList != null && !arrayList.isEmpty()) {
            castSeekBar.W.setColor(castSeekBar.c0);
            getMeasuredWidth();
            getPaddingLeft();
            getPaddingRight();
            int measuredHeight2 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            int iSave3 = canvas2.save();
            canvas2.translate(0.0f, measuredHeight2 / 2);
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (obj != null) {
                    throw new ClassCastException();
                }
            }
            canvas2.restoreToCount(iSave3);
        }
        isEnabled();
        canvas2.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        float paddingLeft = getPaddingLeft();
        setMeasuredDimension(View.resolveSizeAndState((int) (this.T + paddingLeft + getPaddingRight()), i, 0), View.resolveSizeAndState((int) (this.U + getPaddingTop() + getPaddingBottom()), i2, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        this.R.getClass();
        return false;
    }
}

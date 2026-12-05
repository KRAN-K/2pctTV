package org.clipbox.player.tv.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.q46;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvFadingGridView extends VerticalGridView {
    public float K1;
    public boolean L1;
    public final Paint M1;
    public float N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvFadingGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xv1.f(context, "context");
        this.K1 = getResources().getDisplayMetrics().density * 40.0f;
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.M1 = paint;
        this.N1 = -1.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xv1.f(canvas, "canvas");
        View childAt = getChildCount() > 0 ? getChildAt(0) : null;
        if (childAt == null || (RecyclerView.L(childAt) == 0 && childAt.getTop() >= getPaddingTop())) {
            super.dispatchDraw(canvas);
            return;
        }
        float f = this.N1;
        float f2 = this.K1;
        Paint paint = this.M1;
        if (f != f2) {
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.K1, -16777216, 0, Shader.TileMode.CLAMP));
            this.N1 = this.K1;
        }
        float width = getWidth();
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, width, this.K1, null);
        super.dispatchDraw(canvas);
        canvas.drawRect(0.0f, 0.0f, width, this.K1, paint);
        canvas.restoreToCount(iSaveLayer);
        int iSave = canvas.save();
        canvas.clipRect(0.0f, this.K1, width, getHeight());
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xv1.f(canvas, "canvas");
        xv1.f(view, "child");
        if (!this.L1 || view.getTop() >= getPaddingTop() || view.getHeight() <= 0) {
            return super.drawChild(canvas, view, j);
        }
        float bottom = (view.getBottom() - getPaddingTop()) / view.getHeight();
        if (bottom <= 0.0f) {
            return false;
        }
        int iSaveLayerAlpha = canvas.saveLayerAlpha(view.getLeft() - view.getWidth(), view.getTop() - view.getHeight(), view.getRight() + view.getWidth(), view.getBottom() + view.getHeight(), q46.d((int) (255 * bottom * bottom), 0, 255));
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSaveLayerAlpha);
        return zDrawChild;
    }

    public final float getFadePx() {
        return this.K1;
    }

    public final boolean getFadeRowsOut() {
        return this.L1;
    }

    public final void setFadePx(float f) {
        this.K1 = f;
        invalidate();
    }

    public final void setFadeRowsOut(boolean z) {
        this.L1 = z;
    }
}

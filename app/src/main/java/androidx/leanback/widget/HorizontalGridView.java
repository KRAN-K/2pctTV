package androidx.leanback.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import defpackage.as;
import defpackage.jf3;
import defpackage.vi1;
import defpackage.zz4;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class HorizontalGridView extends as {
    public boolean K1;
    public boolean L1;
    public final Paint M1;
    public Bitmap N1;
    public LinearGradient O1;
    public int P1;
    public int Q1;
    public Bitmap R1;
    public LinearGradient S1;
    public int T1;
    public int U1;
    public final Rect V1;

    public HorizontalGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Bitmap getTempBitmapHigh() {
        Bitmap bitmap = this.R1;
        if (bitmap == null || bitmap.getWidth() != this.T1 || this.R1.getHeight() != getHeight()) {
            this.R1 = Bitmap.createBitmap(this.T1, getHeight(), Bitmap.Config.ARGB_8888);
        }
        return this.R1;
    }

    private Bitmap getTempBitmapLow() {
        Bitmap bitmap = this.N1;
        if (bitmap == null || bitmap.getWidth() != this.P1 || this.N1.getHeight() != getHeight()) {
            this.N1 = Bitmap.createBitmap(this.P1, getHeight(), Bitmap.Config.ARGB_8888);
        }
        return this.N1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        boolean z2 = true;
        if (!this.K1) {
            z = false;
            break;
        }
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                z = false;
                break;
            }
            View childAt = getChildAt(i);
            this.D1.getClass();
            vi1 vi1Var = (vi1) childAt.getLayoutParams();
            vi1Var.getClass();
            if (childAt.getLeft() + vi1Var.e < getPaddingLeft() - this.Q1) {
                z = true;
                break;
            }
            i++;
        }
        if (!this.L1) {
            z2 = false;
            break;
        }
        int childCount2 = getChildCount() - 1;
        while (true) {
            if (childCount2 < 0) {
                z2 = false;
                break;
            }
            View childAt2 = getChildAt(childCount2);
            this.D1.getClass();
            vi1 vi1Var2 = (vi1) childAt2.getLayoutParams();
            vi1Var2.getClass();
            if (childAt2.getRight() - vi1Var2.g > (getWidth() - getPaddingRight()) + this.U1) {
                break;
            } else {
                childCount2--;
            }
        }
        if (!z) {
            this.N1 = null;
        }
        if (!z2) {
            this.R1 = null;
        }
        if (!z && !z2) {
            super.draw(canvas);
            return;
        }
        int paddingLeft = this.K1 ? (getPaddingLeft() - this.Q1) - this.P1 : 0;
        int width = this.L1 ? (getWidth() - getPaddingRight()) + this.U1 + this.T1 : getWidth();
        int iSave = canvas.save();
        canvas.clipRect((this.K1 ? this.P1 : 0) + paddingLeft, 0, width - (this.L1 ? this.T1 : 0), getHeight());
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        Canvas canvas2 = new Canvas();
        Rect rect = this.V1;
        rect.top = 0;
        rect.bottom = getHeight();
        if (z && this.P1 > 0) {
            Bitmap tempBitmapLow = getTempBitmapLow();
            tempBitmapLow.eraseColor(0);
            canvas2.setBitmap(tempBitmapLow);
            int iSave2 = canvas2.save();
            canvas2.clipRect(0, 0, this.P1, getHeight());
            float f = -paddingLeft;
            canvas2.translate(f, 0.0f);
            super.draw(canvas2);
            canvas2.restoreToCount(iSave2);
            this.M1.setShader(this.O1);
            canvas2.drawRect(0.0f, 0.0f, this.P1, getHeight(), this.M1);
            rect.left = 0;
            rect.right = this.P1;
            canvas.translate(paddingLeft, 0.0f);
            canvas.drawBitmap(tempBitmapLow, rect, rect, (Paint) null);
            canvas.translate(f, 0.0f);
        }
        if (!z2 || this.T1 <= 0) {
            return;
        }
        Bitmap tempBitmapHigh = getTempBitmapHigh();
        tempBitmapHigh.eraseColor(0);
        canvas2.setBitmap(tempBitmapHigh);
        int iSave3 = canvas2.save();
        canvas2.clipRect(0, 0, this.T1, getHeight());
        canvas2.translate(-(width - this.T1), 0.0f);
        super.draw(canvas2);
        canvas2.restoreToCount(iSave3);
        this.M1.setShader(this.S1);
        canvas2.drawRect(0.0f, 0.0f, this.T1, getHeight(), this.M1);
        rect.left = 0;
        int i2 = this.T1;
        rect.right = i2;
        canvas.translate(width - i2, 0.0f);
        canvas.drawBitmap(tempBitmapHigh, rect, rect, (Paint) null);
        canvas.translate(-(width - this.T1), 0.0f);
    }

    @SuppressLint({"GetterSetterNames"})
    public final boolean getFadingLeftEdge() {
        return this.K1;
    }

    public final int getFadingLeftEdgeLength() {
        return this.P1;
    }

    public final int getFadingLeftEdgeOffset() {
        return this.Q1;
    }

    @SuppressLint({"GetterSetterNames"})
    public final boolean getFadingRightEdge() {
        return this.L1;
    }

    public final int getFadingRightEdgeLength() {
        return this.T1;
    }

    public final int getFadingRightEdgeOffset() {
        return this.U1;
    }

    public final void setFadingLeftEdge(boolean z) {
        if (this.K1 != z) {
            this.K1 = z;
            if (!z) {
                this.N1 = null;
            }
            invalidate();
            t0();
        }
    }

    public final void setFadingLeftEdgeLength(int i) {
        if (this.P1 != i) {
            this.P1 = i;
            if (i != 0) {
                this.O1 = new LinearGradient(0.0f, 0.0f, this.P1, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
            } else {
                this.O1 = null;
            }
            invalidate();
        }
    }

    public final void setFadingLeftEdgeOffset(int i) {
        if (this.Q1 != i) {
            this.Q1 = i;
            invalidate();
        }
    }

    public final void setFadingRightEdge(boolean z) {
        if (this.L1 != z) {
            this.L1 = z;
            if (!z) {
                this.R1 = null;
            }
            invalidate();
            t0();
        }
    }

    public final void setFadingRightEdgeLength(int i) {
        if (this.T1 != i) {
            this.T1 = i;
            if (i != 0) {
                this.S1 = new LinearGradient(0.0f, 0.0f, this.T1, 0.0f, -16777216, 0, Shader.TileMode.CLAMP);
            } else {
                this.S1 = null;
            }
            invalidate();
        }
    }

    public final void setFadingRightEdgeOffset(int i) {
        if (this.U1 != i) {
            this.U1 = i;
            invalidate();
        }
    }

    public void setNumRows(int i) {
        GridLayoutManager gridLayoutManager = this.D1;
        if (i < 0) {
            gridLayoutManager.getClass();
            throw new IllegalArgumentException();
        }
        gridLayoutManager.U = i;
        requestLayout();
    }

    public void setRowHeight(TypedArray typedArray) {
        if (typedArray.peekValue(1) != null) {
            setRowHeight(typedArray.getLayoutDimension(1, 0));
        }
    }

    public final void t0() {
        if (this.K1 || this.L1) {
            setLayerType(2, null);
            setWillNotDraw(false);
        } else {
            setLayerType(0, null);
            setWillNotDraw(true);
        }
    }

    public HorizontalGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.M1 = new Paint();
        this.V1 = new Rect();
        this.D1.v1(0);
        s0(context, attributeSet);
        int[] iArr = jf3.b;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        zz4.l(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0);
        setRowHeight(typedArrayObtainStyledAttributes);
        setNumRows(typedArrayObtainStyledAttributes.getInt(0, 1));
        typedArrayObtainStyledAttributes.recycle();
        t0();
        Paint paint = new Paint();
        this.M1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public void setRowHeight(int i) {
        this.D1.w1(i);
        requestLayout();
    }
}

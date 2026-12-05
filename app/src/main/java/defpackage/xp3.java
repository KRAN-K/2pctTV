package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xp3 extends FrameLayout {
    public Drawable R;
    public Rect S;
    public Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean a0;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Rect rect = this.T;
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.S == null || this.R == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.U) {
            rect.set(0, 0, width, this.S.top);
            this.R.setBounds(rect);
            this.R.draw(canvas);
        }
        if (this.V) {
            rect.set(0, height - this.S.bottom, width, height);
            this.R.setBounds(rect);
            this.R.draw(canvas);
        }
        if (this.W) {
            Rect rect2 = this.S;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.R.setBounds(rect);
            this.R.draw(canvas);
        }
        if (this.a0) {
            Rect rect3 = this.S;
            rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
            this.R.setBounds(rect);
            this.R.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.V = z;
    }

    public void setDrawLeftInsetForeground(boolean z) {
        this.W = z;
    }

    public void setDrawRightInsetForeground(boolean z) {
        this.a0 = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.U = z;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.R = drawable;
    }
}

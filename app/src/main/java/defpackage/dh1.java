package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dh1 extends Drawable implements ih1, Animatable {
    public final wa R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int W;
    public boolean Y;
    public Paint Z;
    public Rect a0;
    public boolean V = true;
    public final int X = -1;

    public dh1(wa waVar) {
        this.R = waVar;
    }

    public final void a() {
        j26.a("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.U);
        kh1 kh1Var = (kh1) this.R.b;
        if (kh1Var.a.l.c == 1) {
            invalidateSelf();
            return;
        }
        if (this.S) {
            return;
        }
        this.S = true;
        ArrayList arrayList = kh1Var.c;
        if (kh1Var.j) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !kh1Var.f) {
            kh1Var.f = true;
            kh1Var.j = false;
            kh1Var.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.U) {
            return;
        }
        if (this.Y) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.a0 == null) {
                this.a0 = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.a0);
            this.Y = false;
        }
        kh1 kh1Var = (kh1) this.R.b;
        hh1 hh1Var = kh1Var.i;
        Bitmap bitmap = hh1Var != null ? hh1Var.X : kh1Var.l;
        if (this.a0 == null) {
            this.a0 = new Rect();
        }
        Rect rect = this.a0;
        if (this.Z == null) {
            this.Z = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.Z);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.R;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((kh1) this.R.b).p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((kh1) this.R.b).o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.S;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.Y = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.Z == null) {
            this.Z = new Paint(2);
        }
        this.Z.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.Z == null) {
            this.Z = new Paint(2);
        }
        this.Z.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        j26.a("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.U);
        this.V = z;
        if (!z) {
            this.S = false;
            kh1 kh1Var = (kh1) this.R.b;
            ArrayList arrayList = kh1Var.c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                kh1Var.f = false;
            }
        } else if (this.T) {
            a();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.T = true;
        this.W = 0;
        if (this.V) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.T = false;
        this.S = false;
        kh1 kh1Var = (kh1) this.R.b;
        ArrayList arrayList = kh1Var.c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            kh1Var.f = false;
        }
    }
}

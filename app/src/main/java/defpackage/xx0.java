package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xx0 extends Drawable implements Animatable {
    public static final t70 b0 = new t70(Float.class, "growFraction", 7);
    public final Context R;
    public final ua0 S;
    public ObjectAnimator U;
    public ObjectAnimator V;
    public ArrayList W;
    public boolean X;
    public float Y;
    public int a0;
    public final Paint Z = new Paint();
    public bb T = new bb();

    public xx0(Context context, ua0 ua0Var) {
        this.R = context;
        this.S = ua0Var;
        setAlpha(255);
    }

    public final float b() {
        ua0 ua0Var = this.S;
        if (ua0Var.e == 0 && ua0Var.f == 0) {
            return 1.0f;
        }
        return this.Y;
    }

    public final boolean c(boolean z, boolean z2, boolean z3) {
        bb bbVar = this.T;
        ContentResolver contentResolver = this.R.getContentResolver();
        bbVar.getClass();
        return d(z, z2, z3 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    public boolean d(boolean z, boolean z2, boolean z3) {
        ObjectAnimator objectAnimator = this.U;
        int i = 0;
        t70 t70Var = b0;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, t70Var, 0.0f, 1.0f);
            this.U = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.U.setInterpolator(ab.b);
            ObjectAnimator objectAnimator2 = this.U;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.U = objectAnimator2;
            objectAnimator2.addListener(new wx0(this, i));
        }
        int i2 = 1;
        if (this.V == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, t70Var, 1.0f, 0.0f);
            this.V = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.V.setInterpolator(ab.b);
            ObjectAnimator objectAnimator3 = this.V;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.V = objectAnimator3;
            objectAnimator3.addListener(new wx0(this, i2));
        }
        if (isVisible() || z) {
            ObjectAnimator objectAnimator4 = z ? this.U : this.V;
            ObjectAnimator objectAnimator5 = z ? this.V : this.U;
            if (!z3) {
                if (objectAnimator5.isRunning()) {
                    boolean z4 = this.X;
                    this.X = true;
                    new ValueAnimator[]{objectAnimator5}[0].cancel();
                    this.X = z4;
                }
                if (objectAnimator4.isRunning()) {
                    objectAnimator4.end();
                } else {
                    boolean z5 = this.X;
                    this.X = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.X = z5;
                }
                return super.setVisible(z, false);
            }
            if (!objectAnimator4.isRunning()) {
                boolean z6 = !z || super.setVisible(z, false);
                ua0 ua0Var = this.S;
                if (!z ? ua0Var.f != 0 : ua0Var.e != 0) {
                    boolean z7 = this.X;
                    this.X = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.X = z7;
                    return z6;
                }
                if (z2 || !objectAnimator4.isPaused()) {
                    objectAnimator4.start();
                    return z6;
                }
                objectAnimator4.resume();
                return z6;
            }
        }
        return false;
    }

    public final void e(ks ksVar) {
        ArrayList arrayList = this.W;
        if (arrayList == null || !arrayList.contains(ksVar)) {
            return;
        }
        this.W.remove(ksVar);
        if (this.W.isEmpty()) {
            this.W = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ObjectAnimator objectAnimator = this.U;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return true;
        }
        ObjectAnimator objectAnimator2 = this.V;
        return objectAnimator2 != null && objectAnimator2.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a0 = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.Z.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        return c(z, z2, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        d(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        d(false, true, false);
    }
}

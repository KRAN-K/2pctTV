package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r42 implements View.OnTouchListener {
    public static final int i0 = ViewConfiguration.getTapTimeout();
    public final bl R;
    public final AccelerateInterpolator S;
    public final dz0 T;
    public s4 U;
    public final float[] V;
    public final float[] W;
    public final int X;
    public final int Y;
    public final float[] Z;
    public final float[] a0;
    public final float[] b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public final dz0 h0;

    public r42(dz0 dz0Var) {
        bl blVar = new bl();
        blVar.e = Long.MIN_VALUE;
        blVar.g = -1L;
        blVar.f = 0L;
        this.R = blVar;
        this.S = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.V = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.W = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.Z = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.a0 = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.b0 = fArr5;
        this.T = dz0Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.X = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.Y = i0;
        blVar.a = 500;
        blVar.b = 500;
        this.h0 = dz0Var;
    }

    public static float b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(float f, float f2, float f3, int i) {
        float fB;
        float interpolation;
        float fB2 = b(this.V[i] * f2, 0.0f, this.W[i]);
        float fC = c(f2 - f, fB2) - c(f, fB2);
        AccelerateInterpolator accelerateInterpolator = this.S;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f4 = this.Z[i];
            float f5 = this.a0[i];
            float f6 = this.b0[i];
            float f7 = f4 * f3;
            return fB > 0.0f ? b(fB * f7, f5, f6) : -b((-fB) * f7, f5, f6);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f8 = this.Z[i];
        float f9 = this.a0[i];
        float f10 = this.b0[i];
        float f11 = f8 * f3;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f, float f2) {
        if (f2 != 0.0f) {
            int i = this.X;
            if (i == 0 || i == 1) {
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.f0 && i == 1) {
                        return 1.0f;
                    }
                }
            } else if (i == 2 && f < 0.0f) {
                return f / (-f2);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i = 0;
        if (this.d0) {
            this.f0 = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        bl blVar = this.R;
        int i2 = (int) (jCurrentAnimationTimeMillis - blVar.e);
        int i3 = blVar.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        blVar.i = i;
        blVar.h = blVar.a(jCurrentAnimationTimeMillis);
        blVar.g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        dz0 dz0Var;
        int count;
        bl blVar = this.R;
        float f = blVar.d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(blVar.c);
        if (iAbs != 0 && (count = (dz0Var = this.h0).getCount()) != 0) {
            int childCount = dz0Var.getChildCount();
            int firstVisiblePosition = dz0Var.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && dz0Var.getChildAt(0).getTop() >= 0)) : !(i >= count && dz0Var.getChildAt(childCount - 1).getBottom() <= dz0Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r0 != 3) goto L29;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            boolean r0 = r8.g0
            r1 = 0
            if (r0 != 0) goto L7
            goto L7c
        L7:
            int r0 = r10.getActionMasked()
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L1b
            if (r0 == r3) goto L17
            if (r0 == r2) goto L1f
            r9 = 3
            if (r0 == r9) goto L17
            goto L7c
        L17:
            r8.d()
            return r1
        L1b:
            r8.e0 = r3
            r8.c0 = r1
        L1f:
            float r0 = r10.getX()
            int r4 = r9.getWidth()
            float r4 = (float) r4
            dz0 r5 = r8.T
            int r6 = r5.getWidth()
            float r6 = (float) r6
            float r0 = r8.a(r0, r4, r6, r1)
            float r10 = r10.getY()
            int r9 = r9.getHeight()
            float r9 = (float) r9
            int r4 = r5.getHeight()
            float r4 = (float) r4
            float r9 = r8.a(r10, r9, r4, r3)
            bl r10 = r8.R
            r10.c = r0
            r10.d = r9
            boolean r9 = r8.f0
            if (r9 != 0) goto L7c
            boolean r9 = r8.e()
            if (r9 == 0) goto L7c
            s4 r9 = r8.U
            if (r9 != 0) goto L60
            s4 r9 = new s4
            r9.<init>(r8, r2)
            r8.U = r9
        L60:
            r8.f0 = r3
            r8.d0 = r3
            boolean r9 = r8.c0
            if (r9 != 0) goto L75
            int r9 = r8.Y
            if (r9 <= 0) goto L75
            s4 r10 = r8.U
            long r6 = (long) r9
            java.util.WeakHashMap r9 = defpackage.zz4.a
            r5.postOnAnimationDelayed(r10, r6)
            goto L7a
        L75:
            s4 r9 = r8.U
            r9.run()
        L7a:
            r8.c0 = r3
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r42.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}

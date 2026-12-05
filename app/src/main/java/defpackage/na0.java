package defpackage;

import android.animation.ObjectAnimator;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class na0 extends ud {
    public static final int[] b0 = {0, 1350, 2700, 4050};
    public static final int[] c0 = {667, 2017, 3367, 4717};
    public static final int[] d0 = {1000, 2350, 3700, 5050};
    public static final t70 e0 = new t70(Float.class, "animationFraction", 5);
    public static final t70 f0 = new t70(Float.class, "completeEndFraction", 6);
    public ObjectAnimator T;
    public ObjectAnimator U;
    public final a91 V;
    public final ua0 W;
    public int X;
    public float Y;
    public float Z;
    public ks a0;

    public na0(ua0 ua0Var) {
        ArrayList arrayList = new ArrayList();
        this.S = arrayList;
        arrayList.add(new iy0());
        this.X = 0;
        this.a0 = null;
        this.W = ua0Var;
        this.V = new a91(1);
    }

    public final void l() {
        int i = 0;
        if (this.T == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, e0, 0.0f, 1.0f);
            this.T = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.T.setInterpolator(null);
            this.T.setRepeatCount(-1);
            this.T.addListener(new ma0(this, i));
        }
        if (this.U == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f0, 0.0f, 1.0f);
            this.U = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.U.setInterpolator(this.V);
            this.U.addListener(new ma0(this, 1));
        }
        this.X = 0;
        ((iy0) ((ArrayList) this.S).get(0)).c = this.W.c[0];
        this.Z = 0.0f;
        this.T.start();
    }
}

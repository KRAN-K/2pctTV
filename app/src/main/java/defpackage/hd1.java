package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hd1 extends AnimationSet implements Runnable {
    public final ViewGroup R;
    public final View S;
    public boolean T;
    public boolean U;
    public boolean V;

    public hd1(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.V = true;
        this.R = viewGroup;
        this.S = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.V = true;
        if (this.T) {
            return !this.U;
        }
        if (!super.getTransformation(j, transformation)) {
            this.T = true;
            wu2.a(this.R, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.T;
        ViewGroup viewGroup = this.R;
        if (z || !this.V) {
            viewGroup.endViewTransition(this.S);
            this.U = true;
        } else {
            this.V = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f) {
        this.V = true;
        if (this.T) {
            return !this.U;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.T = true;
            wu2.a(this.R, this);
        }
        return true;
    }
}

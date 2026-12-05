package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vc(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AppBarLayout appBarLayout = (AppBarLayout) obj;
                da2 da2Var = (da2) this.c;
                int i2 = AppBarLayout.s0;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                da2Var.j(fFloatValue);
                Drawable drawable = appBarLayout.o0;
                if (drawable instanceof da2) {
                    ((da2) drawable).j(fFloatValue);
                }
                Iterator it = appBarLayout.k0.iterator();
                if (it.hasNext()) {
                    throw cd2.k(it);
                }
                return;
            default:
                ((View) ((x45) ((ze1) obj).S).d.getParent()).invalidate();
                return;
        }
    }
}

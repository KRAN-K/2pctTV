package defpackage;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class os implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ os(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ss ssVar = (ss) obj;
                ArrayList arrayList = ssVar.f0;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    pi4 pi4Var = (pi4) obj2;
                    pi4Var.E0 = 1.2f;
                    pi4Var.C0 = fFloatValue;
                    pi4Var.D0 = fFloatValue;
                    pi4Var.F0 = ab.b(0.0f, 1.0f, 0.19f, 1.0f, fFloatValue);
                    pi4Var.invalidateSelf();
                }
                WeakHashMap weakHashMap = zz4.a;
                ssVar.postInvalidateOnAnimation();
                break;
            case 1:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                da2 da2Var = ((BottomSheetBehavior) obj).Z;
                if (da2Var != null) {
                    ca2 ca2Var = da2Var.R;
                    if (ca2Var.i != fFloatValue2) {
                        ca2Var.i = fFloatValue2;
                        da2Var.V = true;
                        da2Var.invalidateSelf();
                    }
                }
                break;
            case 2:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                d91 d91Var = (d91) obj;
                d91Var.c.setAlpha(iFloatValue);
                d91Var.d.setAlpha(iFloatValue);
                d91Var.s.invalidate();
                break;
            case 3:
                ((TabLayout) obj).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            default:
                ((TextInputLayout) obj).m1.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}

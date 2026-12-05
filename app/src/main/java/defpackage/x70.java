package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x70 extends ak4 {
    public static final String[] r0 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final t70 s0 = new t70(PointF.class, "topLeft", 0);
    public static final t70 t0 = new t70(PointF.class, "bottomRight", 1);
    public static final t70 u0 = new t70(PointF.class, "bottomRight", 2);
    public static final t70 v0 = new t70(PointF.class, "topLeft", 3);
    public static final t70 w0 = new t70(PointF.class, "position", 4);

    public static void K(ik4 ik4Var) {
        View view = ik4Var.b;
        HashMap map = ik4Var.a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // defpackage.ak4
    public final void c(ik4 ik4Var) {
        K(ik4Var);
    }

    @Override // defpackage.ak4
    public final void h(ik4 ik4Var) {
        K(ik4Var);
    }

    @Override // defpackage.ak4
    public final Animator m(ViewGroup viewGroup, ik4 ik4Var, ik4 ik4Var2) {
        int i;
        x70 x70Var;
        Animator animatorA;
        if (ik4Var != null) {
            HashMap map = ik4Var.a;
            if (ik4Var2 != null) {
                HashMap map2 = ik4Var2.a;
                ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
                ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
                if (viewGroup2 != null && viewGroup3 != null) {
                    View view = ik4Var2.b;
                    Rect rect = (Rect) map.get("android:changeBounds:bounds");
                    Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
                    int i2 = rect.left;
                    int i3 = rect2.left;
                    int i4 = rect.top;
                    int i5 = rect2.top;
                    int i6 = rect.right;
                    int i7 = rect2.right;
                    int i8 = rect.bottom;
                    int i9 = rect2.bottom;
                    int i10 = i6 - i2;
                    int i11 = i8 - i4;
                    int i12 = i7 - i3;
                    int i13 = i9 - i5;
                    Rect rect3 = (Rect) map.get("android:changeBounds:clip");
                    Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
                    if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
                        i = 0;
                    } else {
                        i = (i2 == i3 && i4 == i5) ? 0 : 1;
                        if (i6 != i7 || i8 != i9) {
                            i++;
                        }
                    }
                    if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                        i++;
                    }
                    int i14 = i;
                    if (i14 > 0) {
                        k15.a(view, i2, i4, i6, i8);
                        if (i14 != 2) {
                            x70Var = this;
                            if (i2 == i3 && i4 == i5) {
                                x70Var.m0.getClass();
                                animatorA = ys2.a(view, u0, n34.d(i6, i8, i7, i9));
                            } else {
                                x70Var.m0.getClass();
                                animatorA = ys2.a(view, v0, n34.d(i2, i4, i3, i5));
                            }
                        } else if (i10 == i12 && i11 == i13) {
                            x70Var = this;
                            x70Var.m0.getClass();
                            animatorA = ys2.a(view, w0, n34.d(i2, i4, i3, i5));
                        } else {
                            x70Var = this;
                            w70 w70Var = new w70(view);
                            x70Var.m0.getClass();
                            ObjectAnimator objectAnimatorA = ys2.a(w70Var, s0, n34.d(i2, i4, i3, i5));
                            x70Var.m0.getClass();
                            ObjectAnimator objectAnimatorA2 = ys2.a(w70Var, t0, n34.d(i6, i8, i7, i9));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorA, objectAnimatorA2);
                            animatorSet.addListener(new u70(w70Var));
                            animatorA = animatorSet;
                        }
                        if (view.getParent() instanceof ViewGroup) {
                            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                            mc6.e(viewGroup4, true);
                            x70Var.q().a(new v70(viewGroup4));
                        }
                        return animatorA;
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.ak4
    public final String[] s() {
        return r0;
    }
}

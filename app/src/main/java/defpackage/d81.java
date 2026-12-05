package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d81 extends ak4 {
    public static final String[] s0 = {"android:visibility:visibility", "android:visibility:parent"};
    public final int r0;

    public d81(int i) {
        this();
        this.r0 = i;
    }

    public static void K(ik4 ik4Var) {
        View view = ik4Var.b;
        int visibility = view.getVisibility();
        HashMap map = ik4Var.a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    public static float M(ik4 ik4Var, float f) {
        Float f2;
        return (ik4Var == null || (f2 = (Float) ik4Var.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static b25 N(ik4 ik4Var, ik4 ik4Var2) {
        b25 b25Var = new b25();
        b25Var.a = false;
        b25Var.b = false;
        if (ik4Var != null) {
            HashMap map = ik4Var.a;
            if (map.containsKey("android:visibility:visibility")) {
                b25Var.c = ((Integer) map.get("android:visibility:visibility")).intValue();
                b25Var.e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                b25Var.c = -1;
                b25Var.e = null;
            }
        } else {
            b25Var.c = -1;
            b25Var.e = null;
        }
        if (ik4Var2 != null) {
            HashMap map2 = ik4Var2.a;
            if (map2.containsKey("android:visibility:visibility")) {
                b25Var.d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                b25Var.f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                b25Var.d = -1;
                b25Var.f = null;
            }
        } else {
            b25Var.d = -1;
            b25Var.f = null;
        }
        if (ik4Var != null && ik4Var2 != null) {
            int i = b25Var.c;
            int i2 = b25Var.d;
            if (i != i2 || b25Var.e != b25Var.f) {
                if (i != i2) {
                    if (i == 0) {
                        b25Var.b = false;
                        b25Var.a = true;
                        return b25Var;
                    }
                    if (i2 == 0) {
                        b25Var.b = true;
                        b25Var.a = true;
                        return b25Var;
                    }
                } else {
                    if (b25Var.f == null) {
                        b25Var.b = false;
                        b25Var.a = true;
                        return b25Var;
                    }
                    if (b25Var.e == null) {
                        b25Var.b = true;
                        b25Var.a = true;
                        return b25Var;
                    }
                }
            }
        } else {
            if (ik4Var == null && b25Var.d == 0) {
                b25Var.b = true;
                b25Var.a = true;
                return b25Var;
            }
            if (ik4Var2 == null && b25Var.c == 0) {
                b25Var.b = false;
                b25Var.a = true;
            }
        }
        return b25Var;
    }

    public final ObjectAnimator L(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        k15.a.c(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, k15.b, f2);
        c81 c81Var = new c81(view);
        objectAnimatorOfFloat.addListener(c81Var);
        q().a(c81Var);
        return objectAnimatorOfFloat;
    }

    @Override // defpackage.ak4
    public final void c(ik4 ik4Var) {
        K(ik4Var);
    }

    @Override // defpackage.ak4
    public final void h(ik4 ik4Var) {
        K(ik4Var);
        View view = ik4Var.b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = view.getVisibility() == 0 ? Float.valueOf(k15.a.b(view)) : Float.valueOf(0.0f);
        }
        ik4Var.a.put("android:fade:transitionAlpha", fValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x0131  */
    /* JADX WARN: Code duplicated, block: B:61:0x013a  */
    /* JADX WARN: Code duplicated, block: B:63:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0140  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148  */
    /* JADX WARN: Code duplicated, block: B:66:0x0160  */
    /* JADX WARN: Code duplicated, block: B:69:0x017c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0214  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (N(p(r3, false), t(r3, false)).a != false) goto L9;
     */
    @Override // defpackage.ak4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.animation.Animator m(android.view.ViewGroup r24, defpackage.ik4 r25, defpackage.ik4 r26) {
        /*
            Method dump skipped, instruction units count: 728
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d81.m(android.view.ViewGroup, ik4, ik4):android.animation.Animator");
    }

    @Override // defpackage.ak4
    public final String[] s() {
        return s0;
    }

    @Override // defpackage.ak4
    public final boolean u(ik4 ik4Var, ik4 ik4Var2) {
        if (ik4Var == null && ik4Var2 == null) {
            return false;
        }
        if (ik4Var != null && ik4Var2 != null && ik4Var2.a.containsKey("android:visibility:visibility") != ik4Var.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b25 b25VarN = N(ik4Var, ik4Var2);
        if (b25VarN.a) {
            return b25VarN.c == 0 || b25VarN.d == 0;
        }
        return false;
    }

    public d81() {
        this.r0 = 3;
    }
}

package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ir0 implements z22 {
    public final /* synthetic */ int R;
    public final Object S;
    public final Object T;

    public /* synthetic */ ir0(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    @Override // defpackage.z22
    public final void d(d32 d32Var, q22 q22Var) {
        switch (this.R) {
            case 0:
                o11 o11Var = (o11) this.S;
                switch (hr0.a[q22Var.ordinal()]) {
                    case 1:
                    case 2:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    case 3:
                        (Build.VERSION.SDK_INT >= 28 ? ag0.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new w85(2), 500L);
                        o11Var.R.f(o11Var);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                    default:
                        throw new ke0();
                }
                z22 z22Var = (z22) this.T;
                if (z22Var != null) {
                    z22Var.d(d32Var, q22Var);
                    return;
                }
                return;
            case 1:
                if (q22Var == q22.ON_START) {
                    ((f32) this.S).f(this);
                    ((t65) this.T).v();
                    return;
                }
                return;
            default:
                za0 za0Var = (za0) this.T;
                c32 c32Var = (c32) this.S;
                HashMap map = za0Var.a;
                za0.a((List) map.get(q22Var), d32Var, q22Var, c32Var);
                za0.a((List) map.get(q22.ON_ANY), d32Var, q22Var, c32Var);
                return;
        }
    }

    public ir0(c32 c32Var) {
        this.R = 2;
        this.S = c32Var;
        bb0 bb0Var = bb0.c;
        Class<?> cls = c32Var.getClass();
        za0 za0Var = (za0) bb0Var.a.get(cls);
        this.T = za0Var == null ? bb0Var.a(cls, null) : za0Var;
    }
}

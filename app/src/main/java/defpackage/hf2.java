package defpackage;

import android.content.ComponentName;
import android.content.Context;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class hf2 {
    public final Context R;
    public final b11 S;
    public final sh T = new sh(this, 7);
    public ze1 U;
    public qe2 V;
    public boolean W;
    public if2 X;
    public boolean Y;

    public hf2(Context context, b11 b11Var) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        this.R = context;
        if (b11Var == null) {
            this.S = new b11(new ComponentName(context, getClass()), 15);
        } else {
            this.S = b11Var;
        }
    }

    public ff2 c(String str) {
        if (str != null) {
            return null;
        }
        throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
    }

    public abstract gf2 d(String str);

    public gf2 e(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return d(str);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    public abstract void f(qe2 qe2Var);

    public final void g(if2 if2Var) {
        vf2.b();
        if (this.X != if2Var) {
            this.X = if2Var;
            if (this.Y) {
                return;
            }
            this.Y = true;
            this.T.sendEmptyMessage(1);
        }
    }

    public final void h(qe2 qe2Var) {
        vf2.b();
        if (Objects.equals(this.V, qe2Var)) {
            return;
        }
        this.V = qe2Var;
        if (this.W) {
            return;
        }
        this.W = true;
        this.T.sendEmptyMessage(2);
    }
}

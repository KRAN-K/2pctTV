package defpackage;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.a;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class w44 extends ed1 {
    public final b5 L0;
    public final ze1 M0;
    public final HashSet N0;
    public w44 O0;
    public nk3 P0;
    public ed1 Q0;

    public w44() {
        b5 b5Var = new b5();
        this.M0 = new ze1(this, 23);
        this.N0 = new HashSet();
        this.L0 = b5Var;
    }

    @Override // defpackage.ed1
    public final void A() {
        this.t0 = true;
        this.L0.e();
    }

    public final void J(Context context, ud1 ud1Var) {
        w44 w44Var = this.O0;
        if (w44Var != null) {
            w44Var.N0.remove(this);
            this.O0 = null;
        }
        pk3 pk3Var = a.b(context).W;
        pk3Var.getClass();
        w44 w44VarD = pk3Var.d(ud1Var, null, pk3.e(context));
        this.O0 = w44VarD;
        if (equals(w44VarD)) {
            return;
        }
        this.O0.N0.add(this);
    }

    @Override // defpackage.ed1
    public final void r(Context context) {
        super.r(context);
        ed1 ed1Var = this;
        while (true) {
            ed1 ed1Var2 = ed1Var.l0;
            if (ed1Var2 == null) {
                break;
            } else {
                ed1Var = ed1Var2;
            }
        }
        ud1 ud1Var = ed1Var.i0;
        if (ud1Var == null) {
            Log.isLoggable("SupportRMFragment", 5);
            return;
        }
        try {
            J(h(), ud1Var);
        } catch (IllegalStateException unused) {
            Log.isLoggable("SupportRMFragment", 5);
        }
    }

    @Override // defpackage.ed1
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        ed1 ed1Var = this.l0;
        if (ed1Var == null) {
            ed1Var = this.Q0;
        }
        sb.append(ed1Var);
        sb.append("}");
        return sb.toString();
    }

    @Override // defpackage.ed1
    public final void u() {
        this.t0 = true;
        this.L0.a();
        w44 w44Var = this.O0;
        if (w44Var != null) {
            w44Var.N0.remove(this);
            this.O0 = null;
        }
    }

    @Override // defpackage.ed1
    public final void w() {
        this.t0 = true;
        this.Q0 = null;
        w44 w44Var = this.O0;
        if (w44Var != null) {
            w44Var.N0.remove(this);
            this.O0 = null;
        }
    }

    @Override // defpackage.ed1
    public final void z() {
        this.t0 = true;
        this.L0.b();
    }
}

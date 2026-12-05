package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class z75 implements xz, mu2 {
    public Object R;
    public Object S;
    public Object T;

    public /* synthetic */ z75(Object obj, Object obj2, Object obj3) {
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
    }

    @Override // defpackage.xz
    public Object D(wz wzVar) {
        lg5 lg5Var = (lg5) this.R;
        tf2 tf2Var = (tf2) this.S;
        tf2 tf2Var2 = (tf2) this.T;
        lg5Var.getClass();
        return Boolean.valueOf(lg5Var.b.post(new c50(lg5Var, tf2Var, tf2Var2, wzVar, 3, false)));
    }

    public Object a() {
        Object objRemoveLast;
        synchronized (this.S) {
            objRemoveLast = ((ArrayDeque) this.R).removeLast();
        }
        return objRemoveLast;
    }

    public void b(ws1 ws1Var) {
        Object objA;
        rs1 rs1VarD = ws1Var.D();
        s10 s10Var = rs1VarD instanceof t10 ? ((t10) rs1VarD).a : null;
        if ((s10Var.i() != q10.W && s10Var.i() != q10.U) || s10Var.e() != p10.V || s10Var.c() != r10.U) {
            ((ca4) this.T).getClass();
            ws1Var.close();
            return;
        }
        synchronized (this.S) {
            try {
                objA = ((ArrayDeque) this.R).size() >= 3 ? a() : null;
                ((ArrayDeque) this.R).addFirst(ws1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((ca4) this.T) == null || objA == null) {
            return;
        }
        ((ws1) objA).close();
    }

    public void c(int i, String str, String str2) {
        ((HashMap) this.R).put(str, str2);
        ((HashMap) this.S).put(str2, str);
        ((HashMap) this.T).put(str, Integer.valueOf(i));
    }

    @Override // defpackage.mu2
    public void onComplete(g94 g94Var) {
        ((ui3) this.R).removeCallbacksAndMessages(null);
        i94 i94Var = (i94) this.S;
        if (g94Var.l()) {
            i94Var.d(g94Var.j());
        } else {
            if (((pi6) g94Var).d) {
                ((eg5) this.T).a.p(null);
                return;
            }
            Exception excI = g94Var.i();
            excI.getClass();
            i94Var.c(excI);
        }
    }
}

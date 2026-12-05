package defpackage;

import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n24 extends w41 {
    public static final rt0 e = new rt0(new r80(8));
    public final boolean d;

    public n24(e51 e51Var) {
        super(e51Var);
        boolean z = false;
        if (e51Var instanceof od0) {
            ArrayList arrayList = ((od0) e51Var).a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e51 e51Var2 = (e51) obj;
                if ((e51Var2 instanceof q24) || (e51Var2 instanceof p24)) {
                    z = true;
                    break;
                }
            }
        }
        this.d = z;
    }

    @Override // defpackage.e51
    public final int a() {
        return ((e51) this.b).a() * 10;
    }

    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        e51 e51Var = (e51) this.b;
        if (this.d) {
            c11 c11Var3 = (c11) c11Var2.R;
            for (c11 c11VarT = c11Var3 != null ? c11Var3.T() : c11Var2; c11VarT != null; c11VarT = c11VarT.W()) {
                if (c11VarT != c11Var2 && e51Var.b(c11Var2, c11VarT)) {
                    return true;
                }
            }
        }
        rt0 rt0Var = e;
        sq2 sq2Var = (sq2) rt0Var.h();
        if (sq2Var.W.isInstance(c11Var2)) {
            sq2Var.S = c11Var2;
        }
        sq2Var.T = c11Var2;
        sq2Var.U = c11Var2;
        sq2Var.R = c11Var2;
        sq2Var.V = c11Var2.E();
        while (sq2Var.hasNext()) {
            try {
                sq2Var.a();
                rq2 rq2Var = sq2Var.S;
                if (rq2Var == null) {
                    throw new NoSuchElementException();
                }
                sq2Var.U = sq2Var.T;
                sq2Var.T = rq2Var;
                sq2Var.V = rq2Var.E();
                sq2Var.S = null;
                c11 c11Var4 = (c11) rq2Var;
                if (c11Var4 != c11Var2 && e51Var.b(c11Var2, c11Var4)) {
                    rt0Var.D(sq2Var);
                    return true;
                }
            } catch (Throwable th) {
                rt0Var.D(sq2Var);
                throw th;
            }
        }
        rt0Var.D(sq2Var);
        return false;
    }

    public final String toString() {
        return String.format(":has(%s)", (e51) this.b);
    }
}

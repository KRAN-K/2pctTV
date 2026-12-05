package defpackage;

import android.net.NetworkCapabilities;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uo5 extends gq5 {
    public final qk5 h;
    public final long i;
    public final long j;

    public uo5(sm5 sm5Var, sb6 sb6Var, int i, qk5 qk5Var, long j, long j2) {
        super(sm5Var, "X9PgbTHLX0FFxbl3gdPDuVwcglfXy5CDrzo8siaVNaH+OIJ6JI34Wu3QK5rLega4", "JLulXGPEHVwHK+0FG96HP9my+NvwpTQbwIaIZrjn9OU=", sb6Var, i, 11);
        this.h = qk5Var;
        this.i = j;
        this.j = j2;
    }

    @Override // defpackage.gq5
    public final void a() {
        qk5 qk5Var = this.h;
        if (qk5Var != null) {
            String str = (String) this.e.invoke(null, (NetworkCapabilities) qk5Var.S, Long.valueOf(this.i), Long.valueOf(this.j));
            mk5 mk5Var = new mk5();
            HashMap mapI = di5.i(str);
            if (mapI != null) {
                mk5Var.c = (Long) mapI.get(0);
                mk5Var.d = (Long) mapI.get(1);
                mk5Var.e = (Long) mapI.get(2);
            }
            synchronized (this.d) {
                try {
                    sb6 sb6Var = this.d;
                    long jLongValue = mk5Var.c.longValue();
                    if (sb6Var.T) {
                        sb6Var.h();
                        sb6Var.T = false;
                    }
                    uc5.k0((uc5) sb6Var.S, jLongValue);
                    if (((Long) mk5Var.d).longValue() >= 0) {
                        sb6 sb6Var2 = this.d;
                        long jLongValue2 = ((Long) mk5Var.d).longValue();
                        if (sb6Var2.T) {
                            sb6Var2.h();
                            sb6Var2.T = false;
                        }
                        uc5.L((uc5) sb6Var2.S, jLongValue2);
                    }
                    if (((Long) mk5Var.e).longValue() >= 0) {
                        sb6 sb6Var3 = this.d;
                        long jLongValue3 = ((Long) mk5Var.e).longValue();
                        if (sb6Var3.T) {
                            sb6Var3.h();
                            sb6Var3.T = false;
                        }
                        uc5.N((uc5) sb6Var3.S, jLongValue3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}

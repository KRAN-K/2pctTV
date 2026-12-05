package defpackage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class m30 {
    public final StringBuilder a = new StringBuilder();
    public final Object b;
    public int c;
    public final kj4 d;
    public final HashMap e;
    public int f;

    public m30(kj4 kj4Var) {
        Object obj = new Object();
        this.b = obj;
        this.e = new HashMap();
        this.c = 1;
        synchronized (obj) {
            this.d = kj4Var;
            this.f = this.c;
        }
    }

    public static void c(x00 x00Var, w20 w20Var) {
        if (j96.a()) {
            j96.b(w20Var.ordinal(), "CX:State[" + x00Var + "]");
        }
    }

    public final l30 a(String str) {
        HashMap map = this.e;
        for (k10 k10Var : map.keySet()) {
            if (str.equals(k10Var.a().b())) {
                return (l30) map.get(k10Var);
            }
        }
        return null;
    }

    public final void b() {
        boolean zE = ej5.e("CameraStateRegistry");
        StringBuilder sb = this.a;
        if (zE) {
            sb.setLength(0);
            sb.append("Recalculating open cameras:\n");
            sb.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            sb.append("-------------------------------------------------------------------\n");
        }
        int i = 0;
        for (Map.Entry entry : this.e.entrySet()) {
            if (ej5.e("CameraStateRegistry")) {
                sb.append(String.format(Locale.US, "%-45s%-22s\n", ((k10) entry.getKey()).toString(), ((l30) entry.getValue()).a != null ? ((l30) entry.getValue()).a.toString() : "UNKNOWN"));
            }
            w20 w20Var = ((l30) entry.getValue()).a;
            if (w20Var != null && w20Var.R) {
                i++;
            }
        }
        if (ej5.e("CameraStateRegistry")) {
            sb.append("-------------------------------------------------------------------\n");
            Locale locale = Locale.US;
            sb.append("Open count: " + i + " (Max allowed: " + this.c + ")");
            ej5.a("CameraStateRegistry");
        }
        this.f = Math.max(this.c - i, 0);
    }

    public final boolean d(x00 x00Var) {
        boolean z;
        synchronized (this.b) {
            try {
                l30 l30Var = (l30) this.e.get(x00Var);
                n26.e(l30Var, "Camera must first be registered with registerCamera()");
                z = true;
                if (ej5.e("CameraStateRegistry")) {
                    this.a.setLength(0);
                    StringBuilder sb = this.a;
                    Locale locale = Locale.US;
                    int i = this.f;
                    w20 w20Var = l30Var.a;
                    boolean z2 = w20Var != null && w20Var.R;
                    sb.append("tryOpenCamera(" + x00Var + ") [Available Cameras: " + i + ", Already Open: " + z2 + " (Previous state: " + l30Var.a + ")]");
                }
                if (this.f > 0) {
                    w20 w20Var2 = w20.OPENING;
                    l30Var.a = w20Var2;
                    c(x00Var, w20Var2);
                } else {
                    w20 w20Var3 = l30Var.a;
                    if (w20Var3 != null && w20Var3.R) {
                        w20 w20Var4 = w20.OPENING;
                        l30Var.a = w20Var4;
                        c(x00Var, w20Var4);
                    } else {
                        z = false;
                    }
                }
                if (ej5.e("CameraStateRegistry")) {
                    StringBuilder sb2 = this.a;
                    Locale locale2 = Locale.US;
                    sb2.append(" --> ".concat(z ? "SUCCESS" : "FAIL"));
                    ej5.a("CameraStateRegistry");
                }
                if (z) {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean e(String str, String str2) {
        synchronized (this.b) {
            try {
                boolean z = true;
                if (this.d.S != 2) {
                    return true;
                }
                l30 l30VarA = a(str);
                w20 w20Var = l30VarA != null ? l30VarA.a : null;
                l30 l30VarA2 = str2 != null ? a(str2) : null;
                w20 w20Var2 = l30VarA2 != null ? l30VarA2.a : null;
                w20 w20Var3 = w20.OPEN;
                boolean z2 = w20Var3.equals(w20Var) || w20.CONFIGURED.equals(w20Var);
                boolean z3 = w20Var3.equals(w20Var2) || w20.CONFIGURED.equals(w20Var2);
                if (!z2 || !z3) {
                    z = false;
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

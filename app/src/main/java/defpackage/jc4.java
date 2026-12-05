package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jc4 {
    public static final jc4 a = new jc4();
    public static final f74 b = di5.e(ic4.S);
    public static final f74 c = di5.e(ic4.T);
    public static final gc4 d = new gc4();
    public static final gc4 e = new gc4();
    public static final ye1 f = new ye1(64, 0.75f, true, 2);
    public static final Set g = cu3.i("movie", "tvSeries", "tvMiniSeries", "tvMovie");

    public static final String a(String str, boolean z) {
        wl3 wl3Var;
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        if (z) {
            ck3Var.d("User-Agent", (String) c.getValue());
        }
        ul3 ul3VarG = ((ut2) b.getValue()).b(ck3Var.b()).g();
        try {
            String strQ = null;
            if (ul3VarG.f() && (wl3Var = ul3VarG.X) != null) {
                strQ = wl3Var.q();
            }
            ul3VarG.close();
            return strQ;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(ul3VarG, th);
                throw th2;
            }
        }
    }
}

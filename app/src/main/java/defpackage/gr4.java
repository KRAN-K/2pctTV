package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gr4 {
    public final String a;
    public final gm4 b;
    public final String c;
    public final List d;
    public final v54 e;
    public final ArrayList f;
    public boolean g;
    public tz3 h;
    public rq4 i;
    public vs4 j;

    /* JADX WARN: Multi-variable type inference failed */
    public gr4(String str, gm4 gm4Var, String str2, List list, rf1 rf1Var, int i) {
        gm4Var = (i & 4) != 0 ? null : gm4Var;
        str2 = (i & 8) != 0 ? "" : str2;
        list = (i & 16) != 0 ? null : list;
        xv1.f(str, "title");
        xv1.f(str2, "kind");
        this.a = str;
        this.b = gm4Var;
        this.c = str2;
        this.d = list;
        this.e = (v54) rf1Var;
        this.f = new ArrayList();
    }
}

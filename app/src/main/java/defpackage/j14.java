package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j14 implements gt3 {
    public final /* synthetic */ k14 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ xv4 d;
    public final /* synthetic */ nm e;
    public final /* synthetic */ nm f;

    public /* synthetic */ j14(k14 k14Var, String str, String str2, xv4 xv4Var, nm nmVar, nm nmVar2) {
        this.a = k14Var;
        this.b = str;
        this.c = str2;
        this.d = xv4Var;
        this.e = nmVar;
        this.f = nmVar2;
    }

    @Override // defpackage.gt3
    public final void a(it3 it3Var) {
        k14 k14Var = this.a;
        if (k14Var.b() == null) {
            return;
        }
        k14Var.B();
        k14Var.A(k14Var.C(this.b, this.c, this.d, this.e, this.f));
        k14Var.n();
        v15 v15Var = k14Var.p;
        v15Var.getClass();
        a96.a();
        Iterator it = v15Var.R.iterator();
        while (it.hasNext()) {
            v15Var.b((uv4) it.next());
        }
    }
}

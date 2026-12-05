package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ki4 extends qc6 {
    public final /* synthetic */ int a;
    public boolean b;
    public int c;
    public final /* synthetic */ Object d;

    public ki4(li4 li4Var, int i) {
        this.a = 0;
        this.d = li4Var;
        this.c = i;
        this.b = false;
    }

    @Override // defpackage.qc6, defpackage.h15
    public void a() {
        switch (this.a) {
            case 0:
                this.b = true;
                break;
        }
    }

    @Override // defpackage.qc6, defpackage.h15
    public final void b() {
        switch (this.a) {
            case 0:
                ((li4) this.d).a.setVisibility(0);
                break;
            default:
                if (!this.b) {
                    this.b = true;
                    h15 h15Var = ((g15) this.d).d;
                    if (h15Var != null) {
                        h15Var.b();
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.h15
    public final void c() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    ((li4) this.d).a.setVisibility(this.c);
                }
                break;
            default:
                int i = this.c + 1;
                this.c = i;
                g15 g15Var = (g15) this.d;
                if (i == g15Var.a.size()) {
                    h15 h15Var = g15Var.d;
                    if (h15Var != null) {
                        h15Var.c();
                    }
                    this.c = 0;
                    this.b = false;
                    g15Var.e = false;
                }
                break;
        }
    }

    public ki4(g15 g15Var) {
        this.a = 1;
        this.d = g15Var;
        this.b = false;
        this.c = 0;
    }
}

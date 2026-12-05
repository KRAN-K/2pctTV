package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f22 extends rq2 {
    public Object U;

    public f22(String str) {
        qw4.h(str);
        this.U = str;
    }

    public final String M() {
        return h(z());
    }

    public final void N() {
        Object obj = this.U;
        if (obj instanceof qi) {
            return;
        }
        qi qiVar = new qi();
        this.U = qiVar;
        qiVar.r(z(), (String) obj);
    }

    @Override // defpackage.rq2
    public final String e(String str) {
        N();
        return super.e(str);
    }

    @Override // defpackage.rq2
    public final String h(String str) {
        if (this.U instanceof qi) {
            return super.h(str);
        }
        return z().equals(str) ? (String) this.U : "";
    }

    @Override // defpackage.rq2
    public final void i(String str, String str2) {
        if (!(this.U instanceof qi) && str.equals(z())) {
            this.U = str2;
        } else {
            N();
            super.i(str, str2);
        }
    }

    @Override // defpackage.rq2
    public final qi j() {
        N();
        return (qi) this.U;
    }

    @Override // defpackage.rq2
    public final String l() {
        rq2 rq2Var = this.R;
        return rq2Var != null ? rq2Var.l() : "";
    }

    @Override // defpackage.rq2
    public final int n() {
        return 0;
    }

    @Override // defpackage.rq2
    public final rq2 p(rq2 rq2Var) {
        f22 f22Var = (f22) super.p(rq2Var);
        Object obj = this.U;
        if (obj instanceof qi) {
            f22Var.U = ((qi) obj).clone();
        }
        return f22Var;
    }

    @Override // defpackage.rq2
    public final List s() {
        return rq2.T;
    }

    @Override // defpackage.rq2
    public final boolean v() {
        return this.U instanceof qi;
    }

    @Override // defpackage.rq2
    public final rq2 r() {
        return this;
    }

    @Override // defpackage.rq2
    public final void q(String str) {
    }
}

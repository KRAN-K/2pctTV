package defpackage;

import java.nio.charset.Charset;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bx0 extends c11 {
    public static final v41 f0 = new v41("title", 9, false);
    public ax0 b0;
    public mx2 c0;
    public int d0;
    public final String e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx0(String str, String str2) {
        super(w84.b("#root", y06.b("#root"), str, lx2.c), str2, null);
        HashMap map = w84.b0;
        ax0 ax0Var = new ax0();
        ax0Var.R = f41.base;
        ax0Var.S = kn0.b;
        ax0Var.T = true;
        ax0Var.U = 1;
        ax0Var.V = 30;
        ax0Var.W = 1;
        this.b0 = ax0Var;
        this.d0 = 1;
        this.e0 = str2;
        this.c0 = new mx2(new pn1());
    }

    @Override // defpackage.rq2
    public final String B() {
        return V();
    }

    public final c11 e0() {
        c11 c11VarT = T();
        while (true) {
            if (c11VarT == null) {
                c11VarT = N("html");
                break;
            }
            if (c11VarT.x("html")) {
                break;
            }
            c11VarT = c11VarT.W();
        }
        for (c11 c11VarT2 = c11VarT.T(); c11VarT2 != null; c11VarT2 = c11VarT2.W()) {
            if (c11VarT2.x("body") || c11VarT2.x("frameset")) {
                return c11VarT2;
            }
        }
        return c11VarT.N("body");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    public final void f0(Charset charset) {
        g75 g75Var;
        ax0 ax0Var = this.b0;
        ax0Var.S = charset;
        int i = ax0Var.W;
        if (i == 1) {
            c11 c11VarB0 = b0("meta[charset]");
            if (c11VarB0 != null) {
                c11VarB0.i("charset", this.b0.S.displayName());
            } else {
                h0().N("meta").i("charset", this.b0.S.displayName());
            }
            a0("meta[name=charset]").h();
            return;
        }
        if (i == 2) {
            rq2 rq2VarT = t();
            if (rq2VarT instanceof g75) {
                g75Var = (g75) rq2VarT;
                if (!g75Var.M().equals("xml")) {
                    g75Var = new g75("xml", false);
                    g(0, g75Var);
                }
            } else {
                g75Var = new g75("xml", false);
                g(0, g75Var);
            }
            g75Var.i("version", "1.0");
            g75Var.i("encoding", this.b0.S.displayName());
        }
    }

    @Override // defpackage.c11, defpackage.rq2
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final bx0 o() {
        bx0 bx0Var = (bx0) super.o();
        bx0Var.b0 = this.b0.clone();
        bx0Var.c0 = this.c0.clone();
        return bx0Var;
    }

    public final c11 h0() {
        c11 c11VarT = T();
        while (true) {
            if (c11VarT == null) {
                c11VarT = N("html");
                break;
            }
            if (c11VarT.x("html")) {
                break;
            }
            c11VarT = c11VarT.W();
        }
        for (c11 c11VarT2 = c11VarT.T(); c11VarT2 != null; c11VarT2 = c11VarT2.W()) {
            if (c11VarT2.x("head")) {
                return c11VarT2;
            }
        }
        c11 c11Var = new c11(w84.b("head", y06.b("head"), c11VarT.U.T, u06.a(c11VarT).T), c11VarT.l(), null);
        c11VarT.g(0, c11Var);
        return c11Var;
    }

    public final String i0() {
        c11 c11Var = (c11) w66.c(f0, h0()).findFirst().orElse(null);
        if (c11Var == null) {
            return "";
        }
        String strD0 = c11Var.d0();
        StringBuilder sbB = a24.b();
        a24.a(strD0, sbB, false);
        return a24.i(sbB).trim();
    }

    @Override // defpackage.c11, defpackage.rq2
    public final String z() {
        return "#document";
    }

    public bx0() {
        this("http://www.w3.org/1999/xhtml", "");
    }
}

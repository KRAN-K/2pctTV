package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vo1 implements u51 {
    public final ut2 a;
    public final ig3 b;
    public final rx c;
    public final qx d;
    public int e;
    public final c90 f;
    public sk1 g;

    public vo1(ut2 ut2Var, ig3 ig3Var, cg3 cg3Var, bg3 bg3Var) {
        xv1.f(cg3Var, "source");
        xv1.f(bg3Var, "sink");
        this.a = ut2Var;
        this.b = ig3Var;
        this.c = cg3Var;
        this.d = bg3Var;
        this.f = new c90(cg3Var);
    }

    @Override // defpackage.u51
    public final rx3 a(ul3 ul3Var) {
        if (!up1.a(ul3Var)) {
            return i(0L);
        }
        String strD = ul3Var.W.d("Transfer-Encoding");
        if (strD == null) {
            strD = null;
        }
        if ("chunked".equalsIgnoreCase(strD)) {
            cq1 cq1Var = ul3Var.R.a;
            if (this.e == 4) {
                this.e = 5;
                return new ro1(this, cq1Var);
            }
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        long j = kw4.j(ul3Var);
        if (j != -1) {
            return i(j);
        }
        if (this.e == 4) {
            this.e = 5;
            this.b.k();
            return new uo1(this);
        }
        throw new IllegalStateException(("state: " + this.e).toString());
    }

    @Override // defpackage.u51
    public final void b(dk3 dk3Var) {
        xv1.f(dk3Var, "request");
        Proxy.Type type = this.b.b.b.type();
        xv1.e(type, "connection.route().proxy.type()");
        StringBuilder sb = new StringBuilder();
        sb.append(dk3Var.b);
        sb.append(' ');
        cq1 cq1Var = dk3Var.a;
        if (cq1Var.j || type != Proxy.Type.HTTP) {
            String strB = cq1Var.b();
            String strD = cq1Var.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(cq1Var);
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        xv1.e(string, "StringBuilder().apply(builderAction).toString()");
        j(dk3Var.c, string);
    }

    @Override // defpackage.u51
    public final void c() {
        this.d.flush();
    }

    @Override // defpackage.u51
    public final void cancel() {
        Socket socket = this.b.c;
        if (socket != null) {
            kw4.e(socket);
        }
    }

    @Override // defpackage.u51
    public final long d(ul3 ul3Var) {
        if (!up1.a(ul3Var)) {
            return 0L;
        }
        String strD = ul3Var.W.d("Transfer-Encoding");
        if (strD == null) {
            strD = null;
        }
        if ("chunked".equalsIgnoreCase(strD)) {
            return -1L;
        }
        return kw4.j(ul3Var);
    }

    @Override // defpackage.u51
    public final kw3 e(dk3 dk3Var, long j) {
        xv1.f(dk3Var, "request");
        if ("chunked".equalsIgnoreCase(dk3Var.a("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = 2;
                return new qo1(this);
            }
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.e == 1) {
            this.e = 2;
            return new to1(this);
        }
        throw new IllegalStateException(("state: " + this.e).toString());
    }

    @Override // defpackage.u51
    public final sl3 f(boolean z) {
        c90 c90Var = this.f;
        int i = this.e;
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        try {
            String strO = ((rx) c90Var.T).o(c90Var.S);
            c90Var.S -= (long) strO.length();
            ne1 ne1VarA = e76.a(strO);
            int i2 = ne1VarA.S;
            sl3 sl3Var = new sl3();
            sl3Var.b = (ed3) ne1VarA.T;
            sl3Var.c = i2;
            sl3Var.d = (String) ne1VarA.U;
            rk1 rk1Var = new rk1();
            while (true) {
                String strO2 = ((rx) c90Var.T).o(c90Var.S);
                c90Var.S -= (long) strO2.length();
                if (strO2.length() == 0) {
                    break;
                }
                rk1Var.b(strO2);
            }
            sl3Var.c(rk1Var.e());
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.e = 3;
                return sl3Var;
            }
            if (102 > i2 || i2 >= 200) {
                this.e = 4;
                return sl3Var;
            }
            this.e = 3;
            return sl3Var;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.b.b.a.h.i()), e);
        }
    }

    @Override // defpackage.u51
    public final ig3 g() {
        return this.b;
    }

    @Override // defpackage.u51
    public final void h() {
        this.d.flush();
    }

    public final so1 i(long j) {
        if (this.e == 4) {
            this.e = 5;
            return new so1(this, j);
        }
        throw new IllegalStateException(("state: " + this.e).toString());
    }

    public final void j(sk1 sk1Var, String str) {
        xv1.f(str, "requestLine");
        if (this.e != 0) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        qx qxVar = this.d;
        qxVar.w(str).w("\r\n");
        int size = sk1Var.size();
        for (int i = 0; i < size; i++) {
            qxVar.w(sk1Var.e(i)).w(": ").w(sk1Var.h(i)).w("\r\n");
        }
        qxVar.w("\r\n");
        this.e = 1;
    }
}

package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gn implements u71 {
    public final /* synthetic */ int a;
    public final jx2 b;
    public final cw3 c;

    public gn(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new jx2(4);
                this.c = new cw3(-1, -1, "image/heif");
                break;
            case 2:
                this.b = new jx2(4);
                this.c = new cw3(-1, -1, "image/webp");
                break;
            default:
                this.b = new jx2(4);
                this.c = new cw3(-1, -1, "image/avif");
                break;
        }
    }

    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c.d(v71Var, za1Var);
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) throws EOFException, InterruptedIOException {
        switch (this.a) {
            case 0:
                mq0 mq0Var = (mq0) v71Var;
                mq0Var.a(4, false);
                jx2 jx2Var = this.b;
                jx2Var.D(4);
                mq0Var.j(jx2Var.a, 0, 4, false);
                if (jx2Var.w() != 1718909296) {
                    return false;
                }
                jx2Var.D(4);
                mq0Var.j(jx2Var.a, 0, 4, false);
                return jx2Var.w() == ((long) 1635150182);
            case 1:
                mq0 mq0Var2 = (mq0) v71Var;
                mq0Var2.a(4, false);
                jx2 jx2Var2 = this.b;
                jx2Var2.D(4);
                mq0Var2.j(jx2Var2.a, 0, 4, false);
                if (jx2Var2.w() != 1718909296) {
                    return false;
                }
                jx2Var2.D(4);
                mq0Var2.j(jx2Var2.a, 0, 4, false);
                return jx2Var2.w() == ((long) 1751476579);
            default:
                jx2 jx2Var3 = this.b;
                jx2Var3.D(4);
                mq0 mq0Var3 = (mq0) v71Var;
                mq0Var3.j(jx2Var3.a, 0, 4, false);
                if (jx2Var3.w() != 1380533830) {
                    return false;
                }
                mq0Var3.a(4, false);
                jx2Var3.D(4);
                mq0Var3.j(jx2Var3.a, 0, 4, false);
                return jx2Var3.w() == 1464156752;
        }
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        switch (this.a) {
            case 0:
                this.c.g(j, j2);
                break;
            case 1:
                this.c.g(j, j2);
                break;
            default:
                this.c.g(j, j2);
                break;
        }
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        switch (this.a) {
            case 0:
                this.c.l(w71Var);
                break;
            case 1:
                this.c.l(w71Var);
                break;
            default:
                this.c.l(w71Var);
                break;
        }
    }

    @Override // defpackage.u71
    public final void release() {
        int i = this.a;
    }

    private final void a() {
    }

    private final void c() {
    }

    private final void e() {
    }
}

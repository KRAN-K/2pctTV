package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ox1 implements u71 {
    public w71 b;
    public int c;
    public int d;
    public int e;
    public wm2 g;
    public v71 h;
    public c90 i;
    public gn2 j;
    public final jx2 a = new jx2(6);
    public long f = -1;

    public final void a() {
        w71 w71Var = this.b;
        w71Var.getClass();
        w71Var.r();
        this.b.A(new cn(-9223372036854775807L));
        this.c = 6;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0100  */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        String strP;
        c90 c90VarD;
        dj3 dj3Var;
        int i;
        wm2 wm2Var;
        long j;
        int i2 = this.c;
        jx2 jx2Var = this.a;
        if (i2 == 0) {
            jx2Var.D(2);
            v71Var.readFully(jx2Var.a, 0, 2);
            int iA = jx2Var.A();
            this.d = iA;
            if (iA == 65498) {
                if (this.f != -1) {
                    this.c = 4;
                    return 0;
                }
                a();
                return 0;
            }
            if ((iA < 65488 || iA > 65497) && iA != 65281) {
                this.c = 1;
            }
            return 0;
        }
        if (i2 == 1) {
            jx2Var.D(2);
            v71Var.readFully(jx2Var.a, 0, 2);
            this.e = jx2Var.A() - 2;
            this.c = 2;
            return 0;
        }
        if (i2 != 2) {
            if (i2 != 4) {
                if (i2 != 5) {
                    if (i2 == 6) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                if (this.i == null || v71Var != this.h) {
                    this.h = v71Var;
                    this.i = new c90(v71Var, this.f);
                }
                gn2 gn2Var = this.j;
                gn2Var.getClass();
                int iD = gn2Var.d(this.i, za1Var);
                if (iD == 1) {
                    za1Var.a += this.f;
                }
                return iD;
            }
            long position = v71Var.getPosition();
            long j2 = this.f;
            if (position != j2) {
                za1Var.a = j2;
                return 1;
            }
            if (!v71Var.j(jx2Var.a, 0, 1, true)) {
                a();
                return 0;
            }
            v71Var.q();
            if (this.j == null) {
                this.j = new gn2(o34.B, 8);
            }
            c90 c90Var = new c90(v71Var, this.f);
            this.i = c90Var;
            if (!this.j.f(c90Var)) {
                a();
                return 0;
            }
            gn2 gn2Var2 = this.j;
            long j3 = this.f;
            w71 w71Var = this.b;
            w71Var.getClass();
            gn2Var2.l(new c90(j3, w71Var, 6));
            wm2 wm2Var2 = this.g;
            wm2Var2.getClass();
            w71 w71Var2 = this.b;
            w71Var2.getClass();
            dj4 dj4VarZ = w71Var2.z(1024, 4);
            lc1 lc1Var = new lc1();
            lc1Var.k = nl2.n("image/jpeg");
            lc1Var.j = new zk2(wm2Var2);
            cd2.x(lc1Var, dj4VarZ);
            this.c = 5;
            return 0;
        }
        if (this.d == 65505) {
            jx2 jx2Var2 = new jx2(this.e);
            v71Var.readFully(jx2Var2.a, 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(jx2Var2.p()) && (strP = jx2Var2.p()) != null) {
                long length = v71Var.getLength();
                if (length == -1) {
                    wm2Var = null;
                } else {
                    try {
                        c90VarD = m06.d(strP);
                    } catch (NumberFormatException | nx2 | XmlPullParserException unused) {
                        qi5.g("Ignoring unexpected XMP metadata");
                        c90VarD = null;
                    }
                    if (c90VarD != null && (i = (dj3Var = (dj3) c90VarD.T).U) >= 2) {
                        int i3 = i - 1;
                        long j4 = -1;
                        long j5 = -1;
                        long j6 = -1;
                        long j7 = -1;
                        boolean z = false;
                        while (i3 >= 0) {
                            vm2 vm2Var = (vm2) dj3Var.get(i3);
                            boolean zEquals = "video/mp4".equals(vm2Var.a) | z;
                            if (i3 == 0) {
                                length -= vm2Var.c;
                                j = 0;
                            } else {
                                j = length - vm2Var.b;
                            }
                            long j8 = j;
                            long j9 = length;
                            length = j8;
                            if (zEquals && length != j9) {
                                j7 = j9 - length;
                                j6 = length;
                                zEquals = false;
                            }
                            if (i3 == 0) {
                                j4 = length;
                                j5 = j9;
                            }
                            i3--;
                            z = zEquals;
                        }
                        if (j6 == -1 || j7 == -1 || j4 == -1 || j5 == -1) {
                            wm2Var = null;
                        } else {
                            wm2Var = new wm2(j4, j5, c90VarD.S, j6, j7);
                        }
                    } else {
                        wm2Var = null;
                    }
                }
                this.g = wm2Var;
                if (wm2Var != null) {
                    this.f = wm2Var.U;
                }
            }
        } else {
            v71Var.s(this.e);
        }
        this.c = 0;
        return 0;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) throws EOFException, InterruptedIOException {
        mq0 mq0Var = (mq0) v71Var;
        jx2 jx2Var = this.a;
        jx2Var.D(2);
        mq0Var.j(jx2Var.a, 0, 2, false);
        if (jx2Var.A() == 65496) {
            jx2Var.D(2);
            mq0Var.j(jx2Var.a, 0, 2, false);
            int iA = jx2Var.A();
            this.d = iA;
            if (iA == 65504) {
                jx2Var.D(2);
                mq0Var.j(jx2Var.a, 0, 2, false);
                mq0Var.a(jx2Var.A() - 2, false);
                jx2Var.D(2);
                mq0Var.j(jx2Var.a, 0, 2, false);
                this.d = jx2Var.A();
            }
            if (this.d == 65505) {
                mq0Var.a(2, false);
                jx2Var.D(6);
                mq0Var.j(jx2Var.a, 0, 6, false);
                if (jx2Var.w() == 1165519206 && jx2Var.A() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        if (j == 0) {
            this.c = 0;
            this.j = null;
        } else if (this.c == 5) {
            gn2 gn2Var = this.j;
            gn2Var.getClass();
            gn2Var.g(j, j2);
        }
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.b = w71Var;
    }

    @Override // defpackage.u71
    public final void release() {
        gn2 gn2Var = this.j;
        if (gn2Var != null) {
            gn2Var.getClass();
        }
    }
}

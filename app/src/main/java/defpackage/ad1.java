package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ad1 extends sb4 {
    public sb4 e;

    public ad1(sb4 sb4Var) {
        xv1.f(sb4Var, "delegate");
        this.e = sb4Var;
    }

    @Override // defpackage.sb4
    public final sb4 a() {
        return this.e.a();
    }

    @Override // defpackage.sb4
    public final sb4 b() {
        return this.e.b();
    }

    @Override // defpackage.sb4
    public final long c() {
        return this.e.c();
    }

    @Override // defpackage.sb4
    public final sb4 d(long j) {
        return this.e.d(j);
    }

    @Override // defpackage.sb4
    public final boolean e() {
        return this.e.e();
    }

    @Override // defpackage.sb4
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // defpackage.sb4
    public final sb4 g(long j, TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        xv1.f(timeUnit2, "unit");
        return this.e.g(j, timeUnit2);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zj3 extends bk3 implements km0 {
    public final er3 Y;

    public zj3(mc1 mc1Var, st1 st1Var, er3 er3Var, ArrayList arrayList, List list, List list2) {
        super(mc1Var, st1Var, er3Var, arrayList, list, list2);
        this.Y = er3Var;
    }

    @Override // defpackage.km0
    public final long B(long j, long j2) {
        return this.Y.b(j, j2);
    }

    @Override // defpackage.km0
    public final long a(long j) {
        return this.Y.g(j);
    }

    @Override // defpackage.bk3
    public final String b() {
        return null;
    }

    @Override // defpackage.km0
    public final long c(long j, long j2) {
        return this.Y.e(j, j2);
    }

    @Override // defpackage.bk3
    public final sf3 e() {
        return null;
    }

    @Override // defpackage.km0
    public final long g(long j, long j2) {
        return this.Y.c(j, j2);
    }

    @Override // defpackage.km0
    public final long h(long j, long j2) {
        er3 er3Var = this.Y;
        if (er3Var.f != null) {
            return -9223372036854775807L;
        }
        long jB = er3Var.b(j, j2) + er3Var.c(j, j2);
        return (er3Var.e(jB, j) + er3Var.g(jB)) - er3Var.i;
    }

    @Override // defpackage.km0
    public final sf3 i(long j) {
        return this.Y.h(this, j);
    }

    @Override // defpackage.km0
    public final long p(long j, long j2) {
        return this.Y.f(j, j2);
    }

    @Override // defpackage.km0
    public final boolean u() {
        return this.Y.i();
    }

    @Override // defpackage.km0
    public final long v() {
        return this.Y.d;
    }

    @Override // defpackage.km0
    public final long y(long j) {
        return this.Y.d(j);
    }

    @Override // defpackage.bk3
    public final km0 d() {
        return this;
    }
}

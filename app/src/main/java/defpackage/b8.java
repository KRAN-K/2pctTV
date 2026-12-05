package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b8 implements s10 {
    public final Object R;
    public final long S;
    public final Object T;

    public /* synthetic */ b8(Object obj, long j, Object obj2) {
        this.R = obj;
        this.T = obj2;
        this.S = j;
    }

    @Override // defpackage.s10
    public x84 a() {
        return (x84) this.T;
    }

    @Override // defpackage.s10
    public long b() {
        s10 s10Var = (s10) this.R;
        if (s10Var != null) {
            return s10Var.b();
        }
        long j = this.S;
        if (j != -1) {
            return j;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // defpackage.s10
    public r10 c() {
        s10 s10Var = (s10) this.R;
        return s10Var != null ? s10Var.c() : r10.R;
    }

    @Override // defpackage.s10
    public p10 e() {
        s10 s10Var = (s10) this.R;
        return s10Var != null ? s10Var.e() : p10.R;
    }

    @Override // defpackage.s10
    public q10 i() {
        s10 s10Var = (s10) this.R;
        return s10Var != null ? s10Var.i() : q10.R;
    }

    public b8(String str, long j, LinkedHashMap linkedHashMap) {
        this.R = str;
        this.S = j;
        this.T = linkedHashMap;
    }
}

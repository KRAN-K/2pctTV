package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class em0 implements b62 {
    public final /* synthetic */ jm0 a;

    @Override // defpackage.b62
    public void a() throws IOException {
        jm0 jm0Var = this.a;
        jm0Var.k0.a();
        am0 am0Var = jm0Var.m0;
        if (am0Var != null) {
            throw am0Var;
        }
    }

    public void b() {
        long j;
        jm0 jm0Var = this.a;
        synchronized (ck5.b) {
            try {
                j = ck5.c ? ck5.d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        jm0Var.v0 = j;
        jm0Var.q(true);
    }
}

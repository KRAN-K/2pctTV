package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ep1 extends f94 {
    public final /* synthetic */ fp1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep1(String str, fp1 fp1Var, int i, long j) {
        super(str, true);
        this.e = fp1Var;
        this.f = i;
        this.g = j;
    }

    @Override // defpackage.f94
    public final long a() {
        fp1 fp1Var = this.e;
        try {
            fp1Var.n0.v(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            fp1Var.a(2, 2, e);
            return -1L;
        }
    }
}

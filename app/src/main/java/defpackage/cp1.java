package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cp1 extends f94 {
    public final /* synthetic */ fp1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ hx g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp1(String str, fp1 fp1Var, int i, hx hxVar, int i2, boolean z) {
        super(str, true);
        this.e = fp1Var;
        this.f = i;
        this.g = hxVar;
        this.h = i2;
    }

    @Override // defpackage.f94
    public final long a() {
        try {
            oi1 oi1Var = this.e.b0;
            hx hxVar = this.g;
            int i = this.h;
            oi1Var.getClass();
            hxVar.skip(i);
            this.e.n0.r(this.f, 9);
            synchronized (this.e) {
                this.e.p0.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}

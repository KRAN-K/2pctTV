package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dp1 extends f94 {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ fp1 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ List h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp1(String str, fp1 fp1Var, int i, List list) {
        super(str, true);
        this.f = fp1Var;
        this.g = i;
        this.h = list;
    }

    @Override // defpackage.f94
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.b0.getClass();
                try {
                    this.f.n0.r(this.g, 9);
                    synchronized (this.f) {
                        this.f.p0.remove(Integer.valueOf(this.g));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            default:
                this.f.b0.getClass();
                try {
                    this.f.n0.r(this.g, 9);
                    synchronized (this.f) {
                        this.f.p0.remove(Integer.valueOf(this.g));
                    }
                    return -1L;
                } catch (IOException unused2) {
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp1(String str, fp1 fp1Var, int i, List list, boolean z) {
        super(str, true);
        this.f = fp1Var;
        this.g = i;
        this.h = list;
    }
}

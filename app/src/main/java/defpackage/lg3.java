package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lg3 extends wl3 {
    public final /* synthetic */ int S;
    public final long T;
    public final Object U;
    public final rx V;

    public /* synthetic */ lg3(Object obj, long j, rx rxVar, int i) {
        this.S = i;
        this.U = obj;
        this.T = j;
        this.V = rxVar;
    }

    @Override // defpackage.wl3
    public final long f() {
        switch (this.S) {
            case 0:
                break;
        }
        return this.T;
    }

    @Override // defpackage.wl3
    public final tj2 k() {
        int i = this.S;
        Object obj = this.U;
        switch (i) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = tj2.d;
                return ok5.c(str);
            default:
                return (tj2) obj;
        }
    }

    @Override // defpackage.wl3
    public final rx n() {
        switch (this.S) {
            case 0:
                return (cg3) this.V;
            default:
                return (hx) this.V;
        }
    }
}

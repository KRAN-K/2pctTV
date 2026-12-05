package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qu4 implements hm2 {
    public static final qu4 b = new qu4(0);
    public final /* synthetic */ int a;

    public /* synthetic */ qu4(int i) {
        this.a = i;
    }

    @Override // defpackage.hm2
    public final boolean a(Object obj) {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.hm2
    public final gm2 b(Object obj, int i, int i2, lv2 lv2Var) {
        switch (this.a) {
            case 0:
                return new gm2(new ct2(obj), new ly(obj, 1));
            case 1:
                File file = (File) obj;
                return new gm2(new ct2(file), new ly(file, 0));
            default:
                return null;
        }
    }
}

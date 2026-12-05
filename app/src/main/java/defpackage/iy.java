package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class iy implements hm2 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ iy(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.hm2
    public final boolean a(Object obj) {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }

    @Override // defpackage.hm2
    public final gm2 b(Object obj, int i, int i2, lv2 lv2Var) {
        switch (this.a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new gm2(new ct2(bArr), new qj2(bArr, (hy) this.b, 1));
            case 1:
                return new gm2(new ct2(obj), new jn0(0, obj.toString(), (gl0) this.b));
            default:
                File file = (File) obj;
                return new gm2(new ct2(file), new jn0(1, file, (z91) this.b));
        }
    }
}

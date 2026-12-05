package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class iq0 {
    public final /* synthetic */ int a;
    public final byte[] b;
    public final ArrayDeque c;
    public int d;
    public int e;
    public long f;
    public final Object g;
    public Object h;

    public iq0(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new byte[8];
                this.c = new ArrayDeque();
                this.g = new uw4(1);
                break;
            default:
                this.b = new byte[8];
                this.c = new ArrayDeque();
                this.g = new uw4(0);
                break;
        }
    }

    public final long a(v71 v71Var, int i) {
        switch (this.a) {
            case 0:
                byte[] bArr = this.b;
                v71Var.readFully(bArr, 0, i);
                long j = 0;
                for (int i2 = 0; i2 < i; i2++) {
                    j = (j << 8) | ((long) (bArr[i2] & 255));
                }
                return j;
            default:
                byte[] bArr2 = this.b;
                v71Var.readFully(bArr2, 0, i);
                long j2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    j2 = (j2 << 8) | ((long) (bArr2[i3] & 255));
                }
                return j2;
        }
    }
}

package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ml1 extends o90 {
    public byte[] a0;
    public volatile boolean b0;
    public byte[] c0;

    @Override // defpackage.x52
    public final void cancelLoad() {
        this.b0 = true;
    }

    @Override // defpackage.x52
    public final void load() {
        try {
            this.Z.e(this.S);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.b0) {
                byte[] bArr = this.a0;
                if (bArr.length < i2 + 16384) {
                    this.a0 = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i = this.Z.read(this.a0, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.b0) {
                this.c0 = Arrays.copyOf(this.a0, i2);
            }
        } finally {
            q86.c(this.Z);
        }
    }
}

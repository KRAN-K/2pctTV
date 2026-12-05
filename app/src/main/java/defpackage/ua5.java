package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ua5 extends va5 {
    public final byte[] T;

    public ua5(byte[] bArr) {
        this.R = 0;
        bArr.getClass();
        this.T = bArr;
    }

    @Override // defpackage.va5
    public byte d(int i) {
        return this.T[i];
    }

    @Override // defpackage.va5
    public byte e(int i) {
        return this.T[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof va5) && f() == ((va5) obj).f()) {
            if (f() == 0) {
                return true;
            }
            if (!(obj instanceof ua5)) {
                return obj.equals(this);
            }
            ua5 ua5Var = (ua5) obj;
            int i = this.R;
            int i2 = ua5Var.R;
            if (i == 0 || i2 == 0 || i == i2) {
                int iF = f();
                if (iF > ua5Var.f()) {
                    throw new IllegalArgumentException("Length too large: " + iF + f());
                }
                if (iF > ua5Var.f()) {
                    throw new IllegalArgumentException(t00.k(iF, ua5Var.f(), "Ran off end of other: 0, ", ", "));
                }
                byte[] bArr = ua5Var.T;
                int i3 = 0;
                int i4 = 0;
                while (i3 < iF) {
                    if (this.T[i3] == bArr[i4]) {
                        i3++;
                        i4++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.va5
    public int f() {
        return this.T.length;
    }

    @Override // defpackage.va5
    public void g(int i, byte[] bArr) {
        System.arraycopy(this.T, 0, bArr, 0, i);
    }
}

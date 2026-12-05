package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fz0 implements vr3, gz0 {
    public final /* synthetic */ int a;
    public final vr3 b;
    public final int c;

    public fz0(vr3 vr3Var, int i, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = vr3Var;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
            default:
                xv1.f(vr3Var, "sequence");
                this.b = vr3Var;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
        }
    }

    @Override // defpackage.gz0
    public final vr3 a(int i) {
        switch (this.a) {
            case 0:
                int i2 = this.c;
                int i3 = i2 + i;
                return i3 < 0 ? new fz0(this, i, 1) : new u24(this.b, i2, i3);
            default:
                return i >= this.c ? this : new fz0(this.b, i, 1);
        }
    }

    @Override // defpackage.gz0
    public final vr3 b(int i) {
        switch (this.a) {
            case 0:
                int i2 = this.c + i;
                return i2 < 0 ? new fz0(this, i, 0) : new fz0(this.b, i2, 0);
            default:
                int i3 = this.c;
                return i >= i3 ? m21.a : new u24(this.b, i, i3);
        }
    }

    @Override // defpackage.vr3
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new ez0(this);
            default:
                return new ez0(this, (byte) 0);
        }
    }
}

package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fu3 extends sc1 {
    public final Object U;
    public final rs1 V;
    public final int W;
    public final int X;

    public fu3(ws1 ws1Var, Size size, rs1 rs1Var) {
        super(ws1Var);
        this.U = new Object();
        if (size == null) {
            this.W = this.S.getWidth();
            this.X = this.S.getHeight();
        } else {
            this.W = size.getWidth();
            this.X = size.getHeight();
        }
        this.V = rs1Var;
    }

    @Override // defpackage.sc1, defpackage.ws1
    public final rs1 D() {
        return this.V;
    }

    @Override // defpackage.sc1, defpackage.ws1
    public final int getHeight() {
        return this.X;
    }

    @Override // defpackage.sc1, defpackage.ws1
    public final int getWidth() {
        return this.W;
    }
}

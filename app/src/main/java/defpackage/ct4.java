package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ct4 extends ys4 {
    public final /* synthetic */ int a;

    public /* synthetic */ ct4(int i) {
        this.a = i;
    }

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) {
        switch (this.a) {
            case 0:
                return new AtomicBoolean(jz1Var.L());
            default:
                try {
                    return new AtomicInteger(jz1Var.T());
                } catch (NumberFormatException e) {
                    throw new ry1(e);
                }
        }
    }

    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) throws IOException {
        switch (this.a) {
            case 0:
                tz1Var.U(((AtomicBoolean) obj).get());
                break;
            default:
                tz1Var.K(((AtomicInteger) obj).get());
                break;
        }
    }
}

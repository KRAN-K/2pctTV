package defpackage;

import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ky implements dl3 {
    public final /* synthetic */ int a;
    public final lx0 b;

    public /* synthetic */ ky(lx0 lx0Var, int i) {
        this.a = i;
        this.b = lx0Var;
    }

    @Override // defpackage.dl3
    public final boolean a(Object obj, lv2 lv2Var) {
        switch (this.a) {
            case 0:
                this.b.getClass();
                break;
            default:
                this.b.getClass();
                break;
        }
        return true;
    }

    @Override // defpackage.dl3
    public final al3 b(Object obj, int i, int i2, lv2 lv2Var) {
        switch (this.a) {
            case 0:
                int i3 = qy.a;
                py pyVar = new py((ByteBuffer) obj);
                gl0 gl0Var = lx0.j;
                lx0 lx0Var = this.b;
                return lx0Var.a(new ah2((InputStream) pyVar, lx0Var.d, lx0Var.c), i, i2, lv2Var, gl0Var);
            default:
                lx0 lx0Var2 = this.b;
                return lx0Var2.a(new l65((ParcelFileDescriptor) obj, lx0Var2.d, lx0Var2.c), i, i2, lv2Var, lx0.j);
        }
    }
}

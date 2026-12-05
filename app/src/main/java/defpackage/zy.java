package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zy extends yc1 {
    public final /* synthetic */ int S = 1;
    public final /* synthetic */ wl3 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy(qt2 qt2Var, rx rxVar) {
        super(rxVar);
        this.T = qt2Var;
    }

    @Override // defpackage.yc1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.S) {
            case 0:
                ((az) this.T).S.close();
                super.close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // defpackage.yc1, defpackage.rx3
    public long s(hx hxVar, long j) throws IOException {
        switch (this.S) {
            case 1:
                try {
                    return super.s(hxVar, j);
                } catch (IOException e) {
                    ((qt2) this.T).U = e;
                    throw e;
                }
            default:
                return super.s(hxVar, j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy(rx3 rx3Var, az azVar) {
        super(rx3Var);
        this.T = azVar;
    }
}

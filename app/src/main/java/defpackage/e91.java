package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e91 extends xc1 {
    public final u02 S;
    public boolean T;

    /* JADX WARN: Multi-variable type inference failed */
    public e91(mh mhVar, df1 df1Var) {
        super(mhVar);
        this.S = (u02) df1Var;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [df1, u02] */
    @Override // defpackage.xc1, defpackage.kw3
    public final void M(hx hxVar, long j) throws EOFException {
        if (this.T) {
            hxVar.skip(j);
            return;
        }
        try {
            this.R.M(hxVar, j);
        } catch (IOException e) {
            this.T = true;
            this.S.invoke(e);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [df1, u02] */
    @Override // defpackage.xc1, defpackage.kw3, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.T) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.T = true;
            this.S.invoke(e);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [df1, u02] */
    @Override // defpackage.xc1, defpackage.kw3, java.io.Flushable
    public final void flush() {
        if (this.T) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.T = true;
            this.S.invoke(e);
        }
    }
}

package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class iu1 implements rx3 {
    public final cg3 R;
    public final Inflater S;
    public int T;
    public boolean U;

    public iu1(cg3 cg3Var, Inflater inflater) {
        this.R = cg3Var;
        this.S = inflater;
    }

    @Override // defpackage.rx3
    public final sb4 c() {
        return this.R.R.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.U) {
            return;
        }
        this.S.end();
        this.U = true;
        this.R.close();
    }

    @Override // defpackage.rx3
    public final long s(hx hxVar, long j) throws IOException {
        long j2;
        xv1.f(hxVar, "sink");
        while (j >= 0) {
            if (this.U) {
                throw new IllegalStateException("closed");
            }
            cg3 cg3Var = this.R;
            Inflater inflater = this.S;
            if (j == 0) {
                j2 = 0;
            } else {
                try {
                    cr3 cr3VarV = hxVar.V(1);
                    int iMin = (int) Math.min(j, 8192 - cr3VarV.c);
                    if (inflater.needsInput() && !cg3Var.a()) {
                        cr3 cr3Var = cg3Var.S.R;
                        xv1.c(cr3Var);
                        int i = cr3Var.c;
                        int i2 = cr3Var.b;
                        int i3 = i - i2;
                        this.T = i3;
                        inflater.setInput(cr3Var.a, i2, i3);
                    }
                    int iInflate = inflater.inflate(cr3VarV.a, cr3VarV.c, iMin);
                    int i4 = this.T;
                    if (i4 != 0) {
                        int remaining = i4 - inflater.getRemaining();
                        this.T -= remaining;
                        cg3Var.skip(remaining);
                    }
                    if (iInflate > 0) {
                        cr3VarV.c += iInflate;
                        j2 = iInflate;
                        hxVar.S += j2;
                    } else {
                        if (cr3VarV.b == cr3VarV.c) {
                            hxVar.R = cr3VarV.a();
                            kr3.a(cr3VarV);
                        }
                        j2 = 0;
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            if (j2 > 0) {
                return j2;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (cg3Var.a()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        throw new IllegalArgumentException(cd2.n(j, "byteCount < 0: ").toString());
    }
}

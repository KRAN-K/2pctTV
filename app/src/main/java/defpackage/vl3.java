package defpackage;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vl3 extends Reader {
    public final rx R;
    public final Charset S;
    public boolean T;
    public InputStreamReader U;

    public vl3(rx rxVar, Charset charset) {
        xv1.f(rxVar, "source");
        xv1.f(charset, "charset");
        this.R = rxVar;
        this.S = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        pu4 pu4Var;
        this.T = true;
        InputStreamReader inputStreamReader = this.U;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            pu4Var = pu4.a;
        } else {
            pu4Var = null;
        }
        if (pu4Var == null) {
            this.R.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i, int i2) throws IOException {
        xv1.f(cArr, "cbuf");
        if (this.T) {
            throw new IOException("Stream closed");
        }
        InputStreamReader inputStreamReader = this.U;
        if (inputStreamReader == null) {
            rx rxVar = this.R;
            inputStreamReader = new InputStreamReader(rxVar.S(), kw4.r(rxVar, this.S));
            this.U = inputStreamReader;
        }
        return inputStreamReader.read(cArr, i, i2);
    }
}

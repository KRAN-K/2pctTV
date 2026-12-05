package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bg3 implements qx {
    public final kw3 R;
    public final hx S;
    public boolean T;

    public bg3(kw3 kw3Var) {
        xv1.f(kw3Var, "sink");
        this.R = kw3Var;
        this.S = new hx();
    }

    @Override // defpackage.qx
    public final qx B(long j) {
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        this.S.a0(j);
        a();
        return this;
    }

    @Override // defpackage.kw3
    public final void M(hx hxVar, long j) {
        xv1.f(hxVar, "source");
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        this.S.M(hxVar, j);
        a();
    }

    @Override // defpackage.qx
    public final qx P(long j) {
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        this.S.Z(j);
        a();
        return this;
    }

    public final qx a() {
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        hx hxVar = this.S;
        long jQ = hxVar.q();
        if (jQ > 0) {
            this.R.M(hxVar, jQ);
        }
        return this;
    }

    @Override // defpackage.qx
    public final hx b() {
        return this.S;
    }

    @Override // defpackage.kw3
    public final sb4 c() {
        return this.R.c();
    }

    @Override // defpackage.kw3, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws Throwable {
        kw3 kw3Var = this.R;
        if (this.T) {
            return;
        }
        hx hxVar = this.S;
        long j = hxVar.S;
        if (j > 0) {
            kw3Var.M(hxVar, j);
        }
        th = null;
        try {
            kw3Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.T = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.qx, defpackage.kw3, java.io.Flushable
    public final void flush() {
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        hx hxVar = this.S;
        long j = hxVar.S;
        kw3 kw3Var = this.R;
        if (j > 0) {
            kw3Var.M(hxVar, j);
        }
        kw3Var.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.T;
    }

    public final String toString() {
        return "buffer(" + this.R + ')';
    }

    @Override // defpackage.qx
    public final qx u(int i, byte[] bArr) {
        xv1.f(bArr, "source");
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        this.S.write(bArr, 0, i);
        a();
        return this;
    }

    @Override // defpackage.qx
    public final qx w(String str) {
        xv1.f(str, "string");
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        this.S.e0(str);
        a();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        xv1.f(byteBuffer, "source");
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.S.write(byteBuffer);
        a();
        return iWrite;
    }

    @Override // defpackage.qx
    public final qx writeByte(int i) {
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        this.S.Y(i);
        a();
        return this;
    }

    @Override // defpackage.qx
    public final qx writeInt(int i) {
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        this.S.b0(i);
        a();
        return this;
    }

    @Override // defpackage.qx
    public final qx writeShort(int i) {
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        this.S.c0(i);
        a();
        return this;
    }

    @Override // defpackage.qx
    public final qx y(uy uyVar) {
        xv1.f(uyVar, "byteString");
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        this.S.W(uyVar);
        a();
        return this;
    }

    @Override // defpackage.qx
    public final qx write(byte[] bArr) {
        xv1.f(bArr, "source");
        if (!this.T) {
            this.S.write(bArr, 0, bArr.length);
            a();
            return this;
        }
        throw new IllegalStateException("closed");
    }
}

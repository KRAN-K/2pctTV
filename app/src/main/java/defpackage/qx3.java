package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qx3 implements wj {
    public int b;
    public float c;
    public float d;
    public uj e;
    public uj f;
    public uj g;
    public uj h;
    public boolean i;
    public px3 j;
    public ByteBuffer k;
    public ShortBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    @Override // defpackage.wj
    public final boolean a() {
        if (this.f.a != -1) {
            return Math.abs(this.c - 1.0f) >= 1.0E-4f || Math.abs(this.d - 1.0f) >= 1.0E-4f || this.f.a != this.e.a;
        }
        return false;
    }

    @Override // defpackage.wj
    public final ByteBuffer b() {
        px3 px3Var = this.j;
        if (px3Var != null) {
            int i = px3Var.b;
            int i2 = px3Var.m * i * 2;
            if (i2 > 0) {
                if (this.k.capacity() < i2) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
                    this.k = byteBufferOrder;
                    this.l = byteBufferOrder.asShortBuffer();
                } else {
                    this.k.clear();
                    this.l.clear();
                }
                ShortBuffer shortBuffer = this.l;
                int iMin = Math.min(shortBuffer.remaining() / i, px3Var.m);
                int i3 = iMin * i;
                shortBuffer.put(px3Var.l, 0, i3);
                int i4 = px3Var.m - iMin;
                px3Var.m = i4;
                short[] sArr = px3Var.l;
                System.arraycopy(sArr, i3, sArr, 0, i4 * i);
                this.o += (long) i2;
                this.k.limit(i2);
                this.m = this.k;
            }
        }
        ByteBuffer byteBuffer = this.m;
        this.m = wj.a;
        return byteBuffer;
    }

    @Override // defpackage.wj
    public final void c(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            px3 px3Var = this.j;
            px3Var.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i = px3Var.b;
            int i2 = iRemaining2 / i;
            short[] sArrC = px3Var.c(px3Var.j, px3Var.k, i2);
            px3Var.j = sArrC;
            shortBufferAsShortBuffer.get(sArrC, px3Var.k * i, ((i2 * i) * 2) / 2);
            px3Var.k += i2;
            px3Var.f();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // defpackage.wj
    public final uj d(uj ujVar) throws vj {
        if (ujVar.c != 2) {
            throw new vj(ujVar);
        }
        int i = this.b;
        if (i == -1) {
            i = ujVar.a;
        }
        this.e = ujVar;
        uj ujVar2 = new uj(i, ujVar.b, 2);
        this.f = ujVar2;
        this.i = true;
        return ujVar2;
    }

    @Override // defpackage.wj
    public final void e() {
        px3 px3Var = this.j;
        if (px3Var != null) {
            int i = px3Var.k;
            float f = px3Var.c;
            float f2 = px3Var.d;
            int i2 = px3Var.m + ((int) ((((i / (f / f2)) + px3Var.o) / (px3Var.e * f2)) + 0.5f));
            short[] sArr = px3Var.j;
            int i3 = px3Var.h * 2;
            px3Var.j = px3Var.c(sArr, i, i3 + i);
            int i4 = 0;
            while (true) {
                int i5 = px3Var.b;
                if (i4 >= i3 * i5) {
                    break;
                }
                px3Var.j[(i5 * i) + i4] = 0;
                i4++;
            }
            px3Var.k = i3 + px3Var.k;
            px3Var.f();
            if (px3Var.m > i2) {
                px3Var.m = i2;
            }
            px3Var.k = 0;
            px3Var.r = 0;
            px3Var.o = 0;
        }
        this.p = true;
    }

    @Override // defpackage.wj
    public final boolean f() {
        if (!this.p) {
            return false;
        }
        px3 px3Var = this.j;
        return px3Var == null || (px3Var.m * px3Var.b) * 2 == 0;
    }

    @Override // defpackage.wj
    public final void flush() {
        if (a()) {
            uj ujVar = this.e;
            this.g = ujVar;
            uj ujVar2 = this.f;
            this.h = ujVar2;
            if (this.i) {
                this.j = new px3(ujVar.a, ujVar.b, this.c, this.d, ujVar2.a);
            } else {
                px3 px3Var = this.j;
                if (px3Var != null) {
                    px3Var.k = 0;
                    px3Var.m = 0;
                    px3Var.o = 0;
                    px3Var.p = 0;
                    px3Var.q = 0;
                    px3Var.r = 0;
                    px3Var.s = 0;
                    px3Var.t = 0;
                    px3Var.u = 0;
                    px3Var.v = 0;
                }
            }
        }
        this.m = wj.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // defpackage.wj
    public final void reset() {
        this.c = 1.0f;
        this.d = 1.0f;
        uj ujVar = uj.e;
        this.e = ujVar;
        this.f = ujVar;
        this.g = ujVar;
        this.h = ujVar;
        ByteBuffer byteBuffer = wj.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
        this.i = false;
        this.j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}

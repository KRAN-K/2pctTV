package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class mr implements wj {
    public uj b;
    public uj c;
    public uj d;
    public uj e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public mr() {
        ByteBuffer byteBuffer = wj.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        uj ujVar = uj.e;
        this.d = ujVar;
        this.e = ujVar;
        this.b = ujVar;
        this.c = ujVar;
    }

    @Override // defpackage.wj
    public boolean a() {
        return this.e != uj.e;
    }

    @Override // defpackage.wj
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = wj.a;
        return byteBuffer;
    }

    @Override // defpackage.wj
    public final uj d(uj ujVar) {
        this.d = ujVar;
        this.e = g(ujVar);
        return a() ? this.e : uj.e;
    }

    @Override // defpackage.wj
    public final void e() {
        this.h = true;
        i();
    }

    @Override // defpackage.wj
    public boolean f() {
        return this.h && this.g == wj.a;
    }

    @Override // defpackage.wj
    public final void flush() {
        this.g = wj.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        h();
    }

    public abstract uj g(uj ujVar);

    public final ByteBuffer k(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.wj
    public final void reset() {
        flush();
        this.f = wj.a;
        uj ujVar = uj.e;
        this.d = ujVar;
        this.e = ujVar;
        this.b = ujVar;
        this.c = ujVar;
        j();
    }

    public void h() {
    }

    public void i() {
    }

    public void j() {
    }
}

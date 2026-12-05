package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tj {
    public final st1 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public boolean d;

    public tj(st1 st1Var) {
        this.a = st1Var;
        uj ujVar = uj.e;
        this.d = false;
    }

    public final void a() {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = false;
        int i = 0;
        while (true) {
            st1 st1Var = this.a;
            if (i >= st1Var.size()) {
                break;
            }
            wj wjVar = (wj) st1Var.get(i);
            wjVar.flush();
            if (wjVar.a()) {
                arrayList.add(wjVar);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= b(); i2++) {
            this.c[i2] = ((wj) arrayList.get(i2)).b();
        }
    }

    public final int b() {
        return this.c.length - 1;
    }

    public final boolean c() {
        return this.d && ((wj) this.b.get(b())).f() && !this.c[b()].hasRemaining();
    }

    public final boolean d() {
        return !this.b.isEmpty();
    }

    public final void e(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            for (int i = 0; i <= b(); i++) {
                if (!this.c[i].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    wj wjVar = (wj) arrayList.get(i);
                    if (!wjVar.f()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : wj.a;
                        long jRemaining = byteBuffer2.remaining();
                        wjVar.c(byteBuffer2);
                        this.c[i] = wjVar.b();
                        z |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < b()) {
                        ((wj) arrayList.get(i + 1)).e();
                    }
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tj)) {
            return false;
        }
        st1 st1Var = ((tj) obj).a;
        st1 st1Var2 = this.a;
        if (st1Var2.size() != st1Var.size()) {
            return false;
        }
        for (int i = 0; i < st1Var2.size(); i++) {
            if (st1Var2.get(i) != st1Var.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

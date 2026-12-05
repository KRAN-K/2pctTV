package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class sc1 implements ws1 {
    public final ws1 S;
    public final Object R = new Object();
    public final HashSet T = new HashSet();

    public sc1(ws1 ws1Var) {
        this.S = ws1Var;
    }

    @Override // defpackage.ws1
    public rs1 D() {
        return this.S.D();
    }

    public final void a(rc1 rc1Var) {
        synchronized (this.R) {
            this.T.add(rc1Var);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        HashSet hashSet;
        this.S.close();
        synchronized (this.R) {
            hashSet = new HashSet(this.T);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((rc1) it.next()).a(this);
        }
    }

    @Override // defpackage.ws1
    public final qk5[] e() {
        return this.S.e();
    }

    @Override // defpackage.ws1
    public final int getFormat() {
        return this.S.getFormat();
    }

    @Override // defpackage.ws1
    public int getHeight() {
        return this.S.getHeight();
    }

    @Override // defpackage.ws1
    public int getWidth() {
        return this.S.getWidth();
    }
}

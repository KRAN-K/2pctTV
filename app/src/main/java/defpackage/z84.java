package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z84 implements rc1 {
    public r74 S;
    public final ArrayList T;
    public final ArrayDeque R = new ArrayDeque();
    public boolean U = false;

    public z84(im0 im0Var) {
        a96.a();
        this.T = new ArrayList();
    }

    @Override // defpackage.rc1
    public final void a(sc1 sc1Var) {
        a66.d().execute(new j73(this, 13));
    }

    public final void b() {
        a96.a();
        new gk("Camera is closed.", null);
        ArrayDeque arrayDeque = this.R;
        Iterator it = arrayDeque.iterator();
        if (it.hasNext()) {
            throw cd2.k(it);
        }
        arrayDeque.clear();
        ArrayList arrayList = new ArrayList(this.T);
        if (arrayList.size() <= 0) {
            return;
        }
        cd2.z(arrayList.get(0));
        throw null;
    }

    public final void c() {
        int iM;
        a96.a();
        if (this.U) {
            return;
        }
        r74 r74Var = this.S;
        r74Var.getClass();
        a96.a();
        k65 k65Var = (k65) r74Var.T;
        k65Var.getClass();
        a96.a();
        n26.f("The ImageReader is not initialized.", ((m40) k65Var.S) != null);
        m40 m40Var = (m40) k65Var.S;
        synchronized (m40Var.T) {
            iM = ((zs1) m40Var.U).M() - m40Var.R;
        }
        if (iM != 0 && this.R.poll() != null) {
            throw new ClassCastException();
        }
    }
}

package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o24 extends e51 {
    public final ArrayList a;
    public int b;

    public o24(e51 e51Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = 2;
        arrayList.add(e51Var);
        this.b = e51Var.a() + this.b;
    }

    @Override // defpackage.e51
    public final int a() {
        return this.b;
    }

    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        if (c11Var2 == c11Var) {
            return false;
        }
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (c11Var2 == null || !((e51) arrayList.get(size)).b(c11Var, c11Var2)) {
                return false;
            }
            c11Var2 = (c11) c11Var2.R;
        }
        return true;
    }

    @Override // defpackage.e51
    public final void c() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((e51) obj).c();
        }
    }

    public final String toString() {
        return a24.g(" > ", this.a);
    }
}

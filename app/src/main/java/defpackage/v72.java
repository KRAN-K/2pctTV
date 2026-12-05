package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v72 extends x72 implements Iterator, a02 {
    public final /* synthetic */ int V;

    public v72(y72 y72Var, int i) {
        this.V = i;
        xv1.f(y72Var, "map");
        this.U = y72Var;
        this.S = -1;
        this.T = y72Var.Y;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.V) {
            case 0:
                b();
                int i = this.R;
                y72 y72Var = (y72) this.U;
                if (i >= y72Var.W) {
                    throw new NoSuchElementException();
                }
                this.R = i + 1;
                this.S = i;
                w72 w72Var = new w72(y72Var, i);
                e();
                return w72Var;
            case 1:
                b();
                int i2 = this.R;
                y72 y72Var2 = (y72) this.U;
                if (i2 >= y72Var2.W) {
                    throw new NoSuchElementException();
                }
                this.R = i2 + 1;
                this.S = i2;
                Object obj = y72Var2.R[i2];
                e();
                return obj;
            default:
                b();
                int i3 = this.R;
                y72 y72Var3 = (y72) this.U;
                if (i3 >= y72Var3.W) {
                    throw new NoSuchElementException();
                }
                this.R = i3 + 1;
                this.S = i3;
                Object[] objArr = y72Var3.S;
                xv1.c(objArr);
                Object obj2 = objArr[this.S];
                e();
                return obj2;
        }
    }
}

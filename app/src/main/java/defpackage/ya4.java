package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class ya4 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(ya4.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public j51[] a;

    public final void a(j51 j51Var) {
        j51Var.b((k51) this);
        j51[] j51VarArr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (j51VarArr == null) {
            j51VarArr = new j51[4];
            this.a = j51VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= j51VarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(j51VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            xv1.e(objArrCopyOf, "copyOf(...)");
            j51VarArr = (j51[]) objArrCopyOf;
            this.a = j51VarArr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        j51VarArr[i] = j51Var;
        j51Var.S = i;
        c(i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final j51 b(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        xv1.c(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            d(i, atomicIntegerFieldUpdater.get(this));
            int i5 = (i - 1) / 2;
            if (i > 0) {
                j51 j51Var = objArr2[i];
                xv1.c(j51Var);
                Object obj2 = objArr2[i5];
                xv1.c(obj2);
                if (j51Var.compareTo(obj2) < 0) {
                    d(i, i5);
                    c(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.a;
                        xv1.c(objArr);
                        i4 = i2 + 2;
                        if (i4 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i4];
                            xv1.c(comparable3);
                            obj = objArr[i3];
                            xv1.c(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        xv1.c(comparable);
                        comparable2 = objArr[i4];
                        xv1.c(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    xv1.c(objArr);
                    i4 = i2 + 2;
                    if (i4 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i4];
                        xv1.c(comparable3);
                        obj = objArr[i3];
                        xv1.c(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    xv1.c(comparable);
                    comparable2 = objArr[i4];
                    xv1.c(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i, i4);
                    i = i4;
                }
            }
        }
        j51 j51Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        xv1.c(j51Var2);
        j51Var2.b(null);
        j51Var2.S = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return j51Var2;
    }

    public final void c(int i) {
        while (i > 0) {
            j51[] j51VarArr = this.a;
            xv1.c(j51VarArr);
            int i2 = (i - 1) / 2;
            j51 j51Var = j51VarArr[i2];
            xv1.c(j51Var);
            j51 j51Var2 = j51VarArr[i];
            xv1.c(j51Var2);
            if (j51Var.compareTo(j51Var2) <= 0) {
                return;
            }
            d(i, i2);
            i = i2;
        }
    }

    public final void d(int i, int i2) {
        j51[] j51VarArr = this.a;
        xv1.c(j51VarArr);
        j51 j51Var = j51VarArr[i2];
        xv1.c(j51Var);
        j51 j51Var2 = j51VarArr[i];
        xv1.c(j51Var2);
        j51VarArr[i] = j51Var;
        j51VarArr[i2] = j51Var2;
        j51Var.S = i;
        j51Var2.S = i2;
    }
}

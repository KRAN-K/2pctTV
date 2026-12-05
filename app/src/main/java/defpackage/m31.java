package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class m31 implements jl0, rj0 {
    public final ArrayList R;

    public m31(ArrayList arrayList) {
        this.R = arrayList;
    }

    @Override // defpackage.jl0
    public long a(long j) {
        ArrayList arrayList = this.R;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((kl0) arrayList.get(0)).b) {
            return ((kl0) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            kl0 kl0Var = (kl0) arrayList.get(i);
            long j2 = kl0Var.b;
            long j3 = kl0Var.b;
            if (j < j2) {
                long j4 = ((kl0) arrayList.get(i - 1)).d;
                return (j4 == -9223372036854775807L || j4 <= j || j4 >= j3) ? j3 : j4;
            }
        }
        long j5 = ((kl0) ft4.e(arrayList)).d;
        if (j5 == -9223372036854775807L || j >= j5) {
            return Long.MIN_VALUE;
        }
        return j5;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    @Override // defpackage.jl0
    public boolean b(kl0 kl0Var, long j) {
        boolean z;
        long j2 = kl0Var.b;
        r26.c(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = kl0Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        ArrayList arrayList = this.R;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((kl0) arrayList.get(size)).b) {
                arrayList.add(size + 1, kl0Var);
                return z;
            }
            if (((kl0) arrayList.get(size)).b <= j) {
                z = false;
            }
        }
        arrayList.add(0, kl0Var);
        return z;
    }

    @Override // defpackage.jl0
    public st1 c(long j) {
        int iG = g(j);
        if (iG == 0) {
            qt1 qt1Var = st1.S;
            return dj3.V;
        }
        kl0 kl0Var = (kl0) this.R.get(iG - 1);
        long j2 = kl0Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return kl0Var.a;
        }
        qt1 qt1Var2 = st1.S;
        return dj3.V;
    }

    @Override // defpackage.jl0
    public void clear() {
        this.R.clear();
    }

    @Override // defpackage.jl0
    public long d(long j) {
        ArrayList arrayList = this.R;
        if (arrayList.isEmpty() || j < ((kl0) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((kl0) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                kl0 kl0Var = (kl0) arrayList.get(i - 1);
                long j3 = kl0Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? kl0Var.b : j3;
            }
        }
        kl0 kl0Var2 = (kl0) ft4.e(arrayList);
        long j4 = kl0Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? kl0Var2.b : j4;
    }

    @Override // defpackage.jl0
    public void e(long j) {
        int iG = g(j);
        if (iG > 0) {
            this.R.subList(0, iG).clear();
        }
    }

    public synchronized fl3 f(Class cls) {
        int size = this.R.size();
        for (int i = 0; i < size; i++) {
            gl3 gl3Var = (gl3) this.R.get(i);
            if (gl3Var.a.isAssignableFrom(cls)) {
                return gl3Var.b;
            }
        }
        return null;
    }

    public int g(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.R;
            if (i >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((kl0) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    public synchronized ArrayList h(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            oj4 oj4Var = (oj4) obj;
            if (oj4Var.a.isAssignableFrom(cls) && cls2.isAssignableFrom(oj4Var.b)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    @Override // defpackage.rj0
    public /* bridge */ /* synthetic */ Object then(g94 g94Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((g94) obj).j());
        }
        return arrayList;
    }

    public m31(int i) {
        switch (i) {
            case 1:
                this.R = new ArrayList();
                break;
            case 2:
                this.R = new ArrayList();
                break;
            case 3:
                this.R = new ArrayList();
                break;
            case 4:
                this.R = new ArrayList();
                break;
            default:
                this.R = new ArrayList();
                break;
        }
    }
}

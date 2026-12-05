package defpackage;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hx5 {
    public Object[] a = new Object[8];
    public int b = 0;
    public ex5 c;

    public final void a(Object obj, Object obj2) {
        d(this.b + 1);
        q82.p(obj, obj2);
        Object[] objArr = this.a;
        int i = this.b;
        int i2 = i + i;
        objArr[i2] = obj;
        objArr[i2 + 1] = obj2;
        this.b = i + 1;
    }

    public final void b(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet != null) {
            d(setEntrySet.size() + this.b);
        }
        for (Map.Entry entry : setEntrySet) {
            a(entry.getKey(), entry.getValue());
        }
    }

    public final vx5 c() {
        ex5 ex5Var = this.c;
        if (ex5Var != null) {
            throw ex5Var.a();
        }
        vx5 vx5VarB = vx5.b(this.b, this.a, this);
        ex5 ex5Var2 = this.c;
        if (ex5Var2 == null) {
            return vx5VarB;
        }
        throw ex5Var2.a();
    }

    public final void d(int i) {
        int i2 = i + i;
        Object[] objArr = this.a;
        int length = objArr.length;
        if (i2 > length) {
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                int iHighestOneBit = Integer.highestOneBit(i2 - 1);
                i3 = iHighestOneBit + iHighestOneBit;
            }
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            this.a = Arrays.copyOf(objArr, i3);
        }
    }
}

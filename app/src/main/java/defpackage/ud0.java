package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ud0 extends AbstractMap implements Serializable {
    public static final Object a0 = new Object();
    public transient Object R;
    public transient int[] S;
    public transient Object[] T;
    public transient Object[] U;
    public transient int V;
    public transient int W;
    public transient td0 X;
    public transient td0 Y;
    public transient u1 Z;

    public static ud0 a(int i) {
        ud0 ud0Var = new ud0();
        if (!(i >= 0)) {
            throw new IllegalArgumentException("Expected size must be >= 0");
        }
        ud0Var.V = Math.min(Math.max(i, 1), 1073741823);
        return ud0Var;
    }

    public final Map b() {
        Object obj = this.R;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final int c() {
        return (1 << (this.V & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (h()) {
            return;
        }
        this.V += 32;
        Map mapB = b();
        if (mapB != null) {
            this.V = Math.min(Math.max(size(), 3), 1073741823);
            mapB.clear();
            this.R = null;
            this.W = 0;
            return;
        }
        Arrays.fill(k(), 0, this.W, (Object) null);
        Arrays.fill(l(), 0, this.W, (Object) null);
        Object obj = this.R;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(j(), 0, this.W, 0);
        this.W = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsKey(obj);
        }
        return d(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsValue(obj);
        }
        for (int i = 0; i < this.W; i++) {
            if (b16.a(obj, l()[i])) {
                return true;
            }
        }
        return false;
    }

    public final int d(Object obj) {
        if (h()) {
            return -1;
        }
        int iE = xc6.e(obj);
        int iC = c();
        Object obj2 = this.R;
        Objects.requireNonNull(obj2);
        int iE2 = b76.e(iE & iC, obj2);
        if (iE2 == 0) {
            return -1;
        }
        int i = ~iC;
        int i2 = iE & i;
        do {
            int i3 = iE2 - 1;
            int i4 = j()[i3];
            if ((i4 & i) == i2 && b16.a(obj, k()[i3])) {
                return i3;
            }
            iE2 = i4 & iC;
        } while (iE2 != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        td0 td0Var = this.Y;
        if (td0Var != null) {
            return td0Var;
        }
        td0 td0Var2 = new td0(0, this);
        this.Y = td0Var2;
        return td0Var2;
    }

    public final void f(int i, int i2) {
        Object obj = this.R;
        Objects.requireNonNull(obj);
        int[] iArrJ = j();
        Object[] objArrK = k();
        Object[] objArrL = l();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrK[i] = null;
            objArrL[i] = null;
            iArrJ[i] = 0;
            return;
        }
        Object obj2 = objArrK[i3];
        objArrK[i] = obj2;
        objArrL[i] = objArrL[i3];
        objArrK[i3] = null;
        objArrL[i3] = null;
        iArrJ[i] = iArrJ[i3];
        iArrJ[i3] = 0;
        int iE = xc6.e(obj2) & i2;
        int iE2 = b76.e(iE, obj);
        if (iE2 == size) {
            b76.f(iE, i + 1, obj);
            return;
        }
        while (true) {
            int i4 = iE2 - 1;
            int i5 = iArrJ[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArrJ[i4] = b76.c(i5, i + 1, i2);
                return;
            }
            iE2 = i6;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.get(obj);
        }
        int iD = d(obj);
        if (iD == -1) {
            return null;
        }
        return l()[iD];
    }

    public final boolean h() {
        return this.R == null;
    }

    public final Object i(Object obj) {
        if (!h()) {
            int iC = c();
            Object obj2 = this.R;
            Objects.requireNonNull(obj2);
            int iD = b76.d(obj, null, iC, obj2, j(), k(), null);
            if (iD != -1) {
                Object obj3 = l()[iD];
                f(iD, iC);
                this.W--;
                this.V += 32;
                return obj3;
            }
        }
        return a0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int[] j() {
        int[] iArr = this.S;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] k() {
        Object[] objArr = this.T;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        td0 td0Var = this.X;
        if (td0Var != null) {
            return td0Var;
        }
        td0 td0Var2 = new td0(1, this);
        this.X = td0Var2;
        return td0Var2;
    }

    public final Object[] l() {
        Object[] objArr = this.U;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int m(int i, int i2, int i3, int i4) {
        Object objB = b76.b(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            b76.f(i3 & i5, i4 + 1, objB);
        }
        Object obj = this.R;
        Objects.requireNonNull(obj);
        int[] iArrJ = j();
        for (int i6 = 0; i6 <= i; i6++) {
            int iE = b76.e(i6, obj);
            while (iE != 0) {
                int i7 = iE - 1;
                int i8 = iArrJ[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iE2 = b76.e(i10, objB);
                b76.f(i10, iE, objB);
                iArrJ[i7] = b76.c(i9, iE2, i5);
                iE = i8 & i;
            }
        }
        this.R = objB;
        this.V = b76.c(this.V, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00ef -> B:35:0x00d7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:33:0x00c3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object r22, java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud0.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.remove(obj);
        }
        Object objI = i(obj);
        if (objI == a0) {
            return null;
        }
        return objI;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapB = b();
        return mapB != null ? mapB.size() : this.W;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        u1 u1Var = this.Z;
        if (u1Var != null) {
            return u1Var;
        }
        u1 u1Var2 = new u1(1, this);
        this.Z = u1Var2;
        return u1Var2;
    }
}

package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gn3 implements a54, z44 {
    public static final TreeMap Z = new TreeMap();
    public final int R;
    public volatile String S;
    public final long[] T;
    public final double[] U;
    public final String[] V;
    public final byte[][] W;
    public final int[] X;
    public int Y;

    public gn3(int i) {
        this.R = i;
        int i2 = i + 1;
        this.X = new int[i2];
        this.T = new long[i2];
        this.U = new double[i2];
        this.V = new String[i2];
        this.W = new byte[i2][];
    }

    public static final gn3 f(int i, String str) {
        TreeMap treeMap = Z;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (entryCeilingEntry == null) {
                gn3 gn3Var = new gn3(i);
                gn3Var.S = str;
                gn3Var.Y = i;
                return gn3Var;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            gn3 gn3Var2 = (gn3) entryCeilingEntry.getValue();
            gn3Var2.S = str;
            gn3Var2.Y = i;
            return gn3Var2;
        }
    }

    @Override // defpackage.z44
    public final void H(int i) {
        this.X[i] = 1;
    }

    @Override // defpackage.a54
    public final String a() {
        String str = this.S;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // defpackage.a54
    public final void d(z44 z44Var) {
        int i = this.Y;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.X[i2];
            if (i3 == 1) {
                z44Var.H(i2);
            } else if (i3 == 2) {
                z44Var.p(i2, this.T[i2]);
            } else if (i3 == 3) {
                z44Var.i(i2, this.U[i2]);
            } else if (i3 == 4) {
                String str = this.V[i2];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                z44Var.h(i2, str);
            } else if (i3 == 5) {
                byte[] bArr = this.W[i2];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                z44Var.t(i2, bArr);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.z44
    public final void h(int i, String str) {
        xv1.f(str, "value");
        this.X[i] = 4;
        this.V[i] = str;
    }

    @Override // defpackage.z44
    public final void i(int i, double d) {
        this.X[i] = 3;
        this.U[i] = d;
    }

    public final void k() {
        TreeMap treeMap = Z;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.R), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                xv1.e(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }

    @Override // defpackage.z44
    public final void p(int i, long j) {
        this.X[i] = 2;
        this.T[i] = j;
    }

    @Override // defpackage.z44
    public final void t(int i, byte[] bArr) {
        this.X[i] = 5;
        this.W[i] = bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}

package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xk6 extends AbstractMap implements Serializable {
    public static final nn4 Y = new nn4(5);
    public wk6 S;
    public vk6 W;
    public vk6 X;
    public int T = 0;
    public int U = 0;
    public final wk6 V = new wk6();
    public final nn4 R = Y;

    public final wk6 a(Object obj, boolean z) {
        int iCompareTo;
        wk6 wk6Var;
        wk6 wk6Var2 = this.S;
        nn4 nn4Var = Y;
        nn4 nn4Var2 = this.R;
        if (wk6Var2 != null) {
            Comparable comparable = nn4Var2 == nn4Var ? (Comparable) obj : null;
            while (true) {
                Object obj2 = wk6Var2.W;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : nn4Var2.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return wk6Var2;
                }
                wk6 wk6Var3 = iCompareTo < 0 ? wk6Var2.S : wk6Var2.T;
                if (wk6Var3 == null) {
                    break;
                }
                wk6Var2 = wk6Var3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z) {
            return null;
        }
        wk6 wk6Var4 = this.V;
        if (wk6Var2 != null) {
            wk6 wk6Var5 = new wk6(wk6Var2, obj, wk6Var4, wk6Var4.V);
            if (iCompareTo < 0) {
                wk6Var2.S = wk6Var5;
            } else {
                wk6Var2.T = wk6Var5;
            }
            c(wk6Var2, true);
            wk6Var = wk6Var5;
        } else {
            if (nn4Var2 == nn4Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            wk6Var = new wk6(null, obj, wk6Var4, wk6Var4.V);
            this.S = wk6Var;
        }
        this.T++;
        this.U++;
        return wk6Var;
    }

    public final void b(wk6 wk6Var, boolean z) {
        wk6 wk6Var2;
        wk6 wk6Var3;
        int i;
        if (z) {
            wk6 wk6Var4 = wk6Var.V;
            wk6Var4.U = wk6Var.U;
            wk6Var.U.V = wk6Var4;
        }
        wk6 wk6Var5 = wk6Var.S;
        wk6 wk6Var6 = wk6Var.T;
        wk6 wk6Var7 = wk6Var.R;
        int i2 = 0;
        if (wk6Var5 == null || wk6Var6 == null) {
            if (wk6Var5 != null) {
                d(wk6Var, wk6Var5);
                wk6Var.S = null;
            } else if (wk6Var6 != null) {
                d(wk6Var, wk6Var6);
                wk6Var.T = null;
            } else {
                d(wk6Var, null);
            }
            c(wk6Var7, false);
            this.T--;
            this.U++;
            return;
        }
        if (wk6Var5.Y > wk6Var6.Y) {
            do {
                wk6Var3 = wk6Var5;
                wk6Var5 = wk6Var5.T;
            } while (wk6Var5 != null);
        } else {
            do {
                wk6Var2 = wk6Var6;
                wk6Var6 = wk6Var6.S;
            } while (wk6Var6 != null);
            wk6Var3 = wk6Var2;
        }
        b(wk6Var3, false);
        wk6 wk6Var8 = wk6Var.S;
        if (wk6Var8 != null) {
            i = wk6Var8.Y;
            wk6Var3.S = wk6Var8;
            wk6Var8.R = wk6Var3;
            wk6Var.S = null;
        } else {
            i = 0;
        }
        wk6 wk6Var9 = wk6Var.T;
        if (wk6Var9 != null) {
            i2 = wk6Var9.Y;
            wk6Var3.T = wk6Var9;
            wk6Var9.R = wk6Var3;
            wk6Var.T = null;
        }
        wk6Var3.Y = Math.max(i, i2) + 1;
        d(wk6Var, wk6Var3);
    }

    public final void c(wk6 wk6Var, boolean z) {
        while (wk6Var != null) {
            wk6 wk6Var2 = wk6Var.S;
            wk6 wk6Var3 = wk6Var.T;
            int i = wk6Var2 != null ? wk6Var2.Y : 0;
            int i2 = wk6Var3 != null ? wk6Var3.Y : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                wk6 wk6Var4 = wk6Var3.S;
                wk6 wk6Var5 = wk6Var3.T;
                int i4 = (wk6Var4 != null ? wk6Var4.Y : 0) - (wk6Var5 != null ? wk6Var5.Y : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    f(wk6Var);
                } else {
                    h(wk6Var3);
                    f(wk6Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                wk6 wk6Var6 = wk6Var2.S;
                wk6 wk6Var7 = wk6Var2.T;
                int i5 = (wk6Var6 != null ? wk6Var6.Y : 0) - (wk6Var7 != null ? wk6Var7.Y : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    h(wk6Var);
                } else {
                    f(wk6Var2);
                    h(wk6Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                wk6Var.Y = i + 1;
                if (z) {
                    return;
                }
            } else {
                wk6Var.Y = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            wk6Var = wk6Var.R;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.S = null;
        this.T = 0;
        this.U++;
        wk6 wk6Var = this.V;
        wk6Var.V = wk6Var;
        wk6Var.U = wk6Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        wk6 wk6VarA = null;
        if (obj != null) {
            try {
                wk6VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return wk6VarA != null;
    }

    public final void d(wk6 wk6Var, wk6 wk6Var2) {
        wk6 wk6Var3 = wk6Var.R;
        wk6Var.R = null;
        if (wk6Var2 != null) {
            wk6Var2.R = wk6Var3;
        }
        if (wk6Var3 == null) {
            this.S = wk6Var2;
        } else if (wk6Var3.S == wk6Var) {
            wk6Var3.S = wk6Var2;
        } else {
            wk6Var3.T = wk6Var2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        vk6 vk6Var = this.W;
        if (vk6Var != null) {
            return vk6Var;
        }
        vk6 vk6Var2 = new vk6(this, 0);
        this.W = vk6Var2;
        return vk6Var2;
    }

    public final void f(wk6 wk6Var) {
        wk6 wk6Var2 = wk6Var.S;
        wk6 wk6Var3 = wk6Var.T;
        wk6 wk6Var4 = wk6Var3.S;
        wk6 wk6Var5 = wk6Var3.T;
        wk6Var.T = wk6Var4;
        if (wk6Var4 != null) {
            wk6Var4.R = wk6Var;
        }
        d(wk6Var, wk6Var3);
        wk6Var3.S = wk6Var;
        wk6Var.R = wk6Var3;
        int iMax = Math.max(wk6Var2 != null ? wk6Var2.Y : 0, wk6Var4 != null ? wk6Var4.Y : 0) + 1;
        wk6Var.Y = iMax;
        wk6Var3.Y = Math.max(iMax, wk6Var5 != null ? wk6Var5.Y : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        wk6 wk6VarA;
        if (obj != null) {
            try {
                wk6VarA = a(obj, false);
            } catch (ClassCastException unused) {
                wk6VarA = null;
            }
        } else {
            wk6VarA = null;
        }
        if (wk6VarA != null) {
            return wk6VarA.X;
        }
        return null;
    }

    public final void h(wk6 wk6Var) {
        wk6 wk6Var2 = wk6Var.S;
        wk6 wk6Var3 = wk6Var.T;
        wk6 wk6Var4 = wk6Var2.S;
        wk6 wk6Var5 = wk6Var2.T;
        wk6Var.S = wk6Var5;
        if (wk6Var5 != null) {
            wk6Var5.R = wk6Var;
        }
        d(wk6Var, wk6Var2);
        wk6Var2.T = wk6Var;
        wk6Var.R = wk6Var2;
        int iMax = Math.max(wk6Var3 != null ? wk6Var3.Y : 0, wk6Var5 != null ? wk6Var5.Y : 0) + 1;
        wk6Var.Y = iMax;
        wk6Var2.Y = Math.max(iMax, wk6Var4 != null ? wk6Var4.Y : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        vk6 vk6Var = this.X;
        if (vk6Var != null) {
            return vk6Var;
        }
        vk6 vk6Var2 = new vk6(this, 1);
        this.X = vk6Var2;
        return vk6Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        wk6 wk6VarA = a(obj, true);
        Object obj3 = wk6VarA.X;
        wk6VarA.X = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        wk6 wk6VarA;
        if (obj != null) {
            try {
                wk6VarA = a(obj, false);
            } catch (ClassCastException unused) {
                wk6VarA = null;
            }
        } else {
            wk6VarA = null;
        }
        if (wk6VarA != null) {
            b(wk6VarA, true);
        }
        if (wk6VarA != null) {
            return wk6VarA.X;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.T;
    }
}

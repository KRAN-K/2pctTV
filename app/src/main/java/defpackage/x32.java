package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x32 extends AbstractMap implements Serializable {
    public static final be2 Z = new be2(29);
    public final boolean S;
    public w32 T;
    public final w32 W;
    public u32 X;
    public u32 Y;
    public int U = 0;
    public int V = 0;
    public final Comparator R = Z;

    public x32(boolean z) {
        this.S = z;
        this.W = new w32(z);
    }

    public final w32 a(Object obj, boolean z) {
        int iCompareTo;
        w32 w32Var;
        w32 w32Var2 = this.T;
        be2 be2Var = Z;
        Comparator comparator = this.R;
        if (w32Var2 != null) {
            Comparable comparable = comparator == be2Var ? (Comparable) obj : null;
            while (true) {
                Object obj2 = w32Var2.W;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return w32Var2;
                }
                w32 w32Var3 = iCompareTo < 0 ? w32Var2.S : w32Var2.T;
                if (w32Var3 == null) {
                    break;
                }
                w32Var2 = w32Var3;
            }
        } else {
            iCompareTo = 0;
        }
        w32 w32Var4 = w32Var2;
        if (!z) {
            return null;
        }
        w32 w32Var5 = this.W;
        if (w32Var4 != null) {
            w32Var = new w32(this.S, w32Var4, obj, w32Var5, w32Var5.V);
            if (iCompareTo < 0) {
                w32Var4.S = w32Var;
            } else {
                w32Var4.T = w32Var;
            }
            b(w32Var4, true);
        } else {
            if (comparator == be2Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            w32Var = new w32(this.S, w32Var4, obj, w32Var5, w32Var5.V);
            this.T = w32Var;
        }
        this.U++;
        this.V++;
        return w32Var;
    }

    public final void b(w32 w32Var, boolean z) {
        while (w32Var != null) {
            w32 w32Var2 = w32Var.S;
            w32 w32Var3 = w32Var.T;
            int i = w32Var2 != null ? w32Var2.Z : 0;
            int i2 = w32Var3 != null ? w32Var3.Z : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                w32 w32Var4 = w32Var3.S;
                w32 w32Var5 = w32Var3.T;
                int i4 = (w32Var4 != null ? w32Var4.Z : 0) - (w32Var5 != null ? w32Var5.Z : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    f(w32Var);
                } else {
                    h(w32Var3);
                    f(w32Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                w32 w32Var6 = w32Var2.S;
                w32 w32Var7 = w32Var2.T;
                int i5 = (w32Var6 != null ? w32Var6.Z : 0) - (w32Var7 != null ? w32Var7.Z : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    h(w32Var);
                } else {
                    f(w32Var2);
                    h(w32Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                w32Var.Z = i + 1;
                if (z) {
                    return;
                }
            } else {
                w32Var.Z = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            w32Var = w32Var.R;
        }
    }

    public final void c(w32 w32Var, boolean z) {
        w32 w32Var2;
        w32 w32Var3;
        int i;
        if (z) {
            w32 w32Var4 = w32Var.V;
            w32Var4.U = w32Var.U;
            w32Var.U.V = w32Var4;
        }
        w32 w32Var5 = w32Var.S;
        w32 w32Var6 = w32Var.T;
        w32 w32Var7 = w32Var.R;
        int i2 = 0;
        if (w32Var5 == null || w32Var6 == null) {
            if (w32Var5 != null) {
                d(w32Var, w32Var5);
                w32Var.S = null;
            } else if (w32Var6 != null) {
                d(w32Var, w32Var6);
                w32Var.T = null;
            } else {
                d(w32Var, null);
            }
            b(w32Var7, false);
            this.U--;
            this.V++;
            return;
        }
        if (w32Var5.Z > w32Var6.Z) {
            w32 w32Var8 = w32Var5.T;
            while (true) {
                w32 w32Var9 = w32Var8;
                w32Var3 = w32Var5;
                w32Var5 = w32Var9;
                if (w32Var5 == null) {
                    break;
                } else {
                    w32Var8 = w32Var5.T;
                }
            }
        } else {
            w32 w32Var10 = w32Var6.S;
            while (true) {
                w32Var2 = w32Var6;
                w32Var6 = w32Var10;
                if (w32Var6 == null) {
                    break;
                } else {
                    w32Var10 = w32Var6.S;
                }
            }
            w32Var3 = w32Var2;
        }
        c(w32Var3, false);
        w32 w32Var11 = w32Var.S;
        if (w32Var11 != null) {
            i = w32Var11.Z;
            w32Var3.S = w32Var11;
            w32Var11.R = w32Var3;
            w32Var.S = null;
        } else {
            i = 0;
        }
        w32 w32Var12 = w32Var.T;
        if (w32Var12 != null) {
            i2 = w32Var12.Z;
            w32Var3.T = w32Var12;
            w32Var12.R = w32Var3;
            w32Var.T = null;
        }
        w32Var3.Z = Math.max(i, i2) + 1;
        d(w32Var, w32Var3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.T = null;
        this.U = 0;
        this.V++;
        w32 w32Var = this.W;
        w32Var.V = w32Var;
        w32Var.U = w32Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        w32 w32VarA = null;
        if (obj != null) {
            try {
                w32VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return w32VarA != null;
    }

    public final void d(w32 w32Var, w32 w32Var2) {
        w32 w32Var3 = w32Var.R;
        w32Var.R = null;
        if (w32Var2 != null) {
            w32Var2.R = w32Var3;
        }
        if (w32Var3 == null) {
            this.T = w32Var2;
        } else if (w32Var3.S == w32Var) {
            w32Var3.S = w32Var2;
        } else {
            w32Var3.T = w32Var2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        u32 u32Var = this.X;
        if (u32Var != null) {
            return u32Var;
        }
        u32 u32Var2 = new u32(this, 0);
        this.X = u32Var2;
        return u32Var2;
    }

    public final void f(w32 w32Var) {
        w32 w32Var2 = w32Var.S;
        w32 w32Var3 = w32Var.T;
        w32 w32Var4 = w32Var3.S;
        w32 w32Var5 = w32Var3.T;
        w32Var.T = w32Var4;
        if (w32Var4 != null) {
            w32Var4.R = w32Var;
        }
        d(w32Var, w32Var3);
        w32Var3.S = w32Var;
        w32Var.R = w32Var3;
        int iMax = Math.max(w32Var2 != null ? w32Var2.Z : 0, w32Var4 != null ? w32Var4.Z : 0) + 1;
        w32Var.Z = iMax;
        w32Var3.Z = Math.max(iMax, w32Var5 != null ? w32Var5.Z : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        w32 w32VarA;
        if (obj != null) {
            try {
                w32VarA = a(obj, false);
            } catch (ClassCastException unused) {
                w32VarA = null;
            }
        } else {
            w32VarA = null;
        }
        if (w32VarA != null) {
            return w32VarA.Y;
        }
        return null;
    }

    public final void h(w32 w32Var) {
        w32 w32Var2 = w32Var.S;
        w32 w32Var3 = w32Var.T;
        w32 w32Var4 = w32Var2.S;
        w32 w32Var5 = w32Var2.T;
        w32Var.S = w32Var5;
        if (w32Var5 != null) {
            w32Var5.R = w32Var;
        }
        d(w32Var, w32Var2);
        w32Var2.T = w32Var;
        w32Var.R = w32Var2;
        int iMax = Math.max(w32Var3 != null ? w32Var3.Z : 0, w32Var5 != null ? w32Var5.Z : 0) + 1;
        w32Var.Z = iMax;
        w32Var2.Z = Math.max(iMax, w32Var4 != null ? w32Var4.Z : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        u32 u32Var = this.Y;
        if (u32Var != null) {
            return u32Var;
        }
        u32 u32Var2 = new u32(this, 1);
        this.Y = u32Var2;
        return u32Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.S) {
            throw new NullPointerException("value == null");
        }
        w32 w32VarA = a(obj, true);
        Object obj3 = w32VarA.Y;
        w32VarA.Y = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        w32 w32VarA;
        if (obj != null) {
            try {
                w32VarA = a(obj, false);
            } catch (ClassCastException unused) {
                w32VarA = null;
            }
        } else {
            w32VarA = null;
        }
        if (w32VarA != null) {
            c(w32VarA, true);
        }
        if (w32VarA != null) {
            return w32VarA.Y;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.U;
    }
}

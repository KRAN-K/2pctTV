package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ci5 implements Map, Serializable {
    public static final ci5 Y;
    public static final ci5 Z;
    public final /* synthetic */ int R;
    public final transient Object S;
    public final transient Object[] T;
    public final transient int U;
    public transient AbstractCollection V;
    public transient AbstractCollection W;
    public transient AbstractCollection X;

    static {
        int i = 0;
        Object obj = null;
        Y = new ci5(i, 0, obj, new Object[0]);
        Z = new ci5(i, 1, obj, new Object[0]);
    }

    public /* synthetic */ ci5(int i, int i2, Object obj, Object[] objArr) {
        this.R = i2;
        this.S = obj;
        this.T = objArr;
        this.U = i;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], byte[]], vars: [r4v4 ??, r4v10 ??, r4v5 ??, r4v8 ??, r4v6 ??, r4v7 ??, r4v9 ??, r4v12 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:818)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        */
    public static void a(java.util.Set r18) {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci5.a(java.util.Set):void");
    }

    public fh5 b() {
        sh5 sh5Var = (sh5) this.V;
        if (sh5Var != null) {
            return sh5Var;
        }
        sh5 sh5Var2 = new sh5(this, this.T, this.U);
        this.V = sh5Var2;
        return sh5Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.R) {
            case 0:
                return get(obj) != null;
            default:
                return get(obj) != null;
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.R) {
            case 0:
                ai5 ai5Var = (ai5) this.X;
                if (ai5Var == null) {
                    ai5Var = new ai5(this.T, 1, this.U);
                    this.X = ai5Var;
                }
                return ai5Var.contains(obj);
            default:
                js5 js5Var = (js5) this.X;
                if (js5Var == null) {
                    js5Var = new js5(this.T, 1, this.U);
                    this.X = js5Var;
                }
                return js5Var.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.R) {
            case 0:
                return b();
            default:
                as5 as5Var = (as5) this.V;
                if (as5Var != null) {
                    return as5Var;
                }
                as5 as5Var2 = new as5(this, this.T, this.U);
                this.V = as5Var2;
                return as5Var2;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.R) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return b().equals(((Map) obj).entrySet());
                }
                return false;
            default:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:6:0x0008  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.R) {
            case 0:
                if (obj == null) {
                    obj2 = null;
                } else {
                    Object[] objArr = this.T;
                    if (this.U == 1) {
                        Object obj4 = objArr[0];
                        obj4.getClass();
                        if (obj4.equals(obj)) {
                            obj2 = objArr[1];
                            obj2.getClass();
                        } else {
                            obj2 = null;
                        }
                    } else {
                        Object obj5 = this.S;
                        if (obj5 == null) {
                            obj2 = null;
                        } else if (obj5 instanceof byte[]) {
                            byte[] bArr = (byte[]) obj5;
                            int length = bArr.length - 1;
                            int iB = bi5.b(obj.hashCode());
                            while (true) {
                                int i = iB & length;
                                int i2 = bArr[i] & 255;
                                if (i2 == 255) {
                                    obj2 = null;
                                } else if (obj.equals(objArr[i2])) {
                                    obj2 = objArr[i2 ^ 1];
                                } else {
                                    iB = i + 1;
                                }
                            }
                        } else if (obj5 instanceof short[]) {
                            short[] sArr = (short[]) obj5;
                            int length2 = sArr.length - 1;
                            int iB2 = bi5.b(obj.hashCode());
                            while (true) {
                                int i3 = iB2 & length2;
                                char c = (char) sArr[i3];
                                if (c != 65535) {
                                    if (obj.equals(objArr[c])) {
                                        obj2 = objArr[c ^ 1];
                                    } else {
                                        iB2 = i3 + 1;
                                    }
                                }
                            }
                            obj2 = null;
                        } else {
                            int[] iArr = (int[]) obj5;
                            int length3 = iArr.length - 1;
                            int iB3 = bi5.b(obj.hashCode());
                            while (true) {
                                int i4 = iB3 & length3;
                                int i5 = iArr[i4];
                                if (i5 != -1) {
                                    if (obj.equals(objArr[i5])) {
                                        obj2 = objArr[i5 ^ 1];
                                    } else {
                                        iB3 = i4 + 1;
                                    }
                                }
                            }
                            obj2 = null;
                        }
                    }
                }
                if (obj2 == null) {
                    return null;
                }
                return obj2;
            default:
                if (obj == null) {
                    obj3 = null;
                } else {
                    int i6 = this.U;
                    Object[] objArr2 = this.T;
                    if (i6 == 1) {
                        Object obj6 = objArr2[0];
                        obj6.getClass();
                        if (obj6.equals(obj)) {
                            obj3 = objArr2[1];
                            obj3.getClass();
                        } else {
                            obj3 = null;
                        }
                    } else {
                        Object obj7 = this.S;
                        if (obj7 == null) {
                            obj3 = null;
                        } else if (obj7 instanceof byte[]) {
                            byte[] bArr2 = (byte[]) obj7;
                            int length4 = bArr2.length - 1;
                            int iJ = ej5.j(obj.hashCode());
                            while (true) {
                                int i7 = iJ & length4;
                                int i8 = bArr2[i7] & 255;
                                if (i8 != 255) {
                                    if (obj.equals(objArr2[i8])) {
                                        obj3 = objArr2[i8 ^ 1];
                                    } else {
                                        iJ = i7 + 1;
                                    }
                                }
                            }
                            obj3 = null;
                        } else if (obj7 instanceof short[]) {
                            short[] sArr2 = (short[]) obj7;
                            int length5 = sArr2.length - 1;
                            int iJ2 = ej5.j(obj.hashCode());
                            while (true) {
                                int i9 = iJ2 & length5;
                                char c2 = (char) sArr2[i9];
                                if (c2 == 65535) {
                                    obj3 = null;
                                } else if (obj.equals(objArr2[c2])) {
                                    obj3 = objArr2[c2 ^ 1];
                                } else {
                                    iJ2 = i9 + 1;
                                }
                            }
                        } else {
                            int[] iArr2 = (int[]) obj7;
                            int length6 = iArr2.length - 1;
                            int iJ3 = ej5.j(obj.hashCode());
                            while (true) {
                                int i10 = iJ3 & length6;
                                int i11 = iArr2[i10];
                                if (i11 != -1) {
                                    if (obj.equals(objArr2[i11])) {
                                        obj3 = objArr2[i11 ^ 1];
                                    } else {
                                        iJ3 = i10 + 1;
                                    }
                                }
                            }
                            obj3 = null;
                        }
                    }
                }
                if (obj3 == null) {
                    return null;
                }
                return obj3;
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            default:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.R) {
            case 0:
                Iterator it = b().iterator();
                int iHashCode = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    iHashCode += next != null ? next.hashCode() : 0;
                }
                return iHashCode;
            default:
                as5 as5Var = (as5) this.V;
                if (as5Var == null) {
                    as5Var = new as5(this, this.T, this.U);
                    this.V = as5Var;
                }
                Iterator it2 = as5Var.iterator();
                int iHashCode2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    iHashCode2 += next2 != null ? next2.hashCode() : 0;
                }
                return iHashCode2;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.R) {
            case 0:
                return size() == 0;
            default:
                return size() == 0;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.R) {
            case 0:
                xh5 xh5Var = (xh5) this.W;
                if (xh5Var != null) {
                    return xh5Var;
                }
                xh5 xh5Var2 = new xh5(this, new ai5(this.T, 0, this.U));
                this.W = xh5Var2;
                return xh5Var2;
            default:
                is5 is5Var = (is5) this.W;
                if (is5Var != null) {
                    return is5Var;
                }
                is5 is5Var2 = new is5(this, new js5(this.T, 0, this.U));
                this.W = is5Var2;
                return is5Var2;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.R) {
            case 0:
                break;
        }
        return this.U;
    }

    public final String toString() {
        switch (this.R) {
            case 0:
                int i = this.U;
                if (i < 0) {
                    throw new IllegalArgumentException(cd2.l(i, "size cannot be negative but was: "));
                }
                StringBuilder sb = new StringBuilder((int) Math.min(((long) i) * 8, 1073741824L));
                sb.append('{');
                boolean z = true;
                for (Map.Entry entry : (sh5) b()) {
                    if (!z) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z = false;
                }
                sb.append('}');
                return sb.toString();
            default:
                int i2 = this.U;
                if (i2 < 0) {
                    throw new IllegalArgumentException(cd2.l(i2, "size cannot be negative but was: "));
                }
                StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i2) * 8, 1073741824L));
                sb2.append('{');
                boolean z2 = true;
                for (Map.Entry entry2 : (as5) entrySet()) {
                    if (!z2) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z2 = false;
                }
                sb2.append('}');
                return sb2.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.R) {
            case 0:
                ai5 ai5Var = (ai5) this.X;
                if (ai5Var != null) {
                    return ai5Var;
                }
                ai5 ai5Var2 = new ai5(this.T, 1, this.U);
                this.X = ai5Var2;
                return ai5Var2;
            default:
                js5 js5Var = (js5) this.X;
                if (js5Var != null) {
                    return js5Var;
                }
                js5 js5Var2 = new js5(this.T, 1, this.U);
                this.X = js5Var2;
                return js5Var2;
        }
    }
}

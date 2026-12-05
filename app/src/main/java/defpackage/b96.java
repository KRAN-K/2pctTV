package defpackage;

import android.util.Log;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b96 {
    public int a;
    public int b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Object f;

    public b96(String str, va5 va5Var, int i, int i2, Integer num) {
        this.c = str;
        this.d = fk5.c(str);
        this.e = va5Var;
        this.a = i;
        this.b = i2;
        this.f = num;
    }

    public void a(nt0 nt0Var) {
        if (((HashSet) this.c).contains(nt0Var.a)) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        ((HashSet) this.d).add(nt0Var);
    }

    public me0 b() {
        if (((cf0) this.e) != null) {
            return new me0(new HashSet((HashSet) this.c), new HashSet((HashSet) this.d), this.a, this.b, (cf0) this.e, (HashSet) this.f);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public void c(int i, Class cls) {
        NavigableMap navigableMapH = h(cls);
        Integer num = (Integer) navigableMapH.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapH.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapH.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public void d(int i) {
        while (this.b > i) {
            Object objE = ((rt0) this.c).E();
            j26.b(objE);
            fy fyVarF = f(objE.getClass());
            this.b -= fyVarF.b() * fyVarF.a(objE);
            c(fyVarF.a(objE), objE.getClass());
            if (Log.isLoggable(fyVarF.c(), 2)) {
                fyVarF.a(objE);
            }
        }
    }

    public synchronized Object e(int i, Class cls) {
        n72 n72Var;
        int i2;
        try {
            Integer num = (Integer) h(cls).ceilingKey(Integer.valueOf(i));
            if (num == null || ((i2 = this.b) != 0 && this.a / i2 < 2 && num.intValue() > i * 8)) {
                o72 o72Var = (o72) this.d;
                j83 j83VarE1 = (j83) ((ArrayDeque) o72Var.S).poll();
                if (j83VarE1 == null) {
                    j83VarE1 = o72Var.e1();
                }
                n72Var = (n72) j83VarE1;
                n72Var.b = i;
                n72Var.c = cls;
            } else {
                o72 o72Var2 = (o72) this.d;
                int iIntValue = num.intValue();
                j83 j83VarE2 = (j83) ((ArrayDeque) o72Var2.S).poll();
                if (j83VarE2 == null) {
                    j83VarE2 = o72Var2.e1();
                }
                n72Var = (n72) j83VarE2;
                n72Var.b = iIntValue;
                n72Var.c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return g(n72Var, cls);
    }

    public fy f(Class cls) {
        fy fyVar;
        HashMap map = (HashMap) this.f;
        fy fyVar2 = (fy) map.get(cls);
        if (fyVar2 != null) {
            return fyVar2;
        }
        if (cls.equals(int[].class)) {
            fyVar = new fy(1);
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            fyVar = new fy(0);
        }
        map.put(cls, fyVar);
        return fyVar;
    }

    public Object g(n72 n72Var, Class cls) {
        fy fyVarF = f(cls);
        Object objR = ((rt0) this.c).r(n72Var);
        if (objR != null) {
            this.b -= fyVarF.b() * fyVarF.a(objR);
            c(fyVarF.a(objR), cls);
        }
        if (objR != null) {
            return objR;
        }
        Log.isLoggable(fyVarF.c(), 2);
        int i = n72Var.b;
        switch (fyVarF.a) {
            case 0:
                return new byte[i];
            default:
                return new int[i];
        }
    }

    public NavigableMap h(Class cls) {
        HashMap map = (HashMap) this.e;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public synchronized void i(Object obj) {
        Class<?> cls = obj.getClass();
        fy fyVarF = f(cls);
        int iA = fyVarF.a(obj);
        int iB = fyVarF.b() * iA;
        if (iB <= this.a / 2) {
            o72 o72Var = (o72) this.d;
            j83 j83VarE1 = (j83) ((ArrayDeque) o72Var.S).poll();
            if (j83VarE1 == null) {
                j83VarE1 = o72Var.e1();
            }
            n72 n72Var = (n72) j83VarE1;
            n72Var.b = iA;
            n72Var.c = cls;
            ((rt0) this.c).B(n72Var, obj);
            NavigableMap navigableMapH = h(cls);
            Integer num = (Integer) navigableMapH.get(Integer.valueOf(n72Var.b));
            Integer numValueOf = Integer.valueOf(n72Var.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapH.put(numValueOf, Integer.valueOf(iIntValue));
            this.b += iB;
            d(this.a);
        }
    }

    public b96(ii6 ii6Var) throws GeneralSecurityException {
        String strP = ii6Var.p();
        this.c = strP;
        if (strP.equals(j16.b)) {
            try {
                ef6 ef6VarO = ef6.o(ii6Var.o(), bb5.a());
                this.d = (ze6) e16.b(ii6Var);
                this.a = ef6VarO.m();
                return;
            } catch (tb5 e) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesGcmKeyFormat", e);
            }
        }
        if (strP.equals(j16.a)) {
            try {
                rd6 rd6VarN = rd6.n(ii6Var.o(), bb5.a());
                this.e = (nd6) e16.b(ii6Var);
                int iM = rd6VarN.o().m();
                this.b = iM;
                this.a = iM + rd6VarN.p().m();
                return;
            } catch (tb5 e2) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e2);
            }
        }
        if (!strP.equals(y36.a)) {
            throw new GeneralSecurityException("unsupported AEAD DEM key type: ".concat(strP));
        }
        try {
            qf6 qf6VarO = qf6.o(ii6Var.o(), bb5.a());
            this.f = (mf6) e16.b(ii6Var);
            this.a = qf6VarO.m();
        } catch (tb5 e3) {
            throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e3);
        }
    }

    public b96(int i) {
        this.c = new rt0(10);
        this.d = new o72(0);
        this.e = new HashMap();
        this.f = new HashMap();
        this.a = i;
    }

    public b96(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.c = hashSet;
        this.d = new HashSet();
        this.a = 0;
        this.b = 0;
        this.f = new HashSet();
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            m26.a(cls2, "Null interface");
        }
        Collections.addAll((HashSet) this.c, clsArr);
    }
}

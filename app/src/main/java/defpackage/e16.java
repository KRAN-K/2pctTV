package defpackage;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class e16 {
    public static final Logger a = Logger.getLogger(e16.class.getName());
    public static final AtomicReference b = new AtomicReference(new xz5());
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public static final ConcurrentHashMap f = new ConcurrentHashMap();
    public static final ConcurrentHashMap g = new ConcurrentHashMap();

    public static void a(String str) throws GeneralSecurityException {
        if (str == null) {
            throw new IllegalArgumentException("catalogueName must be non-null.");
        }
        Locale locale = Locale.US;
        if (e.get(str.toLowerCase(locale)) != null) {
            throw new ClassCastException();
        }
        String strP = cd2.p("no catalogue found for ", str, ". ");
        if (str.toLowerCase(locale).startsWith("tinkaead")) {
            strP = strP.concat("Maybe call AeadConfig.register().");
        }
        if (str.toLowerCase(locale).startsWith("tinkdeterministicaead")) {
            strP = String.valueOf(strP).concat("Maybe call DeterministicAeadConfig.register().");
        } else if (str.toLowerCase(locale).startsWith("tinkstreamingaead")) {
            strP = String.valueOf(strP).concat("Maybe call StreamingAeadConfig.register().");
        } else if (str.toLowerCase(locale).startsWith("tinkhybriddecrypt") || str.toLowerCase(locale).startsWith("tinkhybridencrypt")) {
            strP = String.valueOf(strP).concat("Maybe call HybridConfig.register().");
        } else if (str.toLowerCase(locale).startsWith("tinkmac")) {
            strP = String.valueOf(strP).concat("Maybe call MacConfig.register().");
        } else if (str.toLowerCase(locale).startsWith("tinkpublickeysign") || str.toLowerCase(locale).startsWith("tinkpublickeyverify")) {
            strP = String.valueOf(strP).concat("Maybe call SignatureConfig.register().");
        } else if (str.toLowerCase(locale).startsWith("tink")) {
            strP = String.valueOf(strP).concat("Maybe call TinkConfig.register().");
        }
        throw new GeneralSecurityException(strP);
    }

    public static synchronized qa5 b(ii6 ii6Var) {
        cs csVarE;
        qa5 qa5VarB1;
        try {
            k65 k65VarZzb = ((xz5) b.get()).d(ii6Var.p()).zzb();
            if (!((Boolean) d.get(ii6Var.p())).booleanValue()) {
                throw new GeneralSecurityException("newKey-operation not permitted for key type ".concat(String.valueOf(ii6Var.p())));
            }
            va5 va5VarO = ii6Var.o();
            k65VarZzb.getClass();
            try {
                csVarE = ((iv3) k65VarZzb.S).e();
                qa5VarB1 = csVarE.b1(va5VarO);
                csVarE.d1(qa5VarB1);
            } catch (tb5 e2) {
                throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) ((iv3) k65VarZzb.S).e().S).getName()), e2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return csVarE.a1(qa5VarB1);
    }

    public static Object c(String str, hb5 hb5Var, Class cls) throws GeneralSecurityException {
        k65 k65VarA = ((xz5) b.get()).a(cls, str);
        iv3 iv3Var = (iv3) k65VarA.S;
        String strConcat = "Expected proto of type ".concat(((Class) iv3Var.a).getName());
        if (!((Class) iv3Var.a).isInstance(hb5Var)) {
            throw new GeneralSecurityException(strConcat);
        }
        iv3 iv3Var2 = (iv3) k65VarA.S;
        Class cls2 = (Class) k65VarA.T;
        if (Void.class.equals(cls2)) {
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        }
        iv3Var2.i(hb5Var);
        return iv3Var2.k(hb5Var, cls2);
    }

    public static synchronized void d(g46 g46Var, iv3 iv3Var) {
        try {
            AtomicReference atomicReference = b;
            xz5 xz5Var = new xz5((xz5) atomicReference.get());
            xz5Var.b(g46Var, iv3Var);
            String strH = g46Var.h();
            String strH2 = iv3Var.h();
            g(strH, g46Var.e().c1(), true);
            g(strH2, Collections.EMPTY_MAP, false);
            if (!((xz5) atomicReference.get()).a.containsKey(strH)) {
                c.put(strH, new t14(13));
                h(g46Var.h(), g46Var.e().c1());
            }
            ConcurrentHashMap concurrentHashMap = d;
            concurrentHashMap.put(strH, Boolean.TRUE);
            concurrentHashMap.put(strH2, Boolean.FALSE);
            atomicReference.set(xz5Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void e(iv3 iv3Var) {
        try {
            AtomicReference atomicReference = b;
            xz5 xz5Var = new xz5((xz5) atomicReference.get());
            xz5Var.c(iv3Var);
            String strH = iv3Var.h();
            g(strH, iv3Var.e().c1(), true);
            if (!((xz5) atomicReference.get()).a.containsKey(strH)) {
                c.put(strH, new t14(13));
                h(strH, iv3Var.e().c1());
            }
            d.put(strH, Boolean.TRUE);
            atomicReference.set(xz5Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void f(a16 a16Var) {
        try {
            Class clsZzb = a16Var.zzb();
            ConcurrentHashMap concurrentHashMap = f;
            if (concurrentHashMap.containsKey(clsZzb)) {
                a16 a16Var2 = (a16) concurrentHashMap.get(clsZzb);
                if (!a16Var.getClass().getName().equals(a16Var2.getClass().getName())) {
                    a.logp(Level.WARNING, "com.google.crypto.tink.Registry", "registerPrimitiveWrapper", "Attempted overwrite of a registered PrimitiveWrapper for type ".concat(clsZzb.toString()));
                    throw new GeneralSecurityException("PrimitiveWrapper for primitive (" + clsZzb.getName() + ") is already registered to be " + a16Var2.getClass().getName() + ", cannot be re-registered with " + a16Var.getClass().getName());
                }
            }
            concurrentHashMap.put(clsZzb, a16Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void g(String str, Map map, boolean z) {
        if (z) {
            try {
                ConcurrentHashMap concurrentHashMap = d;
                if (concurrentHashMap.containsKey(str) && !((Boolean) concurrentHashMap.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
                }
                if (((xz5) b.get()).a.containsKey(str)) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (!g.containsKey(entry.getKey())) {
                            throw new GeneralSecurityException("Attempted to register a new key template " + ((String) entry.getKey()) + " from an existing key manager of type " + str);
                        }
                    }
                } else {
                    for (Map.Entry entry2 : map.entrySet()) {
                        if (g.containsKey(entry2.getKey())) {
                            throw new GeneralSecurityException("Attempted overwrite of a registered key template ".concat(String.valueOf((String) entry2.getKey())));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void h(String str, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            byte[] bArrB = ((qa5) ((l76) entry.getValue()).a).b();
            int i = ((l76) entry.getValue()).b;
            hi6 hi6VarM = ii6.m();
            if (hi6VarM.T) {
                hi6VarM.h();
                hi6VarM.T = false;
            }
            ii6.q((ii6) hi6VarM.S, str);
            ua5 ua5VarI = va5.i(0, bArrB, bArrB.length);
            if (hi6VarM.T) {
                hi6VarM.h();
                hi6VarM.T = false;
            }
            ((ii6) hi6VarM.S).zzf = ua5VarI;
            int i2 = i - 1;
            int i3 = i2 != 0 ? i2 != 1 ? 5 : 4 : 3;
            if (hi6VarM.T) {
                hi6VarM.h();
                hi6VarM.T = false;
            }
            ((ii6) hi6VarM.S).zzg = q06.d(i3);
            g.put(str2, new a06((ii6) hi6VarM.e()));
        }
    }
}

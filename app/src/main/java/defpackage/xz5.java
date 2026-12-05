package defpackage;

import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xz5 {
    public static final Logger b = Logger.getLogger(xz5.class.getName());
    public final ConcurrentHashMap a;

    public xz5() {
        this.a = new ConcurrentHashMap();
    }

    public final k65 a(Class cls, String str) {
        uz5 uz5VarD = d(str);
        if (uz5VarD.zze().contains(cls)) {
            return uz5VarD.zza(cls);
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(uz5VarD.zzc());
        Set<Class> setZze = uz5VarD.zze();
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Class cls2 : setZze) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(cls2.getCanonicalName());
            z = false;
        }
        String string = sb.toString();
        StringBuilder sbT = t00.t("Primitive type ", name, " not supported by key manager of type ", strValueOf, ", supported primitives: ");
        sbT.append(string);
        throw new GeneralSecurityException(sbT.toString());
    }

    public final synchronized void b(g46 g46Var, iv3 iv3Var) {
        Class clsZzd;
        try {
            int iJ = iv3Var.j();
            if (!zj5.c(1)) {
                throw new GeneralSecurityException("failed to register key manager " + String.valueOf(g46Var.getClass()) + " as it is not FIPS compatible.");
            }
            if (!zj5.c(iJ)) {
                throw new GeneralSecurityException("failed to register key manager " + String.valueOf(iv3Var.getClass()) + " as it is not FIPS compatible.");
            }
            String strH = g46Var.h();
            String strH2 = iv3Var.h();
            if (this.a.containsKey(strH) && ((uz5) this.a.get(strH)).zzd() != null && (clsZzd = ((uz5) this.a.get(strH)).zzd()) != null && !clsZzd.getName().equals(iv3Var.getClass().getName())) {
                b.logp(Level.WARNING, "com.google.crypto.tink.KeyManagerRegistry", "registerAsymmetricKeyManagers", "Attempted overwrite of a registered key manager for key type " + strH + " with inconsistent public key type " + strH2);
                throw new GeneralSecurityException("public key manager corresponding to " + g46Var.getClass().getName() + " is already registered with " + clsZzd.getName() + ", cannot be re-registered with " + iv3Var.getClass().getName());
            }
            e(new sz5(g46Var, iv3Var), true);
            e(new rz5(iv3Var), false);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(iv3 iv3Var) {
        if (!zj5.c(iv3Var.j())) {
            throw new GeneralSecurityException("failed to register key manager " + String.valueOf(iv3Var.getClass()) + " as it is not FIPS compatible.");
        }
        e(new rz5(iv3Var), false);
    }

    public final synchronized uz5 d(String str) {
        if (!this.a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type ".concat(String.valueOf(str)));
        }
        return (uz5) this.a.get(str);
    }

    public final synchronized void e(uz5 uz5Var, boolean z) {
        try {
            String strH = ((iv3) uz5Var.zzb().S).h();
            uz5 uz5Var2 = (uz5) this.a.get(strH);
            if (uz5Var2 != null && !uz5Var2.zzc().equals(uz5Var.zzc())) {
                b.logp(Level.WARNING, "com.google.crypto.tink.KeyManagerRegistry", "registerKeyManagerContainer", "Attempted overwrite of a registered key manager for key type ".concat(strH));
                throw new GeneralSecurityException("typeUrl (" + strH + ") is already registered with " + uz5Var2.zzc().getName() + ", cannot be re-registered with " + uz5Var.zzc().getName());
            }
            if (z) {
                this.a.put(strH, uz5Var);
            } else {
                this.a.putIfAbsent(strH, uz5Var);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public xz5(xz5 xz5Var) {
        this.a = new ConcurrentHashMap(xz5Var.a);
    }
}

package defpackage;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zj6 {
    public static final Logger b = Logger.getLogger(zj6.class.getName());
    public static final ArrayList c;
    public static final boolean d;
    public static final zj6 e;
    public static final zj6 f;
    public static final zj6 g;
    public static final zj6 h;
    public static final zj6 i;
    public final ck6 a;

    static {
        if (r36.a()) {
            c = b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt");
            d = false;
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            c = b("GmsCore_OpenSSL", "AndroidOpenSSL");
            d = true;
        } else {
            c = new ArrayList();
            d = true;
        }
        e = new zj6(new s14(18));
        f = new zj6(new t14(19));
        g = new zj6(new t14(18));
        h = new zj6(new s14(19));
        i = new zj6(new n34());
    }

    public zj6(ck6 ck6Var) {
        this.a = ck6Var;
    }

    public static ArrayList b(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            } else {
                b.logp(Level.INFO, "com.google.crypto.tink.subtle.EngineFactory", "toProviderList", cd2.p("Provider ", str, " not available"));
            }
        }
        return arrayList;
    }

    public final Object a(String str) throws GeneralSecurityException {
        ArrayList arrayList = c;
        int size = arrayList.size();
        int i2 = 0;
        Exception exc = null;
        while (true) {
            ck6 ck6Var = this.a;
            if (i2 >= size) {
                if (d) {
                    return ck6Var.b(str, null);
                }
                throw new GeneralSecurityException("No good Provider found.", exc);
            }
            Object obj = arrayList.get(i2);
            i2++;
            try {
                return ck6Var.b(str, (Provider) obj);
            } catch (Exception e2) {
                if (exc == null) {
                    exc = e2;
                }
            }
        }
    }
}

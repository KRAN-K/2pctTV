package defpackage;

import android.net.Uri;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i65 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public i65(x96 x96Var) {
        this.a = new HashMap(x96Var.a);
        this.b = new HashMap(x96Var.b);
        this.c = new HashMap(x96Var.c);
        this.d = new HashMap(x96Var.d);
    }

    public static Uri g(Uri uri, String str) throws lk5 {
        try {
            if (uri == null) {
                throw null;
            }
            try {
                if (uri.getHost().equals("ad.doubleclick.net")) {
                    if (uri.toString().contains("dc_ms=")) {
                        throw new lk5("Parameter already exists: dc_ms");
                    }
                    String string = uri.toString();
                    int iIndexOf = string.indexOf(";adurl");
                    if (iIndexOf != -1) {
                        int i = iIndexOf + 1;
                        return Uri.parse(string.substring(0, i) + "dc_ms=" + str + ";" + string.substring(i));
                    }
                    String encodedPath = uri.getEncodedPath();
                    int iIndexOf2 = string.indexOf(encodedPath);
                    return Uri.parse(string.substring(0, encodedPath.length() + iIndexOf2) + ";dc_ms=" + str + ";" + string.substring(iIndexOf2 + encodedPath.length()));
                }
            } catch (NullPointerException unused) {
            }
            if (uri.getQueryParameter(TranslateLanguage.MALAY) != null) {
                throw new lk5("Query parameter already exists: ms");
            }
            String string2 = uri.toString();
            int iIndexOf3 = string2.indexOf("&adurl");
            if (iIndexOf3 == -1) {
                iIndexOf3 = string2.indexOf("?adurl");
            }
            if (iIndexOf3 == -1) {
                return uri.buildUpon().appendQueryParameter(TranslateLanguage.MALAY, str).build();
            }
            int i2 = iIndexOf3 + 1;
            return Uri.parse(string2.substring(0, i2) + "ms=" + str + "&" + string2.substring(i2));
        } catch (UnsupportedOperationException unused2) {
            throw new lk5("Provided Uri is not in a valid state");
        }
    }

    public void a(Runnable runnable) {
        ((id) this.a).execute(runnable);
    }

    public void b(z66 z66Var) throws GeneralSecurityException {
        z66Var.getClass();
        k96 k96Var = new k96(b96.class, z66Var.a);
        HashMap map = (HashMap) this.b;
        if (!map.containsKey(k96Var)) {
            map.put(k96Var, z66Var);
            return;
        }
        z66 z66Var2 = (z66) map.get(k96Var);
        if (!z66Var2.equals(z66Var) || !z66Var.equals(z66Var2)) {
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(k96Var.toString()));
        }
    }

    public void c(f76 f76Var) throws GeneralSecurityException {
        f76Var.getClass();
        o96 o96Var = new o96(da6.class, b96.class);
        HashMap map = (HashMap) this.a;
        if (!map.containsKey(o96Var)) {
            map.put(o96Var, f76Var);
            return;
        }
        f76 f76Var2 = (f76) map.get(o96Var);
        if (!f76Var2.equals(f76Var) || !f76Var.equals(f76Var2)) {
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(o96Var.toString()));
        }
    }

    public void d(n86 n86Var) throws GeneralSecurityException {
        n86Var.getClass();
        k96 k96Var = new k96(d96.class, n86Var.a);
        HashMap map = (HashMap) this.d;
        if (!map.containsKey(k96Var)) {
            map.put(k96Var, n86Var);
            return;
        }
        n86 n86Var2 = (n86) map.get(k96Var);
        if (!n86Var2.equals(n86Var) || !n86Var.equals(n86Var2)) {
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(k96Var.toString()));
        }
    }

    public void e(s86 s86Var) throws GeneralSecurityException {
        s86Var.getClass();
        o96 o96Var = new o96(ma6.class, d96.class);
        HashMap map = (HashMap) this.c;
        if (!map.containsKey(o96Var)) {
            map.put(o96Var, s86Var);
            return;
        }
        s86 s86Var2 = (s86) map.get(o96Var);
        if (!s86Var2.equals(s86Var) || !s86Var.equals(s86Var2)) {
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(o96Var.toString()));
        }
    }

    public void f(Object obj, qi6 qi6Var, boolean z) throws GeneralSecurityException {
        sj5 x76Var;
        byte[] bArrArray;
        if (((ConcurrentHashMap) this.b) == null) {
            throw new IllegalStateException("addPrimitive cannot be called after build");
        }
        if (qi6Var.s() != 3) {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        Integer numValueOf = qi6Var.t() == 5 ? null : Integer.valueOf(qi6Var.m());
        k86 k86Var = k86.b;
        String strQ = qi6Var.n().q();
        va5 va5VarP = qi6Var.n().p();
        int iN = qi6Var.n().n();
        int iT = qi6Var.t();
        if (iT == 5) {
            if (numValueOf != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (numValueOf == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        b96 b96Var = new b96(strQ, va5VarP, iN, iT, numValueOf);
        k86Var.getClass();
        try {
            try {
                x76Var = ((x96) k86Var.a.get()).a(b96Var);
            } catch (GeneralSecurityException unused) {
                x76Var = new x76();
                int i = u76.a[t00.B(b96Var.a)];
            }
            vj5 t06Var = x76Var instanceof x76 ? new t06(qi6Var.n().q(), qi6Var.t()) : x76Var.g();
            int iT2 = qi6Var.t() - 2;
            if (iT2 == 1) {
                bArrArray = ByteBuffer.allocate(5).put((byte) 1).putInt(qi6Var.m()).array();
            } else if (iT2 == 2) {
                bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(qi6Var.m()).array();
            } else if (iT2 != 3) {
                if (iT2 != 4) {
                    throw new GeneralSecurityException("unknown output prefix type");
                }
                bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(qi6Var.m()).array();
            } else {
                bArrArray = b16.a;
            }
            n06 n06Var = new n06(obj, bArrArray, qi6Var.s(), qi6Var.t(), qi6Var.m(), t06Var);
            ArrayList arrayList = new ArrayList();
            arrayList.add(n06Var);
            byte[] bArr = n06Var.b;
            r06 r06Var = new r06(bArr != null ? Arrays.copyOf(bArr, bArr.length) : null);
            List list = (List) concurrentHashMap.put(r06Var, Collections.unmodifiableList(arrayList));
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(list);
                arrayList2.add(n06Var);
                concurrentHashMap.put(r06Var, Collections.unmodifiableList(arrayList2));
            }
            if (z) {
                if (((n06) this.c) != null) {
                    throw new IllegalStateException("you cannot set two primary primitives");
                }
                this.c = n06Var;
            }
        } catch (GeneralSecurityException e) {
            throw new ke0("Creating a LegacyProtoKey failed", e);
        }
    }
}

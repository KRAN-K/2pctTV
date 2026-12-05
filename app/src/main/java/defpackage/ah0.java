package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ah0 {
    public boolean a;
    public boolean b;
    public Object c;
    public Serializable d;

    public ah0() {
        this.a = true;
    }

    public bh0 a() {
        return new bh0(this.a, this.b, (String[]) this.c, (String[]) this.d);
    }

    public void b(ia0... ia0VarArr) {
        xv1.f(ia0VarArr, "cipherSuites");
        if (!this.a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(ia0VarArr.length);
        for (ia0 ia0Var : ia0VarArr) {
            arrayList.add(ia0Var.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void c(String... strArr) {
        xv1.f(strArr, "cipherSuites");
        if (!this.a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.c = (String[]) strArr.clone();
    }

    public void d(kc4... kc4VarArr) {
        if (!this.a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(kc4VarArr.length);
        for (kc4 kc4Var : kc4VarArr) {
            arrayList.add(kc4Var.R);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        e((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Serializable, java.lang.String[]] */
    public void e(String... strArr) {
        xv1.f(strArr, "tlsVersions");
        if (!this.a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.d = (String[]) strArr.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.String[]] */
    public ah0(bh0 bh0Var) {
        xv1.f(bh0Var, "connectionSpec");
        this.a = bh0Var.a;
        this.c = bh0Var.c;
        this.d = bh0Var.d;
        this.b = bh0Var.b;
    }
}

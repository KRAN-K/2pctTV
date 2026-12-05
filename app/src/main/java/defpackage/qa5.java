package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class qa5 {
    protected int zza;

    public final ua5 a() {
        try {
            int iC = c();
            ua5 ua5Var = va5.S;
            byte[] bArr = new byte[iC];
            ab5 ab5Var = new ab5(bArr, iC);
            hb5 hb5Var = (hb5) this;
            qc5 qc5VarA = nc5.c.a(hb5Var.getClass());
            m35 m35Var = ab5Var.b;
            if (m35Var == null) {
                m35Var = new m35(ab5Var);
            }
            qc5VarA.e(hb5Var, m35Var);
            if (iC - ab5Var.e == 0) {
                return new ua5(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(cd2.p("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e);
        }
    }

    public final byte[] b() {
        try {
            int iC = c();
            byte[] bArr = new byte[iC];
            ab5 ab5Var = new ab5(bArr, iC);
            hb5 hb5Var = (hb5) this;
            qc5 qc5VarA = nc5.c.a(hb5Var.getClass());
            m35 m35Var = ab5Var.b;
            if (m35Var == null) {
                m35Var = new m35(ab5Var);
            }
            qc5VarA.e(hb5Var, m35Var);
            if (iC - ab5Var.e == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(cd2.p("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
        }
    }

    public abstract int c();
}

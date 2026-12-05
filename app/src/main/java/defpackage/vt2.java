package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vt2 extends or {
    public final lz V;
    public final h93 W;
    public final String X;
    public final h93 Y;
    public in0 Z;
    public ul3 a0;
    public InputStream b0;
    public boolean c0;
    public long d0;
    public long e0;

    static {
        uc2.a("media3.datasource.okhttp");
    }

    public vt2(lz lzVar, String str, h93 h93Var) {
        super(true);
        lzVar.getClass();
        this.V = lzVar;
        this.X = str;
        this.Y = h93Var;
        this.W = new h93(10);
    }

    @Override // defpackage.bn0
    public final void close() {
        if (this.c0) {
            this.c0 = false;
            c();
            i();
        }
    }

    @Override // defpackage.bn0
    public final long e(in0 in0Var) throws pp1 {
        cq1 cq1VarC;
        long j;
        fn0 fn0Var;
        gk3 gk3Var;
        byte[] bArrB;
        this.Z = in0Var;
        this.e0 = 0L;
        this.d0 = 0L;
        g();
        long j2 = in0Var.e;
        int i = in0Var.b;
        long j3 = in0Var.f;
        String string = in0Var.a.toString();
        xv1.f(string, "<this>");
        try {
            bq1 bq1Var = new bq1();
            bq1Var.f(null, string);
            cq1VarC = bq1Var.c();
        } catch (IllegalArgumentException unused) {
            cq1VarC = null;
        }
        if (cq1VarC == null) {
            throw new pp1("Malformed URL", in0Var, 1004);
        }
        ck3 ck3Var = new ck3();
        ck3Var.a = cq1VarC;
        HashMap map = new HashMap();
        h93 h93Var = this.Y;
        if (h93Var != null) {
            map.putAll(h93Var.j());
        }
        map.putAll(this.W.j());
        map.putAll(in0Var.d);
        for (Map.Entry entry : map.entrySet()) {
            ck3Var.d((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = eq1.a(j2, j3);
        if (strA != null) {
            ck3Var.a("Range", strA);
        }
        String str = this.X;
        if (str != null) {
            ck3Var.a("User-Agent", str);
        }
        if ((in0Var.h & 1) != 1) {
            ck3Var.a("Accept-Encoding", "identity");
        }
        byte[] bArr = in0Var.c;
        if (bArr != null) {
            int length = bArr.length;
            j = 0;
            kw4.c(bArr.length, 0, length);
            gk3Var = new gk3(null, length, bArr);
            fn0Var = null;
        } else {
            j = 0;
            if (i == 2) {
                byte[] bArr2 = lw4.f;
                xv1.f(bArr2, "<this>");
                int length2 = bArr2.length;
                kw4.c(bArr2.length, 0, length2);
                fn0Var = null;
                gk3Var = new gk3(null, length2, bArr2);
            } else {
                fn0Var = null;
                gk3Var = null;
            }
        }
        ck3Var.f(in0.b(i), gk3Var);
        gg3 gg3VarB = ((ut2) this.V).b(ck3Var.b());
        try {
            du3 du3Var = new du3();
            gg3VarB.e(new b11(du3Var, 19));
            try {
                try {
                    ul3 ul3Var = (ul3) du3Var.get();
                    this.a0 = ul3Var;
                    wl3 wl3Var = ul3Var.X;
                    wl3Var.getClass();
                    this.b0 = wl3Var.a();
                    int i2 = ul3Var.U;
                    if (ul3Var.f()) {
                        wl3Var.k();
                        long j4 = (i2 != 200 || j2 == j) ? j : j2;
                        if (j3 != -1) {
                            this.d0 = j3;
                        } else {
                            long jF = wl3Var.f();
                            this.d0 = jF != -1 ? jF - j4 : -1L;
                        }
                        this.c0 = true;
                        h(in0Var);
                        try {
                            p(j4, in0Var);
                            return this.d0;
                        } catch (pp1 e) {
                            i();
                            throw e;
                        }
                    }
                    if (i2 == 416 && j2 == eq1.b(ul3Var.W.d("Content-Range"))) {
                        this.c0 = true;
                        h(in0Var);
                        return j3 != -1 ? j3 : j;
                    }
                    try {
                        InputStream inputStream = this.b0;
                        inputStream.getClass();
                        bArrB = ty.b(inputStream);
                    } catch (IOException unused2) {
                        bArrB = lw4.f;
                    }
                    byte[] bArr3 = bArrB;
                    TreeMap treeMapG = ul3Var.W.g();
                    i();
                    throw new rp1(i2, i2 == 416 ? new fn0(2008) : fn0Var, treeMapG, in0Var, bArr3);
                } catch (InterruptedException unused3) {
                    gg3VarB.cancel();
                    throw new InterruptedIOException();
                }
            } catch (ExecutionException e2) {
                throw new IOException(e2);
            }
        } catch (IOException e3) {
            throw pp1.a(e3, in0Var, 1);
        }
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        ul3 ul3Var = this.a0;
        if (ul3Var == null) {
            return null;
        }
        return Uri.parse(ul3Var.R.a.i);
    }

    public final void i() {
        ul3 ul3Var = this.a0;
        if (ul3Var != null) {
            wl3 wl3Var = ul3Var.X;
            wl3Var.getClass();
            wl3Var.close();
            this.a0 = null;
        }
        this.b0 = null;
    }

    @Override // defpackage.bn0
    public final Map o() {
        ul3 ul3Var = this.a0;
        return ul3Var == null ? Collections.EMPTY_MAP : ul3Var.W.g();
    }

    public final void p(long j, in0 in0Var) throws pp1 {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            try {
                int iMin = (int) Math.min(j, 4096);
                InputStream inputStream = this.b0;
                int i = lw4.a;
                int i2 = inputStream.read(bArr, 0, iMin);
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (i2 == -1) {
                    throw new pp1(in0Var, 2008);
                }
                j -= (long) i2;
                a(i2);
            } catch (IOException e) {
                if (!(e instanceof pp1)) {
                    throw new pp1(in0Var, 2000);
                }
                throw ((pp1) e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) throws pp1 {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.d0;
            if (j != -1) {
                long j2 = j - this.e0;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                    InputStream inputStream = this.b0;
                    int i4 = lw4.a;
                    i3 = inputStream.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.e0 += (long) i3;
                        a(i3);
                        return i3;
                    }
                }
            } else {
                InputStream inputStream2 = this.b0;
                int i5 = lw4.a;
                i3 = inputStream2.read(bArr, i, i2);
                if (i3 != -1) {
                    this.e0 += (long) i3;
                    a(i3);
                    return i3;
                }
            }
            return -1;
        } catch (IOException e) {
            in0 in0Var = this.Z;
            int i6 = lw4.a;
            throw pp1.a(e, in0Var, 2);
        }
    }
}

package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dw0 implements Closeable, Flushable {
    public static final mi3 i0 = new mi3("[a-z0-9_-]{1,120}");
    public static final String j0 = "CLEAN";
    public static final String k0 = "DIRTY";
    public static final String l0 = "REMOVE";
    public static final String m0 = "READ";
    public final File R;
    public final File S;
    public final File T;
    public final File U;
    public long V;
    public bg3 W;
    public final LinkedHashMap X;
    public int Y;
    public boolean Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public long f0;
    public final l94 g0;
    public final cw0 h0;

    public dw0(File file, m94 m94Var) {
        xv1.f(m94Var, "taskRunner");
        this.R = file;
        this.X = new LinkedHashMap(0, 0.75f, true);
        this.g0 = m94Var.e();
        this.h0 = new cw0(this, sc0.i(new StringBuilder(), kw4.g, " Cache"), 0);
        this.S = new File(file, "journal");
        this.T = new File(file, "journal.tmp");
        this.U = new File(file, "journal.bkp");
    }

    public static void L(String str) {
        if (i0.d(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    public final void E(String str) throws IOException {
        String strSubstring;
        int iG = c24.G(str, ' ', 0, 6);
        if (iG == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iG + 1;
        int iG2 = c24.G(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.X;
        if (iG2 == -1) {
            strSubstring = str.substring(i);
            xv1.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            String str2 = l0;
            if (iG == str2.length() && k24.u(str, str2, false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iG2);
            xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        zv0 zv0Var = (zv0) linkedHashMap.get(strSubstring);
        if (zv0Var == null) {
            zv0Var = new zv0(this, strSubstring);
            linkedHashMap.put(strSubstring, zv0Var);
        }
        if (iG2 != -1) {
            String str3 = j0;
            if (iG == str3.length() && k24.u(str, str3, false)) {
                String strSubstring2 = str.substring(iG2 + 1);
                xv1.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                List listZ = c24.Z(strSubstring2, new char[]{' '}, 6);
                zv0Var.e = true;
                zv0Var.g = null;
                int size = listZ.size();
                zv0Var.j.getClass();
                if (size != 2) {
                    throw new IOException("unexpected journal line: " + listZ);
                }
                try {
                    int size2 = listZ.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        zv0Var.b[i2] = Long.parseLong((String) listZ.get(i2));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    throw new IOException("unexpected journal line: " + listZ);
                }
            }
        }
        if (iG2 == -1) {
            String str4 = k0;
            if (iG == str4.length() && k24.u(str, str4, false)) {
                zv0Var.g = new qa1(this, zv0Var);
                return;
            }
        }
        if (iG2 == -1) {
            String str5 = m0;
            if (iG == str5.length() && k24.u(str, str5, false)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    public final synchronized void G() {
        mh mhVar;
        try {
            bg3 bg3Var = this.W;
            if (bg3Var != null) {
                bg3Var.close();
            }
            File file = this.T;
            xv1.f(file, "file");
            try {
                Logger logger = wt2.a;
                mhVar = new mh(new FileOutputStream(file, false), new sb4(), 1);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                Logger logger2 = wt2.a;
                mhVar = new mh(new FileOutputStream(file, false), new sb4(), 1);
            }
            bg3 bg3VarA = d16.a(mhVar);
            try {
                bg3VarA.w("libcore.io.DiskLruCache");
                bg3VarA.writeByte(10);
                bg3VarA.w("1");
                bg3VarA.writeByte(10);
                bg3VarA.P(201105);
                bg3VarA.writeByte(10);
                bg3VarA.P(2);
                bg3VarA.writeByte(10);
                bg3VarA.writeByte(10);
                for (zv0 zv0Var : this.X.values()) {
                    if (zv0Var.g != null) {
                        bg3VarA.w(k0);
                        bg3VarA.writeByte(32);
                        bg3VarA.w(zv0Var.a);
                        bg3VarA.writeByte(10);
                    } else {
                        bg3VarA.w(j0);
                        bg3VarA.writeByte(32);
                        bg3VarA.w(zv0Var.a);
                        for (long j : zv0Var.b) {
                            bg3VarA.writeByte(32);
                            bg3VarA.P(j);
                        }
                        bg3VarA.writeByte(10);
                    }
                }
                bg3VarA.close();
                oi1 oi1Var = oi1.Y;
                if (oi1Var.m(this.S)) {
                    oi1Var.u(this.S, this.U);
                }
                oi1Var.u(this.T, this.S);
                oi1Var.g(this.U);
                this.W = r();
                this.Z = false;
                this.e0 = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(bg3VarA, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void J(zv0 zv0Var) throws IOException {
        bg3 bg3Var;
        String str = zv0Var.a;
        if (!this.a0) {
            if (zv0Var.h > 0 && (bg3Var = this.W) != null) {
                bg3Var.w(k0);
                bg3Var.writeByte(32);
                bg3Var.w(str);
                bg3Var.writeByte(10);
                bg3Var.flush();
            }
            if (zv0Var.h > 0 || zv0Var.g != null) {
                zv0Var.f = true;
                return;
            }
        }
        qa1 qa1Var = zv0Var.g;
        if (qa1Var != null) {
            qa1Var.j();
        }
        for (int i = 0; i < 2; i++) {
            File file = (File) zv0Var.c.get(i);
            xv1.f(file, "file");
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
            long j = this.V;
            long[] jArr = zv0Var.b;
            this.V = j - jArr[i];
            jArr[i] = 0;
        }
        this.Y++;
        bg3 bg3Var2 = this.W;
        if (bg3Var2 != null) {
            bg3Var2.w(l0);
            bg3Var2.writeByte(32);
            bg3Var2.w(str);
            bg3Var2.writeByte(10);
        }
        this.X.remove(str);
        if (q()) {
            this.g0.c(this.h0, 0L);
        }
    }

    public final void K() throws IOException {
        while (this.V > 10485760) {
            for (zv0 zv0Var : this.X.values()) {
                if (!zv0Var.f) {
                    J(zv0Var);
                }
            }
            return;
        }
        this.d0 = false;
    }

    public final synchronized void a() {
        if (this.c0) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.b0 && !this.c0) {
                Collection collectionValues = this.X.values();
                xv1.e(collectionValues, "lruEntries.values");
                for (zv0 zv0Var : (zv0[]) collectionValues.toArray(new zv0[0])) {
                    qa1 qa1Var = zv0Var.g;
                    if (qa1Var != null) {
                        qa1Var.j();
                    }
                }
                K();
                bg3 bg3Var = this.W;
                xv1.c(bg3Var);
                bg3Var.close();
                this.W = null;
                this.c0 = true;
                return;
            }
            this.c0 = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(qa1 qa1Var, boolean z) {
        zv0 zv0Var = (zv0) qa1Var.b;
        if (!xv1.a(zv0Var.g, qa1Var)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z && !zv0Var.e) {
            for (int i = 0; i < 2; i++) {
                boolean[] zArr = (boolean[]) qa1Var.d;
                xv1.c(zArr);
                if (!zArr[i]) {
                    qa1Var.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                File file = (File) zv0Var.d.get(i);
                xv1.f(file, "file");
                if (!file.exists()) {
                    qa1Var.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            File file2 = (File) zv0Var.d.get(i2);
            if (!z || zv0Var.f) {
                xv1.f(file2, "file");
                if (!file2.delete() && file2.exists()) {
                    throw new IOException("failed to delete " + file2);
                }
            } else {
                oi1 oi1Var = oi1.Y;
                if (oi1Var.m(file2)) {
                    File file3 = (File) zv0Var.c.get(i2);
                    oi1Var.u(file2, file3);
                    long j = zv0Var.b[i2];
                    long length = file3.length();
                    zv0Var.b[i2] = length;
                    this.V = (this.V - j) + length;
                }
            }
        }
        zv0Var.g = null;
        if (zv0Var.f) {
            J(zv0Var);
            return;
        }
        this.Y++;
        bg3 bg3Var = this.W;
        xv1.c(bg3Var);
        if (zv0Var.e || z) {
            zv0Var.e = true;
            bg3Var.w(j0);
            bg3Var.writeByte(32);
            bg3Var.w(zv0Var.a);
            for (long j2 : zv0Var.b) {
                bg3Var.writeByte(32);
                bg3Var.P(j2);
            }
            bg3Var.writeByte(10);
            if (z) {
                long j3 = this.f0;
                this.f0 = 1 + j3;
                zv0Var.i = j3;
            }
        } else {
            this.X.remove(zv0Var.a);
            bg3Var.w(l0);
            bg3Var.writeByte(32);
            bg3Var.w(zv0Var.a);
            bg3Var.writeByte(10);
        }
        bg3Var.flush();
        if (this.V > 10485760 || q()) {
            this.g0.c(this.h0, 0L);
        }
    }

    public final synchronized qa1 f(long j, String str) {
        xv1.f(str, "key");
        n();
        a();
        L(str);
        zv0 zv0Var = (zv0) this.X.get(str);
        if (j != -1 && (zv0Var == null || zv0Var.i != j)) {
            return null;
        }
        if ((zv0Var != null ? zv0Var.g : null) != null) {
            return null;
        }
        if (zv0Var != null && zv0Var.h != 0) {
            return null;
        }
        if (!this.d0 && !this.e0) {
            bg3 bg3Var = this.W;
            xv1.c(bg3Var);
            bg3Var.w(k0);
            bg3Var.writeByte(32);
            bg3Var.w(str);
            bg3Var.writeByte(10);
            bg3Var.flush();
            if (this.Z) {
                return null;
            }
            if (zv0Var == null) {
                zv0Var = new zv0(this, str);
                this.X.put(str, zv0Var);
            }
            qa1 qa1Var = new qa1(this, zv0Var);
            zv0Var.g = qa1Var;
            return qa1Var;
        }
        this.g0.c(this.h0, 0L);
        return null;
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.b0) {
            a();
            K();
            bg3 bg3Var = this.W;
            xv1.c(bg3Var);
            bg3Var.flush();
        }
    }

    public final synchronized bw0 k(String str) {
        xv1.f(str, "key");
        n();
        a();
        L(str);
        zv0 zv0Var = (zv0) this.X.get(str);
        if (zv0Var == null) {
            return null;
        }
        bw0 bw0VarA = zv0Var.a();
        if (bw0VarA == null) {
            return null;
        }
        this.Y++;
        bg3 bg3Var = this.W;
        xv1.c(bg3Var);
        bg3Var.w(m0);
        bg3Var.writeByte(32);
        bg3Var.w(str);
        bg3Var.writeByte(10);
        if (q()) {
            this.g0.c(this.h0, 0L);
        }
        return bw0VarA;
    }

    public final synchronized void n() {
        boolean z;
        try {
            byte[] bArr = kw4.a;
            if (this.b0) {
                return;
            }
            oi1 oi1Var = oi1.Y;
            if (oi1Var.m(this.U)) {
                if (oi1Var.m(this.S)) {
                    oi1Var.g(this.U);
                } else {
                    oi1Var.u(this.U, this.S);
                }
            }
            File file = this.U;
            xv1.f(file, "file");
            mh mhVarE = oi1Var.E(file);
            try {
                oi1Var.g(file);
                mhVarE.close();
                z = true;
            } catch (IOException unused) {
                mhVarE.close();
                oi1Var.g(file);
                z = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(mhVarE, th);
                    throw th2;
                }
            }
            this.a0 = z;
            File file2 = this.S;
            xv1.f(file2, "file");
            if (file2.exists()) {
                try {
                    z();
                    v();
                    this.b0 = true;
                    return;
                } catch (IOException e) {
                    yy2 yy2Var = yy2.a;
                    yy2 yy2Var2 = yy2.a;
                    String str = "DiskLruCache " + this.R + " is corrupt: " + e.getMessage() + ", removing";
                    yy2Var2.getClass();
                    yy2.i(str, 5, e);
                    try {
                        close();
                        oi1.Y.h(this.R);
                        this.c0 = false;
                        G();
                        this.b0 = true;
                    } catch (Throwable th3) {
                        this.c0 = false;
                        throw th3;
                    }
                }
            }
            G();
            this.b0 = true;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final boolean q() {
        int i = this.Y;
        return i >= 2000 && i >= this.X.size();
    }

    public final bg3 r() {
        mh mhVar;
        File file = this.S;
        xv1.f(file, "file");
        try {
            Logger logger = wt2.a;
            mhVar = new mh(new FileOutputStream(file, true), new sb4(), 1);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            Logger logger2 = wt2.a;
            mhVar = new mh(new FileOutputStream(file, true), new sb4(), 1);
        }
        return d16.a(new e91(mhVar, new y(this, 2)));
    }

    public final void v() throws IOException {
        oi1 oi1Var = oi1.Y;
        oi1Var.g(this.T);
        Iterator it = this.X.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            xv1.e(next, "i.next()");
            zv0 zv0Var = (zv0) next;
            int i = 0;
            if (zv0Var.g == null) {
                while (i < 2) {
                    this.V += zv0Var.b[i];
                    i++;
                }
            } else {
                zv0Var.g = null;
                while (i < 2) {
                    oi1Var.g((File) zv0Var.c.get(i));
                    oi1Var.g((File) zv0Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void z() throws IOException {
        File file = this.S;
        xv1.f(file, "file");
        Logger logger = wt2.a;
        cg3 cg3VarB = d16.b(new nh(new FileInputStream(file), sb4.d, 1));
        try {
            String strO = cg3VarB.o(Long.MAX_VALUE);
            String strO2 = cg3VarB.o(Long.MAX_VALUE);
            String strO3 = cg3VarB.o(Long.MAX_VALUE);
            String strO4 = cg3VarB.o(Long.MAX_VALUE);
            String strO5 = cg3VarB.o(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strO) || !"1".equals(strO2) || !xv1.a(String.valueOf(201105), strO3) || !xv1.a(String.valueOf(2), strO4) || strO5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strO + ", " + strO2 + ", " + strO4 + ", " + strO5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    E(cg3VarB.o(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.Y = i - this.X.size();
                    if (cg3VarB.a()) {
                        this.W = r();
                    } else {
                        G();
                    }
                    cg3VarB.close();
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(cg3VarB, th);
                throw th2;
            }
        }
    }
}

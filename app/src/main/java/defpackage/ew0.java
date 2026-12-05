package defpackage;

import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ew0 implements Closeable {
    public final File R;
    public final File S;
    public final File T;
    public final File U;
    public final long W;
    public BufferedWriter Z;
    public int b0;
    public long Y = 0;
    public final LinkedHashMap a0 = new LinkedHashMap(0, 0.75f, true);
    public long c0 = 0;
    public final ThreadPoolExecutor d0 = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new xv0());
    public final wv0 e0 = new wv0(this, 0);
    public final int V = 1;
    public final int X = 1;

    public ew0(File file, long j) {
        this.R = file;
        this.S = new File(file, "journal");
        this.T = new File(file, "journal.tmp");
        this.U = new File(file, "journal.bkp");
        this.W = j;
    }

    public static void K(File file, File file2, boolean z) throws IOException {
        if (z) {
            f(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void a(ew0 ew0Var, qa1 qa1Var, boolean z) {
        synchronized (ew0Var) {
            aw0 aw0Var = (aw0) qa1Var.b;
            if (aw0Var.f != qa1Var) {
                throw new IllegalStateException();
            }
            if (z && !aw0Var.e) {
                for (int i = 0; i < ew0Var.X; i++) {
                    if (!((boolean[]) qa1Var.d)[i]) {
                        qa1Var.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                    if (!aw0Var.d[i].exists()) {
                        qa1Var.a();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < ew0Var.X; i2++) {
                File file = aw0Var.d[i2];
                if (!z) {
                    f(file);
                } else if (file.exists()) {
                    File file2 = aw0Var.c[i2];
                    file.renameTo(file2);
                    long j = aw0Var.b[i2];
                    long length = file2.length();
                    aw0Var.b[i2] = length;
                    ew0Var.Y = (ew0Var.Y - j) + length;
                }
            }
            ew0Var.b0++;
            aw0Var.f = null;
            if (aw0Var.e || z) {
                aw0Var.e = true;
                ew0Var.Z.append((CharSequence) "CLEAN");
                ew0Var.Z.append(' ');
                ew0Var.Z.append((CharSequence) aw0Var.a);
                ew0Var.Z.append((CharSequence) aw0Var.a());
                ew0Var.Z.append('\n');
                if (z) {
                    ew0Var.c0++;
                }
            } else {
                ew0Var.a0.remove(aw0Var.a);
                ew0Var.Z.append((CharSequence) "REMOVE");
                ew0Var.Z.append(' ');
                ew0Var.Z.append((CharSequence) aw0Var.a);
                ew0Var.Z.append('\n');
            }
            n(ew0Var.Z);
            if (ew0Var.Y > ew0Var.W || ew0Var.r()) {
                ew0Var.d0.submit(ew0Var.e0);
            }
        }
    }

    public static void d(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void f(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void n(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static ew0 v(File file, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                K(file2, file3, false);
            }
        }
        ew0 ew0Var = new ew0(file, j);
        if (ew0Var.S.exists()) {
            try {
                ew0Var.E();
                ew0Var.z();
                return ew0Var;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                ew0Var.close();
                iw4.a(ew0Var.R);
            }
        }
        file.mkdirs();
        ew0 ew0Var2 = new ew0(file, j);
        ew0Var2.J();
        return ew0Var2;
    }

    public final void E() {
        File file = this.S;
        r14 r14Var = new r14(new FileInputStream(file), iw4.a);
        try {
            String strA = r14Var.a();
            String strA2 = r14Var.a();
            String strA3 = r14Var.a();
            String strA4 = r14Var.a();
            String strA5 = r14Var.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.V).equals(strA3) || !Integer.toString(this.X).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    G(r14Var.a());
                    i++;
                } catch (EOFException unused) {
                    this.b0 = i - this.a0.size();
                    if (r14Var.V == -1) {
                        J();
                    } else {
                        this.Z = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), iw4.a));
                    }
                    try {
                        r14Var.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                r14Var.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void G(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        LinkedHashMap linkedHashMap = this.a0;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        aw0 aw0Var = (aw0) linkedHashMap.get(strSubstring);
        if (aw0Var == null) {
            aw0Var = new aw0(this, strSubstring);
            linkedHashMap.put(strSubstring, aw0Var);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                aw0Var.f = new qa1(this, aw0Var);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        aw0Var.e = true;
        aw0Var.f = null;
        if (strArrSplit.length != aw0Var.g.X) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                aw0Var.b[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    public final synchronized void J() {
        try {
            BufferedWriter bufferedWriter = this.Z;
            if (bufferedWriter != null) {
                d(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.T), iw4.a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.V));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.X));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (aw0 aw0Var : this.a0.values()) {
                    if (aw0Var.f != null) {
                        bufferedWriter2.write("DIRTY " + aw0Var.a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + aw0Var.a + aw0Var.a() + '\n');
                    }
                }
                d(bufferedWriter2);
                if (this.S.exists()) {
                    K(this.S, this.U, true);
                }
                K(this.T, this.S, false);
                this.U.delete();
                this.Z = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.S, true), iw4.a));
            } catch (Throwable th) {
                d(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void L() {
        while (this.Y > this.W) {
            String str = (String) ((Map.Entry) this.a0.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.Z == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    aw0 aw0Var = (aw0) this.a0.get(str);
                    if (aw0Var != null && aw0Var.f == null) {
                        for (int i = 0; i < this.X; i++) {
                            File file = aw0Var.c[i];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j = this.Y;
                            long[] jArr = aw0Var.b;
                            this.Y = j - jArr[i];
                            jArr[i] = 0;
                        }
                        this.b0++;
                        this.Z.append((CharSequence) "REMOVE");
                        this.Z.append(' ');
                        this.Z.append((CharSequence) str);
                        this.Z.append('\n');
                        this.a0.remove(str);
                        if (r()) {
                            this.d0.submit(this.e0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.Z == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.a0.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qa1 qa1Var = ((aw0) obj).f;
                if (qa1Var != null) {
                    qa1Var.a();
                }
            }
            L();
            d(this.Z);
            this.Z = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final qa1 k(String str) {
        synchronized (this) {
            try {
                if (this.Z == null) {
                    throw new IllegalStateException("cache is closed");
                }
                aw0 aw0Var = (aw0) this.a0.get(str);
                if (aw0Var == null) {
                    aw0Var = new aw0(this, str);
                    this.a0.put(str, aw0Var);
                } else if (aw0Var.f != null) {
                    return null;
                }
                qa1 qa1Var = new qa1(this, aw0Var);
                aw0Var.f = qa1Var;
                this.Z.append((CharSequence) "DIRTY");
                this.Z.append(' ');
                this.Z.append((CharSequence) str);
                this.Z.append('\n');
                n(this.Z);
                return qa1Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized qk5 q(String str) {
        if (this.Z == null) {
            throw new IllegalStateException("cache is closed");
        }
        aw0 aw0Var = (aw0) this.a0.get(str);
        if (aw0Var == null) {
            return null;
        }
        if (!aw0Var.e) {
            return null;
        }
        for (File file : aw0Var.c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.b0++;
        this.Z.append((CharSequence) "READ");
        this.Z.append(' ');
        this.Z.append((CharSequence) str);
        this.Z.append('\n');
        if (r()) {
            this.d0.submit(this.e0);
        }
        return new qk5(aw0Var.c, 24);
    }

    public final boolean r() {
        int i = this.b0;
        return i >= 2000 && i >= this.a0.size();
    }

    public final void z() throws IOException {
        f(this.T);
        Iterator it = this.a0.values().iterator();
        while (it.hasNext()) {
            aw0 aw0Var = (aw0) it.next();
            qa1 qa1Var = aw0Var.f;
            int i = this.X;
            int i2 = 0;
            if (qa1Var == null) {
                while (i2 < i) {
                    this.Y += aw0Var.b[i2];
                    i2++;
                }
            } else {
                aw0Var.f = null;
                while (i2 < i) {
                    f(aw0Var.c[i2]);
                    f(aw0Var.d[i2]);
                    i2++;
                }
                it.remove();
            }
        }
    }
}

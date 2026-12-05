package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class nj5 {
    public static final im0 a = new im0(22);

    public static String a(String str) {
        return cd2.r("`(.+?)`", "compile(...)", cd2.r("(?<!\\*)\\*(?!\\*)(.+?)(?<!\\*)\\*(?!\\*)", "compile(...)", cd2.r("\\*\\*(.+?)\\*\\*", "compile(...)", str, "<b>$1</b>", "replaceAll(...)"), "<i>$1</i>", "replaceAll(...)"), "<tt>$1</tt>", "replaceAll(...)");
    }

    public static boolean b(String str) {
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("<(/?)(a|b|i|u|p|br|div|span|img|h[1-6]|ul|ol|li|table|tr|td|th|strong|em|font|center|hr|blockquote)\\b[^>]*>", hl0.y(2));
        xv1.e(patternCompile, "compile(...)");
        return patternCompile.matcher(str).find();
    }

    public static void c(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static String d(String str) {
        if (str == null) {
            return "";
        }
        if (c24.J(str)) {
            str = null;
        }
        if (str == null) {
            return "";
        }
        String strQ = k24.q(k24.q(k24.q(str, "&", "&amp;", false), "<", "&lt;", false), ">", "&gt;", false);
        StringBuilder sb = new StringBuilder();
        Iterator it = c24.N(strQ).iterator();
        while (it.hasNext()) {
            String string = c24.p0((String) it.next()).toString();
            if (string.length() == 0) {
                sb.append("<br>");
            } else if (k24.u(string, "# ", false)) {
                sb.append("<b>");
                sb.append(a(c24.S(string, "# ")));
                sb.append("</b><br>");
            } else if (k24.u(string, "## ", false)) {
                sb.append("<b>");
                sb.append(a(c24.S(string, "## ")));
                sb.append("</b><br>");
            } else if (k24.u(string, "- ", false) || k24.u(string, "* ", false)) {
                sb.append("• ");
                String strSubstring = string.substring(2);
                xv1.e(strSubstring, "substring(...)");
                sb.append(a(strSubstring));
                sb.append("<br>");
            } else {
                sb.append(a(string));
                sb.append("<br>");
            }
        }
        while (c24.B(sb, "<br>")) {
            sb.setLength(sb.length() - 4);
        }
        String string2 = sb.toString();
        xv1.e(string2, "toString(...)");
        return string2;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x016c A[Catch: all -> 0x0169, TRY_ENTER, TryCatch #2 {all -> 0x0169, blocks: (B:94:0x0148, B:96:0x0154, B:107:0x016c, B:108:0x0171), top: B:257:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x017d A[Catch: IllegalStateException -> 0x0163, IOException -> 0x0165, FileNotFoundException -> 0x0167, TRY_LEAVE, TryCatch #33 {FileNotFoundException -> 0x0167, IOException -> 0x0165, IllegalStateException -> 0x0163, blocks: (B:92:0x0140, B:97:0x015e, B:115:0x017d, B:113:0x017a, B:112:0x0177), top: B:299:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0193  */
    /* JADX WARN: Code duplicated, block: B:132:0x01bd A[Catch: all -> 0x01cb, TRY_LEAVE, TryCatch #25 {all -> 0x01cb, blocks: (B:130:0x01b1, B:132:0x01bd, B:141:0x01ce), top: B:281:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x01ce A[Catch: all -> 0x01cb, TRY_ENTER, TRY_LEAVE, TryCatch #25 {all -> 0x01cb, blocks: (B:130:0x01b1, B:132:0x01bd, B:141:0x01ce), top: B:281:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:157:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:166:0x021d A[Catch: all -> 0x025b, TryCatch #36 {all -> 0x025b, blocks: (B:164:0x0217, B:166:0x021d, B:167:0x0221, B:169:0x0227), top: B:289:0x0217 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0227 A[Catch: all -> 0x025b, TRY_LEAVE, TryCatch #36 {all -> 0x025b, blocks: (B:164:0x0217, B:166:0x021d, B:167:0x0221, B:169:0x0227), top: B:289:0x0217 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:239:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:246:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:257:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x0217 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x01ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x022c A[EDGE_INSN: B:300:0x022c->B:171:0x022c BREAK  A[LOOP:0: B:167:0x0221->B:301:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00eb A[Catch: all -> 0x0100, IllegalStateException -> 0x0103, IOException -> 0x0105, TRY_LEAVE, TryCatch #37 {IOException -> 0x0105, IllegalStateException -> 0x0103, blocks: (B:53:0x00e1, B:55:0x00eb, B:66:0x0107, B:67:0x010c), top: B:296:0x00e1, outer: #18 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0107 A[Catch: all -> 0x0100, IllegalStateException -> 0x0103, IOException -> 0x0105, TRY_ENTER, TryCatch #37 {IOException -> 0x0105, IllegalStateException -> 0x0103, blocks: (B:53:0x00e1, B:55:0x00eb, B:66:0x0107, B:67:0x010c), top: B:296:0x00e1, outer: #18 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0154 A[Catch: all -> 0x0169, TRY_LEAVE, TryCatch #2 {all -> 0x0169, blocks: (B:94:0x0148, B:96:0x0154, B:107:0x016c, B:108:0x0171), top: B:257:0x0148 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23, types: [int] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v18 */
    public static void e(Context context, Executor executor, mb3 mb3Var, boolean z) {
        boolean z2;
        ?? C;
        byte[] bArr;
        xu0[] xu0VarArrH;
        xu0[] xu0VarArr;
        mb3 mb3Var2;
        xu0[] xu0VarArr2;
        byte[] bArr2;
        ?? r7;
        byte[] bArr3;
        ?? r8;
        boolean z3;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr4;
        int i;
        ?? r9;
        boolean z4;
        boolean z5;
        ?? r10;
        ByteArrayOutputStream byteArrayOutputStream;
        pr0 pr0Var;
        ?? r11;
        String str;
        FileInputStream fileInputStreamC;
        ?? r12;
        ?? r13;
        boolean z6;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z6 = j == packageInfo.lastUpdateTime;
                            if (z6) {
                                mb3Var.f(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z6 = false;
                    }
                } else {
                    z6 = false;
                }
                if (z6) {
                    context.getPackageName();
                    wb3.c(context, false);
                    return;
                }
            }
            context.getPackageName();
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            pr0 pr0Var2 = new pr0(assets, executor, mb3Var, name, file2);
            byte[] bArr5 = (byte[]) pr0Var2.d;
            if (bArr5 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            pr0Var2.a = true;
                            C = pr0Var2.c(assets, "dexopt/baseline.prof");
                            bArr = pj5.a;
                            if (C != 0) {
                                if (Arrays.equals(bArr, ja6.c(C, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                xu0VarArrH = pj5.h(C, ja6.c(C, 4), (String) pr0Var2.f);
                                C.close();
                                pr0Var2.g = xu0VarArrH;
                            }
                            xu0VarArr = (xu0[]) pr0Var2.g;
                            if (xu0VarArr != null) {
                                str = "dexopt/baseline.profm";
                                fileInputStreamC = pr0Var2.c(assets, "dexopt/baseline.profm");
                                r11 = str;
                                if (fileInputStreamC == null) {
                                    if (fileInputStreamC != null) {
                                        fileInputStreamC.close();
                                        r11 = str;
                                    }
                                    pr0Var = null;
                                    C = r11;
                                } else {
                                    if (Arrays.equals(pj5.b, ja6.c(fileInputStreamC, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    byte[] bArrC = ja6.c(fileInputStreamC, 4);
                                    pr0Var2.g = pj5.e(fileInputStreamC, bArrC, bArr5, xu0VarArr);
                                    fileInputStreamC.close();
                                    pr0Var = pr0Var2;
                                    C = bArrC;
                                }
                                if (pr0Var != null) {
                                    pr0Var2 = pr0Var;
                                }
                            }
                            mb3Var2 = (mb3) pr0Var2.c;
                            xu0VarArr2 = (xu0[]) pr0Var2.g;
                            bArr2 = (byte[]) pr0Var2.d;
                            r7 = C;
                            r7 = C;
                            if (xu0VarArr2 != null) {
                                z5 = pr0Var2.a;
                                if (z5) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr2);
                                if (pj5.j(byteArrayOutputStream, bArr2, xu0VarArr2)) {
                                    pr0Var2.h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    r10 = byteArrayOutputStream;
                                    pr0Var2.g = null;
                                    r7 = r10;
                                } else {
                                    mb3Var2.f(5, null);
                                    pr0Var2.g = null;
                                    byteArrayOutputStream.close();
                                    r7 = byteArrayOutputStream;
                                }
                            }
                            bArr3 = (byte[]) pr0Var2.h;
                            if (bArr3 != null) {
                                if (pr0Var2.a) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                fileOutputStream = new FileOutputStream((File) pr0Var2.e);
                                channel = fileOutputStream.getChannel();
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    if (fileLockTryLock.isValid()) {
                                        bArr4 = new byte[512];
                                        while (true) {
                                            i = byteArrayInputStream.read(bArr4);
                                            if (i > 0) {
                                                break;
                                                break;
                                            }
                                            fileOutputStream.write(bArr4, 0, i);
                                        }
                                        r9 = 1;
                                        pr0Var2.d(1, null);
                                        fileLockTryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        pr0Var2.h = null;
                                        pr0Var2.g = null;
                                        z3 = true;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z3 = false;
                            r9 = 1;
                            if (z3) {
                                c(packageInfo, filesDir);
                            }
                            z4 = z3;
                            r12 = r9;
                        } else {
                            pr0Var2.d(4, null);
                        }
                    } catch (IOException unused2) {
                        z2 = true;
                        pr0Var2.d(4, null);
                    }
                } else if (file2.canWrite()) {
                    pr0Var2.a = true;
                    try {
                        C = pr0Var2.c(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e) {
                        mb3Var.f(6, e);
                        C = 0;
                    } catch (IOException e2) {
                        mb3Var.f(7, e2);
                        C = 0;
                    }
                    bArr = pj5.a;
                    try {
                        if (C != 0) {
                            try {
                                if (Arrays.equals(bArr, ja6.c(C, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                xu0VarArrH = pj5.h(C, ja6.c(C, 4), (String) pr0Var2.f);
                                try {
                                    C.close();
                                } catch (IOException e3) {
                                    mb3Var.f(7, e3);
                                }
                                pr0Var2.g = xu0VarArrH;
                            } catch (IOException e4) {
                                mb3Var.f(7, e4);
                                try {
                                    C.close();
                                } catch (IOException e5) {
                                    mb3Var.f(7, e5);
                                }
                                xu0VarArrH = null;
                            } catch (IllegalStateException e6) {
                                mb3Var.f(8, e6);
                                C.close();
                                xu0VarArrH = null;
                            }
                        }
                        xu0VarArr = (xu0[]) pr0Var2.g;
                        if (xu0VarArr != null && ((C = Build.VERSION.SDK_INT) >= 31 || C == 24 || C == 25)) {
                            try {
                                str = "dexopt/baseline.profm";
                                fileInputStreamC = pr0Var2.c(assets, "dexopt/baseline.profm");
                                r11 = str;
                                if (fileInputStreamC == null) {
                                    try {
                                        if (Arrays.equals(pj5.b, ja6.c(fileInputStreamC, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        byte[] bArrC2 = ja6.c(fileInputStreamC, 4);
                                        pr0Var2.g = pj5.e(fileInputStreamC, bArrC2, bArr5, xu0VarArr);
                                        fileInputStreamC.close();
                                        pr0Var = pr0Var2;
                                        C = bArrC2;
                                    } catch (Throwable th5) {
                                        try {
                                            fileInputStreamC.close();
                                            throw th5;
                                        } catch (Throwable th6) {
                                            th5.addSuppressed(th6);
                                            throw th5;
                                        }
                                    }
                                } else {
                                    if (fileInputStreamC != null) {
                                        fileInputStreamC.close();
                                        r11 = str;
                                    }
                                    pr0Var = null;
                                    C = r11;
                                }
                            } catch (FileNotFoundException e7) {
                                mb3Var.f(9, e7);
                                r11 = C;
                            } catch (IOException e8) {
                                mb3Var.f(7, e8);
                                r11 = C;
                            } catch (IllegalStateException e9) {
                                pr0Var2.g = null;
                                mb3Var.f(8, e9);
                                r11 = C;
                            }
                            if (pr0Var != null) {
                                pr0Var2 = pr0Var;
                            }
                        }
                        mb3Var2 = (mb3) pr0Var2.c;
                        xu0VarArr2 = (xu0[]) pr0Var2.g;
                        bArr2 = (byte[]) pr0Var2.d;
                        r7 = C;
                        r7 = C;
                        if (xu0VarArr2 != null && bArr2 != null) {
                            z5 = pr0Var2.a;
                            if (z5) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr);
                                    byteArrayOutputStream.write(bArr2);
                                    if (pj5.j(byteArrayOutputStream, bArr2, xu0VarArr2)) {
                                        mb3Var2.f(5, null);
                                        pr0Var2.g = null;
                                        byteArrayOutputStream.close();
                                        r7 = byteArrayOutputStream;
                                    } else {
                                        pr0Var2.h = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        r10 = byteArrayOutputStream;
                                        pr0Var2.g = null;
                                        r7 = r10;
                                    }
                                } catch (Throwable th7) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } catch (IOException e10) {
                                mb3Var2.f(7, e10);
                                r10 = z5;
                            } catch (IllegalStateException e11) {
                                mb3Var2.f(8, e11);
                                r10 = z5;
                            }
                        }
                        bArr3 = (byte[]) pr0Var2.h;
                        if (bArr3 != null) {
                            z3 = false;
                            r9 = 1;
                        } else {
                            try {
                                if (pr0Var2.a) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                try {
                                    try {
                                        byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                        try {
                                            try {
                                                fileOutputStream = new FileOutputStream((File) pr0Var2.e);
                                                try {
                                                    try {
                                                        channel = fileOutputStream.getChannel();
                                                        try {
                                                            fileLockTryLock = channel.tryLock();
                                                            try {
                                                                try {
                                                                    if (fileLockTryLock != null) {
                                                                        try {
                                                                            if (fileLockTryLock.isValid()) {
                                                                                bArr4 = new byte[512];
                                                                                while (true) {
                                                                                    i = byteArrayInputStream.read(bArr4);
                                                                                    if (i > 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr4, 0, i);
                                                                                    }
                                                                                }
                                                                                r9 = 1;
                                                                                pr0Var2.d(1, null);
                                                                                fileLockTryLock.close();
                                                                                channel.close();
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                pr0Var2.h = null;
                                                                                pr0Var2.g = null;
                                                                                z3 = true;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            Throwable th10 = th;
                                                                            if (fileLockTryLock == null) {
                                                                                throw th10;
                                                                            }
                                                                            try {
                                                                                fileLockTryLock.close();
                                                                                throw th10;
                                                                            } catch (Throwable th11) {
                                                                                th10.addSuppressed(th11);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    Throwable th13 = th;
                                                                    if (channel == null) {
                                                                        throw th13;
                                                                    }
                                                                    try {
                                                                        channel.close();
                                                                        throw th13;
                                                                    } catch (Throwable th14) {
                                                                        th13.addSuppressed(th14);
                                                                        throw th13;
                                                                    }
                                                                }
                                                            } catch (Throwable th15) {
                                                                th = th15;
                                                            }
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                        }
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        th2 = th;
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th2;
                                                        } catch (Throwable th18) {
                                                            th2.addSuppressed(th18);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th19) {
                                                    th = th19;
                                                    th2 = th;
                                                    fileOutputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Throwable th20) {
                                                th = th20;
                                                th = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th;
                                                } catch (Throwable th21) {
                                                    th.addSuppressed(th21);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th22) {
                                            th = th22;
                                            th = th;
                                            byteArrayInputStream.close();
                                            throw th;
                                        }
                                    } catch (FileNotFoundException e12) {
                                        e = e12;
                                        r7 = 1;
                                        pr0Var2.d(6, e);
                                        r8 = r7;
                                        pr0Var2.h = null;
                                        pr0Var2.g = null;
                                        z3 = false;
                                        r9 = r8;
                                    } catch (IOException e13) {
                                        e = e13;
                                        r7 = 1;
                                        pr0Var2.d(7, e);
                                        r8 = r7;
                                        pr0Var2.h = null;
                                        pr0Var2.g = null;
                                        z3 = false;
                                        r9 = r8;
                                    }
                                } catch (FileNotFoundException e14) {
                                    e = e14;
                                    pr0Var2.d(6, e);
                                    r8 = r7;
                                    pr0Var2.h = null;
                                    pr0Var2.g = null;
                                    z3 = false;
                                    r9 = r8;
                                } catch (IOException e15) {
                                    e = e15;
                                    pr0Var2.d(7, e);
                                    r8 = r7;
                                    pr0Var2.h = null;
                                    pr0Var2.g = null;
                                    z3 = false;
                                    r9 = r8;
                                }
                            } catch (Throwable th23) {
                                pr0Var2.h = null;
                                pr0Var2.g = null;
                                throw th23;
                            }
                        }
                        if (z3) {
                            c(packageInfo, filesDir);
                        }
                        z4 = z3;
                        r12 = r9;
                    } catch (Throwable th24) {
                        try {
                            C.close();
                            throw th24;
                        } catch (IOException e16) {
                            mb3Var.f(7, e16);
                            throw th24;
                        }
                    }
                } else {
                    pr0Var2.d(4, null);
                }
                if (z4 || !z) {
                    r13 = 0;
                } else {
                    r13 = r12;
                }
                wb3.c(context, r13);
            }
            pr0Var2.d(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z2 = true;
            z4 = false;
            r12 = z2;
            if (z4) {
                r13 = 0;
            } else {
                r13 = 0;
            }
            wb3.c(context, r13);
        } catch (PackageManager.NameNotFoundException e17) {
            mb3Var.f(7, e17);
            wb3.c(context, false);
        }
    }

    public static int f(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }
}

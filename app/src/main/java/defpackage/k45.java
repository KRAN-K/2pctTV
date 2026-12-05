package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k45 {
    public static final k45 a = new k45();
    public static final ut2 b;
    public static final nj0 c;

    static {
        tt2 tt2Var = new tt2();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2Var.b(15L, timeUnit);
        tt2Var.e(60L, timeUnit);
        b = new ut2(tt2Var);
        c = e86.a(y76.c(new l44(), jw0.b));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    public static File a(Context context, df1 df1Var, bf1 bf1Var) {
        File file;
        Throwable th;
        long jLongValue;
        xv1.f(context, "ctx");
        xv1.f(df1Var, "onProgress");
        bf1Var = bf1Var;
        xv1.f(bf1Var, "isCancelled");
        File fileB = b(context);
        if (fileB.length() == 59707625) {
            return fileB;
        }
        File file2 = new File(context.getFilesDir(), "ggml-base-q5_1.bin.part");
        try {
            file2.delete();
        } catch (Throwable th2) {
            o56.a(th2);
        }
        try {
            try {
                ck3 ck3Var = new ck3();
                ck3Var.h("https://huggingface.co/ggerganov/whisper.cpp/resolve/main/ggml-base-q5_1.bin");
                ul3 ul3VarG = b.b(ck3Var.b()).g();
                try {
                    if (!ul3VarG.f()) {
                        ul3VarG.close();
                        return null;
                    }
                    wl3 wl3Var = ul3VarG.X;
                    long j = 0;
                    if (wl3Var != null) {
                        try {
                            long jF = wl3Var.f();
                            Long lValueOf = Long.valueOf(jF);
                            if (jF <= 0) {
                                lValueOf = null;
                            }
                            if (lValueOf != null) {
                                jLongValue = lValueOf.longValue();
                            } else {
                                jLongValue = 59707625;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            file = null;
                        }
                    } else {
                        jLongValue = 59707625;
                    }
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        wl3 wl3Var2 = ul3VarG.X;
                        xv1.c(wl3Var2);
                        InputStream inputStreamA = wl3Var2.a();
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            file = null;
                            try {
                                try {
                                    byte[] bArr = new byte[65536];
                                    int i = -1;
                                    while (!((Boolean) bf1Var.invoke()).booleanValue()) {
                                        int i2 = inputStreamA.read(bArr);
                                        if (i2 < 0) {
                                            fileOutputStream.close();
                                            inputStreamA.close();
                                            byte[] bArrDigest = messageDigest.digest();
                                            xv1.e(bArrDigest, "digest(...)");
                                            String strX = yg.x(bArrDigest, uc4.i0);
                                            if (file2.length() != 59707625 || !strX.equals("422f1ae452ade6f30a004d7e5c6a43195e4433bc370bf23fac9cc591f01a8898")) {
                                                file2.length();
                                                file2.delete();
                                                ul3VarG.close();
                                                return null;
                                            }
                                            ul3VarG.close();
                                            if (file2.renameTo(fileB)) {
                                                try {
                                                    new File(context.getFilesDir(), "ggml-tiny-q5_1.bin").delete();
                                                } catch (Throwable th4) {
                                                    o56.a(th4);
                                                }
                                                fileB.length();
                                                return fileB;
                                            }
                                            try {
                                                file2.delete();
                                                return null;
                                            } catch (Throwable th5) {
                                                o56.a(th5);
                                                return null;
                                            }
                                        }
                                        fileOutputStream.write(bArr, 0, i2);
                                        messageDigest.update(bArr, 0, i2);
                                        j += (long) i2;
                                        int iD = q46.d((int) ((((long) 100) * j) / jLongValue), 0, 100);
                                        if (iD != i) {
                                            df1Var.invoke(Integer.valueOf(iD));
                                            i = iD;
                                        }
                                    }
                                    fileOutputStream.close();
                                    inputStreamA.close();
                                    ul3VarG.close();
                                    return null;
                                } catch (Throwable th6) {
                                    th = th6;
                                    Throwable th7 = th;
                                    try {
                                        throw th7;
                                    } catch (Throwable th8) {
                                        s66.a(inputStreamA, th7);
                                        throw th8;
                                    }
                                }
                            } catch (Throwable th9) {
                                try {
                                    throw th9;
                                } catch (Throwable th10) {
                                    s66.a(fileOutputStream, th9);
                                    throw th10;
                                }
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            file = null;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    file = null;
                }
                th = th;
                try {
                    throw th;
                } catch (Throwable th14) {
                    s66.a(ul3VarG, th);
                    throw th14;
                }
            } catch (Throwable th15) {
                th = th15;
                th.getMessage();
                try {
                    file2.delete();
                    return file;
                } catch (Throwable th16) {
                    o56.a(th16);
                    return file;
                }
            }
        } catch (Throwable th17) {
            th = th17;
            file = null;
            th.getMessage();
            file2.delete();
            return file;
        }
    }

    public static File b(Context context) {
        xv1.f(context, "ctx");
        return new File(context.getFilesDir(), "ggml-base-q5_1.bin");
    }

    public static boolean c(Context context) {
        Object objA;
        try {
            Object systemService = context.getSystemService("connectivity");
            xv1.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            objA = Boolean.valueOf(((ConnectivityManager) systemService).isActiveNetworkMetered());
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = Boolean.TRUE;
        if (objA instanceof dm3) {
            objA = obj;
        }
        return ((Boolean) objA).booleanValue();
    }

    public static void d(Context context) {
        Object objA;
        try {
            objA = Boolean.valueOf(b(context).delete());
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof dm3) {
            objA = obj;
        }
        if (((Boolean) objA).booleanValue()) {
            df6.o(context, R.string.subtitle_speechsync_removed, false);
        }
    }

    public static void e(Context context) {
        Context applicationContext = context.getApplicationContext();
        xv1.c(applicationContext);
        if (!d76.c(applicationContext) || b(applicationContext).length() == 59707625 || c(applicationContext)) {
            return;
        }
        l46.c(c, null, new ac3(applicationContext, null, 2), 3);
    }
}

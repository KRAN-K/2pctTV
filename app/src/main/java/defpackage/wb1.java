package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class wb1 {
    public static final ei a = new ei(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final vv3 d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new r4(2));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new vv3();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 A[EDGE_INSN: B:10:0x0020->B:24:0x003d BREAK  A[LOOP:0: B:17:0x002d->B:23:0x003a]] */
    public static vb1 a(String str, Context context, qc0 qc0Var, int i) {
        ei eiVar = a;
        Typeface typeface = (Typeface) eiVar.d(str);
        if (typeface != null) {
            return new vb1(typeface);
        }
        try {
            jf4 jf4VarC = yh5.c(context, qc0Var);
            cc1[] cc1VarArr = (cc1[]) jf4VarC.T;
            int i2 = jf4VarC.S;
            int i3 = 1;
            if (i2 != 0) {
                if (i2 != 1) {
                    i3 = -3;
                    break;
                }
                i3 = -2;
            } else if (cc1VarArr != null && cc1VarArr.length != 0) {
                i3 = 0;
                for (cc1 cc1Var : cc1VarArr) {
                    int i4 = cc1Var.e;
                    if (i4 != 0) {
                        if (i4 >= 0) {
                            i3 = i4;
                            break;
                        }
                        i3 = -3;
                        break;
                    }
                }
            }
            if (i3 != 0) {
                return new vb1(i3);
            }
            Typeface typefaceC = ht4.a.c(context, cc1VarArr, i);
            if (typefaceC == null) {
                return new vb1(-3);
            }
            eiVar.e(str, typefaceC);
            return new vb1(typefaceC);
        } catch (PackageManager.NameNotFoundException unused) {
            return new vb1(-1);
        }
    }
}

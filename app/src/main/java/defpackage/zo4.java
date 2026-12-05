package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zo4 {
    public static final zo4 a = new zo4();
    public static final a61 b;

    static {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
        xv1.e(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        b = new a61(executorServiceNewFixedThreadPool);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, int i, boolean z, sj0 sj0Var) {
        yo4 yo4Var;
        if (sj0Var instanceof yo4) {
            yo4Var = (yo4) sj0Var;
            int i2 = yo4Var.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yo4Var.U = i2 - Integer.MIN_VALUE;
            } else {
                yo4Var = new yo4(this, sj0Var);
            }
        } else {
            yo4Var = new yo4(this, sj0Var);
        }
        Object objG = yo4Var.S;
        tk0 tk0Var = tk0.R;
        int i3 = yo4Var.U;
        if (i3 == 0) {
            o56.d(objG);
            qj0 qj0Var = null;
            if (str == null) {
                return null;
            }
            x83 x83Var = x83.a;
            Bitmap bitmapB = x83.b(str);
            if (bitmapB != null) {
                return bitmapB;
            }
            a61 a61Var = z ? b : x83.c;
            xo xoVar = new xo(str, i, qj0Var, 8);
            yo4Var.R = str;
            yo4Var.U = 1;
            objG = l46.g(a61Var, xoVar, yo4Var);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = yo4Var.R;
            o56.d(objG);
        }
        Bitmap bitmap = (Bitmap) objG;
        if (bitmap != null) {
            x83 x83Var2 = x83.a;
            x83.d(str, bitmap);
        }
        return bitmap;
    }
}

package defpackage;

import android.R;
import android.content.Context;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sn0 {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] e = {R.attr.drawable};
    public static final int[] f = {R.attr.name, R.attr.animation};

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final void c(Context context) {
        xv1.f(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        xv1.e(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        if (databasePath.exists()) {
            z62 z62VarD = z62.d();
            String[] strArr = z55.a;
            z62VarD.getClass();
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            xv1.e(databasePath2, "context.getDatabasePath(WORK_DATABASE_NAME)");
            File file = new File(jc.a.a(context), "androidx.work.workdb");
            String[] strArr2 = z55.a;
            int iC = q82.c(strArr2.length);
            if (iC < 16) {
                iC = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
            for (String str : strArr2) {
                linkedHashMap.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            for (Map.Entry entry : q82.i(linkedHashMap, new qw2(databasePath2, file)).entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        z62 z62VarD2 = z62.d();
                        String[] strArr3 = z55.a;
                        file3.toString();
                        z62VarD2.getClass();
                    }
                    if (file2.renameTo(file3)) {
                        file2.toString();
                        file3.toString();
                    } else {
                        file2.toString();
                        file3.toString();
                    }
                    z62 z62VarD3 = z62.d();
                    String[] strArr4 = z55.a;
                    z62VarD3.getClass();
                }
            }
        }
    }

    public static final String d(qj0 qj0Var) {
        Object objA;
        if (qj0Var instanceof gw0) {
            return qj0Var.toString();
        }
        try {
            objA = qj0Var + '@' + b(qj0Var);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (em3.a(objA) != null) {
            objA = qj0Var.getClass().getName() + '@' + b(qj0Var);
        }
        return (String) objA;
    }
}

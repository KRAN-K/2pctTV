package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ht4 {
    public static final za6 a;
    public static final ei b;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new mt4();
        } else if (i >= 28) {
            a = new lt4();
        } else if (i >= 26) {
            a = new kt4();
        } else if (jt4.c != null) {
            a = new jt4();
        } else {
            a = new it4();
        }
        b = new ei(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public static Typeface a(Context context, yb1 yb1Var, Resources resources, int i, String str, int i2, int i3, h56 h56Var, boolean z) {
        Typeface typefaceB;
        Typeface typefaceCreate;
        int i4 = 26;
        int i5 = -3;
        if (yb1Var instanceof bc1) {
            bc1 bc1Var = (bc1) yb1Var;
            String str2 = bc1Var.d;
            typefaceB = null;
            boolean z2 = false;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (h56Var != null) {
                    new Handler(Looper.getMainLooper()).post(new mz0(h56Var, typefaceCreate, i4));
                }
                return typefaceCreate;
            }
            if (!z ? h56Var == null : bc1Var.c == 0) {
                z2 = true;
            }
            int i6 = z ? bc1Var.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            ze1 ze1Var = new ze1(27);
            ze1Var.S = h56Var;
            qc0 qc0Var = bc1Var.a;
            sp5 sp5Var = new sp5(ze1Var, handler);
            int i7 = 2;
            int i8 = 3;
            if (z2) {
                ei eiVar = wb1.a;
                String str3 = ((String) qc0Var.W) + "-" + i3;
                Typeface typeface = (Typeface) wb1.a.d(str3);
                if (typeface != null) {
                    handler.post(new kg1(ze1Var, typeface, i8));
                    typefaceB = typeface;
                } else if (i6 == -1) {
                    vb1 vb1VarA = wb1.a(str3, context, qc0Var, i3);
                    sp5Var.i(vb1VarA);
                    typefaceB = vb1VarA.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    vb1 vb1Var = (vb1) wb1.b.submit(new ub1(str3, context, qc0Var, i3, 0)).get(i6, TimeUnit.MILLISECONDS);
                                    sp5Var.i(vb1Var);
                                    typefaceB = vb1Var.a;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) sp5Var.S).post(new ps((ze1) sp5Var.R, i5, i7));
                    }
                }
            } else {
                ei eiVar2 = wb1.a;
                String str4 = ((String) qc0Var.W) + "-" + i3;
                Typeface typeface2 = (Typeface) wb1.a.d(str4);
                if (typeface2 != null) {
                    handler.post(new kg1(ze1Var, typeface2, i8));
                    typefaceB = typeface2;
                } else {
                    s01 s01Var = new s01(sp5Var, 1);
                    synchronized (wb1.c) {
                        try {
                            vv3 vv3Var = wb1.d;
                            ArrayList arrayList = (ArrayList) vv3Var.getOrDefault(str4, null);
                            if (arrayList != null) {
                                arrayList.add(s01Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(s01Var);
                                vv3Var.put(str4, arrayList2);
                                ub1 ub1Var = new ub1(str4, context, qc0Var, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = wb1.b;
                                s01 s01Var2 = new s01(str4, 2);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                xh0 xh0Var = new xh0();
                                xh0Var.S = ub1Var;
                                xh0Var.T = s01Var2;
                                xh0Var.U = handler2;
                                threadPoolExecutor.execute(xh0Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            typefaceB = a.b(context, (zb1) yb1Var, resources, i3);
            if (h56Var != null) {
                if (typefaceB != null) {
                    new Handler(Looper.getMainLooper()).post(new mz0(h56Var, typefaceB, i4));
                } else {
                    h56Var.e(-3);
                }
            }
        }
        if (typefaceB != null) {
            b.e(b(resources, i, str, i2, i3), typefaceB);
        }
        return typefaceB;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}

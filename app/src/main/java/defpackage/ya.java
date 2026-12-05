package defpackage;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ya implements Choreographer.FrameCallback {
    public final /* synthetic */ l65 R;

    public ya(l65 l65Var) {
        this.R = l65Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x0136  */
    /* JADX WARN: Code duplicated, block: B:39:0x0143  */
    /* JADX WARN: Code duplicated, block: B:42:0x015e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0173  */
    /* JADX WARN: Code duplicated, block: B:48:0x0179 A[LOOP:1: B:44:0x016d->B:48:0x0179, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0191  */
    /* JADX WARN: Code duplicated, block: B:55:0x0197  */
    /* JADX WARN: Code duplicated, block: B:75:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x019d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    /* JADX WARN: Code duplicated, block: B:81:0x019a A[SYNTHETIC] */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        long j2;
        long j3;
        float f;
        float f2;
        float f3;
        zy3 zy3Var;
        boolean z;
        ArrayList arrayList;
        ThreadLocal threadLocal;
        za zaVar;
        ArrayList arrayList2;
        int iIndexOf;
        int i;
        int size;
        float f4;
        za zaVar2 = (za) ((hn3) this.R.S).S;
        long jUptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList3 = zaVar2.b;
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            yy3 yy3Var = (yy3) arrayList3.get(i2);
            if (yy3Var == null) {
                i2 = i2;
            } else {
                vv3 vv3Var = zaVar2.a;
                Long l = (Long) vv3Var.getOrDefault(yy3Var, null);
                if (l == null) {
                    j2 = yy3Var.g;
                    if (j2 == 0) {
                        yy3Var.g = jUptimeMillis;
                        yy3Var.a(yy3Var.b);
                        i2 = i2;
                    } else {
                        j3 = jUptimeMillis - j2;
                        yy3Var.g = jUptimeMillis;
                        if (yy3Var.m) {
                            f4 = yy3Var.l;
                            if (f4 != Float.MAX_VALUE) {
                                yy3Var.k.i = f4;
                                yy3Var.l = Float.MAX_VALUE;
                            }
                            yy3Var.b = (float) yy3Var.k.i;
                            yy3Var.a = 0.0f;
                            yy3Var.m = false;
                            f2 = Float.MAX_VALUE;
                        } else {
                            i2 = i2;
                            if (yy3Var.l != Float.MAX_VALUE) {
                                zy3 zy3Var2 = yy3Var.k;
                                double d = zy3Var2.i;
                                long j4 = j3 / 2;
                                d01 d01VarA = zy3Var2.a(yy3Var.b, yy3Var.a, j4);
                                zy3 zy3Var3 = yy3Var.k;
                                zy3Var3.i = yy3Var.l;
                                yy3Var.l = Float.MAX_VALUE;
                                d01 d01VarA2 = zy3Var3.a(d01VarA.a, d01VarA.b, j4);
                                yy3Var.b = d01VarA2.a;
                                yy3Var.a = d01VarA2.b;
                                f = -3.4028235E38f;
                                f2 = Float.MAX_VALUE;
                            } else {
                                f = -3.4028235E38f;
                                f2 = Float.MAX_VALUE;
                                d01 d01VarA3 = yy3Var.k.a(yy3Var.b, yy3Var.a, j3);
                                yy3Var.b = d01VarA3.a;
                                yy3Var.a = d01VarA3.b;
                            }
                            float fMax = Math.max(yy3Var.b, f);
                            yy3Var.b = fMax;
                            float fMin = Math.min(fMax, f2);
                            yy3Var.b = fMin;
                            f3 = yy3Var.a;
                            zy3Var = yy3Var.k;
                            zy3Var.getClass();
                            if (Math.abs(f3) < zy3Var.e) {
                            }
                            z = false;
                            float fMin2 = Math.min(yy3Var.b, f2);
                            yy3Var.b = fMin2;
                            float fMax2 = Math.max(fMin2, -3.4028235E38f);
                            yy3Var.b = fMax2;
                            yy3Var.a(fMax2);
                            if (z) {
                                arrayList = yy3Var.i;
                                yy3Var.f = false;
                                threadLocal = za.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new za());
                                }
                                zaVar = (za) threadLocal.get();
                                zaVar.a.remove(yy3Var);
                                arrayList2 = zaVar.b;
                                iIndexOf = arrayList2.indexOf(yy3Var);
                                if (iIndexOf >= 0) {
                                    arrayList2.set(iIndexOf, null);
                                    zaVar.e = true;
                                }
                                yy3Var.g = 0L;
                                yy3Var.c = false;
                                for (i = 0; i < arrayList.size(); i++) {
                                    if (arrayList.get(i) == null) {
                                        arrayList.get(i).getClass();
                                        throw new ClassCastException();
                                    }
                                }
                                for (size = arrayList.size() - 1; size >= 0; size--) {
                                    if (arrayList.get(size) == null) {
                                        arrayList.remove(size);
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                        z = true;
                        float fMin3 = Math.min(yy3Var.b, f2);
                        yy3Var.b = fMin3;
                        float fMax3 = Math.max(fMin3, -3.4028235E38f);
                        yy3Var.b = fMax3;
                        yy3Var.a(fMax3);
                        if (z) {
                            arrayList = yy3Var.i;
                            yy3Var.f = false;
                            threadLocal = za.f;
                            if (threadLocal.get() == null) {
                                threadLocal.set(new za());
                            }
                            zaVar = (za) threadLocal.get();
                            zaVar.a.remove(yy3Var);
                            arrayList2 = zaVar.b;
                            iIndexOf = arrayList2.indexOf(yy3Var);
                            if (iIndexOf >= 0) {
                                arrayList2.set(iIndexOf, null);
                                zaVar.e = true;
                            }
                            yy3Var.g = 0L;
                            yy3Var.c = false;
                            while (i < arrayList.size()) {
                                if (arrayList.get(i) == null) {
                                    arrayList.get(i).getClass();
                                    throw new ClassCastException();
                                }
                            }
                            while (size >= 0) {
                                if (arrayList.get(size) == null) {
                                    arrayList.remove(size);
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                } else if (l.longValue() < jUptimeMillis2) {
                    vv3Var.remove(yy3Var);
                    j2 = yy3Var.g;
                    if (j2 == 0) {
                        yy3Var.g = jUptimeMillis;
                        yy3Var.a(yy3Var.b);
                        i2 = i2;
                    } else {
                        j3 = jUptimeMillis - j2;
                        yy3Var.g = jUptimeMillis;
                        if (yy3Var.m) {
                            f4 = yy3Var.l;
                            if (f4 != Float.MAX_VALUE) {
                                yy3Var.k.i = f4;
                                yy3Var.l = Float.MAX_VALUE;
                            }
                            yy3Var.b = (float) yy3Var.k.i;
                            yy3Var.a = 0.0f;
                            yy3Var.m = false;
                            f2 = Float.MAX_VALUE;
                        } else {
                            i2 = i2;
                            if (yy3Var.l != Float.MAX_VALUE) {
                                zy3 zy3Var4 = yy3Var.k;
                                double d2 = zy3Var4.i;
                                long j5 = j3 / 2;
                                d01 d01VarA4 = zy3Var4.a(yy3Var.b, yy3Var.a, j5);
                                zy3 zy3Var5 = yy3Var.k;
                                zy3Var5.i = yy3Var.l;
                                yy3Var.l = Float.MAX_VALUE;
                                d01 d01VarA5 = zy3Var5.a(d01VarA4.a, d01VarA4.b, j5);
                                yy3Var.b = d01VarA5.a;
                                yy3Var.a = d01VarA5.b;
                                f = -3.4028235E38f;
                                f2 = Float.MAX_VALUE;
                            } else {
                                f = -3.4028235E38f;
                                f2 = Float.MAX_VALUE;
                                d01 d01VarA6 = yy3Var.k.a(yy3Var.b, yy3Var.a, j3);
                                yy3Var.b = d01VarA6.a;
                                yy3Var.a = d01VarA6.b;
                            }
                            float fMax4 = Math.max(yy3Var.b, f);
                            yy3Var.b = fMax4;
                            float fMin4 = Math.min(fMax4, f2);
                            yy3Var.b = fMin4;
                            f3 = yy3Var.a;
                            zy3Var = yy3Var.k;
                            zy3Var.getClass();
                            if (Math.abs(f3) < zy3Var.e || Math.abs(fMin4 - ((float) zy3Var.i)) >= zy3Var.d) {
                                z = false;
                            } else {
                                yy3Var.b = (float) yy3Var.k.i;
                                yy3Var.a = 0.0f;
                            }
                            float fMin5 = Math.min(yy3Var.b, f2);
                            yy3Var.b = fMin5;
                            float fMax5 = Math.max(fMin5, -3.4028235E38f);
                            yy3Var.b = fMax5;
                            yy3Var.a(fMax5);
                            if (z) {
                                arrayList = yy3Var.i;
                                yy3Var.f = false;
                                threadLocal = za.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new za());
                                }
                                zaVar = (za) threadLocal.get();
                                zaVar.a.remove(yy3Var);
                                arrayList2 = zaVar.b;
                                iIndexOf = arrayList2.indexOf(yy3Var);
                                if (iIndexOf >= 0) {
                                    arrayList2.set(iIndexOf, null);
                                    zaVar.e = true;
                                }
                                yy3Var.g = 0L;
                                yy3Var.c = false;
                                while (i < arrayList.size()) {
                                    if (arrayList.get(i) == null) {
                                        arrayList.get(i).getClass();
                                        throw new ClassCastException();
                                    }
                                }
                                while (size >= 0) {
                                    if (arrayList.get(size) == null) {
                                        arrayList.remove(size);
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                        z = true;
                        float fMin6 = Math.min(yy3Var.b, f2);
                        yy3Var.b = fMin6;
                        float fMax6 = Math.max(fMin6, -3.4028235E38f);
                        yy3Var.b = fMax6;
                        yy3Var.a(fMax6);
                        if (z) {
                            arrayList = yy3Var.i;
                            yy3Var.f = false;
                            threadLocal = za.f;
                            if (threadLocal.get() == null) {
                                threadLocal.set(new za());
                            }
                            zaVar = (za) threadLocal.get();
                            zaVar.a.remove(yy3Var);
                            arrayList2 = zaVar.b;
                            iIndexOf = arrayList2.indexOf(yy3Var);
                            if (iIndexOf >= 0) {
                                arrayList2.set(iIndexOf, null);
                                zaVar.e = true;
                            }
                            yy3Var.g = 0L;
                            yy3Var.c = false;
                            while (i < arrayList.size()) {
                                if (arrayList.get(i) == null) {
                                    arrayList.get(i).getClass();
                                    throw new ClassCastException();
                                }
                            }
                            while (size >= 0) {
                                if (arrayList.get(size) == null) {
                                    arrayList.remove(size);
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                } else {
                    i2 = i2;
                }
            }
            i2++;
        }
        if (zaVar2.e) {
            for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                if (arrayList3.get(size2) == null) {
                    arrayList3.remove(size2);
                }
            }
            zaVar2.e = false;
        }
        if (arrayList3.size() > 0) {
            if (zaVar2.d == null) {
                zaVar2.d = new l65(zaVar2.c);
            }
            l65 l65Var = zaVar2.d;
            ((Choreographer) l65Var.T).postFrameCallback((ya) l65Var.U);
        }
    }
}

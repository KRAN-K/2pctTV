package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oj2 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public Object k;
    public Object l;

    public oj2() {
        this.b = new dv3[4];
        this.c = new Matrix[4];
        this.d = new Matrix[4];
        this.e = new PointF();
        this.f = new Path();
        this.g = new Path();
        this.h = new dv3();
        this.i = new float[2];
        this.j = new float[2];
        this.k = new Path();
        this.l = new Path();
        this.a = true;
        for (int i = 0; i < 4; i++) {
            ((dv3[]) this.b)[i] = new dv3();
            ((Matrix[]) this.c)[i] = new Matrix();
            ((Matrix[]) this.d)[i] = new Matrix();
        }
    }

    public qb4 a(int i, ArrayList arrayList, ov3 ov3Var) {
        ArrayList arrayList2 = (ArrayList) this.c;
        if (!arrayList.isEmpty()) {
            this.k = ov3Var;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                nj2 nj2Var = (nj2) arrayList.get(i2 - i);
                if (i2 > 0) {
                    nj2 nj2Var2 = (nj2) arrayList2.get(i2 - 1);
                    nj2Var.d = nj2Var2.a.V.getWindowCount() + nj2Var2.d;
                    nj2Var.e = false;
                    nj2Var.c.clear();
                } else {
                    nj2Var.d = 0;
                    nj2Var.e = false;
                    nj2Var.c.clear();
                }
                int windowCount = nj2Var.a.V.getWindowCount();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((nj2) arrayList2.get(i3)).d += windowCount;
                }
                arrayList2.add(i2, nj2Var);
                ((HashMap) this.e).put(nj2Var.b, nj2Var);
                if (this.a) {
                    g(nj2Var);
                    if (((IdentityHashMap) this.d).isEmpty()) {
                        ((HashSet) this.h).add(nj2Var);
                    } else {
                        mj2 mj2Var = (mj2) ((HashMap) this.f).get(nj2Var);
                        if (mj2Var != null) {
                            mj2Var.a.disable(mj2Var.b);
                        }
                    }
                }
            }
        }
        return c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(uu3 uu3Var, float f, RectF rectF, qd1 qd1Var, Path path) {
        char c;
        int i;
        v01 v01Var;
        Path path2;
        qd1 qd1Var2;
        char c2;
        hk0 hk0Var;
        w76 w76Var;
        qd1 qd1Var3 = qd1Var;
        Path path3 = path;
        Matrix[] matrixArr = (Matrix[]) this.d;
        float[] fArr = (float[]) this.i;
        dv3[] dv3VarArr = (dv3[]) this.b;
        Matrix[] matrixArr2 = (Matrix[]) this.c;
        path3.rewind();
        Path path4 = (Path) this.f;
        path4.rewind();
        Path path5 = (Path) this.g;
        path5.rewind();
        path5.addRect(rectF, Path.Direction.CW);
        int i2 = 0;
        while (true) {
            c = 0;
            if (i2 >= 4) {
                break;
            }
            PointF pointF = (PointF) this.e;
            if (i2 == 1) {
                hk0Var = uu3Var.g;
            } else if (i2 != 2) {
                hk0Var = i2 != 3 ? uu3Var.f : uu3Var.e;
            } else {
                hk0Var = uu3Var.h;
            }
            if (i2 == 1) {
                w76Var = uu3Var.c;
            } else if (i2 != 2) {
                w76Var = i2 != 3 ? uu3Var.b : uu3Var.a;
            } else {
                w76Var = uu3Var.d;
            }
            Matrix[] matrixArr3 = matrixArr;
            dv3 dv3Var = dv3VarArr[i2];
            w76Var.getClass();
            w76Var.c(dv3Var, f, hk0Var.a(rectF));
            int i3 = i2 + 1;
            float f2 = (i3 % 4) * 90;
            matrixArr2[i2].reset();
            if (i2 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i2 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i2 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f2);
            dv3 dv3Var2 = dv3VarArr[i2];
            fArr[0] = dv3Var2.c;
            fArr[1] = dv3Var2.d;
            matrixArr2[i2].mapPoints(fArr);
            matrixArr3[i2].reset();
            matrixArr3[i2].setTranslate(fArr[0], fArr[1]);
            matrixArr3[i2].preRotate(f2);
            i2 = i3;
            matrixArr = matrixArr3;
        }
        Matrix[] matrixArr4 = matrixArr;
        char c3 = 1;
        int i4 = 0;
        for (i = 4; i4 < i; i = 4) {
            dv3 dv3Var3 = dv3VarArr[i4];
            fArr[c] = dv3Var3.a;
            fArr[c3] = dv3Var3.b;
            matrixArr2[i4].mapPoints(fArr);
            if (i4 == 0) {
                path3.moveTo(fArr[c], fArr[c3]);
            } else {
                path3.lineTo(fArr[c], fArr[c3]);
            }
            dv3VarArr[i4].b(matrixArr2[i4], path3);
            if (qd1Var3 != null) {
                dv3 dv3Var4 = dv3VarArr[i4];
                Matrix matrix = matrixArr2[i4];
                da2 da2Var = (da2) qd1Var3.S;
                BitSet bitSet = da2Var.U;
                dv3Var4.getClass();
                bitSet.set(i4, (boolean) c);
                cv3[] cv3VarArr = da2Var.S;
                dv3Var4.a(dv3Var4.f);
                cv3VarArr[i4] = new wu3(new ArrayList(dv3Var4.h), new Matrix(matrix));
            }
            Path path6 = (Path) this.k;
            dv3 dv3Var5 = (dv3) this.h;
            int i5 = i4 + 1;
            int i6 = i5 % 4;
            dv3 dv3Var6 = dv3VarArr[i4];
            dv3[] dv3VarArr2 = dv3VarArr;
            fArr[0] = dv3Var6.c;
            fArr[1] = dv3Var6.d;
            matrixArr2[i4].mapPoints(fArr);
            float[] fArr2 = (float[]) this.j;
            dv3 dv3Var7 = dv3VarArr2[i6];
            Matrix[] matrixArr5 = matrixArr2;
            fArr2[0] = dv3Var7.a;
            fArr2[1] = dv3Var7.b;
            matrixArr5[i6].mapPoints(fArr2);
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            dv3 dv3Var8 = dv3VarArr2[i4];
            fArr[0] = dv3Var8.c;
            fArr[1] = dv3Var8.d;
            matrixArr5[i4].mapPoints(fArr);
            float fAbs = (i4 == 1 || i4 == 3) ? Math.abs(rectF.centerX() - fArr[0]) : Math.abs(rectF.centerY() - fArr[1]);
            dv3Var5.d(0.0f, 0.0f, 270.0f, 0.0f);
            if (i4 == 1) {
                v01Var = uu3Var.k;
            } else if (i4 != 2) {
                v01Var = i4 != 3 ? uu3Var.j : uu3Var.i;
            } else {
                v01Var = uu3Var.l;
            }
            v01Var.m(fMax, fAbs, f, dv3Var5);
            path6.reset();
            dv3Var5.b(matrixArr4[i4], path6);
            if (this.a && (v01Var.l() || f(path6, i4) || f(path6, i6))) {
                path6.op(path6, path5, Path.Op.DIFFERENCE);
                fArr[0] = dv3Var5.a;
                c3 = 1;
                fArr[1] = dv3Var5.b;
                matrixArr4[i4].mapPoints(fArr);
                path4.moveTo(fArr[0], fArr[1]);
                dv3Var5.b(matrixArr4[i4], path4);
                path2 = path;
            } else {
                c3 = 1;
                path2 = path;
                dv3Var5.b(matrixArr4[i4], path2);
            }
            if (qd1Var != null) {
                Matrix matrix2 = matrixArr4[i4];
                qd1Var2 = qd1Var;
                da2 da2Var2 = (da2) qd1Var2.S;
                c2 = 0;
                da2Var2.U.set(i4 + 4, false);
                cv3[] cv3VarArr2 = da2Var2.T;
                dv3Var5.a(dv3Var5.f);
                cv3VarArr2[i4] = new wu3(new ArrayList(dv3Var5.h), new Matrix(matrix2));
            } else {
                qd1Var2 = qd1Var;
                c2 = 0;
            }
            path3 = path2;
            qd1Var3 = qd1Var2;
            i4 = i5;
            c = c2;
            dv3VarArr = dv3VarArr2;
            matrixArr2 = matrixArr5;
        }
        Path path7 = path3;
        path7.close();
        path4.close();
        if (path4.isEmpty()) {
            return;
        }
        path7.op(path4, Path.Op.UNION);
    }

    public qb4 c() {
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList.isEmpty()) {
            return qb4.EMPTY;
        }
        int windowCount = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            nj2 nj2Var = (nj2) arrayList.get(i);
            nj2Var.d = windowCount;
            windowCount += nj2Var.a.V.getWindowCount();
        }
        return new p73(arrayList, (ov3) this.k);
    }

    public void d() {
        Iterator it = ((HashSet) this.h).iterator();
        while (it.hasNext()) {
            nj2 nj2Var = (nj2) it.next();
            if (nj2Var.c.isEmpty()) {
                mj2 mj2Var = (mj2) ((HashMap) this.f).get(nj2Var);
                if (mj2Var != null) {
                    mj2Var.a.disable(mj2Var.b);
                }
                it.remove();
            }
        }
    }

    public void e(nj2 nj2Var) {
        if (nj2Var.e && nj2Var.c.isEmpty()) {
            mj2 mj2Var = (mj2) ((HashMap) this.f).remove(nj2Var);
            mj2Var.getClass();
            rt0 rt0Var = mj2Var.c;
            cj2 cj2Var = mj2Var.a;
            cj2Var.releaseSource(mj2Var.b);
            cj2Var.removeEventListener(rt0Var);
            cj2Var.removeDrmEventListener(rt0Var);
            ((HashSet) this.h).remove(nj2Var);
        }
    }

    public boolean f(Path path, int i) {
        Path path2 = (Path) this.l;
        path2.reset();
        ((dv3[]) this.b)[i].b(((Matrix[]) this.c)[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [bj2, ij2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void g(nj2 nj2Var) {
        w82 w82Var = nj2Var.a;
        ?? r1 = new bj2() { // from class: ij2
            @Override // defpackage.bj2
            public final void b(fs fsVar, qb4 qb4Var) {
                o74 o74Var = ((n71) this.R.g).Y;
                o74Var.d(2);
                o74Var.e(22);
            }
        };
        rt0 rt0Var = new rt0(11, this, nj2Var, false);
        ((HashMap) this.f).put(nj2Var, new mj2(w82Var, r1, rt0Var));
        int i = lw4.a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        w82Var.addEventListener(new Handler(looperMyLooper, null), rt0Var);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        w82Var.addDrmEventListener(new Handler(looperMyLooper2, null), rt0Var);
        w82Var.prepareSource(r1, (pj4) this.l, (c73) this.b);
    }

    public void h(jd2 jd2Var) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.d;
        nj2 nj2Var = (nj2) identityHashMap.remove(jd2Var);
        nj2Var.getClass();
        nj2Var.a.releasePeriod(jd2Var);
        nj2Var.c.remove(((t82) jd2Var).R);
        if (!identityHashMap.isEmpty()) {
            d();
        }
        e(nj2Var);
    }

    public void i(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            nj2 nj2Var = (nj2) arrayList.remove(i3);
            ((HashMap) this.e).remove(nj2Var.b);
            int i4 = -nj2Var.a.V.getWindowCount();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((nj2) arrayList.get(i5)).d += i4;
            }
            nj2Var.e = true;
            if (this.a) {
                e(nj2Var);
            }
        }
    }

    public oj2(n71 n71Var, ap0 ap0Var, o74 o74Var, c73 c73Var) {
        this.b = c73Var;
        this.g = n71Var;
        this.k = new ov3();
        this.d = new IdentityHashMap();
        this.e = new HashMap();
        this.c = new ArrayList();
        this.i = ap0Var;
        this.j = o74Var;
        this.f = new HashMap();
        this.h = new HashSet();
    }
}

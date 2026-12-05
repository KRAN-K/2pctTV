package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v15 implements tv4 {
    public final HashSet R;
    public final aw4 V;
    public final x20 W;
    public final x20 X;
    public final HashSet Z;
    public final HashMap a0;
    public final xk3 b0;
    public final xk3 c0;
    public final HashMap S = new HashMap();
    public final HashMap T = new HashMap();
    public final HashMap U = new HashMap();
    public final u40 Y = new u40(this, 2);

    public v15(x20 x20Var, x20 x20Var2, HashSet hashSet, aw4 aw4Var, ki2 ki2Var) {
        this.W = x20Var;
        this.X = x20Var2;
        this.V = aw4Var;
        this.R = hashSet;
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            uv4 uv4Var = (uv4) it.next();
            map.put(uv4Var, uv4Var.l(x20Var.n(), null, uv4Var.e(true, aw4Var)));
        }
        this.a0 = map;
        HashSet hashSet2 = new HashSet(map.values());
        this.Z = hashSet2;
        this.b0 = new xk3(x20Var, hashSet2);
        if (this.X != null) {
            this.c0 = new xk3(this.X, hashSet2);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            uv4 uv4Var2 = (uv4) it2.next();
            this.U.put(uv4Var2, Boolean.FALSE);
            this.T.put(uv4Var2, new u15(x20Var, this, ki2Var));
        }
    }

    public static void q(k54 k54Var, zs0 zs0Var, it3 it3Var) {
        k54Var.d();
        try {
            a96.a();
            k54Var.a();
            j54 j54Var = k54Var.l;
            Objects.requireNonNull(j54Var);
            j54Var.g(zs0Var, new g54(j54Var, 0));
        } catch (ys0 unused) {
            gt3 gt3Var = it3Var.f;
            if (gt3Var != null) {
                gt3Var.a(it3Var);
            }
        }
    }

    public static zs0 r(uv4 uv4Var) {
        List listB = uv4Var instanceof ks1 ? uv4Var.m.b() : Collections.unmodifiableList(uv4Var.m.g.a);
        n26.f(null, listB.size() <= 1);
        if (listB.size() == 1) {
            return (zs0) listB.get(0);
        }
        return null;
    }

    @Override // defpackage.tv4
    public final void b(uv4 uv4Var) {
        zs0 zs0VarR;
        a96.a();
        k54 k54Var = (k54) this.S.get(uv4Var);
        Objects.requireNonNull(k54Var);
        if (s(uv4Var) && (zs0VarR = r(uv4Var)) != null) {
            q(k54Var, zs0VarR, uv4Var.m);
        }
    }

    @Override // defpackage.tv4
    public final void d(uv4 uv4Var) {
        a96.a();
        if (s(uv4Var)) {
            return;
        }
        this.U.put(uv4Var, Boolean.TRUE);
        zs0 zs0VarR = r(uv4Var);
        if (zs0VarR != null) {
            k54 k54Var = (k54) this.S.get(uv4Var);
            Objects.requireNonNull(k54Var);
            q(k54Var, zs0VarR, uv4Var.m);
        }
    }

    @Override // defpackage.tv4
    public final void h(uv4 uv4Var) {
        a96.a();
        if (s(uv4Var)) {
            k54 k54Var = (k54) this.S.get(uv4Var);
            Objects.requireNonNull(k54Var);
            zs0 zs0VarR = r(uv4Var);
            if (zs0VarR != null) {
                q(k54Var, zs0VarR, uv4Var.m);
                return;
            }
            a96.a();
            k54Var.a();
            k54Var.l.a();
        }
    }

    @Override // defpackage.tv4
    public final void o(uv4 uv4Var) {
        a96.a();
        if (s(uv4Var)) {
            this.U.put(uv4Var, Boolean.FALSE);
            k54 k54Var = (k54) this.S.get(uv4Var);
            Objects.requireNonNull(k54Var);
            a96.a();
            k54Var.a();
            k54Var.l.a();
        }
    }

    public final gm p(uv4 uv4Var, xk3 xk3Var, x20 x20Var, k54 k54Var, int i, boolean z) {
        Size sizeD;
        int i2;
        int iG = x20Var.n().g(i);
        Matrix matrix = k54Var.b;
        RectF rectF = qj4.a;
        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
        matrix.mapVectors(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = (f2 * f4) + (f * f3);
        float f6 = (f * f4) - (f2 * f3);
        float f7 = (f4 * f4) + (f3 * f3);
        boolean z2 = false;
        double dSqrt = Math.sqrt((f2 * f2) + (f * f)) * Math.sqrt(f7);
        boolean z3 = ((float) Math.toDegrees(Math.atan2(((double) f6) / dSqrt, ((double) f5) / dSqrt))) > 0.0f;
        xv4 xv4Var = (xv4) this.a0.get(uv4Var);
        Objects.requireNonNull(xv4Var);
        Rect rectA = k54Var.d;
        float[] fArr2 = new float[9];
        k54Var.b.getValues(fArr2);
        int iF = qj4.f((int) Math.round(Math.atan2(fArr2[3], fArr2[0]) * 57.29577951308232d));
        xk3Var.getClass();
        if (qj4.b(iF)) {
            rectA = new Rect(rectA.top, rectA.left, rectA.bottom, rectA.right);
            z2 = true;
        }
        if (z) {
            sizeD = qj4.d(rectA);
            Iterator it = xk3Var.b(xv4Var).iterator();
            while (it.hasNext()) {
                Size sizeD2 = qj4.d(xk3.a((Size) it.next(), sizeD));
                if (!xk3.c(sizeD2, sizeD)) {
                    sizeD = sizeD2;
                    break;
                }
            }
        } else {
            Size sizeD3 = qj4.d(rectA);
            List listB = xk3Var.b(xv4Var);
            Iterator it2 = listB.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    Iterator it3 = listB.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            sizeD = sizeD3;
                            break;
                        }
                        Size size = (Size) it3.next();
                        if (!xk3.c(size, sizeD3)) {
                            sizeD = size;
                            break;
                        }
                    }
                } else {
                    Size size2 = (Size) it2.next();
                    Rational rationalG = ch.a;
                    if (!ch.a(rationalG, sizeD3)) {
                        rationalG = ch.c;
                        if (!ch.a(rationalG, sizeD3)) {
                            rationalG = xk3.g(sizeD3);
                        }
                    }
                    if (!xk3Var.d(rationalG, size2) && !xk3.c(size2, sizeD3)) {
                        sizeD = size2;
                        break;
                    }
                }
            }
            rectA = xk3.a(sizeD3, sizeD);
        }
        Pair pair = new Pair(rectA, sizeD);
        Rect rect = (Rect) pair.first;
        Size size3 = (Size) pair.second;
        if (z2) {
            Size size4 = new Size(size3.getHeight(), size3.getWidth());
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
            size3 = size4;
        }
        Pair pair2 = new Pair(rect, size3);
        Rect rect2 = (Rect) pair2.first;
        Size size5 = (Size) pair2.second;
        int iG2 = this.W.n().g(((us1) uv4Var.f).w());
        u15 u15Var = (u15) this.T.get(uv4Var);
        Objects.requireNonNull(u15Var);
        u15Var.T.c = iG2;
        int iF2 = qj4.f((k54Var.i + iG2) - iG);
        if (uv4Var instanceof y93) {
            i2 = 1;
        } else {
            i2 = uv4Var instanceof ks1 ? 4 : 2;
        }
        return new gm(UUID.randomUUID(), i2, uv4Var instanceof ks1 ? 256 : 34, rect2, qj4.e(size5, iF2), iF2, uv4Var.k(x20Var) ^ z3);
    }

    public final boolean s(uv4 uv4Var) {
        Boolean bool = (Boolean) this.U.get(uv4Var);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public final void t(HashMap map) {
        HashMap map2 = this.S;
        map2.clear();
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            uv4 uv4Var = (uv4) entry.getKey();
            k54 k54Var = (k54) entry.getValue();
            uv4Var.y(k54Var.d);
            uv4Var.x(k54Var.b);
            uv4Var.g = uv4Var.v(k54Var.g, null);
            uv4Var.o();
        }
    }
}

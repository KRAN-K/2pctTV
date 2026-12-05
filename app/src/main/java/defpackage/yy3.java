package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yy3 {
    public static final c01 n = new c01();
    public static final c01 o = new c01();
    public static final c01 p = new c01();
    public static final c01 q = new c01();
    public static final c01 r = new c01();
    public static final c01 s = new c01();
    public float a;
    public float b;
    public boolean c;
    public final qu0 d;
    public final pu0 e;
    public boolean f;
    public long g;
    public final float h;
    public final ArrayList i;
    public final ArrayList j;
    public zy3 k;
    public float l;
    public boolean m;

    public yy3(qu0 qu0Var) {
        pu0 pu0Var = qu0.h0;
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = 0L;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.d = qu0Var;
        this.e = pu0Var;
        if (pu0Var == p || pu0Var == q || pu0Var == r) {
            this.h = 0.1f;
        } else if (pu0Var == s || pu0Var == n || pu0Var == o) {
            this.h = 0.00390625f;
        } else {
            this.h = 1.0f;
        }
        this.k = null;
        this.l = Float.MAX_VALUE;
        this.m = false;
    }

    public final void a(float f) {
        this.e.getClass();
        qu0 qu0Var = this.d;
        qu0Var.f0.b = f / 10000.0f;
        qu0Var.invalidateSelf();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i >= arrayList.size()) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
                return;
            }
            if (arrayList.get(i) != null) {
                arrayList.get(i).getClass();
                throw new ClassCastException();
            }
            i++;
        }
    }

    public final void b() {
        if (this.k.b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f) {
            this.m = true;
        }
    }
}

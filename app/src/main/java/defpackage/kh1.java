package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kh1 {
    public final vz3 a;
    public final Handler b;
    public final ArrayList c;
    public final nk3 d;
    public final ju e;
    public boolean f;
    public boolean g;
    public jk3 h;
    public hh1 i;
    public boolean j;
    public hh1 k;
    public Bitmap l;
    public hh1 m;
    public int n;
    public int o;
    public int p;

    public kh1(a aVar, vz3 vz3Var, int i, int i2, Bitmap bitmap) {
        ju juVar = aVar.R;
        qh1 qh1Var = aVar.T;
        Context baseContext = qh1Var.getBaseContext();
        j26.c(baseContext, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        nk3 nk3VarB = a.b(baseContext).W.b(baseContext);
        Context baseContext2 = qh1Var.getBaseContext();
        j26.c(baseContext2, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        nk3 nk3VarB2 = a.b(baseContext2).W.b(baseContext2);
        nk3VarB2.getClass();
        jk3 jk3VarT = new jk3(nk3VarB2.R, nk3VarB2, Bitmap.class, nk3VarB2.S).a(nk3.c0).a(((sk3) ((sk3) ((sk3) new sk3().e(uv0.b)).s()).o()).h(i, i2));
        this.c = new ArrayList();
        this.d = nk3VarB;
        Handler handler = new Handler(Looper.getMainLooper(), new jh1(this, 0));
        this.e = juVar;
        this.b = handler;
        this.h = jk3VarT;
        this.a = vz3Var;
        c(su4.b, bitmap);
    }

    public final void a() {
        int i;
        int i2;
        if (!this.f || this.g) {
            return;
        }
        hh1 hh1Var = this.m;
        if (hh1Var != null) {
            this.m = null;
            b(hh1Var);
            return;
        }
        this.g = true;
        vz3 vz3Var = this.a;
        mh1 mh1Var = vz3Var.l;
        int i3 = mh1Var.c;
        if (i3 <= 0 || (i2 = vz3Var.k) < 0) {
            i = 0;
        } else {
            i = (i2 < 0 || i2 >= i3) ? -1 : ((gh1) mh1Var.e.get(i2)).i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i);
        int i4 = (vz3Var.k + 1) % vz3Var.l.c;
        vz3Var.k = i4;
        this.k = new hh1(this.b, i4, jUptimeMillis);
        jk3 jk3VarT = this.h.a((sk3) new sk3().n(new ct2(Double.valueOf(Math.random()))));
        jk3VarT.m0 = vz3Var;
        jk3VarT.n0 = true;
        jk3VarT.u(this.k);
    }

    public final void b(hh1 hh1Var) {
        this.g = false;
        boolean z = this.j;
        Handler handler = this.b;
        if (z) {
            handler.obtainMessage(2, hh1Var).sendToTarget();
            return;
        }
        if (!this.f) {
            this.m = hh1Var;
            return;
        }
        if (hh1Var.X != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.e.d(bitmap);
                this.l = null;
            }
            hh1 hh1Var2 = this.i;
            this.i = hh1Var;
            ArrayList arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                dh1 dh1Var = (dh1) ((ih1) arrayList.get(size));
                Object callback = dh1Var.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    dh1Var.stop();
                    dh1Var.invalidateSelf();
                } else {
                    dh1Var.invalidateSelf();
                    kh1 kh1Var = (kh1) dh1Var.R.b;
                    hh1 hh1Var3 = kh1Var.i;
                    if ((hh1Var3 != null ? hh1Var3.V : -1) == kh1Var.a.l.c - 1) {
                        dh1Var.W++;
                    }
                    int i = dh1Var.X;
                    if (i != -1 && dh1Var.W >= i) {
                        dh1Var.stop();
                    }
                }
            }
            if (hh1Var2 != null) {
                handler.obtainMessage(2, hh1Var2).sendToTarget();
            }
        }
        a();
    }

    public final void c(rj4 rj4Var, Bitmap bitmap) {
        j26.c(rj4Var, "Argument must not be null");
        j26.c(bitmap, "Argument must not be null");
        this.l = bitmap;
        this.h = this.h.a(new sk3().q(rj4Var, true));
        this.n = jw4.c(bitmap);
        this.o = bitmap.getWidth();
        this.p = bitmap.getHeight();
    }
}

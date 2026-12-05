package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z00 implements v20 {
    public final String a;
    public final e20 b;
    public final hn3 c;
    public k00 e;
    public final y00 f;
    public final rk1 h;
    public final Object d = new Object();
    public ArrayList g = null;

    public z00(a30 a30Var, String str) {
        str.getClass();
        this.a = str;
        e20 e20VarB = a30Var.b(str);
        this.b = e20VarB;
        hn3 hn3Var = new hn3(12, false);
        hn3Var.S = this;
        this.c = hn3Var;
        this.h = w56.d(e20VarB);
        new HashMap();
        try {
            Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            ej5.h("Camera2EncoderProfilesProvider");
        }
        this.f = new y00(new jl(5, null));
    }

    @Override // defpackage.v20
    public final int a() {
        return g(0);
    }

    @Override // defpackage.v20
    public final String b() {
        return this.a;
    }

    @Override // defpackage.v20
    public final void c(Executor executor, h00 h00Var) {
        synchronized (this.d) {
            try {
                k00 k00Var = this.e;
                if (k00Var != null) {
                    k00Var.c.execute(new q7(k00Var, executor, h00Var, 7));
                    return;
                }
                if (this.g == null) {
                    this.g = new ArrayList();
                }
                this.g.add(new Pair(h00Var, executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.v20
    public final int e() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.LENS_FACING);
        n26.a("Unable to get the lens facing of the camera.", num != null);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return 0;
        }
        if (iIntValue == 1) {
            return 1;
        }
        if (iIntValue == 2) {
            return 2;
        }
        throw new IllegalArgumentException(t00.o("The given lens facing integer: ", iIntValue, " can not be recognized."));
    }

    @Override // defpackage.v20
    public final String f() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        return num.intValue() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // defpackage.v20
    public final int g(int i) {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        return o56.b(o56.c(i), num.intValue(), 1 == e());
    }

    @Override // defpackage.v20
    public final boolean h() {
        e20 e20Var = this.b;
        Objects.requireNonNull(e20Var);
        return hb6.a(new l7(e20Var, 2));
    }

    @Override // defpackage.v20
    public final rk1 i() {
        return this.h;
    }

    @Override // defpackage.v20
    public final List j(int i) {
        Size[] sizeArrR = this.b.b().r(i);
        return sizeArrR != null ? Arrays.asList(sizeArrR) : Collections.EMPTY_LIST;
    }

    @Override // defpackage.v20
    public final void k(m10 m10Var) {
        synchronized (this.d) {
            try {
                k00 k00Var = this.e;
                if (k00Var != null) {
                    k00Var.c.execute(new g(k00Var, m10Var, 10));
                    return;
                }
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Pair) it.next()).first == m10Var) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(k00 k00Var) {
        synchronized (this.d) {
            try {
                this.e = k00Var;
                ArrayList arrayList = this.g;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        Pair pair = (Pair) obj;
                        k00 k00Var2 = this.e;
                        k00Var2.c.execute(new q7(k00Var2, (Executor) pair.second, (m10) pair.first, 7));
                    }
                    this.g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        int iIntValue = num.intValue();
        if (iIntValue != 0 && iIntValue != 1 && iIntValue != 2 && iIntValue != 3 && iIntValue != 4) {
            new StringBuilder("Unknown value: ").append(iIntValue);
        }
        ej5.f(4, ej5.g("Camera2CameraInfo"));
    }
}

package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dv3 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public dv3() {
        d(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public final void a(float f) {
        float f2 = this.e;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.c;
        float f5 = this.d;
        zu3 zu3Var = new zu3(f4, f5, f4, f5);
        zu3Var.f = this.e;
        zu3Var.g = f3;
        this.h.add(new xu3(zu3Var));
        this.e = f;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((bv3) arrayList.get(i)).a(matrix, path);
        }
    }

    public final void c(float f, float f2) {
        av3 av3Var = new av3();
        av3Var.b = f;
        av3Var.c = f2;
        this.g.add(av3Var);
        yu3 yu3Var = new yu3(av3Var, this.c, this.d);
        float fB = yu3Var.b() + 270.0f;
        float fB2 = yu3Var.b() + 270.0f;
        a(fB);
        this.h.add(yu3Var);
        this.e = fB2;
        this.c = f;
        this.d = f2;
    }

    public final void d(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = (f3 + f4) % 360.0f;
        this.g.clear();
        this.h.clear();
    }
}

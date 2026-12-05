package defpackage;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tw2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public tw2(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int iE = ed0.e(-1, 4.5f, i);
        int iE2 = ed0.e(-1, 3.0f, i);
        if (iE != -1 && iE2 != -1) {
            this.h = ed0.h(-1, iE);
            this.g = ed0.h(-1, iE2);
            this.f = true;
            return;
        }
        int iE3 = ed0.e(-16777216, 4.5f, i);
        int iE4 = ed0.e(-16777216, 3.0f, i);
        if (iE3 == -1 || iE4 == -1) {
            this.h = iE != -1 ? ed0.h(-1, iE) : ed0.h(-16777216, iE3);
            this.g = iE2 != -1 ? ed0.h(-1, iE2) : ed0.h(-16777216, iE4);
            this.f = true;
        } else {
            this.h = ed0.h(-16777216, iE3);
            this.g = ed0.h(-16777216, iE4);
            this.f = true;
        }
    }

    public final float[] b() {
        if (this.i == null) {
            this.i = new float[3];
        }
        ed0.a(this.a, this.b, this.c, this.i);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tw2.class == obj.getClass()) {
            tw2 tw2Var = (tw2) obj;
            if (this.e == tw2Var.e && this.d == tw2Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(tw2.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}

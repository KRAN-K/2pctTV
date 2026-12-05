package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xw3 {
    public static final ts h = new ts(14);
    public static final ts i = new ts(15);
    public final int a;
    public int e;
    public int f;
    public int g;
    public final ww3[] c = new ww3[5];
    public final ArrayList b = new ArrayList();
    public int d = -1;

    public xw3(int i2) {
        this.a = i2;
    }

    public final void a(float f, int i2) {
        ww3 ww3Var;
        int i3 = this.d;
        ArrayList arrayList = this.b;
        if (i3 != 1) {
            Collections.sort(arrayList, h);
            this.d = 1;
        }
        int i4 = this.g;
        ww3[] ww3VarArr = this.c;
        if (i4 > 0) {
            int i5 = i4 - 1;
            this.g = i5;
            ww3Var = ww3VarArr[i5];
        } else {
            ww3Var = new ww3();
        }
        int i6 = this.e;
        this.e = i6 + 1;
        ww3Var.a = i6;
        ww3Var.b = i2;
        ww3Var.c = f;
        arrayList.add(ww3Var);
        this.f += i2;
        while (true) {
            int i7 = this.f;
            int i8 = this.a;
            if (i7 <= i8) {
                return;
            }
            int i9 = i7 - i8;
            ww3 ww3Var2 = (ww3) arrayList.get(0);
            int i10 = ww3Var2.b;
            if (i10 <= i9) {
                this.f -= i10;
                arrayList.remove(0);
                int i11 = this.g;
                if (i11 < 5) {
                    this.g = i11 + 1;
                    ww3VarArr[i11] = ww3Var2;
                }
            } else {
                ww3Var2.b = i10 - i9;
                this.f -= i9;
            }
        }
    }

    public final float b() {
        int i2 = this.d;
        ArrayList arrayList = this.b;
        if (i2 != 0) {
            Collections.sort(arrayList, i);
            this.d = 0;
        }
        float f = 0.5f * this.f;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ww3 ww3Var = (ww3) arrayList.get(i4);
            i3 += ww3Var.b;
            if (i3 >= f) {
                return ww3Var.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((ww3) t00.h(1, arrayList)).c;
    }
}

package defpackage;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hl4 {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public z94 r;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(hl4 hl4Var) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (hl4Var != null) {
            if (!this.c && hl4Var.c) {
                this.b = hl4Var.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = hl4Var.h;
            }
            if (this.i == -1) {
                this.i = hl4Var.i;
            }
            if (this.a == null && (str = hl4Var.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = hl4Var.f;
            }
            if (this.g == -1) {
                this.g = hl4Var.g;
            }
            if (this.n == -1) {
                this.n = hl4Var.n;
            }
            if (this.o == null && (alignment2 = hl4Var.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = hl4Var.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = hl4Var.q;
            }
            if (this.j == -1) {
                this.j = hl4Var.j;
                this.k = hl4Var.k;
            }
            if (this.r == null) {
                this.r = hl4Var.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = hl4Var.s;
            }
            if (!this.e && hl4Var.e) {
                this.d = hl4Var.d;
                this.e = true;
            }
            if (this.m != -1 || (i = hl4Var.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}

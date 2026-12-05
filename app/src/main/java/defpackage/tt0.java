package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class tt0 implements ot0 {
    public final p45 d;
    public int f;
    public int g;
    public p45 a = null;
    public boolean b = false;
    public boolean c = false;
    public int e = 1;
    public int h = 1;
    public ov0 i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public tt0(p45 p45Var) {
        this.d = p45Var;
    }

    @Override // defpackage.ot0
    public final void a(ot0 ot0Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!((tt0) obj).j) {
                return;
            }
        }
        this.c = true;
        p45 p45Var = this.a;
        if (p45Var != null) {
            p45Var.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        int size2 = arrayList.size();
        tt0 tt0Var = null;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            tt0 tt0Var2 = (tt0) obj2;
            if (!(tt0Var2 instanceof ov0)) {
                i++;
                tt0Var = tt0Var2;
            }
        }
        if (tt0Var != null && i == 1 && tt0Var.j) {
            ov0 ov0Var = this.i;
            if (ov0Var != null) {
                if (!ov0Var.j) {
                    return;
                } else {
                    this.f = this.h * ov0Var.g;
                }
            }
            d(tt0Var.g + this.f);
        }
        p45 p45Var2 = this.a;
        if (p45Var2 != null) {
            p45Var2.a(this);
        }
    }

    public final void b(p45 p45Var) {
        this.k.add(p45Var);
        if (this.j) {
            p45Var.a(p45Var);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ot0 ot0Var = (ot0) obj;
            ot0Var.a(ot0Var);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.h0);
        sb.append(":");
        switch (this.e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}

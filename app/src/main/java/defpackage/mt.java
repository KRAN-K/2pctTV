package defpackage;

import androidx.recyclerview.widget.c;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mt {
    public final qk5 a;
    public int b = 0;
    public int c = -1;
    public int d = -1;

    public mt(qk5 qk5Var) {
        this.a = qk5Var;
    }

    public final void a() {
        c cVar = (c) this.a.S;
        int i = this.b;
        if (i == 0) {
            return;
        }
        if (i == 1) {
            cVar.notifyItemRangeInserted(this.c, this.d);
        } else if (i == 2) {
            cVar.notifyItemRangeRemoved(this.c, this.d);
        } else if (i == 3) {
            cVar.notifyItemRangeChanged(this.c, this.d, null);
        }
        this.b = 0;
    }

    public final void b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (this.b == 3 && i <= (i4 = this.d + (i3 = this.c)) && (i5 = i + i2) >= i3) {
            this.c = Math.min(i, i3);
            this.d = Math.max(i4, i5) - this.c;
        } else {
            a();
            this.c = i;
            this.d = i2;
            this.b = 3;
        }
    }

    public final void c(int i, int i2) {
        a();
        ((c) this.a.S).notifyItemMoved(i, i2);
    }
}

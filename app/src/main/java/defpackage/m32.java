package defpackage;

import android.view.View;
import androidx.recyclerview.widget.f;
import androidx.recyclerview.widget.g;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class m32 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int layoutPosition;
        int size = this.k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((g) this.k.get(i2)).itemView;
            dh3 dh3Var = (dh3) view3.getLayoutParams();
            if (view3 != view && !dh3Var.a.isRemoved() && (layoutPosition = (dh3Var.a.getLayoutPosition() - this.d) * this.e) >= 0 && layoutPosition < i) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                } else {
                    i = layoutPosition;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((dh3) view2.getLayoutParams()).a.getLayoutPosition();
        }
    }

    public final View b(f fVar) {
        List list = this.k;
        if (list == null) {
            View viewD = fVar.d(this.d);
            this.d += this.e;
            return viewD;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = ((g) this.k.get(i)).itemView;
            dh3 dh3Var = (dh3) view.getLayoutParams();
            if (!dh3Var.a.isRemoved() && this.d == dh3Var.a.getLayoutPosition()) {
                a(view);
                return view;
            }
        }
        return null;
    }
}

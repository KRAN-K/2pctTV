package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ar0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ArrayList S;
    public final /* synthetic */ gr0 T;

    public /* synthetic */ ar0(gr0 gr0Var, ArrayList arrayList, int i) {
        this.R = i;
        this.T = gr0Var;
        this.S = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ArrayList arrayList = this.S;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    gr0 gr0Var = this.T;
                    if (i >= size) {
                        arrayList.clear();
                        gr0Var.m.remove(arrayList);
                    } else {
                        Object obj = arrayList.get(i);
                        i++;
                        fr0 fr0Var = (fr0) obj;
                        g gVar = fr0Var.a;
                        int i2 = fr0Var.b;
                        int i3 = fr0Var.c;
                        int i4 = fr0Var.d;
                        int i5 = fr0Var.e;
                        gr0Var.getClass();
                        View view = gVar.itemView;
                        int i6 = i4 - i2;
                        int i7 = i5 - i3;
                        if (i6 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i7 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        gr0Var.p.add(gVar);
                        viewPropertyAnimatorAnimate.setDuration(gr0Var.e).setListener(new cr0(gr0Var, gVar, i6, view, i7, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = this.S;
                int size2 = arrayList2.size();
                int i8 = 0;
                while (true) {
                    gr0 gr0Var2 = this.T;
                    if (i8 >= size2) {
                        arrayList2.clear();
                        gr0Var2.l.remove(arrayList2);
                    } else {
                        Object obj2 = arrayList2.get(i8);
                        i8++;
                        g gVar2 = (g) obj2;
                        gr0Var2.getClass();
                        View view2 = gVar2.itemView;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                        gr0Var2.o.add(gVar2);
                        viewPropertyAnimatorAnimate2.alpha(1.0f).setDuration(gr0Var2.c).setListener(new br0(gr0Var2, gVar2, view2, viewPropertyAnimatorAnimate2)).start();
                    }
                    break;
                }
                break;
        }
    }
}

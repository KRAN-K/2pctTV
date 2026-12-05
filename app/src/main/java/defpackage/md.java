package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class md extends qc6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ md(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.qc6, defpackage.h15
    public void b() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((kd) obj).S.m0.setVisibility(0);
                break;
            case 1:
                xd xdVar = (xd) obj;
                xdVar.m0.setVisibility(0);
                if (xdVar.m0.getParent() instanceof View) {
                    View view = (View) xdVar.m0.getParent();
                    WeakHashMap weakHashMap = zz4.a;
                    lz4.c(view);
                }
                break;
        }
    }

    @Override // defpackage.h15
    public final void c() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                xd xdVar = ((kd) obj).S;
                xdVar.m0.setAlpha(1.0f);
                xdVar.p0.d(null);
                xdVar.p0 = null;
                break;
            case 1:
                xd xdVar2 = (xd) obj;
                xdVar2.m0.setAlpha(1.0f);
                xdVar2.p0.d(null);
                xdVar2.p0 = null;
                break;
            default:
                xd xdVar3 = (xd) ((v06) obj).T;
                xdVar3.m0.setVisibility(8);
                PopupWindow popupWindow = xdVar3.n0;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (xdVar3.m0.getParent() instanceof View) {
                    View view = (View) xdVar3.m0.getParent();
                    WeakHashMap weakHashMap = zz4.a;
                    lz4.c(view);
                }
                xdVar3.m0.e();
                xdVar3.p0.d(null);
                xdVar3.p0 = null;
                ViewGroup viewGroup = xdVar3.s0;
                WeakHashMap weakHashMap2 = zz4.a;
                lz4.c(viewGroup);
                break;
        }
    }
}

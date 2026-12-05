package defpackage;

import android.view.View;
import android.widget.ProgressBar;
import androidx.leanback.widget.HorizontalGridView;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.tv.TvPluginsActivity;
import org.clipbox.player.ui.CategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oj implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;

    public /* synthetic */ oj(Object obj, int i, int i2) {
        this.R = i2;
        this.T = obj;
        this.S = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ui uiVar;
        View view;
        View viewFindViewById;
        View view2;
        View viewFindViewById2;
        switch (this.R) {
            case 0:
                pj pjVar = (pj) this.T;
                int i = this.S;
                qj qjVar = pjVar.b;
                if (i == -3 || i == -2) {
                    if (i != -2 && ((uiVar = qjVar.d) == null || uiVar.a != 1)) {
                        qjVar.c(4);
                        return;
                    }
                    d71 d71Var = qjVar.c;
                    if (d71Var != null) {
                        g71 g71Var = d71Var.R;
                        g71Var.C1(0, 1, g71Var.s());
                    }
                    qjVar.c(3);
                    return;
                }
                if (i == -1) {
                    d71 d71Var2 = qjVar.c;
                    if (d71Var2 != null) {
                        g71 g71Var2 = d71Var2.R;
                        g71Var2.C1(-1, 2, g71Var2.s());
                    }
                    qjVar.a();
                    qjVar.c(1);
                    return;
                }
                if (i != 1) {
                    cd2.w(i, "Unknown focus change type: ");
                    return;
                }
                qjVar.c(2);
                d71 d71Var3 = qjVar.c;
                if (d71Var3 != null) {
                    g71 g71Var3 = d71Var3.R;
                    g71Var3.C1(1, 1, g71Var3.s());
                    return;
                }
                return;
            case 1:
                ((m10) this.T).a(this.S);
                return;
            case 2:
                LinkedHashSet<e74> linkedHashSet = (LinkedHashSet) this.T;
                int i2 = this.S;
                for (e74 e74Var : linkedHashSet) {
                    if (i2 == 5) {
                        synchronized (e74Var.p) {
                            try {
                                if (e74Var.m() && e74Var.q != null) {
                                    e74Var.l("Close DeferrableSurfaces for CameraDevice error.");
                                    ArrayList arrayList = e74Var.q;
                                    int size = arrayList.size();
                                    int i3 = 0;
                                    while (i3 < size) {
                                        Object obj = arrayList.get(i3);
                                        i3++;
                                        ((zs0) obj).a();
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        e74Var.getClass();
                    }
                }
                return;
            case 3:
                CategoryActivity categoryActivity = (CategoryActivity) this.T;
                int i4 = this.S;
                ArrayList arrayList2 = CategoryActivity.Z0;
                categoryActivity.K(i4 + 1);
                return;
            case 4:
                l65 l65Var = (l65) this.T;
                int i5 = this.S;
                xv1.f(l65Var, "$binding");
                ((MaterialButton) l65Var.T).setText(i5 + "%");
                return;
            case 5:
                ((h56) this.T).f(this.S);
                return;
            case 6:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.T;
                int i6 = this.S;
                View view3 = (View) sideSheetBehavior.g0.get();
                if (view3 != null) {
                    sideSheetBehavior.z(view3, i6, false);
                    return;
                }
                return;
            case 7:
                RecyclerView recyclerView = (RecyclerView) this.T;
                int i7 = this.S;
                xv1.f(recyclerView, "$rv");
                xn4.u(i7, recyclerView, 0);
                return;
            case 8:
                HorizontalGridView horizontalGridView = (HorizontalGridView) this.T;
                int i8 = this.S;
                int i9 = TvHomeActivity.V0;
                xv1.f(horizontalGridView, "$list");
                g gVarI = horizontalGridView.I(i8);
                if (gVarI == null || (view = gVarI.itemView) == null || (viewFindViewById = view.findViewById(R.id.tvCell)) == null) {
                    return;
                }
                viewFindViewById.requestFocus();
                return;
            case 9:
                TvPluginsActivity tvPluginsActivity = (TvPluginsActivity) this.T;
                int i10 = this.S;
                int i11 = TvPluginsActivity.v0;
                xv1.f(tvPluginsActivity, "this$0");
                VerticalGridView verticalGridView = tvPluginsActivity.q0;
                if (verticalGridView == null) {
                    xv1.q("list");
                    throw null;
                }
                g gVarI2 = verticalGridView.I(i10);
                if (gVarI2 == null || (view2 = gVarI2.itemView) == null || (viewFindViewById2 = view2.findViewById(R.id.tvCell)) == null) {
                    return;
                }
                viewFindViewById2.requestFocus();
                return;
            default:
                ProgressBar progressBar = (ProgressBar) this.T;
                int i12 = this.S;
                xv1.f(progressBar, "$bar");
                progressBar.setProgress(i12);
                return;
        }
    }
}

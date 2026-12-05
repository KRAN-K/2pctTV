package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.leanback.widget.GridLayoutManager;
import androidx.recyclerview.widget.g;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ur implements ih3 {
    public final /* synthetic */ as a;

    public ur(as asVar) {
        this.a = asVar;
    }

    public final void a(g gVar) {
        int i;
        GridLayoutManager gridLayoutManager = this.a.D1;
        gridLayoutManager.getClass();
        int absoluteAdapterPosition = gVar.getAbsoluteAdapterPosition();
        if (absoluteAdapterPosition != -1) {
            lt2 lt2Var = gridLayoutManager.c0;
            View view = gVar.itemView;
            int i2 = lt2Var.S;
            if (i2 != 1) {
                if ((i2 == 2 || i2 == 3) && ((ei) lt2Var.U) != null) {
                    String string = Integer.toString(absoluteAdapterPosition);
                    SparseArray<Parcelable> sparseArray = new SparseArray<>();
                    view.saveHierarchyState(sparseArray);
                    ((ei) lt2Var.U).e(string, sparseArray);
                    return;
                }
                return;
            }
            ei eiVar = (ei) lt2Var.U;
            if (eiVar != null) {
                synchronized (eiVar) {
                    i = eiVar.S;
                }
                if (i != 0) {
                    ((ei) lt2Var.U).f(Integer.toString(absoluteAdapterPosition));
                }
            }
        }
    }
}

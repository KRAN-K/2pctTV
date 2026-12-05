package defpackage;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.clipbox.player.R;
import org.clipbox.player.ui.HistoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fl1 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ HistoryActivity S;

    public /* synthetic */ fl1(HistoryActivity historyActivity, int i) {
        this.R = i;
        this.S = historyActivity;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    @Override // java.lang.Runnable
    public final void run() {
        View view;
        Object obj = null;
        switch (this.R) {
            case 0:
                HistoryActivity historyActivity = this.S;
                int i = HistoryActivity.C0;
                if (historyActivity.isFinishing() || historyActivity.isDestroyed()) {
                    return;
                }
                RecyclerView recyclerView = historyActivity.q0;
                if (recyclerView == null) {
                    xv1.q("rv");
                    throw null;
                }
                int i2 = 0;
                mv1 mv1VarH = q46.h(0, recyclerView.getChildCount());
                ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                Iterator it = mv1VarH.iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it;
                    if (!lv1Var.T) {
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            View view2 = (View) obj2;
                            if (view2.isShown() && view2.isFocusable()) {
                                obj = obj2;
                                view = (View) obj;
                                if (view != null || !view.requestFocus()) {
                                    boolean z = xn4.a;
                                    xn4.l(historyActivity.findViewById(R.id.toolbar));
                                }
                                EditText editText = (EditText) historyActivity.findViewById(R.id.historySearch);
                                editText.setFocusable(true);
                                editText.setFocusableInTouchMode(true);
                                return;
                            }
                        }
                        view = (View) obj;
                        if (view != null) {
                            boolean z2 = xn4.a;
                            xn4.l(historyActivity.findViewById(R.id.toolbar));
                        } else {
                            boolean z3 = xn4.a;
                            xn4.l(historyActivity.findViewById(R.id.toolbar));
                        }
                        EditText editText2 = (EditText) historyActivity.findViewById(R.id.historySearch);
                        editText2.setFocusable(true);
                        editText2.setFocusableInTouchMode(true);
                        return;
                    }
                    int iNextInt = lv1Var.nextInt();
                    RecyclerView recyclerView2 = historyActivity.q0;
                    if (recyclerView2 == null) {
                        xv1.q("rv");
                        throw null;
                    }
                    arrayList.add(recyclerView2.getChildAt(iNextInt));
                }
                break;
            case 1:
                HistoryActivity historyActivity2 = this.S;
                int i3 = HistoryActivity.C0;
                xv1.f(historyActivity2, "this$0");
                historyActivity2.z();
                return;
            case 2:
                HistoryActivity historyActivity3 = this.S;
                int i4 = HistoryActivity.C0;
                xv1.f(historyActivity3, "this$0");
                ImageView imageView = historyActivity3.s0;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    return;
                } else {
                    xv1.q("scrollIndicator");
                    throw null;
                }
            default:
                HistoryActivity historyActivity4 = this.S;
                xv1.f(historyActivity4, "this$0");
                int i5 = HistoryActivity.C0;
                historyActivity4.x();
                return;
        }
    }
}

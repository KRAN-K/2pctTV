package defpackage;

import android.text.Layout;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x5 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ x5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.V = obj4;
        this.W = obj5;
        this.X = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                TextView textView = (TextView) this.S;
                TextView textView2 = (TextView) this.T;
                NestedScrollView nestedScrollView = (NestedScrollView) this.U;
                View view = (View) this.V;
                zc zcVar = (zc) this.W;
                ImageView imageView = (ImageView) this.X;
                Layout layout = textView.getLayout();
                if ((layout != null ? layout.getEllipsisCount(layout.getLineCount() - 1) : 0) > 0) {
                    textView2.setVisibility(0);
                    textView2.setOnClickListener(new y5(view, textView, zcVar, nestedScrollView, textView2, imageView));
                    nestedScrollView.setVerticalScrollBarEnabled(false);
                }
                break;
            default:
                ((qc0) this.S).d((x20) this.T, (x20) this.U, (k54) this.V, (k54) this.W, (Map.Entry) this.X);
                break;
        }
    }
}

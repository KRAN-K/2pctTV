package defpackage;

import android.view.MotionEvent;
import android.webkit.WebView;
import org.clipbox.player.ui.AdPageActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g6 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ long S;
    public final /* synthetic */ float T;
    public final /* synthetic */ float U;
    public final /* synthetic */ Object V;

    public /* synthetic */ g6(long j, float f, float f2, Object obj, int i) {
        this.R = i;
        this.S = j;
        this.T = f;
        this.U = f2;
        this.V = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        Object obj = this.V;
        switch (i) {
            case 0:
                long j = this.S;
                MotionEvent motionEventObtain = MotionEvent.obtain(j, j + ((long) 60), 1, this.T, this.U, 0);
                motionEventObtain.setSource(4098);
                ((q6) obj).e.dispatchTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                return;
            default:
                int i2 = AdPageActivity.D0;
                long j2 = this.S;
                MotionEvent motionEventObtain2 = MotionEvent.obtain(j2, j2 + ((long) 60), 1, this.T, this.U, 0);
                motionEventObtain2.setSource(4098);
                WebView webView = ((AdPageActivity) obj).q0;
                if (webView == null) {
                    xv1.q("web");
                    throw null;
                }
                webView.dispatchTouchEvent(motionEventObtain2);
                motionEventObtain2.recycle();
                return;
        }
    }
}

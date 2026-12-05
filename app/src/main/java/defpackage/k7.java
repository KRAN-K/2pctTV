package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.net.Uri;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.leanback.widget.VerticalGridView;
import java.io.Serializable;
import java.util.concurrent.CopyOnWriteArraySet;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.SearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k7 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ k7(int i, KeyEvent.Callback callback, KeyEvent.Callback callback2, int i2) {
        this.R = i2;
        this.S = i;
        this.T = callback;
        this.U = callback2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        Object objA2;
        int i = this.R;
        int i2 = this.S;
        Object obj = this.U;
        Object obj2 = this.T;
        switch (i) {
            case 0:
                v7 v7Var = (v7) obj2;
                String str = (String) obj;
                if (!v7Var.H && !v7Var.v && i2 == v7Var.x) {
                    try {
                        objA = Uri.parse(str);
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    Uri uri = (Uri) (objA instanceof dm3 ? null : objA);
                    if (uri != null) {
                        if (xv1.a(uri.getScheme(), "https") || xv1.a(uri.getScheme(), "http")) {
                            v7Var.i(uri);
                        }
                    }
                    break;
                }
                break;
            case 1:
                ((m10) obj2).c(i2, (rv5) obj);
                break;
            case 2:
                ((m10) obj2).b(i2, (s10) obj);
                break;
            case 3:
                ((CameraCaptureSession.CaptureCallback) ((i00) obj2).b).onCaptureSequenceAborted((CameraCaptureSession) obj, i2);
                break;
            case 4:
                ((CameraDevice.StateCallback) ((q00) obj2).b).onError((CameraDevice) obj, i2);
                break;
            case 5:
                ve0 ve0Var = (ve0) obj2;
                Serializable serializable = (Serializable) ((m35) obj).S;
                String str2 = (String) ve0Var.a.get(Integer.valueOf(i2));
                if (str2 != null) {
                    o5 o5Var = (o5) ve0Var.e.get(str2);
                    if ((o5Var != null ? o5Var.a : null) == null) {
                        ve0Var.g.remove(str2);
                        ve0Var.f.put(str2, serializable);
                    } else {
                        i5 i5Var = o5Var.a;
                        if (ve0Var.d.remove(str2)) {
                            i5Var.l(serializable);
                        }
                    }
                    break;
                }
                break;
            case 6:
                ve0 ve0Var2 = (ve0) obj2;
                IntentSender.SendIntentException sendIntentException = (IntentSender.SendIntentException) obj;
                xv1.f(ve0Var2, "this$0");
                xv1.f(sendIntentException, "$e");
                ve0Var2.a(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                break;
            case 7:
                View view = (View) obj2;
                NestedScrollView nestedScrollView = (NestedScrollView) obj;
                int i3 = DetailActivity.P0;
                Rect rect = new Rect();
                view.getDrawingRect(rect);
                nestedScrollView.offsetDescendantRectToMyCoords(view, rect);
                int scrollY = rect.top - nestedScrollView.getScrollY();
                int scrollY2 = rect.bottom - nestedScrollView.getScrollY();
                int height = nestedScrollView.getHeight() - i2;
                if (scrollY2 > height) {
                    nestedScrollView.u(0, scrollY2 - height, false);
                } else if (scrollY < i2) {
                    nestedScrollView.u(0, scrollY - i2, false);
                }
                break;
            case 8:
                ((mb3) ((pr0) obj2).c).f(i2, obj);
                break;
            case 9:
                qy0 qy0Var = (qy0) obj2;
                ry0 ry0Var = (ry0) obj;
                ry0Var.getClass();
                ry0Var.e(qy0Var.a, qy0Var.b, i2);
                break;
            case 10:
                b52 b52Var = (b52) obj;
                for (d52 d52Var : (CopyOnWriteArraySet) obj2) {
                    if (!d52Var.d) {
                        if (i2 != -1) {
                            d52Var.b.b(i2);
                        }
                        d52Var.c = true;
                        b52Var.invoke(d52Var.a);
                    }
                }
                break;
            case 11:
                Pair pair = (Pair) obj;
                ((ap0) ((oj2) ((rt0) obj2).T).i).e(((Integer) pair.first).intValue(), (aj2) pair.second, i2);
                break;
            case 12:
                PlayerActivity playerActivity = (PlayerActivity) obj2;
                VerticalGridView verticalGridView = (VerticalGridView) obj;
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                xv1.f(verticalGridView, "$g");
                if (!playerActivity.isFinishing() && !playerActivity.isDestroyed()) {
                    verticalGridView.setSelectedPosition(i2);
                    verticalGridView.requestFocus();
                    break;
                }
                break;
            case 13:
                PlayerActivity playerActivity2 = (PlayerActivity) obj2;
                StreamSource streamSource = (StreamSource) obj;
                mi3 mi3Var2 = PlayerActivity.b9;
                try {
                    objA2 = playerActivity2.a1(streamSource);
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                StreamSource streamSource2 = (StreamSource) (objA2 instanceof dm3 ? null : objA2);
                if (streamSource2 != null) {
                    playerActivity2.a9.add(streamSource2.getUrl());
                }
                playerActivity2.runOnUiThread(new tz2(this.S, playerActivity2, streamSource2, streamSource, 0));
                break;
            case 14:
                View view2 = (View) obj2;
                SearchActivity searchActivity = (SearchActivity) obj;
                int i4 = SearchActivity.S0;
                xv1.f(view2, "$group");
                xv1.f(searchActivity, "this$0");
                SearchActivity.y(i2, view2, searchActivity);
                break;
            default:
                TvDetailActivity tvDetailActivity = (TvDetailActivity) obj2;
                View view3 = (View) obj;
                int i5 = TvDetailActivity.Y0;
                xv1.f(tvDetailActivity, "this$0");
                xv1.f(view3, "$h");
                TvDetailActivity.T(tvDetailActivity, view3, i2 - 1);
                break;
        }
    }

    public /* synthetic */ k7(Object obj, int i, Object obj2, int i2) {
        this.R = i2;
        this.T = obj;
        this.S = i;
        this.U = obj2;
    }

    public /* synthetic */ k7(Object obj, Object obj2, int i, int i2) {
        this.R = i2;
        this.T = obj;
        this.U = obj2;
        this.S = i;
    }
}

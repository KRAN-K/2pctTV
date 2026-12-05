package defpackage;

import android.os.SystemClock;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f03 implements Runnable {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Serializable Z;
    public final /* synthetic */ Serializable a0;

    public /* synthetic */ f03(th3 th3Var, PlayerActivity playerActivity, AtomicInteger atomicInteger, AtomicReference atomicReference, int i, String str, StreamSource streamSource, String str2, String str3) {
        this.U = th3Var;
        this.S = playerActivity;
        this.V = atomicInteger;
        this.W = atomicReference;
        this.T = i;
        this.X = str;
        this.Y = streamSource;
        this.Z = str2;
        this.a0 = str3;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        final PlayerActivity playerActivity;
        int i = this.R;
        Serializable serializable = this.a0;
        Serializable serializable2 = this.Z;
        Object obj = this.Y;
        Object obj2 = this.X;
        Object obj3 = this.W;
        Object obj4 = this.V;
        Object obj5 = this.U;
        switch (i) {
            case 0:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) obj5;
                RecyclerView recyclerView = (RecyclerView) obj4;
                View view = (View) obj3;
                View view2 = (View) obj2;
                wh3 wh3Var = (wh3) obj;
                wh3 wh3Var2 = (wh3) serializable2;
                wh3 wh3Var3 = (wh3) serializable;
                mi3 mi3Var = PlayerActivity.b9;
                PlayerActivity playerActivity2 = this.S;
                xv1.f(playerActivity2, "this$0");
                xv1.f(linearLayoutManager, "$lm");
                xv1.f(wh3Var, "$thumbHeightForCount");
                xv1.f(wh3Var2, "$thumbHeightForTrack");
                xv1.f(wh3Var3, "$thumbHeightPx");
                if (!playerActivity2.isFinishing() && !playerActivity2.isDestroyed()) {
                    int height = recyclerView.getHeight() / 3;
                    if (height < 0) {
                        height = 0;
                    }
                    linearLayoutManager.s1(this.T, height);
                    PlayerActivity.U4(view, recyclerView, view2, playerActivity2, wh3Var, wh3Var2, wh3Var3);
                    break;
                }
                break;
            default:
                final th3 th3Var = (th3) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                final AtomicReference atomicReference = (AtomicReference) obj3;
                final String str = (String) obj2;
                final StreamSource streamSource = (StreamSource) obj;
                final String str2 = (String) serializable2;
                final String str3 = (String) serializable;
                mi3 mi3Var2 = PlayerActivity.b9;
                xv1.f(str, "$embedUrl");
                xv1.f(str2, "$originUrl");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                while (true) {
                    boolean z = th3Var.R;
                    playerActivity = this.S;
                    if (!z) {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (jElapsedRealtime2 < playerActivity.D4 && (jElapsedRealtime2 < playerActivity.C4 || atomicInteger.get() != 0)) {
                            Thread.sleep(50L);
                        }
                    }
                }
                final int i2 = this.T;
                playerActivity.runOnUiThread(new Runnable() { // from class: t03
                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicReference atomicReference2 = atomicReference;
                        th3 th3Var2 = th3Var;
                        int i3 = i2;
                        PlayerActivity playerActivity3 = playerActivity;
                        String str4 = str;
                        StreamSource streamSource2 = streamSource;
                        String str5 = str2;
                        String str6 = str3;
                        mi3 mi3Var3 = PlayerActivity.b9;
                        xv1.f(atomicReference2, "$held");
                        xv1.f(th3Var2, "$delivered");
                        xv1.f(playerActivity3, "this$0");
                        xv1.f(str4, "$embedUrl");
                        xv1.f(streamSource2, "$sentinel");
                        xv1.f(str5, "$originUrl");
                        xv1.f(str6, "$ua");
                        vk4 vk4Var = (vk4) atomicReference2.get();
                        if (vk4Var == null || th3Var2.R || i3 != playerActivity3.o4) {
                            return;
                        }
                        PlayerActivity.o4(th3Var2, i3, playerActivity3, str4, streamSource2, str5, str6, (String) vk4Var.S, ((Boolean) vk4Var.T).booleanValue());
                    }
                });
                break;
        }
    }

    public /* synthetic */ f03(PlayerActivity playerActivity, LinearLayoutManager linearLayoutManager, int i, RecyclerView recyclerView, View view, View view2, wh3 wh3Var, wh3 wh3Var2, wh3 wh3Var3) {
        this.S = playerActivity;
        this.U = linearLayoutManager;
        this.T = i;
        this.V = recyclerView;
        this.W = view;
        this.X = view2;
        this.Y = wh3Var;
        this.Z = wh3Var2;
        this.a0 = wh3Var3;
    }
}

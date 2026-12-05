package defpackage;

import android.os.SystemClock;
import android.webkit.WebResourceRequest;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y43 extends u02 implements df1 {
    public final /* synthetic */ th3 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ String U;
    public final /* synthetic */ Set V;
    public final /* synthetic */ String W;
    public final /* synthetic */ StreamSource X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ AtomicReference a0;
    public final /* synthetic */ AtomicBoolean b0;
    public final /* synthetic */ AtomicInteger c0;
    public final /* synthetic */ Set d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y43(th3 th3Var, int i, PlayerActivity playerActivity, String str, Set set, String str2, StreamSource streamSource, String str3, String str4, AtomicReference atomicReference, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, Set set2) {
        super(1);
        this.R = th3Var;
        this.S = i;
        this.T = playerActivity;
        this.U = str;
        this.V = set;
        this.W = str2;
        this.X = streamSource;
        this.Y = str3;
        this.Z = str4;
        this.a0 = atomicReference;
        this.b0 = atomicBoolean;
        this.c0 = atomicInteger;
        this.d0 = set2;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        WebResourceRequest webResourceRequest = (WebResourceRequest) obj;
        xv1.f(webResourceRequest, "request");
        if (!this.R.R && this.S == this.T.o4) {
            String string = webResourceRequest.getUrl().toString();
            xv1.e(string, "toString(...)");
            this.T.t4 = SystemClock.elapsedRealtime();
            if (this.T.H2(string, this.U)) {
                th3 th3Var = this.R;
                Set set = this.V;
                int i = this.S;
                PlayerActivity playerActivity = this.T;
                String str = this.W;
                StreamSource streamSource = this.X;
                PlayerActivity.q4(i, th3Var, str, this.Y, this.Z, string, null, set, this.b0, this.c0, this.a0, streamSource, playerActivity, (8192 & 4096) == 0);
            } else {
                PlayerActivity.Z(this.R, this.d0, this.T, this.S, this.c0, this.Y, this.Z, this.V, this.W, this.X, this.a0, this.b0, webResourceRequest);
            }
        }
        return pu4.a;
    }
}

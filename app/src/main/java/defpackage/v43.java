package defpackage;

import android.webkit.JavascriptInterface;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v43 {
    public final /* synthetic */ th3 a;
    public final /* synthetic */ Set b;
    public final /* synthetic */ int c;
    public final /* synthetic */ PlayerActivity d;
    public final /* synthetic */ String e;
    public final /* synthetic */ StreamSource f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ AtomicReference i;
    public final /* synthetic */ AtomicBoolean j;
    public final /* synthetic */ AtomicInteger k;

    public v43(int i, th3 th3Var, String str, String str2, String str3, Set set, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, AtomicReference atomicReference, StreamSource streamSource, PlayerActivity playerActivity) {
        this.a = th3Var;
        this.b = set;
        this.c = i;
        this.d = playerActivity;
        this.e = str;
        this.f = streamSource;
        this.g = str2;
        this.h = str3;
        this.i = atomicReference;
        this.j = atomicBoolean;
        this.k = atomicInteger;
    }

    @JavascriptInterface
    public final void report(String str) {
        xv1.f(str, "url");
        AtomicInteger atomicInteger = this.k;
        th3 th3Var = this.a;
        Set set = this.b;
        int i = this.c;
        PlayerActivity playerActivity = this.d;
        String str2 = this.e;
        StreamSource streamSource = this.f;
        PlayerActivity.q4(i, th3Var, str2, this.g, this.h, str, null, set, this.j, atomicInteger, this.i, streamSource, playerActivity, (8192 & 4096) == 0);
    }
}

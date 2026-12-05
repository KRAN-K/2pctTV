package defpackage;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ae3 {
    public static final f74 a = di5.e(l3.q0);
    public static final gl0 b;
    public static final List c;
    public static final List d;

    static {
        Collections.synchronizedSet(new LinkedHashSet());
        b = new gl0(24);
        c = jc0.v(new qw2("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,*/*;q=0.8"), new qw2("Accept-Language", "en-US,en;q=0.9"), new qw2("Sec-Ch-Ua", "\"Chromium\";v=\"126\", \"Not;A=Brand\";v=\"24\""), new qw2("Sec-Ch-Ua-Mobile", "?1"), new qw2("Sec-Ch-Ua-Platform", "\"Android\""), new qw2("Sec-Fetch-Dest", "document"), new qw2("Sec-Fetch-Mode", "navigate"), new qw2("Sec-Fetch-Site", "none"), new qw2("Sec-Fetch-User", "?1"), new qw2("Upgrade-Insecure-Requests", "1"));
        d = jc0.v("bot shield", "just a moment", "checking your browser", "attention required", "ddos-guard", "enable javascript", "please wait while we verify");
    }

    public static tt2 a() {
        ConcurrentHashMap concurrentHashMap = v04.a;
        tt2 tt2VarA = v04.c().a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        gl0 gl0Var = b;
        xv1.f(gl0Var, "cookieJar");
        tt2VarA.j = gl0Var;
        tt2VarA.c.add(new mg0(3));
        return tt2VarA;
    }
}

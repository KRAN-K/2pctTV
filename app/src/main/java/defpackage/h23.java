package defpackage;

import android.content.IntentFilter;
import android.os.Build;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.R;
import org.clipbox.player.cast.CastKeepAliveService;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h23 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public int S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ long U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ KeyEvent.Callback a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h23(PlayerActivity playerActivity, vw0 vw0Var, String str, String str2, long j, StreamSource streamSource, k9 k9Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = playerActivity;
        this.W = vw0Var;
        this.X = str;
        this.Y = str2;
        this.U = j;
        this.Z = streamSource;
        this.a0 = k9Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                h23 h23Var = new h23(this.T, (vw0) this.W, (String) this.X, (String) this.Y, this.U, (StreamSource) this.Z, (k9) this.a0, qj0Var);
                h23Var.V = obj;
                return h23Var;
            default:
                return new h23(this.T, (l45) this.V, (List) this.W, this.U, (b34) this.X, (f72) this.Y, (bf1) this.Z, (TextView) this.a0, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((h23) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:141:0x0302  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objG;
        String str;
        String provider;
        int i = 4;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    sk0 sk0Var = (sk0) this.V;
                    ConcurrentHashMap concurrentHashMap = u50.a;
                    PlayerActivity playerActivity = this.T;
                    vw0 vw0Var = (vw0) this.W;
                    String str2 = (String) this.X;
                    String strX4 = playerActivity.S1;
                    StreamSource streamSource = (StreamSource) this.Z;
                    if (c24.J(strX4)) {
                        strX4 = playerActivity.x4(streamSource.getProvider());
                    }
                    String str3 = (String) this.Y;
                    long j = this.U;
                    this.V = sk0Var;
                    this.S = 1;
                    objG = l46.g(jw0.b, new m50(vw0Var, playerActivity, str2, strX4, str3, j, null), this);
                    if (objG == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objG = obj;
                }
                boolean zBooleanValue = ((Boolean) objG).booleanValue();
                try {
                    ((k9) this.a0).dismiss();
                    break;
                } catch (Throwable th) {
                    o56.a(th);
                }
                if (zBooleanValue) {
                    PlayerActivity playerActivity2 = this.T;
                    if (!playerActivity2.y7) {
                        playerActivity2.y7 = true;
                        String string = playerActivity2.getString(R.string.cast_started_fmt, ((vw0) this.W).a);
                        xv1.e(string, "getString(...)");
                        df6.p(playerActivity2, string, false);
                    }
                    g71 g71Var = this.T.t0;
                    if (g71Var != null) {
                        g71Var.pause();
                    }
                    PlayerActivity playerActivity3 = this.T;
                    playerActivity3.L2 = (String) this.X;
                    vw0 vw0Var2 = (vw0) this.W;
                    playerActivity3.g2 = vw0Var2;
                    playerActivity3.m2 = true;
                    tz3 tz3Var = playerActivity3.f2;
                    if (tz3Var != null) {
                        tz3Var.d(null);
                    }
                    playerActivity3.f2 = null;
                    if (playerActivity3.v7 == Integer.MIN_VALUE) {
                        playerActivity3.v7 = playerActivity3.getRequestedOrientation();
                    }
                    playerActivity3.setRequestedOrientation(1);
                    c5 c5Var = playerActivity3.q0;
                    if (c5Var == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var.i.animate().cancel();
                    c5 c5Var2 = playerActivity3.q0;
                    if (c5Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var2.i.setAlpha(1.0f);
                    c5 c5Var3 = playerActivity3.q0;
                    if (c5Var3 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var3.i.setTranslationZ(200.0f);
                    c5 c5Var4 = playerActivity3.q0;
                    if (c5Var4 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var4.i.setVisibility(0);
                    c5 c5Var5 = playerActivity3.q0;
                    if (c5Var5 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var5.i.bringToFront();
                    try {
                        boolean z = CastKeepAliveService.T;
                        mv5.h(playerActivity3);
                        break;
                    } catch (Throwable unused) {
                    }
                    g71 g71Var2 = playerActivity3.t0;
                    if (g71Var2 != null) {
                        g71Var2.Z(false);
                    }
                    c5 c5Var6 = playerActivity3.q0;
                    if (c5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    int i3 = 8;
                    c5Var6.C.setVisibility(8);
                    playerActivity3.X1 = false;
                    c5 c5Var7 = playerActivity3.q0;
                    if (c5Var7 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    TextView textView = c5Var7.w;
                    String strX5 = playerActivity3.S1;
                    String str4 = "";
                    if (c24.J(strX5)) {
                        StreamSource streamSource2 = playerActivity3.D0;
                        if (streamSource2 == null || (provider = streamSource2.getProvider()) == null) {
                            provider = "";
                        }
                        strX5 = playerActivity3.x4(provider);
                    }
                    textView.setText(strX5);
                    c5 c5Var8 = playerActivity3.q0;
                    if (c5Var8 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var8.l.setText(vw0Var2.a);
                    c5 c5Var9 = playerActivity3.q0;
                    if (c5Var9 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var9.u.setText(playerActivity3.getString(R.string.cast_status_casting));
                    playerActivity3.h2 = true;
                    c5 c5Var10 = playerActivity3.q0;
                    if (c5Var10 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var10.o.setImageResource(R.drawable.ic_pause);
                    c5 c5Var11 = playerActivity3.q0;
                    if (c5Var11 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var11.t.setVisibility(0);
                    c5 c5Var12 = playerActivity3.q0;
                    if (c5Var12 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var12.t.setOnClickListener(new a03(i, playerActivity3));
                    c5 c5Var13 = playerActivity3.q0;
                    if (c5Var13 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var13.v.setVisibility(0);
                    c5 c5Var14 = playerActivity3.q0;
                    if (c5Var14 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var14.v.setOnClickListener(new a03(5, playerActivity3));
                    c5 c5Var15 = playerActivity3.q0;
                    if (c5Var15 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var15.p.setVisibility(0);
                    c5 c5Var16 = playerActivity3.q0;
                    if (c5Var16 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var16.p.setOnClickListener(new a03(6, playerActivity3));
                    playerActivity3.S5();
                    c5 c5Var17 = playerActivity3.q0;
                    if (c5Var17 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var17.m.setOnClickListener(new a03(7, playerActivity3));
                    c5 c5Var18 = playerActivity3.q0;
                    if (c5Var18 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var18.o.setOnClickListener(new a03(i3, playerActivity3));
                    c5 c5Var19 = playerActivity3.q0;
                    if (c5Var19 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var19.q.setOnClickListener(new a03(9, playerActivity3));
                    c5 c5Var20 = playerActivity3.q0;
                    if (c5Var20 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var20.s.setOnClickListener(new a03(10, playerActivity3));
                    if (playerActivity3.w7 == null) {
                        boolean z2 = CastKeepAliveService.T;
                        t33 t33Var = new t33(0, playerActivity3);
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("org.clipbox.player.cast.PLAYPAUSE");
                        intentFilter.addAction("org.clipbox.player.cast.STOP");
                        intentFilter.addAction("org.clipbox.player.cast.OPEN");
                        try {
                            yf3.f(playerActivity3, t33Var, intentFilter, null, 4);
                        } catch (RuntimeException e) {
                            e.getMessage();
                            try {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    playerActivity3.registerReceiver(t33Var, intentFilter, 4);
                                } else {
                                    playerActivity3.registerReceiver(t33Var, intentFilter);
                                }
                            } catch (RuntimeException e2) {
                                e2.getMessage();
                            }
                        }
                        playerActivity3.w7 = t33Var;
                    }
                    boolean z3 = CastKeepAliveService.T;
                    CastKeepAliveService.T = true;
                    String string2 = playerActivity3.S1;
                    if (c24.J(string2)) {
                        string2 = playerActivity3.getString(R.string.cast_keepalive_title);
                        xv1.e(string2, "getString(...)");
                    }
                    CastKeepAliveService.U = string2;
                    vw0 vw0Var3 = playerActivity3.g2;
                    if (vw0Var3 != null && (str = vw0Var3.a) != null) {
                        str4 = str;
                    }
                    CastKeepAliveService.V = str4;
                    CastKeepAliveService.X = playerActivity3.h2;
                    mv5.h(playerActivity3);
                    String str5 = playerActivity3.I1;
                    if (str5 == null) {
                        str5 = playerActivity3.J1;
                        if (str5 != null || c24.J(str5)) {
                            str5 = null;
                        }
                    } else {
                        if (c24.J(str5)) {
                            str5 = null;
                        }
                        if (str5 == null) {
                            str5 = playerActivity3.J1;
                            if (str5 != null) {
                                str5 = null;
                            } else {
                                str5 = null;
                            }
                        }
                    }
                    if (str5 != null && CastKeepAliveService.W == null) {
                        l46.c(pi5.a(playerActivity3), jw0.b, new s33(str5, playerActivity3, (qj0) null), 2);
                    }
                    ConcurrentHashMap concurrentHashMap2 = u50.a;
                    if (vw0Var2.h.length() > 0) {
                        c5 c5Var21 = playerActivity3.q0;
                        if (c5Var21 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        c5Var21.x.setVisibility(0);
                        c5 c5Var22 = playerActivity3.q0;
                        if (c5Var22 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        c5Var22.x.setOnClickListener(new a03(11, playerActivity3));
                    } else {
                        c5 c5Var23 = playerActivity3.q0;
                        if (c5Var23 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        c5Var23.x.setVisibility(8);
                    }
                    c5 c5Var24 = playerActivity3.q0;
                    if (c5Var24 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var24.r.h0.clear();
                    c5 c5Var25 = playerActivity3.q0;
                    if (c5Var25 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var25.r.h0.add(new n53(playerActivity3));
                    w22 w22VarA = pi5.a(playerActivity3);
                    yr0 yr0Var = jw0.a;
                    playerActivity3.f2 = l46.c(w22VarA, r72.a, new j3(playerActivity3, (qj0) null, 18), 2);
                    long j2 = this.U;
                    if (j2 > 1500) {
                        PlayerActivity playerActivity4 = this.T;
                        playerActivity4.t7 = j2;
                        c5 c5Var26 = playerActivity4.q0;
                        if (c5Var26 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        c5Var26.k.setText(PlayerActivity.a2(j2));
                        l46.c(pi5.a(this.T), null, new g23(this.U, null, (vw0) this.W), 3);
                    }
                    break;
                } else {
                    rm1 rm1Var = rm1.h;
                    ed6.d();
                    PlayerActivity playerActivity5 = this.T;
                    String string3 = playerActivity5.getString(R.string.cast_failed_fmt, ((vw0) this.W).a);
                    xv1.e(string3, "getString(...)");
                    df6.p(playerActivity5, string3, true);
                }
                return pu4.a;
            default:
                PlayerActivity playerActivity6 = this.T;
                tk0 tk0Var2 = tk0.R;
                int i4 = this.S;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                ly3 ly3Var = ly3.a;
                nj njVar = playerActivity6.N7;
                int iD = q46.d(Runtime.getRuntime().availableProcessors() - 1, 2, 4);
                MovieInfo movieInfo = playerActivity6.c3;
                String originalLanguage = movieInfo != null ? movieInfo.getOriginalLanguage() : null;
                l45 l45Var = (l45) this.V;
                List list = (List) this.W;
                long j3 = this.U;
                q3 q3Var = new q3(playerActivity6, (b34) this.X, (f72) this.Y, (qj0) null, 11);
                bf1 bf1Var = (bf1) this.Z;
                p43 p43Var = new p43(playerActivity6, bf1Var, (TextView) this.a0);
                hv0 hv0Var = new hv0(bf1Var, 2);
                this.S = 1;
                Object objE = ly3Var.e(l45Var, njVar, list, iD, j3, 45000L, originalLanguage, 120000L, q3Var, p43Var, hv0Var, this);
                return objE == tk0Var2 ? tk0Var2 : objE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h23(PlayerActivity playerActivity, l45 l45Var, List list, long j, b34 b34Var, f72 f72Var, bf1 bf1Var, TextView textView, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = playerActivity;
        this.V = l45Var;
        this.W = list;
        this.U = j;
        this.X = b34Var;
        this.Y = f72Var;
        this.Z = bf1Var;
        this.a0 = textView;
    }
}

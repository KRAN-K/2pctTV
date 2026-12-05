package defpackage;

import android.os.Bundle;
import android.widget.TextView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import org.clipbox.player.R;
import org.clipbox.player.cast.CastKeepAliveService;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wz2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ y50 T;

    public /* synthetic */ wz2(int i, y50 y50Var, PlayerActivity playerActivity) {
        this.R = i;
        this.S = playerActivity;
        this.T = y50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaInfo mediaInfoD;
        ad2 ad2Var;
        String string;
        String provider;
        int i = 2;
        int i2 = 1;
        int i3 = 0;
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = this.S;
                y50 y50Var = this.T;
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(y50Var, "$session");
                try {
                    k26.c();
                    sj3 sj3Var = y50Var.j;
                    if (sj3Var != null && (mediaInfoD = sj3Var.d()) != null && (ad2Var = mediaInfoD.U) != null) {
                        Bundle bundle = ad2Var.S;
                        ad2.d(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string2 = bundle.getString("com.google.android.gms.cast.metadata.TITLE");
                        if (string2 == null) {
                            ad2.d(1, "com.google.android.gms.cast.metadata.SERIES_TITLE");
                            string2 = bundle.getString("com.google.android.gms.cast.metadata.SERIES_TITLE");
                        }
                        ad2.d(2, "com.google.android.gms.cast.metadata.SEASON_NUMBER");
                        int i4 = bundle.getInt("com.google.android.gms.cast.metadata.SEASON_NUMBER");
                        ad2.d(2, "com.google.android.gms.cast.metadata.EPISODE_NUMBER");
                        int i5 = bundle.getInt("com.google.android.gms.cast.metadata.EPISODE_NUMBER");
                        StringBuilder sb = new StringBuilder();
                        if (string2 != null && !c24.J(string2)) {
                            sb.append(string2);
                        }
                        if (i4 > 0 && i5 > 0) {
                            sb.append(" " + playerActivity.getString(R.string.season_episode_fmt, Integer.valueOf(i4), Integer.valueOf(i5)));
                        }
                        String string3 = sb.toString();
                        xv1.e(string3, "toString(...)");
                        if (!c24.J(string3)) {
                            playerActivity.S1 = string3;
                            c5 c5Var = playerActivity.q0;
                            if (c5Var == null) {
                                xv1.q("binding");
                                throw null;
                            }
                            c5Var.w.setText(string3);
                        }
                        c5 c5Var2 = playerActivity.q0;
                        if (c5Var2 != null) {
                            c5Var2.u.setText(playerActivity.getString(R.string.cast_status_casting));
                            return;
                        } else {
                            xv1.q("binding");
                            throw null;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    o56.a(th);
                    return;
                }
            case 1:
                PlayerActivity playerActivity2 = this.S;
                y50 y50Var2 = this.T;
                mi3 mi3Var2 = PlayerActivity.b9;
                xv1.f(y50Var2, "$session");
                playerActivity2.m2 = true;
                playerActivity2.M5();
                playerActivity2.W1.removeCallbacksAndMessages(null);
                c5 c5Var3 = playerActivity2.q0;
                if (c5Var3 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var3.C.animate().cancel();
                c5 c5Var4 = playerActivity2.q0;
                if (c5Var4 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var4.C.setAlpha(0.0f);
                c5 c5Var5 = playerActivity2.q0;
                if (c5Var5 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var5.C.setVisibility(8);
                playerActivity2.X1 = false;
                tz3 tz3Var = playerActivity2.f2;
                if (tz3Var != null) {
                    tz3Var.d(null);
                }
                playerActivity2.f2 = null;
                k53 k53Var = playerActivity2.i2;
                if (k53Var != null) {
                    try {
                        k26.c();
                        sj3 sj3Var2 = y50Var2.j;
                        if (sj3Var2 != null) {
                            k26.c();
                            sj3Var2.i.remove(k53Var);
                        }
                    } catch (Throwable th2) {
                        o56.a(th2);
                    }
                    break;
                }
                playerActivity2.i2 = null;
                if (playerActivity2.v7 == Integer.MIN_VALUE) {
                    playerActivity2.v7 = playerActivity2.getRequestedOrientation();
                }
                playerActivity2.setRequestedOrientation(1);
                c5 c5Var6 = playerActivity2.q0;
                if (c5Var6 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var6.i.animate().cancel();
                c5 c5Var7 = playerActivity2.q0;
                if (c5Var7 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var7.i.setAlpha(1.0f);
                c5 c5Var8 = playerActivity2.q0;
                if (c5Var8 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var8.i.setTranslationZ(200.0f);
                c5 c5Var9 = playerActivity2.q0;
                if (c5Var9 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var9.i.setVisibility(0);
                playerActivity2.K5();
                c5 c5Var10 = playerActivity2.q0;
                if (c5Var10 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var10.i.bringToFront();
                try {
                    boolean z = CastKeepAliveService.T;
                    mv5.h(playerActivity2);
                    break;
                } catch (Throwable unused) {
                }
                g71 g71Var = playerActivity2.t0;
                if (g71Var != null) {
                    g71Var.Z(false);
                }
                c5 c5Var11 = playerActivity2.q0;
                if (c5Var11 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var11.C.setVisibility(8);
                playerActivity2.X1 = false;
                c5 c5Var12 = playerActivity2.q0;
                if (c5Var12 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var12.i.setVisibility(0);
                c5 c5Var13 = playerActivity2.q0;
                if (c5Var13 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var13.v.setVisibility(0);
                c5 c5Var14 = playerActivity2.q0;
                if (c5Var14 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var14.t.setVisibility(0);
                c5 c5Var15 = playerActivity2.q0;
                if (c5Var15 == null) {
                    xv1.q("binding");
                    throw null;
                }
                TextView textView = c5Var15.w;
                String strX4 = playerActivity2.S1;
                if (c24.J(strX4)) {
                    StreamSource streamSource = playerActivity2.D0;
                    if (streamSource == null || (provider = streamSource.getProvider()) == null) {
                        provider = "";
                    }
                    strX4 = playerActivity2.x4(provider);
                }
                textView.setText(strX4);
                c5 c5Var16 = playerActivity2.q0;
                if (c5Var16 == null) {
                    xv1.q("binding");
                    throw null;
                }
                TextView textView2 = c5Var16.l;
                k26.c();
                CastDevice castDevice = y50Var2.k;
                if (castDevice == null || (string = castDevice.U) == null) {
                    string = playerActivity2.getString(R.string.cast_device_fallback);
                }
                textView2.setText(string);
                c5 c5Var17 = playerActivity2.q0;
                if (c5Var17 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var17.u.setText(playerActivity2.getString(R.string.cast_status_casting));
                c5 c5Var18 = playerActivity2.q0;
                if (c5Var18 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var18.m.setOnClickListener(new a03(i3, playerActivity2));
                c5 c5Var19 = playerActivity2.q0;
                if (c5Var19 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var19.o.setOnClickListener(new i(y50Var2, 17));
                c5 c5Var20 = playerActivity2.q0;
                if (c5Var20 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var20.q.setOnClickListener(new b03(0, y50Var2, playerActivity2));
                c5 c5Var21 = playerActivity2.q0;
                if (c5Var21 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var21.s.setOnClickListener(new b03(1, y50Var2, playerActivity2));
                playerActivity2.S5();
                c5 c5Var22 = playerActivity2.q0;
                if (c5Var22 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var22.v.setOnClickListener(new a03(i2, playerActivity2));
                c5 c5Var23 = playerActivity2.q0;
                if (c5Var23 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var23.p.setVisibility(0);
                c5 c5Var24 = playerActivity2.q0;
                if (c5Var24 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var24.p.setOnClickListener(new a03(i, playerActivity2));
                c5 c5Var25 = playerActivity2.q0;
                if (c5Var25 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var25.t.setOnClickListener(new a03(3, playerActivity2));
                c5 c5Var26 = playerActivity2.q0;
                if (c5Var26 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var26.x.setVisibility(0);
                c5 c5Var27 = playerActivity2.q0;
                if (c5Var27 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var27.x.setOnClickListener(new b03(y50Var2, playerActivity2));
                k53 k53Var2 = new k53(y50Var2, playerActivity2);
                playerActivity2.i2 = k53Var2;
                k26.c();
                sj3 sj3Var3 = y50Var2.j;
                if (sj3Var3 != null) {
                    sj3Var3.r(k53Var2);
                }
                c5 c5Var28 = playerActivity2.q0;
                if (c5Var28 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var28.r.h0.add(new j53(y50Var2, playerActivity2));
                w22 w22VarA = pi5.a(playerActivity2);
                yr0 yr0Var = jw0.a;
                playerActivity2.f2 = l46.c(w22VarA, r72.a, new rq(y50Var2, playerActivity2, (qj0) null, 18), 2);
                return;
            default:
                PlayerActivity playerActivity3 = this.S;
                y50 y50Var3 = this.T;
                mi3 mi3Var3 = PlayerActivity.b9;
                xv1.f(y50Var3, "$session");
                playerActivity3.runOnUiThread(new wz2(i3, y50Var3, playerActivity3));
                playerActivity3.K5();
                playerActivity3.O5();
                return;
        }
    }
}

package defpackage;

import android.os.SystemClock;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xe5 extends wk5 {
    public static final String v;
    public long e;
    public pj2 f;
    public Long g;
    public f34 h;
    public int i;
    public final jf5 j;
    public final jf5 k;
    public final jf5 l;
    public final jf5 m;
    public final jf5 n;
    public final jf5 o;
    public final jf5 p;
    public final jf5 q;
    public final jf5 r;
    public final jf5 s;
    public final jf5 t;
    public final jf5 u;

    static {
        Pattern pattern = z50.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public xe5() {
        super(v);
        this.i = -1;
        jf5 jf5Var = new jf5(86400000L, "load");
        this.j = jf5Var;
        jf5 jf5Var2 = new jf5(86400000L, "pause");
        this.k = jf5Var2;
        jf5 jf5Var3 = new jf5(86400000L, "play");
        this.l = jf5Var3;
        jf5 jf5Var4 = new jf5(86400000L, "stop");
        jf5 jf5Var5 = new jf5(ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS, "seek");
        this.m = jf5Var5;
        jf5 jf5Var6 = new jf5(86400000L, "volume");
        this.n = jf5Var6;
        jf5 jf5Var7 = new jf5(86400000L, "mute");
        this.o = jf5Var7;
        jf5 jf5Var8 = new jf5(86400000L, "status");
        this.p = jf5Var8;
        jf5 jf5Var9 = new jf5(86400000L, "activeTracks");
        jf5 jf5Var10 = new jf5(86400000L, "trackStyle");
        this.q = jf5Var10;
        jf5 jf5Var11 = new jf5(86400000L, "queueInsert");
        jf5 jf5Var12 = new jf5(86400000L, "queueUpdate");
        this.r = jf5Var12;
        jf5 jf5Var13 = new jf5(86400000L, "queueRemove");
        jf5 jf5Var14 = new jf5(86400000L, "queueReorder");
        jf5 jf5Var15 = new jf5(86400000L, "queueFetchItemIds");
        this.s = jf5Var15;
        jf5 jf5Var16 = new jf5(86400000L, "queueFetchItemRange");
        this.u = jf5Var16;
        this.t = new jf5(86400000L, "queueFetchItems");
        jf5 jf5Var17 = new jf5(86400000L, "setPlaybackRate");
        jf5 jf5Var18 = new jf5(86400000L, "skipAd");
        a(jf5Var);
        a(jf5Var2);
        a(jf5Var3);
        a(jf5Var4);
        a(jf5Var5);
        a(jf5Var6);
        a(jf5Var7);
        a(jf5Var8);
        a(jf5Var9);
        a(jf5Var10);
        a(jf5Var11);
        a(jf5Var12);
        a(jf5Var13);
        a(jf5Var14);
        a(jf5Var15);
        a(jf5Var16);
        a(jf5Var16);
        a(jf5Var17);
        a(jf5Var18);
        g();
    }

    public static re5 f(tw1 tw1Var) {
        MediaError.d(tw1Var);
        re5 re5Var = new re5();
        Pattern pattern = z50.a;
        if (tw1Var.a.containsKey("customData")) {
            tw1Var.t("customData");
        }
        return re5Var;
    }

    public static int[] m(rw1 rw1Var) {
        ArrayList arrayList = rw1Var.R;
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = rw1Var.getInt(i);
        }
        return iArr;
    }

    public final void d(cf5 cf5Var, int i) {
        tw1 tw1Var = new tw1();
        long jB = b();
        try {
            tw1Var.y(Long.valueOf(jB), "requestId");
            tw1Var.y("QUEUE_UPDATE", "type");
            tw1Var.y(Long.valueOf(o()), "mediaSessionId");
            if (i != 0) {
                tw1Var.y(Integer.valueOf(i), "jump");
            }
            int i2 = this.i;
            if (i2 != -1) {
                tw1Var.y(Integer.valueOf(i2), "sequenceNumber");
            }
        } catch (sw1 unused) {
        }
        c(jB, tw1Var.toString());
        this.r.a(jB, new k65(this, cf5Var, 19));
    }

    public final long e(double d, long j, long j2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.e;
        if (jElapsedRealtime < 0) {
            jElapsedRealtime = 0;
        }
        if (jElapsedRealtime == 0) {
            return j;
        }
        long j3 = j + ((long) (jElapsedRealtime * d));
        if (j2 > 0 && j3 > j2) {
            return j2;
        }
        if (j3 >= 0) {
            return j3;
        }
        return 0L;
    }

    public final void g() {
        this.e = 0L;
        this.f = null;
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((jf5) it.next()).f(2002);
        }
    }

    public final void h(tw1 tw1Var, String str) {
        if (tw1Var.a.containsKey("sequenceNumber")) {
            this.i = tw1Var.r(-1, "sequenceNumber");
        } else {
            this.a.d(str.concat(" message is missing a sequence number."), new Object[0]);
        }
    }

    public final void i() {
        f34 f34Var = this.h;
        if (f34Var != null) {
            sj3 sj3Var = (sj3) f34Var.S;
            Iterator it = sj3Var.h.iterator();
            if (it.hasNext()) {
                throw cd2.k(it);
            }
            Iterator it2 = sj3Var.i.iterator();
            while (it2.hasNext()) {
                ((rj3) it2.next()).c();
            }
        }
    }

    public final void j() {
        f34 f34Var = this.h;
        if (f34Var != null) {
            sj3 sj3Var = (sj3) f34Var.S;
            Iterator it = sj3Var.h.iterator();
            if (it.hasNext()) {
                throw cd2.k(it);
            }
            Iterator it2 = sj3Var.i.iterator();
            while (it2.hasNext()) {
                ((rj3) it2.next()).d();
            }
        }
    }

    public final void k() {
        f34 f34Var = this.h;
        if (f34Var != null) {
            sj3 sj3Var = (sj3) f34Var.S;
            Iterator it = sj3Var.h.iterator();
            if (it.hasNext()) {
                throw cd2.k(it);
            }
            Iterator it2 = sj3Var.i.iterator();
            while (it2.hasNext()) {
                ((rj3) it2.next()).e();
            }
        }
    }

    public final void l() {
        f34 f34Var = this.h;
        if (f34Var != null) {
            sj3 sj3Var = (sj3) f34Var.S;
            Iterator it = sj3Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                if (!sj3Var.h() && sj3Var.h()) {
                    throw null;
                }
                throw null;
            }
            Iterator it2 = sj3Var.h.iterator();
            if (it2.hasNext()) {
                throw cd2.k(it2);
            }
            Iterator it3 = sj3Var.i.iterator();
            while (it3.hasNext()) {
                ((rj3) it3.next()).f();
            }
        }
    }

    public final long n() {
        wc2 wc2Var;
        pj2 pj2Var = this.f;
        MediaInfo mediaInfo = pj2Var == null ? null : pj2Var.R;
        long jE = 0;
        if (mediaInfo != null && pj2Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    pj2 pj2Var2 = this.f;
                    if (pj2Var2.l0 != null) {
                        long jLongValue = l.longValue();
                        pj2 pj2Var3 = this.f;
                        if (pj2Var3 != null && (wc2Var = pj2Var3.l0) != null) {
                            long j = wc2Var.S;
                            jE = !wc2Var.U ? e(1.0d, j, -1L) : j;
                        }
                        return Math.min(jLongValue, jE);
                    }
                    MediaInfo mediaInfo2 = pj2Var2 == null ? null : pj2Var2.R;
                    if ((mediaInfo2 != null ? mediaInfo2.V : 0L) >= 0) {
                        long jLongValue2 = l.longValue();
                        pj2 pj2Var4 = this.f;
                        MediaInfo mediaInfo3 = pj2Var4 != null ? pj2Var4.R : null;
                        return Math.min(jLongValue2, mediaInfo3 != null ? mediaInfo3.V : 0L);
                    }
                }
                return l.longValue();
            }
            if (this.e != 0) {
                double d = pj2Var.U;
                long j2 = pj2Var.X;
                return (d == 0.0d || pj2Var.V != 2) ? j2 : e(d, j2, mediaInfo.V);
            }
        }
        return 0L;
    }

    public final long o() throws qe5 {
        pj2 pj2Var = this.f;
        if (pj2Var != null) {
            return pj2Var.S;
        }
        throw new qe5();
    }
}

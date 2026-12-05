package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.scraper.Subtitle;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p13 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ long T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p13(String str, PlayerActivity playerActivity, y50 y50Var, StreamSource streamSource, long j, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = str;
        this.S = playerActivity;
        this.V = y50Var;
        this.W = streamSource;
        this.T = j;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new p13((List) this.U, this.S, this.T, (d14) this.W, (List) this.V, qj0Var);
            default:
                return new p13((String) this.U, this.S, (y50) this.V, (StreamSource) this.W, this.T, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((p13) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            default:
                p13 p13Var = (p13) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                p13Var.invokeSuspend(pu4Var);
                return pu4Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00eb  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        mc1 mc1VarA;
        Subtitle subtitle;
        List<Subtitle> subtitles;
        Object next;
        mj4 mj4VarI0;
        st1 st1Var;
        Object obj2;
        int i = 0;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                List list = (List) this.U;
                PlayerActivity playerActivity = this.S;
                long j = this.T;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (PlayerActivity.D(playerActivity, ((k13) obj3).b, j)) {
                        arrayList.add(obj3);
                    }
                }
                d14 d14Var = (d14) this.W;
                List list2 = (List) this.V;
                ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
                int size = arrayList.size();
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    k13 k13Var = (k13) obj4;
                    long[] jArr = k13Var.b;
                    d14Var.getClass();
                    arrayList2.add(new qw2(k13Var, d14.h(jArr, list2)));
                }
                return arrayList2;
            default:
                y50 y50Var = (y50) this.V;
                pu4 pu4Var = pu4.a;
                StreamSource streamSource = (StreamSource) this.W;
                PlayerActivity playerActivity2 = this.S;
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                String str = (String) this.U;
                boolean z = true;
                if (str == null) {
                    String string = playerActivity2.getString(R.string.cast_proxy_failed);
                    xv1.e(string, "getString(...)");
                    df6.p(playerActivity2, string, true);
                } else {
                    y50Var.getClass();
                    k26.c();
                    if (y50Var.j == null) {
                        String string2 = playerActivity2.getString(R.string.cast_proxy_failed);
                        xv1.e(string2, "getString(...)");
                        df6.p(playerActivity2, string2, true);
                        rm1 rm1Var = rm1.h;
                        ed6.d();
                    } else {
                        boolean z2 = k24.n(streamSource.getType(), "Dash") || c24.w(c24.j0(streamSource.getUrl(), '?'), ".mpd", false);
                        if (z2 || (!c24.w(str, ".m3u8", false) && !c24.w(streamSource.getUrl(), ".m3u8", false) && !k24.n(streamSource.getType(), "Hls"))) {
                            z = false;
                        }
                        playerActivity2.L2 = str;
                        playerActivity2.M2 = z2 ? "application/dash+xml" : z ? "application/x-mpegURL" : "video/mp4";
                        playerActivity2.N2 = null;
                        String str2 = playerActivity2.F7;
                        if (str2 != null) {
                            playerActivity2.N2 = playerActivity2.y3(str2);
                            playerActivity2.z7 = playerActivity2.H7;
                            playerActivity2.A7 = playerActivity2.G7;
                        } else {
                            g71 g71Var = playerActivity2.t0;
                            if (g71Var == null || (mj4VarI0 = g71Var.i0()) == null || (st1Var = mj4VarI0.a) == null) {
                                mc1VarA = null;
                            } else {
                                int size2 = st1Var.size();
                                int i2 = 0;
                                while (true) {
                                    if (i2 < size2) {
                                        obj2 = st1Var.get(i2);
                                        i2++;
                                        lj4 lj4Var = (lj4) obj2;
                                        if (lj4Var.b.c != 3 || !lj4Var.b()) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                lj4 lj4Var2 = (lj4) obj2;
                                if (lj4Var2 != null) {
                                    mc1VarA = lj4Var2.a(0);
                                } else {
                                    mc1VarA = null;
                                }
                            }
                            String str3 = mc1VarA != null ? mc1VarA.d : null;
                            String str4 = mc1VarA != null ? mc1VarA.b : null;
                            StreamSource streamSource2 = playerActivity2.D0;
                            if (streamSource2 == null || (subtitles = streamSource2.getSubtitles()) == null) {
                                subtitle = null;
                            } else {
                                Iterator<T> it = subtitles.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        Subtitle subtitle2 = (Subtitle) next;
                                        if ((str3 == null || !k24.n(subtitle2.getLanguage(), str3)) && (str4 == null || !k24.n(subtitle2.getLabel(), str4))) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                subtitle = (Subtitle) next;
                            }
                            if (subtitle != null) {
                                w22 w22VarA = pi5.a(playerActivity2);
                                yr0 yr0Var = jw0.a;
                                l46.c(w22VarA, r72.a, new zm(subtitle, playerActivity2, null, 8), 2);
                            }
                        }
                        playerActivity2.C2(y50Var, this.T);
                    }
                }
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p13(List list, PlayerActivity playerActivity, long j, d14 d14Var, List list2, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = list;
        this.S = playerActivity;
        this.T = j;
        this.W = d14Var;
        this.V = list2;
    }
}

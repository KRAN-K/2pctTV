package defpackage;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.view.Surface;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvProfileEditActivity;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.ProfileEditActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class li2 implements ri0, xi2, vi2, ys1, i5, kh, ag1, xz, zg3, z64, x44 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ li2(pr0 pr0Var, yi3 yi3Var) {
        this.R = 9;
        this.S = pr0Var;
    }

    @Override // defpackage.xz
    public Object D(wz wzVar) {
        switch (this.R) {
            case 10:
                i00 i00Var = (i00) this.S;
                i00Var.c = wzVar;
                return "RequestCompleteListener[" + i00Var + "]";
            case 15:
                j54 j54Var = (j54) this.S;
                j54Var.p = wzVar;
                return "SettableFuture hashCode: " + j54Var.hashCode();
            case 16:
                ((l54) this.S).b0 = wzVar;
                return "SurfaceOutputImpl close future complete";
            default:
                ((ta4) this.S).k.set(wzVar);
                return "textureViewImpl_waitForNextFrame";
        }
    }

    @Override // defpackage.x44
    public y44 a(w80 w80Var) {
        Context context = (Context) this.S;
        String str = (String) w80Var.d;
        ne1 ne1Var = (ne1) w80Var.e;
        xv1.f(ne1Var, "callback");
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        return new ue1(context, str, ne1Var, true, true);
    }

    @Override // defpackage.ri0
    public void accept(Object obj) {
        switch (this.R) {
            case 0:
                ((l73) obj).l((Surface) this.S);
                break;
            case 13:
                i34 i34Var = (i34) this.S;
                kl0 kl0Var = (kl0) obj;
                h34 h34Var = new h34(kl0Var.b, hl0.A(kl0Var.a, kl0Var.c));
                i34Var.c.add(h34Var);
                long j = i34Var.j;
                if (j == -9223372036854775807L || kl0Var.b >= j) {
                    i34Var.a(h34Var);
                }
                break;
            default:
                ((pt1) this.S).a((kl0) obj);
                break;
        }
    }

    @Override // defpackage.kh
    /* JADX INFO: renamed from: apply */
    public s42 mo0apply(Object obj) {
        switch (this.R) {
            case 5:
                return (s42) ((y) this.S).invoke(obj);
            default:
                ArrayList arrayList = (ArrayList) this.S;
                List list = (List) obj;
                Objects.toString(list);
                ej5.a("SyncCaptureSessionBase");
                if (list.isEmpty()) {
                    return new gt1(new IllegalArgumentException("Unable to open capture session without surfaces"), 1);
                }
                return list.contains(null) ? new gt1(new ys0("Surface closed", (zs0) arrayList.get(list.indexOf(null))), 1) : di5.c(list);
        }
    }

    @Override // defpackage.vi2
    public void b(l73 l73Var, gg2 gg2Var) {
        ((ri0) this.S).accept(l73Var);
    }

    @Override // defpackage.zg3
    public int c(int i, int i2) {
        int iIndexOfChild;
        int iIndexOfChild2;
        switch (this.R) {
            case 11:
                tn3 tn3Var = (tn3) this.S;
                xv1.f(tn3Var, "$h");
                RecyclerView recyclerView = tn3Var.d;
                View viewFindFocus = recyclerView.findFocus();
                if (viewFindFocus == null || (iIndexOfChild = recyclerView.indexOfChild(viewFindFocus)) < 0) {
                    return i2;
                }
                int i3 = i - 1;
                if (i2 == i3) {
                    return iIndexOfChild;
                }
                return i2 == iIndexOfChild ? i3 : i2;
            default:
                RecyclerView recyclerView2 = (RecyclerView) this.S;
                xv1.f(recyclerView2, "$rv");
                View viewFindFocus2 = recyclerView2.findFocus();
                if (viewFindFocus2 == null || (iIndexOfChild2 = recyclerView2.indexOfChild(viewFindFocus2)) < 0) {
                    return i2;
                }
                int i4 = i - 1;
                if (i2 == i4) {
                    return iIndexOfChild2;
                }
                return i2 == iIndexOfChild2 ? i4 : i2;
        }
    }

    @Override // defpackage.z64
    public Object execute() {
        int i = this.R;
        boolean z = false;
        Object obj = this.S;
        switch (i) {
            case 21:
                bo3 bo3Var = (bo3) ((hb0) obj);
                bo3Var.getClass();
                int i2 = kb0.e;
                r74 r74Var = new r74(9, z);
                r74Var.S = null;
                r74Var.T = new ArrayList();
                r74Var.U = null;
                r74Var.V = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseA = bo3Var.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    kb0 kb0Var = (kb0) bo3.v(sQLiteDatabaseA.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new w40(bo3Var, map, r74Var, 12));
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return kb0Var;
                } finally {
                    sQLiteDatabaseA.endTransaction();
                }
            case 22:
                bo3 bo3Var2 = (bo3) ((p51) obj);
                long jE = bo3Var2.S.e() - bo3Var2.U.d;
                SQLiteDatabase sQLiteDatabaseA2 = bo3Var2.a();
                sQLiteDatabaseA2.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jE)};
                    Cursor cursorRawQuery = sQLiteDatabaseA2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            bo3Var2.n(cursorRawQuery.getInt(0), t62.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseA2.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseA2.setTransactionSuccessful();
                    sQLiteDatabaseA2.endTransaction();
                    return Integer.valueOf(iDelete);
                } catch (Throwable th2) {
                    sQLiteDatabaseA2.endTransaction();
                    throw th2;
                }
            case 23:
                bo3 bo3Var3 = (bo3) ((nv4) obj).i;
                SQLiteDatabase sQLiteDatabaseA3 = bo3Var3.a();
                sQLiteDatabaseA3.beginTransaction();
                try {
                    sQLiteDatabaseA3.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseA3.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + bo3Var3.S.e()).execute();
                    sQLiteDatabaseA3.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseA3.endTransaction();
                }
            default:
                r74 r74Var2 = (r74) obj;
                Iterator it = ((Iterable) ((bo3) ((p51) r74Var2.T)).f(new ki2(27))).iterator();
                while (it.hasNext()) {
                    ((ah2) r74Var2.U).R((wm) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // defpackage.ys1
    public void h(zs1 zs1Var) {
        switch (this.R) {
            case 3:
                bl2 bl2Var = (bl2) this.S;
                synchronized (bl2Var.R) {
                    bl2Var.T++;
                    break;
                }
                bl2Var.d(zs1Var);
                return;
            default:
                y75 y75Var = (y75) this.S;
                y75Var.getClass();
                try {
                    ws1 ws1VarH = zs1Var.h();
                    if (ws1VarH != null) {
                        y75Var.b.b(ws1VarH);
                        return;
                    }
                    return;
                } catch (IllegalStateException e) {
                    ej5.b("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e.getMessage());
                    return;
                }
        }
    }

    @Override // defpackage.i5
    public void l(Object obj) {
        String stringExtra;
        Uri data;
        String strD;
        int i = this.R;
        Object obj2 = this.S;
        qj0 qj0Var = null;
        switch (i) {
            case 4:
                PremiumActivity premiumActivity = (PremiumActivity) obj2;
                h5 h5Var = (h5) obj;
                int i2 = PremiumActivity.G0;
                xv1.f(h5Var, "r");
                int i3 = h5Var.R;
                if (i3 == 2) {
                    go goVar = premiumActivity.s0;
                    if (goVar == null || goVar.m) {
                        PremiumActivity.O(premiumActivity, null, null, 3);
                    } else {
                        premiumActivity.L(null);
                    }
                    break;
                } else {
                    Intent intent = h5Var.S;
                    if (intent != null && (stringExtra = intent.getStringExtra("code")) != null && i3 == -1) {
                        if (k24.u(stringExtra, "ln:", false)) {
                            go goVar2 = premiumActivity.s0;
                            if (goVar2 == null || goVar2.m) {
                                PremiumActivity.O(premiumActivity, null, c24.S(stringExtra, "ln:"), 1);
                            } else {
                                premiumActivity.P(c24.S(stringExtra, "ln:"));
                            }
                        } else if (k24.u(stringExtra, "code:", false)) {
                            PremiumActivity.O(premiumActivity, c24.S(stringExtra, "code:"), null, 2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ProfileEditActivity profileEditActivity = (ProfileEditActivity) obj2;
                Uri uri = (Uri) obj;
                int i4 = ProfileEditActivity.G0;
                if (uri != null) {
                    l46.c(pi5.a(profileEditActivity), null, new j3(profileEditActivity, uri, qj0Var, 21), 3);
                    break;
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TvAccountActivity tvAccountActivity = (TvAccountActivity) obj2;
                h5 h5Var2 = (h5) obj;
                int i5 = TvAccountActivity.T0;
                xv1.f(tvAccountActivity, "this$0");
                xv1.f(h5Var2, "result");
                Intent intent2 = h5Var2.S;
                if (intent2 != null && (data = intent2.getData()) != null && (strD = j93.a.d(tvAccountActivity)) != null) {
                    tvAccountActivity.I(new vl4(tvAccountActivity, strD, data, null));
                    break;
                }
                break;
            default:
                TvProfileEditActivity tvProfileEditActivity = (TvProfileEditActivity) obj2;
                Uri uri2 = (Uri) obj;
                int i6 = TvProfileEditActivity.F0;
                if (uri2 != null) {
                    l46.c(pi5.a(tvProfileEditActivity), null, new le4(tvProfileEditActivity, uri2, qj0Var, 11), 3);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xi2
    public Object m(ih2 ih2Var, gg2 gg2Var, int i) {
        vi2 vi2Var = (vi2) this.S;
        ht1 ht1Var = ht1.S;
        if (!ih2Var.h()) {
            vi2Var.b(ih2Var.s, gg2Var);
            yi2.H0(gg2Var, i, new tt3(0));
        }
        return ht1.S;
    }

    public /* synthetic */ li2(e74 e74Var, ArrayList arrayList) {
        this.R = 17;
        this.S = arrayList;
    }

    public /* synthetic */ li2(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.ag1
    public Object apply(Object obj) {
        return (xa3) ((y) this.S).invoke(obj);
    }
}

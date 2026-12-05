package defpackage;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u13 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ PlayerActivity U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u13(int i, qj0 qj0Var, PlayerActivity playerActivity) {
        super(2, qj0Var);
        this.R = i;
        this.U = playerActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                u13 u13Var = new u13(0, qj0Var, this.U);
                u13Var.T = obj;
                return u13Var;
            case 1:
                u13 u13Var2 = new u13(1, qj0Var, this.U);
                u13Var2.T = obj;
                return u13Var2;
            case 2:
                u13 u13Var3 = new u13(2, qj0Var, this.U);
                u13Var3.T = obj;
                return u13Var3;
            case 3:
                u13 u13Var4 = new u13(3, qj0Var, this.U);
                u13Var4.T = obj;
                return u13Var4;
            case 4:
                u13 u13Var5 = new u13(4, qj0Var, this.U);
                u13Var5.T = obj;
                return u13Var5;
            default:
                u13 u13Var6 = new u13(5, qj0Var, this.U);
                u13Var6.T = obj;
                return u13Var6;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((u13) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((u13) create((List) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((u13) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 3:
                return ((u13) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 4:
                return ((u13) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((u13) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Object[] objArr = 0;
        PlayerActivity playerActivity = this.U;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    this.T = (sk0) this.T;
                    this.S = 1;
                    if (x86.a(300000L, this) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                g71 g71Var = playerActivity.t0;
                if (g71Var != null && g71Var.k0()) {
                    return pu4Var;
                }
                try {
                    k9 k9Var = playerActivity.b7;
                    if (k9Var != null) {
                        k9Var.dismiss();
                    }
                    break;
                } catch (Throwable th) {
                    o56.a(th);
                }
                if (playerActivity.isFinishing() || playerActivity.isDestroyed()) {
                    return pu4Var;
                }
                playerActivity.finish();
                return pu4Var;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                List list = (List) this.T;
                PlayerActivity playerActivity2 = this.U;
                String str = playerActivity2.G7;
                List list2 = str != null ? (List) playerActivity2.n6.get(str) : null;
                if (list2 == null) {
                    list2 = j21.R;
                }
                List list3 = list2;
                g71 g71Var2 = playerActivity2.t0;
                long duration = g71Var2 != null ? g71Var2.getDuration() : 0L;
                d14 d14Var = d14.a;
                mk0 mk0VarD = d14.d();
                d33 d33Var = new d33(list3, playerActivity2, duration, list, (qj0) null);
                this.S = 1;
                Object objG = l46.g(mk0VarD, d33Var, this);
                return objG == tk0Var2 ? tk0Var2 : objG;
            case 2:
                tk0 tk0Var3 = tk0.R;
                int i4 = this.S;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD = c41.d();
                qx4 qx4VarN = b41VarD != null ? b41VarD.n() : null;
                Object objB = qx4VarN != null ? qx4VarN.b(playerActivity, movieInfo, false, this) : null;
                return objB == tk0Var3 ? tk0Var3 : objB;
            case 3:
                tk0 tk0Var4 = tk0.R;
                int i5 = this.S;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo2 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD2 = c41.d();
                e82 e82VarL = b41VarD2 != null ? b41VarD2.l() : null;
                Object objC = e82VarL != null ? e82VarL.c(playerActivity, movieInfo2, this) : null;
                return objC == tk0Var4 ? tk0Var4 : objC;
            case 4:
                tk0 tk0Var5 = tk0.R;
                int i6 = this.S;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo3 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD3 = c41.d();
                jw2 jw2VarS = b41VarD3 != null ? b41VarD3.s() : null;
                Object objB2 = jw2VarS != null ? jw2VarS.b(playerActivity, movieInfo3, true, this) : null;
                return objB2 == tk0Var5 ? tk0Var5 : objB2;
            default:
                tk0 tk0Var6 = tk0.R;
                int i7 = this.S;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return pu4Var;
                }
                o56.d(obj);
                ArrayList arrayList = new ArrayList();
                try {
                    Cursor cursorQuery = playerActivity.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_id", "_display_name"}, "_display_name LIKE '%.srt' OR _display_name LIKE '%.vtt' OR _display_name LIKE '%.ass' OR _display_name LIKE '%.ssa' OR _display_name LIKE '%.sub'", null, "date_modified DESC");
                    if (cursorQuery != null) {
                        try {
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("_display_name");
                            while (cursorQuery.moveToNext() && arrayList.size() < 50) {
                                long j = cursorQuery.getLong(columnIndexOrThrow);
                                String string = cursorQuery.getString(columnIndexOrThrow2);
                                if (string != null) {
                                    Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Files.getContentUri("external"), j);
                                    xv1.e(uriWithAppendedId, "withAppendedId(...)");
                                    arrayList.add(new qw2(string, uriWithAppendedId));
                                }
                            }
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                s66.a(cursorQuery, th2);
                                throw th3;
                            }
                        }
                    }
                } catch (Throwable th4) {
                    o56.a(th4);
                }
                yr0 yr0Var = jw0.a;
                vj1 vj1Var = r72.a;
                zm zmVar = new zm(arrayList, playerActivity, objArr == true ? 1 : 0, 12);
                this.S = 1;
                return l46.g(vj1Var, zmVar, this) == tk0Var6 ? tk0Var6 : pu4Var;
        }
    }
}

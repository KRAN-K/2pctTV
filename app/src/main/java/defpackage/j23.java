package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j23 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ zc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j23(MovieInfo movieInfo, int i, PlayerActivity playerActivity, int i2, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = movieInfo;
        this.T = i;
        this.W = playerActivity;
        this.U = i2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new j23((MovieInfo) this.V, this.T, (PlayerActivity) this.W, this.U, qj0Var);
            default:
                j23 j23Var = new j23((TvDetailActivity) this.W, this.T, this.U, qj0Var);
                j23Var.V = obj;
                return j23Var;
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
        return ((j23) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0198  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [qj0] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Integer numK;
        Object objG;
        int iIntValue;
        Object objA;
        int i;
        Object objG0;
        Integer num = 0;
        num = 0;
        int i2 = 0;
        int i3 = 1;
        switch (this.R) {
            case 0:
                pu4 pu4Var = pu4.a;
                tk0 tk0Var = tk0.R;
                int i4 = this.S;
                if (i4 == 0) {
                    o56.d(obj);
                    Integer runtimeMinutes = ((MovieInfo) this.V).getRuntimeMinutes();
                    if (runtimeMinutes != null) {
                        iIntValue = runtimeMinutes.intValue();
                    } else {
                        String tmdbId = ((MovieInfo) this.V).getTmdbId();
                        if (tmdbId != null && (numK = j24.k(tmdbId)) != null) {
                            int iIntValue2 = numK.intValue();
                            zq0 zq0Var = jw0.b;
                            k81 k81Var = new k81(iIntValue2, i3, num);
                            this.S = 1;
                            objG = l46.g(zq0Var, k81Var, this);
                            if (objG == tk0Var) {
                                return tk0Var;
                            }
                        }
                        if (num != 0) {
                            return pu4Var;
                        }
                        iIntValue = num.intValue();
                    }
                    if (iIntValue > 0 || this.T != ((PlayerActivity) this.W).p4 || Math.abs(this.U - iIntValue) <= Math.max(10, iIntValue / 5)) {
                        return pu4Var;
                    }
                    PlayerActivity playerActivity = (PlayerActivity) this.W;
                    playerActivity.p2 = false;
                    playerActivity.q2 = false;
                    ((PlayerActivity) this.W).D5("partial-copy");
                    return pu4Var;
                }
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
                objG = obj;
                num = (Integer) objG;
                if (num != 0) {
                    return pu4Var;
                }
                iIntValue = num.intValue();
                return iIntValue > 0 ? pu4Var : pu4Var;
            default:
                pu4 pu4Var2 = pu4.a;
                int i5 = this.U;
                int i6 = this.T;
                TvDetailActivity tvDetailActivity = (TvDetailActivity) this.W;
                tk0 tk0Var2 = tk0.R;
                int i7 = this.S;
                try {
                    if (i7 == 0) {
                        o56.d(obj);
                        me4 me4Var = me4.a;
                        int i8 = tvDetailActivity.y0;
                        this.S = 1;
                        objG0 = me4Var.G0(i8, i6, this);
                        if (objG0 == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i7 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                        objG0 = obj;
                    }
                    objA = (List) objG0;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                j21 j21Var = j21.R;
                boolean z = objA instanceof dm3;
                Object obj2 = objA;
                if (z) {
                    obj2 = j21Var;
                }
                List list = (List) obj2;
                if (tvDetailActivity.isFinishing() || tvDetailActivity.isDestroyed() || tvDetailActivity.G0 != i6) {
                    return pu4Var2;
                }
                if (i6 != tvDetailActivity.E0) {
                    j93 j93Var = j93.a;
                    int i9 = tvDetailActivity.y0;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode = (TmdbApi$TmdbEpisode) obj3;
                        if (tmdbApi$TmdbEpisode.getAirDate() != null && !TmdbApi$TmdbEpisode.isUpcoming$default(tmdbApi$TmdbEpisode, null, 1, null)) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj4 = arrayList.get(i10);
                        i10++;
                        arrayList2.add(Integer.valueOf(((TmdbApi$TmdbEpisode) obj4).getNumber()));
                    }
                    Integer numS = j93.S(tvDetailActivity, i9, i6, arrayList2);
                    if (numS != null) {
                        int iIntValue3 = numS.intValue();
                        tvDetailActivity.E0 = i6;
                        tvDetailActivity.F0 = iIntValue3;
                        View view = tvDetailActivity.x0;
                        if (view != null) {
                            tvDetailActivity.C(view);
                        }
                        tvDetailActivity.S();
                    }
                }
                ArrayList arrayList3 = tvDetailActivity.v0;
                String string = tvDetailActivity.getString(R.string.tv_row_episodes);
                xv1.e(string, "getString(...)");
                int i11 = tvDetailActivity.y0;
                int i12 = this.T;
                qn4 qn4Var = new qn4(i11, i12, list, new hn4(tvDetailActivity, i12, i2), true, new hn4(tvDetailActivity, i12, i3));
                if (i6 == tvDetailActivity.E0) {
                    Iterator it = list.iterator();
                    i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                        } else if (((TmdbApi$TmdbEpisode) it.next()).getNumber() != tvDetailActivity.F0) {
                            i++;
                        }
                    }
                } else {
                    i = 0;
                }
                arrayList3.set(i5, new ln4(string, qn4Var, R.dimen.tv_rail_height_episode, i < 0 ? 0 : i, 8));
                en1 en1Var = tvDetailActivity.w0;
                if (en1Var != null) {
                    en1Var.notifyItemChanged(i5 + 1);
                    return pu4Var2;
                }
                xv1.q("listAdapter");
                throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j23(TvDetailActivity tvDetailActivity, int i, int i2, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = tvDetailActivity;
        this.T = i;
        this.U = i2;
    }
}

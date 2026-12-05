package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.RegisterActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public Object S;
    public Object T;
    public int U;
    public Object V;
    public Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n3(zc zcVar, Object obj, Object obj2, Object obj3, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = zcVar;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:102:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:105:0x01db  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:110:0x0227  */
    /* JADX WARN: Code duplicated, block: B:111:0x022a  */
    /* JADX WARN: Code duplicated, block: B:116:0x027f  */
    /* JADX WARN: Code duplicated, block: B:119:0x030d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0326  */
    /* JADX WARN: Code duplicated, block: B:124:0x032d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0335  */
    /* JADX WARN: Code duplicated, block: B:130:0x033c  */
    /* JADX WARN: Code duplicated, block: B:137:0x035a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0376  */
    /* JADX WARN: Code duplicated, block: B:142:0x0382  */
    /* JADX WARN: Code duplicated, block: B:145:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:41:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0103 A[Catch: all -> 0x006e, PHI: r0 r10 r11 r12
  0x0103: PHI (r0v20 java.lang.Object) = (r0v13 java.lang.Object), (r0v67 java.lang.Object) binds: [B:40:0x00ff, B:15:0x006a] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r10v7 at0) = (r10v3 at0), (r10v19 at0) binds: [B:40:0x00ff, B:15:0x006a] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r11v7 at0) = (r11v3 at0), (r11v19 at0) binds: [B:40:0x00ff, B:15:0x006a] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r12v6 sk0) = (r12v3 sk0), (r12v29 sk0) binds: [B:40:0x00ff, B:15:0x006a] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x006e, blocks: (B:14:0x0067, B:42:0x0103, B:39:0x00ed), top: B:149:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0117  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:62:0x0138  */
    /* JADX WARN: Code duplicated, block: B:64:0x013e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0142  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x0153  */
    /* JADX WARN: Code duplicated, block: B:73:0x0156  */
    /* JADX WARN: Code duplicated, block: B:77:0x015e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0164  */
    /* JADX WARN: Code duplicated, block: B:80:0x0168  */
    /* JADX WARN: Code duplicated, block: B:85:0x017d  */
    /* JADX WARN: Code duplicated, block: B:89:0x019e  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:98:0x01bd  */
    private final Object d(Object obj) {
        Object objA;
        Object objA2;
        TmdbDetail tmdbDetail;
        sk0 sk0Var;
        at0 at0VarA;
        at0 at0VarA2;
        Object objZ;
        String backdropPath;
        Object objL;
        at0 at0Var;
        TmdbDetail tmdbDetail2;
        TvDetailActivity tvDetailActivity;
        ImageView imageView;
        TmdbMovie movie;
        TmdbMovie movie2;
        String backdropPath2;
        ImageView imageView2;
        Object objF;
        TvDetailActivity tvDetailActivity2;
        at0 at0Var2;
        sk0 sk0Var2;
        ArrayList arrayList;
        TmdbDetail tmdbDetail3;
        View view;
        View view2;
        View viewFindViewById;
        gr4 gr4Var;
        en1 en1Var;
        Integer seasons;
        int iIntValue;
        List listW0;
        int iIndexOf;
        int i;
        Object objZ2;
        TvDetailActivity tvDetailActivity3 = (TvDetailActivity) this.X;
        tk0 tk0Var = tk0.R;
        int i2 = this.U;
        int i3 = 1;
        qj0 qj0Var = null;
        try {
            try {
                if (i2 == 0) {
                    o56.d(obj);
                    sk0Var = (sk0) this.W;
                    at0VarA = l46.a(sk0Var, null, new gn4(tvDetailActivity3, qj0Var, i3), 3);
                    at0VarA2 = l46.a(sk0Var, null, new ul4(tvDetailActivity3, null), 3);
                    me4 me4Var = me4.a;
                    int i4 = tvDetailActivity3.y0;
                    String str = tvDetailActivity3.z0;
                    this.W = sk0Var;
                    this.S = at0VarA;
                    this.T = at0VarA2;
                    this.U = 1;
                    objZ2 = me4.z(i4, str, this);
                    if (objZ2 == tk0Var) {
                    }
                    return tk0Var;
                }
                if (i2 == 1) {
                    at0VarA2 = (at0) this.T;
                    at0VarA = (at0) this.S;
                    sk0Var = (sk0) this.W;
                    o56.d(obj);
                    objZ2 = obj;
                } else {
                    if (i2 == 2) {
                        at0 at0Var3 = (at0) this.T;
                        at0 at0Var4 = (at0) this.S;
                        sk0 sk0Var3 = (sk0) this.W;
                        o56.d(obj);
                        sk0Var = sk0Var3;
                        at0VarA = at0Var4;
                        at0VarA2 = at0Var3;
                        me4 me4Var2 = me4.a;
                        int i5 = tvDetailActivity3.y0;
                        String str2 = tvDetailActivity3.z0;
                        this.W = sk0Var;
                        this.S = at0VarA;
                        this.T = at0VarA2;
                        this.U = 3;
                        objZ = me4.z(i5, str2, this);
                        if (objZ == tk0Var) {
                            objA = (TmdbDetail) objZ;
                            if (objA instanceof dm3) {
                                objA = null;
                            }
                            tmdbDetail = (TmdbDetail) objA;
                            if (!tvDetailActivity3.isFinishing()) {
                                tvDetailActivity3.C0 = tmdbDetail;
                                tvDetailActivity3.S();
                                if (tmdbDetail != null) {
                                    imageView2 = tvDetailActivity3.r0;
                                    if (imageView2 != null) {
                                        xv1.q("backdrop");
                                        throw null;
                                    }
                                    if (imageView2.getDrawable() == null) {
                                        tvDetailActivity3.K(backdropPath2);
                                    }
                                }
                                if (tmdbDetail != null) {
                                    backdropPath = null;
                                } else {
                                    backdropPath = null;
                                }
                                if (backdropPath == null) {
                                    imageView = tvDetailActivity3.r0;
                                    if (imageView != null) {
                                        xv1.q("backdrop");
                                        throw null;
                                    }
                                    if (imageView.getDrawable() == null) {
                                        TvDetailActivity.z(tvDetailActivity3);
                                    }
                                }
                                this.W = sk0Var;
                                this.S = at0VarA2;
                                this.T = tmdbDetail;
                                this.V = tvDetailActivity3;
                                this.U = 4;
                                objL = at0VarA.L(this);
                                if (objL != tk0Var) {
                                    at0Var = at0VarA2;
                                    tmdbDetail2 = tmdbDetail;
                                    tvDetailActivity = tvDetailActivity3;
                                    tvDetailActivity.S0 = (Bitmap) objL;
                                    tvDetailActivity3.T0 = true;
                                    l33 l33Var = new l33(at0Var, null, 2);
                                    this.W = sk0Var;
                                    this.S = at0Var;
                                    this.T = tmdbDetail2;
                                    this.V = tvDetailActivity3;
                                    this.U = 5;
                                    objF = d96.f(1500L, l33Var, this);
                                    if (objF != tk0Var) {
                                        tvDetailActivity2 = tvDetailActivity3;
                                        at0Var2 = at0Var;
                                        sk0Var2 = sk0Var;
                                    }
                                }
                            }
                            return pu4.a;
                        }
                        return tk0Var;
                    }
                    if (i2 == 3) {
                        at0VarA2 = (at0) this.T;
                        at0VarA = (at0) this.S;
                        sk0Var = (sk0) this.W;
                        o56.d(obj);
                        objZ = obj;
                        objA = (TmdbDetail) objZ;
                        if (objA instanceof dm3) {
                            objA = null;
                        }
                        tmdbDetail = (TmdbDetail) objA;
                        if (!tvDetailActivity3.isFinishing() && !tvDetailActivity3.isDestroyed()) {
                            tvDetailActivity3.C0 = tmdbDetail;
                            tvDetailActivity3.S();
                            if (tmdbDetail != null && (movie2 = tmdbDetail.getMovie()) != null && (backdropPath2 = movie2.getBackdropPath()) != null) {
                                imageView2 = tvDetailActivity3.r0;
                                if (imageView2 != null) {
                                    xv1.q("backdrop");
                                    throw null;
                                }
                                if (imageView2.getDrawable() == null) {
                                    tvDetailActivity3.K(backdropPath2);
                                }
                            }
                            if (tmdbDetail != null || (movie = tmdbDetail.getMovie()) == null) {
                                backdropPath = null;
                            } else {
                                backdropPath = movie.getBackdropPath();
                            }
                            if (backdropPath == null && tvDetailActivity3.B0 == null) {
                                imageView = tvDetailActivity3.r0;
                                if (imageView != null) {
                                    xv1.q("backdrop");
                                    throw null;
                                }
                                if (imageView.getDrawable() == null) {
                                    TvDetailActivity.z(tvDetailActivity3);
                                }
                            }
                            this.W = sk0Var;
                            this.S = at0VarA2;
                            this.T = tmdbDetail;
                            this.V = tvDetailActivity3;
                            this.U = 4;
                            objL = at0VarA.L(this);
                            if (objL != tk0Var) {
                                at0Var = at0VarA2;
                                tmdbDetail2 = tmdbDetail;
                                tvDetailActivity = tvDetailActivity3;
                                tvDetailActivity.S0 = (Bitmap) objL;
                                tvDetailActivity3.T0 = true;
                                l33 l33Var2 = new l33(at0Var, null, 2);
                                this.W = sk0Var;
                                this.S = at0Var;
                                this.T = tmdbDetail2;
                                this.V = tvDetailActivity3;
                                this.U = 5;
                                objF = d96.f(1500L, l33Var2, this);
                                if (objF != tk0Var) {
                                    tvDetailActivity2 = tvDetailActivity3;
                                    at0Var2 = at0Var;
                                    sk0Var2 = sk0Var;
                                }
                            }
                            return tk0Var;
                        }
                        return pu4.a;
                    }
                    if (i2 == 4) {
                        tvDetailActivity = (TvDetailActivity) this.V;
                        TmdbDetail tmdbDetail4 = (TmdbDetail) this.T;
                        at0 at0Var5 = (at0) this.S;
                        sk0 sk0Var4 = (sk0) this.W;
                        o56.d(obj);
                        sk0Var = sk0Var4;
                        at0Var = at0Var5;
                        tmdbDetail2 = tmdbDetail4;
                        objL = obj;
                        tvDetailActivity.S0 = (Bitmap) objL;
                        tvDetailActivity3.T0 = true;
                        l33 l33Var3 = new l33(at0Var, null, 2);
                        this.W = sk0Var;
                        this.S = at0Var;
                        this.T = tmdbDetail2;
                        this.V = tvDetailActivity3;
                        this.U = 5;
                        objF = d96.f(1500L, l33Var3, this);
                        if (objF != tk0Var) {
                            tvDetailActivity2 = tvDetailActivity3;
                            at0Var2 = at0Var;
                            sk0Var2 = sk0Var;
                        }
                        return tk0Var;
                    }
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    TvDetailActivity tvDetailActivity4 = (TvDetailActivity) this.V;
                    TmdbDetail tmdbDetail5 = (TmdbDetail) this.T;
                    at0Var2 = (at0) this.S;
                    sk0Var2 = (sk0) this.W;
                    o56.d(obj);
                    tmdbDetail2 = tmdbDetail5;
                    tvDetailActivity2 = tvDetailActivity4;
                    objF = obj;
                }
                tvDetailActivity2.D0 = (tw1) objF;
                if (!tvDetailActivity3.isFinishing() && !tvDetailActivity3.isDestroyed()) {
                    arrayList = tvDetailActivity3.v0;
                    tmdbDetail3 = tvDetailActivity3.C0;
                    if (tmdbDetail3 != null) {
                        arrayList.clear();
                        tvDetailActivity3.H0 = -1;
                        if (xv1.a(tvDetailActivity3.z0, "tv")) {
                            seasons = tmdbDetail3.getSeasons();
                            if (seasons != null) {
                                iIntValue = seasons.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (iIntValue > 0) {
                                listW0 = ic0.w0(new mv1(1, iIntValue, 1));
                                if (!listW0.contains(Integer.valueOf(tvDetailActivity3.E0))) {
                                    tvDetailActivity3.E0 = q46.d(tvDetailActivity3.E0, 1, iIntValue);
                                }
                                tvDetailActivity3.G0 = tvDetailActivity3.E0;
                                yh3 yh3Var = new yh3();
                                String string = tvDetailActivity3.getString(R.string.tv_row_seasons);
                                xv1.e(string, "getString(...)");
                                yr4 yr4Var = new yr4(listW0, tvDetailActivity3.G0, new fp(tvDetailActivity3, yh3Var, listW0, 10));
                                iIndexOf = listW0.indexOf(Integer.valueOf(tvDetailActivity3.G0));
                                if (iIndexOf < 0) {
                                    i = 0;
                                } else {
                                    i = iIndexOf;
                                }
                                ln4 ln4Var = new ln4(string, yr4Var, R.dimen.tv_rail_height_chip, i, 8);
                                yh3Var.R = ln4Var;
                                arrayList.add(ln4Var);
                            }
                            tvDetailActivity3.H0 = arrayList.size();
                            String string2 = tvDetailActivity3.getString(R.string.tv_row_episodes);
                            xv1.e(string2, "getString(...)");
                            arrayList.add(new ln4(string2, new qn4(tvDetailActivity3.y0, tvDetailActivity3.G0, j21.R, null, false, uc4.W), R.dimen.tv_rail_height_episode, 0, 24));
                        }
                        if (!tmdbDetail3.getCast().isEmpty()) {
                            String string3 = tvDetailActivity3.getString(R.string.tv_row_cast);
                            xv1.e(string3, "getString(...)");
                            arrayList.add(new ln4(string3, new em4(tmdbDetail3.getCast(), new dn4(tvDetailActivity3, 1)), R.dimen.tv_rail_height_cast, 0, 24));
                        }
                        String string4 = tvDetailActivity3.getString(R.string.tv_row_similar);
                        xv1.e(string4, "getString(...)");
                        gr4Var = new gr4(string4, null, null, null, new ki(2, 11, null), 30);
                        String string5 = tvDetailActivity3.getString(R.string.tv_row_similar);
                        xv1.e(string5, "getString(...)");
                        arrayList.add(new ln4(string5, new rq4(gr4Var.f, pa6.b(tvDetailActivity3), null, new dn4(tvDetailActivity3, 2), new dn4(tvDetailActivity3, 3), 12), 0, 0, 20));
                        en1Var = tvDetailActivity3.w0;
                        if (en1Var == null) {
                            xv1.q("listAdapter");
                            throw null;
                        }
                        en1Var.notifyDataSetChanged();
                        l46.c(pi5.a(tvDetailActivity3), null, new le4(tvDetailActivity3, gr4Var, null, 3), 3);
                        if (xv1.a(tvDetailActivity3.z0, "tv")) {
                            tvDetailActivity3.L();
                        }
                    }
                    view = tvDetailActivity3.x0;
                    if (view != null) {
                        TvDetailActivity.w(tvDetailActivity3, view);
                    }
                    if (!tvDetailActivity3.U0) {
                        tvDetailActivity3.U0 = true;
                        view2 = tvDetailActivity3.x0;
                        if (view2 != null && (viewFindViewById = view2.findViewById(R.id.tvDetailCopy)) != null && !tvDetailActivity3.R0) {
                            tvDetailActivity3.R0 = true;
                            viewFindViewById.setAlpha(0.0f);
                            if (viewFindViewById.getAlpha() < 1.0f) {
                                viewFindViewById.animate().cancel();
                                viewFindViewById.animate().alpha(1.0f).setDuration(220L).start();
                            }
                        }
                    }
                    if (tvDetailActivity3.D0 == null) {
                        l46.c(sk0Var2, null, new ul4(at0Var2, tvDetailActivity3, null, 3), 3);
                    }
                    if (tmdbDetail2 == null && !wg0.b(tvDetailActivity3, new en4(tvDetailActivity3, 2))) {
                        String string6 = tvDetailActivity3.getString(R.string.detail_failed_load);
                        xv1.e(string6, "getString(...)");
                        String string7 = tvDetailActivity3.getString(R.string.retry);
                        xv1.e(string7, "getString(...)");
                        df6.r(tvDetailActivity3, string6, null, null, string7, new en4(tvDetailActivity3, 1), tvDetailActivity3.getString(R.string.dismiss), null, null, null, null, 3980);
                    }
                }
                return pu4.a;
                objA2 = (TmdbDetail) objZ2;
            } catch (Throwable th) {
                objA2 = o56.a(th);
            }
            if (objA2 instanceof dm3) {
                objA2 = null;
            }
            tmdbDetail = (TmdbDetail) objA2;
            if (tmdbDetail != null) {
                if (!tvDetailActivity3.isFinishing()) {
                    tvDetailActivity3.C0 = tmdbDetail;
                    tvDetailActivity3.S();
                    if (tmdbDetail != null) {
                        imageView2 = tvDetailActivity3.r0;
                        if (imageView2 != null) {
                            xv1.q("backdrop");
                            throw null;
                        }
                        if (imageView2.getDrawable() == null) {
                            tvDetailActivity3.K(backdropPath2);
                        }
                    }
                    if (tmdbDetail != null) {
                        backdropPath = null;
                    } else {
                        backdropPath = null;
                    }
                    if (backdropPath == null) {
                        imageView = tvDetailActivity3.r0;
                        if (imageView != null) {
                            xv1.q("backdrop");
                            throw null;
                        }
                        if (imageView.getDrawable() == null) {
                            TvDetailActivity.z(tvDetailActivity3);
                        }
                    }
                    this.W = sk0Var;
                    this.S = at0VarA2;
                    this.T = tmdbDetail;
                    this.V = tvDetailActivity3;
                    this.U = 4;
                    objL = at0VarA.L(this);
                    if (objL != tk0Var) {
                        at0Var = at0VarA2;
                        tmdbDetail2 = tmdbDetail;
                        tvDetailActivity = tvDetailActivity3;
                        tvDetailActivity.S0 = (Bitmap) objL;
                        tvDetailActivity3.T0 = true;
                        l33 l33Var4 = new l33(at0Var, null, 2);
                        this.W = sk0Var;
                        this.S = at0Var;
                        this.T = tmdbDetail2;
                        this.V = tvDetailActivity3;
                        this.U = 5;
                        objF = d96.f(1500L, l33Var4, this);
                        if (objF != tk0Var) {
                            tvDetailActivity2 = tvDetailActivity3;
                            at0Var2 = at0Var;
                            sk0Var2 = sk0Var;
                            tvDetailActivity2.D0 = (tw1) objF;
                            if (!tvDetailActivity3.isFinishing()) {
                                arrayList = tvDetailActivity3.v0;
                                tmdbDetail3 = tvDetailActivity3.C0;
                                if (tmdbDetail3 != null) {
                                    arrayList.clear();
                                    tvDetailActivity3.H0 = -1;
                                    if (xv1.a(tvDetailActivity3.z0, "tv")) {
                                        seasons = tmdbDetail3.getSeasons();
                                        if (seasons != null) {
                                            iIntValue = seasons.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        if (iIntValue > 0) {
                                            listW0 = ic0.w0(new mv1(1, iIntValue, 1));
                                            if (!listW0.contains(Integer.valueOf(tvDetailActivity3.E0))) {
                                                tvDetailActivity3.E0 = q46.d(tvDetailActivity3.E0, 1, iIntValue);
                                            }
                                            tvDetailActivity3.G0 = tvDetailActivity3.E0;
                                            yh3 yh3Var2 = new yh3();
                                            String string8 = tvDetailActivity3.getString(R.string.tv_row_seasons);
                                            xv1.e(string8, "getString(...)");
                                            yr4 yr4Var2 = new yr4(listW0, tvDetailActivity3.G0, new fp(tvDetailActivity3, yh3Var2, listW0, 10));
                                            iIndexOf = listW0.indexOf(Integer.valueOf(tvDetailActivity3.G0));
                                            if (iIndexOf < 0) {
                                                i = 0;
                                            } else {
                                                i = iIndexOf;
                                            }
                                            ln4 ln4Var2 = new ln4(string8, yr4Var2, R.dimen.tv_rail_height_chip, i, 8);
                                            yh3Var2.R = ln4Var2;
                                            arrayList.add(ln4Var2);
                                        }
                                        tvDetailActivity3.H0 = arrayList.size();
                                        String string9 = tvDetailActivity3.getString(R.string.tv_row_episodes);
                                        xv1.e(string9, "getString(...)");
                                        arrayList.add(new ln4(string9, new qn4(tvDetailActivity3.y0, tvDetailActivity3.G0, j21.R, null, false, uc4.W), R.dimen.tv_rail_height_episode, 0, 24));
                                    }
                                    if (!tmdbDetail3.getCast().isEmpty()) {
                                        String string10 = tvDetailActivity3.getString(R.string.tv_row_cast);
                                        xv1.e(string10, "getString(...)");
                                        arrayList.add(new ln4(string10, new em4(tmdbDetail3.getCast(), new dn4(tvDetailActivity3, 1)), R.dimen.tv_rail_height_cast, 0, 24));
                                    }
                                    String string11 = tvDetailActivity3.getString(R.string.tv_row_similar);
                                    xv1.e(string11, "getString(...)");
                                    gr4Var = new gr4(string11, null, null, null, new ki(2, 11, null), 30);
                                    String string12 = tvDetailActivity3.getString(R.string.tv_row_similar);
                                    xv1.e(string12, "getString(...)");
                                    arrayList.add(new ln4(string12, new rq4(gr4Var.f, pa6.b(tvDetailActivity3), null, new dn4(tvDetailActivity3, 2), new dn4(tvDetailActivity3, 3), 12), 0, 0, 20));
                                    en1Var = tvDetailActivity3.w0;
                                    if (en1Var == null) {
                                        xv1.q("listAdapter");
                                        throw null;
                                    }
                                    en1Var.notifyDataSetChanged();
                                    l46.c(pi5.a(tvDetailActivity3), null, new le4(tvDetailActivity3, gr4Var, null, 3), 3);
                                    if (xv1.a(tvDetailActivity3.z0, "tv")) {
                                        tvDetailActivity3.L();
                                    }
                                }
                                view = tvDetailActivity3.x0;
                                if (view != null) {
                                    TvDetailActivity.w(tvDetailActivity3, view);
                                }
                                if (!tvDetailActivity3.U0) {
                                    tvDetailActivity3.U0 = true;
                                    view2 = tvDetailActivity3.x0;
                                    if (view2 != null) {
                                        tvDetailActivity3.R0 = true;
                                        viewFindViewById.setAlpha(0.0f);
                                        if (viewFindViewById.getAlpha() < 1.0f) {
                                            viewFindViewById.animate().cancel();
                                            viewFindViewById.animate().alpha(1.0f).setDuration(220L).start();
                                        }
                                    }
                                }
                                if (tvDetailActivity3.D0 == null) {
                                    l46.c(sk0Var2, null, new ul4(at0Var2, tvDetailActivity3, null, 3), 3);
                                }
                                if (tmdbDetail2 == null) {
                                    String string13 = tvDetailActivity3.getString(R.string.detail_failed_load);
                                    xv1.e(string13, "getString(...)");
                                    String string14 = tvDetailActivity3.getString(R.string.retry);
                                    xv1.e(string14, "getString(...)");
                                    df6.r(tvDetailActivity3, string13, null, null, string14, new en4(tvDetailActivity3, 1), tvDetailActivity3.getString(R.string.dismiss), null, null, null, null, 3980);
                                }
                            }
                        }
                    }
                }
                return pu4.a;
            }
            this.W = sk0Var;
            this.S = at0VarA;
            this.T = at0VarA2;
            this.U = 2;
            if (x86.a(600L, this) != tk0Var) {
                me4 me4Var3 = me4.a;
                int i6 = tvDetailActivity3.y0;
                String str3 = tvDetailActivity3.z0;
                this.W = sk0Var;
                this.S = at0VarA;
                this.T = at0VarA2;
                this.U = 3;
                objZ = me4.z(i6, str3, this);
                if (objZ == tk0Var) {
                    objA = (TmdbDetail) objZ;
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    tmdbDetail = (TmdbDetail) objA;
                    if (!tvDetailActivity3.isFinishing()) {
                        tvDetailActivity3.C0 = tmdbDetail;
                        tvDetailActivity3.S();
                        if (tmdbDetail != null) {
                            imageView2 = tvDetailActivity3.r0;
                            if (imageView2 != null) {
                                xv1.q("backdrop");
                                throw null;
                            }
                            if (imageView2.getDrawable() == null) {
                                tvDetailActivity3.K(backdropPath2);
                            }
                        }
                        if (tmdbDetail != null) {
                            backdropPath = null;
                        } else {
                            backdropPath = null;
                        }
                        if (backdropPath == null) {
                            imageView = tvDetailActivity3.r0;
                            if (imageView != null) {
                                xv1.q("backdrop");
                                throw null;
                            }
                            if (imageView.getDrawable() == null) {
                                TvDetailActivity.z(tvDetailActivity3);
                            }
                        }
                        this.W = sk0Var;
                        this.S = at0VarA2;
                        this.T = tmdbDetail;
                        this.V = tvDetailActivity3;
                        this.U = 4;
                        objL = at0VarA.L(this);
                        if (objL != tk0Var) {
                            at0Var = at0VarA2;
                            tmdbDetail2 = tmdbDetail;
                            tvDetailActivity = tvDetailActivity3;
                            tvDetailActivity.S0 = (Bitmap) objL;
                            tvDetailActivity3.T0 = true;
                            l33 l33Var5 = new l33(at0Var, null, 2);
                            this.W = sk0Var;
                            this.S = at0Var;
                            this.T = tmdbDetail2;
                            this.V = tvDetailActivity3;
                            this.U = 5;
                            objF = d96.f(1500L, l33Var5, this);
                            if (objF != tk0Var) {
                                tvDetailActivity2 = tvDetailActivity3;
                                at0Var2 = at0Var;
                                sk0Var2 = sk0Var;
                                tvDetailActivity2.D0 = (tw1) objF;
                                if (!tvDetailActivity3.isFinishing()) {
                                    arrayList = tvDetailActivity3.v0;
                                    tmdbDetail3 = tvDetailActivity3.C0;
                                    if (tmdbDetail3 != null) {
                                        arrayList.clear();
                                        tvDetailActivity3.H0 = -1;
                                        if (xv1.a(tvDetailActivity3.z0, "tv")) {
                                            seasons = tmdbDetail3.getSeasons();
                                            if (seasons != null) {
                                                iIntValue = seasons.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                            if (iIntValue > 0) {
                                                listW0 = ic0.w0(new mv1(1, iIntValue, 1));
                                                if (!listW0.contains(Integer.valueOf(tvDetailActivity3.E0))) {
                                                    tvDetailActivity3.E0 = q46.d(tvDetailActivity3.E0, 1, iIntValue);
                                                }
                                                tvDetailActivity3.G0 = tvDetailActivity3.E0;
                                                yh3 yh3Var3 = new yh3();
                                                String string15 = tvDetailActivity3.getString(R.string.tv_row_seasons);
                                                xv1.e(string15, "getString(...)");
                                                yr4 yr4Var3 = new yr4(listW0, tvDetailActivity3.G0, new fp(tvDetailActivity3, yh3Var3, listW0, 10));
                                                iIndexOf = listW0.indexOf(Integer.valueOf(tvDetailActivity3.G0));
                                                if (iIndexOf < 0) {
                                                    i = 0;
                                                } else {
                                                    i = iIndexOf;
                                                }
                                                ln4 ln4Var3 = new ln4(string15, yr4Var3, R.dimen.tv_rail_height_chip, i, 8);
                                                yh3Var3.R = ln4Var3;
                                                arrayList.add(ln4Var3);
                                            }
                                            tvDetailActivity3.H0 = arrayList.size();
                                            String string16 = tvDetailActivity3.getString(R.string.tv_row_episodes);
                                            xv1.e(string16, "getString(...)");
                                            arrayList.add(new ln4(string16, new qn4(tvDetailActivity3.y0, tvDetailActivity3.G0, j21.R, null, false, uc4.W), R.dimen.tv_rail_height_episode, 0, 24));
                                        }
                                        if (!tmdbDetail3.getCast().isEmpty()) {
                                            String string17 = tvDetailActivity3.getString(R.string.tv_row_cast);
                                            xv1.e(string17, "getString(...)");
                                            arrayList.add(new ln4(string17, new em4(tmdbDetail3.getCast(), new dn4(tvDetailActivity3, 1)), R.dimen.tv_rail_height_cast, 0, 24));
                                        }
                                        String string18 = tvDetailActivity3.getString(R.string.tv_row_similar);
                                        xv1.e(string18, "getString(...)");
                                        gr4Var = new gr4(string18, null, null, null, new ki(2, 11, null), 30);
                                        String string19 = tvDetailActivity3.getString(R.string.tv_row_similar);
                                        xv1.e(string19, "getString(...)");
                                        arrayList.add(new ln4(string19, new rq4(gr4Var.f, pa6.b(tvDetailActivity3), null, new dn4(tvDetailActivity3, 2), new dn4(tvDetailActivity3, 3), 12), 0, 0, 20));
                                        en1Var = tvDetailActivity3.w0;
                                        if (en1Var == null) {
                                            xv1.q("listAdapter");
                                            throw null;
                                        }
                                        en1Var.notifyDataSetChanged();
                                        l46.c(pi5.a(tvDetailActivity3), null, new le4(tvDetailActivity3, gr4Var, null, 3), 3);
                                        if (xv1.a(tvDetailActivity3.z0, "tv")) {
                                            tvDetailActivity3.L();
                                        }
                                    }
                                    view = tvDetailActivity3.x0;
                                    if (view != null) {
                                        TvDetailActivity.w(tvDetailActivity3, view);
                                    }
                                    if (!tvDetailActivity3.U0) {
                                        tvDetailActivity3.U0 = true;
                                        view2 = tvDetailActivity3.x0;
                                        if (view2 != null) {
                                            tvDetailActivity3.R0 = true;
                                            viewFindViewById.setAlpha(0.0f);
                                            if (viewFindViewById.getAlpha() < 1.0f) {
                                                viewFindViewById.animate().cancel();
                                                viewFindViewById.animate().alpha(1.0f).setDuration(220L).start();
                                            }
                                        }
                                    }
                                    if (tvDetailActivity3.D0 == null) {
                                        l46.c(sk0Var2, null, new ul4(at0Var2, tvDetailActivity3, null, 3), 3);
                                    }
                                    if (tmdbDetail2 == null) {
                                        String string110 = tvDetailActivity3.getString(R.string.detail_failed_load);
                                        xv1.e(string110, "getString(...)");
                                        String string111 = tvDetailActivity3.getString(R.string.retry);
                                        xv1.e(string111, "getString(...)");
                                        df6.r(tvDetailActivity3, string110, null, null, string111, new en4(tvDetailActivity3, 1), tvDetailActivity3.getString(R.string.dismiss), null, null, null, null, 3980);
                                    }
                                }
                            }
                        }
                    }
                    return pu4.a;
                }
            }
        } catch (Throwable th2) {
            objA = o56.a(th2);
        }
        return tk0Var;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [rf1, v54] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        int i = this.R;
        Object obj2 = this.X;
        switch (i) {
            case 0:
                return new n3((String) this.S, (String) this.T, (AccountActivity) this.V, (Dialog) this.W, (qi4) obj2, qj0Var);
            case 1:
                return new n3((String) this.S, (Integer) this.V, (String) this.T, (Integer) this.W, this.U, (String) obj2, qj0Var);
            case 2:
                return new n3((TmdbMovie) this.T, (BrowseActivity) this.V, (String) this.S, (ImageView) this.W, (TextView) obj2, qj0Var);
            case 3:
                return new n3((qw2) this.V, (ArrayList) this.W, (PlayerActivity) obj2, this.U, (String) this.S, (String) this.T, qj0Var);
            case 4:
                return new n3((RegisterActivity) obj2, (String) this.S, (String) this.T, qj0Var, 4);
            case 5:
                f32 f32Var = (f32) this.V;
                r22 r22Var = r22.R;
                return new n3(f32Var, (sk0) this.W, (v54) obj2, qj0Var);
            case 6:
                return new n3((Context) obj2, (String) this.T, qj0Var);
            case 7:
                n3 n3Var = new n3((fc4) obj2, (String) this.S, qj0Var);
                n3Var.W = obj;
                return n3Var;
            case 8:
                return new n3((TvAccountActivity) obj2, (String) this.S, (String) this.T, qj0Var, 8);
            case 9:
                n3 n3Var2 = new n3((TvDetailActivity) obj2, qj0Var);
                n3Var2.W = obj;
                return n3Var2;
            case 10:
                n3 n3Var3 = new n3((TvHomeActivity) this.T, (TmdbMovie) this.V, (Integer) this.W, (Integer) obj2, qj0Var, 10);
                n3Var3.S = obj;
                return n3Var3;
            default:
                n3 n3Var4 = new n3((zc) this.T, (iv4) this.V, (ProgressBar) this.W, (k9) obj2, qj0Var, 11);
                n3Var4.S = obj;
                return n3Var4;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((n3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 1:
                return ((n3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 2:
                return ((n3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 3:
                n3 n3Var = (n3) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                n3Var.invokeSuspend(pu4Var);
                return pu4Var;
            case 4:
                return ((n3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 5:
                return ((n3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 6:
                return ((n3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 7:
                return ((n3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 8:
                return ((n3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 9:
                return ((n3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 10:
                return ((n3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            default:
                return ((n3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:181:0x0422 A[Catch: all -> 0x03bf, TRY_LEAVE, TryCatch #6 {all -> 0x03bf, blocks: (B:162:0x03b5, B:179:0x041e, B:181:0x0422), top: B:356:0x03b5 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:212:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:218:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:221:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:389:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0190  */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0572, code lost:
    
        if (r1 == r12) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0216, code lost:
    
        if (r1 == r12) goto L98;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v3, types: [rf1, v54] */
    /* JADX WARN: Type inference failed for: r3v46, types: [dm3] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v49, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [qj0] */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n3(zc zcVar, String str, String str2, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.X = zcVar;
        this.S = str;
        this.T = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n3(f32 f32Var, sk0 sk0Var, rf1 rf1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 5;
        r22 r22Var = r22.R;
        this.V = f32Var;
        this.W = sk0Var;
        this.X = (v54) rf1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(qw2 qw2Var, ArrayList arrayList, PlayerActivity playerActivity, int i, String str, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 3;
        this.V = qw2Var;
        this.W = arrayList;
        this.X = playerActivity;
        this.U = i;
        this.S = str;
        this.T = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(fc4 fc4Var, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 7;
        this.X = fc4Var;
        this.S = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(Context context, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 6;
        this.X = context;
        this.T = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(String str, Integer num, String str2, Integer num2, int i, String str3, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 1;
        this.S = str;
        this.V = num;
        this.T = str2;
        this.W = num2;
        this.U = i;
        this.X = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(String str, String str2, AccountActivity accountActivity, Dialog dialog, qi4 qi4Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 0;
        this.S = str;
        this.T = str2;
        this.V = accountActivity;
        this.W = dialog;
        this.X = qi4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(TmdbMovie tmdbMovie, BrowseActivity browseActivity, String str, ImageView imageView, TextView textView, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 2;
        this.T = tmdbMovie;
        this.V = browseActivity;
        this.S = str;
        this.W = imageView;
        this.X = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(TvDetailActivity tvDetailActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 9;
        this.X = tvDetailActivity;
    }
}

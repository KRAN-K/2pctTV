package com.streamflixreborn.streamflix.providers;

import android.util.Log;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.bq1;
import defpackage.c24;
import defpackage.cq1;
import defpackage.jw0;
import defpackage.kc0;
import defpackage.l46;
import defpackage.o56;
import defpackage.pu4;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.qx1;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.v54;
import defpackage.xv1;
import defpackage.zq0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getCuevanaFastApiHome$2$episodes$1", f = "CuevanaEuProvider.kt", l = {1569}, m = "invokeSuspend")
public final class CuevanaEuProvider$getCuevanaFastApiHome$2$episodes$1 extends v54 implements rf1 {
    Object L$0;
    int label;

    public CuevanaEuProvider$getCuevanaFastApiHome$2$episodes$1(qj0<? super CuevanaEuProvider$getCuevanaFastApiHome$2$episodes$1> qj0Var) {
        super(2, qj0Var);
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new CuevanaEuProvider$getCuevanaFastApiHome$2$episodes$1(qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super Category> qj0Var) {
        return ((CuevanaEuProvider$getCuevanaFastApiHome$2$episodes$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        String str;
        cq1 cq1VarC;
        Object data;
        CuevanaEuProvider.FastApiEpisodeListData fastApiEpisodeListData;
        List<CuevanaEuProvider.FastApiEpisodeSummary> posts;
        tk0 tk0Var = tk0.R;
        int i = this.label;
        if (i == 0) {
            o56.d(obj);
            CuevanaEuProvider cuevanaEuProvider = CuevanaEuProvider.INSTANCE;
            Map mapE = q82.e(new qw2(TMDb3.Params.Key.PAGE, "1"), new qw2("postType", "episodes"), new qw2("postsPerPage", "20"));
            try {
                String str2 = cuevanaEuProvider.getBaseUrl() + "/wp-api/v1";
                xv1.f(str2, "<this>");
                try {
                    bq1 bq1Var = new bq1();
                    bq1Var.f(null, str2);
                    cq1VarC = bq1Var.c();
                } catch (IllegalArgumentException unused) {
                    cq1VarC = null;
                }
                if (cq1VarC == null) {
                    data = null;
                } else {
                    bq1 bq1VarF = cq1VarC.f();
                    bq1VarF.a(c24.u0("/sliders/episodes", '/'));
                    for (Map.Entry entry : mapE.entrySet()) {
                        bq1VarF.b((String) entry.getKey(), (String) entry.getValue());
                    }
                    cq1 cq1VarC2 = bq1VarF.c();
                    zq0 zq0Var = jw0.b;
                    CuevanaEuProvider$getFastApi$body$1 cuevanaEuProvider$getFastApi$body$1 = new CuevanaEuProvider$getFastApi$body$1(cq1VarC2, null);
                    this.L$0 = "/sliders/episodes";
                    this.label = 1;
                    obj = l46.g(zq0Var, cuevanaEuProvider$getFastApi$body$1, this);
                    if (obj == tk0Var) {
                        return tk0Var;
                    }
                    str = "/sliders/episodes";
                }
            } catch (Exception e) {
                e = e;
                str = "/sliders/episodes";
                Log.e("CuevanaEuProvider", sc0.g("getFastApi error for ", str, ": ", e.getMessage()), e);
            }
            fastApiEpisodeListData = (CuevanaEuProvider.FastApiEpisodeListData) data;
            if (fastApiEpisodeListData == null && (posts = fastApiEpisodeListData.getPosts()) != null) {
                CuevanaEuProvider cuevanaEuProvider2 = CuevanaEuProvider.INSTANCE;
                ArrayList arrayList = new ArrayList(kc0.B(posts, 10));
                Iterator<T> it = posts.iterator();
                while (it.hasNext()) {
                    arrayList.add(cuevanaEuProvider2.fastApiEpisodeToHomeEpisode((CuevanaEuProvider.FastApiEpisodeSummary) it.next()));
                }
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    return new Category("Episodios", arrayList);
                }
                return null;
            }
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = (String) this.L$0;
        try {
            o56.d(obj);
        } catch (Exception e2) {
            e = e2;
            Log.e("CuevanaEuProvider", sc0.g("getFastApi error for ", str, ": ", e.getMessage()), e);
        }
        String str3 = (String) obj;
        if (str3 == null) {
            data = null;
        } else {
            qx1 qx1Var = CuevanaEuProvider.json;
            qx1Var.getClass();
            data = ((CuevanaEuProvider.FastApiEnvelope) qx1Var.a(CuevanaEuProvider.FastApiEnvelope.Companion.serializer(CuevanaEuProvider.FastApiEpisodeListData.Companion.serializer()), str3)).getData();
        }
        fastApiEpisodeListData = (CuevanaEuProvider.FastApiEpisodeListData) data;
        return fastApiEpisodeListData == null ? null : null;
    }
}

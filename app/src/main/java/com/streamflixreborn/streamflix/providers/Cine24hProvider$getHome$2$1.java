package com.streamflixreborn.streamflix.providers;

import android.util.Log;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.TvShow;
import defpackage.at0;
import defpackage.bt0;
import defpackage.bx0;
import defpackage.ic0;
import defpackage.l46;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.v54;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider$getHome$2$1", f = "Cine24hProvider.kt", l = {86, 95, 98}, m = "invokeSuspend")
public final class Cine24hProvider$getHome$2$1 extends v54 implements rf1 {
    final /* synthetic */ List<Category> $categories;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cine24hProvider$getHome$2$1(List<Category> list, qj0<? super Cine24hProvider$getHome$2$1> qj0Var) {
        super(2, qj0Var);
        this.$categories = list;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        Cine24hProvider$getHome$2$1 cine24hProvider$getHome$2$1 = new Cine24hProvider$getHome$2$1(this.$categories, qj0Var);
        cine24hProvider$getHome$2$1.L$0 = obj;
        return cine24hProvider$getHome$2$1;
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<Object> qj0Var) {
        return ((Cine24hProvider$getHome$2$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0140 A[Catch: Exception -> 0x001d, TryCatch #0 {Exception -> 0x001d, blocks: (B:8:0x0016, B:56:0x016e, B:57:0x017d, B:59:0x0183, B:61:0x018b, B:62:0x018f, B:64:0x0195, B:65:0x01a1, B:15:0x0030, B:43:0x012b, B:44:0x013a, B:46:0x0140, B:48:0x0148, B:49:0x014c, B:51:0x0152, B:52:0x015e, B:18:0x0040, B:24:0x0077, B:25:0x0088, B:27:0x008e, B:29:0x0098, B:35:0x00fb, B:30:0x00c5, B:32:0x00c9, B:36:0x00ff, B:38:0x010b, B:39:0x0117, B:21:0x004e), top: B:69:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0152 A[Catch: Exception -> 0x001d, TryCatch #0 {Exception -> 0x001d, blocks: (B:8:0x0016, B:56:0x016e, B:57:0x017d, B:59:0x0183, B:61:0x018b, B:62:0x018f, B:64:0x0195, B:65:0x01a1, B:15:0x0030, B:43:0x012b, B:44:0x013a, B:46:0x0140, B:48:0x0148, B:49:0x014c, B:51:0x0152, B:52:0x015e, B:18:0x0040, B:24:0x0077, B:25:0x0088, B:27:0x008e, B:29:0x0098, B:35:0x00fb, B:30:0x00c5, B:32:0x00c9, B:36:0x00ff, B:38:0x010b, B:39:0x0117, B:21:0x004e), top: B:69:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:55:0x016d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0183 A[Catch: Exception -> 0x001d, TryCatch #0 {Exception -> 0x001d, blocks: (B:8:0x0016, B:56:0x016e, B:57:0x017d, B:59:0x0183, B:61:0x018b, B:62:0x018f, B:64:0x0195, B:65:0x01a1, B:15:0x0030, B:43:0x012b, B:44:0x013a, B:46:0x0140, B:48:0x0148, B:49:0x014c, B:51:0x0152, B:52:0x015e, B:18:0x0040, B:24:0x0077, B:25:0x0088, B:27:0x008e, B:29:0x0098, B:35:0x00fb, B:30:0x00c5, B:32:0x00c9, B:36:0x00ff, B:38:0x010b, B:39:0x0117, B:21:0x004e), top: B:69:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0195 A[Catch: Exception -> 0x001d, TryCatch #0 {Exception -> 0x001d, blocks: (B:8:0x0016, B:56:0x016e, B:57:0x017d, B:59:0x0183, B:61:0x018b, B:62:0x018f, B:64:0x0195, B:65:0x01a1, B:15:0x0030, B:43:0x012b, B:44:0x013a, B:46:0x0140, B:48:0x0148, B:49:0x014c, B:51:0x0152, B:52:0x015e, B:18:0x0040, B:24:0x0077, B:25:0x0088, B:27:0x008e, B:29:0x0098, B:35:0x00fb, B:30:0x00c5, B:32:0x00c9, B:36:0x00ff, B:38:0x010b, B:39:0x0117, B:21:0x004e), top: B:69:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:72:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x013a A[SYNTHETIC] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws Throwable {
        at0 at0VarA;
        at0 at0VarA2;
        Object objT;
        Object objL;
        at0 at0Var;
        Cine24hProvider cine24hProvider;
        ArrayList arrayList;
        Cine24hProvider cine24hProvider2;
        Object objL2;
        Cine24hProvider cine24hProvider3;
        ArrayList arrayList2;
        tk0 tk0Var = tk0.R;
        int i = this.label;
        try {
            if (i == 0) {
                o56.d(obj);
                sk0 sk0Var = (sk0) this.L$0;
                bt0 bt0VarA = l46.a(sk0Var, null, new Cine24hProvider$getHome$2$1$bannerAsync$1(null), 3);
                at0VarA = l46.a(sk0Var, null, new Cine24hProvider$getHome$2$1$moviesAsync$1(null), 3);
                at0VarA2 = l46.a(sk0Var, null, new Cine24hProvider$getHome$2$1$tvAsync$1(null), 3);
                this.L$0 = at0VarA;
                this.L$1 = at0VarA2;
                this.label = 1;
                objT = bt0VarA.t(this);
                if (objT == tk0Var) {
                }
                return tk0Var;
            }
            if (i == 1) {
                at0VarA2 = (at0) this.L$1;
                at0 at0Var2 = (at0) this.L$0;
                o56.d(obj);
                at0VarA = at0Var2;
                objT = obj;
            } else {
                if (i == 2) {
                    cine24hProvider = (Cine24hProvider) this.L$1;
                    at0 at0Var3 = (at0) this.L$0;
                    o56.d(obj);
                    at0Var = at0Var3;
                    objL = obj;
                    List shows = cine24hProvider.parseShows((bx0) objL);
                    arrayList = new ArrayList();
                    for (Object obj2 : shows) {
                        if (obj2 instanceof Movie) {
                            arrayList.add(obj2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        this.$categories.add(new Category("Estrenos de Películas", arrayList));
                    }
                    cine24hProvider2 = Cine24hProvider.INSTANCE;
                    this.L$0 = cine24hProvider2;
                    this.L$1 = null;
                    this.label = 3;
                    objL2 = at0Var.L(this);
                    if (objL2 != tk0Var) {
                        cine24hProvider3 = cine24hProvider2;
                    }
                    return tk0Var;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cine24hProvider3 = (Cine24hProvider) this.L$0;
                o56.d(obj);
                objL2 = obj;
            }
            List shows2 = cine24hProvider3.parseShows((bx0) objL2);
            arrayList2 = new ArrayList();
            for (Object obj3 : shows2) {
                if (obj3 instanceof TvShow) {
                    arrayList2.add(obj3);
                }
            }
            if (!arrayList2.isEmpty()) {
                this.$categories.add(new Category("Estrenos de Series", arrayList2));
            }
            return pu4.a;
            List<AppAdapter.Item> shows3 = Cine24hProvider.INSTANCE.parseShows((bx0) objT);
            ArrayList arrayList3 = new ArrayList();
            for (AppAdapter.Item item : shows3) {
                AppAdapter.Item itemCopy$default = item instanceof Movie ? Movie.copy$default((Movie) item, null, null, null, null, null, null, null, null, null, ((Movie) item).getPoster(), null, null, null, null, null, false, 64767, null) : item instanceof TvShow ? TvShow.copy$default((TvShow) item, null, null, null, null, null, null, null, null, null, ((TvShow) item).getPoster(), null, null, null, null, null, null, false, 130303, null) : null;
                if (itemCopy$default != null) {
                    arrayList3.add(itemCopy$default);
                }
            }
            List listP0 = ic0.p0(arrayList3, 10);
            if (!listP0.isEmpty()) {
                this.$categories.add(new Category("", listP0));
            }
            Cine24hProvider cine24hProvider4 = Cine24hProvider.INSTANCE;
            this.L$0 = at0VarA2;
            this.L$1 = cine24hProvider4;
            this.label = 2;
            objL = at0VarA.L(this);
            if (objL != tk0Var) {
                at0Var = at0VarA2;
                cine24hProvider = cine24hProvider4;
                List shows4 = cine24hProvider.parseShows((bx0) objL);
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    if (obj2 instanceof Movie) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.$categories.add(new Category("Estrenos de Películas", arrayList));
                }
                cine24hProvider2 = Cine24hProvider.INSTANCE;
                this.L$0 = cine24hProvider2;
                this.L$1 = null;
                this.label = 3;
                objL2 = at0Var.L(this);
                if (objL2 != tk0Var) {
                    cine24hProvider3 = cine24hProvider2;
                    List shows5 = cine24hProvider3.parseShows((bx0) objL2);
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                        if (obj3 instanceof TvShow) {
                            arrayList2.add(obj3);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        this.$categories.add(new Category("Estrenos de Series", arrayList2));
                    }
                    return pu4.a;
                }
            }
            return tk0Var;
        } catch (Exception e) {
            return new Integer(Log.e("Cine24hBypass", "[Provider] Error loading home", e));
        }
    }
}

package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.Season;
import defpackage.d76;
import defpackage.ic0;
import defpackage.kc0;
import defpackage.l46;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.tw1;
import defpackage.v54;
import defpackage.x26;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getTvShow$seasons$2$1", f = "FilmyOnlineCcProvider.kt", l = {232}, m = "invokeSuspend")
public final class FilmyOnlineCcProvider$getTvShow$seasons$2$1 extends v54 implements rf1 {
    final /* synthetic */ FilmyOnlineCcProvider.ParsedId $parsed;
    final /* synthetic */ List<tw1> $seasonObjects;
    final /* synthetic */ tw1 $title;
    final /* synthetic */ String $titleSlug;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FilmyOnlineCcProvider$getTvShow$seasons$2$1(List<? extends tw1> list, FilmyOnlineCcProvider.ParsedId parsedId, String str, tw1 tw1Var, qj0<? super FilmyOnlineCcProvider$getTvShow$seasons$2$1> qj0Var) {
        super(2, qj0Var);
        this.$seasonObjects = list;
        this.$parsed = parsedId;
        this.$titleSlug = str;
        this.$title = tw1Var;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        FilmyOnlineCcProvider$getTvShow$seasons$2$1 filmyOnlineCcProvider$getTvShow$seasons$2$1 = new FilmyOnlineCcProvider$getTvShow$seasons$2$1(this.$seasonObjects, this.$parsed, this.$titleSlug, this.$title, qj0Var);
        filmyOnlineCcProvider$getTvShow$seasons$2$1.L$0 = obj;
        return filmyOnlineCcProvider$getTvShow$seasons$2$1;
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super List<Season>> qj0Var) {
        return ((FilmyOnlineCcProvider$getTvShow$seasons$2$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.label;
        if (i == 0) {
            o56.d(obj);
            sk0 sk0Var = (sk0) this.L$0;
            List<tw1> list = this.$seasonObjects;
            FilmyOnlineCcProvider.ParsedId parsedId = this.$parsed;
            String str = this.$titleSlug;
            tw1 tw1Var = this.$title;
            ArrayList arrayList = new ArrayList(kc0.B(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(l46.a(sk0Var, null, new FilmyOnlineCcProvider$getTvShow$seasons$2$1$1$1((tw1) it.next(), parsedId, str, tw1Var, null), 3));
            }
            this.label = 1;
            obj = x26.c(arrayList, this);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getTvShow$seasons$2$1$invokeSuspend$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
            }
        }, ic0.S((Iterable) obj));
    }
}

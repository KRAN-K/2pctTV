package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.tk0;
import defpackage.v54;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getVideo$link$1", f = "AnimeWorldProvider.kt", l = {678}, m = "invokeSuspend")
public final class AnimeWorldProvider$getVideo$link$1 extends v54 implements rf1 {
    final /* synthetic */ Video.Server $server;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimeWorldProvider$getVideo$link$1(Video.Server server, qj0<? super AnimeWorldProvider$getVideo$link$1> qj0Var) {
        super(2, qj0Var);
        this.$server = server;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        AnimeWorldProvider$getVideo$link$1 animeWorldProvider$getVideo$link$1 = new AnimeWorldProvider$getVideo$link$1(this.$server, qj0Var);
        animeWorldProvider$getVideo$link$1.L$0 = obj;
        return animeWorldProvider$getVideo$link$1;
    }

    @Override // defpackage.rf1
    public final Object invoke(AnimeWorldProvider.AnimeWorldService animeWorldService, qj0<? super AnimeWorldProvider.AnimeWorldService.Link> qj0Var) {
        return ((AnimeWorldProvider$getVideo$link$1) create(animeWorldService, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return obj;
        }
        o56.d(obj);
        AnimeWorldProvider.AnimeWorldService animeWorldService = (AnimeWorldProvider.AnimeWorldService) this.L$0;
        String id = this.$server.getId();
        Integer num = new Integer(0);
        this.label = 1;
        Object link = animeWorldService.getLink(id, num, this);
        return link == tk0Var ? tk0Var : link;
    }
}

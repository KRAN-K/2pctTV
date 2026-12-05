package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.adapters.AppAdapter;
import defpackage.df1;
import defpackage.dg1;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class AnimeOnlineNinjaProvider$parseHomeModules$1$items$4 extends dg1 implements df1 {
    public AnimeOnlineNinjaProvider$parseHomeModules$1$items$4(Object obj) {
        super(1, obj, AnimeOnlineNinjaProvider.class, "itemKey", "itemKey(Lcom/streamflixreborn/streamflix/adapters/AppAdapter$Item;)Ljava/lang/String;", 0);
    }

    @Override // defpackage.df1
    public final String invoke(AppAdapter.Item item) {
        xv1.f(item, "p0");
        return ((AnimeOnlineNinjaProvider) this.receiver).itemKey(item);
    }
}

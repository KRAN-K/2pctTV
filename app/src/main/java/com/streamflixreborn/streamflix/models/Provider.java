package com.streamflixreborn.streamflix.models;

import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class Provider implements AppAdapter.Item {
    private boolean isFavorite;
    public AppAdapter.Type itemType;
    private final String language;
    private final String logo;
    private final String name;
    private final com.streamflixreborn.streamflix.providers.Provider provider;

    public Provider(String str, String str2, String str3, com.streamflixreborn.streamflix.providers.Provider provider, boolean z) {
        xv1.f(str, "name");
        xv1.f(str2, "logo");
        xv1.f(str3, TMDb3.Params.Key.LANGUAGE);
        xv1.f(provider, "provider");
        this.name = str;
        this.logo = str2;
        this.language = str3;
        this.provider = provider;
        this.isFavorite = z;
    }

    @Override // com.streamflixreborn.streamflix.adapters.AppAdapter.Item
    public AppAdapter.Type getItemType() {
        AppAdapter.Type type = this.itemType;
        if (type != null) {
            return type;
        }
        xv1.q("itemType");
        throw null;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getName() {
        return this.name;
    }

    public final com.streamflixreborn.streamflix.providers.Provider getProvider() {
        return this.provider;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final void setFavorite(boolean z) {
        this.isFavorite = z;
    }

    @Override // com.streamflixreborn.streamflix.adapters.AppAdapter.Item
    public void setItemType(AppAdapter.Type type) {
        xv1.f(type, "<set-?>");
        this.itemType = type;
    }

    public /* synthetic */ Provider(String str, String str2, String str3, com.streamflixreborn.streamflix.providers.Provider provider, boolean z, int i, tp0 tp0Var) {
        this(str, str2, str3, provider, (i & 16) != 0 ? false : z);
    }
}

package com.streamflixreborn.streamflix.models;

import com.streamflixreborn.streamflix.adapters.AppAdapter;
import defpackage.cd2;
import defpackage.tp0;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Category implements AppAdapter.Item {
    public static final String CONTINUE_WATCHING = "Continue Watching";
    public static final Companion Companion = new Companion(null);
    public static final String FAVORITE_MOVIES = "Favorite movies";
    public static final String FAVORITE_TV_SHOWS = "Favorite TV shows";
    public static final String FEATURED = "";
    public static final String RECENTLY_WATCHED = "Recently Watched";
    private int itemSpacing;
    public AppAdapter.Type itemType;
    private final List<AppAdapter.Item> list;
    private String name;
    private int selectedIndex;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Category(String str, List<? extends AppAdapter.Item> list) {
        xv1.f(str, "name");
        xv1.f(list, "list");
        this.name = str;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Category copy$default(Category category, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = category.name;
        }
        if ((i & 2) != 0) {
            list = category.list;
        }
        return category.copy(str, list);
    }

    public final Category copy(String str, List<? extends AppAdapter.Item> list) {
        xv1.f(str, "name");
        xv1.f(list, "list");
        return new Category(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Category.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        xv1.d(obj, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.Category");
        Category category = (Category) obj;
        return xv1.a(this.name, category.name) && xv1.a(this.list, category.list) && this.selectedIndex == category.selectedIndex && this.itemSpacing == category.itemSpacing && this.itemType != null && category.itemType != null && getItemType() == category.getItemType();
    }

    public final int getItemSpacing() {
        return this.itemSpacing;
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

    public final List<AppAdapter.Item> getList() {
        return this.list;
    }

    public final String getName() {
        return this.name;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public int hashCode() {
        return ((((cd2.i(this.list, this.name.hashCode() * 31, 31) + this.selectedIndex) * 31) + this.itemSpacing) * 31) + (this.itemType != null ? getItemType().hashCode() : 0);
    }

    public final void setItemSpacing(int i) {
        this.itemSpacing = i;
    }

    @Override // com.streamflixreborn.streamflix.adapters.AppAdapter.Item
    public void setItemType(AppAdapter.Type type) {
        xv1.f(type, "<set-?>");
        this.itemType = type;
    }

    public final void setName(String str) {
        xv1.f(str, "<set-?>");
        this.name = str;
    }

    public final void setSelectedIndex(int i) {
        this.selectedIndex = i;
    }
}

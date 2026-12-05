package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.cd2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzae extends zzbu {
    private final List<zzbt> icons;

    public zzae(List<zzbt> list) {
        if (list == null) {
            throw new NullPointerException("Null icons");
        }
        this.icons = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbu) {
            return this.icons.equals(((zzbu) obj).icons());
        }
        return false;
    }

    public int hashCode() {
        return this.icons.hashCode() ^ 1000003;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbu
    public List<zzbt> icons() {
        return this.icons;
    }

    public String toString() {
        return cd2.p("IconsViewData{icons=", String.valueOf(this.icons), "}");
    }
}

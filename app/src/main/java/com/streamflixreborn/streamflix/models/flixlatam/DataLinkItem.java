package com.streamflixreborn.streamflix.models.flixlatam;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.j5;
import defpackage.og;
import defpackage.sc0;
import defpackage.tp0;
import defpackage.u95;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class DataLinkItem {
    private final int file_id;
    private final List<Embed> sortedEmbeds;
    private final String video_language;
    public static final Companion Companion = new Companion(null);
    private static final e02[] $childSerializers = {null, null, new og(Embed$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return DataLinkItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ DataLinkItem(int i, int i2, String str, List list, is3 is3Var) {
        if (7 != (i & 7)) {
            j5.b(i, 7, DataLinkItem$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.file_id = i2;
        this.video_language = str;
        this.sortedEmbeds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataLinkItem copy$default(DataLinkItem dataLinkItem, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dataLinkItem.file_id;
        }
        if ((i2 & 2) != 0) {
            str = dataLinkItem.video_language;
        }
        if ((i2 & 4) != 0) {
            list = dataLinkItem.sortedEmbeds;
        }
        return dataLinkItem.copy(i, str, list);
    }

    public static final /* synthetic */ void write$Self$app_release(DataLinkItem dataLinkItem, if0 if0Var, es3 es3Var) {
        e02[] e02VarArr = $childSerializers;
        int i = dataLinkItem.file_id;
        if0Var.b();
        if0Var.d();
        e02 e02Var = e02VarArr[2];
        if0Var.a();
    }

    public final int component1() {
        return this.file_id;
    }

    public final String component2() {
        return this.video_language;
    }

    public final List<Embed> component3() {
        return this.sortedEmbeds;
    }

    public final DataLinkItem copy(int i, String str, List<Embed> list) {
        xv1.f(str, "video_language");
        xv1.f(list, "sortedEmbeds");
        return new DataLinkItem(i, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataLinkItem)) {
            return false;
        }
        DataLinkItem dataLinkItem = (DataLinkItem) obj;
        return this.file_id == dataLinkItem.file_id && xv1.a(this.video_language, dataLinkItem.video_language) && xv1.a(this.sortedEmbeds, dataLinkItem.sortedEmbeds);
    }

    public final int getFile_id() {
        return this.file_id;
    }

    public final List<Embed> getSortedEmbeds() {
        return this.sortedEmbeds;
    }

    public final String getVideo_language() {
        return this.video_language;
    }

    public int hashCode() {
        return this.sortedEmbeds.hashCode() + sc0.c(Integer.hashCode(this.file_id) * 31, 31, this.video_language);
    }

    public String toString() {
        int i = this.file_id;
        String str = this.video_language;
        List<Embed> list = this.sortedEmbeds;
        StringBuilder sbH = u95.h("DataLinkItem(file_id=", ", video_language=", str, ", sortedEmbeds=", i);
        sbH.append(list);
        sbH.append(")");
        return sbH.toString();
    }

    public DataLinkItem(int i, String str, List<Embed> list) {
        xv1.f(str, "video_language");
        xv1.f(list, "sortedEmbeds");
        this.file_id = i;
        this.video_language = str;
        this.sortedEmbeds = list;
    }
}

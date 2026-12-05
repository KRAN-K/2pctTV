package com.streamflixreborn.streamflix.models.animeflv;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.j21;
import defpackage.og;
import defpackage.tp0;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ServerModel {
    private final List<Sub> sub;
    public static final Companion Companion = new Companion(null);
    private static final e02[] $childSerializers = {new og(Sub$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return ServerModel$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ServerModel() {
        this((List) null, 1, (tp0) (0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServerModel copy$default(ServerModel serverModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = serverModel.sub;
        }
        return serverModel.copy(list);
    }

    public static final /* synthetic */ void write$Self$app_release(ServerModel serverModel, if0 if0Var, es3 es3Var) {
        e02[] e02VarArr = $childSerializers;
        if (!if0Var.f() && xv1.a(serverModel.sub, j21.R)) {
            return;
        }
        e02 e02Var = e02VarArr[0];
        List<Sub> list = serverModel.sub;
        if0Var.a();
    }

    public final List<Sub> component1() {
        return this.sub;
    }

    public final ServerModel copy(List<Sub> list) {
        xv1.f(list, "sub");
        return new ServerModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ServerModel) && xv1.a(this.sub, ((ServerModel) obj).sub);
    }

    public final List<Sub> getSub() {
        return this.sub;
    }

    public int hashCode() {
        return this.sub.hashCode();
    }

    public String toString() {
        return "ServerModel(sub=" + this.sub + ")";
    }

    public /* synthetic */ ServerModel(int i, List list, is3 is3Var) {
        if ((i & 1) == 0) {
            this.sub = j21.R;
        } else {
            this.sub = list;
        }
    }

    public ServerModel(List<Sub> list) {
        xv1.f(list, "sub");
        this.sub = list;
    }

    public /* synthetic */ ServerModel(List list, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? j21.R : list);
    }

    public static /* synthetic */ void getSub$annotations() {
    }
}

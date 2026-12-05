package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.og;
import defpackage.tp0;
import defpackage.xv1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Cast {
    private ArrayList<ActorInfo> acting;
    public static final Companion Companion = new Companion(null);
    private static final e02[] $childSerializers = {new og(ActorInfo$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return Cast$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Cast() {
        this((ArrayList) null, 1, (tp0) (0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cast copy$default(Cast cast, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = cast.acting;
        }
        return cast.copy(arrayList);
    }

    public static final /* synthetic */ void write$Self$app_release(Cast cast, if0 if0Var, es3 es3Var) {
        e02[] e02VarArr = $childSerializers;
        if (!if0Var.f() && xv1.a(cast.acting, new ArrayList())) {
            return;
        }
        e02 e02Var = e02VarArr[0];
        ArrayList<ActorInfo> arrayList = cast.acting;
        if0Var.e();
    }

    public final ArrayList<ActorInfo> component1() {
        return this.acting;
    }

    public final Cast copy(ArrayList<ActorInfo> arrayList) {
        return new Cast(arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Cast) && xv1.a(this.acting, ((Cast) obj).acting);
    }

    public final ArrayList<ActorInfo> getActing() {
        return this.acting;
    }

    public int hashCode() {
        ArrayList<ActorInfo> arrayList = this.acting;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.hashCode();
    }

    public final void setActing(ArrayList<ActorInfo> arrayList) {
        this.acting = arrayList;
    }

    public String toString() {
        return "Cast(acting=" + this.acting + ")";
    }

    public /* synthetic */ Cast(int i, ArrayList arrayList, is3 is3Var) {
        if ((i & 1) == 0) {
            this.acting = new ArrayList<>();
        } else {
            this.acting = arrayList;
        }
    }

    public Cast(ArrayList<ActorInfo> arrayList) {
        this.acting = arrayList;
    }

    public /* synthetic */ Cast(ArrayList arrayList, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? new ArrayList() : arrayList);
    }

    public static /* synthetic */ void getActing$annotations() {
    }
}

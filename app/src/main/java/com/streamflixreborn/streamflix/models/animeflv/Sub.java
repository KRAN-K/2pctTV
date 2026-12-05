package com.streamflixreborn.streamflix.models.animeflv;

import defpackage.cd2;
import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.tp0;
import defpackage.w14;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Sub {
    public static final Companion Companion = new Companion(null);
    private final String code;
    private final String title;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return Sub$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Sub() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (tp0) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ Sub copy$default(Sub sub, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sub.title;
        }
        if ((i & 2) != 0) {
            str2 = sub.code;
        }
        return sub.copy(str, str2);
    }

    public static final /* synthetic */ void write$Self$app_release(Sub sub, if0 if0Var, es3 es3Var) {
        if (if0Var.f() || !xv1.a(sub.title, "")) {
            w14 w14Var = w14.a;
            String str = sub.title;
            if0Var.e();
        }
        if (!if0Var.f() && xv1.a(sub.code, "")) {
            return;
        }
        String str2 = sub.code;
        if0Var.d();
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.code;
    }

    public final Sub copy(String str, String str2) {
        xv1.f(str2, "code");
        return new Sub(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Sub)) {
            return false;
        }
        Sub sub = (Sub) obj;
        return xv1.a(this.title, sub.title) && xv1.a(this.code, sub.code);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        return this.code.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return cd2.B("Sub(title=", this.title, ", code=", this.code, ")");
    }

    public /* synthetic */ Sub(int i, String str, String str2, is3 is3Var) {
        if ((i & 1) == 0) {
            this.title = "";
        } else {
            this.title = str;
        }
        if ((i & 2) == 0) {
            this.code = "";
        } else {
            this.code = str2;
        }
    }

    public Sub(String str, String str2) {
        xv1.f(str2, "code");
        this.title = str;
        this.code = str2;
    }

    public /* synthetic */ Sub(String str, String str2, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}

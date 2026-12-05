package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ApiResponse {
    public static final Companion Companion = new Companion(null);
    private Props props;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return ApiResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApiResponse() {
        this((Props) null, 1, (tp0) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ ApiResponse copy$default(ApiResponse apiResponse, Props props, int i, Object obj) {
        if ((i & 1) != 0) {
            props = apiResponse.props;
        }
        return apiResponse.copy(props);
    }

    public static final /* synthetic */ void write$Self$app_release(ApiResponse apiResponse, if0 if0Var, es3 es3Var) {
        if (!if0Var.f() && xv1.a(apiResponse.props, new Props((PageProps) null, 1, (tp0) null))) {
            return;
        }
        Props$$serializer props$$serializer = Props$$serializer.INSTANCE;
        Props props = apiResponse.props;
        if0Var.e();
    }

    public final Props component1() {
        return this.props;
    }

    public final ApiResponse copy(Props props) {
        return new ApiResponse(props);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ApiResponse) && xv1.a(this.props, ((ApiResponse) obj).props);
    }

    public final Props getProps() {
        return this.props;
    }

    public int hashCode() {
        Props props = this.props;
        if (props == null) {
            return 0;
        }
        return props.hashCode();
    }

    public final void setProps(Props props) {
        this.props = props;
    }

    public String toString() {
        return "ApiResponse(props=" + this.props + ")";
    }

    public /* synthetic */ ApiResponse(int i, Props props, is3 is3Var) {
        if ((i & 1) == 0) {
            this.props = new Props((PageProps) null, 1, (tp0) null);
        } else {
            this.props = props;
        }
    }

    public ApiResponse(Props props) {
        this.props = props;
    }

    public /* synthetic */ ApiResponse(Props props, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? new Props((PageProps) null, 1, (tp0) null) : props);
    }

    public static /* synthetic */ void getProps$annotations() {
    }
}

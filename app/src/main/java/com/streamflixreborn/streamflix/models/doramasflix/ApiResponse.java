package com.streamflixreborn.streamflix.models.doramasflix;

import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ApiResponse {
    private final Data data;

    /* JADX WARN: Multi-variable type inference failed */
    public ApiResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ApiResponse copy$default(ApiResponse apiResponse, Data data, int i, Object obj) {
        if ((i & 1) != 0) {
            data = apiResponse.data;
        }
        return apiResponse.copy(data);
    }

    public final Data component1() {
        return this.data;
    }

    public final ApiResponse copy(Data data) {
        return new ApiResponse(data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ApiResponse) && xv1.a(this.data, ((ApiResponse) obj).data);
    }

    public final Data getData() {
        return this.data;
    }

    public int hashCode() {
        Data data = this.data;
        if (data == null) {
            return 0;
        }
        return data.hashCode();
    }

    public String toString() {
        return "ApiResponse(data=" + this.data + ")";
    }

    public ApiResponse(Data data) {
        this.data = data;
    }

    public /* synthetic */ ApiResponse(Data data, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : data);
    }
}

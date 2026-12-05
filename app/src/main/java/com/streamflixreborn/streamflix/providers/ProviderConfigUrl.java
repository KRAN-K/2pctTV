package com.streamflixreborn.streamflix.providers;

import defpackage.go2;
import defpackage.qj0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public interface ProviderConfigUrl {

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class DefaultImpls {
        public static /* synthetic */ Object onChangeUrl$default(ProviderConfigUrl providerConfigUrl, boolean z, qj0 qj0Var, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onChangeUrl");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            return providerConfigUrl.onChangeUrl(z, qj0Var);
        }
    }

    go2 getChangeUrlMutex();

    String getDefaultBaseUrl();

    Object onChangeUrl(boolean z, qj0<? super String> qj0Var);
}

package com.streamflixreborn.streamflix.models.doramasflix;

import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TokenModel {
    private final PropsToken props;

    /* JADX WARN: Multi-variable type inference failed */
    public TokenModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TokenModel copy$default(TokenModel tokenModel, PropsToken propsToken, int i, Object obj) {
        if ((i & 1) != 0) {
            propsToken = tokenModel.props;
        }
        return tokenModel.copy(propsToken);
    }

    public final PropsToken component1() {
        return this.props;
    }

    public final TokenModel copy(PropsToken propsToken) {
        return new TokenModel(propsToken);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TokenModel) && xv1.a(this.props, ((TokenModel) obj).props);
    }

    public final PropsToken getProps() {
        return this.props;
    }

    public int hashCode() {
        PropsToken propsToken = this.props;
        if (propsToken == null) {
            return 0;
        }
        return propsToken.hashCode();
    }

    public String toString() {
        return "TokenModel(props=" + this.props + ")";
    }

    public TokenModel(PropsToken propsToken) {
        this.props = propsToken;
    }

    public /* synthetic */ TokenModel(PropsToken propsToken, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : propsToken);
    }
}

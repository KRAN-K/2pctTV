package defpackage;

import com.streamflixreborn.streamflix.providers.Provider;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ud3 extends u02 implements bf1 {
    public final /* synthetic */ Provider R;
    public final /* synthetic */ qw2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud3(Provider provider, qw2 qw2Var) {
        super(0);
        this.R = provider;
        this.S = qw2Var;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        return (List) l46.f(new td3(this.R, this.S, null));
    }
}

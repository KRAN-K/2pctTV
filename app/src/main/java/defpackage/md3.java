package defpackage;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.Provider;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class md3 extends u02 implements bf1 {
    public final /* synthetic */ Provider R;
    public final /* synthetic */ Video.Server S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md3(Provider provider, Video.Server server) {
        super(0);
        this.R = provider;
        this.S = server;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        return (Video) l46.f(new ld3(this.R, this.S, null));
    }
}

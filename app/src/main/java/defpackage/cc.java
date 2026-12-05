package defpackage;

import com.streamflixreborn.streamflix.providers.AnimeWorldProvider;
import com.streamflixreborn.streamflix.providers.SerienStreamProvider;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cc implements HostnameVerifier {
    public final /* synthetic */ int a;

    public /* synthetic */ cc(int i) {
        this.a = i;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        switch (this.a) {
            case 0:
                return AnimeWorldProvider.AnimeWorldService.Companion.buildUnsafe$lambda$0(str, sSLSession);
            case 1:
                return DnsResolver.client$lambda$1(str, sSLSession);
            default:
                return SerienStreamProvider.SerienStreamService.Companion.getUnsafeOkHttpClient$lambda$1(str, sSLSession);
        }
    }
}

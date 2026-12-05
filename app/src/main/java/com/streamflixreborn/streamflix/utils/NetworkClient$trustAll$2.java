package com.streamflixreborn.streamflix.utils;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.bf1;
import defpackage.df1;
import defpackage.pu4;
import defpackage.tt2;
import defpackage.u02;
import defpackage.ut2;
import defpackage.xv1;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class NetworkClient$trustAll$2 extends u02 implements bf1 {
    public static final NetworkClient$trustAll$2 INSTANCE = new NetworkClient$trustAll$2();

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.NetworkClient$trustAll$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass1 extends u02 implements df1 {
        final /* synthetic */ SSLContext $sslContext;
        final /* synthetic */ TrustManager[] $trustAllCerts;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SSLContext sSLContext, TrustManager[] trustManagerArr) {
            super(1);
            this.$sslContext = sSLContext;
            this.$trustAllCerts = trustManagerArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$0(String str, SSLSession sSLSession) {
            return true;
        }

        @Override // defpackage.df1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((tt2) obj);
            return pu4.a;
        }

        public final void invoke(tt2 tt2Var) {
            xv1.f(tt2Var, TranslateLanguage.ITALIAN);
            SSLSocketFactory socketFactory = this.$sslContext.getSocketFactory();
            xv1.e(socketFactory, "getSocketFactory(...)");
            TrustManager trustManager = this.$trustAllCerts[0];
            xv1.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            tt2Var.f(socketFactory, (X509TrustManager) trustManager);
            tt2Var.d(new b());
        }
    }

    public NetworkClient$trustAll$2() {
        super(0);
    }

    @Override // defpackage.bf1
    public final ut2 invoke() throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.streamflixreborn.streamflix.utils.NetworkClient$trustAll$2$trustAllCerts$1
            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                xv1.f(x509CertificateArr, "chain");
                xv1.f(str, "authType");
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                xv1.f(x509CertificateArr, "chain");
                xv1.f(str, "authType");
            }

            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }};
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, trustManagerArr, new SecureRandom());
        return NetworkClient.INSTANCE.buildClient(DnsResolver.INSTANCE.getDoh(), new AnonymousClass1(sSLContext, trustManagerArr));
    }
}

package com.streamflixreborn.streamflix.extractors;

import android.util.Log;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.FrembedProvider;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import defpackage.ae3;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.dj1;
import defpackage.dk3;
import defpackage.e86;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jc0;
import defpackage.jw0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.kg3;
import defpackage.l46;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.sp1;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tl3;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.v54;
import defpackage.x26;
import defpackage.xv1;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class FrembedExtractor extends Extractor {
    private final String defaultUrl;
    private String mainUrl;
    private final String name;
    private String newUrl;
    private final Service service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36";

            private Companion() {
            }

            public final Service build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                tt2VarA.h = false;
                tt2VarA.i = false;
                tt2VarA.d.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.FrembedExtractor$Service$Companion$build$$inlined$-addNetworkInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        dk3 dk3Var = kg3Var.e;
                        cq1 cq1Var = dk3Var.a;
                        String strQ = cd2.q(cq1Var.a, "://", cq1Var.d, "/");
                        ck3 ck3VarB = dk3Var.b();
                        ck3VarB.d("Referer", strQ);
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                r74 r74Var = new r74(21);
                r74Var.w(str);
                r74Var.p(dj1.a());
                r74Var.S = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                return (Service) t00.i(r74Var, Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getMovieLinks$default(Service service, String str, String str2, String str3, String str4, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovieLinks");
                }
                if ((i & 2) != 0) {
                    str2 = "tmdb";
                }
                String str5 = str2;
                if ((i & 4) != 0) {
                    str3 = AfterDarkExtractor.USER_AGENT;
                }
                String str6 = str3;
                if ((i & 8) != 0) {
                    str4 = "application/json";
                }
                return service.getMovieLinks(str, str5, str6, str4, qj0Var);
            }

            public static /* synthetic */ Object getStreamLinks$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStreamLinks");
                }
                if ((i & 2) != 0) {
                    str2 = AfterDarkExtractor.USER_AGENT;
                }
                return service.getStreamLinks(str, str2, qj0Var);
            }

            public static /* synthetic */ Object getTvShowLinks$default(Service service, String str, int i, int i2, String str2, String str3, String str4, qj0 qj0Var, int i3, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTvShowLinks");
                }
                if ((i3 & 8) != 0) {
                    str2 = "tmdb";
                }
                String str5 = str2;
                if ((i3 & 16) != 0) {
                    str3 = AfterDarkExtractor.USER_AGENT;
                }
                String str6 = str3;
                if ((i3 & 32) != 0) {
                    str4 = "application/json";
                }
                return service.getTvShowLinks(str, i, i2, str5, str6, str4, qj0Var);
            }
        }

        @mg1("api/films")
        Object getMovieLinks(@me3(TranslateLanguage.INDONESIAN) String str, @me3("idType") String str2, @mk1("User-Agent") String str3, @mk1("Content-Type") String str4, qj0<? super listLinks> qj0Var);

        @mg1
        Object getStreamLinks(@qv4 String str, @mk1("User-Agent") String str2, qj0<? super tl3<listLinks>> qj0Var);

        @mg1("api/series")
        Object getTvShowLinks(@me3(TranslateLanguage.INDONESIAN) String str, @me3("sa") int i, @me3("epi") int i2, @me3("idType") String str2, @mk1("User-Agent") String str3, @mk1("Content-Type") String str4, qj0<? super listLinks> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class listLinks {
        private final String link1;
        private final String link1vo;
        private final String link1vostfr;
        private final String link2;
        private final String link2vo;
        private final String link2vostfr;
        private final String link3;
        private final String link3vo;
        private final String link3vostfr;
        private final String link4;
        private final String link4vo;
        private final String link4vostfr;
        private final String link5;
        private final String link5vo;
        private final String link5vostfr;
        private final String link6;
        private final String link6vo;
        private final String link6vostfr;
        private final String link7;
        private final String link7vo;
        private final String link7vostfr;

        public listLinks() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
        }

        public static /* synthetic */ listLinks copy$default(listLinks listlinks, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, int i, Object obj) {
            String str22;
            String str23;
            String str24 = (i & 1) != 0 ? listlinks.link1 : str;
            String str25 = (i & 2) != 0 ? listlinks.link2 : str2;
            String str26 = (i & 4) != 0 ? listlinks.link3 : str3;
            String str27 = (i & 8) != 0 ? listlinks.link4 : str4;
            String str28 = (i & 16) != 0 ? listlinks.link5 : str5;
            String str29 = (i & 32) != 0 ? listlinks.link6 : str6;
            String str30 = (i & 64) != 0 ? listlinks.link7 : str7;
            String str31 = (i & 128) != 0 ? listlinks.link1vostfr : str8;
            String str32 = (i & 256) != 0 ? listlinks.link2vostfr : str9;
            String str33 = (i & 512) != 0 ? listlinks.link3vostfr : str10;
            String str34 = (i & 1024) != 0 ? listlinks.link4vostfr : str11;
            String str35 = (i & 2048) != 0 ? listlinks.link5vostfr : str12;
            String str36 = (i & 4096) != 0 ? listlinks.link6vostfr : str13;
            String str37 = (i & 8192) != 0 ? listlinks.link7vostfr : str14;
            String str38 = str24;
            String str39 = (i & 16384) != 0 ? listlinks.link1vo : str15;
            String str40 = (i & 32768) != 0 ? listlinks.link2vo : str16;
            String str41 = (i & 65536) != 0 ? listlinks.link3vo : str17;
            String str42 = (i & 131072) != 0 ? listlinks.link4vo : str18;
            String str43 = (i & 262144) != 0 ? listlinks.link5vo : str19;
            String str44 = (i & 524288) != 0 ? listlinks.link6vo : str20;
            if ((i & 1048576) != 0) {
                str23 = str44;
                str22 = listlinks.link7vo;
            } else {
                str22 = str21;
                str23 = str44;
            }
            return listlinks.copy(str38, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str39, str40, str41, str42, str43, str23, str22);
        }

        public final String component1() {
            return this.link1;
        }

        public final String component10() {
            return this.link3vostfr;
        }

        public final String component11() {
            return this.link4vostfr;
        }

        public final String component12() {
            return this.link5vostfr;
        }

        public final String component13() {
            return this.link6vostfr;
        }

        public final String component14() {
            return this.link7vostfr;
        }

        public final String component15() {
            return this.link1vo;
        }

        public final String component16() {
            return this.link2vo;
        }

        public final String component17() {
            return this.link3vo;
        }

        public final String component18() {
            return this.link4vo;
        }

        public final String component19() {
            return this.link5vo;
        }

        public final String component2() {
            return this.link2;
        }

        public final String component20() {
            return this.link6vo;
        }

        public final String component21() {
            return this.link7vo;
        }

        public final String component3() {
            return this.link3;
        }

        public final String component4() {
            return this.link4;
        }

        public final String component5() {
            return this.link5;
        }

        public final String component6() {
            return this.link6;
        }

        public final String component7() {
            return this.link7;
        }

        public final String component8() {
            return this.link1vostfr;
        }

        public final String component9() {
            return this.link2vostfr;
        }

        public final listLinks copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21) {
            return new listLinks(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof listLinks)) {
                return false;
            }
            listLinks listlinks = (listLinks) obj;
            return xv1.a(this.link1, listlinks.link1) && xv1.a(this.link2, listlinks.link2) && xv1.a(this.link3, listlinks.link3) && xv1.a(this.link4, listlinks.link4) && xv1.a(this.link5, listlinks.link5) && xv1.a(this.link6, listlinks.link6) && xv1.a(this.link7, listlinks.link7) && xv1.a(this.link1vostfr, listlinks.link1vostfr) && xv1.a(this.link2vostfr, listlinks.link2vostfr) && xv1.a(this.link3vostfr, listlinks.link3vostfr) && xv1.a(this.link4vostfr, listlinks.link4vostfr) && xv1.a(this.link5vostfr, listlinks.link5vostfr) && xv1.a(this.link6vostfr, listlinks.link6vostfr) && xv1.a(this.link7vostfr, listlinks.link7vostfr) && xv1.a(this.link1vo, listlinks.link1vo) && xv1.a(this.link2vo, listlinks.link2vo) && xv1.a(this.link3vo, listlinks.link3vo) && xv1.a(this.link4vo, listlinks.link4vo) && xv1.a(this.link5vo, listlinks.link5vo) && xv1.a(this.link6vo, listlinks.link6vo) && xv1.a(this.link7vo, listlinks.link7vo);
        }

        public final String getLink1() {
            return this.link1;
        }

        public final String getLink1vo() {
            return this.link1vo;
        }

        public final String getLink1vostfr() {
            return this.link1vostfr;
        }

        public final String getLink2() {
            return this.link2;
        }

        public final String getLink2vo() {
            return this.link2vo;
        }

        public final String getLink2vostfr() {
            return this.link2vostfr;
        }

        public final String getLink3() {
            return this.link3;
        }

        public final String getLink3vo() {
            return this.link3vo;
        }

        public final String getLink3vostfr() {
            return this.link3vostfr;
        }

        public final String getLink4() {
            return this.link4;
        }

        public final String getLink4vo() {
            return this.link4vo;
        }

        public final String getLink4vostfr() {
            return this.link4vostfr;
        }

        public final String getLink5() {
            return this.link5;
        }

        public final String getLink5vo() {
            return this.link5vo;
        }

        public final String getLink5vostfr() {
            return this.link5vostfr;
        }

        public final String getLink6() {
            return this.link6;
        }

        public final String getLink6vo() {
            return this.link6vo;
        }

        public final String getLink6vostfr() {
            return this.link6vostfr;
        }

        public final String getLink7() {
            return this.link7;
        }

        public final String getLink7vo() {
            return this.link7vo;
        }

        public final String getLink7vostfr() {
            return this.link7vostfr;
        }

        public int hashCode() {
            String str = this.link1;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.link2;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.link3;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.link4;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.link5;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.link6;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.link7;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.link1vostfr;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.link2vostfr;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.link3vostfr;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.link4vostfr;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.link5vostfr;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.link6vostfr;
            int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.link7vostfr;
            int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.link1vo;
            int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
            String str16 = this.link2vo;
            int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
            String str17 = this.link3vo;
            int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
            String str18 = this.link4vo;
            int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
            String str19 = this.link5vo;
            int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
            String str20 = this.link6vo;
            int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
            String str21 = this.link7vo;
            return iHashCode20 + (str21 != null ? str21.hashCode() : 0);
        }

        public String toString() {
            String str = this.link1;
            String str2 = this.link2;
            String str3 = this.link3;
            String str4 = this.link4;
            String str5 = this.link5;
            String str6 = this.link6;
            String str7 = this.link7;
            String str8 = this.link1vostfr;
            String str9 = this.link2vostfr;
            String str10 = this.link3vostfr;
            String str11 = this.link4vostfr;
            String str12 = this.link5vostfr;
            String str13 = this.link6vostfr;
            String str14 = this.link7vostfr;
            String str15 = this.link1vo;
            String str16 = this.link2vo;
            String str17 = this.link3vo;
            String str18 = this.link4vo;
            String str19 = this.link5vo;
            String str20 = this.link6vo;
            String str21 = this.link7vo;
            StringBuilder sbT = t00.t("listLinks(link1=", str, ", link2=", str2, ", link3=");
            sc0.u(sbT, str3, ", link4=", str4, ", link5=");
            sc0.u(sbT, str5, ", link6=", str6, ", link7=");
            sc0.u(sbT, str7, ", link1vostfr=", str8, ", link2vostfr=");
            sc0.u(sbT, str9, ", link3vostfr=", str10, ", link4vostfr=");
            sc0.u(sbT, str11, ", link5vostfr=", str12, ", link6vostfr=");
            sc0.u(sbT, str13, ", link7vostfr=", str14, ", link1vo=");
            sc0.u(sbT, str15, ", link2vo=", str16, ", link3vo=");
            sc0.u(sbT, str17, ", link4vo=", str18, ", link5vo=");
            sc0.u(sbT, str19, ", link6vo=", str20, ", link7vo=");
            return sc0.i(sbT, str21, ")");
        }

        public listLinks(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21) {
            this.link1 = str;
            this.link2 = str2;
            this.link3 = str3;
            this.link4 = str4;
            this.link5 = str5;
            this.link6 = str6;
            this.link7 = str7;
            this.link1vostfr = str8;
            this.link2vostfr = str9;
            this.link3vostfr = str10;
            this.link4vostfr = str11;
            this.link5vostfr = str12;
            this.link6vostfr = str13;
            this.link7vostfr = str14;
            this.link1vo = str15;
            this.link2vo = str16;
            this.link3vo = str17;
            this.link4vo = str18;
            this.link5vo = str19;
            this.link6vo = str20;
            this.link7vo = str21;
        }

        public /* synthetic */ listLinks(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? null : str12, (i & 4096) != 0 ? null : str13, (i & 8192) != 0 ? null : str14, (i & 16384) != 0 ? null : str15, (i & 32768) != 0 ? null : str16, (i & 65536) != 0 ? null : str17, (i & 131072) != 0 ? null : str18, (i & 262144) != 0 ? null : str19, (i & 524288) != 0 ? null : str20, (i & 1048576) != 0 ? null : str21);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.FrembedExtractor$server$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.FrembedExtractor", f = "FrembedExtractor.kt", l = {209}, m = "server")
    public static final class AnonymousClass1 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedExtractor.this.server(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.FrembedExtractor$servers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.FrembedExtractor", f = "FrembedExtractor.kt", l = {150, 151, 155, 196}, m = "servers")
    public static final class C00031 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00031(qj0<? super C00031> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedExtractor.this.servers(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.FrembedExtractor$servers$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.FrembedExtractor$servers$2", f = "FrembedExtractor.kt", l = {180}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ List<Video.Server> $initialServers;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FrembedExtractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<Video.Server> list, FrembedExtractor frembedExtractor, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$initialServers = list;
            this.this$0 = frembedExtractor;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$initialServers, this.this$0, qj0Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Video.Server>> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            tk0 tk0Var = tk0.R;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
                return obj;
            }
            o56.d(obj);
            sk0 sk0Var = (sk0) this.L$0;
            List<Video.Server> list = this.$initialServers;
            FrembedExtractor frembedExtractor = this.this$0;
            ArrayList arrayList = new ArrayList(kc0.B(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(l46.a(sk0Var, jw0.b, new FrembedExtractor$servers$2$1$1((Video.Server) it.next(), frembedExtractor, null), 2));
            }
            this.label = 1;
            Object objC = x26.c(arrayList, this);
            return objC == tk0Var ? tk0Var : objC;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FrembedExtractor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getExtractorName(String str) {
        String strF0 = c24.f0(str, "://", str);
        String strI0 = c24.i0(strF0, "/", strF0);
        String strQ = k24.q(k24.q(k24.q(k24.q(k24.q(k24.q(k24.q(k24.q(k24.q(c24.i0(strI0, ".", strI0), "crystaltreatmenteast", "voe", false), "lauradaydo", "voe", false), "lancewhosedifficult", "voe", false), "dianaavoidthey", "voe", false), "jefferycontrolmodel", "voe", false), "richardquestionbuilding", "voe", false), "juliewomanwish", "voe", false), "myvidplay", "dood", false), "playmogo", "dood", false);
        if (strQ.length() <= 0) {
            return strQ;
        }
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(strQ.charAt(0));
        xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
        sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
        return sc0.e(strQ, 1, "substring(...)", sb);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        throw new Exception("None");
    }

    public final String getDefaultUrl() {
        return this.defaultUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    public final String getNewUrl() {
        return this.newUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object server(Video.Type type, qj0<? super Video.Server> qj0Var) {
        AnonymousClass1 anonymousClass1;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        Object objServers = anonymousClass1.result;
        Object obj = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(objServers);
            anonymousClass1.label = 1;
            objServers = servers(type, anonymousClass1);
            if (objServers == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objServers);
        }
        return ic0.U((List) objServers);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0122  */
    /* JADX WARN: Code duplicated, block: B:69:0x0129  */
    /* JADX WARN: Code duplicated, block: B:70:0x0134  */
    /* JADX WARN: Code duplicated, block: B:72:0x0137  */
    /* JADX WARN: Code duplicated, block: B:77:0x0148  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.lang.Object, qj0] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.StringBuilder] */
    public final Object servers(Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C00031 c00031;
        Exception exc;
        ?? r15;
        tl3 tl3Var;
        ?? D;
        boolean zU;
        ?? Concat;
        Exception exc2;
        ?? r2;
        Object objServers;
        int i;
        Object tvShowLinks$default;
        FrembedExtractor frembedExtractor;
        FrembedExtractor frembedExtractor2;
        ?? r16;
        listLinks listlinks;
        ?? r17;
        Video.Type type2 = type;
        if (qj0Var instanceof C00031) {
            c00031 = (C00031) qj0Var;
            int i2 = c00031.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00031.label = i2 - Integer.MIN_VALUE;
            } else {
                c00031 = new C00031(qj0Var);
            }
        } else {
            c00031 = new C00031(qj0Var);
        }
        C00031 c00032 = c00031;
        Object movieLinks$default = c00032.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00032.label;
        ?? r18 = 4;
        try {
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        type2 = (Video.Type) c00032.L$1;
                        frembedExtractor2 = (FrembedExtractor) c00032.L$0;
                        o56.d(movieLinks$default);
                        frembedExtractor = frembedExtractor2;
                        r16 = 0;
                        listlinks = (listLinks) movieLinks$default;
                        i = 3;
                    } else if (i3 == 2) {
                        type2 = (Video.Type) c00032.L$1;
                        FrembedExtractor frembedExtractor3 = (FrembedExtractor) c00032.L$0;
                        o56.d(movieLinks$default);
                        frembedExtractor = frembedExtractor3;
                        r17 = 0;
                        tvShowLinks$default = movieLinks$default;
                        i = 3;
                        listlinks = (listLinks) tvShowLinks$default;
                        r16 = r17;
                    } else {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r2 = (String) c00032.L$1;
                            exc2 = (Exception) c00032.L$0;
                            try {
                                o56.d(movieLinks$default);
                                return movieLinks$default;
                            } catch (Exception e) {
                                e = e;
                                Log.e("FrembedExtractor", "Failed to parse URI from redirect Location: " + r2, e);
                                exc = exc2;
                                Log.e("FrembedExtractor", "Error fetching servers: " + exc.getMessage(), exc);
                                return j21.R;
                            }
                        }
                        o56.d(movieLinks$default);
                    }
                    return (List) movieLinks$default;
                }
                o56.d(movieLinks$default);
                getMainUrl();
                Objects.toString(type2);
                try {
                    if (!(type2 instanceof Video.Type.Movie)) {
                        if (!(type2 instanceof Video.Type.Episode)) {
                            throw new ke0();
                        }
                        Service service = this.service;
                        String id = ((Video.Type.Episode) type2).getTvShow().getId();
                        int number = ((Video.Type.Episode) type2).getSeason().getNumber();
                        int number2 = ((Video.Type.Episode) type2).getNumber();
                        c00032.L$0 = this;
                        c00032.L$1 = type2;
                        c00032.label = 2;
                        i = 3;
                        r18 = 0;
                        try {
                            tvShowLinks$default = Service.DefaultImpls.getTvShowLinks$default(service, id, number, number2, null, null, null, c00032, 56, null);
                            c00032 = c00032;
                            if (tvShowLinks$default != tk0Var) {
                                frembedExtractor = this;
                                r17 = r18;
                                listlinks = (listLinks) tvShowLinks$default;
                                r16 = r17;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            c00032 = c00032;
                            exc = e;
                            r15 = r18;
                            if (exc instanceof sp1) {
                                tl3Var = ((sp1) exc).S;
                                if (tl3Var != null) {
                                    D = tl3Var.a.W.d("Location");
                                } else {
                                    D = r15;
                                }
                                if (D != 0) {
                                    zU = k24.u(D, "//", false);
                                    Concat = D;
                                    if (zU) {
                                        Concat = "https:".concat(D);
                                    }
                                    if (k24.u(Concat, "http", false)) {
                                        try {
                                            URI uri = new URI(Concat);
                                            String str = uri.getScheme() + "://" + uri.getHost() + "/";
                                            UserPreferences userPreferences = UserPreferences.INSTANCE;
                                            FrembedProvider frembedProvider = FrembedProvider.INSTANCE;
                                            userPreferences.setProviderCache(frembedProvider, UserPreferences.PROVIDER_URL, str);
                                            userPreferences.setProviderCache(frembedProvider, UserPreferences.PROVIDER_LOGO, str + "favicon-32x32.png");
                                            frembedProvider.rebuildService();
                                            FrembedExtractor frembedExtractor4 = new FrembedExtractor(str);
                                            c00032.L$0 = exc;
                                            c00032.L$1 = Concat;
                                            c00032.label = 4;
                                            objServers = frembedExtractor4.servers(type2, c00032);
                                            if (objServers == tk0Var) {
                                                return objServers;
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            exc2 = exc;
                                            r2 = Concat;
                                            Log.e("FrembedExtractor", "Failed to parse URI from redirect Location: " + r2, e);
                                            exc = exc2;
                                            Log.e("FrembedExtractor", "Error fetching servers: " + exc.getMessage(), exc);
                                            return j21.R;
                                        }
                                    }
                                }
                            }
                            Log.e("FrembedExtractor", "Error fetching servers: " + exc.getMessage(), exc);
                            return j21.R;
                        }
                        exc = e;
                        r15 = r18;
                        if (exc instanceof sp1) {
                            tl3Var = ((sp1) exc).S;
                            if (tl3Var != null) {
                                D = tl3Var.a.W.d("Location");
                            } else {
                                D = r15;
                            }
                            if (D != 0 && D.length() != 0) {
                                zU = k24.u(D, "//", false);
                                Concat = D;
                                if (zU) {
                                    Concat = "https:".concat(D);
                                }
                                if (k24.u(Concat, "http", false)) {
                                    URI uri2 = new URI(Concat);
                                    String str2 = uri2.getScheme() + "://" + uri2.getHost() + "/";
                                    UserPreferences userPreferences2 = UserPreferences.INSTANCE;
                                    FrembedProvider frembedProvider2 = FrembedProvider.INSTANCE;
                                    userPreferences2.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_URL, str2);
                                    userPreferences2.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_LOGO, str2 + "favicon-32x32.png");
                                    frembedProvider2.rebuildService();
                                    FrembedExtractor frembedExtractor5 = new FrembedExtractor(str2);
                                    c00032.L$0 = exc;
                                    c00032.L$1 = Concat;
                                    c00032.label = 4;
                                    objServers = frembedExtractor5.servers(type2, c00032);
                                    if (objServers == tk0Var) {
                                        return objServers;
                                    }
                                }
                            }
                        }
                        Log.e("FrembedExtractor", "Error fetching servers: " + exc.getMessage(), exc);
                        return j21.R;
                    }
                    Service service2 = this.service;
                    String id2 = ((Video.Type.Movie) type2).getId();
                    c00032.L$0 = this;
                    c00032.L$1 = type2;
                    c00032.label = 1;
                    movieLinks$default = Service.DefaultImpls.getMovieLinks$default(service2, id2, null, null, null, c00032, 14, null);
                    if (movieLinks$default != tk0Var) {
                        frembedExtractor2 = this;
                        frembedExtractor = frembedExtractor2;
                        r16 = 0;
                        listlinks = (listLinks) movieLinks$default;
                        i = 3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    r18 = 0;
                }
                return tk0Var;
                List<Video.Server> servers = frembedExtractor.toServers(listlinks);
                servers.size();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(servers, frembedExtractor, r16);
                c00032.L$0 = type2;
                c00032.L$1 = r16;
                c00032.label = i;
                movieLinks$default = e86.b(anonymousClass2, c00032);
                if (movieLinks$default == tk0Var) {
                    return tk0Var;
                }
                return (List) movieLinks$default;
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Exception e6) {
            exc = e6;
            r15 = 0;
            if (exc instanceof sp1) {
                tl3Var = ((sp1) exc).S;
                if (tl3Var != null) {
                    D = tl3Var.a.W.d("Location");
                } else {
                    D = r15;
                }
                if (D != 0) {
                    zU = k24.u(D, "//", false);
                    Concat = D;
                    if (zU) {
                        Concat = "https:".concat(D);
                    }
                    if (k24.u(Concat, "http", false)) {
                        URI uri3 = new URI(Concat);
                        String str3 = uri3.getScheme() + "://" + uri3.getHost() + "/";
                        UserPreferences userPreferences3 = UserPreferences.INSTANCE;
                        FrembedProvider frembedProvider3 = FrembedProvider.INSTANCE;
                        userPreferences3.setProviderCache(frembedProvider3, UserPreferences.PROVIDER_URL, str3);
                        userPreferences3.setProviderCache(frembedProvider3, UserPreferences.PROVIDER_LOGO, str3 + "favicon-32x32.png");
                        frembedProvider3.rebuildService();
                        FrembedExtractor frembedExtractor6 = new FrembedExtractor(str3);
                        c00032.L$0 = exc;
                        c00032.L$1 = Concat;
                        c00032.label = 4;
                        objServers = frembedExtractor6.servers(type2, c00032);
                        if (objServers == tk0Var) {
                            return tk0Var;
                        }
                        return objServers;
                    }
                }
            }
            Log.e("FrembedExtractor", "Error fetching servers: " + exc.getMessage(), exc);
            return j21.R;
        }
    }

    public void setMainUrl(String str) {
        xv1.f(str, "<set-?>");
        this.mainUrl = str;
    }

    public final void setNewUrl(String str) {
        xv1.f(str, "<set-?>");
        this.newUrl = str;
    }

    public final List<Video.Server> toServers(listLinks listlinks) {
        xv1.f(listlinks, "<this>");
        List listV = jc0.v(listlinks.getLink1(), listlinks.getLink2(), listlinks.getLink3(), listlinks.getLink4(), listlinks.getLink5(), listlinks.getLink6(), listlinks.getLink7(), listlinks.getLink1vostfr(), listlinks.getLink2vostfr(), listlinks.getLink3vostfr(), listlinks.getLink4vostfr(), listlinks.getLink5vostfr(), listlinks.getLink6vostfr(), listlinks.getLink7vostfr(), listlinks.getLink1vo(), listlinks.getLink2vo(), listlinks.getLink3vo(), listlinks.getLink4vo(), listlinks.getLink5vo(), listlinks.getLink6vo(), listlinks.getLink7vo());
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listV) {
            int i2 = i + 1;
            Video.Server server = null;
            if (i < 0) {
                jc0.A();
                throw null;
            }
            String strConcat = (String) obj;
            if (strConcat != null && strConcat.length() != 0) {
                String str = i < 7 ? "French" : i < 14 ? "VOSTFR" : "VO";
                if (k24.u(strConcat, "/", false)) {
                    strConcat = c24.T(getMainUrl(), "/").concat(strConcat);
                }
                server = new Video.Server(cd2.l(i, "link"), cd2.q(getExtractorName(strConcat), " (", str, ")"), strConcat);
            }
            if (server != null) {
                arrayList.add(server);
            }
            i = i2;
        }
        return arrayList;
    }

    public FrembedExtractor(String str) {
        xv1.f(str, "newUrl");
        this.newUrl = str;
        this.name = "Frembed";
        this.defaultUrl = "https://frembed.casa";
        this.mainUrl = c24.J(str) ? "https://frembed.casa" : str;
        this.service = Service.Companion.build(getMainUrl());
    }

    public /* synthetic */ FrembedExtractor(String str, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? "" : str);
    }
}

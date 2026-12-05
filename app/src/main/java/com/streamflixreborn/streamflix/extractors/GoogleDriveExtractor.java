package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.ae3;
import defpackage.b92;
import defpackage.ck3;
import defpackage.kg3;
import defpackage.kh5;
import defpackage.ky1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.pv1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.z82;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class GoogleDriveExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/142.0.0.0 Safari/537.36";
    private final String name = "GoogleDrive";
    private final String mainUrl = "https://drive.google.com";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build(final String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.GoogleDriveExtractor$Service$Companion$build$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("accept", "*/*");
                        ck3VarB.d("accept-language", "it-IT,it;q=0.9,en-US;q=0.8,en;q=0.7");
                        ck3VarB.d("cache-control", "no-cache");
                        ck3VarB.d("origin", str);
                        ck3VarB.d("pragma", "no-cache");
                        ck3VarB.d("priority", "u=1, i");
                        ck3VarB.d("referer", str + "/");
                        ck3VarB.d("sec-ch-ua", "\"Chromium\";v=\"142\", \"Google Chrome\";v=\"142\", \"Not_A Brand\";v=\"99\"");
                        ck3VarB.d("sec-ch-ua-mobile", "?0");
                        ck3VarB.d("sec-ch-ua-platform", "\"Windows\"");
                        ck3VarB.d("sec-fetch-dest", "empty");
                        ck3VarB.d("sec-fetch-mode", "cors");
                        ck3VarB.d("sec-fetch-site", "cross-site");
                        ck3VarB.d("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/142.0.0.0 Safari/537.36");
                        ck3VarB.d("x-browser-channel", "stable");
                        ck3VarB.d("x-browser-copyright", "Copyright 2025 Google LLC. All Rights reserved.");
                        ck3VarB.d("x-browser-validation", "Aj9fzfu+SaGLBY9Oqr3S7RokOtM=");
                        ck3VarB.d("x-browser-year", "2025");
                        ck3VarB.d("x-clientdetails", "appVersion=5.0%20(Windows%20NT%2010.0%3B%20Win64%3B%20x64)%20AppleWebKit%2F537.36%20(KHTML%2C%20like%20Gecko)%20Chrome%2F142.0.0.0%20Safari%2F537.36&platform=Win32&userAgent=Mozilla%2F5.0%20(Windows%20NT%2010.0%3B%20Win64%3B%20x64)%20AppleWebKit%2F537.36%20(KHTML%2C%20like%20Gecko)%20Chrome%2F142.0.0.0%20Safari%2F537.36");
                        ck3VarB.d("x-goog-encode-response-if-executable", "base64");
                        ck3VarB.d("x-javascript-user-agent", "google-api-javascript-client/1.1.0");
                        ck3VarB.d("x-requested-with", "XMLHttpRequest");
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74VarF = t00.f("https://content-workspacevideo-pa.googleapis.com/");
                r74VarF.S = ut2Var;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        @mg1("v1/drive/media/{fileId}/playback")
        Object getPlayback(@tx2("fileId") String str, @me3("key") String str2, @me3("$unique") String str3, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.GoogleDriveExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.GoogleDriveExtractor", f = "GoogleDriveExtractor.kt", l = {32}, m = "extract")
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
            return GoogleDriveExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        GoogleDriveExtractor googleDriveExtractor;
        String str2;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
                googleDriveExtractor = this;
            } else {
                googleDriveExtractor = this;
                anonymousClass1 = googleDriveExtractor.new AnonymousClass1(qj0Var);
            }
        } else {
            googleDriveExtractor = this;
            anonymousClass1 = googleDriveExtractor.new AnonymousClass1(qj0Var);
        }
        Object playback = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(playback);
            Pattern patternCompile = Pattern.compile("/file/d/([^/]+)");
            xv1.e(patternCompile, "compile(...)");
            xv1.f(str, "input");
            b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
            if (b92VarD == null || (str2 = (String) ((z82) b92VarD.a()).get(1)) == null) {
                throw new Exception("File ID not found in URL");
            }
            Service serviceBuild = Service.Companion.build(googleDriveExtractor.getMainUrl());
            anonymousClass1.label = 1;
            playback = serviceBuild.getPlayback(str2, "AIzaSyDVQw45DwoYh632gvsP5vPDqEKvb-Ywnb8", "gc999", anonymousClass1);
            if (playback == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(playback);
        }
        ky1 ky1VarQ = kh5.b(((wl3) playback).q()).h().s("mediaStreamingData").q("hlsManifestUrl");
        String strL = ky1VarQ != null ? ky1VarQ.l() : null;
        if (strL != null) {
            return new Video(strL, null, q82.e(new qw2("Accept", "*/*"), new qw2("Accept-Language", "it-IT,it;q=0.9,en-US;q=0.8,en;q=0.7"), new qw2("Cache-Control", "no-cache"), new qw2("Connection", "keep-alive"), new qw2("Origin", "https://youtube.googleapis.com"), new qw2("Pragma", "no-cache"), new qw2("Referer", "https://youtube.googleapis.com/"), new qw2("Sec-Fetch-Dest", "empty"), new qw2("Sec-Fetch-Mode", "cors"), new qw2("Sec-Fetch-Site", "cross-site"), new qw2("Sec-Fetch-Storage-Access", "active"), new qw2("User-Agent", DEFAULT_USER_AGENT), new qw2("X-Browser-Channel", "stable"), new qw2("X-Browser-Copyright", "Copyright 2025 Google LLC. All Rights reserved."), new qw2("X-Browser-Validation", "Aj9fzfu+SaGLBY9Oqr3S7RokOtM="), new qw2("X-Browser-Year", "2025"), new qw2("sec-ch-ua", "\"Chromium\";v=\"142\", \"Google Chrome\";v=\"142\", \"Not_A Brand\";v=\"99\""), new qw2("sec-ch-ua-mobile", "?0"), new qw2("sec-ch-ua-platform", "\"Windows\""), new qw2("Content-Type", "application/x-www-form-urlencoded")), "application/x-mpegURL", false, false, false, 114, null);
        }
        throw new Exception("HLS manifest URL not found");
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }
}

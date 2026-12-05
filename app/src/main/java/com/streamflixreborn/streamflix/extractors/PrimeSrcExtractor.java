package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.ae3;
import defpackage.cd2;
import defpackage.dj1;
import defpackage.ic0;
import defpackage.j21;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.ut2;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class PrimeSrcExtractor extends Extractor {
    private final String name = "PrimeSrc";
    private final String mainUrl = "https://primesrc.me";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class LinkResponse {
        private final String link;

        public LinkResponse(String str) {
            xv1.f(str, "link");
            this.link = str;
        }

        public static /* synthetic */ LinkResponse copy$default(LinkResponse linkResponse, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = linkResponse.link;
            }
            return linkResponse.copy(str);
        }

        public final String component1() {
            return this.link;
        }

        public final LinkResponse copy(String str) {
            xv1.f(str, "link");
            return new LinkResponse(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LinkResponse) && xv1.a(this.link, ((LinkResponse) obj).link);
        }

        public final String getLink() {
            return this.link;
        }

        public int hashCode() {
            return this.link.hashCode();
        }

        public String toString() {
            return cd2.p("LinkResponse(link=", this.link, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Server {
        private final String key;
        private final String name;

        public Server(String str, String str2) {
            xv1.f(str, "name");
            xv1.f(str2, "key");
            this.name = str;
            this.key = str2;
        }

        public static /* synthetic */ Server copy$default(Server server, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = server.name;
            }
            if ((i & 2) != 0) {
                str2 = server.key;
            }
            return server.copy(str, str2);
        }

        public final String component1() {
            return this.name;
        }

        public final String component2() {
            return this.key;
        }

        public final Server copy(String str, String str2) {
            xv1.f(str, "name");
            xv1.f(str2, "key");
            return new Server(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Server)) {
                return false;
            }
            Server server = (Server) obj;
            return xv1.a(this.name, server.name) && xv1.a(this.key, server.key);
        }

        public final String getKey() {
            return this.key;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.key.hashCode() + (this.name.hashCode() * 31);
        }

        public String toString() {
            return cd2.B("Server(name=", this.name, ", key=", this.key, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ServersResponse {
        private final List<Server> servers;

        public ServersResponse(List<Server> list) {
            xv1.f(list, "servers");
            this.servers = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ServersResponse copy$default(ServersResponse serversResponse, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = serversResponse.servers;
            }
            return serversResponse.copy(list);
        }

        public final List<Server> component1() {
            return this.servers;
        }

        public final ServersResponse copy(List<Server> list) {
            xv1.f(list, "servers");
            return new ServersResponse(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ServersResponse) && xv1.a(this.servers, ((ServersResponse) obj).servers);
        }

        public final List<Server> getServers() {
            return this.servers;
        }

        public int hashCode() {
            return this.servers.hashCode();
        }

        public String toString() {
            return "ServersResponse(servers=" + this.servers + ")";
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

            public final Service build(String str) {
                xv1.f(str, "baseUrl");
                ut2 ut2Var = new ut2(ae3.a());
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2Var;
                r74VarF.p(dj1.a());
                Object objB = r74VarF.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        @mg1
        Object getLink(@qv4 String str, qj0<? super LinkResponse> qj0Var);

        @mg1
        Object getServers(@qv4 String str, qj0<? super ServersResponse> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.PrimeSrcExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.PrimeSrcExtractor", f = "PrimeSrcExtractor.kt", l = {55, 57}, m = "extract")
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
            return PrimeSrcExtractor.this.extract(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.PrimeSrcExtractor$server$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.PrimeSrcExtractor", f = "PrimeSrcExtractor.kt", l = {49}, m = "server")
    public static final class C00071 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00071(qj0<? super C00071> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PrimeSrcExtractor.this.server(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.PrimeSrcExtractor$servers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.PrimeSrcExtractor", f = "PrimeSrcExtractor.kt", l = {25}, m = "servers")
    public static final class C00081 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00081(qj0<? super C00081> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PrimeSrcExtractor.this.servers(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object link = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(link);
            Service serviceBuild = Service.Companion.build(getMainUrl());
            anonymousClass2.label = 1;
            link = serviceBuild.getLink(str, anonymousClass2);
            if (link != tk0Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(link);
            return link;
        }
        o56.d(link);
        String link2 = ((LinkResponse) link).getLink();
        Extractor.Companion companion = Extractor.Companion;
        anonymousClass2.label = 2;
        Object objExtract$default = Extractor.Companion.extract$default(companion, link2, null, anonymousClass2, 2, null);
        return objExtract$default == tk0Var ? tk0Var : objExtract$default;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object server(Video.Type type, qj0<? super Video.Server> qj0Var) {
        C00071 c00071;
        if (qj0Var instanceof C00071) {
            c00071 = (C00071) qj0Var;
            int i = c00071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00071.label = i - Integer.MIN_VALUE;
            } else {
                c00071 = new C00071(qj0Var);
            }
        } else {
            c00071 = new C00071(qj0Var);
        }
        Object objServers = c00071.result;
        Object obj = tk0.R;
        int i2 = c00071.label;
        if (i2 == 0) {
            o56.d(objServers);
            c00071.label = 1;
            objServers = servers(type, c00071);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object servers(Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C00081 c00081;
        String strQ;
        PrimeSrcExtractor primeSrcExtractor;
        if (qj0Var instanceof C00081) {
            c00081 = (C00081) qj0Var;
            int i = c00081.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00081.label = i - Integer.MIN_VALUE;
            } else {
                c00081 = new C00081(qj0Var);
            }
        } else {
            c00081 = new C00081(qj0Var);
        }
        Object servers = c00081.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00081.label;
        try {
            if (i2 == 0) {
                o56.d(servers);
                if (type instanceof Video.Type.Episode) {
                    Video.Type.Episode episode = (Video.Type.Episode) type;
                    strQ = getMainUrl() + "/api/v1/s?tmdb=" + episode.getTvShow().getId() + "&season=" + episode.getSeason().getNumber() + "&episode=" + episode.getNumber() + "&type=tv";
                } else {
                    if (!(type instanceof Video.Type.Movie)) {
                        throw new ke0();
                    }
                    strQ = cd2.q(getMainUrl(), "/api/v1/s?tmdb=", ((Video.Type.Movie) type).getId(), "&type=movie");
                }
                Service serviceBuild = Service.Companion.build(getMainUrl());
                c00081.L$0 = this;
                c00081.label = 1;
                servers = serviceBuild.getServers(strQ, c00081);
                if (servers == tk0Var) {
                    return tk0Var;
                }
                primeSrcExtractor = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                primeSrcExtractor = (PrimeSrcExtractor) c00081.L$0;
                o56.d(servers);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<Server> servers2 = ((ServersResponse) servers).getServers();
            ArrayList arrayList = new ArrayList(kc0.B(servers2, 10));
            for (Server server : servers2) {
                int iIntValue = ((Number) linkedHashMap.getOrDefault(server.getName(), new Integer(0))).intValue() + 1;
                linkedHashMap.put(server.getName(), new Integer(iIntValue));
                arrayList.add(new Video.Server(server.getName() + "-" + server.getKey() + " (PrimeSrc)", server.getName() + (iIntValue > 1 ? " " + iIntValue : "") + " (PrimeSrc)", primeSrcExtractor.getMainUrl() + "/api/v1/l?key=" + server.getKey()));
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }
}

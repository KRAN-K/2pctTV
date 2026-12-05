package defpackage;

import android.content.Context;
import java.util.List;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jm4 {
    public static final jm4 a = new jm4();
    public static final List b = jc0.v(new qw2(420, "Marvel Studios"), new qw2(3, "Pixar"), new qw2(174, "Warner Bros. Pictures"), new qw2(2, "Walt Disney Pictures"), new qw2(1, "Lucasfilm Ltd."), new qw2(429, "DC Entertainment"), new qw2(4, "Paramount"), new qw2(5, "Columbia Pictures"), new qw2(7, "DreamWorks Pictures"), new qw2(33, "Universal Pictures"), new qw2(25, "20th Century Studios"), new qw2(34, "Sony Pictures"), new qw2(1632, "Lionsgate"), new qw2(41077, "A24"), new qw2(10342, "Studio Ghibli"), new qw2(6704, "Illumination"), new qw2(3172, "Blumhouse"), new qw2(53015, "Hallmark"));
    public static final List c = jc0.v(new hm4(213, -1767148, "Netflix", "network"), new hm4(2552, -16777216, "Apple TV+", "network"), new hm4(1024, -16733983, "Prime Video", "network"), new hm4(453, -14882941, "Hulu", "network"), new hm4(2739, -15783332, "Disney+", "network"), new hm4(49, -10874224, "HBO", "network"), new hm4(174, -2545874, "AMC", "network"), new hm4(4330, -16751361, "Paramount+", "network"), new hm4(3186, -13694324, "HBO Max", "network"), new hm4(3353, -16777216, "Peacock", "network"), new hm4(88, -16777216, "FX", "network"), new hm4(67, -5177344, "Showtime", "network"), new hm4(318, -16777216, "STARZ", "network"), new hm4(1112, -756447, "Crunchyroll", "network"), new hm4(384, -11850621, "Hallmark Channel", "network"), new hm4(4, -3665874, "BBC One", "network"));
    public static final List d = jc0.v(new hm4(420, -4186065, "Marvel Studios", "company"), new hm4(2, -15058292, "Disney", "company"), new hm4(3, -16754776, "Pixar", "company"), new hm4(1, -11913432, "Lucasfilm", "company"), new hm4(9993, -14985561, "DC", "company"), new hm4(174, -16756578, "Warner Bros.", "company"), new hm4(4, -14925970, "Paramount", "company"), new hm4(5, -13750738, "Columbia", "company"), new hm4(521, -14786904, "DreamWorks", "company"), new hm4(33, -16036190, "Universal", "company"), new hm4(25, -14935012, "20th Century", "company"), new hm4(34, -14935012, "Sony Pictures", "company"), new hm4(1632, -14935012, "Lionsgate", "company"), new hm4(41077, -14935012, "A24", "company"), new hm4(10342, -13935988, "Studio Ghibli", "company"), new hm4(6704, -867584, "Illumination", "company"), new hm4(3172, -14935012, "Blumhouse", "company"), new hm4(53015, -11850621, "Hallmark", "company"));
    public static final List e = jc0.v(new qw2(213, "Netflix"), new qw2(2552, "Apple TV+"), new qw2(1024, "Amazon"), new qw2(453, "Hulu"), new qw2(2739, "Disney+"), new qw2(49, "HBO"), new qw2(174, "AMC"), new qw2(4330, "Paramount+"), new qw2(3186, "HBO Max"), new qw2(3353, "Peacock"), new qw2(88, "FX"), new qw2(67, "Showtime"), new qw2(318, "STARZ"), new qw2(1112, "Crunchyroll"), new qw2(384, "Hallmark Channel"), new qw2(4, "BBC One"));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Object a(Context context, gm4 gm4Var, int i, sj0 sj0Var) {
        String str = gm4Var.a;
        int i2 = gm4Var.b;
        switch (str.hashCode()) {
            case -1068259517:
                if (str.equals("movies")) {
                    return me4.a.n0(i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case -982462500:
                if (str.equals("trending_tv")) {
                    return me4.a.C0(i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case -581554660:
                if (str.equals("on_the_air")) {
                    return me4.a.g0(i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case -567202649:
                if (str.equals("continue")) {
                    if (i <= 1) {
                        return d24.c(context);
                    }
                    return j21.R;
                }
                return me4.a.A0(i, sj0Var);
            case -469912656:
                if (str.equals("box_office")) {
                    return me4.a.k(i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case -265765143:
                if (str.equals("userlist")) {
                    if (i <= 1) {
                        return me4.a.E(cw4.f(context, i2), sj0Var);
                    }
                    return j21.R;
                }
                return me4.a.A0(i, sj0Var);
            case 3714:
                if (str.equals("tv")) {
                    return me4.a.o0(i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case 92962932:
                if (str.equals("anime")) {
                    return me4.a.i(i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case 98240899:
                if (str.equals("genre")) {
                    return me4.a.d0(i2, i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case 116351002:
                if (str.equals("top_rated")) {
                    return me4.a.y0(i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case 174187719:
                if (str.equals("top_rated_tv")) {
                    return me4.a.z0(i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case 466520183:
                if (str.equals("tv_anime")) {
                    return me4.a.j(i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case 471798150:
                if (str.equals("tv_genre")) {
                    return me4.a.D0(i2, i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case 950484093:
                if (str.equals("company")) {
                    return me4.a.c0(i2, i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case 1091627973:
                if (str.equals("now_playing")) {
                    return me4.a.f0(i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            case 1437916763:
                if (str.equals("recommended")) {
                    if (i <= 1) {
                        return df6.f(0, 6, sj0Var, context);
                    }
                    return j21.R;
                }
                return me4.a.A0(i, sj0Var);
            case 1843485230:
                if (str.equals("network")) {
                    return me4.a.E0(i2, i, sj0Var);
                }
                return me4.a.A0(i, sj0Var);
            default:
                return me4.a.A0(i, sj0Var);
        }
    }

    public static String c(TmdbMovie tmdbMovie) {
        return t00.l(tmdbMovie.getId(), "_", xv1.a(tmdbMovie.getMediaType(), "tv") ? "tv" : "movie");
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x010a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x013b  */
    /* JADX WARN: Code duplicated, block: B:65:0x014f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0165  */
    /* JADX WARN: Code duplicated, block: B:71:0x0176  */
    /* JADX WARN: Code duplicated, block: B:73:0x018d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0193  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00d5 -> B:40:0x00e2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.io.Serializable b(android.content.Context r20, defpackage.gm4 r21, int r22, java.util.Set r23, defpackage.sj0 r24) {
        /*
            Method dump skipped, instruction units count: 543
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm4.b(android.content.Context, gm4, int, java.util.Set, sj0):java.io.Serializable");
    }
}

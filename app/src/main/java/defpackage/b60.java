package defpackage;

import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b60 {
    public static final List a;
    public static final List b;
    public static final List c;

    static {
        Integer numValueOf = Integer.valueOf(R.string.genre_action);
        a60 a60Var = new a60(28, false, numValueOf, "Action");
        Integer numValueOf2 = Integer.valueOf(R.string.genre_comedy);
        a60 a60Var2 = new a60(35, false, numValueOf2, "Comedy");
        Integer numValueOf3 = Integer.valueOf(R.string.genre_animation);
        a60 a60Var3 = new a60(16, false, numValueOf3, "Animation");
        a60 a60Var4 = new a60(10751, false, null, "Family");
        Integer numValueOf4 = Integer.valueOf(R.string.genre_horror);
        a60 a60Var5 = new a60(27, false, numValueOf4, "Horror");
        Integer numValueOf5 = Integer.valueOf(R.string.genre_scifi);
        a60 a60Var6 = new a60(878, false, numValueOf5, "Science Fiction");
        Integer numValueOf6 = Integer.valueOf(R.string.genre_thriller);
        a60 a60Var7 = new a60(53, false, numValueOf6, "Thriller");
        a60 a60Var8 = new a60(80, false, null, "Crime");
        a60 a60Var9 = new a60(12, false, null, "Adventure");
        Integer numValueOf7 = Integer.valueOf(R.string.genre_drama);
        a60 a60Var10 = new a60(18, false, numValueOf7, "Drama");
        Integer numValueOf8 = Integer.valueOf(R.string.genre_romance);
        a = jc0.v(a60Var, a60Var2, a60Var3, a60Var4, a60Var5, a60Var6, a60Var7, a60Var8, a60Var9, a60Var10, new a60(10749, false, numValueOf8, "Romance"), new a60(14, false, null, "Fantasy"), new a60(9648, false, null, "Mystery"), new a60(99, false, null, "Documentary"), new a60(10752, false, null, "War"));
        b = jc0.v(new a60(10759, true, numValueOf, "Action & Adventure"), new a60(35, true, numValueOf2, "Comedy"), new a60(18, true, numValueOf7, "Drama"), new a60(80, true, null, "Crime"), new a60(10765, true, numValueOf5, "Sci-Fi & Fantasy"), new a60(9648, true, null, "Mystery"), new a60(16, true, numValueOf3, "Animation"), new a60(10764, true, null, "Reality"), new a60(99, true, null, "Documentary"), new a60(10762, true, null, "Kids"), new a60(10751, true, null, "Family"), new a60(10768, true, null, "War & Politics"));
        c = jc0.v(new a60(28, false, numValueOf, "Action"), new a60(35, false, numValueOf2, "Comedy"), new a60(27, false, numValueOf4, "Horror"), new a60(878, false, numValueOf5, "Science Fiction"), new a60(18, false, numValueOf7, "Drama"), new a60(16, false, numValueOf3, "Animation"), new a60(10749, false, numValueOf8, "Romance"), new a60(53, false, numValueOf6, "Thriller"));
    }
}

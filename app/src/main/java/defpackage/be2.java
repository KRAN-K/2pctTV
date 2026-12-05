package defpackage;

import android.view.View;
import androidx.media3.ui.DefaultTimeBar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class be2 implements Comparator {
    public static final be2 S = new be2(0);
    public static final be2 T = new be2(1);
    public static final be2 U = new be2(2);
    public static final /* synthetic */ be2 V = new be2(3);
    public final /* synthetic */ int R;

    public /* synthetic */ be2(int i) {
        this.R = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object objA;
        Object objA2;
        switch (this.R) {
            case 0:
                return ((tf2) obj).d.compareToIgnoreCase(((tf2) obj2).d);
            case 1:
                return ((tf2) obj).d.compareToIgnoreCase(((tf2) obj2).d);
            case 2:
                return ((tf2) obj).d.compareToIgnoreCase(((tf2) obj2).d);
            case 3:
                g91 g91Var = (g91) obj;
                g91 g91Var2 = (g91) obj2;
                return !g91Var.R.equals(g91Var2.R) ? g91Var.R.compareTo(g91Var2.R) : (g91Var.d() > g91Var2.d() ? 1 : (g91Var.d() == g91Var2.d() ? 0 : -1));
            case 4:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 5:
                return d76.b(Boolean.valueOf(c24.J(((TmdbMovie) obj).getReleaseDate())), Boolean.valueOf(c24.J(((TmdbMovie) obj2).getReleaseDate())));
            case 6:
                Double dValueOf = Double.valueOf(0.0d);
                TmdbMovie tmdbMovie = (TmdbMovie) obj2;
                Double dValueOf2 = tmdbMovie.getVoteCount() >= 50 ? Double.valueOf(tmdbMovie.getVoteAverage()) : dValueOf;
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                if (tmdbMovie2.getVoteCount() >= 50) {
                    dValueOf = Double.valueOf(tmdbMovie2.getVoteAverage());
                }
                return d76.b(dValueOf2, dValueOf);
            case 7:
                String title = ((TmdbMovie) obj).getTitle();
                Locale locale = Locale.ROOT;
                String lowerCase = title.toLowerCase(locale);
                xv1.e(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((TmdbMovie) obj2).getTitle().toLowerCase(locale);
                xv1.e(lowerCase2, "toLowerCase(...)");
                return d76.b(lowerCase, lowerCase2);
            case 8:
                return d76.b(((TmdbMovie) obj2).getReleaseDate(), ((TmdbMovie) obj).getReleaseDate());
            case 9:
                String title2 = ((TmdbMovie) obj2).getTitle();
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = title2.toLowerCase(locale2);
                xv1.e(lowerCase3, "toLowerCase(...)");
                String lowerCase4 = ((TmdbMovie) obj).getTitle().toLowerCase(locale2);
                xv1.e(lowerCase4, "toLowerCase(...)");
                return d76.b(lowerCase3, lowerCase4);
            case 10:
                return d76.b(Boolean.valueOf(((vw0) obj2).e), Boolean.valueOf(((vw0) obj).e));
            case 11:
                String str = (String) obj;
                String str2 = (String) obj2;
                xv1.f(str, "a");
                xv1.f(str2, "b");
                int iMin = Math.min(str.length(), str2.length());
                for (int i = 4; i < iMin; i++) {
                    char cCharAt = str.charAt(i);
                    char cCharAt2 = str2.charAt(i);
                    if (cCharAt != cCharAt2) {
                        if (xv1.g(cCharAt, cCharAt2) < 0) {
                            return -1;
                        }
                        return 1;
                    }
                }
                int length = str.length();
                int length2 = str2.length();
                if (length == length2) {
                    return 0;
                }
                if (length < length2) {
                    return -1;
                }
                return 1;
            case 12:
                return ((pc0) obj2).b() - ((pc0) obj).b();
            case 13:
                WeakHashMap weakHashMap = zz4.a;
                float fM = nz4.m((View) obj);
                float fM2 = nz4.m((View) obj2);
                if (fM > fM2) {
                    return -1;
                }
                return fM < fM2 ? 1 : 0;
            case 14:
                return d76.b(Integer.valueOf(((do0) obj2).d), Integer.valueOf(((do0) obj).d));
            case 15:
                return d76.b(Integer.valueOf(((do0) obj2).d), Integer.valueOf(((do0) obj).d));
            case 16:
                return d76.b(Integer.valueOf(((do0) obj2).d), Integer.valueOf(((do0) obj).d));
            case 17:
                int[] iArr = new int[2];
                ((View) obj).getLocationOnScreen(iArr);
                Integer numValueOf = Integer.valueOf(iArr[0]);
                int[] iArr2 = new int[2];
                ((View) obj2).getLocationOnScreen(iArr2);
                return d76.b(numValueOf, Integer.valueOf(iArr2[0]));
            case 18:
                return d76.b(Boolean.valueOf(((xn) obj2).f), Boolean.valueOf(((xn) obj).f));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((iv0) obj).a - ((iv0) obj2).a;
            case 20:
                Integer num = 0;
                f81 f81Var = ((h81) obj).e;
                Integer num2 = (f81Var == null || !f81Var.g) ? num : 1;
                f81 f81Var2 = ((h81) obj2).e;
                if (f81Var2 != null && f81Var2.g) {
                    num = 1;
                }
                return d76.b(num2, num);
            case 21:
                Object obj3 = 0L;
                try {
                    Object value = ((Map.Entry) obj).getValue();
                    xv1.d(value, "null cannot be cast to non-null type kotlin.String");
                    objA = Long.valueOf(new tw1((String) value).u(0L, "t"));
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = obj3;
                }
                Long l = (Long) objA;
                try {
                    Object value2 = ((Map.Entry) obj2).getValue();
                    xv1.d(value2, "null cannot be cast to non-null type kotlin.String");
                    objA2 = Long.valueOf(new tw1((String) value2).u(0L, "t"));
                    break;
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                return d76.b(l, (Long) (objA2 instanceof dm3 ? 0L : objA2));
            case 22:
                tg1 tg1Var = (tg1) obj;
                tg1 tg1Var2 = (tg1) obj2;
                RecyclerView recyclerView = tg1Var.d;
                if ((recyclerView == null) == (tg1Var2.d == null)) {
                    boolean z = tg1Var.a;
                    if (z == tg1Var2.a) {
                        int i2 = tg1Var2.b - tg1Var.b;
                        if (i2 != 0) {
                            return i2;
                        }
                        int i3 = tg1Var.c - tg1Var2.c;
                        if (i3 != 0) {
                            return i3;
                        }
                        return 0;
                    }
                    if (z) {
                        return -1;
                    }
                } else if (recyclerView != null) {
                    return -1;
                }
                return 1;
            case 23:
                String title3 = ((TmdbMovie) obj).getTitle();
                Locale locale3 = Locale.ROOT;
                String lowerCase5 = title3.toLowerCase(locale3);
                xv1.e(lowerCase5, "toLowerCase(...)");
                String lowerCase6 = ((TmdbMovie) obj2).getTitle().toLowerCase(locale3);
                xv1.e(lowerCase6, "toLowerCase(...)");
                return d76.b(lowerCase5, lowerCase6);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return d76.b(Double.valueOf(((TmdbMovie) obj2).getVoteAverage()), Double.valueOf(((TmdbMovie) obj).getVoteAverage()));
            case 25:
                return d76.b(((TmdbMovie) obj2).getReleaseDate(), ((TmdbMovie) obj).getReleaseDate());
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                String title4 = ((TmdbMovie) obj2).getTitle();
                Locale locale4 = Locale.ROOT;
                String lowerCase7 = title4.toLowerCase(locale4);
                xv1.e(lowerCase7, "toLowerCase(...)");
                String lowerCase8 = ((TmdbMovie) obj).getTitle().toLowerCase(locale4);
                xv1.e(lowerCase8, "toLowerCase(...)");
                return d76.b(lowerCase7, lowerCase8);
            case 27:
                return d76.b((Comparable) ((vk4) obj2).R, (Comparable) ((vk4) obj).R);
            case 28:
                return d76.b(Long.valueOf(((ym1) obj).a), Long.valueOf(((ym1) obj2).a));
            default:
                return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    }
}

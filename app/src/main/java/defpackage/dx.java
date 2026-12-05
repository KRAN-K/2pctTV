package defpackage;

import android.util.Rational;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.text.CollationKey;
import java.text.Collator;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.StreamSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dx implements Comparator {
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ dx(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x010a  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        f81 f81Var;
        f81 f81Var2;
        int i;
        int i2 = 0;
        switch (this.R) {
            case 0:
                int iCompare = ((be2) this.S).compare(obj, obj2);
                return iCompare != 0 ? iCompare : d76.b(((TmdbMovie) obj).getReleaseDate(), ((TmdbMovie) obj2).getReleaseDate());
            case 1:
                int iCompare2 = ((be2) this.S).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : d76.b(Integer.valueOf(((TmdbMovie) obj2).getVoteCount()), Integer.valueOf(((TmdbMovie) obj).getVoteCount()));
            case 2:
                Locale locale = (Locale) this.S;
                Collator collator = Collator.getInstance(locale);
                String str = (String) ((qw2) obj).R;
                CollationKey collationKey = collator.getCollationKey(c24.f0(str, "  ", str));
                Collator collator2 = Collator.getInstance(locale);
                String str2 = (String) ((qw2) obj2).R;
                return d76.b(collationKey, collator2.getCollationKey(c24.f0(str2, "  ", str2)));
            case 3:
                Integer num = 0;
                int iCompare3 = ((v81) this.S).compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                Set set = z81.o;
                return d76.b(set.contains(((h81) obj).a.getProvider()) ? 1 : num, set.contains(((h81) obj2).a.getProvider()) ? 1 : 0);
            case 4:
                Integer num2 = 0;
                int iCompare4 = ((dx) this.S).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                Set set2 = z81.j;
                return d76.b(set2.contains(((h81) obj).a.getProvider()) ? 1 : num2, set2.contains(((h81) obj2).a.getProvider()) ? 1 : 0);
            case 5:
                Integer num3 = 0;
                int iCompare5 = ((u81) this.S).compare(obj, obj2);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                h81 h81Var = (h81) obj;
                z81 z81Var = z81.a;
                Integer num4 = (!z81.m(h81Var.a.getProvider()) || ((f81Var2 = h81Var.e) != null && f81Var2.a())) ? num3 : 1;
                h81 h81Var2 = (h81) obj2;
                if (z81.m(h81Var2.a.getProvider()) && ((f81Var = h81Var2.e) == null || !f81Var.a())) {
                    num3 = 1;
                }
                return d76.b(num4, num3);
            case 6:
                int iCompare6 = ((p81) this.S).compare(obj, obj2);
                return iCompare6 != 0 ? iCompare6 : d76.b(Long.valueOf(((h81) obj).c), Long.valueOf(((h81) obj2).c));
            case 7:
                int iCompare7 = ((be2) this.S).compare(obj, obj2);
                return iCompare7 != 0 ? iCompare7 : d76.b((Comparable) ((vk4) obj2).S, (Comparable) ((vk4) obj).S);
            case 8:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.S;
                int iCompareTo = Boolean.valueOf(materialButton.i0).compareTo(Boolean.valueOf(materialButton2.i0));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            case 9:
                int iCompare8 = ((bh) this.S).compare(obj, obj2);
                if (iCompare8 != 0) {
                    return iCompare8;
                }
                qw2 qw2Var = (qw2) obj2;
                qw2 qw2Var2 = (qw2) obj;
                return d76.b(Integer.valueOf(((lj4) qw2Var.R).a(((Number) qw2Var.S).intValue()).A), Integer.valueOf(((lj4) qw2Var2.R).a(((Number) qw2Var2.S).intValue()).A));
            case 10:
                int iCompare9 = ((bh) this.S).compare(obj, obj2);
                return iCompare9 != 0 ? iCompare9 : d76.b(Integer.valueOf(((du1) obj).a), Integer.valueOf(((du1) obj2).a));
            case 11:
                int i3 = ((i33) obj).c;
                Integer num5 = (Integer) this.S;
                return d76.b(Integer.valueOf(Math.abs(i3 - num5.intValue())), Integer.valueOf(Math.abs(((i33) obj2).c - num5.intValue())));
            case 12:
                int iCompare10 = ((t81) this.S).compare(obj, obj2);
                return iCompare10 != 0 ? iCompare10 : d76.b(Integer.valueOf(((i33) obj2).e), Integer.valueOf(((i33) obj).e));
            case 13:
                Rational rational = (Rational) obj2;
                Rational rational2 = (Rational) this.S;
                float fFloatValue = ((Rational) obj).floatValue();
                float fFloatValue2 = rational2.floatValue();
                float f = fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
                float fFloatValue3 = rational.floatValue();
                float fFloatValue4 = rational2.floatValue();
                return Float.compare(fFloatValue3 > fFloatValue4 ? fFloatValue4 / fFloatValue3 : fFloatValue3 / fFloatValue4, f);
            case 14:
                int iCompare11 = ((p42) this.S).compare(obj, obj2);
                return iCompare11 != 0 ? iCompare11 : d76.b(Integer.valueOf(((TmdbMovie) obj2).getVoteCount()), Integer.valueOf(((TmdbMovie) obj).getVoteCount()));
            case 15:
                StreamSource streamSource = (StreamSource) obj;
                List<String> list = (List) this.S;
                Iterator it = list.iterator();
                int i4 = 0;
                while (true) {
                    i = -1;
                    if (it.hasNext()) {
                        String str3 = (String) it.next();
                        String provider = streamSource.getProvider();
                        if (!k24.n(str3, provider) && (!xv1.a(provider, "VidFast") || !k24.n(str3, "VidKing"))) {
                            i4++;
                        }
                    } else {
                        i4 = -1;
                    }
                }
                if (i4 < 0) {
                    i4 = Integer.MAX_VALUE;
                }
                Integer numValueOf = Integer.valueOf(i4);
                StreamSource streamSource2 = (StreamSource) obj2;
                for (String str4 : list) {
                    String provider2 = streamSource2.getProvider();
                    if (k24.n(str4, provider2) || (xv1.a(provider2, "VidFast") && k24.n(str4, "VidKing"))) {
                        i = i2;
                        return d76.b(numValueOf, Integer.valueOf(i >= 0 ? i : Integer.MAX_VALUE));
                    }
                    i2++;
                }
                return d76.b(numValueOf, Integer.valueOf(i >= 0 ? i : Integer.MAX_VALUE));
            case 16:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                Map map = (Map) this.S;
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj2;
                return d76.b((Long) map.get(tmdbMovie.getMediaType() + ":" + tmdbMovie.getId()), (Long) map.get(tmdbMovie2.getMediaType() + ":" + tmdbMovie2.getId()));
            case 17:
                int[] iArr = (int[]) this.S;
                ((View) obj).getLocationOnScreen(iArr);
                Integer numValueOf2 = Integer.valueOf(iArr[0]);
                ((View) obj2).getLocationOnScreen(iArr);
                return d76.b(numValueOf2, Integer.valueOf(iArr[0]));
            default:
                int iCompare12 = ((nn4) this.S).compare(obj, obj2);
                return iCompare12 != 0 ? iCompare12 : d76.b(Integer.valueOf(((TmdbMovie) obj2).getVoteCount()), Integer.valueOf(((TmdbMovie) obj).getVoteCount()));
        }
    }
}

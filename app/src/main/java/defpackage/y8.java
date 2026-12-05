package defpackage;

import android.content.Context;
import java.util.Locale;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y8 {
    public static final Object a = q82.e(new qw2("G", 0), new qw2("PG", 6), new qw2("PG-13", 13), new qw2("R", 17), new qw2("NC-17", 18), new qw2("X", 18), new qw2("TV-Y", 0), new qw2("TV-Y7", 7), new qw2("TV-G", 0), new qw2("TV-PG", 6), new qw2("TV-14", 14), new qw2("TV-MA", 17), new qw2("U", 0), new qw2("UC", 0), new qw2("PG-UK", 6), new qw2("12A", 12), new qw2("R18", 18), new qw2("AL", 0), new qw2("AA", 0), new qw2("E", 0), new qw2("M", 15), new qw2("MA15+", 15), new qw2("R18+", 18), new qw2("X18+", 18), new qw2("AO", 18), new qw2("ALL", 0), new qw2("TP", 0), new qw2("T", 0), new qw2("0+", 0));

    public static String a(Context context, String str) {
        String string;
        String str2;
        Integer numK;
        if (str == null || (string = c24.p0(str).toString()) == null) {
            return null;
        }
        String upperCase = string.toUpperCase(Locale.ROOT);
        xv1.e(upperCase, "toUpperCase(...)");
        if (c24.J(upperCase)) {
            return null;
        }
        String string2 = context.getString(R.string.rating_all);
        xv1.e(string2, "getString(...)");
        String str3 = (String) q82.e(new qw2("G", string2), new qw2("PG", "6+"), new qw2("PG-13", "13+"), new qw2("R", "17+"), new qw2("NC-17", "18+"), new qw2("TV-Y", string2), new qw2("TV-Y7", "7+"), new qw2("TV-G", string2), new qw2("TV-PG", "6+"), new qw2("TV-14", "14+"), new qw2("TV-MA", "18+"), new qw2("U", string2), new qw2("12A", "12+"), new qw2("15", "15+"), new qw2("AL", string2)).get(upperCase);
        if (str3 != null) {
            return str3;
        }
        Integer numK2 = j24.k(c24.T(upperCase, "+"));
        if (numK2 != null) {
            if (numK2.intValue() <= 0) {
                return string2;
            }
            return numK2 + "+";
        }
        b92 b92VarA = b56.a(t00.x("^(\\d{1,2})", "compile(...)", upperCase, "matcher(...)"), 0, upperCase);
        if (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null || (numK = j24.k(str2)) == null) {
            if (upperCase.equalsIgnoreCase("NR") || upperCase.equalsIgnoreCase("UNRATED") || upperCase.equals("NA")) {
                return null;
            }
            return upperCase;
        }
        return numK.intValue() + "+";
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.util.Map] */
    public static Integer b(String str) {
        String string;
        int iHashCode;
        String str2;
        Integer numK;
        if (str != null && (string = c24.p0(str).toString()) != null) {
            String upperCase = string.toUpperCase(Locale.ROOT);
            xv1.e(upperCase, "toUpperCase(...)");
            if (c24.J(upperCase)) {
                upperCase = null;
            }
            if (upperCase != null && ((iHashCode = upperCase.hashCode()) == 45 ? !upperCase.equals("-") : iHashCode == 2483 ? !upperCase.equals("NA") : !(iHashCode == 2500 ? upperCase.equals("NR") : iHashCode == 76480 ? upperCase.equals("N/A") : iHashCode == 439223403 && upperCase.equals("UNRATED")))) {
                Integer num = (Integer) a.get(upperCase);
                if (num != null) {
                    return Integer.valueOf(num.intValue());
                }
                b92 b92VarA = b56.a(t00.x("^(\\d{1,2})", "compile(...)", upperCase, "matcher(...)"), 0, upperCase);
                if (b92VarA != null && (str2 = (String) ((z82) b92VarA.a()).get(1)) != null && (numK = j24.k(str2)) != null) {
                    return Integer.valueOf(q46.d(numK.intValue(), 0, 21));
                }
            }
        }
        return null;
    }
}

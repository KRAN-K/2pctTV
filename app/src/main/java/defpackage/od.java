package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class od {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static j62 b(Configuration configuration) {
        return j62.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(j62 j62Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(j62Var.a.a.toLanguageTags()));
    }

    public static void d(Configuration configuration, j62 j62Var) {
        configuration.setLocales(LocaleList.forLanguageTags(j62Var.a.a.toLanguageTags()));
    }
}

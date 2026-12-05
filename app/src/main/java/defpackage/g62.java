package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g62 {
    public static final List a = jc0.v(TranslateLanguage.ENGLISH, "am", TranslateLanguage.ARABIC, TranslateLanguage.BULGARIAN, TranslateLanguage.BENGALI, TranslateLanguage.CATALAN, TranslateLanguage.CZECH, TranslateLanguage.DANISH, TranslateLanguage.GERMAN, TranslateLanguage.GREEK, TranslateLanguage.SPANISH, TranslateLanguage.ESTONIAN, TranslateLanguage.PERSIAN, TranslateLanguage.FINNISH, TranslateLanguage.FRENCH, TranslateLanguage.GUJARATI, TranslateLanguage.HEBREW, TranslateLanguage.HINDI, TranslateLanguage.CROATIAN, TranslateLanguage.HUNGARIAN, TranslateLanguage.INDONESIAN, TranslateLanguage.ITALIAN, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, "lg", TranslateLanguage.LITHUANIAN, TranslateLanguage.LATVIAN, "ml", TranslateLanguage.MARATHI, TranslateLanguage.MALAY, "nb", TranslateLanguage.DUTCH, "or", "pa", TranslateLanguage.POLISH, TranslateLanguage.PORTUGUESE, TranslateLanguage.ROMANIAN, TranslateLanguage.RUSSIAN, TranslateLanguage.SLOVAK, "sr", TranslateLanguage.SWEDISH, TranslateLanguage.SWAHILI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, TranslateLanguage.THAI, TranslateLanguage.TAGALOG, TranslateLanguage.TURKISH, TranslateLanguage.UKRAINIAN, TranslateLanguage.URDU, TranslateLanguage.VIETNAMESE, "zh-CN");
    public static final List b = jc0.v(TranslateLanguage.ENGLISH, TranslateLanguage.SPANISH, TranslateLanguage.CHINESE, TranslateLanguage.HINDI, TranslateLanguage.ARABIC, TranslateLanguage.FRENCH, TranslateLanguage.PORTUGUESE, TranslateLanguage.RUSSIAN, TranslateLanguage.GERMAN, TranslateLanguage.JAPANESE);
    public static final WeakHashMap c = new WeakHashMap();

    public static void a(Context context, df1 df1Var) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        if (applicationContext.getSharedPreferences("clipbox_prefs", 0).getBoolean("debug_force_tv", false)) {
            Configuration configuration = new Configuration();
            configuration.uiMode = (context.getResources().getConfiguration().uiMode & 48) | 4;
            try {
                df1Var.invoke(configuration);
            } catch (Throwable th) {
                o56.a(th);
            }
        }
    }

    public static String b(Context context) {
        String string = context.getSharedPreferences("clipbox_prefs", 0).getString(TMDb3.Params.Key.LANGUAGE, "system");
        if (string == null) {
            string = "system";
        }
        if (!string.equals("system")) {
            return string;
        }
        String languageTag = d().toLanguageTag();
        xv1.e(languageTag, "toLanguageTag(...)");
        return languageTag;
    }

    public static String c(String str) {
        xv1.f(str, "tag");
        Locale localeE = e(str);
        String displayName = localeE.getDisplayName(localeE);
        if (c24.J(displayName)) {
            displayName = localeE.getDisplayName(Locale.ENGLISH);
        }
        xv1.c(displayName);
        if (displayName.length() <= 0) {
            return displayName;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = displayName.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? p66.f(cCharAt, localeE) : String.valueOf(cCharAt)));
        String strSubstring = displayName.substring(1);
        xv1.e(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    public static Locale d() {
        Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        if (locale != null) {
            return locale;
        }
        Locale locale2 = Locale.ENGLISH;
        xv1.e(locale2, "ENGLISH");
        return locale2;
    }

    public static Locale e(String str) {
        xv1.f(str, "tag");
        if (!c24.x(str, '-')) {
            return new Locale(str);
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        xv1.e(localeForLanguageTag, "forLanguageTag(...)");
        return localeForLanguageTag;
    }

    public static ae0 f(df1 df1Var, df1 df1Var2) {
        return d76.a(new f62(0, df1Var), new f62(1, df1Var2));
    }

    public static float g(Context context) {
        Object objA;
        if (!c96.c(context)) {
            return 1.0f;
        }
        try {
            objA = Float.valueOf(q46.c(context.getSharedPreferences("clipbox_prefs", 0).getFloat("tv_ui_scale", 0.85f), 0.78f, 1.2f));
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object objValueOf = Float.valueOf(1.0f);
        if (objA instanceof dm3) {
            objA = objValueOf;
        }
        return ((Number) objA).floatValue();
    }

    public static Context h(Context context) {
        pa.e();
        String string = context.getSharedPreferences("clipbox_prefs", 0).getString(TMDb3.Params.Key.LANGUAGE, "system");
        if (string == null) {
            string = "system";
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        boolean z = applicationContext.getSharedPreferences("clipbox_prefs", 0).getBoolean("debug_force_tv", false);
        float fG = g(context);
        if (string.equals("system") && !z && fG == 1.0f) {
            Locale.setDefault(d());
            return context;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        if (string.equals("system")) {
            Locale.setDefault(d());
        } else {
            Locale localeE = e(string);
            Locale.setDefault(localeE);
            configuration.setLocale(localeE);
            configuration.setLayoutDirection(localeE);
            configuration.setLocales(new LocaleList(localeE));
        }
        if (z) {
            configuration.uiMode = (configuration.uiMode & (-16)) | 4;
        }
        if (fG != 1.0f) {
            float f = configuration.densityDpi;
            int i = (int) (fG * f);
            if (i > 0) {
                float f2 = f / i;
                configuration.densityDpi = i;
                configuration.screenWidthDp = (int) (configuration.screenWidthDp * f2);
                configuration.screenHeightDp = (int) (configuration.screenHeightDp * f2);
                configuration.smallestScreenWidthDp = (int) (configuration.smallestScreenWidthDp * f2);
            }
        }
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        xv1.e(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return contextCreateConfigurationContext;
    }
}

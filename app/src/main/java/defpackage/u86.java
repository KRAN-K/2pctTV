package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class u86 {
    public static Constructor a;

    public static Object a(Method method, Class cls, Object obj, Object[] objArr) throws NoSuchMethodException {
        Constructor declaredConstructor = a;
        if (declaredConstructor == null) {
            declaredConstructor = r2.n().getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            a = declaredConstructor;
        }
        return r2.q(declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    public static CharSequence b(zc zcVar) {
        String string = zcVar.getString(R.string.premium_terms_notice);
        xv1.e(string, "getString(...)");
        String string2 = zcVar.getString(R.string.premium_terms_link);
        xv1.e(string2, "getString(...)");
        int iH = c24.H(string, string2, 0, true, 2);
        if (c24.J(string2) || iH < 0) {
            return string;
        }
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new UnderlineSpan(), iH, string2.length() + iH, 33);
        spannableString.setSpan(new ForegroundColorSpan(zcVar.getColor(R.color.text_secondary)), iH, string2.length() + iH, 33);
        return spannableString;
    }
}

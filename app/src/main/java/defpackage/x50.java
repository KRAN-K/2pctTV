package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x50 {
    public static final List a = jc0.v(new qw2("voice", Integer.valueOf(R.string.cast_role_voice)), new qw2("uncredited", Integer.valueOf(R.string.cast_role_uncredited)), new qw2("archive footage", Integer.valueOf(R.string.cast_role_archive)));

    public static String a(Context context, String str) {
        int iL;
        Object next;
        xv1.f(str, "character");
        String string = c24.r0(str).toString();
        if (k24.m(string, ")", false) && (iL = c24.L(string, '(', 0, 6)) > 0) {
            String strSubstring = string.substring(iL + 1, string.length() - 1);
            xv1.e(strSubstring, "substring(...)");
            String lowerCase = c24.p0(strSubstring).toString().toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            Iterator it = a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!xv1.a(((qw2) next).R, lowerCase));
            qw2 qw2Var = (qw2) next;
            if (qw2Var != null) {
                String strSubstring2 = string.substring(0, iL);
                xv1.e(strSubstring2, "substring(...)");
                String string2 = context.getString(R.string.cast_role_fmt, c24.r0(strSubstring2).toString(), context.getString(((Number) qw2Var.S).intValue()));
                xv1.e(string2, "getString(...)");
                return string2;
            }
        }
        return str;
    }
}

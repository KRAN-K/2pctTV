package defpackage;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b92 implements y82 {
    public final Matcher a;
    public final CharSequence b;
    public final a92 c;
    public z82 d;

    public b92(Matcher matcher, CharSequence charSequence) {
        xv1.f(charSequence, "input");
        this.a = matcher;
        this.b = charSequence;
        this.c = new a92(this);
    }

    public final List a() {
        if (this.d == null) {
            this.d = new z82(this, 0);
        }
        z82 z82Var = this.d;
        xv1.c(z82Var);
        return z82Var;
    }

    public final mv1 b() {
        Matcher matcher = this.a;
        return q46.h(matcher.start(), matcher.end());
    }

    public final String c() {
        String strGroup = this.a.group();
        xv1.e(strGroup, "group(...)");
        return strGroup;
    }

    public final b92 d() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        xv1.e(matcher2, "matcher(...)");
        return b56.a(matcher2, iEnd, charSequence);
    }
}

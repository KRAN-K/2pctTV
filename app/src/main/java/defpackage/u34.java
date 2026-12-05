package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u34 {
    public static final mi3 a;
    public static final mi3 b;
    public static final mi3 c;
    public static final mi3 d;
    public static final mi3 e;
    public static final mi3 f;

    static {
        ni3 ni3Var = ni3.IGNORE_CASE;
        a = new mi3("\\b(?:https?://|www\\.)\\S+|\\b[\\w-]+\\.(?:com|org|net|info|tv|co|io|me|ru)\\b", ni3Var);
        ni3 ni3Var2 = ni3.COMMENTS;
        b = new mi3("opensubtitles|subscene|addic7ed|podnapisi|yify|yts\\b|subdl|subsource|napisy|legendas|\nbecome\\s+(?:a\\s+)?vip|remove\\s+all\\s+ads|advertise\\s+your|support\\s+us\\s+and", cu3.i(ni3Var, ni3Var2));
        mi3 mi3Var = new mi3("^\\s*[\\[(<~-]*\\s*(?:subtitles?|subs|sync(?:hronization)?|translat\\w+|correct\\w+|\ntranscri\\w+|edited|resync\\w*|encoded|ripped)\\b[^\\n]{0,60}\\bby\\b", cu3.i(ni3Var, ni3Var2));
        c = mi3Var;
        String strPattern = mi3Var.R.pattern();
        xv1.e(strPattern, "pattern(...)");
        d = new mi3(strPattern, cu3.i(ni3Var, ni3Var2, ni3.MULTILINE));
        e = new mi3("^\\d+$");
        f = new mi3("\n{2,}");
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    public static String a(String str) {
        xv1.f(str, "raw");
        if (!c24.J(str)) {
            mi3 mi3Var = b;
            boolean zA = mi3Var.a(str);
            mi3 mi3Var2 = d;
            mi3 mi3Var3 = a;
            if (zA || mi3Var3.a(str) || mi3Var2.a(str)) {
                List listG = f.g(k24.r(k24.q(str, "\r\n", "\n", false), '\r', '\n'));
                if (listG.size() >= 4) {
                    ArrayList arrayList = new ArrayList(listG.size());
                    Iterator it = listG.iterator();
                    int i = 0;
                    int i2 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            jc0.A();
                            throw null;
                        }
                        String str2 = (String) next;
                        Iterator it2 = it;
                        double size = ((double) i2) / ((double) listG.size());
                        boolean z = size < 0.08d || size > 0.92d;
                        if (mi3Var.a(str2) || mi3Var3.a(str2) || (z && mi3Var2.a(str2))) {
                            String string = c24.p0(as3.j(as3.f(as3.f(c24.M(str2), p93.r0), p93.s0), "\n", null, 62)).toString();
                            if (string.length() != 0 && (mi3Var.a(string) || mi3Var3.a(string) || (z && c.a(string)))) {
                                i++;
                            } else {
                                arrayList.add(str2);
                            }
                        } else {
                            arrayList.add(str2);
                        }
                        i2 = i3;
                        it = it2;
                    }
                    if (i != 0 && arrayList.size() >= listG.size() / 2) {
                        return ic0.a0(arrayList, "\n\n", null, null, null, 62);
                    }
                }
            }
        }
        return str;
    }
}

package defpackage;

import java.util.Comparator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e53 implements Comparator {
    public final /* synthetic */ String R;
    public final /* synthetic */ Integer S;
    public final /* synthetic */ Integer T;

    public e53(String str, Integer num, Integer num2) {
        this.R = str;
        this.S = num;
        this.T = num2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        m13 m13Var = (m13) obj2;
        String str = this.R;
        if (c24.J(str) || c24.J(m13Var.f)) {
            i = 0;
        } else {
            String upperCase = m13Var.f.toUpperCase(Locale.ROOT);
            xv1.e(upperCase, "toUpperCase(...)");
            if (c24.w(str, upperCase, false)) {
                i = 10;
            } else {
                i = 0;
            }
        }
        String str2 = m13Var.d;
        Integer num = this.S;
        boolean zA = xv1.a(str2, String.valueOf(num));
        Integer num2 = this.T;
        if (zA && xv1.a(m13Var.e, String.valueOf(num2))) {
            i += 5;
        }
        Integer numValueOf = Integer.valueOf(i);
        m13 m13Var2 = (m13) obj;
        if (!c24.J(str) && !c24.J(m13Var2.f)) {
            String upperCase2 = m13Var2.f.toUpperCase(Locale.ROOT);
            xv1.e(upperCase2, "toUpperCase(...)");
            i2 = c24.w(str, upperCase2, false) ? 10 : 0;
        }
        if (xv1.a(m13Var2.d, String.valueOf(num)) && xv1.a(m13Var2.e, String.valueOf(num2))) {
            i2 += 5;
        }
        return d76.b(numValueOf, Integer.valueOf(i2));
    }
}

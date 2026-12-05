package defpackage;

import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xw2 extends l16 {
    public final /* synthetic */ int a;
    public final Method b;
    public final int c;
    public final xj0 d;
    public final boolean e;

    public /* synthetic */ xw2(Method method, int i, xj0 xj0Var, boolean z, int i2) {
        this.a = i2;
        this.b = method;
        this.c = i;
        this.d = xj0Var;
        this.e = z;
    }

    @Override // defpackage.l16
    public final void e(ik3 ik3Var, Object obj) {
        switch (this.a) {
            case 0:
                Map map = (Map) obj;
                int i = this.c;
                Method method = this.b;
                if (map == null) {
                    throw k06.k(method, i, "Field map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw k06.k(method, i, "Field map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw k06.k(method, i, cd2.p("Field map contained null value for key '", str, "'."), new Object[0]);
                    }
                    xj0 xj0Var = this.d;
                    String str2 = (String) xj0Var.convert(value);
                    if (str2 == null) {
                        throw k06.k(method, i, "Field map value '" + value + "' converted to null by " + xj0Var.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                    }
                    ik3Var.a(str, str2, this.e);
                }
                return;
            case 1:
                Map map2 = (Map) obj;
                int i2 = this.c;
                Method method2 = this.b;
                if (map2 == null) {
                    throw k06.k(method2, i2, "Header map was null.", new Object[0]);
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str3 = (String) entry2.getKey();
                    if (str3 == null) {
                        throw k06.k(method2, i2, "Header map contained null key.", new Object[0]);
                    }
                    Object value2 = entry2.getValue();
                    if (value2 == null) {
                        throw k06.k(method2, i2, cd2.p("Header map contained null value for key '", str3, "'."), new Object[0]);
                    }
                    ik3Var.b(str3, (String) this.d.convert(value2), this.e);
                }
                return;
            default:
                Map map3 = (Map) obj;
                int i3 = this.c;
                Method method3 = this.b;
                if (map3 == null) {
                    throw k06.k(method3, i3, "Query map was null", new Object[0]);
                }
                for (Map.Entry entry3 : map3.entrySet()) {
                    String str4 = (String) entry3.getKey();
                    if (str4 == null) {
                        throw k06.k(method3, i3, "Query map contained null key.", new Object[0]);
                    }
                    Object value3 = entry3.getValue();
                    if (value3 == null) {
                        throw k06.k(method3, i3, cd2.p("Query map contained null value for key '", str4, "'."), new Object[0]);
                    }
                    xj0 xj0Var2 = this.d;
                    String str5 = (String) xj0Var2.convert(value3);
                    if (str5 == null) {
                        throw k06.k(method3, i3, "Query map value '" + value3 + "' converted to null by " + xj0Var2.getClass().getName() + " for key '" + str4 + "'.", new Object[0]);
                    }
                    ik3Var.d(str4, str5, this.e);
                }
                return;
        }
    }
}

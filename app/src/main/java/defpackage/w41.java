package defpackage;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w41 extends e51 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public w41(e51 e51Var) {
        this.a = 1;
        this.c = new e41(new r80(7), 2);
        this.b = e51Var;
    }

    @Override // defpackage.e51
    public void c() {
        switch (this.a) {
            case 1:
                ((IdentityHashMap) ((e41) this.c).get()).clear();
                ((e51) this.b).c();
                break;
        }
    }

    public boolean d(final c11 c11Var, c11 c11Var2) {
        return ((Boolean) ((Map) ((Map) ((e41) this.c).get()).computeIfAbsent(c11Var, bi5.a)).computeIfAbsent(c11Var2, new Function() { // from class: l24
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((e51) this.a.b).b(c11Var, (c11) obj));
            }
        })).booleanValue();
    }

    public w41(String str, String str2, boolean z) {
        this.a = 0;
        qw4.f(str);
        qw4.f(str2);
        this.b = y06.b(str);
        boolean z2 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
        str2 = z2 ? str2.substring(1, str2.length() - 1) : str2;
        String strA = (!z && z2) ? y06.a(str2) : y06.b(str2);
        this.c = strA;
    }
}

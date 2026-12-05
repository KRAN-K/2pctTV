package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d51 extends e51 {
    public final /* synthetic */ int a;
    public final Pattern b;

    public /* synthetic */ d51(Pattern pattern, int i) {
        this.a = i;
        this.b = pattern;
    }

    @Override // defpackage.e51
    public final int a() {
        switch (this.a) {
            case 0:
                return 8;
            case 1:
                return 7;
            case 2:
                return 7;
            default:
                return 8;
        }
    }

    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        switch (this.a) {
            case 0:
                return this.b.matcher(c11Var2.d0()).find();
            case 1:
                return this.b.matcher(c11Var2.X()).find();
            case 2:
                return this.b.matcher((String) c11Var2.W.stream().map(new z01(2)).collect(a24.h(""))).find();
            default:
                c11Var2.getClass();
                return this.b.matcher((String) u06.b(c11Var2, rq2.class).map(new z01(2)).collect(a24.h(""))).find();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return ":matches(" + this.b + ")";
            case 1:
                return ":matchesOwn(" + this.b + ")";
            case 2:
                return ":matchesWholeOwnText(" + this.b + ")";
            default:
                return ":matchesWholeText(" + this.b + ")";
        }
    }
}

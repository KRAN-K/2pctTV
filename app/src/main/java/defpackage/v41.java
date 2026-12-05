package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v41 extends e51 {
    public final /* synthetic */ int a;
    public final String b;

    public /* synthetic */ v41(String str, int i, boolean z) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.e51
    public int a() {
        switch (this.a) {
            case 0:
                return 2;
            case 1:
                return 6;
            case 2:
                return 8;
            case 3:
            case 4:
            case 6:
            default:
                return super.a();
            case 5:
                return 10;
            case 7:
                return 10;
            case 8:
                return 2;
            case 9:
                return 1;
        }
    }

    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        switch (this.a) {
            case 0:
                return c11Var2.u(this.b);
            case 1:
                qi qiVarJ = c11Var2.j();
                qiVarJ.getClass();
                ArrayList arrayList = new ArrayList(qiVarJ.R);
                for (int i = 0; i < qiVarJ.R; i++) {
                    String str = qiVarJ.S[i];
                    if (!qi.q(str)) {
                        arrayList.add(new oi(str, (String) qiVarJ.T[i], qiVarJ));
                    }
                }
                Iterator it = Collections.unmodifiableList(arrayList).iterator();
                while (it.hasNext()) {
                    if (y06.a(((oi) it.next()).R).startsWith(this.b)) {
                        return true;
                    }
                }
                return false;
            case 2:
                return c11Var2.U(this.b);
            case 3:
                return y06.a(c11Var2.R()).contains(this.b);
            case 4:
                return y06.a(c11Var2.X()).contains(this.b);
            case 5:
                return y06.a(c11Var2.d0()).contains(this.b);
            case 6:
                return ((String) c11Var2.W.stream().map(new z01(2)).collect(a24.h(""))).contains(this.b);
            case 7:
                c11Var2.getClass();
                return ((String) u06.b(c11Var2, rq2.class).map(new z01(2)).collect(a24.h(""))).contains(this.b);
            case 8:
                qi qiVar = c11Var2.X;
                return this.b.equals(qiVar != null ? qiVar.m(TranslateLanguage.INDONESIAN) : "");
            case 9:
                return c11Var2.x(this.b);
            case 10:
                return c11Var2.U.S.endsWith(this.b);
            default:
                return c11Var2.U.S.startsWith(this.b);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return cd2.p("[", this.b, "]");
            case 1:
                return cd2.p("[^", this.b, "]");
            case 2:
                return t00.z(".", this.b);
            case 3:
                return cd2.p(":containsData(", this.b, ")");
            case 4:
                return cd2.p(":containsOwn(", this.b, ")");
            case 5:
                return cd2.p(":contains(", this.b, ")");
            case 6:
                return cd2.p(":containsWholeOwnText(", this.b, ")");
            case 7:
                return cd2.p(":containsWholeText(", this.b, ")");
            case 8:
                return t00.z("#", this.b);
            case 9:
                return this.b;
            case 10:
                return t00.z("*|", this.b);
            default:
                return t00.p(this.b, "|*");
        }
    }

    public v41(String str, int i) {
        this.a = i;
        switch (i) {
            case 3:
                this.b = y06.a(str);
                break;
            case 4:
                StringBuilder sbB = a24.b();
                a24.a(str, sbB, false);
                this.b = y06.a(a24.i(sbB));
                break;
            case 5:
                StringBuilder sbB2 = a24.b();
                a24.a(str, sbB2, false);
                this.b = y06.a(a24.i(sbB2));
                break;
            default:
                qw4.h(str);
                this.b = y06.a(str);
                break;
        }
    }
}

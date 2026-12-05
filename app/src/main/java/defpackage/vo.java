package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vo extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ tw1 U;
    public final /* synthetic */ u02 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public vo(String str, String str2, tw1 tw1Var, df1 df1Var, int i) {
        super(1);
        this.R = i;
        switch (i) {
            case 1:
                this.S = str;
                this.T = str2;
                this.U = tw1Var;
                this.V = (u02) df1Var;
                super(1);
                break;
            case 2:
                this.S = str;
                this.T = str2;
                this.U = tw1Var;
                this.V = (u02) df1Var;
                super(1);
                break;
            default:
                this.S = str;
                this.T = str2;
                this.U = tw1Var;
                this.V = (u02) df1Var;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [df1, u02] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        ?? r2 = this.V;
        tw1 tw1Var = this.U;
        String str = this.T;
        String str2 = this.S;
        switch (i) {
            case 0:
                String str3 = (String) obj;
                xv1.f(str3, "host");
                cr crVar = cr.a;
                ck3 ck3Var = new ck3();
                ck3Var.h(str3 + str2);
                StringBuilder sb = new StringBuilder("Bearer ");
                sb.append(str);
                ck3Var.d("Authorization", sb.toString());
                cr.h(ck3Var, str2);
                String string = tw1Var.toString();
                xv1.e(string, "toString(...)");
                ck3Var.f("DELETE", im0.n(string, cr.g));
                ul3 ul3VarG = cr.f.b(ck3Var.b()).g();
                int i2 = ul3VarG.U;
                try {
                    wl3 wl3Var = ul3VarG.X;
                    if (wl3Var == null) {
                        throw new Exception("Empty response");
                    }
                    String strQ = wl3Var.q();
                    if (!ul3VarG.f()) {
                        cr.d(i2, str2);
                        throw cr.b(i2, strQ);
                    }
                    Object objInvoke = r2.invoke(new tw1(strQ));
                    ul3VarG.close();
                    return objInvoke;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        s66.a(ul3VarG, th);
                        throw th2;
                    }
                }
            case 1:
                String str4 = (String) obj;
                xv1.f(str4, "host");
                cr crVar2 = cr.a;
                ck3 ck3Var2 = new ck3();
                ck3Var2.h(str4 + str2);
                StringBuilder sb2 = new StringBuilder("Bearer ");
                sb2.append(str);
                ck3Var2.d("Authorization", sb2.toString());
                cr.h(ck3Var2, str2);
                String string2 = tw1Var.toString();
                xv1.e(string2, "toString(...)");
                ck3Var2.f("PATCH", im0.n(string2, cr.g));
                ul3 ul3VarG2 = cr.f.b(ck3Var2.b()).g();
                int i3 = ul3VarG2.U;
                try {
                    wl3 wl3Var2 = ul3VarG2.X;
                    if (wl3Var2 == null) {
                        throw new Exception("Empty response");
                    }
                    String strQ2 = wl3Var2.q();
                    if (!ul3VarG2.f()) {
                        cr.d(i3, str2);
                        throw cr.b(i3, strQ2);
                    }
                    Object objInvoke2 = r2.invoke(new tw1(strQ2));
                    ul3VarG2.close();
                    return objInvoke2;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        s66.a(ul3VarG2, th3);
                        throw th4;
                    }
                }
            default:
                String str5 = (String) obj;
                xv1.f(str5, "host");
                cr crVar3 = cr.a;
                ck3 ck3Var3 = new ck3();
                ck3Var3.h(str5 + str2);
                StringBuilder sb3 = new StringBuilder("Bearer ");
                sb3.append(str);
                ck3Var3.d("Authorization", sb3.toString());
                cr.h(ck3Var3, str2);
                String string3 = tw1Var.toString();
                xv1.e(string3, "toString(...)");
                ck3Var3.f("PUT", im0.n(string3, cr.g));
                ul3 ul3VarG3 = cr.f.b(ck3Var3.b()).g();
                int i4 = ul3VarG3.U;
                try {
                    wl3 wl3Var3 = ul3VarG3.X;
                    if (wl3Var3 == null) {
                        throw new Exception("Empty response");
                    }
                    String strQ3 = wl3Var3.q();
                    if (!ul3VarG3.f()) {
                        cr.d(i4, str2);
                        throw cr.b(i4, strQ3);
                    }
                    Object objInvoke3 = r2.invoke(new tw1(strQ3));
                    ul3VarG3.close();
                    return objInvoke3;
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        s66.a(ul3VarG3, th5);
                        throw th6;
                    }
                }
        }
    }
}

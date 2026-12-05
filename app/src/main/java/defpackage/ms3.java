package defpackage;

import android.app.Activity;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ms3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public boolean S;
    public Object T;
    public Object U;
    public Object V;
    public Object W;
    public String X;
    public String Y;
    public ym3 Z;
    public int a0;
    public final /* synthetic */ nj3 b0;
    public final /* synthetic */ zc c0;
    public final /* synthetic */ u02 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ms3(nj3 nj3Var, zc zcVar, u02 u02Var, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.b0 = nj3Var;
        this.c0 = zcVar;
        this.d0 = u02Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new ms3(this.b0, this.c0, (ns3) this.d0, qj0Var, 0);
            default:
                return new ms3(this.b0, this.c0, (ns3) this.d0, qj0Var, 1);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((ms3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0265  */
    /* JADX WARN: Code duplicated, block: B:117:0x0281  */
    /* JADX WARN: Code duplicated, block: B:118:0x0286  */
    /* JADX WARN: Code duplicated, block: B:121:0x028b  */
    /* JADX WARN: Code duplicated, block: B:124:0x029e  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:129:0x02af  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:134:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:137:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:46:0x0101  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x0119  */
    /* JADX WARN: Code duplicated, block: B:53:0x011b  */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x012d  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0144  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148  */
    /* JADX WARN: Code duplicated, block: B:68:0x0158  */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:72:0x016d  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object objB;
        String str;
        Object objC;
        String str2;
        s sVar;
        String string;
        cn3 cn3Var;
        Object objB2;
        bf1 bf1Var;
        cn3 cn3Var2;
        boolean z2;
        String str3;
        Activity activity;
        bf1 bf1Var2;
        ym3 ym3Var;
        String str4;
        cn3 cn3Var3;
        ym3 ym3Var2;
        Activity activity2;
        Object objB3;
        Activity activity3;
        cn3 cn3Var4;
        bf1 bf1Var3;
        ym3 ym3Var3;
        boolean z3;
        Object objB4;
        String str5;
        Object objC2;
        String str6;
        String string2;
        cn3 cn3Var5;
        Object objB5;
        cn3 cn3Var6;
        String str7;
        boolean z4;
        String str8;
        Activity activity4;
        bf1 bf1Var4;
        ym3 ym3Var4;
        String str9;
        String str10;
        Activity activity5;
        ym3 ym3Var5;
        Object objB6;
        String str11;
        Activity activity6;
        bf1 bf1Var5;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.a0;
                pu4 pu4Var = pu4.a;
                zc zcVar = this.c0;
                nj3 nj3Var = this.b0;
                if (i != 0) {
                    if (i == 1) {
                        z = this.S;
                        o56.d(obj);
                        objB = obj;
                    } else {
                        if (i == 2) {
                            z = this.S;
                            String str12 = (String) this.T;
                            o56.d(obj);
                            str = str12;
                            objC = obj;
                            str2 = (String) objC;
                            if (!zcVar.isFinishing() && !zcVar.isDestroyed()) {
                                sVar = new s(zcVar, nj3Var, 26);
                                string = nj3Var.q;
                                if (c24.J(string)) {
                                    string = zcVar.getString(R.string.dismiss);
                                    xv1.e(string, "getString(...)");
                                }
                                this.T = sVar;
                                cn3Var = cn3.a;
                                this.U = cn3Var;
                                this.V = zcVar;
                                this.W = str;
                                this.X = str2;
                                this.S = z;
                                this.a0 = 3;
                                if (z) {
                                    objB2 = mk4.b(zcVar, string, this);
                                } else {
                                    objB2 = string;
                                }
                                if (objB2 == tk0Var) {
                                    return tk0Var;
                                }
                                bf1Var = sVar;
                                cn3Var2 = cn3Var;
                                z2 = z;
                                str3 = str2;
                                activity = zcVar;
                                String str13 = (String) objB2;
                                String str14 = nj3Var.r;
                                if (nj3Var.u.equals("1")) {
                                    bf1Var2 = bf1Var;
                                } else {
                                    bf1Var2 = null;
                                }
                                ym3Var = new ym3(str13, str14, bf1Var2);
                                str4 = nj3Var.s;
                                if (c24.J(str4)) {
                                    str4 = null;
                                }
                                if (str4 != null) {
                                    this.T = bf1Var;
                                    this.U = nj3Var;
                                    this.V = cn3Var2;
                                    this.W = activity;
                                    this.X = str;
                                    this.Y = str3;
                                    this.Z = ym3Var;
                                    this.a0 = 4;
                                    if (z2) {
                                        objB3 = mk4.b(zcVar, str4, this);
                                    } else {
                                        objB3 = str4;
                                    }
                                    if (objB3 == tk0Var) {
                                        return tk0Var;
                                    }
                                    activity3 = activity;
                                    cn3Var4 = cn3Var2;
                                    bf1Var3 = bf1Var;
                                    ym3Var3 = ym3Var;
                                } else {
                                    cn3Var3 = cn3Var2;
                                    ym3Var2 = null;
                                    activity2 = activity;
                                }
                                cn3.b(cn3Var3, activity2, str, str3, ym3Var, ym3Var2, null, (ns3) this.d0, 64);
                            }
                            return pu4Var;
                        }
                        if (i == 3) {
                            boolean z5 = this.S;
                            String str15 = this.X;
                            String str16 = (String) this.W;
                            activity = (Activity) this.V;
                            cn3 cn3Var7 = (cn3) this.U;
                            bf1 bf1Var6 = (bf1) this.T;
                            o56.d(obj);
                            z2 = z5;
                            str3 = str15;
                            bf1Var = bf1Var6;
                            cn3Var2 = cn3Var7;
                            str = str16;
                            objB2 = obj;
                            String str17 = (String) objB2;
                            String str18 = nj3Var.r;
                            if (nj3Var.u.equals("1")) {
                                bf1Var2 = bf1Var;
                            } else {
                                bf1Var2 = null;
                            }
                            ym3Var = new ym3(str17, str18, bf1Var2);
                            str4 = nj3Var.s;
                            if (c24.J(str4)) {
                                str4 = null;
                            }
                            if (str4 != null) {
                                this.T = bf1Var;
                                this.U = nj3Var;
                                this.V = cn3Var2;
                                this.W = activity;
                                this.X = str;
                                this.Y = str3;
                                this.Z = ym3Var;
                                this.a0 = 4;
                                if (z2) {
                                    objB3 = mk4.b(zcVar, str4, this);
                                } else {
                                    objB3 = str4;
                                }
                                if (objB3 == tk0Var) {
                                    return tk0Var;
                                }
                                activity3 = activity;
                                cn3Var4 = cn3Var2;
                                bf1Var3 = bf1Var;
                                ym3Var3 = ym3Var;
                            } else {
                                cn3Var3 = cn3Var2;
                                ym3Var2 = null;
                                activity2 = activity;
                            }
                            cn3.b(cn3Var3, activity2, str, str3, ym3Var, ym3Var2, null, (ns3) this.d0, 64);
                            return pu4Var;
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ym3Var3 = this.Z;
                        str3 = this.Y;
                        String str19 = this.X;
                        activity3 = (Activity) this.W;
                        cn3Var4 = (cn3) this.V;
                        nj3Var = (nj3) this.U;
                        bf1Var3 = (bf1) this.T;
                        o56.d(obj);
                        str = str19;
                        objB3 = obj;
                    }
                    String str20 = (String) objB3;
                    String str21 = nj3Var.t;
                    if (!nj3Var.u.equals("2")) {
                        bf1Var3 = null;
                    }
                    ym3Var = ym3Var3;
                    activity2 = activity3;
                    cn3Var3 = cn3Var4;
                    ym3Var2 = new ym3(str20, str21, bf1Var3);
                    cn3.b(cn3Var3, activity2, str, str3, ym3Var, ym3Var2, null, (ns3) this.d0, 64);
                    return pu4Var;
                }
                o56.d(obj);
                z = nj3Var.p;
                String string3 = nj3Var.l;
                if (c24.J(string3)) {
                    string3 = zcVar.getString(R.string.alert_dialog_title);
                    xv1.e(string3, "getString(...)");
                }
                this.S = z;
                this.a0 = 1;
                objB = z ? mk4.b(zcVar, string3, this) : string3;
                if (objB == tk0Var) {
                    return tk0Var;
                }
                str = (String) objB;
                String strD = nj3Var.k;
                if (!nj5.b(strD)) {
                    strD = nj5.d(strD);
                }
                this.T = str;
                this.S = z;
                this.a0 = 2;
                objC = z ? mk4.a.c(zcVar, strD, this) : strD;
                if (objC == tk0Var) {
                    return tk0Var;
                }
                str2 = (String) objC;
                if (!zcVar.isFinishing()) {
                    sVar = new s(zcVar, nj3Var, 26);
                    string = nj3Var.q;
                    if (c24.J(string)) {
                        string = zcVar.getString(R.string.dismiss);
                        xv1.e(string, "getString(...)");
                    }
                    this.T = sVar;
                    cn3Var = cn3.a;
                    this.U = cn3Var;
                    this.V = zcVar;
                    this.W = str;
                    this.X = str2;
                    this.S = z;
                    this.a0 = 3;
                    if (z) {
                        objB2 = mk4.b(zcVar, string, this);
                    } else {
                        objB2 = string;
                    }
                    if (objB2 == tk0Var) {
                        return tk0Var;
                    }
                    bf1Var = sVar;
                    cn3Var2 = cn3Var;
                    z2 = z;
                    str3 = str2;
                    activity = zcVar;
                    String str110 = (String) objB2;
                    String str111 = nj3Var.r;
                    if (nj3Var.u.equals("1")) {
                        bf1Var2 = bf1Var;
                    } else {
                        bf1Var2 = null;
                    }
                    ym3Var = new ym3(str110, str111, bf1Var2);
                    str4 = nj3Var.s;
                    if (c24.J(str4)) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        this.T = bf1Var;
                        this.U = nj3Var;
                        this.V = cn3Var2;
                        this.W = activity;
                        this.X = str;
                        this.Y = str3;
                        this.Z = ym3Var;
                        this.a0 = 4;
                        if (z2) {
                            objB3 = mk4.b(zcVar, str4, this);
                        } else {
                            objB3 = str4;
                        }
                        if (objB3 == tk0Var) {
                            return tk0Var;
                        }
                        activity3 = activity;
                        cn3Var4 = cn3Var2;
                        bf1Var3 = bf1Var;
                        ym3Var3 = ym3Var;
                        String str22 = (String) objB3;
                        String str23 = nj3Var.t;
                        if (!nj3Var.u.equals("2")) {
                            bf1Var3 = null;
                        }
                        ym3Var = ym3Var3;
                        activity2 = activity3;
                        cn3Var3 = cn3Var4;
                        ym3Var2 = new ym3(str22, str23, bf1Var3);
                    } else {
                        cn3Var3 = cn3Var2;
                        ym3Var2 = null;
                        activity2 = activity;
                    }
                    cn3.b(cn3Var3, activity2, str, str3, ym3Var, ym3Var2, null, (ns3) this.d0, 64);
                }
                return pu4Var;
            default:
                bf1 bf1Var7 = (ns3) this.d0;
                tk0 tk0Var2 = tk0.R;
                int i2 = this.a0;
                pu4 pu4Var2 = pu4.a;
                nj3 nj3Var2 = this.b0;
                zc zcVar2 = this.c0;
                if (i2 != 0) {
                    if (i2 == 1) {
                        z3 = this.S;
                        o56.d(obj);
                        objB4 = obj;
                    } else {
                        if (i2 == 2) {
                            z3 = this.S;
                            String str24 = (String) this.T;
                            o56.d(obj);
                            str5 = str24;
                            objC2 = obj;
                            str6 = (String) objC2;
                            if (!zcVar2.isFinishing() && !zcVar2.isDestroyed()) {
                                string2 = nj3Var2.w;
                                if (c24.J(string2)) {
                                    string2 = zcVar2.getString(R.string.first_launch_ok);
                                    xv1.e(string2, "getString(...)");
                                }
                                cn3Var5 = cn3.a;
                                this.T = cn3Var5;
                                this.U = zcVar2;
                                this.V = str5;
                                this.W = str6;
                                this.S = z3;
                                this.a0 = 3;
                                if (z3) {
                                    objB5 = mk4.b(zcVar2, string2, this);
                                } else {
                                    objB5 = string2;
                                }
                                if (objB5 == tk0Var2) {
                                    return tk0Var2;
                                }
                                cn3Var6 = cn3Var5;
                                str7 = str6;
                                z4 = z3;
                                str8 = str5;
                                activity4 = zcVar2;
                                String str25 = (String) objB5;
                                String str26 = nj3Var2.x;
                                if (nj3Var2.A.equals("1")) {
                                    bf1Var4 = bf1Var7;
                                } else {
                                    bf1Var4 = null;
                                }
                                ym3Var4 = new ym3(str25, str26, bf1Var4);
                                str9 = nj3Var2.y;
                                if (c24.J(str9)) {
                                    str9 = null;
                                }
                                if (str9 != null) {
                                    this.T = nj3Var2;
                                    this.U = bf1Var7;
                                    this.V = cn3Var6;
                                    this.W = activity4;
                                    this.X = str8;
                                    this.Y = str7;
                                    this.Z = ym3Var4;
                                    this.a0 = 4;
                                    if (z4) {
                                        objB6 = mk4.b(zcVar2, str9, this);
                                    } else {
                                        objB6 = str9;
                                    }
                                    if (objB6 == tk0Var2) {
                                        return tk0Var2;
                                    }
                                    str11 = str7;
                                    activity6 = activity4;
                                } else {
                                    str10 = str7;
                                    activity5 = activity4;
                                    ym3Var5 = null;
                                }
                                cn3.b(cn3Var6, activity5, str8, str10, ym3Var4, ym3Var5, new we0(zcVar2, 4), null, 128);
                            }
                            return pu4Var2;
                        }
                        if (i2 == 3) {
                            boolean z6 = this.S;
                            str7 = (String) this.W;
                            String str27 = (String) this.V;
                            Activity activity7 = (Activity) this.U;
                            cn3 cn3Var8 = (cn3) this.T;
                            o56.d(obj);
                            cn3Var6 = cn3Var8;
                            activity4 = activity7;
                            z4 = z6;
                            str8 = str27;
                            objB5 = obj;
                            String str28 = (String) objB5;
                            String str29 = nj3Var2.x;
                            if (nj3Var2.A.equals("1")) {
                                bf1Var4 = bf1Var7;
                            } else {
                                bf1Var4 = null;
                            }
                            ym3Var4 = new ym3(str28, str29, bf1Var4);
                            str9 = nj3Var2.y;
                            if (c24.J(str9)) {
                                str9 = null;
                            }
                            if (str9 != null) {
                                this.T = nj3Var2;
                                this.U = bf1Var7;
                                this.V = cn3Var6;
                                this.W = activity4;
                                this.X = str8;
                                this.Y = str7;
                                this.Z = ym3Var4;
                                this.a0 = 4;
                                if (z4) {
                                    objB6 = mk4.b(zcVar2, str9, this);
                                } else {
                                    objB6 = str9;
                                }
                                if (objB6 == tk0Var2) {
                                    return tk0Var2;
                                }
                                str11 = str7;
                                activity6 = activity4;
                            } else {
                                str10 = str7;
                                activity5 = activity4;
                                ym3Var5 = null;
                            }
                            cn3.b(cn3Var6, activity5, str8, str10, ym3Var4, ym3Var5, new we0(zcVar2, 4), null, 128);
                            return pu4Var2;
                        }
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ym3 ym3Var6 = this.Z;
                        str11 = this.Y;
                        str8 = this.X;
                        activity6 = (Activity) this.W;
                        cn3 cn3Var9 = (cn3) this.V;
                        bf1 bf1Var8 = (bf1) this.U;
                        nj3Var2 = (nj3) this.T;
                        o56.d(obj);
                        ym3Var4 = ym3Var6;
                        cn3Var6 = cn3Var9;
                        bf1Var7 = bf1Var8;
                        objB6 = obj;
                    }
                    String str30 = (String) objB6;
                    String str31 = nj3Var2.z;
                    if (nj3Var2.A.equals("2")) {
                        bf1Var5 = bf1Var7;
                    } else {
                        bf1Var5 = null;
                    }
                    ym3Var5 = new ym3(str30, str31, bf1Var5);
                    str10 = str11;
                    activity5 = activity6;
                    cn3.b(cn3Var6, activity5, str8, str10, ym3Var4, ym3Var5, new we0(zcVar2, 4), null, 128);
                    return pu4Var2;
                }
                o56.d(obj);
                z3 = nj3Var2.v;
                String string4 = nj3Var2.n;
                if (c24.J(string4)) {
                    string4 = zcVar2.getString(R.string.first_launch_title);
                    xv1.e(string4, "getString(...)");
                }
                this.S = z3;
                this.a0 = 1;
                objB4 = z3 ? mk4.b(zcVar2, string4, this) : string4;
                if (objB4 == tk0Var2) {
                    return tk0Var2;
                }
                str5 = (String) objB4;
                String strD2 = nj3Var2.o;
                if (!nj5.b(strD2)) {
                    strD2 = nj5.d(strD2);
                }
                this.T = str5;
                this.S = z3;
                this.a0 = 2;
                objC2 = z3 ? mk4.a.c(zcVar2, strD2, this) : strD2;
                if (objC2 == tk0Var2) {
                    return tk0Var2;
                }
                str6 = (String) objC2;
                if (!zcVar2.isFinishing()) {
                    string2 = nj3Var2.w;
                    if (c24.J(string2)) {
                        string2 = zcVar2.getString(R.string.first_launch_ok);
                        xv1.e(string2, "getString(...)");
                    }
                    cn3Var5 = cn3.a;
                    this.T = cn3Var5;
                    this.U = zcVar2;
                    this.V = str5;
                    this.W = str6;
                    this.S = z3;
                    this.a0 = 3;
                    if (z3) {
                        objB5 = mk4.b(zcVar2, string2, this);
                    } else {
                        objB5 = string2;
                    }
                    if (objB5 == tk0Var2) {
                        return tk0Var2;
                    }
                    cn3Var6 = cn3Var5;
                    str7 = str6;
                    z4 = z3;
                    str8 = str5;
                    activity4 = zcVar2;
                    String str210 = (String) objB5;
                    String str211 = nj3Var2.x;
                    if (nj3Var2.A.equals("1")) {
                        bf1Var4 = bf1Var7;
                    } else {
                        bf1Var4 = null;
                    }
                    ym3Var4 = new ym3(str210, str211, bf1Var4);
                    str9 = nj3Var2.y;
                    if (c24.J(str9)) {
                        str9 = null;
                    }
                    if (str9 != null) {
                        this.T = nj3Var2;
                        this.U = bf1Var7;
                        this.V = cn3Var6;
                        this.W = activity4;
                        this.X = str8;
                        this.Y = str7;
                        this.Z = ym3Var4;
                        this.a0 = 4;
                        if (z4) {
                            objB6 = mk4.b(zcVar2, str9, this);
                        } else {
                            objB6 = str9;
                        }
                        if (objB6 == tk0Var2) {
                            return tk0Var2;
                        }
                        str11 = str7;
                        activity6 = activity4;
                        String str32 = (String) objB6;
                        String str33 = nj3Var2.z;
                        if (nj3Var2.A.equals("2")) {
                            bf1Var5 = bf1Var7;
                        } else {
                            bf1Var5 = null;
                        }
                        ym3Var5 = new ym3(str32, str33, bf1Var5);
                        str10 = str11;
                        activity5 = activity6;
                    } else {
                        str10 = str7;
                        activity5 = activity4;
                        ym3Var5 = null;
                    }
                    cn3.b(cn3Var6, activity5, str8, str10, ym3Var4, ym3Var5, new we0(zcVar2, 4), null, 128);
                }
                return pu4Var2;
        }
    }
}

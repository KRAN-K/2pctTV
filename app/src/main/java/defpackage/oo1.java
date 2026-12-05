package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oo1 {
    public static final ao1 R;
    public static final go1 S;
    public static final ho1 T;
    public static final io1 U;
    public static final jo1 V;
    public static final ko1 W;
    public static final lo1 X;
    public static final mo1 Y;
    public static final no1 Z;
    public static final qn1 a0;
    public static final rn1 b0;
    public static final sn1 c0;
    public static final tn1 d0;
    public static final un1 e0;
    public static final vn1 f0;
    public static final wn1 g0;
    public static final xn1 h0;
    public static final yn1 i0;
    public static final zn1 j0;
    public static final bo1 k0;
    public static final co1 l0;
    public static final do1 m0;
    public static final eo1 n0;
    public static final fo1 o0;
    public static final String p0;
    public static final /* synthetic */ oo1[] q0;

    static {
        ao1 ao1Var = new ao1();
        R = ao1Var;
        go1 go1Var = new go1();
        S = go1Var;
        ho1 ho1Var = new ho1();
        T = ho1Var;
        io1 io1Var = new io1();
        U = io1Var;
        jo1 jo1Var = new jo1();
        V = jo1Var;
        ko1 ko1Var = new ko1();
        W = ko1Var;
        lo1 lo1Var = new lo1();
        X = lo1Var;
        mo1 mo1Var = new mo1();
        Y = mo1Var;
        no1 no1Var = new no1();
        Z = no1Var;
        qn1 qn1Var = new qn1();
        a0 = qn1Var;
        rn1 rn1Var = new rn1();
        b0 = rn1Var;
        sn1 sn1Var = new sn1();
        c0 = sn1Var;
        tn1 tn1Var = new tn1();
        d0 = tn1Var;
        un1 un1Var = new un1();
        e0 = un1Var;
        vn1 vn1Var = new vn1();
        f0 = vn1Var;
        wn1 wn1Var = new wn1();
        g0 = wn1Var;
        xn1 xn1Var = new xn1();
        h0 = xn1Var;
        yn1 yn1Var = new yn1();
        i0 = yn1Var;
        zn1 zn1Var = new zn1();
        j0 = zn1Var;
        bo1 bo1Var = new bo1();
        k0 = bo1Var;
        co1 co1Var = new co1();
        l0 = co1Var;
        do1 do1Var = new do1();
        m0 = do1Var;
        eo1 eo1Var = new eo1();
        n0 = eo1Var;
        fo1 fo1Var = new fo1();
        o0 = fo1Var;
        q0 = new oo1[]{ao1Var, go1Var, ho1Var, io1Var, jo1Var, ko1Var, lo1Var, mo1Var, no1Var, qn1Var, rn1Var, sn1Var, tn1Var, un1Var, vn1Var, wn1Var, xn1Var, yn1Var, zn1Var, bo1Var, co1Var, do1Var, eo1Var, fo1Var};
        p0 = String.valueOf((char) 0);
    }

    public static boolean a(zh zhVar) {
        if (zhVar.S == 5) {
            return a24.e(((bf4) zhVar).T);
        }
        return false;
    }

    public static void b(gf4 gf4Var, pn1 pn1Var) {
        pn1Var.c.p(bi4.V);
        pn1Var.m = pn1Var.l;
        pn1Var.l = Y;
        pn1Var.G(gf4Var);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void c(gf4 gf4Var, c11 c11Var) {
        Object obj;
        Map map;
        qi qiVar = gf4Var.W;
        if (qiVar != null) {
            qiVar.getClass();
            pi piVar = new pi(qiVar);
            while (piVar.hasNext()) {
                oi oiVar = (oi) piVar.next();
                String str = oiVar.R;
                qi qiVarJ = c11Var.j();
                if (qiVarJ.o(str) == -1) {
                    qi qiVar2 = oiVar.T;
                    if (qiVar2 == null || qiVar2.o(str) == -1) {
                        int i = pf3.c;
                    } else {
                        if (qiVar2.o("/jsoup.userdata") != -1) {
                            int iO = qiVar2.o("/jsoup.userdata");
                            if (iO == -1) {
                                HashMap map2 = new HashMap();
                                qiVar2.g("/jsoup.userdata", map2);
                                map = map2;
                            } else {
                                map = (Map) qiVar2.T[iO];
                            }
                            obj = map.get("jsoup.attrs");
                        } else {
                            obj = null;
                        }
                        Map map3 = (Map) obj;
                        if (map3 == null || ((pf3) map3.get(str)) == null) {
                            int i2 = pf3.c;
                        }
                    }
                    String str2 = oiVar.S;
                    if (str2 == null) {
                        str2 = "";
                    }
                    qiVarJ.r(str, str2);
                    oiVar.T = qiVarJ;
                }
            }
        }
    }

    public static oo1 valueOf(String str) {
        return (oo1) Enum.valueOf(oo1.class, str);
    }

    public static oo1[] values() {
        return (oo1[]) q0.clone();
    }

    public abstract boolean d(zh zhVar, pn1 pn1Var);
}

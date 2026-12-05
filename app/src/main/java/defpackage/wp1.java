package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wp1 implements qv1 {
    public final vp1 a;
    public volatile n21 b;
    public volatile int c;

    public wp1(vp1 vp1Var) {
        xv1.f(vp1Var, "logger");
        this.a = vp1Var;
        this.b = n21.R;
        this.c = 1;
    }

    public final void a(sk1 sk1Var, int i) {
        n21 n21Var = this.b;
        sk1Var.e(i);
        n21Var.getClass();
        String strH = sk1Var.h(i);
        this.a.c(sk1Var.e(i) + ": " + strH);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0206  */
    /* JADX WARN: Code duplicated, block: B:78:0x0222  */
    /* JADX WARN: Code duplicated, block: B:79:0x0225  */
    /* JADX WARN: Code duplicated, block: B:82:0x0249  */
    /* JADX WARN: Code duplicated, block: B:83:0x0252  */
    /* JADX WARN: Code duplicated, block: B:86:0x0265  */
    /* JADX WARN: Code duplicated, block: B:88:0x026e A[LOOP:1: B:87:0x026c->B:88:0x026e, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x01f4, please report this as an issue */
    @Override // defpackage.qv1
    public final ul3 intercept(pv1 pv1Var) throws Exception {
        String string;
        boolean z;
        ul3 ul3VarB;
        long jF;
        String str;
        String strZ;
        String strP;
        sk1 sk1Var;
        int size;
        int i;
        Long lValueOf;
        Charset charsetA;
        Charset charsetA2;
        int i2 = this.c;
        kg3 kg3Var = (kg3) pv1Var;
        dk3 dk3Var = kg3Var.e;
        boolean z2 = true;
        if (i2 == 1) {
            return kg3Var.b(dk3Var);
        }
        boolean z3 = i2 == 4;
        if (!z3 && i2 != 3) {
            z2 = false;
        }
        hk3 hk3Var = dk3Var.d;
        dy dyVar = kg3Var.d;
        ig3 ig3Var = dyVar != null ? (ig3) dyVar.e : null;
        StringBuilder sb = new StringBuilder("--> ");
        sb.append(dk3Var.b);
        sb.append(' ');
        sb.append(dk3Var.a);
        String str2 = " ";
        if (ig3Var != null) {
            StringBuilder sb2 = new StringBuilder(" ");
            ed3 ed3Var = ig3Var.f;
            xv1.c(ed3Var);
            sb2.append(ed3Var);
            string = sb2.toString();
        } else {
            string = "";
        }
        sb.append(string);
        String string2 = sb.toString();
        if (!z2 && hk3Var != null) {
            string2 = string2 + " (" + hk3Var.a() + "-byte body)";
        }
        this.a.c(string2);
        try {
            if (z2) {
                sk1 sk1Var2 = dk3Var.c;
                if (hk3Var != null) {
                    tj2 tj2VarB = hk3Var.b();
                    z = z2;
                    if (tj2VarB != null && sk1Var2.d("Content-Type") == null) {
                        this.a.c("Content-Type: " + tj2VarB);
                    }
                    if (hk3Var.a() != -1 && sk1Var2.d("Content-Length") == null) {
                        this.a.c("Content-Length: " + hk3Var.a());
                    }
                } else {
                    z = z2;
                    z3 = z3;
                    str2 = " ";
                }
                int size2 = sk1Var2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    a(sk1Var2, i3);
                }
                if (!z3 || hk3Var == null) {
                    this.a.c("--> END " + dk3Var.b);
                } else {
                    String strD = dk3Var.c.d("Content-Encoding");
                    if (strD == null || strD.equalsIgnoreCase("identity") || strD.equalsIgnoreCase("gzip")) {
                        hx hxVar = new hx();
                        hk3Var.c(hxVar);
                        tj2 tj2VarB2 = hk3Var.b();
                        if (tj2VarB2 == null || (charsetA2 = tj2VarB2.a(StandardCharsets.UTF_8)) == null) {
                            charsetA2 = StandardCharsets.UTF_8;
                            xv1.e(charsetA2, "UTF_8");
                        }
                        this.a.c("");
                        if (ac6.d(hxVar)) {
                            this.a.c(hxVar.K(hxVar.S, charsetA2));
                            this.a.c("--> END " + dk3Var.b + " (" + hk3Var.a() + "-byte body)");
                        } else {
                            this.a.c("--> END " + dk3Var.b + " (binary " + hk3Var.a() + "-byte body omitted)");
                        }
                    } else {
                        this.a.c("--> END " + dk3Var.b + " (encoded body omitted)");
                    }
                }
                long jNanoTime = System.nanoTime();
                ul3VarB = ((kg3) pv1Var).b(dk3Var);
                long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
                wl3 wl3Var = ul3VarB.X;
                xv1.c(wl3Var);
                jF = wl3Var.f();
                if (jF != -1) {
                    str = jF + "-byte";
                } else {
                    str = "unknown-length";
                }
                vp1 vp1Var = this.a;
                StringBuilder sb3 = new StringBuilder("<-- ");
                sb3.append(ul3VarB.U);
                if (ul3VarB.T.length() == 0) {
                    strZ = r11;
                } else {
                    strZ = t00.z(str2, ul3VarB.T);
                }
                sb3.append(strZ);
                sb3.append(' ');
                sb3.append(ul3VarB.R.a);
                sb3.append(" (");
                sb3.append(millis);
                sb3.append(TranslateLanguage.MALAY);
                if (z) {
                    strP = r11;
                } else {
                    strP = cd2.p(", ", str, " body");
                }
                sb3.append(strP);
                sb3.append(')');
                vp1Var.c(sb3.toString());
                if (z) {
                    sk1Var = ul3VarB.W;
                    size = sk1Var.size();
                    for (i = 0; i < size; i++) {
                        a(sk1Var, i);
                    }
                    if (!z3 && up1.a(ul3VarB)) {
                        String strD2 = ul3VarB.W.d("Content-Encoding");
                        if (strD2 != null && !strD2.equalsIgnoreCase("identity") && !strD2.equalsIgnoreCase("gzip")) {
                            this.a.c("<-- END HTTP (encoded body omitted)");
                            return ul3VarB;
                        }
                        rx rxVarN = wl3Var.n();
                        rxVarN.F(Long.MAX_VALUE);
                        hx hxVarB = rxVarN.b();
                        if ("gzip".equalsIgnoreCase(sk1Var.d("Content-Encoding"))) {
                            lValueOf = Long.valueOf(hxVarB.S);
                            hj1 hj1Var = new hj1(hxVarB.clone());
                            try {
                                hxVarB = new hx();
                                hxVarB.X(hj1Var);
                                hj1Var.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    s66.a(hj1Var, th);
                                    throw th2;
                                }
                            }
                        } else {
                            lValueOf = null;
                        }
                        tj2 tj2VarK = wl3Var.k();
                        if (tj2VarK == null || (charsetA = tj2VarK.a(StandardCharsets.UTF_8)) == null) {
                            charsetA = StandardCharsets.UTF_8;
                            xv1.e(charsetA, "UTF_8");
                        }
                        if (!ac6.d(hxVarB)) {
                            this.a.c("");
                            this.a.c("<-- END HTTP (binary " + hxVarB.S + "-byte body omitted)");
                            return ul3VarB;
                        }
                        if (jF != 0) {
                            this.a.c("");
                            vp1 vp1Var2 = this.a;
                            hx hxVarClone = hxVarB.clone();
                            vp1Var2.c(hxVarClone.K(hxVarClone.S, charsetA));
                        }
                        if (lValueOf == null) {
                            this.a.c("<-- END HTTP (" + hxVarB.S + "-byte body)");
                            return ul3VarB;
                        }
                        this.a.c("<-- END HTTP (" + hxVarB.S + "-byte, " + lValueOf + "-gzipped-byte body)");
                        return ul3VarB;
                    }
                    this.a.c("<-- END HTTP");
                }
                return ul3VarB;
            }
            z = z2;
            z3 = z3;
            str2 = " ";
            ul3VarB = ((kg3) pv1Var).b(dk3Var);
            long millis2 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            wl3 wl3Var2 = ul3VarB.X;
            xv1.c(wl3Var2);
            jF = wl3Var2.f();
            if (jF != -1) {
                str = jF + "-byte";
            } else {
                str = "unknown-length";
            }
            vp1 vp1Var3 = this.a;
            StringBuilder sb4 = new StringBuilder("<-- ");
            sb4.append(ul3VarB.U);
            if (ul3VarB.T.length() == 0) {
                strZ = r11;
            } else {
                strZ = t00.z(str2, ul3VarB.T);
            }
            sb4.append(strZ);
            sb4.append(' ');
            sb4.append(ul3VarB.R.a);
            sb4.append(" (");
            sb4.append(millis2);
            sb4.append(TranslateLanguage.MALAY);
            if (z) {
                strP = cd2.p(", ", str, " body");
            } else {
                strP = r11;
            }
            sb4.append(strP);
            sb4.append(')');
            vp1Var3.c(sb4.toString());
            if (z) {
                sk1Var = ul3VarB.W;
                size = sk1Var.size();
                while (i < size) {
                    a(sk1Var, i);
                }
                if (!z3) {
                }
                this.a.c("<-- END HTTP");
            }
            return ul3VarB;
        } catch (Exception e) {
            this.a.c("<-- HTTP FAILED: " + e);
            throw e;
        }
        long jNanoTime2 = System.nanoTime();
    }
}

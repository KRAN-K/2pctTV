package defpackage;

import com.google.mlkit.common.MlKitException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gz implements qv1 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ gz(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public static int c(ul3 ul3Var, int i) {
        String strD = ul3Var.W.d("Retry-After");
        if (strD == null) {
            strD = null;
        }
        if (strD == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        xv1.e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(strD).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strD);
        xv1.e(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0143  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:85:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x010c  */
    /* JADX WARN: Code duplicated, block: B:95:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x011f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0126  */
    public dk3 a(ul3 ul3Var, dy dyVar) throws ProtocolException {
        ut2 ut2Var;
        String strD;
        dk3 dk3Var;
        cq1 cq1VarJ;
        ck3 ck3VarB;
        boolean z;
        ul3 ul3Var2;
        ig3 ig3Var;
        nn3 nn3Var = (dyVar == null || (ig3Var = (ig3) dyVar.e) == null) ? null : ig3Var.b;
        int i = ul3Var.U;
        String str = ul3Var.R.b;
        if (i == 307 || i == 308) {
            ut2Var = (ut2) this.b;
            if (ut2Var.Y) {
                strD = ul3Var.W.d("Location");
                if (strD == null) {
                    strD = null;
                }
                dk3Var = ul3Var.R;
                if (strD != null && (cq1VarJ = dk3Var.a.j(strD)) != null && (xv1.a(cq1VarJ.a, dk3Var.a.a) || ut2Var.Z)) {
                    ck3VarB = dk3Var.b();
                    if (ah.c(str)) {
                        int i2 = ul3Var.U;
                        z = !str.equals("PROPFIND") || i2 == 308 || i2 == 307;
                        if (!str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                            ck3VarB.f(str, z ? dk3Var.d : null);
                        } else {
                            ck3VarB.f("GET", null);
                        }
                        if (!z) {
                            ck3VarB.c.j("Transfer-Encoding");
                            ck3VarB.c.j("Content-Length");
                            ck3VarB.c.j("Content-Type");
                        }
                    }
                    if (!kw4.a(dk3Var.a, cq1VarJ)) {
                        ck3VarB.c.j("Authorization");
                    }
                    ck3VarB.a = cq1VarJ;
                    return ck3VarB.b();
                }
            }
        } else {
            if (i == 401) {
                ((ut2) this.b).X.getClass();
                return null;
            }
            if (i != 421) {
                if (i == 503) {
                    ul3 ul3Var3 = ul3Var.a0;
                    if ((ul3Var3 == null || ul3Var3.U != 503) && c(ul3Var, Integer.MAX_VALUE) == 0) {
                        return ul3Var.R;
                    }
                } else {
                    if (i == 407) {
                        xv1.c(nn3Var);
                        if (nn3Var.b.type() != Proxy.Type.HTTP) {
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                        ((ut2) this.b).e0.getClass();
                        return null;
                    }
                    if (i != 408) {
                        switch (i) {
                            case MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE /* 300 */:
                            case MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE /* 301 */:
                            case 302:
                            case 303:
                                ut2Var = (ut2) this.b;
                                if (ut2Var.Y) {
                                    strD = ul3Var.W.d("Location");
                                    if (strD == null) {
                                        strD = null;
                                    }
                                    dk3Var = ul3Var.R;
                                    if (strD != null) {
                                        ck3VarB = dk3Var.b();
                                        if (ah.c(str)) {
                                            int i3 = ul3Var.U;
                                            if (str.equals("PROPFIND")) {
                                            }
                                            if (str.equals("PROPFIND")) {
                                                ck3VarB.f(str, z ? dk3Var.d : null);
                                            } else {
                                                ck3VarB.f(str, z ? dk3Var.d : null);
                                            }
                                            if (!z) {
                                                ck3VarB.c.j("Transfer-Encoding");
                                                ck3VarB.c.j("Content-Length");
                                                ck3VarB.c.j("Content-Type");
                                            }
                                        }
                                        if (!kw4.a(dk3Var.a, cq1VarJ)) {
                                            ck3VarB.c.j("Authorization");
                                        }
                                        ck3VarB.a = cq1VarJ;
                                        return ck3VarB.b();
                                    }
                                }
                            default:
                                return null;
                        }
                    } else if (((ut2) this.b).W && (((ul3Var2 = ul3Var.a0) == null || ul3Var2.U != 408) && c(ul3Var, 0) <= 0)) {
                        return ul3Var.R;
                    }
                }
            } else if (dyVar != null && !xv1.a(((v51) dyVar.c).b.h.d, ((ig3) dyVar.e).b.a.h.d)) {
                ig3 ig3Var2 = (ig3) dyVar.e;
                synchronized (ig3Var2) {
                    ig3Var2.k = true;
                }
                return ul3Var.R;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0049  */
    /* JADX WARN: Code duplicated, block: B:36:0x004e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0051  */
    /* JADX WARN: Code duplicated, block: B:49:0x0066 A[ADDED_TO_REGION, DONT_GENERATE, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:51:0x0068 A[Catch: all -> 0x007e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:47:0x0062, B:51:0x0068, B:55:0x007a), top: B:76:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0083  */
    /* JADX WARN: Code duplicated, block: B:63:0x0085  */
    /* JADX WARN: Code duplicated, block: B:64:0x0087  */
    /* JADX WARN: Code duplicated, block: B:66:0x008b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0092  */
    /* JADX WARN: Code duplicated, block: B:75:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public boolean b(IOException iOException, gg3 gg3Var, dk3 dk3Var, boolean z) {
        v51 v51Var;
        int i;
        boolean zJ;
        nn3 nn3Var;
        jf4 jf4Var;
        i8 i8Var;
        ig3 ig3Var;
        if (!((ut2) this.b).W || ((z && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException))) {
            return false;
        }
        if (!(iOException instanceof InterruptedIOException)) {
            if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
                return false;
            }
            v51Var = gg3Var.X;
            xv1.c(v51Var);
            i = v51Var.f;
            if (i != 0) {
                if (v51Var.i != null) {
                    zJ = true;
                } else {
                    nn3Var = null;
                    if (i <= 1) {
                        synchronized (ig3Var) {
                            if (ig3Var.l != 0) {
                                nn3Var = ig3Var.b;
                            }
                        }
                    }
                    if (nn3Var != null) {
                        v51Var.i = nn3Var;
                    } else {
                        jf4Var = v51Var.d;
                        zJ = jf4Var != null ? i8Var.j() : i8Var.j();
                    }
                    zJ = true;
                }
            } else if (v51Var.i != null) {
                zJ = true;
            } else {
                nn3Var = null;
                if (i <= 1) {
                    synchronized (ig3Var) {
                        if (ig3Var.l != 0) {
                            nn3Var = ig3Var.b;
                        }
                    }
                }
                if (nn3Var != null) {
                    v51Var.i = nn3Var;
                } else {
                    jf4Var = v51Var.d;
                    if (jf4Var != null) {
                    }
                }
                zJ = true;
            }
            if (!zJ) {
                return true;
            }
        } else if ((iOException instanceof SocketTimeoutException) && !z) {
            v51Var = gg3Var.X;
            xv1.c(v51Var);
            i = v51Var.f;
            if (i != 0 && v51Var.g == 0 && v51Var.h == 0) {
                zJ = false;
            } else if (v51Var.i != null) {
                zJ = true;
            } else {
                nn3Var = null;
                if (i <= 1 && v51Var.g <= 1 && v51Var.h <= 0 && (ig3Var = v51Var.c.Y) != null) {
                    synchronized (ig3Var) {
                        if (ig3Var.l != 0 && kw4.a(ig3Var.b.a.h, v51Var.b.h)) {
                            nn3Var = ig3Var.b;
                        }
                    }
                }
                if (nn3Var != null) {
                    v51Var.i = nn3Var;
                } else {
                    jf4Var = v51Var.d;
                    if ((jf4Var != null || !jf4Var.p()) && (i8Var = v51Var.e) != null) {
                    }
                }
                zJ = true;
            }
            if (!zJ) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:248:0x0554  */
    /* JADX WARN: Code duplicated, block: B:251:0x055c  */
    /* JADX WARN: Code duplicated, block: B:254:0x056b  */
    /* JADX WARN: Code duplicated, block: B:255:0x0573  */
    /* JADX WARN: Code duplicated, block: B:263:0x058a  */
    /* JADX WARN: Code duplicated, block: B:265:0x0591  */
    /* JADX WARN: Code duplicated, block: B:267:0x0599  */
    /* JADX WARN: Code duplicated, block: B:275:0x05ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:276:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:277:0x05d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:278:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:280:0x05d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:281:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:283:0x0600  */
    /* JADX WARN: Code duplicated, block: B:293:0x0632  */
    /* JADX WARN: Code duplicated, block: B:380:0x085c  */
    /* JADX WARN: Code duplicated, block: B:398:0x089f  */
    /* JADX WARN: Code duplicated, block: B:400:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:401:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:497:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qv1
    public final ul3 intercept(pv1 pv1Var) {
        ul3 ul3Var;
        int i;
        long j;
        long time;
        Date dateA;
        Date dateA2;
        Date dateA3;
        String str;
        String str2;
        String str3;
        k65 k65Var;
        long millis;
        long time2;
        String string;
        int i2;
        int i3;
        long millis2;
        String str4;
        String str5;
        long j2;
        sl3 sl3VarK;
        int i4;
        dy dyVar;
        wl3 wl3Var;
        dy dyVar2;
        String strD;
        Object obj;
        qa1 qa1Var;
        qa1 qa1VarF;
        wl3 wl3Var2;
        ul3 ul3VarA;
        boolean z;
        wl3 wl3Var3;
        ul3 ul3VarB;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        p70 p70Var;
        switch (this.a) {
            case 0:
                kg3 kg3Var = (kg3) pv1Var;
                dz dzVar = (dz) this.b;
                if (dzVar != null) {
                    dk3 dk3Var = kg3Var.e;
                    xv1.f(dk3Var, "request");
                    cq1 cq1Var = dk3Var.a;
                    try {
                        bw0 bw0VarK = dzVar.R.k(y46.e(cq1Var));
                        if (bw0VarK == null) {
                            ul3VarA = null;
                        } else {
                            try {
                                bz bzVar = new bz((rx3) bw0VarK.T.get(0));
                                sk1 sk1Var = bzVar.b;
                                String str6 = bzVar.c;
                                cq1 cq1Var2 = bzVar.a;
                                sk1 sk1Var2 = bzVar.g;
                                String strD2 = sk1Var2.d("Content-Type");
                                String strD3 = sk1Var2.d("Content-Length");
                                ck3 ck3Var = new ck3();
                                xv1.f(cq1Var2, "url");
                                ck3Var.a = cq1Var2;
                                ck3Var.f(str6, null);
                                ck3Var.e(sk1Var);
                                dk3 dk3VarB = ck3Var.b();
                                sl3 sl3Var = new sl3();
                                sl3Var.a = dk3VarB;
                                ed3 ed3Var = bzVar.d;
                                xv1.f(ed3Var, "protocol");
                                sl3Var.b = ed3Var;
                                sl3Var.c = bzVar.e;
                                String str7 = bzVar.f;
                                xv1.f(str7, "message");
                                sl3Var.d = str7;
                                sl3Var.c(sk1Var2);
                                sl3Var.g = new az(bw0VarK, strD2, strD3);
                                sl3Var.e = bzVar.h;
                                sl3Var.k = bzVar.i;
                                sl3Var.l = bzVar.j;
                                ul3VarA = sl3Var.a();
                                if (cq1Var2.equals(cq1Var) && str6.equals(dk3Var.b)) {
                                    Set setG = y46.g(ul3VarA.W);
                                    if (!setG.isEmpty()) {
                                        Iterator it = setG.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                String str8 = (String) it.next();
                                                if (!sk1Var.i(str8).equals(dk3Var.c.i(str8))) {
                                                }
                                            }
                                        }
                                    }
                                }
                                wl3 wl3Var4 = ul3VarA.X;
                                if (wl3Var4 != null) {
                                    kw4.d(wl3Var4);
                                }
                            } catch (IOException unused) {
                                kw4.d(bw0VarK);
                            }
                            ul3VarA = null;
                        }
                    } catch (IOException unused2) {
                    }
                    ul3Var = ul3VarA;
                } else {
                    ul3Var = null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                dk3 dk3Var2 = kg3Var.e;
                xv1.f(dk3Var2, "request");
                if (ul3Var != null) {
                    j = ul3Var.b0;
                    time = ul3Var.c0;
                    sk1 sk1Var3 = ul3Var.W;
                    int size = sk1Var3.size();
                    dateA = null;
                    dateA2 = null;
                    dateA3 = null;
                    str = null;
                    str2 = null;
                    str3 = null;
                    int iX = -1;
                    for (int i5 = 0; i5 < size; i5++) {
                        String strE = sk1Var3.e(i5);
                        String strH = sk1Var3.h(i5);
                        if (k24.n(strE, "Date")) {
                            dateA3 = pn0.a(strH);
                            str3 = strH;
                        } else if (k24.n(strE, "Expires")) {
                            dateA = pn0.a(strH);
                        } else if (k24.n(strE, "Last-Modified")) {
                            dateA2 = pn0.a(strH);
                            str2 = strH;
                        } else if (k24.n(strE, "ETag")) {
                            str = strH;
                        } else if (k24.n(strE, "Age")) {
                            iX = kw4.x(-1, strH);
                        }
                    }
                    i = iX;
                } else {
                    i = -1;
                    j = 0;
                    time = 0;
                    dateA = null;
                    dateA2 = null;
                    dateA3 = null;
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                int i6 = 3;
                if (ul3Var == null) {
                    k65Var = new k65(i6, dk3Var2, null, false);
                } else {
                    Object obj2 = null;
                    boolean z2 = false;
                    if (dk3Var2.a.j && ul3Var.V == null) {
                        k65Var = new k65(3, dk3Var2, obj2, z2);
                    } else {
                        int i7 = 3;
                        if (d56.b(ul3Var, dk3Var2)) {
                            ez ezVarB = dk3Var2.f;
                            if (ezVarB == null) {
                                int i8 = ez.n;
                                ezVarB = b56.b(dk3Var2.c);
                                dk3Var2.f = ezVarB;
                            }
                            if (!ezVarB.a && dk3Var2.a("If-Modified-Since") == null && dk3Var2.a("If-None-Match") == null) {
                                ez ezVarA = ul3Var.a();
                                long jMax = dateA3 != null ? Math.max(0L, time - dateA3.getTime()) : 0L;
                                if (i != -1) {
                                    jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
                                }
                                long j3 = jMax + (time - j) + (jCurrentTimeMillis - time);
                                int i9 = ul3Var.a().c;
                                if (i9 != -1) {
                                    time2 = TimeUnit.SECONDS.toMillis(i9);
                                } else {
                                    if (dateA != null) {
                                        if (dateA3 != null) {
                                            time = dateA3.getTime();
                                        }
                                        time2 = dateA.getTime() - time;
                                        if (time2 <= 0) {
                                            time2 = 0;
                                        }
                                    } else if (dateA2 == null) {
                                        millis = 0;
                                        time2 = millis;
                                    } else {
                                        List list = ul3Var.R.a.g;
                                        if (list == null) {
                                            string = null;
                                        } else {
                                            StringBuilder sb = new StringBuilder();
                                            hl0.G(list, sb);
                                            string = sb.toString();
                                        }
                                        if (string == null) {
                                            long time3 = (dateA3 != null ? dateA3.getTime() : j) - dateA2.getTime();
                                            millis = 0;
                                            if (time3 > 0) {
                                                time2 = time3 / ((long) 10);
                                            }
                                        } else {
                                            millis = 0;
                                        }
                                        time2 = millis;
                                    }
                                    i2 = ezVarB.c;
                                    if (i2 != -1) {
                                        time2 = Math.min(time2, TimeUnit.SECONDS.toMillis(i2));
                                    }
                                    i3 = ezVarB.i;
                                    if (i3 != -1) {
                                        millis2 = TimeUnit.SECONDS.toMillis(i3);
                                    } else {
                                        millis2 = millis;
                                    }
                                    if (!ezVarA.g && (i4 = ezVarB.h) != -1) {
                                        millis = TimeUnit.SECONDS.toMillis(i4);
                                    }
                                    if (ezVarA.a) {
                                        if (str != null) {
                                            str5 = "If-None-Match";
                                            str4 = str;
                                        } else {
                                            if (dateA2 != null) {
                                                str4 = str2;
                                            } else if (dateA3 != null) {
                                                str4 = str3;
                                            } else {
                                                k65Var = new k65(3, dk3Var2, null, false);
                                            }
                                            str5 = "If-Modified-Since";
                                        }
                                        rk1 rk1VarF = dk3Var2.c.f();
                                        xv1.c(str4);
                                        rk1VarF.c(str5, str4);
                                        ck3 ck3VarB = dk3Var2.b();
                                        ck3VarB.e(rk1VarF.e());
                                        k65Var = new k65(3, ck3VarB.b(), ul3Var, false);
                                    } else {
                                        j2 = millis2 + j3;
                                        if (j2 < time2 + millis) {
                                            sl3VarK = ul3Var.k();
                                            if (j2 >= time2) {
                                                sl3VarK.f.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                                            }
                                            if (j3 > 86400000 && ul3Var.a().c == -1 && dateA == null) {
                                                sl3VarK.f.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                            }
                                            k65Var = new k65(3, null, sl3VarK.a(), false);
                                        } else {
                                            if (str != null) {
                                                str5 = "If-None-Match";
                                                str4 = str;
                                            } else {
                                                if (dateA2 != null) {
                                                    str4 = str2;
                                                } else if (dateA3 != null) {
                                                    str4 = str3;
                                                } else {
                                                    k65Var = new k65(3, dk3Var2, null, false);
                                                }
                                                str5 = "If-Modified-Since";
                                            }
                                            rk1 rk1VarF2 = dk3Var2.c.f();
                                            xv1.c(str4);
                                            rk1VarF2.c(str5, str4);
                                            ck3 ck3VarB2 = dk3Var2.b();
                                            ck3VarB2.e(rk1VarF2.e());
                                            k65Var = new k65(3, ck3VarB2.b(), ul3Var, false);
                                        }
                                    }
                                }
                                millis = 0;
                                i2 = ezVarB.c;
                                if (i2 != -1) {
                                    time2 = Math.min(time2, TimeUnit.SECONDS.toMillis(i2));
                                }
                                i3 = ezVarB.i;
                                if (i3 != -1) {
                                    millis2 = TimeUnit.SECONDS.toMillis(i3);
                                } else {
                                    millis2 = millis;
                                }
                                if (!ezVarA.g) {
                                    millis = TimeUnit.SECONDS.toMillis(i4);
                                }
                                if (ezVarA.a) {
                                    j2 = millis2 + j3;
                                    if (j2 < time2 + millis) {
                                        sl3VarK = ul3Var.k();
                                        if (j2 >= time2) {
                                            sl3VarK.f.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                                        }
                                        if (j3 > 86400000) {
                                            sl3VarK.f.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                        }
                                        k65Var = new k65(3, null, sl3VarK.a(), false);
                                    } else {
                                        if (str != null) {
                                            str5 = "If-None-Match";
                                            str4 = str;
                                        } else {
                                            if (dateA2 != null) {
                                                str4 = str2;
                                            } else if (dateA3 != null) {
                                                str4 = str3;
                                            } else {
                                                k65Var = new k65(3, dk3Var2, null, false);
                                            }
                                            str5 = "If-Modified-Since";
                                        }
                                        rk1 rk1VarF3 = dk3Var2.c.f();
                                        xv1.c(str4);
                                        rk1VarF3.c(str5, str4);
                                        ck3 ck3VarB3 = dk3Var2.b();
                                        ck3VarB3.e(rk1VarF3.e());
                                        k65Var = new k65(3, ck3VarB3.b(), ul3Var, false);
                                    }
                                } else {
                                    if (str != null) {
                                        str5 = "If-None-Match";
                                        str4 = str;
                                    } else {
                                        if (dateA2 != null) {
                                            str4 = str2;
                                        } else if (dateA3 != null) {
                                            str4 = str3;
                                        } else {
                                            k65Var = new k65(3, dk3Var2, null, false);
                                        }
                                        str5 = "If-Modified-Since";
                                    }
                                    rk1 rk1VarF4 = dk3Var2.c.f();
                                    xv1.c(str4);
                                    rk1VarF4.c(str5, str4);
                                    ck3 ck3VarB4 = dk3Var2.b();
                                    ck3VarB4.e(rk1VarF4.e());
                                    k65Var = new k65(3, ck3VarB4.b(), ul3Var, false);
                                }
                            } else {
                                k65Var = new k65(3, dk3Var2, null, false);
                            }
                        } else {
                            k65Var = new k65(i7, dk3Var2, obj2, z2);
                        }
                    }
                }
                if (((dk3) k65Var.S) == null) {
                    dyVar = null;
                } else {
                    ez ezVarB2 = dk3Var2.f;
                    if (ezVarB2 == null) {
                        int i10 = ez.n;
                        ezVarB2 = b56.b(dk3Var2.c);
                        dk3Var2.f = ezVarB2;
                    }
                    if (ezVarB2.j) {
                        dyVar = null;
                        k65Var = new k65(3, dyVar, dyVar, false);
                    } else {
                        dyVar = null;
                    }
                }
                dk3 dk3Var3 = (dk3) k65Var.S;
                ul3 ul3Var2 = (ul3) k65Var.T;
                dz dzVar2 = (dz) this.b;
                if (dzVar2 != null) {
                    synchronized (dzVar2) {
                    }
                }
                if (ul3Var != null && ul3Var2 == null && (wl3Var2 = ul3Var.X) != null) {
                    kw4.d(wl3Var2);
                }
                if (dk3Var3 == null && ul3Var2 == null) {
                    ArrayList arrayList = new ArrayList(20);
                    dk3 dk3Var4 = kg3Var.e;
                    xv1.f(dk3Var4, "request");
                    return new ul3(dk3Var4, ed3.HTTP_1_1, "Unsatisfiable Request (only-if-cached)", 504, null, new sk1((String[]) arrayList.toArray(new String[0])), kw4.c, null, null, null, -1L, System.currentTimeMillis(), null);
                }
                if (dk3Var3 == null) {
                    xv1.c(ul3Var2);
                    sl3 sl3VarK2 = ul3Var2.k();
                    ul3 ul3VarC = jv5.c(ul3Var2);
                    sl3.b("cacheResponse", ul3VarC);
                    sl3VarK2.i = ul3VarC;
                    return sl3VarK2.a();
                }
                try {
                    ul3 ul3VarB2 = ((kg3) pv1Var).b(dk3Var3);
                    if (ul3Var2 != null) {
                        if (ul3VarB2.U == 304) {
                            sl3 sl3VarK3 = ul3Var2.k();
                            sk1 sk1Var4 = ul3Var2.W;
                            sk1 sk1Var5 = ul3VarB2.W;
                            ArrayList arrayList2 = new ArrayList(20);
                            int size2 = sk1Var4.size();
                            for (int i11 = 0; i11 < size2; i11++) {
                                String strE2 = sk1Var4.e(i11);
                                String strH2 = sk1Var4.h(i11);
                                if ((!"Warning".equalsIgnoreCase(strE2) || !k24.u(strH2, "1", false)) && ("Content-Length".equalsIgnoreCase(strE2) || "Content-Encoding".equalsIgnoreCase(strE2) || "Content-Type".equalsIgnoreCase(strE2) || !jv5.h(strE2) || sk1Var5.d(strE2) == null)) {
                                    xv1.f(strE2, "name");
                                    xv1.f(strH2, "value");
                                    arrayList2.add(strE2);
                                    arrayList2.add(c24.p0(strH2).toString());
                                }
                            }
                            int size3 = sk1Var5.size();
                            for (int i12 = 0; i12 < size3; i12++) {
                                String strE3 = sk1Var5.e(i12);
                                if (!"Content-Length".equalsIgnoreCase(strE3) && !"Content-Encoding".equalsIgnoreCase(strE3) && !"Content-Type".equalsIgnoreCase(strE3) && jv5.h(strE3)) {
                                    String strH3 = sk1Var5.h(i12);
                                    xv1.f(strE3, "name");
                                    xv1.f(strH3, "value");
                                    arrayList2.add(strE3);
                                    arrayList2.add(c24.p0(strH3).toString());
                                }
                            }
                            sl3VarK3.c(new sk1((String[]) arrayList2.toArray(new String[0])));
                            sl3VarK3.k = ul3VarB2.b0;
                            sl3VarK3.l = ul3VarB2.c0;
                            ul3 ul3VarC2 = jv5.c(ul3Var2);
                            sl3.b("cacheResponse", ul3VarC2);
                            sl3VarK3.i = ul3VarC2;
                            ul3 ul3VarC3 = jv5.c(ul3VarB2);
                            sl3.b("networkResponse", ul3VarC3);
                            sl3VarK3.h = ul3VarC3;
                            ul3 ul3VarA2 = sl3VarK3.a();
                            wl3 wl3Var5 = ul3VarB2.X;
                            xv1.c(wl3Var5);
                            wl3Var5.close();
                            dz dzVar3 = (dz) this.b;
                            xv1.c(dzVar3);
                            synchronized (dzVar3) {
                            }
                            ((dz) this.b).getClass();
                            bz bzVar2 = new bz(ul3VarA2);
                            wl3 wl3Var6 = ul3Var2.X;
                            xv1.d(wl3Var6, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
                            bw0 bw0Var = ((az) wl3Var6).S;
                            try {
                                qa1VarF = bw0Var.U.f(bw0Var.S, bw0Var.R);
                                if (qa1VarF != 0) {
                                    try {
                                        bzVar2.c(qa1VarF);
                                        qa1VarF.g();
                                        break;
                                    } catch (IOException unused3) {
                                        if (qa1VarF != 0) {
                                            try {
                                                qa1VarF.a();
                                                break;
                                            } catch (IOException unused4) {
                                            }
                                        }
                                    }
                                }
                            } catch (IOException unused5) {
                                qa1VarF = dyVar;
                            }
                            return ul3VarA2;
                        }
                        wl3 wl3Var7 = ul3Var2.X;
                        if (wl3Var7 != null) {
                            kw4.d(wl3Var7);
                        }
                    }
                    sl3 sl3VarK4 = ul3VarB2.k();
                    ul3 ul3VarC4 = jv5.c(ul3Var2);
                    sl3.b("cacheResponse", ul3VarC4);
                    sl3VarK4.i = ul3VarC4;
                    ul3 ul3VarC5 = jv5.c(ul3VarB2);
                    sl3.b("networkResponse", ul3VarC5);
                    sl3VarK4.h = ul3VarC5;
                    ul3 ul3VarA3 = sl3VarK4.a();
                    if (((dz) this.b) == null) {
                        return ul3VarA3;
                    }
                    if (!up1.a(ul3VarA3) || !d56.b(ul3VarA3, dk3Var3)) {
                        String str9 = dk3Var3.b;
                        xv1.f(str9, "method");
                        if (!str9.equals("POST") && !str9.equals("PATCH") && !str9.equals("PUT") && !str9.equals("DELETE") && !str9.equals("MOVE")) {
                            return ul3VarA3;
                        }
                        try {
                            ((dz) this.b).a(dk3Var3);
                            return ul3VarA3;
                        } catch (IOException unused6) {
                            return ul3VarA3;
                        }
                    }
                    dz dzVar4 = (dz) this.b;
                    dzVar4.getClass();
                    dk3 dk3Var5 = ul3VarA3.R;
                    String str10 = dk3Var5.b;
                    xv1.f(str10, "method");
                    try {
                        if (!str10.equals("POST") && !str10.equals("PATCH") && !str10.equals("PUT") && !str10.equals("DELETE") && !str10.equals("MOVE")) {
                            if (str10.equals("GET") && !y46.g(ul3VarA3.W).contains("*")) {
                                bz bzVar3 = new bz(ul3VarA3);
                                try {
                                    dw0 dw0Var = dzVar4.R;
                                    String strE4 = y46.e(dk3Var5.a);
                                    mi3 mi3Var = dw0.i0;
                                    qa1 qa1VarF2 = dw0Var.f(-1L, strE4);
                                    if (qa1VarF2 == null) {
                                        dyVar2 = dyVar;
                                    } else {
                                        try {
                                            bzVar3.c(qa1VarF2);
                                            dyVar2 = new dy(dzVar4, qa1VarF2);
                                        } catch (IOException unused7) {
                                            qa1Var = qa1VarF2;
                                            if (qa1Var != 0) {
                                                qa1Var.a();
                                            }
                                            dyVar2 = dyVar;
                                        }
                                    }
                                } catch (IOException unused8) {
                                    qa1Var = dyVar;
                                }
                                break;
                            } else {
                                dyVar2 = dyVar;
                            }
                            if (dyVar2 == null) {
                                return ul3VarA3;
                            }
                            cz czVar = (cz) dyVar2.d;
                            wl3 wl3Var8 = ul3VarA3.X;
                            xv1.c(wl3Var8);
                            fz fzVar = new fz(wl3Var8.n(), dyVar2, d16.a(czVar));
                            strD = ul3VarA3.W.d("Content-Type");
                            if (strD == null) {
                                obj = dyVar;
                            } else {
                                obj = strD;
                            }
                            long jF = ul3VarA3.X.f();
                            sl3 sl3VarK5 = ul3VarA3.k();
                            sl3VarK5.g = new lg3(obj, jF, d16.b(fzVar), 0);
                            return sl3VarK5.a();
                        }
                        dzVar4.a(dk3Var5);
                        break;
                    } catch (IOException unused9) {
                    }
                    dyVar2 = dyVar;
                    if (dyVar2 == null) {
                        return ul3VarA3;
                    }
                    cz czVar2 = (cz) dyVar2.d;
                    wl3 wl3Var9 = ul3VarA3.X;
                    xv1.c(wl3Var9);
                    fz fzVar2 = new fz(wl3Var9.n(), dyVar2, d16.a(czVar2));
                    strD = ul3VarA3.W.d("Content-Type");
                    if (strD == null) {
                        obj = dyVar;
                    } else {
                        obj = strD;
                    }
                    long jF2 = ul3VarA3.X.f();
                    sl3 sl3VarK6 = ul3VarA3.k();
                    sl3VarK6.g = new lg3(obj, jF2, d16.b(fzVar2), 0);
                    return sl3VarK6.a();
                } catch (Throwable th) {
                    if (ul3Var != null && (wl3Var = ul3Var.X) != null) {
                        kw4.d(wl3Var);
                    }
                    throw th;
                }
            case 1:
                zj0 zj0Var = (zj0) this.b;
                kg3 kg3Var2 = (kg3) pv1Var;
                dk3 dk3Var6 = kg3Var2.e;
                ck3 ck3VarB5 = dk3Var6.b();
                cq1 cq1Var3 = dk3Var6.a;
                hk3 hk3Var = dk3Var6.d;
                long j4 = -1;
                if (hk3Var != null) {
                    tj2 tj2VarB = hk3Var.b();
                    if (tj2VarB != null) {
                        ck3VarB5.d("Content-Type", tj2VarB.a);
                    }
                    long jA = hk3Var.a();
                    if (jA != -1) {
                        ck3VarB5.d("Content-Length", String.valueOf(jA));
                        ck3VarB5.c.j("Transfer-Encoding");
                    } else {
                        ck3VarB5.d("Transfer-Encoding", "chunked");
                        ck3VarB5.c.j("Content-Length");
                    }
                }
                if (dk3Var6.a("Host") == null) {
                    ck3VarB5.d("Host", kw4.v(cq1Var3, false));
                }
                if (dk3Var6.a("Connection") == null) {
                    ck3VarB5.d("Connection", "Keep-Alive");
                }
                if (dk3Var6.a("Accept-Encoding") == null && dk3Var6.a("Range") == null) {
                    ck3VarB5.d("Accept-Encoding", "gzip");
                    z = true;
                } else {
                    z = false;
                }
                List listLoadForRequest = zj0Var.loadForRequest(cq1Var3);
                if (!listLoadForRequest.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    Iterator it2 = listLoadForRequest.iterator();
                    int i13 = 0;
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            jc0.A();
                            throw null;
                        }
                        yj0 yj0Var = (yj0) next;
                        Iterator it3 = it2;
                        if (i13 > 0) {
                            sb2.append("; ");
                        }
                        sb2.append(yj0Var.a);
                        sb2.append('=');
                        sb2.append(yj0Var.b);
                        it2 = it3;
                        i13 = i14;
                    }
                    String string2 = sb2.toString();
                    xv1.e(string2, "StringBuilder().apply(builderAction).toString()");
                    ck3VarB5.d("Cookie", string2);
                }
                if (dk3Var6.a("User-Agent") == null) {
                    ck3VarB5.d("User-Agent", "okhttp/4.12.0");
                }
                ul3 ul3VarB3 = kg3Var2.b(ck3VarB5.b());
                sk1 sk1Var6 = ul3VarB3.W;
                up1.b(zj0Var, cq1Var3, sk1Var6);
                sl3 sl3VarK7 = ul3VarB3.k();
                sl3VarK7.a = dk3Var6;
                if (z) {
                    String strD4 = sk1Var6.d("Content-Encoding");
                    if (strD4 == null) {
                        strD4 = null;
                    }
                    if ("gzip".equalsIgnoreCase(strD4) && up1.a(ul3VarB3) && (wl3Var3 = ul3VarB3.X) != null) {
                        hj1 hj1Var = new hj1(wl3Var3.n());
                        rk1 rk1VarF5 = sk1Var6.f();
                        rk1VarF5.j("Content-Encoding");
                        rk1VarF5.j("Content-Length");
                        sl3VarK7.c(rk1VarF5.e());
                        String strD5 = sk1Var6.d("Content-Type");
                        sl3VarK7.g = new lg3(strD5 == null ? null : strD5, j4, d16.b(hj1Var), 0);
                    }
                }
                return sl3VarK7.a();
            case 2:
                if (!((PlayerActivity) this.b).q2) {
                    kg3 kg3Var3 = (kg3) pv1Var;
                    return kg3Var3.b(kg3Var3.e);
                }
                TimeUnit timeUnit = TimeUnit.SECONDS;
                kg3 kg3Var4 = (kg3) pv1Var;
                xv1.f(timeUnit, "unit");
                if (kg3Var4.d == null) {
                    return kg3.a(kg3Var4, 0, null, null, kw4.b("readTimeout", 12, timeUnit), 47).b(kg3Var4.e);
                }
                throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
            default:
                kg3 kg3Var5 = (kg3) pv1Var;
                dk3 dk3Var7 = kg3Var5.e;
                gg3 gg3Var = kg3Var5.a;
                List listJ0 = j21.R;
                ul3 ul3Var3 = null;
                int i15 = 0;
                dk3 dk3VarA = dk3Var7;
                while (true) {
                    boolean z3 = true;
                    while (true) {
                        xv1.f(dk3VarA, "request");
                        if (gg3Var.Z != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        synchronized (gg3Var) {
                            try {
                                if (gg3Var.b0) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (gg3Var.a0) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (z3) {
                            jg3 jg3Var = gg3Var.T;
                            cq1 cq1Var4 = dk3VarA.a;
                            ut2 ut2Var = gg3Var.R;
                            if (cq1Var4.j) {
                                SSLSocketFactory sSLSocketFactory2 = ut2Var.g0;
                                if (sSLSocketFactory2 == null) {
                                    throw new IllegalStateException("CLEARTEXT-only client");
                                }
                                HostnameVerifier hostnameVerifier2 = ut2Var.k0;
                                p70Var = ut2Var.l0;
                                hostnameVerifier = hostnameVerifier2;
                                sSLSocketFactory = sSLSocketFactory2;
                            } else {
                                sSLSocketFactory = null;
                                hostnameVerifier = null;
                                p70Var = null;
                            }
                            gg3Var.X = new v51(jg3Var, new l8(cq1Var4.d, cq1Var4.e, ut2Var.c0, ut2Var.f0, sSLSocketFactory, hostnameVerifier, p70Var, ut2Var.e0, ut2Var.j0, ut2Var.i0, ut2Var.d0), gg3Var);
                        }
                        try {
                            if (gg3Var.d0) {
                                throw new IOException("Canceled");
                            }
                            try {
                                try {
                                    ul3VarB = kg3Var5.b(dk3VarA);
                                } catch (IOException e) {
                                    if (!b(e, gg3Var, dk3VarA, !(e instanceof zg0))) {
                                        Iterator it4 = listJ0.iterator();
                                        while (it4.hasNext()) {
                                            pa6.a(e, (Exception) it4.next());
                                        }
                                        throw e;
                                    }
                                    listJ0 = ic0.j0(listJ0, e);
                                    gg3Var.h(true);
                                    z3 = false;
                                }
                            } catch (on3 e2) {
                                if (!b(e2.S, gg3Var, dk3VarA, false)) {
                                    IOException iOException = e2.R;
                                    xv1.f(iOException, "<this>");
                                    Iterator it5 = listJ0.iterator();
                                    while (it5.hasNext()) {
                                        pa6.a(iOException, (Exception) it5.next());
                                    }
                                    throw iOException;
                                }
                                listJ0 = ic0.j0(listJ0, e2.R);
                                gg3Var.h(true);
                                z3 = false;
                            }
                        } catch (Throwable th3) {
                            gg3Var.h(true);
                            throw th3;
                        }
                        break;
                        z3 = false;
                    }
                    if (ul3Var3 != null) {
                        sl3 sl3VarK8 = ul3VarB.k();
                        sl3 sl3VarK9 = ul3Var3.k();
                        sl3VarK9.g = null;
                        ul3 ul3VarA4 = sl3VarK9.a();
                        if (ul3VarA4.X != null) {
                            throw new IllegalArgumentException("priorResponse.body != null");
                        }
                        sl3VarK8.j = ul3VarA4;
                        ul3VarB = sl3VarK8.a();
                    }
                    ul3Var3 = ul3VarB;
                    dk3VarA = a(ul3Var3, gg3Var.Z);
                    if (dk3VarA == null) {
                        gg3Var.h(false);
                        return ul3Var3;
                    }
                    wl3 wl3Var10 = ul3Var3.X;
                    if (wl3Var10 != null) {
                        kw4.d(wl3Var10);
                    }
                    i15++;
                    if (i15 > 20) {
                        throw new ProtocolException("Too many follow-up requests: " + i15);
                    }
                    gg3Var.h(true);
                }
                break;
        }
    }

    public gz(zj0 zj0Var) {
        this.a = 1;
        xv1.f(zj0Var, "cookieJar");
        this.b = zj0Var;
    }
}

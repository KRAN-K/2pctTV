package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ip extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ip(String str, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                ip ipVar = new ip(this.T, qj0Var, 0);
                ipVar.S = obj;
                return ipVar;
            case 1:
                ip ipVar2 = new ip(this.T, qj0Var, 1);
                ipVar2.S = obj;
                return ipVar2;
            case 2:
                ip ipVar3 = new ip(this.T, qj0Var, 2);
                ipVar3.S = obj;
                return ipVar3;
            case 3:
                ip ipVar4 = new ip(this.T, qj0Var, 3);
                ipVar4.S = obj;
                return ipVar4;
            case 4:
                ip ipVar5 = new ip(this.T, qj0Var, 4);
                ipVar5.S = obj;
                return ipVar5;
            case 5:
                ip ipVar6 = new ip(this.T, qj0Var, 5);
                ipVar6.S = obj;
                return ipVar6;
            case 6:
                ip ipVar7 = new ip(this.T, qj0Var, 6);
                ipVar7.S = obj;
                return ipVar7;
            case 7:
                ip ipVar8 = new ip(this.T, qj0Var, 7);
                ipVar8.S = obj;
                return ipVar8;
            case 8:
                ip ipVar9 = new ip(this.T, qj0Var, 8);
                ipVar9.S = obj;
                return ipVar9;
            case 9:
                ip ipVar10 = new ip(this.T, qj0Var, 9);
                ipVar10.S = obj;
                return ipVar10;
            case 10:
                ip ipVar11 = new ip(this.T, qj0Var, 10);
                ipVar11.S = obj;
                return ipVar11;
            default:
                ip ipVar12 = new ip(this.T, qj0Var, 11);
                ipVar12.S = obj;
                return ipVar12;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
        }
        return ((ip) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:253:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:257:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:259:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:260:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:265:0x0400 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:266:0x0402  */
    /* JADX WARN: Code duplicated, block: B:321:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:35:0x00df  */
    /* JADX WARN: Code duplicated, block: B:385:0x03d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:? A[LOOP:1: B:232:0x0378->B:388:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12, types: [dm3] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v22 */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
        String str;
        Object objA;
        Object objA2;
        boolean z;
        Object objA3;
        Object objA4;
        Object objA5;
        Object objA6;
        Object objA7;
        Object objA8;
        Object objA9;
        Object objA10;
        List list;
        Object objA11;
        ?? A;
        hc4 hc4Var;
        boolean z2 = true;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                sk0 sk0Var = (sk0) this.S;
                cr crVar = cr.a;
                String str2 = cr.h;
                if (str2 == null) {
                    str = "";
                } else {
                    String str3 = c24.J(str2) ? null : str2;
                    if (str3 != null) {
                        String strEncode = URLEncoder.encode(str3, "UTF-8");
                        String str4 = cr.i;
                        xv1.f(str4, "v");
                        String strEncode2 = URLEncoder.encode(str4, "UTF-8");
                        String str5 = cr.j;
                        xv1.f(str5, "v");
                        str = "?device=" + ((Object) strEncode) + "&name=" + ((Object) strEncode2) + "&platform=" + ((Object) URLEncoder.encode(str5, "UTF-8"));
                        if (str == null) {
                            str = "";
                        }
                    } else {
                        str = "";
                    }
                }
                String strConcat = "/api/auth/me".concat(str);
                String str6 = this.T;
                return new em3(cr.a(strConcat, str6, new hp(str6, sk0Var)));
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                String str7 = this.T;
                try {
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    InputStream inputStreamE = v04.e(str7);
                    if (inputStreamE != null) {
                        try {
                            x83 x83Var = x83.a;
                            objA = x83.a(0, v46.b(inputStreamE));
                            inputStreamE.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                s66.a(inputStreamE, th);
                                throw th2;
                            }
                        }
                    } else {
                        objA = null;
                    }
                } catch (Throwable th3) {
                    objA = o56.a(th3);
                }
                if (objA instanceof dm3) {
                    return null;
                }
                return objA;
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                String str8 = this.T;
                try {
                    ConcurrentHashMap concurrentHashMap2 = v04.a;
                    InputStream inputStreamE2 = v04.e(str8);
                    if (inputStreamE2 != null) {
                        try {
                            x83 x83Var2 = x83.a;
                            objA2 = x83.a(0, v46.b(inputStreamE2));
                            inputStreamE2.close();
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                s66.a(inputStreamE2, th4);
                                throw th5;
                            }
                        }
                    } else {
                        objA2 = null;
                    }
                } catch (Throwable th6) {
                    objA2 = o56.a(th6);
                }
                if (objA2 instanceof dm3) {
                    return null;
                }
                return objA2;
            case 3:
                String str9 = this.T;
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                List listV = jc0.v(new Integer(1024), new Integer(1259), new Integer(1296), new Integer(1381), new Integer(7676), new Integer(9197), new Integer(49152), new Integer(49153), new Integer(49154), new Integer(8080));
                List<String> listV2 = jc0.v("description.xml", "dmr.xml", "dmr/description.xml", "ssdp/device-desc.xml", "nrc/ddd.xml", "MediaRenderer/desc.xml");
                Iterator it = listV.iterator();
                vw0 vw0Var = null;
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    for (String str10 : listV2) {
                        try {
                            ConcurrentHashMap concurrentHashMap3 = u50.a;
                            objA3 = u50.f("http://" + str9 + ":" + iIntValue + "/" + str10);
                        } catch (Throwable th7) {
                            objA3 = o56.a(th7);
                        }
                        if (objA3 instanceof dm3) {
                            objA3 = null;
                        }
                        vw0 vw0Var2 = (vw0) objA3;
                        if (vw0Var2 != null && vw0Var2.c.length() > 0) {
                            vw0Var = vw0Var2;
                            if (vw0Var != null) {
                                ConcurrentHashMap concurrentHashMap4 = u50.a;
                                if (!u50.k(3001, 1000, str9) || u50.k(3000, 1000, str9)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (vw0Var == null) {
                                    if (z) {
                                        return new vw0(cd2.p("LG TV (", str9, ")"), t00.p(str9, ":3000"), "", "LG", true, this.T, "urn:schemas-upnp-org:service:AVTransport:1", "");
                                    }
                                    return null;
                                }
                                if (!z && !vw0Var.e) {
                                    z2 = false;
                                }
                                return vw0.a(vw0Var, z2);
                            }
                        }
                        break;
                    }
                    if (vw0Var != null) {
                        ConcurrentHashMap concurrentHashMap5 = u50.a;
                        if (u50.k(3001, 1000, str9)) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (vw0Var == null) {
                            if (!z) {
                                z2 = false;
                            }
                            return vw0.a(vw0Var, z2);
                        }
                        if (z) {
                            return new vw0(cd2.p("LG TV (", str9, ")"), t00.p(str9, ":3000"), "", "LG", true, this.T, "urn:schemas-upnp-org:service:AVTransport:1", "");
                        }
                        return null;
                    }
                }
                ConcurrentHashMap concurrentHashMap6 = u50.a;
                if (u50.k(3001, 1000, str9)) {
                    z = true;
                } else {
                    z = true;
                }
                if (vw0Var == null) {
                    if (!z) {
                        z2 = false;
                    }
                    return vw0.a(vw0Var, z2);
                }
                if (z) {
                    return new vw0(cd2.p("LG TV (", str9, ")"), t00.p(str9, ":3000"), "", "LG", true, this.T, "urn:schemas-upnp-org:service:AVTransport:1", "");
                }
                return null;
            case 4:
                tk0 tk0Var5 = tk0.R;
                o56.d(obj);
                String str11 = this.T;
                try {
                    ConcurrentHashMap concurrentHashMap7 = v04.a;
                    InputStream inputStreamE3 = v04.e(str11);
                    if (inputStreamE3 != null) {
                        try {
                            x83 x83Var3 = x83.a;
                            objA4 = x83.a(0, v46.b(inputStreamE3));
                            inputStreamE3.close();
                        } catch (Throwable th8) {
                            try {
                                throw th8;
                            } catch (Throwable th9) {
                                s66.a(inputStreamE3, th8);
                                throw th9;
                            }
                        }
                    } else {
                        objA4 = null;
                    }
                } catch (Throwable th10) {
                    objA4 = o56.a(th10);
                }
                if (objA4 instanceof dm3) {
                    return null;
                }
                return objA4;
            case 5:
                tk0 tk0Var6 = tk0.R;
                o56.d(obj);
                String str12 = this.T;
                try {
                    ConcurrentHashMap concurrentHashMap8 = v04.a;
                    InputStream inputStreamE4 = v04.e(str12);
                    if (inputStreamE4 != null) {
                        try {
                            x83 x83Var4 = x83.a;
                            objA5 = x83.a(0, v46.b(inputStreamE4));
                            inputStreamE4.close();
                        } catch (Throwable th11) {
                            try {
                                throw th11;
                            } catch (Throwable th12) {
                                s66.a(inputStreamE4, th11);
                                throw th12;
                            }
                        }
                    } else {
                        objA5 = null;
                    }
                } catch (Throwable th13) {
                    objA5 = o56.a(th13);
                }
                if (objA5 instanceof dm3) {
                    return null;
                }
                return objA5;
            case 6:
                tk0 tk0Var7 = tk0.R;
                o56.d(obj);
                String str13 = this.T;
                try {
                    ConcurrentHashMap concurrentHashMap9 = v04.a;
                    InputStream inputStreamE5 = v04.e(str13);
                    if (inputStreamE5 != null) {
                        try {
                            x83 x83Var5 = x83.a;
                            objA6 = x83.a(0, v46.b(inputStreamE5));
                            inputStreamE5.close();
                        } catch (Throwable th14) {
                            try {
                                throw th14;
                            } catch (Throwable th15) {
                                s66.a(inputStreamE5, th14);
                                throw th15;
                            }
                        }
                    } else {
                        objA6 = null;
                    }
                } catch (Throwable th16) {
                    objA6 = o56.a(th16);
                }
                if (objA6 instanceof dm3) {
                    return null;
                }
                return objA6;
            case 7:
                tk0 tk0Var8 = tk0.R;
                o56.d(obj);
                String str14 = this.T;
                try {
                    ConcurrentHashMap concurrentHashMap10 = v04.a;
                    InputStream inputStreamE6 = v04.e(str14);
                    if (inputStreamE6 != null) {
                        try {
                            x83 x83Var6 = x83.a;
                            objA7 = x83.a(0, v46.b(inputStreamE6));
                            inputStreamE6.close();
                        } catch (Throwable th17) {
                            try {
                                throw th17;
                            } catch (Throwable th18) {
                                s66.a(inputStreamE6, th17);
                                throw th18;
                            }
                        }
                    } else {
                        objA7 = null;
                    }
                } catch (Throwable th19) {
                    objA7 = o56.a(th19);
                }
                if (objA7 instanceof dm3) {
                    return null;
                }
                return objA7;
            case 8:
                tk0 tk0Var9 = tk0.R;
                o56.d(obj);
                String str15 = this.T;
                try {
                    ConcurrentHashMap concurrentHashMap11 = v04.a;
                    InputStream inputStreamE7 = v04.e(str15);
                    if (inputStreamE7 != null) {
                        try {
                            x83 x83Var7 = x83.a;
                            objA8 = x83.a(0, v46.b(inputStreamE7));
                            inputStreamE7.close();
                        } catch (Throwable th20) {
                            try {
                                throw th20;
                            } catch (Throwable th21) {
                                s66.a(inputStreamE7, th20);
                                throw th21;
                            }
                        }
                    } else {
                        objA8 = null;
                    }
                } catch (Throwable th22) {
                    objA8 = o56.a(th22);
                }
                if (objA8 instanceof dm3) {
                    return null;
                }
                return objA8;
            case 9:
                tk0 tk0Var10 = tk0.R;
                o56.d(obj);
                String str16 = this.T;
                try {
                    ConcurrentHashMap concurrentHashMap12 = v04.a;
                    InputStream inputStreamE8 = v04.e(str16);
                    if (inputStreamE8 != null) {
                        try {
                            x83 x83Var8 = x83.a;
                            objA9 = x83.a(0, v46.b(inputStreamE8));
                            inputStreamE8.close();
                        } catch (Throwable th23) {
                            try {
                                throw th23;
                            } catch (Throwable th24) {
                                s66.a(inputStreamE8, th23);
                                throw th24;
                            }
                        }
                    } else {
                        objA9 = null;
                    }
                } catch (Throwable th25) {
                    objA9 = o56.a(th25);
                }
                if (objA9 instanceof dm3) {
                    return null;
                }
                return objA9;
            case 10:
                tk0 tk0Var11 = tk0.R;
                o56.d(obj);
                String str17 = this.T;
                try {
                    ConcurrentHashMap concurrentHashMap13 = v04.a;
                    InputStream inputStreamE9 = v04.e(str17);
                    if (inputStreamE9 != null) {
                        try {
                            x83 x83Var9 = x83.a;
                            objA10 = x83.a(0, v46.b(inputStreamE9));
                            inputStreamE9.close();
                        } catch (Throwable th26) {
                            try {
                                throw th26;
                            } catch (Throwable th27) {
                                s66.a(inputStreamE9, th26);
                                throw th27;
                            }
                        }
                    } else {
                        objA10 = null;
                    }
                } catch (Throwable th28) {
                    objA10 = o56.a(th28);
                }
                if (objA10 instanceof dm3) {
                    return null;
                }
                return objA10;
            default:
                tk0 tk0Var12 = tk0.R;
                o56.d(obj);
                String lowerCase = c24.p0(this.T).toString().toLowerCase(Locale.ROOT);
                xv1.e(lowerCase, "toLowerCase(...)");
                Pattern patternCompile = Pattern.compile("\\s+");
                xv1.e(patternCompile, "compile(...)");
                String strReplaceAll = patternCompile.matcher(lowerCase).replaceAll(" ");
                xv1.e(strReplaceAll, "replaceAll(...)");
                if (strReplaceAll.length() < 2) {
                    return j21.R;
                }
                ye1 ye1Var = jc4.f;
                synchronized (ye1Var) {
                    list = (List) ye1Var.get(strReplaceAll);
                }
                if (list == null) {
                    gc4 gc4Var = jc4.d;
                    gc4Var.getClass();
                    if (System.currentTimeMillis() < gc4Var.b) {
                        return null;
                    }
                    String strEncode3 = URLEncoder.encode(strReplaceAll, "UTF-8");
                    xv1.e(strEncode3, "encode(...)");
                    try {
                        objA11 = jc4.a("https://v3.sg.media-imdb.com/suggestion/x/" + k24.q(strEncode3, "+", "%20", false) + ".json", false);
                    } catch (Throwable th29) {
                        objA11 = o56.a(th29);
                    }
                    if (objA11 instanceof dm3) {
                        objA11 = null;
                    }
                    String str18 = (String) objA11;
                    if (str18 != null) {
                        try {
                            rw1 rw1VarS = new tw1(str18).s("d");
                            mv1 mv1VarH = q46.h(0, rw1VarS != null ? rw1VarS.R.size() : 0);
                            A = new ArrayList();
                            Iterator it2 = mv1VarH.iterator();
                            while (((lv1) it2).T) {
                                int iNextInt = ((lv1) it2).nextInt();
                                xv1.c(rw1VarS);
                                tw1 tw1VarJ = rw1VarS.j(iNextInt);
                                if (tw1VarJ == null) {
                                    hc4Var = null;
                                } else {
                                    String strW = tw1VarJ.w(TranslateLanguage.INDONESIAN, "");
                                    xv1.c(strW);
                                    if (!k24.u(strW, "tt", false) || !jc4.g.contains(tw1VarJ.w("qid", ""))) {
                                        strW = null;
                                    }
                                    if (strW != null) {
                                        Integer num = new Integer(tw1VarJ.r(Integer.MAX_VALUE, "rank"));
                                        if (num.intValue() <= 0) {
                                            num = null;
                                        }
                                        hc4Var = new hc4(strW, num != null ? num.intValue() : Integer.MAX_VALUE);
                                    } else {
                                        hc4Var = null;
                                    }
                                }
                                if (hc4Var != null) {
                                    A.add(hc4Var);
                                }
                            }
                        } catch (Throwable th30) {
                            A = o56.a(th30);
                        }
                        boolean z3 = A instanceof dm3;
                        ?? r7 = A;
                        if (z3) {
                            r7 = 0;
                        }
                        list = (List) r7;
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        gc4 gc4Var2 = jc4.d;
                        gc4Var2.a++;
                        if (gc4Var2.a < 3) {
                            return null;
                        }
                        gc4Var2.a = 0;
                        gc4Var2.b = System.currentTimeMillis() + 3600000;
                        return null;
                    }
                    jc4.d.a = 0;
                    ye1 ye1Var2 = jc4.f;
                    synchronized (ye1Var2) {
                        ye1Var2.put(strReplaceAll, list);
                    }
                    break;
                }
                return list;
        }
    }
}

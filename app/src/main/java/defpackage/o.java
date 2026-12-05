package defpackage;

import android.content.Context;
import android.util.Base64;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends u02 implements df1 {
    public static final o S;
    public static final o T;
    public static final o U;
    public static final o V;
    public static final o W;
    public static final o X;
    public static final o Y;
    public static final o Z;
    public static final o a0;
    public static final o b0;
    public static final o c0;
    public static final o d0;
    public static final o e0;
    public static final o f0;
    public static final o g0;
    public static final o h0;
    public static final o i0;
    public static final o j0;
    public static final o k0;
    public static final o l0;
    public static final o m0;
    public static final o n0;
    public static final o o0;
    public static final o p0;
    public static final o q0;
    public static final o r0;
    public static final o s0;
    public static final o t0;
    public static final o u0;
    public static final o v0;
    public final /* synthetic */ int R;

    static {
        int i = 1;
        S = new o(i, 0);
        T = new o(i, 1);
        U = new o(i, 2);
        V = new o(i, 3);
        W = new o(i, 4);
        X = new o(i, 5);
        Y = new o(i, 6);
        Z = new o(i, 7);
        a0 = new o(i, 8);
        b0 = new o(i, 9);
        c0 = new o(i, 10);
        d0 = new o(i, 11);
        e0 = new o(i, 12);
        f0 = new o(i, 13);
        g0 = new o(i, 14);
        h0 = new o(i, 15);
        i0 = new o(i, 16);
        j0 = new o(i, 17);
        k0 = new o(i, 18);
        l0 = new o(i, 19);
        m0 = new o(i, 20);
        n0 = new o(i, 21);
        o0 = new o(i, 22);
        p0 = new o(i, 23);
        q0 = new o(i, 24);
        r0 = new o(i, 25);
        s0 = new o(i, 26);
        t0 = new o(i, 27);
        u0 = new o(i, 28);
        v0 = new o(i, 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i, int i2) {
        super(i);
        this.R = i2;
    }

    /* JADX WARN: Code duplicated, block: B:289:0x07c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v82, types: [java.lang.Object, tw1] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r34v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [j21] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.ArrayList] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        Object objA;
        Object objA2;
        String strW;
        String strW2;
        ?? arrayList;
        Map map;
        yn ynVar;
        Map map2;
        no noVar;
        ?? r2;
        String str;
        String strW3;
        Object obj2;
        zn znVar;
        List list;
        bo boVar;
        List list2;
        int i = this.R;
        String str2 = TMDb3.Params.Key.YEAR;
        String str3 = "poster";
        String str4 = "";
        switch (i) {
            case 0:
                String str5 = (String) obj;
                xv1.f(str5, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(k24.u(c24.t0(str5).toString(), "#", false));
            case 1:
                return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 2:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 3:
                return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 4:
                tw1 tw1Var = (tw1) obj;
                xv1.f(tw1Var, "json");
                String strW4 = tw1Var.w("pk", "");
                Context contextH = c41.h();
                if (contextH != null && strW4 != null && !c24.J(strW4)) {
                    try {
                        objA = Base64.decode(strW4, 0);
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    Object obj3 = objA;
                    if (obj3 instanceof dm3) {
                        obj3 = null;
                    }
                    byte[] bArr = (byte[]) obj3;
                    if (bArr != null) {
                        if (bArr.length != 32) {
                            bArr = null;
                        }
                        if (bArr != null && !Arrays.equals(bArr, c41.p(contextH))) {
                            try {
                                InputStream inputStreamOpen = contextH.getAssets().open("eng.bin");
                                try {
                                    xv1.c(inputStreamOpen);
                                    objA2 = v46.b(inputStreamOpen);
                                    inputStreamOpen.close();
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        s66.a(inputStreamOpen, th2);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                objA2 = o56.a(th4);
                            }
                            if (objA2 instanceof dm3) {
                                objA2 = null;
                            }
                            byte[] bArr2 = (byte[]) objA2;
                            if (bArr2 == null) {
                                try {
                                    c41.o(contextH, bArr);
                                } catch (Throwable th5) {
                                    o56.a(th5);
                                }
                                c41.c = null;
                                new Thread(new z8(5)).start();
                            } else {
                                byte[] bArrE = c41.e(bArr2, bArr);
                                if (bArrE != null) {
                                    Arrays.fill(bArrE, (byte) 0);
                                }
                                if (bArrE != null) {
                                    c41.o(contextH, bArr);
                                    c41.c = null;
                                    new Thread(new z8(5)).start();
                                }
                            }
                        }
                    }
                    break;
                }
                return new qw2(tw1Var.w("token", ""), Long.valueOf(tw1Var.u(0L, "ttl")));
            case 5:
                tw1 tw1Var2 = (tw1) obj;
                xv1.f(tw1Var2, TranslateLanguage.ITALIAN);
                return tw1Var2.w("nonce", "");
            case 6:
                tw1 tw1Var3 = (tw1) obj;
                xv1.f(tw1Var3, TranslateLanguage.ITALIAN);
                String strW5 = tw1Var3.w("token", "");
                xv1.c(strW5);
                if (c24.J(strW5)) {
                    return null;
                }
                return strW5;
            case 7:
                tw1 tw1Var4 = (tw1) obj;
                xv1.f(tw1Var4, TranslateLanguage.ITALIAN);
                return tw1Var4.k("token");
            case 8:
                tw1 tw1Var5 = (tw1) obj;
                xv1.f(tw1Var5, TranslateLanguage.ITALIAN);
                cr crVar = cr.a;
                return cr.e(tw1Var5.i("profile"));
            case 9:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4.a;
            case 10:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4.a;
            case 11:
                tw1 tw1Var6 = (tw1) obj;
                xv1.f(tw1Var6, TranslateLanguage.ITALIAN);
                int iR = tw1Var6.r(3, "max");
                cr crVar2 = cr.a;
                return new wn(iR, cr.C(tw1Var6.s("devices")));
            case 12:
                tw1 tw1Var7 = (tw1) obj;
                xv1.f(tw1Var7, TranslateLanguage.ITALIAN);
                return tw1Var7.k("recoveryCode");
            case 13:
                tw1 tw1Var8 = (tw1) obj;
                xv1.f(tw1Var8, TranslateLanguage.ITALIAN);
                return tw1Var8.k("photo");
            case 14:
                tw1 tw1Var9 = (tw1) obj;
                xv1.f(tw1Var9, "json");
                rw1 rw1VarS = tw1Var9.s("profiles");
                if (rw1VarS == null) {
                    rw1VarS = new rw1();
                }
                int iR2 = tw1Var9.r(5, "max");
                mv1 mv1VarH = q46.h(0, rw1VarS.R.size());
                ArrayList arrayList2 = new ArrayList(kc0.B(mv1VarH, 10));
                Iterator it = mv1VarH.iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it;
                    if (!lv1Var.T) {
                        return new jo(iR2, arrayList2, tw1Var9.a.containsKey("pin") ? tw1Var9.w("pin", "") : null);
                    }
                    int iNextInt = lv1Var.nextInt();
                    cr crVar3 = cr.a;
                    arrayList2.add(cr.e(rw1VarS.f(iNextInt)));
                }
                break;
            case 15:
                tw1 tw1Var10 = (tw1) obj;
                xv1.f(tw1Var10, TranslateLanguage.ITALIAN);
                return new un(tw1Var10.k("token"), tw1Var10.g("userId"), null);
            case 16:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4.a;
            case 17:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4.a;
            case 18:
                tw1 tw1Var11 = (tw1) obj;
                xv1.f(tw1Var11, TranslateLanguage.ITALIAN);
                return tw1Var11.w("deviceName", "");
            case com.google.crypto.tink.subtle.Base64.Encoder.LINE_GROUPS /* 19 */:
                tw1 tw1Var12 = (tw1) obj;
                xv1.f(tw1Var12, TranslateLanguage.ITALIAN);
                return new eo(tw1Var12.k("code"), tw1Var12.k("poll"), tw1Var12.r(600, "expiresIn"));
            case 20:
                tw1 tw1Var13 = (tw1) obj;
                xv1.f(tw1Var13, TranslateLanguage.ITALIAN);
                String strW6 = tw1Var13.w("status", "expired");
                xv1.e(strW6, "optString(...)");
                String strW7 = tw1Var13.w("token", "");
                xv1.c(strW7);
                if (c24.J(strW7)) {
                    strW7 = null;
                }
                int iR3 = tw1Var13.r(0, "userId");
                String strW8 = tw1Var13.w("username", "");
                xv1.e(strW8, "optString(...)");
                return new co(iR3, strW6, strW7, strW8);
            case 21:
                tw1 tw1Var14 = (tw1) obj;
                xv1.f(tw1Var14, TranslateLanguage.ITALIAN);
                if (tw1Var14.p("alreadyVip", false)) {
                    return new vn("", "", 0.0d, null, null, true, !tw1Var14.p("vip", true));
                }
                tw1 tw1VarT = tw1Var14.t("onChain");
                String strK = tw1Var14.k("invoiceId");
                String strW9 = tw1Var14.w("checkoutLink", "");
                xv1.e(strW9, "optString(...)");
                return new vn(strK, strW9, tw1Var14.q("amountUsd", 0.0d), (tw1VarT == null || (strW2 = tw1VarT.w("address", "")) == null || c24.J(strW2)) ? null : strW2, (tw1VarT == null || (strW = tw1VarT.w("amountBtc", "")) == null || c24.J(strW) || strW.equals("0")) ? null : strW, false, false);
            case 22:
                tw1 tw1Var15 = (tw1) obj;
                k21 k21Var = k21.R;
                xv1.f(tw1Var15, TranslateLanguage.ITALIAN);
                boolean zP = tw1Var15.p("enabled", false);
                String str6 = "priceUsd";
                double dQ = tw1Var15.q("priceUsd", 10.0d);
                boolean zP2 = tw1Var15.p("vip", false);
                int iR4 = tw1Var15.r(0, "vipPaid");
                boolean zP3 = tw1Var15.p("vipAdmin", false);
                double dQ2 = tw1Var15.q("creditUsd", 0.0d);
                double dQ3 = tw1Var15.q("pendingUsd", 0.0d);
                double dQ4 = tw1Var15.q("dueUsd", tw1Var15.q("priceUsd", 10.0d));
                rw1 rw1VarS2 = tw1Var15.s("tiers");
                double d = Double.NaN;
                if (rw1VarS2 != null) {
                    mv1 mv1VarH2 = q46.h(0, rw1VarS2.R.size());
                    arrayList = new ArrayList();
                    Iterator it2 = mv1VarH2.iterator();
                    while (true) {
                        lv1 lv1Var2 = (lv1) it2;
                        if (lv1Var2.T) {
                            tw1 tw1VarJ = rw1VarS2.j(lv1Var2.nextInt());
                            if (tw1VarJ == null) {
                                noVar = null;
                            } else {
                                rw1 rw1VarS3 = tw1VarJ.s("benefits");
                                double dQ5 = tw1VarJ.q(str6, d);
                                String strW10 = tw1VarJ.w(TranslateLanguage.INDONESIAN, "");
                                xv1.e(strW10, "optString(...)");
                                int iR5 = tw1VarJ.r(0, "devices");
                                mv1 mv1VarH3 = q46.h(0, rw1VarS3 != null ? rw1VarS3.R.size() : 0);
                                ArrayList arrayList3 = new ArrayList(kc0.B(mv1VarH3, 10));
                                Iterator it3 = mv1VarH3.iterator();
                                while (true) {
                                    lv1 lv1Var3 = (lv1) it3;
                                    if (lv1Var3.T) {
                                        int iNextInt2 = lv1Var3.nextInt();
                                        xv1.c(rw1VarS3);
                                        arrayList3.add(rw1VarS3.k(iNextInt2, ""));
                                    } else {
                                        int iR6 = tw1VarJ.r(0, "profiles");
                                        double dQ6 = tw1VarJ.q("listPriceUsd", dQ5);
                                        Double dValueOf = Double.valueOf(dQ6);
                                        if (dQ6 < dQ5) {
                                            dValueOf = null;
                                        }
                                        noVar = new no(strW10, dQ5, iR5, arrayList3, iR6, dValueOf != null ? dValueOf.doubleValue() : dQ5, q46.d(tw1VarJ.r(0, "discountPct"), 0, 90));
                                    }
                                }
                            }
                            if (noVar != null) {
                                arrayList.add(noVar);
                            }
                            str6 = str6;
                            d = Double.NaN;
                        }
                    }
                } else {
                    arrayList = j21.R;
                }
                ?? r34 = arrayList;
                String strW11 = tw1Var15.w("tier", "");
                xv1.e(strW11, "optString(...)");
                tw1 tw1VarT2 = tw1Var15.t("dues");
                if (tw1VarT2 != null) {
                    Iterator itN = tw1VarT2.n();
                    xv1.e(itN, "keys(...)");
                    vr3 vr3VarB = as3.b(itN);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj4 : (nh0) vr3VarB) {
                        linkedHashMap.put(obj4, Double.valueOf(tw1VarT2.q((String) obj4, Double.NaN)));
                    }
                    map = linkedHashMap;
                } else {
                    map = k21Var;
                }
                boolean zP4 = tw1Var15.p("lightning", true);
                boolean zP5 = tw1Var15.p("onChain", true);
                boolean zP6 = tw1Var15.p("vouchers", true);
                boolean zP7 = tw1Var15.p("vouchersSelf", false);
                tw1 tw1VarT3 = tw1Var15.t("discount");
                if (tw1VarT3 != null) {
                    String strW12 = tw1VarT3.w("text", "");
                    xv1.e(strW12, "optString(...)");
                    ynVar = new yn(q46.d(tw1VarT3.r(0, "vipPct"), 0, 90), q46.d(tw1VarT3.r(0, "foundersPct"), 0, 90), tw1VarT3.u(0L, "endsAt"), c24.m0(160, c24.p0(strW12).toString()));
                } else {
                    ynVar = null;
                }
                tw1 tw1VarT4 = tw1Var15.t("duesFull");
                if (tw1VarT4 != null) {
                    Iterator itN2 = tw1VarT4.n();
                    xv1.e(itN2, "keys(...)");
                    vr3 vr3VarB2 = as3.b(itN2);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj5 : (nh0) vr3VarB2) {
                        linkedHashMap2.put(obj5, Double.valueOf(tw1VarT4.q((String) obj5, Double.NaN)));
                    }
                    map2 = linkedHashMap2;
                } else {
                    map2 = k21Var;
                }
                return new go(zP, dQ, zP2, iR4, zP3, dQ2, dQ3, dQ4, r34, strW11, map, zP4, zP5, zP6, zP7, ynVar, map2);
            case 23:
                tw1 tw1Var16 = (tw1) obj;
                xv1.f(tw1Var16, TranslateLanguage.ITALIAN);
                String strK2 = tw1Var16.k("bolt11");
                if (k24.u(strK2, "ln", true)) {
                    return strK2;
                }
                throw new IllegalArgumentException("Failed requirement.");
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                tw1 tw1Var17 = (tw1) obj;
                xv1.f(tw1Var17, TranslateLanguage.ITALIAN);
                String strK3 = tw1Var17.k("address");
                if (c24.J(strK3) || strK3.equals("on-request")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                return strK3;
            case 25:
                ?? r1 = (tw1) obj;
                xv1.f(r1, TranslateLanguage.ITALIAN);
                tw1 tw1VarT5 = r1.t("invoice");
                if (tw1VarT5 == null || (strW3 = tw1VarT5.w("status", "")) == null || c24.J(strW3)) {
                    r2 = 0;
                    str = null;
                } else {
                    str = strW3;
                    r2 = 0;
                }
                boolean zP8 = r1.p("vip", r2);
                int iR7 = r1.r(r2, "vipPaid");
                double dQ7 = r1.q("creditUsd", 0.0d);
                double dQ8 = r1.q("pendingUsd", 0.0d);
                String strW13 = r1.w("tier", "");
                xv1.e(strW13, "optString(...)");
                return new ho(str, zP8, iR7, dQ7, dQ8, strW13);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                tw1 tw1Var18 = (tw1) obj;
                xv1.f(tw1Var18, TranslateLanguage.ITALIAN);
                return tw1Var18.k("url");
            case 27:
                String str7 = TMDb3.Params.Key.YEAR;
                String str8 = "poster";
                tw1 tw1Var19 = (tw1) obj;
                xv1.f(tw1Var19, "json");
                rw1 rw1VarS4 = tw1Var19.s("removed");
                cr crVar4 = cr.a;
                if (rw1VarS4 == null) {
                    obj2 = j21.R;
                } else {
                    mv1 mv1VarH4 = q46.h(0, rw1VarS4.R.size());
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it4 = mv1VarH4.iterator();
                    while (true) {
                        lv1 lv1Var4 = (lv1) it4;
                        if (lv1Var4.T) {
                            tw1 tw1VarJ2 = rw1VarS4.j(lv1Var4.nextInt());
                            if (tw1VarJ2 == null) {
                                znVar = null;
                            } else {
                                int iR8 = tw1VarJ2.r(0, "tmdb_id");
                                String strW14 = tw1VarJ2.w("media_type", "movie");
                                xv1.e(strW14, "optString(...)");
                                znVar = new zn(iR8, tw1VarJ2.u(0L, "removed_at") * 1000, strW14);
                            }
                            if (znVar != null) {
                                arrayList4.add(znVar);
                            }
                            rw1VarS4 = rw1VarS4;
                            str4 = str4;
                        } else {
                            obj2 = arrayList4;
                        }
                    }
                }
                String str9 = str4;
                cr.l = obj2;
                rw1 rw1VarH = tw1Var19.h("items");
                mv1 mv1VarH5 = q46.h(0, rw1VarH.R.size());
                ArrayList arrayList5 = new ArrayList(kc0.B(mv1VarH5, 10));
                Iterator it5 = mv1VarH5.iterator();
                while (true) {
                    lv1 lv1Var5 = (lv1) it5;
                    if (!lv1Var5.T) {
                        return arrayList5;
                    }
                    tw1 tw1VarF = rw1VarH.f(lv1Var5.nextInt());
                    int iG = tw1VarF.g("tmdb_id");
                    String strK4 = tw1VarF.k("media_type");
                    String strK5 = tw1VarF.k("title");
                    String str10 = str9;
                    String str11 = str8;
                    String strW15 = tw1VarF.w(str11, str10);
                    xv1.c(strW15);
                    String str12 = !c24.J(strW15) ? strW15 : null;
                    String str13 = str7;
                    String strW16 = tw1VarF.w(str13, str10);
                    xv1.e(strW16, "optString(...)");
                    arrayList5.add(new b35(iG, strK4, strK5, str12, strW16, tw1VarF.j("watched_at") * 1000));
                    str8 = str11;
                    str9 = str10;
                    str7 = str13;
                }
                break;
            case 28:
                tw1 tw1Var20 = (tw1) obj;
                xv1.f(tw1Var20, "json");
                rw1 rw1VarH2 = tw1Var20.h("items");
                mv1 mv1VarH6 = q46.h(0, rw1VarH2.R.size());
                ArrayList arrayList6 = new ArrayList(kc0.B(mv1VarH6, 10));
                Iterator it6 = mv1VarH6.iterator();
                while (true) {
                    lv1 lv1Var6 = (lv1) it6;
                    if (!lv1Var6.T) {
                        rw1 rw1VarS5 = tw1Var20.s("removed");
                        if (rw1VarS5 == null) {
                            list = j21.R;
                        } else {
                            mv1 mv1VarH7 = q46.h(0, rw1VarS5.R.size());
                            ArrayList arrayList7 = new ArrayList();
                            Iterator it7 = mv1VarH7.iterator();
                            while (true) {
                                lv1 lv1Var7 = (lv1) it7;
                                if (lv1Var7.T) {
                                    tw1 tw1VarJ3 = rw1VarS5.j(lv1Var7.nextInt());
                                    if (tw1VarJ3 == null) {
                                        boVar = null;
                                    } else {
                                        int iR9 = tw1VarJ3.r(0, "tmdb_id");
                                        String strW17 = tw1VarJ3.w("media_type", "movie");
                                        xv1.e(strW17, "optString(...)");
                                        boVar = new bo(iR9, tw1VarJ3.u(0L, "removed_at"), strW17);
                                    }
                                    if (boVar != null) {
                                        arrayList7.add(boVar);
                                    }
                                    rw1VarS5 = rw1VarS5;
                                    it7 = it7;
                                } else {
                                    list = arrayList7;
                                }
                            }
                        }
                        return new ao(arrayList6, list);
                    }
                    tw1 tw1VarF2 = rw1VarH2.f(lv1Var6.nextInt());
                    int iG2 = tw1VarF2.g("tmdb_id");
                    String strK6 = tw1VarF2.k("media_type");
                    String strK7 = tw1VarF2.k("title");
                    String strW18 = tw1VarF2.w(str3, "");
                    xv1.c(strW18);
                    String str14 = !c24.J(strW18) ? strW18 : null;
                    String strW19 = tw1VarF2.w(str2, "");
                    xv1.e(strW19, "optString(...)");
                    arrayList6.add(new mo2(tw1VarF2.q("vote", 0.0d), iG2, tw1VarF2.u(0L, "added_at"), strK6, strK7, str14, null, strW19));
                    rw1VarH2 = rw1VarH2;
                    str2 = str2;
                    str3 = str3;
                }
                break;
            default:
                tw1 tw1Var21 = (tw1) obj;
                xv1.f(tw1Var21, "json");
                rw1 rw1VarH3 = tw1Var21.h("items");
                mv1 mv1VarH8 = q46.h(0, rw1VarH3.R.size());
                ArrayList arrayList8 = new ArrayList(kc0.B(mv1VarH8, 10));
                Iterator it8 = mv1VarH8.iterator();
                while (true) {
                    lv1 lv1Var8 = (lv1) it8;
                    if (!lv1Var8.T) {
                        rw1 rw1VarS6 = tw1Var21.s("removed");
                        if (rw1VarS6 == null) {
                            list2 = j21.R;
                        } else {
                            mv1 mv1VarH9 = q46.h(0, rw1VarS6.R.size());
                            ArrayList arrayList9 = new ArrayList();
                            Iterator it9 = mv1VarH9.iterator();
                            while (true) {
                                lv1 lv1Var9 = (lv1) it9;
                                if (lv1Var9.T) {
                                    String strK8 = rw1VarS6.k(lv1Var9.nextInt(), "");
                                    xv1.c(strK8);
                                    if (c24.J(strK8)) {
                                        strK8 = null;
                                    }
                                    if (strK8 != null) {
                                        arrayList9.add(strK8);
                                    }
                                } else {
                                    list2 = arrayList9;
                                }
                            }
                        }
                        return new mo(arrayList8, list2);
                    }
                    tw1 tw1VarF3 = rw1VarH3.f(lv1Var8.nextInt());
                    arrayList8.add(new lo(tw1VarF3.j("position_ms"), tw1VarF3.u(0L, "updated_at"), tw1VarF3.k("item_key")));
                }
                break;
        }
    }
}

package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.io.Serializable;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.scraper.Subtitle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y73 {
    public static volatile WebView d;
    public static volatile ce0 e;
    public static final y73 a = new y73();
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static final Handler c = new Handler(Looper.getMainLooper());
    public static final ConcurrentHashMap f = new ConcurrentHashMap();
    public static final AtomicLong g = new AtomicLong();
    public static final AtomicLong h = new AtomicLong();
    public static final rr3 i = new rr3(4);
    public static final ww0 j = new ww0(1);
    public static final wt0 k = new wt0(1);
    public static final f74 l = di5.e(l3.o0);

    public static final int a(String str) {
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            xv1.e(string, "toString(...)");
            Integer numK = j24.k(string);
            if (numK != null) {
                int iIntValue = numK.intValue();
                if (iIntValue == 4) {
                    return 2160;
                }
                return iIntValue;
            }
        }
        return (str == null || !c24.w(str, "4k", true)) ? 0 : 2160;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0291 A[LOOP:1: B:98:0x028b->B:100:0x0291, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:102:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:113:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:115:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:117:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:119:0x0303  */
    /* JADX WARN: Code duplicated, block: B:122:0x0308  */
    /* JADX WARN: Code duplicated, block: B:126:0x0315  */
    /* JADX WARN: Code duplicated, block: B:129:0x0322  */
    /* JADX WARN: Code duplicated, block: B:132:0x0332  */
    /* JADX WARN: Code duplicated, block: B:134:0x0335  */
    /* JADX WARN: Code duplicated, block: B:136:0x033d  */
    /* JADX WARN: Code duplicated, block: B:139:0x034d  */
    /* JADX WARN: Code duplicated, block: B:144:0x035b  */
    /* JADX WARN: Code duplicated, block: B:147:0x036a  */
    /* JADX WARN: Code duplicated, block: B:150:0x037b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0387  */
    /* JADX WARN: Code duplicated, block: B:154:0x0391  */
    /* JADX WARN: Code duplicated, block: B:158:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:160:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:163:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:168:0x024a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x03d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x03d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0310 A[EDGE_INSN: B:180:0x0310->B:124:0x0310 BREAK  A[LOOP:2: B:106:0x02c3->B:123:0x030b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x030b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0394 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0191  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b9 A[Catch: all -> 0x01be, TRY_LEAVE, TryCatch #1 {all -> 0x01be, blocks: (B:50:0x01b1, B:53:0x01b9), top: B:170:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:65:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:72:0x0216  */
    /* JADX WARN: Code duplicated, block: B:74:0x0220  */
    /* JADX WARN: Code duplicated, block: B:76:0x0226  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:89:0x025c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0260  */
    /* JADX WARN: Code duplicated, block: B:94:0x0267 A[PHI: r11
  0x0267: PHI (r11v24 cq1) = (r11v8 cq1), (r11v25 cq1) binds: [B:93:0x0265, B:81:0x0248] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x026b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0273  */
    public static final Serializable b(Context context, z73 z73Var, String str, String str2, Integer num, Integer num2, sj0 sj0Var) throws Throwable {
        w73 w73Var;
        Object objA;
        y73 y73Var;
        String str3;
        String str4;
        z73 z73Var2;
        String str5;
        Object obj;
        Integer num3;
        String strN;
        qj0 qj0Var;
        be0 be0Var;
        y73 y73Var2;
        Object objF;
        String str6;
        y73 y73Var3;
        z73 z73Var3;
        String str7;
        Object objA2;
        tw1 tw1Var;
        rw1 rw1VarS;
        boolean z;
        ArrayList arrayList;
        Iterator it;
        lv1 lv1Var;
        tw1 tw1VarJ;
        String string;
        cq1 cq1Var;
        cq1 cq1VarC;
        String str8;
        tw1 tw1VarT;
        Map linkedHashMap;
        rw1 rw1VarS2;
        List list;
        String str9;
        String strW;
        String strConcat;
        String str10;
        String strW2;
        String str11;
        Object t73Var;
        StringBuilder sb;
        int length;
        int i2;
        String string2;
        char cCharAt;
        ArrayList arrayList2;
        Iterator it2;
        lv1 lv1Var2;
        tw1 tw1VarJ2;
        rw1 rw1Var;
        Subtitle subtitle;
        String strW3;
        String strW4;
        if (sj0Var instanceof w73) {
            w73Var = (w73) sj0Var;
            int i3 = w73Var.Z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                w73Var.Z = i3 - Integer.MIN_VALUE;
            } else {
                w73Var = new w73(sj0Var);
            }
        } else {
            w73Var = new w73(sj0Var);
        }
        Object obj2 = w73Var.Y;
        tk0 tk0Var = tk0.R;
        int i4 = w73Var.Z;
        ConcurrentHashMap concurrentHashMap = f;
        j21 j21Var = j21.R;
        if (i4 == 0) {
            o56.d(obj2);
            try {
                objA = ka1.f(z73Var.c, u80.a);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            String str12 = (String) objA;
            if (str12 != null) {
                y73Var = a;
                w73Var.R = y73Var;
                w73Var.S = z73Var;
                w73Var.T = str;
                str3 = str2;
                w73Var.U = str3;
                Integer num4 = num;
                w73Var.V = num4;
                w73Var.W = num2;
                w73Var.X = str12;
                w73Var.Z = 1;
                Object objD = y73Var.d(context, w73Var);
                if (objD == tk0Var) {
                    return tk0Var;
                }
                str4 = str12;
                obj2 = objD;
                z73Var2 = z73Var;
                str5 = str;
                obj = num2;
                num3 = num4;
            }
            return j21Var;
        }
        if (i4 == 1) {
            str4 = w73Var.X;
            obj = w73Var.W;
            Integer num5 = w73Var.V;
            String str13 = (String) w73Var.U;
            str5 = w73Var.T;
            z73Var2 = w73Var.S;
            y73Var = w73Var.R;
            o56.d(obj2);
            num3 = num5;
            str3 = str13;
        } else if (i4 == 2) {
            be0Var = (be0) w73Var.U;
            String str14 = w73Var.T;
            z73 z73Var4 = w73Var.S;
            y73Var2 = w73Var.R;
            o56.d(obj2);
            strN = str14;
            z73Var2 = z73Var4;
            qj0Var = null;
            v73 v73Var = new v73(be0Var, qj0Var, 1);
            w73Var.R = y73Var2;
            w73Var.S = z73Var2;
            w73Var.T = strN;
            w73Var.U = qj0Var;
            w73Var.Z = 3;
            objF = d96.f(45000L, v73Var, w73Var);
            if (objF == tk0Var) {
                return tk0Var;
            }
            str6 = strN;
            obj2 = objF;
            y73Var3 = y73Var2;
            z73Var3 = z73Var2;
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str6 = w73Var.T;
            z73Var3 = w73Var.S;
            y73Var3 = w73Var.R;
            o56.d(obj2);
            j21Var = j21Var;
        }
        str7 = (String) obj2;
        concurrentHashMap.remove(str6);
        y73Var3.getClass();
        Handler handler = c;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new z8(8), 181000L);
        try {
            if (str7 != null) {
                objA2 = new tw1(str7);
                if (objA2 instanceof dm3) {
                    objA2 = null;
                }
                tw1Var = (tw1) objA2;
                if (tw1Var != null) {
                    if (tw1Var.a.containsKey("error")) {
                        b83 b83Var = z73Var3.b;
                        String strW5 = tw1Var.w("error", "");
                        xv1.e(strW5, "optString(...)");
                        c24.m0(120, strW5);
                    } else {
                        rw1VarS = tw1Var.s("streams");
                        if (rw1VarS != null) {
                            z = false;
                            mv1 mv1VarH = q46.h(0, Math.min(rw1VarS.R.size(), 40));
                            arrayList = new ArrayList();
                            it = mv1VarH.iterator();
                            while (true) {
                                lv1Var = (lv1) it;
                                if (lv1Var.T) {
                                    b83 b83Var2 = z73Var3.b;
                                    arrayList.size();
                                    return arrayList;
                                }
                                tw1VarJ = rw1VarS.j(lv1Var.nextInt());
                                if (tw1VarJ == null) {
                                    t73Var = null;
                                } else {
                                    String strW6 = tw1VarJ.w("url", "");
                                    xv1.e(strW6, "optString(...)");
                                    string = c24.p0(strW6).toString();
                                    if (!k24.u(string, "https://", z) || k24.u(string, "http://", z)) {
                                        try {
                                            bq1 bq1Var = new bq1();
                                            cq1Var = null;
                                            try {
                                                bq1Var.f(null, string);
                                                cq1VarC = bq1Var.c();
                                            } catch (IllegalArgumentException unused) {
                                                cq1VarC = cq1Var;
                                            }
                                        } catch (IllegalArgumentException unused2) {
                                            cq1Var = null;
                                        }
                                        if (cq1VarC != null || (str8 = cq1VarC.d) == null) {
                                            str8 = "";
                                        }
                                        if (e(str8)) {
                                            tw1VarT = tw1VarJ.t("headers");
                                            if (tw1VarT != null) {
                                                Iterator itN = tw1VarT.n();
                                                xv1.e(itN, "keys(...)");
                                                vr3 vr3VarB = as3.b(itN);
                                                linkedHashMap = new LinkedHashMap();
                                                for (Object obj3 : (nh0) vr3VarB) {
                                                    linkedHashMap.put(obj3, tw1VarT.w((String) obj3, ""));
                                                }
                                            } else {
                                                linkedHashMap = k21.R;
                                            }
                                            Map map = linkedHashMap;
                                            rw1VarS2 = tw1VarJ.s("subtitles");
                                            if (rw1VarS2 != null) {
                                                mv1 mv1VarH2 = q46.h(z ? 1 : 0, rw1VarS2.R.size());
                                                arrayList2 = new ArrayList();
                                                it2 = mv1VarH2.iterator();
                                                while (true) {
                                                    lv1Var2 = (lv1) it2;
                                                    if (!lv1Var2.T) {
                                                        break;
                                                    }
                                                    tw1VarJ2 = rw1VarS2.j(lv1Var2.nextInt());
                                                    if (tw1VarJ2 != null) {
                                                        strW3 = tw1VarJ2.w("url", "");
                                                        xv1.c(strW3);
                                                        rw1Var = rw1VarS;
                                                        if (!k24.u(strW3, "http", z)) {
                                                            strW3 = null;
                                                        }
                                                        if (strW3 != null) {
                                                            String strW7 = tw1VarJ2.w(TMDb3.Params.Key.LANGUAGE, "");
                                                            xv1.e(strW7, "optString(...)");
                                                            strW4 = tw1VarJ2.w("name", "");
                                                            if (c24.J(strW4)) {
                                                                strW4 = null;
                                                            }
                                                            subtitle = new Subtitle(strW3, strW7, strW4);
                                                        }
                                                        if (subtitle != null) {
                                                            arrayList2.add(subtitle);
                                                        }
                                                        rw1VarS = rw1Var;
                                                        z = false;
                                                    } else {
                                                        rw1Var = rw1VarS;
                                                    }
                                                    subtitle = null;
                                                    if (subtitle != null) {
                                                        arrayList2.add(subtitle);
                                                    }
                                                    rw1VarS = rw1Var;
                                                    z = false;
                                                }
                                                list = arrayList2;
                                            } else {
                                                list = j21Var;
                                            }
                                            rw1VarS = rw1VarS;
                                            str9 = z73Var3.b.b;
                                            if (c24.J(str9)) {
                                                str9 = z73Var3.b.a;
                                            }
                                            strW = tw1VarJ.w("quality", "");
                                            if (c24.J(strW)) {
                                                strW = null;
                                            }
                                            if (strW != null || (strConcat = " · ".concat(strW)) == null) {
                                                strConcat = "";
                                            }
                                            String strP = cd2.p("[Plugin] ", str9, strConcat);
                                            if (!c24.w(string, ".m3u8", true) || c24.w(string, "/hls", true)) {
                                                str10 = "Hls";
                                            } else {
                                                str10 = "Mp4";
                                            }
                                            String str15 = str10;
                                            strW2 = tw1VarJ.w("title", "");
                                            if (c24.J(strW2)) {
                                                strW2 = tw1VarJ.w("name", "");
                                            }
                                            xv1.e(strW2, "ifBlank(...)");
                                            String strM0 = c24.m0(200, strW2);
                                            if (strW != null) {
                                                sb = new StringBuilder();
                                                length = strW.length();
                                                for (i2 = 0; i2 < length; i2++) {
                                                    cCharAt = strW.charAt(i2);
                                                    if (Character.isDigit(cCharAt)) {
                                                        sb.append(cCharAt);
                                                    }
                                                }
                                                string2 = sb.toString();
                                                xv1.e(string2, "toString(...)");
                                                if (c24.J(string2)) {
                                                    string2 = null;
                                                }
                                                str11 = string2;
                                            } else {
                                                str11 = null;
                                            }
                                            t73Var = new t73(str9, strM0, new StreamSource(strP, string, str11, str15, map, list, 0, 64, null), tw1VarJ.u(0L, "size"));
                                        }
                                        if (t73Var != null) {
                                            arrayList.add(t73Var);
                                        }
                                        rw1VarS = rw1VarS;
                                        z = false;
                                    } else {
                                        cq1Var = null;
                                    }
                                    t73Var = cq1Var;
                                }
                                if (t73Var != null) {
                                    arrayList.add(t73Var);
                                }
                                rw1VarS = rw1VarS;
                                z = false;
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            objA2 = o56.a(th2);
        }
        return j21Var;
        if (((Boolean) obj2).booleanValue()) {
            h.set(System.currentTimeMillis());
            strN = cd2.n(g.incrementAndGet(), "c");
            ce0 ce0Var = new ce0();
            concurrentHashMap.put(strN, ce0Var);
            y73Var.getClass();
            String strC = tw1.C(strN);
            z73Var2.getClass();
            f74 f74Var = c83.a;
            String strC2 = tw1.C(c83.e(z73Var2.a.a) + "/" + z73Var2.b.a);
            String strC3 = tw1.C(str4);
            String strC4 = tw1.C(str5);
            String strC5 = tw1.C(str3);
            Object obj4 = num3;
            if (num3 == null) {
                obj4 = "null";
            }
            if (obj == null) {
                obj = "null";
            }
            StringBuilder sbT = t00.t("__cbRun(", strC, ",", strC2, ",");
            sc0.u(sbT, strC3, ",", strC4, ",");
            sbT.append(strC5);
            sbT.append(",");
            sbT.append(obj4);
            sbT.append(",");
            sbT.append(obj);
            sbT.append(",'{}',40000)");
            String string3 = sbT.toString();
            yr0 yr0Var = jw0.a;
            vj1 vj1Var = r72.a;
            qj0Var = null;
            xb xbVar = new xb(string3, qj0Var, 9);
            w73Var.R = y73Var;
            w73Var.S = z73Var2;
            w73Var.T = strN;
            w73Var.U = ce0Var;
            w73Var.V = null;
            w73Var.W = null;
            w73Var.X = null;
            w73Var.Z = 2;
            if (l46.g(vj1Var, xbVar, w73Var) == tk0Var) {
                return tk0Var;
            }
            be0Var = ce0Var;
            y73Var2 = y73Var;
            v73 v73Var2 = new v73(be0Var, qj0Var, 1);
            w73Var.R = y73Var2;
            w73Var.S = z73Var2;
            w73Var.T = strN;
            w73Var.U = qj0Var;
            w73Var.Z = 3;
            objF = d96.f(45000L, v73Var2, w73Var);
            if (objF == tk0Var) {
                return tk0Var;
            }
            str6 = strN;
            obj2 = objF;
            y73Var3 = y73Var2;
            z73Var3 = z73Var2;
            str7 = (String) obj2;
            concurrentHashMap.remove(str6);
            y73Var3.getClass();
            Handler handler2 = c;
            handler2.removeCallbacksAndMessages(null);
            handler2.postDelayed(new z8(8), 181000L);
            if (str7 != null) {
                objA2 = new tw1(str7);
                if (objA2 instanceof dm3) {
                    objA2 = null;
                }
                tw1Var = (tw1) objA2;
                if (tw1Var != null) {
                    if (tw1Var.a.containsKey("error")) {
                        b83 b83Var3 = z73Var3.b;
                        String strW8 = tw1Var.w("error", "");
                        xv1.e(strW8, "optString(...)");
                        c24.m0(120, strW8);
                    } else {
                        rw1VarS = tw1Var.s("streams");
                        if (rw1VarS != null) {
                            z = false;
                            mv1 mv1VarH3 = q46.h(0, Math.min(rw1VarS.R.size(), 40));
                            arrayList = new ArrayList();
                            it = mv1VarH3.iterator();
                            while (true) {
                                lv1Var = (lv1) it;
                                if (lv1Var.T) {
                                    b83 b83Var4 = z73Var3.b;
                                    arrayList.size();
                                    return arrayList;
                                }
                                tw1VarJ = rw1VarS.j(lv1Var.nextInt());
                                if (tw1VarJ == null) {
                                    t73Var = null;
                                } else {
                                    String strW9 = tw1VarJ.w("url", "");
                                    xv1.e(strW9, "optString(...)");
                                    string = c24.p0(strW9).toString();
                                    if (k24.u(string, "https://", z)) {
                                        bq1 bq1Var2 = new bq1();
                                        cq1Var = null;
                                        bq1Var2.f(null, string);
                                        cq1VarC = bq1Var2.c();
                                        if (cq1VarC != null) {
                                            str8 = "";
                                        } else {
                                            str8 = "";
                                        }
                                        if (e(str8)) {
                                            tw1VarT = tw1VarJ.t("headers");
                                            if (tw1VarT != null) {
                                                Iterator itN2 = tw1VarT.n();
                                                xv1.e(itN2, "keys(...)");
                                                vr3 vr3VarB2 = as3.b(itN2);
                                                linkedHashMap = new LinkedHashMap();
                                                while (r12.hasNext()) {
                                                    linkedHashMap.put(obj3, tw1VarT.w((String) obj3, ""));
                                                }
                                            } else {
                                                linkedHashMap = k21.R;
                                            }
                                            Map map2 = linkedHashMap;
                                            rw1VarS2 = tw1VarJ.s("subtitles");
                                            if (rw1VarS2 != null) {
                                                mv1 mv1VarH4 = q46.h(z ? 1 : 0, rw1VarS2.R.size());
                                                arrayList2 = new ArrayList();
                                                it2 = mv1VarH4.iterator();
                                                while (true) {
                                                    lv1Var2 = (lv1) it2;
                                                    if (!lv1Var2.T) {
                                                        break;
                                                        break;
                                                    }
                                                    tw1VarJ2 = rw1VarS2.j(lv1Var2.nextInt());
                                                    if (tw1VarJ2 != null) {
                                                        strW3 = tw1VarJ2.w("url", "");
                                                        xv1.c(strW3);
                                                        rw1Var = rw1VarS;
                                                        if (!k24.u(strW3, "http", z)) {
                                                            strW3 = null;
                                                        }
                                                        if (strW3 != null) {
                                                            String strW10 = tw1VarJ2.w(TMDb3.Params.Key.LANGUAGE, "");
                                                            xv1.e(strW10, "optString(...)");
                                                            strW4 = tw1VarJ2.w("name", "");
                                                            if (c24.J(strW4)) {
                                                                strW4 = null;
                                                            }
                                                            subtitle = new Subtitle(strW3, strW10, strW4);
                                                        }
                                                        if (subtitle != null) {
                                                            arrayList2.add(subtitle);
                                                        }
                                                        rw1VarS = rw1Var;
                                                        z = false;
                                                    } else {
                                                        rw1Var = rw1VarS;
                                                    }
                                                    subtitle = null;
                                                    if (subtitle != null) {
                                                        arrayList2.add(subtitle);
                                                    }
                                                    rw1VarS = rw1Var;
                                                    z = false;
                                                }
                                                list = arrayList2;
                                            } else {
                                                list = j21Var;
                                            }
                                            rw1VarS = rw1VarS;
                                            str9 = z73Var3.b.b;
                                            if (c24.J(str9)) {
                                                str9 = z73Var3.b.a;
                                            }
                                            strW = tw1VarJ.w("quality", "");
                                            if (c24.J(strW)) {
                                                strW = null;
                                            }
                                            if (strW != null) {
                                                strConcat = "";
                                            } else {
                                                strConcat = "";
                                            }
                                            String strP2 = cd2.p("[Plugin] ", str9, strConcat);
                                            if (c24.w(string, ".m3u8", true)) {
                                                str10 = "Hls";
                                            } else {
                                                str10 = "Hls";
                                            }
                                            String str16 = str10;
                                            strW2 = tw1VarJ.w("title", "");
                                            if (c24.J(strW2)) {
                                                strW2 = tw1VarJ.w("name", "");
                                            }
                                            xv1.e(strW2, "ifBlank(...)");
                                            String strM1 = c24.m0(200, strW2);
                                            if (strW != null) {
                                                sb = new StringBuilder();
                                                length = strW.length();
                                                while (i2 < length) {
                                                    cCharAt = strW.charAt(i2);
                                                    if (Character.isDigit(cCharAt)) {
                                                        sb.append(cCharAt);
                                                    }
                                                }
                                                string2 = sb.toString();
                                                xv1.e(string2, "toString(...)");
                                                if (c24.J(string2)) {
                                                    string2 = null;
                                                }
                                                str11 = string2;
                                            } else {
                                                str11 = null;
                                            }
                                            t73Var = new t73(str9, strM1, new StreamSource(strP2, string, str11, str16, map2, list, 0, 64, null), tw1VarJ.u(0L, "size"));
                                        } else {
                                            t73Var = cq1Var;
                                        }
                                    } else {
                                        bq1 bq1Var3 = new bq1();
                                        cq1Var = null;
                                        bq1Var3.f(null, string);
                                        cq1VarC = bq1Var3.c();
                                        if (cq1VarC != null) {
                                            str8 = "";
                                        } else {
                                            str8 = "";
                                        }
                                        if (e(str8)) {
                                            t73Var = cq1Var;
                                        } else {
                                            tw1VarT = tw1VarJ.t("headers");
                                            if (tw1VarT != null) {
                                                Iterator itN3 = tw1VarT.n();
                                                xv1.e(itN3, "keys(...)");
                                                vr3 vr3VarB3 = as3.b(itN3);
                                                linkedHashMap = new LinkedHashMap();
                                                while (r12.hasNext()) {
                                                    linkedHashMap.put(obj3, tw1VarT.w((String) obj3, ""));
                                                }
                                            } else {
                                                linkedHashMap = k21.R;
                                            }
                                            Map map3 = linkedHashMap;
                                            rw1VarS2 = tw1VarJ.s("subtitles");
                                            if (rw1VarS2 != null) {
                                                mv1 mv1VarH5 = q46.h(z ? 1 : 0, rw1VarS2.R.size());
                                                arrayList2 = new ArrayList();
                                                it2 = mv1VarH5.iterator();
                                                while (true) {
                                                    lv1Var2 = (lv1) it2;
                                                    if (!lv1Var2.T) {
                                                        break;
                                                        break;
                                                    }
                                                    tw1VarJ2 = rw1VarS2.j(lv1Var2.nextInt());
                                                    if (tw1VarJ2 != null) {
                                                        strW3 = tw1VarJ2.w("url", "");
                                                        xv1.c(strW3);
                                                        rw1Var = rw1VarS;
                                                        if (!k24.u(strW3, "http", z)) {
                                                            strW3 = null;
                                                        }
                                                        if (strW3 != null) {
                                                            String strW11 = tw1VarJ2.w(TMDb3.Params.Key.LANGUAGE, "");
                                                            xv1.e(strW11, "optString(...)");
                                                            strW4 = tw1VarJ2.w("name", "");
                                                            if (c24.J(strW4)) {
                                                                strW4 = null;
                                                            }
                                                            subtitle = new Subtitle(strW3, strW11, strW4);
                                                        }
                                                        if (subtitle != null) {
                                                            arrayList2.add(subtitle);
                                                        }
                                                        rw1VarS = rw1Var;
                                                        z = false;
                                                    } else {
                                                        rw1Var = rw1VarS;
                                                    }
                                                    subtitle = null;
                                                    if (subtitle != null) {
                                                        arrayList2.add(subtitle);
                                                    }
                                                    rw1VarS = rw1Var;
                                                    z = false;
                                                }
                                                list = arrayList2;
                                            } else {
                                                list = j21Var;
                                            }
                                            rw1VarS = rw1VarS;
                                            str9 = z73Var3.b.b;
                                            if (c24.J(str9)) {
                                                str9 = z73Var3.b.a;
                                            }
                                            strW = tw1VarJ.w("quality", "");
                                            if (c24.J(strW)) {
                                                strW = null;
                                            }
                                            if (strW != null) {
                                                strConcat = "";
                                            } else {
                                                strConcat = "";
                                            }
                                            String strP3 = cd2.p("[Plugin] ", str9, strConcat);
                                            if (c24.w(string, ".m3u8", true)) {
                                                str10 = "Hls";
                                            } else {
                                                str10 = "Hls";
                                            }
                                            String str17 = str10;
                                            strW2 = tw1VarJ.w("title", "");
                                            if (c24.J(strW2)) {
                                                strW2 = tw1VarJ.w("name", "");
                                            }
                                            xv1.e(strW2, "ifBlank(...)");
                                            String strM2 = c24.m0(200, strW2);
                                            if (strW != null) {
                                                sb = new StringBuilder();
                                                length = strW.length();
                                                while (i2 < length) {
                                                    cCharAt = strW.charAt(i2);
                                                    if (Character.isDigit(cCharAt)) {
                                                        sb.append(cCharAt);
                                                    }
                                                }
                                                string2 = sb.toString();
                                                xv1.e(string2, "toString(...)");
                                                if (c24.J(string2)) {
                                                    string2 = null;
                                                }
                                                str11 = string2;
                                            } else {
                                                str11 = null;
                                            }
                                            t73Var = new t73(str9, strM2, new StreamSource(strP3, string, str11, str17, map3, list, 0, 64, null), tw1VarJ.u(0L, "size"));
                                        }
                                    }
                                    if (t73Var != null) {
                                        arrayList.add(t73Var);
                                    }
                                    rw1VarS = rw1VarS;
                                    z = false;
                                }
                                if (t73Var != null) {
                                    arrayList.add(t73Var);
                                }
                                rw1VarS = rw1VarS;
                                z = false;
                            }
                        }
                    }
                }
            }
            return j21Var;
        }
        return j21Var;
    }

    public static void c() {
        WebView webView = d;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("CBNative");
                webView.destroy();
            } catch (Throwable th) {
                o56.a(th);
            }
        }
        d = null;
        e = null;
        Collection collectionValues = f.values();
        xv1.e(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((ce0) ((be0) it.next())).c0("{\"error\":\"stopped\"}");
        }
        f.clear();
    }

    public static boolean e(String str) {
        Object objA;
        Object objA2;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        String strQ0 = c24.q0(lowerCase, '[', ']');
        if (strQ0.length() == 0 || strQ0.equals("localhost") || k24.m(strQ0, ".local", false) || k24.m(strQ0, ".localhost", false) || k24.m(strQ0, ".internal", false) || k24.m(strQ0, ".invalid", false)) {
            return true;
        }
        Pattern patternCompile = Pattern.compile("^[0-9.]+$");
        xv1.e(patternCompile, "compile(...)");
        if (patternCompile.matcher(strQ0).matches()) {
            try {
                InetAddress byName = InetAddress.getByName(strQ0);
                xv1.e(byName, "getByName(...)");
                objA = Boolean.valueOf(f(byName));
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            Object obj = Boolean.TRUE;
            if (objA instanceof dm3) {
                objA = obj;
            }
            if (((Boolean) objA).booleanValue()) {
                return true;
            }
        }
        if (c24.x(strQ0, ':')) {
            try {
                InetAddress byName2 = InetAddress.getByName(strQ0);
                xv1.e(byName2, "getByName(...)");
                objA2 = Boolean.valueOf(f(byName2));
            } catch (Throwable th2) {
                objA2 = o56.a(th2);
            }
            Object obj2 = Boolean.TRUE;
            if (objA2 instanceof dm3) {
                objA2 = obj2;
            }
            if (((Boolean) objA2).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(InetAddress inetAddress) {
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isSiteLocalAddress() && !inetAddress.isMulticastAddress() && (!(inetAddress instanceof Inet6Address) || (((Inet6Address) inetAddress).getAddress()[0] & 254) != 252)) {
            if (inetAddress instanceof Inet4Address) {
                Inet4Address inet4Address = (Inet4Address) inetAddress;
                if ((inet4Address.getAddress()[0] & 255) != 100 || (inet4Address.getAddress()[1] & 192) != 64) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b3, code lost:
    
        if (defpackage.l46.g(r13, r2, r0) == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(android.content.Context r12, defpackage.sj0 r13) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.u73
            if (r0 == 0) goto L13
            r0 = r13
            u73 r0 = (defpackage.u73) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            u73 r0 = new u73
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.U
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.W
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L4d
            if (r2 == r7) goto L49
            if (r2 == r6) goto L41
            if (r2 == r5) goto L3d
            if (r2 != r4) goto L35
            int r12 = r0.T
            defpackage.o56.d(r13)
            goto Lb6
        L35:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3d:
            defpackage.o56.d(r13)
            goto L91
        L41:
            ce0 r12 = r0.S
            y73 r2 = r0.R
            defpackage.o56.d(r13)
            goto L7d
        L49:
            defpackage.o56.d(r13)
            return r13
        L4d:
            defpackage.o56.d(r13)
            ce0 r13 = defpackage.y73.e
            if (r13 == 0) goto L5e
            r0.W = r7
            java.lang.Object r12 = r13.t(r0)
            if (r12 != r1) goto L5d
            goto Lb5
        L5d:
            return r12
        L5e:
            ce0 r13 = new ce0
            r13.<init>()
            defpackage.y73.e = r13
            yr0 r2 = defpackage.jw0.a
            vj1 r2 = defpackage.r72.a
            pp r9 = new pp
            r9.<init>(r12, r13, r8, r4)
            r0.R = r11
            r0.S = r13
            r0.W = r6
            java.lang.Object r12 = defpackage.l46.g(r2, r9, r0)
            if (r12 != r1) goto L7b
            goto Lb5
        L7b:
            r2 = r11
            r12 = r13
        L7d:
            v73 r13 = new v73
            r13.<init>(r12, r8, r3)
            r0.R = r2
            r0.S = r8
            r0.W = r5
            r9 = 15000(0x3a98, double:7.411E-320)
            java.lang.Object r13 = defpackage.d96.f(r9, r13, r0)
            if (r13 != r1) goto L91
            goto Lb5
        L91:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            if (r13 == 0) goto L9a
            boolean r12 = r13.booleanValue()
            goto L9b
        L9a:
            r12 = r3
        L9b:
            if (r12 != 0) goto Lb6
            defpackage.y73.e = r8
            yr0 r13 = defpackage.jw0.a
            vj1 r13 = defpackage.r72.a
            ki r2 = new ki
            r5 = 6
            r2.<init>(r6, r5, r8)
            r0.R = r8
            r0.T = r12
            r0.W = r4
            java.lang.Object r13 = defpackage.l46.g(r13, r2, r0)
            if (r13 != r1) goto Lb6
        Lb5:
            return r1
        Lb6:
            if (r12 == 0) goto Lb9
            r3 = r7
        Lb9:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r3)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y73.d(android.content.Context, sj0):java.lang.Object");
    }
}

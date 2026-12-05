package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.SystemClock;
import androidx.media3.decoder.ffmpeg.FfmpegLibrary;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.providers.Provider;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.scraper.Subtitle;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z81 {
    public static final z81 a = new z81();
    public static final Set b = cu3.i("VidCore", "VidUp");
    public static volatile g81 c;
    public static final mi3 d;
    public static final mi3 e;
    public static final mi3 f;
    public static final mi3 g;
    public static final mi3 h;
    public static final mi3 i;
    public static final Set j;
    public static final ConcurrentHashMap k;
    public static final ConcurrentHashMap l;
    public static final nj0 m;
    public static final Set n;
    public static final Set o;
    public static final Set p;
    public static final List q;
    public static volatile long r;

    static {
        ni3 ni3Var = ni3.IGNORE_CASE;
        d = new mi3("\\b(10[ -]?bit|HDR10\\+?|HDR|DV|DoVi|Dolby ?Vision|Main ?10)\\b", ni3Var);
        e = new mi3("\\b(x264|h\\.?264|AVC)\\b", ni3Var);
        f = new mi3("\\bVC-?1\\b", ni3Var);
        g = new mi3("\\bremux\\b", ni3Var);
        h = new mi3("\\b(DV|DoVi|Dolby ?Vision)\\b", ni3Var);
        i = new mi3("english[^\\]\\n+|,]*?\\b(truehd|atmos|dts)", ni3Var);
        j = cu3.i("VidNest", "XPass");
        k = new ConcurrentHashMap();
        l = new ConcurrentHashMap();
        m = e86.a(y76.c(new l44(), jw0.b));
        n = cu3.i("Cinejoy", "MeowTV", "CineX");
        z02 z02Var = z02.a;
        o = cu3.i("Cno", "Nexa", z02.b(TranslateLanguage.ENGLISH));
        p = cu3.i("Cinejoy", "Videasy", "VidFast");
        q = v66.p(cu3.i("VidUp", "Videasy"));
    }

    public static List A(List list, int i2, boolean z, Set set) {
        Integer num;
        xv1.f(list, "hits");
        xv1.f(set, "slow");
        boolean z2 = true;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                h81 h81Var = (h81) it.next();
                if (h81Var.e != null) {
                    f81 f81Var = h81Var.e;
                    xv1.c(f81Var);
                    if (!f81Var.f) {
                        z2 = false;
                        break;
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            h81 h81Var2 = (h81) obj;
            if (h81Var2.e != null) {
                f81 f81Var2 = h81Var2.e;
                xv1.c(f81Var2);
                if (!f81Var2.f) {
                    arrayList.add(obj);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Integer numValueOf = Integer.valueOf(g((h81) it2.next()));
            while (it2.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(g((h81) it2.next()));
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        return ic0.o0(new dx(new p81(new dx(new u81(new p81(new t81(new bh(new dx(new dx(new v81(new be2(20), i2, num != null ? num.intValue() : 0, z2), 3), 4), set, 2), z2, 0), i2, 2), z, i2), 5), i2, 1), 6), list);
    }

    public static final boolean B(boolean z, h81 h81Var) {
        f81 f81Var;
        return z && (f81Var = h81Var.e) != null && f81Var.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10, types: [j21] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public static qw2 D(PlayerActivity playerActivity, MovieInfo movieInfo) {
        String string;
        Object objA;
        Map linkedHashMap;
        ?? arrayList;
        Iterator itN;
        xv1.f(movieInfo, "info");
        String strE = e(movieInfo);
        if (strE != null && (string = playerActivity.getApplicationContext().getSharedPreferences("fastload_cache", 0).getString(strE, null)) != null) {
            try {
                tw1 tw1Var = new tw1(string);
                if (System.currentTimeMillis() - tw1Var.u(0L, "t") <= 259200000) {
                    tw1 tw1VarT = tw1Var.t("headers");
                    if (tw1VarT == null || (itN = tw1VarT.n()) == null) {
                        linkedHashMap = null;
                    } else {
                        vr3 vr3VarB = as3.b(itN);
                        linkedHashMap = new LinkedHashMap();
                        for (Object obj : (nh0) vr3VarB) {
                            linkedHashMap.put(obj, tw1VarT.w((String) obj, ""));
                        }
                    }
                    if (linkedHashMap == null) {
                        linkedHashMap = k21.R;
                    }
                    Map map = linkedHashMap;
                    rw1 rw1VarS = tw1Var.s("subs");
                    if (rw1VarS != null) {
                        mv1 mv1VarH = q46.h(0, rw1VarS.R.size());
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = mv1VarH.iterator();
                        while (((lv1) it).T) {
                            tw1 tw1VarJ = rw1VarS.j(((lv1) it).nextInt());
                            if (tw1VarJ != null) {
                                arrayList2.add(tw1VarJ);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            tw1 tw1Var2 = (tw1) obj2;
                            String strW = tw1Var2.w("url", "");
                            xv1.e(strW, "optString(...)");
                            String strW2 = tw1Var2.w("lang", "");
                            xv1.e(strW2, "optString(...)");
                            String strW3 = tw1Var2.w("label", "");
                            if (c24.J(strW3)) {
                                strW3 = null;
                            }
                            arrayList3.add(new Subtitle(strW, strW2, strW3));
                        }
                        arrayList = new ArrayList();
                        int size2 = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj3 = arrayList3.get(i3);
                            i3++;
                            if (k24.u(((Subtitle) obj3).getUrl(), "http", false)) {
                                arrayList.add(obj3);
                            }
                        }
                    } else {
                        arrayList = 0;
                    }
                    if (arrayList == 0) {
                        arrayList = j21.R;
                    }
                    ?? r13 = arrayList;
                    String strK = tw1Var.k("provider");
                    String strK2 = tw1Var.k("url");
                    int iR = tw1Var.r(0, "h");
                    Integer numValueOf = Integer.valueOf(iR);
                    if (iR <= 0) {
                        numValueOf = null;
                    }
                    objA = new qw2(new StreamSource(strK, strK2, numValueOf != null ? numValueOf.toString() : null, "Hls", map, r13, 0, 64, null), Integer.valueOf(tw1Var.r(0, "h")));
                    return (qw2) (objA instanceof dm3 ? null : objA);
                }
            } catch (Throwable th) {
                objA = o56.a(th);
            }
        }
        return null;
    }

    public static String E(String str, String str2) {
        Object objA;
        try {
            objA = new URI(str).resolve(str2).toString();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = str2;
        if (!(objA instanceof dm3)) {
            obj = objA;
        }
        return (String) obj;
    }

    public static int F(int i2) {
        if (i2 >= 2000) {
            return 2160;
        }
        if (i2 >= 1400) {
            return 1440;
        }
        if (i2 >= 1000) {
            return 1080;
        }
        if (i2 >= 700) {
            return 720;
        }
        if (i2 >= 460) {
            return 480;
        }
        return i2;
    }

    public static int G(double d2) {
        if (d2 >= 18.0d) {
            return 2160;
        }
        if (d2 >= 9.0d) {
            return 1440;
        }
        if (d2 >= 5.0d) {
            return 1080;
        }
        if (d2 >= 2.5d) {
            return 720;
        }
        return d2 >= 1.2d ? 480 : 360;
    }

    public static boolean I(String str) {
        Object objA;
        xv1.f(str, "mime");
        ConcurrentHashMap concurrentHashMap = l;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            if (str.equals("audio/raw")) {
                obj = Boolean.TRUE;
            } else {
                boolean z = false;
                try {
                    List listE = jb2.e(str, false, false);
                    xv1.e(listE, "getDecoderInfos(...)");
                    boolean z2 = true;
                    if (listE.isEmpty()) {
                        if (FfmpegLibrary.d() && FfmpegLibrary.e(str)) {
                            z = true;
                        }
                        z2 = z;
                    }
                    objA = Boolean.valueOf(z2);
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                Boolean bool = Boolean.TRUE;
                if (objA instanceof dm3) {
                    objA = bool;
                }
                obj = (Boolean) objA;
            }
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str, obj);
            if (objPutIfAbsent != null) {
                obj = objPutIfAbsent;
            }
        }
        return ((Boolean) obj).booleanValue();
    }

    public static boolean J(String str, long j2, HashSet hashSet, ArrayList arrayList) {
        xv1.f(str, "provider");
        xv1.f(hashSet, "answered");
        if (!o.contains(str)) {
            return false;
        }
        if (j2 < 1300) {
            return true;
        }
        if (j2 >= 3500) {
            return false;
        }
        Set<String> set = p;
        if (set != null && set.isEmpty()) {
            return false;
        }
        for (String str2 : set) {
            if (arrayList.contains(str2) && !hashSet.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public static void K() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - r < 60000) {
            return;
        }
        r = jElapsedRealtime;
        List listV = jc0.v(c24.j0(ez3.a("encdec_api"), '/'), ez3.a("wecollege"), ez3.a("vidfast"), ez3.a("vidup"));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV) {
            if (!c24.J((String) obj)) {
                arrayList.add(obj);
            }
        }
        Thread thread = new Thread(new dp0(arrayList, 16));
        thread.setDaemon(true);
        thread.setName("fastload-warm");
        thread.start();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:110:0x0211  */
    /* JADX WARN: Code duplicated, block: B:111:0x0216  */
    /* JADX WARN: Code duplicated, block: B:115:0x0223  */
    /* JADX WARN: Code duplicated, block: B:117:0x0226  */
    /* JADX WARN: Code duplicated, block: B:120:0x022d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0234  */
    /* JADX WARN: Code duplicated, block: B:128:0x0260 A[LOOP:2: B:121:0x0232->B:128:0x0260, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x0265  */
    /* JADX WARN: Code duplicated, block: B:132:0x026a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x026c  */
    /* JADX WARN: Code duplicated, block: B:134:0x026f  */
    /* JADX WARN: Code duplicated, block: B:137:0x027b  */
    /* JADX WARN: Code duplicated, block: B:138:0x027d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0292  */
    /* JADX WARN: Code duplicated, block: B:144:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:148:0x02be  */
    /* JADX WARN: Code duplicated, block: B:150:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:154:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:157:0x02f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:159:0x0305  */
    /* JADX WARN: Code duplicated, block: B:161:0x0309  */
    /* JADX WARN: Code duplicated, block: B:162:0x0319  */
    /* JADX WARN: Code duplicated, block: B:165:0x033f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0345  */
    /* JADX WARN: Code duplicated, block: B:168:0x0349  */
    /* JADX WARN: Code duplicated, block: B:169:0x034c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0358  */
    /* JADX WARN: Code duplicated, block: B:179:0x036a  */
    /* JADX WARN: Code duplicated, block: B:181:0x0372  */
    /* JADX WARN: Code duplicated, block: B:183:0x0379  */
    /* JADX WARN: Code duplicated, block: B:186:0x0393  */
    /* JADX WARN: Code duplicated, block: B:189:0x039c  */
    /* JADX WARN: Code duplicated, block: B:191:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:192:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:194:0x03af  */
    /* JADX WARN: Code duplicated, block: B:201:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:202:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:204:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:206:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:209:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:211:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:212:0x040e  */
    /* JADX WARN: Code duplicated, block: B:214:0x0412  */
    /* JADX WARN: Code duplicated, block: B:215:0x0414  */
    /* JADX WARN: Code duplicated, block: B:217:0x0417  */
    /* JADX WARN: Code duplicated, block: B:222:0x044b  */
    /* JADX WARN: Code duplicated, block: B:224:0x0458  */
    /* JADX WARN: Code duplicated, block: B:227:0x0477  */
    /* JADX WARN: Code duplicated, block: B:230:0x0485  */
    /* JADX WARN: Code duplicated, block: B:232:0x048c  */
    /* JADX WARN: Code duplicated, block: B:235:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:240:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:244:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:247:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:249:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:250:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:253:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:254:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:256:0x04f8 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:286:0x041c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x015f  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r10v8, types: [z02] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6, types: [df1] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [int] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r43v0, types: [df1] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:227:0x0477 -> B:228:0x047d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(org.clipbox.player.scraper.MovieInfo r39, java.util.Set r40, defpackage.g81 r41, int r42, defpackage.df1 r43, defpackage.sj0 r44) {
        /*
            Method dump skipped, instruction units count: 1276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z81.a(org.clipbox.player.scraper.MovieInfo, java.util.Set, g81, int, df1, sj0):java.lang.Object");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18791. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final defpackage.f81 b(org.clipbox.player.scraper.StreamSource r45, int r46, long r47) {
        /*
            Method dump skipped, instruction units count: 1879
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z81.b(org.clipbox.player.scraper.StreamSource, int, long):f81");
    }

    public static final int c(int i2, boolean z, h81 h81Var) {
        if (B(z, h81Var)) {
            return h81Var.b;
        }
        if (!h81Var.f || h81Var.e != null || i2 <= 0) {
            return g(h81Var);
        }
        int i3 = h81Var.b;
        Integer numValueOf = Integer.valueOf(i3);
        if (i3 <= 0) {
            numValueOf = null;
        }
        return Math.min(numValueOf != null ? numValueOf.intValue() : i2, i2);
    }

    public static xt3 d(Context context, String str) {
        xt3 xt3Var = new xt3();
        xt3Var.add(TranslateLanguage.ENGLISH);
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        String language = locale != null ? locale.getLanguage() : null;
        if (language != null && !c24.J(language)) {
            String lowerCase = language.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            xt3Var.add(lowerCase);
        }
        if (str != null) {
            if (str.length() != 2) {
                str = null;
            }
            if (str != null) {
                String lowerCase2 = str.toLowerCase(Locale.ROOT);
                xv1.e(lowerCase2, "toLowerCase(...)");
                xt3Var.add(lowerCase2);
            }
        }
        return cu3.a(xt3Var);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:16:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public static String e(MovieInfo movieInfo) {
        xv1.f(movieInfo, "info");
        String tmdbId = movieInfo.getTmdbId();
        if (tmdbId == null) {
            tmdbId = movieInfo.getImdbId();
            if (tmdbId != null || c24.J(tmdbId)) {
                tmdbId = null;
            }
            if (tmdbId == null) {
                return null;
            }
        } else {
            if (c24.J(tmdbId)) {
                tmdbId = null;
            }
            if (tmdbId == null) {
                tmdbId = movieInfo.getImdbId();
                if (tmdbId != null) {
                    tmdbId = null;
                } else {
                    tmdbId = null;
                }
                if (tmdbId == null) {
                    return null;
                }
            }
        }
        if (!xv1.a(movieInfo.getType(), "tv") || movieInfo.getSeason() == null || movieInfo.getEpisode() == null) {
            return sc0.f(movieInfo.getType(), "|", tmdbId);
        }
        return "tv|" + tmdbId + "|" + movieInfo.getSeason() + "|" + movieInfo.getEpisode();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c  */
    public static int f(String str, MovieInfo movieInfo) {
        int i2;
        xv1.f(str, "provider");
        xv1.f(movieInfo, "info");
        switch (k24.u(str, "[", false) ? c24.f0(str, "] ", str) : str) {
            case "KissKH":
                i2 = 720;
                break;
            case "MeowTV":
                i2 = 1080;
                break;
            case "Citadel":
                i2 = 720;
                break;
            case "VixSrc":
            case "FsOnline":
            case "LookMovie":
            case "XPass":
                i2 = 1080;
                break;
            case "VidRockNet":
            case "Archive":
                i2 = 720;
                break;
            case "VidSrcBuzz":
            case "VidLink":
                i2 = 1080;
                break;
            default:
                i2 = 2160;
                break;
        }
        tx3 tx3Var = (tx3) ux3.a.get(ux3.c(str, movieInfo));
        Integer numValueOf = null;
        if (tx3Var != null) {
            if (SystemClock.elapsedRealtime() - tx3Var.b >= 240000) {
                tx3Var = null;
            }
            if (tx3Var != null) {
                numValueOf = Integer.valueOf(tx3Var.a);
            }
        }
        return Math.min(i2, numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE);
    }

    public static int g(h81 h81Var) {
        xv1.f(h81Var, "hit");
        f81 f81Var = h81Var.e;
        if (f81Var == null) {
            return h81Var.b;
        }
        if (f81Var.e <= 0) {
            return h81Var.b;
        }
        int i2 = h81Var.b;
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        return Math.min(numValueOf != null ? numValueOf.intValue() : f81Var.e, f81Var.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [dm3] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static g81 h(Context context) {
        ?? A;
        Object objA;
        boolean z;
        boolean z2;
        xv1.f(context, "context");
        g81 g81Var = c;
        if (g81Var != null) {
            return g81Var;
        }
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        boolean z3 = activityManager == null || activityManager.isLowRamDevice() || activityManager.getMemoryClass() < 256;
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            xv1.e(codecInfos, "getCodecInfos(...)");
            A = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                if (!mediaCodecInfo.isEncoder()) {
                    A.add(mediaCodecInfo);
                }
            }
        } catch (Throwable th) {
            A = o56.a(th);
        }
        j21 j21Var = j21.R;
        boolean z4 = A instanceof dm3;
        ?? r4 = A;
        if (z4) {
            r4 = j21Var;
        }
        List list = (List) r4;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String[] supportedTypes = ((MediaCodecInfo) it.next()).getSupportedTypes();
            xv1.e(supportedTypes, "getSupportedTypes(...)");
            oc0.F(yg.C(supportedTypes), arrayList);
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            xv1.c(str);
            Locale locale = Locale.US;
            arrayList2.add(sc0.j(locale, "US", str, locale, "toLowerCase(...)"));
        }
        Set setB0 = ic0.B0(arrayList2);
        if (list.isEmpty()) {
            z = false;
            break;
        }
        Iterator it2 = list.iterator();
        loop4: while (true) {
            if (!it2.hasNext()) {
                z = false;
                break;
            }
            MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) it2.next();
            String[] supportedTypes2 = mediaCodecInfo2.getSupportedTypes();
            xv1.e(supportedTypes2, "getSupportedTypes(...)");
            for (String str2 : supportedTypes2) {
                if (k24.n(str2, "video/avc") || k24.n(str2, "video/hevc")) {
                    try {
                        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo2.getCapabilitiesForType(str2).getVideoCapabilities();
                        objA = Boolean.valueOf(videoCapabilities != null && videoCapabilities.isSizeSupported(3840, 2160));
                    } catch (Throwable th2) {
                        objA = o56.a(th2);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (objA instanceof dm3) {
                        objA = obj2;
                    }
                    if (((Boolean) objA).booleanValue()) {
                        z = true;
                        break loop4;
                    }
                }
            }
        }
        double d2 = z3 ? 25.0d : 45.0d;
        boolean zContains = setB0.contains("video/dolby-vision");
        List listV = jc0.v("audio/true-hd", "audio/vnd.dts", "audio/vnd.dts.hd");
        if (listV.isEmpty()) {
            z2 = false;
        } else {
            Iterator it3 = listV.iterator();
            while (it3.hasNext()) {
                if (setB0.contains((String) it3.next())) {
                    z2 = true;
                }
            }
            z2 = false;
        }
        g81 g81Var2 = new g81(d2, z, zContains, z2);
        c = g81Var2;
        return g81Var2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    public static int i(byte[] bArr) {
        Object next;
        int i2;
        int i3;
        int i4 = 1;
        if (bArr.length >= 4 && (bArr[0] & 255) == 26 && (bArr[1] & 255) == 69) {
            int i5 = 2;
            if ((bArr[2] & 255) == 223 && (bArr[3] & 255) == 163) {
                int length = bArr.length - 4;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        i6 = -1;
                        break;
                    }
                    if ((bArr[i6] & 255) == 22 && (bArr[i6 + 1] & 255) == 84 && (bArr[i6 + 2] & 255) == 174 && (bArr[i6 + 3] & 255) == 107) {
                        break;
                    }
                    i6++;
                }
                if (i6 < 0) {
                    return 0;
                }
                int iMax = 0;
                int i7 = i6;
                while (true) {
                    Iterator it = q46.h(i7 + i4, Math.min(bArr.length, 200000 + i6)).iterator();
                    do {
                        lv1 lv1Var = (lv1) it;
                        if (!lv1Var.T) {
                            next = null;
                            break;
                        }
                        next = lv1Var.next();
                    } while ((bArr[((Number) next).intValue()] & 255) != 224);
                    Integer num = (Integer) next;
                    if (num == null) {
                        return iMax;
                    }
                    int iIntValue = num.intValue();
                    int i8 = iIntValue + 1;
                    qw2 qw2VarV = v(i8, bArr);
                    if (qw2VarV == null) {
                        i2 = iIntValue;
                    } else {
                        long jLongValue = ((Number) qw2VarV.R).longValue();
                        int iIntValue2 = ((Number) qw2VarV.S).intValue();
                        long j2 = 0;
                        if (jLongValue <= 0 || jLongValue > 256) {
                            i2 = iIntValue;
                        } else {
                            int i9 = i8 + iIntValue2;
                            int iMin = Math.min(((int) jLongValue) + i9, bArr.length);
                            long j3 = 0;
                            long j4 = 0;
                            while (i9 < iMin) {
                                byte b2 = bArr[i9];
                                long j5 = j2;
                                if ((b2 & 128) != 0) {
                                    i3 = i4;
                                } else if ((b2 & 64) != 0) {
                                    i3 = i5;
                                } else if ((b2 & 32) != 0) {
                                    i3 = 3;
                                } else {
                                    i3 = (b2 & 16) != 0 ? 4 : 0;
                                }
                                if (i3 != i4 && i3 != i5) {
                                    break;
                                }
                                int i10 = i3 == i4 ? b2 & 255 : ((b2 & 255) << 8) | (bArr[i9 + 1] & 255);
                                int i11 = i9 + i3;
                                qw2 qw2VarV2 = v(i11, bArr);
                                if (qw2VarV2 == null) {
                                    break;
                                }
                                long jLongValue2 = ((Number) qw2VarV2.R).longValue();
                                int iIntValue3 = ((Number) qw2VarV2.S).intValue();
                                if (jLongValue2 < j5 || jLongValue2 > 8) {
                                    break;
                                }
                                int i12 = (int) jLongValue2;
                                long j6 = j5;
                                int i13 = 0;
                                while (i13 < i12) {
                                    int i14 = i11;
                                    int i15 = i11 + iIntValue3 + i13;
                                    int i16 = iIntValue;
                                    if (i15 < bArr.length) {
                                        j6 = (j6 << 8) | ((long) (bArr[i15] & 255));
                                    }
                                    i13++;
                                    iIntValue = i16;
                                    i11 = i14;
                                }
                                int i17 = iIntValue;
                                if (i10 == 176) {
                                    j4 = j6;
                                } else if (i10 == 186) {
                                    j3 = j6;
                                }
                                i9 += i3 + iIntValue3 + i12;
                                j2 = j5;
                                iIntValue = i17;
                                i5 = 2;
                                i4 = 1;
                            }
                            i2 = iIntValue;
                            if (16 <= j4 && j4 < 10001 && 16 <= j3 && j3 < 10001) {
                                iMax = Math.max(iMax, Math.max((int) j3, (int) ((j4 * ((long) 9)) / ((long) 16))));
                            }
                        }
                    }
                    i7 = i2;
                    i5 = 2;
                    i4 = 1;
                }
            }
        }
        int iMax2 = 0;
        int i18 = 4;
        while (true) {
            int i19 = i18 + 4;
            if (i19 > bArr.length) {
                return iMax2;
            }
            if (bArr[i18] == 116 && bArr[i18 + 1] == 107 && bArr[i18 + 2] == 104 && bArr[i18 + 3] == 100) {
                int i20 = i18 + 8 + (bArr[i19] == 1 ? 32 : 20);
                int i21 = i20 + 52;
                if (i20 + 60 <= bArr.length) {
                    int iW = (int) (w(i21, bArr) >> 16);
                    int iW2 = (int) (w(i20 + 56, bArr) >> 16);
                    if (16 <= iW && iW < 10001 && 16 <= iW2 && iW2 < 10001) {
                        iMax2 = Math.max(iMax2, Math.max(iW2, (iW * 9) / 16));
                    }
                }
                i18 = i19;
            } else {
                i18++;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:126:0x0201  */
    /* JADX WARN: Code duplicated, block: B:129:0x020a  */
    /* JADX WARN: Code duplicated, block: B:130:0x020c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0214  */
    /* JADX WARN: Code duplicated, block: B:133:0x0216  */
    /* JADX WARN: Code duplicated, block: B:144:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x010c  */
    /* JADX WARN: Code duplicated, block: B:72:0x011a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0120  */
    /* JADX WARN: Code duplicated, block: B:76:0x0129  */
    /* JADX WARN: Code duplicated, block: B:88:0x0157  */
    /* JADX WARN: Code duplicated, block: B:90:0x0190  */
    /* JADX WARN: Code duplicated, block: B:93:0x0198  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v19 */
    public static ArrayList j(byte[] bArr) {
        int length;
        int i2;
        long j2;
        int iMin;
        Object obj;
        ?? r15;
        int i3;
        int i4;
        String str;
        ArrayList arrayList = new ArrayList();
        int i5 = 4;
        if (bArr.length >= 4) {
            ?? r2 = 0;
            if ((bArr[0] & 255) == 26 && (bArr[1] & 255) == 69 && (bArr[2] & 255) == 223 && (bArr[3] & 255) == 163) {
                int i6 = 0;
                while (i6 < bArr.length - i5) {
                    if ((bArr[i6] & 255) == 134) {
                        byte b2 = bArr[i6 + 1];
                        if ((b2 & 128) == 0 || i5 > (i4 = b2 & 127) || i4 >= 33) {
                            r15 = r2;
                            i3 = i5;
                        } else {
                            int i7 = i6 + 2;
                            i3 = i5;
                            char c2 = r2;
                            if (i7 + i4 <= bArr.length && (bArr[i7] & 255) == 65 && (bArr[i6 + 3] & 255) == 95) {
                                String str2 = new String(bArr, i7, i4, u80.d);
                                char[] cArr = new char[1];
                                cArr[c2] = c2;
                                String strS0 = c24.s0(str2, cArr);
                                if (k24.u(strS0, "A_AAC", c2)) {
                                    str = "audio/mp4a-latm";
                                } else if (strS0.equals("A_AC3")) {
                                    str = "audio/ac3";
                                } else if (strS0.equals("A_EAC3")) {
                                    str = "audio/eac3";
                                } else if (strS0.equals("A_DTS/LOSSLESS")) {
                                    str = "audio/vnd.dts.hd";
                                } else if (k24.u(strS0, "A_DTS", false)) {
                                    str = "audio/vnd.dts";
                                } else if (strS0.equals("A_TRUEHD")) {
                                    str = "audio/true-hd";
                                } else if (strS0.equals("A_OPUS")) {
                                    str = "audio/opus";
                                } else if (strS0.equals("A_VORBIS")) {
                                    str = "audio/vorbis";
                                } else {
                                    if (strS0.equals("A_FLAC")) {
                                        str = "audio/flac";
                                    } else if (strS0.equals("A_MPEG/L3") || strS0.equals("A_MPEG/L2")) {
                                        r15 = 0;
                                        str = "audio/mpeg";
                                    } else {
                                        r15 = 0;
                                        r15 = 0;
                                        str = k24.u(strS0, "A_PCM", false) ? "audio/raw" : null;
                                    }
                                    if (str != null) {
                                        arrayList.add(str);
                                    }
                                    i6 += i4 + 2;
                                }
                                r15 = 0;
                                if (str != null) {
                                    arrayList.add(str);
                                }
                                i6 += i4 + 2;
                            } else {
                                r15 = c2;
                            }
                        }
                        i6++;
                    } else {
                        r15 = r2;
                        i3 = i5;
                        i6++;
                    }
                    r2 = r15;
                    i5 = i3;
                }
            } else {
                length = bArr.length - 4;
                i2 = 4;
                while (true) {
                    if (i2 < length) {
                        i2 = -1;
                        break;
                    }
                    if ((bArr[i2] & 255) != 109 && (bArr[i2 + 1] & 255) == 111 && (bArr[i2 + 2] & 255) == 111 && (bArr[i2 + 3] & 255) == 118) {
                        break;
                    }
                    i2++;
                }
                if (i2 >= 4) {
                    int i8 = i2 - 4;
                    long j3 = (((long) (bArr[i8] & 255)) << 24) | (((long) (bArr[i2 - 3] & 255)) << 16) | (((long) (bArr[i2 - 2] & 255)) << 8) | ((long) (bArr[i2 - 1] & 255));
                    int length2 = bArr.length - 4;
                    j2 = ((long) i8) + j3;
                    if (j2 > 2147483647L) {
                        j2 = 2147483647L;
                    }
                    iMin = Math.min(length2, (int) j2);
                    while (i2 < iMin) {
                        switch (new String(bArr, i2, 4, u80.e)) {
                            case "Opus":
                                obj = "audio/opus";
                                break;
                            case "ac-3":
                                obj = "audio/ac3";
                                break;
                            case "dtsc":
                                obj = "audio/vnd.dts";
                                break;
                            case "dtse":
                            case "dtsh":
                            case "dtsl":
                                obj = "audio/vnd.dts.hd";
                                break;
                            case "ec-3":
                                obj = "audio/eac3";
                                break;
                            case "fLaC":
                                obj = "audio/flac";
                                break;
                            case "mlpa":
                                obj = "audio/true-hd";
                                break;
                            case "mp4a":
                                obj = "audio/mp4a-latm";
                                break;
                            default:
                                obj = null;
                                break;
                        }
                        if (obj == null && !arrayList.contains(obj)) {
                            arrayList.add(obj);
                        }
                        i2++;
                    }
                }
            }
        } else {
            length = bArr.length - 4;
            i2 = 4;
            while (true) {
                if (i2 < length) {
                    i2 = -1;
                    break;
                }
                if ((bArr[i2] & 255) != 109) {
                }
                i2++;
            }
            if (i2 >= 4) {
                int i9 = i2 - 4;
                long j4 = (((long) (bArr[i9] & 255)) << 24) | (((long) (bArr[i2 - 3] & 255)) << 16) | (((long) (bArr[i2 - 2] & 255)) << 8) | ((long) (bArr[i2 - 1] & 255));
                int length3 = bArr.length - 4;
                j2 = ((long) i9) + j4;
                if (j2 > 2147483647L) {
                    j2 = 2147483647L;
                }
                iMin = Math.min(length3, (int) j2);
                while (i2 < iMin) {
                    switch (new String(bArr, i2, 4, u80.e)) {
                        case 2464863:
                            if (r3.equals("Opus")) {
                                obj = "audio/opus";
                            } else {
                                obj = null;
                            }
                            break;
                        case 2986312:
                            if (r3.equals("ac-3")) {
                                obj = "audio/ac3";
                            } else {
                                obj = null;
                            }
                            break;
                        case 3094240:
                            if (r3.equals("dtsc")) {
                                obj = "audio/vnd.dts";
                            } else {
                                obj = null;
                            }
                            break;
                        case 3094242:
                            if (r3.equals("dtse")) {
                                obj = "audio/vnd.dts.hd";
                            } else {
                                obj = null;
                            }
                            break;
                        case 3094245:
                            if (r3.equals("dtsh")) {
                                obj = "audio/vnd.dts.hd";
                            } else {
                                obj = null;
                            }
                            break;
                        case 3094249:
                            if (r3.equals("dtsl")) {
                                obj = "audio/vnd.dts.hd";
                            } else {
                                obj = null;
                            }
                            break;
                        case 3105476:
                            if (r3.equals("ec-3")) {
                                obj = "audio/eac3";
                            } else {
                                obj = null;
                            }
                            break;
                        case 3114792:
                            if (r3.equals("fLaC")) {
                                obj = "audio/flac";
                            } else {
                                obj = null;
                            }
                            break;
                        case 3354576:
                            if (r3.equals("mlpa")) {
                                obj = "audio/true-hd";
                            } else {
                                obj = null;
                            }
                            break;
                        case 3356560:
                            if (r3.equals("mp4a")) {
                                obj = "audio/mp4a-latm";
                            } else {
                                obj = null;
                            }
                            break;
                        default:
                            obj = null;
                            break;
                    }
                    if (obj == null) {
                    }
                    i2++;
                }
            }
        }
        return arrayList;
    }

    public static int k(String str) {
        String str2;
        Integer numK;
        if (str != null) {
            Pattern patternCompile = Pattern.compile("(?i)\\b(4k|uhd|2160)");
            xv1.e(patternCompile, "compile(...)");
            if (patternCompile.matcher(str).find()) {
                return 2160;
            }
            b92 b92VarA = b56.a(t00.x("(1440|1080|720|480|360)", "compile(...)", str, "matcher(...)"), 0, str);
            if (b92VarA != null && (str2 = (String) ((z82) b92VarA.a()).get(1)) != null && (numK = j24.k(str2)) != null) {
                return numK.intValue();
            }
        }
        return 0;
    }

    public static boolean l(String str) {
        xv1.f(str, "provider");
        String strF0 = c24.f0(str, "] ", "");
        return k24.u(str, "[", false) && (r04.a.contains(strF0) || strF0.equals("Megaplay"));
    }

    public static boolean m(String str) {
        xv1.f(str, "provider");
        return n.contains(str) || k24.m(str, "] Lampac", false) || str.equals("VixSrc");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList n(Context context, MovieInfo movieInfo, Set set) {
        int iIntValue;
        boolean z;
        String str;
        boolean z2;
        Set setF;
        int iIntValue2;
        xv1.f(movieInfo, "info");
        ArrayList arrayList = new ArrayList();
        boolean z3 = mj3.d(context).L;
        int i2 = 2;
        qj0 qj0Var = null;
        o(set, arrayList, "Videasy", new hi(i2, 9, qj0Var));
        if (z3) {
            for (String str2 : jc0.v("VidFast", "VidCore", "VidUp")) {
                o(set, arrayList, str2, new eu0(str2, (qj0) null, 1));
            }
            o(set, arrayList, "Cinejoy", new hi(i2, 10, qj0Var));
            o(set, arrayList, "KissKH", new hi(i2, 11, qj0Var));
            o(set, arrayList, "MeowTV", new hi(i2, 12, qj0Var));
            o(set, arrayList, "Nexa", new hi(i2, 13, qj0Var));
        }
        o(set, arrayList, "VixSrc", new hi(i2, 14, qj0Var));
        o(set, arrayList, "Cno", new hi(i2, 15, qj0Var));
        o(set, arrayList, "CineX", new hi(i2, 16, qj0Var));
        if (o86.a) {
            iIntValue = 720;
        } else {
            j93 j93Var = j93.a;
            int iH = j93.H(context);
            Integer numValueOf = Integer.valueOf(iH);
            if (iH <= 0) {
                numValueOf = null;
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : 2160;
        }
        o(set, arrayList, "Citadel", new hi(i2, 3, qj0Var));
        o(set, arrayList, "VidSrcBuzz", new hi(i2, 4, qj0Var));
        o(set, arrayList, "LookMovie", new k81(iIntValue, 0, qj0Var));
        o(set, arrayList, "FsOnline", new hi(i2, 5, qj0Var));
        b41 b41VarD = c41.d();
        uv3 uv3VarB = b41VarD != null ? b41VarD.b() : null;
        if (uv3VarB != null ? uv3VarB.a(movieInfo) : false) {
            o(set, arrayList, "VidNest", new hi(i2, 6, qj0Var));
        }
        b41 b41VarD2 = c41.d();
        zx4 zx4VarE = b41VarD2 != null ? b41VarD2.e() : null;
        if (zx4VarE != null ? zx4VarE.a(movieInfo) : false) {
            o(set, arrayList, "VidRockNet", new hi(i2, 7, qj0Var));
        }
        o(set, arrayList, "Archive", new hi(i2, 8, qj0Var));
        boolean zIsAnime = movieInfo.isAnime();
        String str3 = TranslateLanguage.ENGLISH;
        if (zIsAnime) {
            z = z3;
            str = TranslateLanguage.ENGLISH;
        } else {
            LinkedHashSet linkedHashSetD = cu3.d(TranslateLanguage.ENGLISH, d(context, movieInfo.getOriginalLanguage()));
            if (set.contains("Citadel")) {
                List listV = jc0.v(TranslateLanguage.HINDI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, TranslateLanguage.KANNADA, TranslateLanguage.BENGALI, "ml", TranslateLanguage.KOREAN, TranslateLanguage.JAPANESE, TranslateLanguage.SPANISH, TranslateLanguage.FRENCH);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listV) {
                    boolean z4 = z3;
                    if (linkedHashSetD.contains((String) obj)) {
                        arrayList2.add(obj);
                    }
                    z3 = z4;
                }
                z = z3;
                int size = arrayList2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    String str4 = (String) arrayList2.get(i3);
                    int i4 = size;
                    Locale locale = Locale.US;
                    xv1.e(locale, "US");
                    String upperCase = str4.toUpperCase(locale);
                    xv1.e(upperCase, "toUpperCase(...)");
                    String strP = cd2.p("[", upperCase, "] Citadel");
                    arrayList.add(new qw2(strP, new l81(0, str4, strP, null)));
                    size = i4;
                    str3 = str3;
                    arrayList2 = arrayList2;
                }
            } else {
                z = z3;
            }
            str = str3;
            if (set.contains("VidRockNet")) {
                b41 b41VarD3 = c41.d();
                zx4 zx4VarE2 = b41VarD3 != null ? b41VarD3.e() : null;
                if (zx4VarE2 != null ? zx4VarE2.a(movieInfo) : false) {
                    List listV2 = jc0.v(TranslateLanguage.HINDI, TranslateLanguage.TAMIL);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : listV2) {
                        if (linkedHashSetD.contains((String) obj2)) {
                            arrayList3.add(obj2);
                        }
                    }
                    int size2 = arrayList3.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        String str5 = (String) arrayList3.get(i5);
                        Locale locale2 = Locale.US;
                        xv1.e(locale2, "US");
                        String upperCase2 = str5.toUpperCase(locale2);
                        xv1.e(upperCase2, "toUpperCase(...)");
                        String strP2 = cd2.p("[", upperCase2, "] VidRockNet");
                        arrayList.add(new qw2(strP2, new l81(1, str5, strP2, null)));
                        size2 = size2;
                        arrayList3 = arrayList3;
                    }
                }
            }
            if (set.contains("VidSrcBuzz")) {
                List listV3 = jc0.v(TranslateLanguage.HINDI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : listV3) {
                    if (linkedHashSetD.contains((String) obj3)) {
                        arrayList4.add(obj3);
                    }
                }
                int size3 = arrayList4.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj4 = arrayList4.get(i6);
                    i6++;
                    String str6 = (String) obj4;
                    Locale locale3 = Locale.US;
                    xv1.e(locale3, "US");
                    String upperCase3 = str6.toUpperCase(locale3);
                    xv1.e(upperCase3, "toUpperCase(...)");
                    String strP3 = cd2.p("[", upperCase3, "] VidSrcBuzz");
                    arrayList.add(new qw2(strP3, new l81(2, str6, strP3, null)));
                }
            }
        }
        b41 b41VarD4 = c41.d();
        e82 e82VarL = b41VarD4 != null ? b41VarD4.l() : null;
        if (e82VarL != null ? e82VarL.b(context) : false) {
            o(set, arrayList, "Mapple", new t9(context.getApplicationContext(), null, 1));
        }
        b41 b41VarD5 = c41.d();
        e82 e82VarL2 = b41VarD5 != null ? b41VarD5.l() : null;
        boolean zB = e82VarL2 != null ? e82VarL2.b(context) : false;
        if (z || zB) {
            o(set, arrayList, "VidLink", new m81(0, null, context.getApplicationContext(), zB));
        }
        Context applicationContext = context.getApplicationContext();
        b41 b41VarD6 = c41.d();
        e82 e82VarL3 = b41VarD6 != null ? b41VarD6.l() : null;
        boolean zB2 = e82VarL3 != null ? e82VarL3.b(context) : false;
        qj0 qj0Var2 = null;
        o(set, arrayList, "XPass", new m81(1, qj0Var2, applicationContext, zB2));
        z02 z02Var = z02.a;
        Object objB = z02.b(str);
        if (set.contains(objB) && !movieInfo.isAnime()) {
            LinkedHashSet linkedHashSetD2 = cu3.d(TranslateLanguage.PORTUGUESE, d(context, movieInfo.getOriginalLanguage()));
            Context applicationContext2 = context.getApplicationContext();
            if (o86.a) {
                iIntValue2 = 720;
            } else {
                j93 j93Var2 = j93.a;
                int iH2 = j93.H(context);
                Integer numValueOf2 = Integer.valueOf(iH2);
                if (!(iH2 > 0)) {
                    numValueOf2 = null;
                }
                iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 2160;
            }
            s60 s60Var = new s60(linkedHashSetD2, applicationContext2, iIntValue2, qj0Var2, 5);
            qj0Var2 = null;
            arrayList.add(new qw2(objB, s60Var));
        }
        Object objB2 = z02.b(TranslateLanguage.PORTUGUESE);
        if (set.contains(objB2) && !movieInfo.isAnime() && d(context, movieInfo.getOriginalLanguage()).R.containsKey(TranslateLanguage.PORTUGUESE)) {
            arrayList.add(new qw2(objB2, new t9(context, qj0Var2, 2)));
        }
        if (!movieInfo.isAnime()) {
            zd3 zd3Var = zd3.a;
            xt3 xt3VarD = d(context, movieInfo.getOriginalLanguage());
            for (qw2 qw2Var : jc0.v(new qw2(TranslateLanguage.FRENCH, "PurStream"), new qw2(TranslateLanguage.ARABIC, "Qfilm"))) {
                String str7 = (String) qw2Var.R;
                String str8 = (String) qw2Var.S;
                Provider providerD = zd3.d(str8);
                if (providerD != null) {
                    String strI = zd3.i(providerD);
                    if (set.contains(strI) && xt3VarD.R.containsKey(str7)) {
                        arrayList.add(new qw2(strI, new l81(str8, strI, qj0Var2)));
                    }
                }
            }
        }
        if (set.contains("Videasy") && !movieInfo.isAnime()) {
            xt3 xt3VarD2 = d(context, movieInfo.getOriginalLanguage());
            Set set2 = q21.a;
            p21 p21VarA = q21.a();
            if (p21VarA == null || (setF = p21VarA.f()) == null) {
                setF = n21.R;
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : setF) {
                if (xt3VarD2.R.containsKey((String) obj5)) {
                    arrayList5.add(obj5);
                }
            }
            int size4 = arrayList5.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj6 = arrayList5.get(i7);
                i7++;
                String str9 = (String) obj6;
                Locale locale4 = Locale.US;
                xv1.e(locale4, "US");
                String upperCase4 = str9.toUpperCase(locale4);
                xv1.e(upperCase4, "toUpperCase(...)");
                String strP4 = cd2.p("[", upperCase4, "] Videasy");
                arrayList.add(new qw2(strP4, new l81(4, str9, strP4, qj0Var2)));
            }
        }
        if (movieInfo.isAnime()) {
            String str10 = set.contains("AniLight") ? "AniLight" : "Megaplay";
            Context applicationContext3 = context.getApplicationContext();
            if (z) {
                arrayList.add(new qw2(str10, new n81(applicationContext3, str10, qj0Var2, 1)));
                String strConcat = "[EN] ".concat(str10);
                z2 = false;
                arrayList.add(new qw2(strConcat, new n81(applicationContext3, strConcat, qj0Var2, 0)));
            } else {
                z2 = false;
            }
            for (Map.Entry entry : kb.a.entrySet()) {
                String str11 = (String) entry.getKey();
                qw2 qw2Var2 = (qw2) entry.getValue();
                if (set.contains(str11)) {
                    Context applicationContext4 = context.getApplicationContext();
                    qj0 qj0Var3 = qj0Var2;
                    arrayList.add(new qw2(str11, new o81(applicationContext4, qw2Var2, str11, qj0Var3, 0)));
                    if (xv1.a(str11, "ReCloud") || xv1.a(str11, "AniStream")) {
                        String strZ = t00.z("[EN] ", str11);
                        qj0Var2 = qj0Var3;
                        arrayList.add(new qw2(strZ, new o81(applicationContext4, qw2Var2, strZ, qj0Var3, 1)));
                    } else {
                        qj0Var2 = qj0Var3;
                    }
                }
            }
            if (set.contains("Miruro")) {
                b41 b41VarD7 = c41.d();
                e82 e82VarL4 = b41VarD7 != null ? b41VarD7.l() : qj0Var2;
                if (e82VarL4 != 0 ? e82VarL4.b(context) : z2) {
                    arrayList.add(new qw2("Miruro", new t9(context, qj0Var2, 3)));
                }
            }
        }
        return arrayList;
    }

    public static final void o(Set set, ArrayList arrayList, String str, rf1 rf1Var) {
        if (set.contains(str)) {
            arrayList.add(new qw2(str, rf1Var));
        }
    }

    public static final int p(w02 w02Var) {
        return k(w02Var.d + " " + w02Var.b);
    }

    public static final double q(int i2, w02 w02Var) {
        long j2 = w02Var.g;
        if (j2 > 0) {
            return ((j2 * 8.0d) / ((double) i2)) / 1000000.0d;
        }
        return 0.0d;
    }

    public static final boolean s(double d2, xh3 xh3Var, double d3, double d4) {
        if (d2 > 0.0d) {
            return (d4 / d2) + (((double) xh3Var.R) / 1000.0d) <= d3 / 1.15d;
        }
        return false;
    }

    public static final dk3 t(StreamSource streamSource, String str, boolean z) {
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        for (Map.Entry<String, String> entry : streamSource.getHeaders().entrySet()) {
            ck3Var.d(entry.getKey(), entry.getValue());
        }
        if (z) {
            ck3Var.d("Range", "bytes=0-" + ((o86.a ? 500000L : 2000000L) - 1));
        }
        return ck3Var.b();
    }

    public static final String u(ut2 ut2Var, long j2, StreamSource streamSource, String str) {
        long jElapsedRealtime = 3500 - (SystemClock.elapsedRealtime() - j2);
        if (jElapsedRealtime > 1200) {
            jElapsedRealtime = 1200;
        }
        String str2 = null;
        if (jElapsedRealtime <= 100) {
            return null;
        }
        gg3 gg3VarB = ut2Var.b(t(streamSource, str, false));
        gg3VarB.U.g(jElapsedRealtime, TimeUnit.MILLISECONDS);
        ul3 ul3VarG = gg3VarB.g();
        try {
            if (ul3VarG.f()) {
                ConcurrentHashMap concurrentHashMap = v04.a;
                String strF = v04.f(ul3VarG.X);
                if (strF != null) {
                    if (ul3VarG.R.a.i.equals(str)) {
                        o73.a(str, strF);
                    }
                    str2 = strF;
                }
            }
            ul3VarG.close();
            return str2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(ul3VarG, th);
                throw th2;
            }
        }
    }

    public static final qw2 v(int i2, byte[] bArr) {
        if (i2 >= bArr.length) {
            return null;
        }
        int i3 = bArr[i2] & 255;
        int i4 = 128;
        int i5 = 1;
        while (i5 <= 8 && (i3 & i4) == 0) {
            i5++;
            i4 >>= 1;
        }
        if (i5 > 8 || i2 + i5 > bArr.length) {
            return null;
        }
        long j2 = i3 & (i4 - 1);
        for (int i6 = 1; i6 < i5; i6++) {
            j2 = (j2 << 8) | ((long) (bArr[i2 + i6] & 255));
        }
        return new qw2(Long.valueOf(j2), Integer.valueOf(i5));
    }

    public static final long w(int i2, byte[] bArr) {
        return (((long) bArr[i2 + 3]) & 255) | ((((long) bArr[i2]) & 255) << 24) | ((((long) bArr[i2 + 1]) & 255) << 16) | ((((long) bArr[i2 + 2]) & 255) << 8);
    }

    public static void x(PlayerActivity playerActivity, MovieInfo movieInfo, String str) {
        xv1.f(movieInfo, "info");
        xv1.f(str, "provider");
        String strE = e(movieInfo);
        if (strE == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = playerActivity.getApplicationContext().getSharedPreferences("fastload_slow", 0);
            String string = sharedPreferences.getString(strE, null);
            if (string == null) {
                string = "{}";
            }
            tw1 tw1Var = new tw1(string);
            tw1Var.y(Long.valueOf(System.currentTimeMillis()), str);
            SharedPreferences.Editor editorPutString = sharedPreferences.edit().putString(strE, tw1Var.toString());
            if (sharedPreferences.getAll().size() > 400) {
                Iterator it = ic0.p0(sharedPreferences.getAll().keySet(), 100).iterator();
                while (it.hasNext()) {
                    editorPutString.remove((String) it.next());
                }
            }
            editorPutString.apply();
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008d A[PHI: r7
  0x008d: PHI (r7v20 java.lang.Long) = (r7v10 java.lang.Long), (r7v25 java.lang.Long) binds: [B:33:0x00b2, B:25:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x01e8  */
    public static ArrayList y(String str, String str2) {
        Object next;
        String string;
        Long l2;
        long jLongValue;
        String str3;
        int iMax;
        String str4;
        Integer numK;
        String str5;
        Integer numK2;
        String str6;
        Long l3;
        String str7;
        Float fH;
        String str8;
        ArrayList arrayList = new ArrayList();
        List listN = c24.N(str);
        int size = listN.size();
        for (int i2 = 0; i2 < size; i2++) {
            String string2 = c24.p0((String) listN.get(i2)).toString();
            if (k24.u(string2, "#EXT-X-STREAM-INF", false)) {
                Iterator it = ic0.P(listN, i2 + 1).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String str9 = (String) next;
                    if (!c24.J(str9) && !k24.u(c24.p0(str9).toString(), "#", false)) {
                        break;
                    }
                }
                String str10 = (String) next;
                if (str10 != null && (string = c24.p0(str10).toString()) != null) {
                    b92 b92VarA = b56.a(t00.x("[,:]BANDWIDTH=(\\d+)", "compile(...)", string2, "matcher(...)"), 0, string2);
                    if (b92VarA == null || (str8 = (String) ((z82) b92VarA.a()).get(1)) == null || (l2 = j24.l(str8)) == null) {
                        b92 b92VarA2 = b56.a(t00.x("AVERAGE-BANDWIDTH=(\\d+)", "compile(...)", string2, "matcher(...)"), 0, string2);
                        l2 = (b92VarA2 == null || (str3 = (String) ((z82) b92VarA2.a()).get(1)) == null) ? null : j24.l(str3);
                        if (l2 != null) {
                            jLongValue = l2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                    } else {
                        jLongValue = l2.longValue();
                    }
                    b92 b92VarA3 = b56.a(t00.x("RESOLUTION=(\\d+)x(\\d+)", "compile(...)", string2, "matcher(...)"), 0, string2);
                    if (b92VarA3 != null) {
                        Integer numK3 = j24.k((String) ((z82) b92VarA3.a()).get(2));
                        int iIntValue = numK3 != null ? numK3.intValue() : 0;
                        Integer numK4 = j24.k((String) ((z82) b92VarA3.a()).get(1));
                        iMax = Math.max(iIntValue, ((numK4 != null ? numK4.intValue() : 0) * 9) / 16);
                    } else {
                        iMax = 0;
                    }
                    b92 b92VarA4 = b56.a(t00.x("CODECS=\"([^\"]*)\"", "compile(...)", string2, "matcher(...)"), 0, string2);
                    String str11 = b92VarA4 != null ? (String) ((z82) b92VarA4.a()).get(1) : null;
                    if (str11 == null) {
                        str11 = "";
                    }
                    b92 b92VarA5 = b56.a(t00.x("VIDEO-RANGE=([A-Z]+)", "compile(...)", string2, "matcher(...)"), 0, string2);
                    String str12 = b92VarA5 != null ? (String) ((z82) b92VarA5.a()).get(1) : null;
                    String str13 = str12 == null ? "" : str12;
                    b92 b92VarA6 = b56.a(t00.x("FRAME-RATE=([\\d.]+)", "compile(...)", string2, "matcher(...)"), 0, string2);
                    float fFloatValue = (b92VarA6 == null || (str7 = (String) ((z82) b92VarA6.a()).get(1)) == null || (fH = i24.h(str7)) == null) ? -1.0f : fH.floatValue();
                    b92 b92VarA7 = b56.a(t00.x("AVERAGE-BANDWIDTH=(\\d+)", "compile(...)", string2, "matcher(...)"), 0, string2);
                    arrayList.add(new i81(jLongValue, iMax, str11, str13, E(str2, string), (b92VarA3 == null || (str5 = (String) ((z82) b92VarA3.a()).get(1)) == null || (numK2 = j24.k(str5)) == null) ? 0 : numK2.intValue(), (b92VarA3 == null || (str4 = (String) ((z82) b92VarA3.a()).get(2)) == null || (numK = j24.k(str4)) == null) ? 0 : numK.intValue(), fFloatValue, (b92VarA7 == null || (str6 = (String) ((z82) b92VarA7.a()).get(1)) == null || (l3 = j24.l(str6)) == null) ? 0L : l3.longValue()));
                }
            }
        }
        return arrayList;
    }

    public static boolean z(i81 i81Var) {
        Object objA;
        String strD;
        String str = i81Var.c;
        float f2 = i81Var.h;
        int i2 = i81Var.g;
        int i3 = i81Var.f;
        boolean z = true;
        if (c24.J(str) || i3 <= 0 || i2 <= 0) {
            return true;
        }
        String str2 = str + "|" + i3 + "x" + i2 + "|" + f2;
        ConcurrentHashMap concurrentHashMap = k;
        Object obj = concurrentHashMap.get(str2);
        if (obj == null) {
            try {
                String strR = lw4.r(2, str);
                if (strR != null && (strD = nl2.d(strR)) != null) {
                    lc1 lc1Var = new lc1();
                    lc1Var.l = nl2.n(strD);
                    lc1Var.i = strR;
                    lc1Var.r = i3;
                    lc1Var.s = i2;
                    lc1Var.t = f2;
                    mc1 mc1Var = new mc1(lc1Var);
                    List listE = jb2.e(strD, false, false);
                    xv1.e(listE, "getDecoderInfos(...)");
                    if (!listE.isEmpty()) {
                        Iterator it = listE.iterator();
                        do {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                        } while (!((wa2) it.next()).d(mc1Var));
                    } else {
                        z = false;
                        break;
                    }
                }
                objA = Boolean.valueOf(z);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            Boolean bool = Boolean.TRUE;
            if (objA instanceof dm3) {
                objA = bool;
            }
            Boolean bool2 = (Boolean) objA;
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str2, bool2);
            obj = objPutIfAbsent == null ? bool2 : objPutIfAbsent;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final void C(Context context, MovieInfo movieInfo, StreamSource streamSource, int i2) {
        xv1.f(movieInfo, "info");
        xv1.f(streamSource, "src");
        String strE = e(movieInfo);
        if (strE != null && k24.u(streamSource.getUrl(), "http", false) && xv1.a(streamSource.getType(), "Hls")) {
            try {
                tw1 tw1Var = new tw1();
                tw1Var.y(streamSource.getUrl(), "url");
                tw1Var.y(streamSource.getProvider(), "provider");
                tw1Var.y(Integer.valueOf(i2), "h");
                tw1Var.y(Long.valueOf(System.currentTimeMillis()), "t");
                Map<String, String> headers = streamSource.getHeaders();
                xv1.d(headers, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                tw1Var.y(new tw1(headers), "headers");
                if (!streamSource.getSubtitles().isEmpty()) {
                    rw1 rw1Var = new rw1();
                    for (Subtitle subtitle : ic0.p0(streamSource.getSubtitles(), 12)) {
                        tw1 tw1Var2 = new tw1();
                        tw1Var2.y(subtitle.getUrl(), "url");
                        tw1Var2.y(subtitle.getLanguage(), "lang");
                        String label = subtitle.getLabel();
                        if (label == null) {
                            label = "";
                        }
                        tw1Var2.y(label, "label");
                        rw1Var.put(tw1Var2);
                    }
                    tw1Var.y(rw1Var, "subs");
                }
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("fastload_cache", 0);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                Map<String, ?> all = sharedPreferences.getAll();
                xv1.c(all);
                if (!all.containsKey(strE) && all.size() >= 300) {
                    Set<Map.Entry<String, ?>> setEntrySet = all.entrySet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : setEntrySet) {
                        if (!xv1.a(((Map.Entry) obj).getKey(), strE)) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = ic0.p0(ic0.o0(new be2(21), arrayList), all.size() - 299).iterator();
                    while (it.hasNext()) {
                        editorEdit.remove((String) ((Map.Entry) it.next()).getKey());
                    }
                }
                editorEdit.putString(strE, tw1Var.toString()).apply();
            } catch (Throwable th) {
                o56.a(th);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006f A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:12:0x0027, B:44:0x009b, B:46:0x009f, B:19:0x0039, B:30:0x0063, B:31:0x0069, B:33:0x006f, B:37:0x007e, B:39:0x0082, B:23:0x0042, B:25:0x0048, B:27:0x0052, B:41:0x008e), top: B:58:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0082 A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:12:0x0027, B:44:0x009b, B:46:0x009f, B:19:0x0039, B:30:0x0063, B:31:0x0069, B:33:0x006f, B:37:0x007e, B:39:0x0082, B:23:0x0042, B:25:0x0048, B:27:0x0052, B:41:0x008e), top: B:58:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:59:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0098, code lost:
    
        if (r10 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object H(org.clipbox.player.scraper.MovieInfo r7, int r8, boolean r9, defpackage.sj0 r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof defpackage.w81
            if (r0 == 0) goto L13
            r0 = r10
            w81 r0 = (defpackage.w81) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            w81 r0 = new w81
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.S
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.U
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            defpackage.o56.d(r10)     // Catch: java.lang.Throwable -> L2c
            goto L9b
        L2c:
            r7 = move-exception
            goto La9
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            int r7 = r0.R
            defpackage.o56.d(r10)     // Catch: java.lang.Throwable -> L2c
            goto L63
        L3d:
            defpackage.o56.d(r10)
            if (r9 == 0) goto L8e
            java.lang.Integer r9 = r7.getSeason()     // Catch: java.lang.Throwable -> L2c
            if (r9 == 0) goto L8c
            int r9 = r9.intValue()     // Catch: java.lang.Throwable -> L2c
            java.lang.Integer r7 = r7.getEpisode()     // Catch: java.lang.Throwable -> L2c
            if (r7 == 0) goto L8c
            int r7 = r7.intValue()     // Catch: java.lang.Throwable -> L2c
            me4 r10 = defpackage.me4.a     // Catch: java.lang.Throwable -> L2c
            r0.R = r7     // Catch: java.lang.Throwable -> L2c
            r0.U = r4     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r10 = r10.G0(r8, r9, r0)     // Catch: java.lang.Throwable -> L2c
            if (r10 != r1) goto L63
            goto L9a
        L63:
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch: java.lang.Throwable -> L2c
            java.util.Iterator r8 = r10.iterator()     // Catch: java.lang.Throwable -> L2c
        L69:
            boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L2c
            if (r9 == 0) goto L7d
            java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L2c
            r10 = r9
            org.clipbox.player.api.TmdbApi$TmdbEpisode r10 = (org.clipbox.player.api.TmdbApi$TmdbEpisode) r10     // Catch: java.lang.Throwable -> L2c
            int r10 = r10.getNumber()     // Catch: java.lang.Throwable -> L2c
            if (r10 != r7) goto L69
            goto L7e
        L7d:
            r9 = r5
        L7e:
            org.clipbox.player.api.TmdbApi$TmdbEpisode r9 = (org.clipbox.player.api.TmdbApi$TmdbEpisode) r9     // Catch: java.lang.Throwable -> L2c
            if (r9 == 0) goto L8c
            int r7 = r9.getRuntime()     // Catch: java.lang.Throwable -> L2c
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L2c
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L2c
            goto Lad
        L8c:
            r8 = r5
            goto Lad
        L8e:
            me4 r7 = defpackage.me4.a     // Catch: java.lang.Throwable -> L2c
            java.lang.String r7 = "movie"
            r0.U = r3     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r10 = defpackage.me4.z(r8, r7, r0)     // Catch: java.lang.Throwable -> L2c
            if (r10 != r1) goto L9b
        L9a:
            return r1
        L9b:
            org.clipbox.player.api.TmdbDetail r10 = (org.clipbox.player.api.TmdbDetail) r10     // Catch: java.lang.Throwable -> L2c
            if (r10 == 0) goto L8c
            int r7 = r10.getRuntime()     // Catch: java.lang.Throwable -> L2c
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L2c
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L2c
            goto Lad
        La9:
            dm3 r8 = defpackage.o56.a(r7)
        Lad:
            boolean r7 = r8 instanceof defpackage.dm3
            if (r7 == 0) goto Lb2
            r8 = r5
        Lb2:
            java.lang.Integer r8 = (java.lang.Integer) r8
            if (r8 == 0) goto Lbd
            int r7 = r8.intValue()
            if (r7 <= 0) goto Lbd
            r5 = r8
        Lbd:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z81.H(org.clipbox.player.scraper.MovieInfo, int, boolean, sj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object r(StreamSource streamSource, int i2, long j2, sj0 sj0Var) {
        r81 r81Var;
        bt0 bt0Var;
        StreamSource streamSource2;
        if (sj0Var instanceof r81) {
            r81Var = (r81) sj0Var;
            int i3 = r81Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r81Var.V = i3 - Integer.MIN_VALUE;
            } else {
                r81Var = new r81(this, sj0Var);
            }
        } else {
            r81Var = new r81(this, sj0Var);
        }
        Object obj = r81Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = r81Var.V;
        if (i4 == 0) {
            o56.d(obj);
            SystemClock.elapsedRealtime();
            bt0 bt0VarA = l46.a(m, null, new s81(streamSource, i2, j2, (qj0) null), 3);
            p3 p3Var = new p3(bt0VarA, null, 2);
            r81Var.R = streamSource;
            r81Var.S = bt0VarA;
            r81Var.V = 1;
            Object objF = d96.f(3800L, p3Var, r81Var);
            if (objF == tk0Var) {
                return tk0Var;
            }
            bt0Var = bt0VarA;
            obj = objF;
            streamSource2 = streamSource;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bt0Var = r81Var.S;
            streamSource2 = r81Var.R;
            o56.d(obj);
        }
        f81 f81Var = (f81) obj;
        streamSource2.getProvider();
        bt0Var.i();
        SystemClock.elapsedRealtime();
        return (f81Var != null || bt0Var.i()) ? f81Var : new f81(0.0d, 0.0d, 3500L, false, 480, false, 0, 192);
    }
}

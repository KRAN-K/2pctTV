package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mp extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public /* synthetic */ Object S;
    public /* synthetic */ Object T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp(th3 th3Var, df1 df1Var, Context context, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 5;
        this.T = th3Var;
        this.U = df1Var;
        this.V = context;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [df1, u02] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        int i = this.R;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                return new mp((String) this.S, (String) this.T, (String) this.U, (Integer) obj2, qj0Var, 0);
            case 1:
                return new mp((String) this.S, (String) this.T, (String) this.U, (String) obj2, qj0Var, 1);
            case 2:
                return new mp((String) this.S, (String) this.T, (List) this.U, (List) obj2, qj0Var, 2);
            case 3:
                return new mp((String) this.S, (Map) this.T, (Set) this.U, (Set) obj2, qj0Var, 3);
            case 4:
                mp mpVar = new mp((BrowseActivity) this.U, (String) this.S, (List) obj2, qj0Var);
                mpVar.T = obj;
                return mpVar;
            case 5:
                mp mpVar2 = new mp((th3) this.T, (df1) this.U, (Context) obj2, qj0Var);
                mpVar2.S = obj;
                return mpVar2;
            case 6:
                jc4 jc4Var = jc4.a;
                mp mpVar3 = new mp((String) this.S, (String) this.T, (wh3) obj2, qj0Var);
                mpVar3.U = obj;
                return mpVar3;
            default:
                mp mpVar4 = new mp((Context) this.U, (String) this.S, (df1) obj2, qj0Var);
                mpVar4.T = obj;
                return mpVar4;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) throws UnsupportedEncodingException {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((mp) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 1:
                return ((mp) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 2:
                return ((mp) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 3:
                return ((mp) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 4:
                mp mpVar = (mp) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                mpVar.invokeSuspend(pu4Var);
                return pu4Var;
            case 5:
                mp mpVar2 = (mp) create(sk0Var, qj0Var);
                pu4 pu4Var2 = pu4.a;
                mpVar2.invokeSuspend(pu4Var2);
                return pu4Var2;
            case 6:
                return ((mp) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            default:
                return ((mp) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:241:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:271:0x00d0 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r5
  0x00d0: PHI (r5v39 java.net.HttpURLConnection) = (r5v40 java.net.HttpURLConnection), (r5v49 java.net.HttpURLConnection) binds: [B:61:0x00df, B:53:0x00cd] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v94, types: [df1, u02] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
        String str;
        String posterUrl;
        fw fwVar;
        Object objA;
        Object objA2;
        String strW;
        HttpURLConnection httpURLConnection;
        int i;
        int i2 = 0;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                cr crVar = cr.a;
                tw1 tw1Var = new tw1();
                String str2 = (String) this.S;
                String str3 = (String) this.T;
                String str4 = (String) this.U;
                Integer num = (Integer) this.V;
                tw1Var.y(str2, "username");
                tw1Var.y(str3, "password");
                if (str4 != null && !c24.J(str4)) {
                    tw1Var.y(str4, "deviceId");
                }
                cr.Z(tw1Var, num);
                return new em3(cr.D("/api/auth/login", tw1Var, o.h0));
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                String str5 = (String) this.S;
                xv1.f(str5, "v");
                String strEncode = URLEncoder.encode(str5, "UTF-8");
                String str6 = (String) this.T;
                if (str6 != null) {
                    str = "&code=" + ((Object) URLEncoder.encode(str6, "UTF-8"));
                    if (str == null) {
                        str = "";
                    }
                } else {
                    str = "";
                }
                String str7 = (String) this.U;
                xv1.f(str7, "v");
                String str8 = "?tier=" + ((Object) strEncode) + str + "&lang=" + ((Object) URLEncoder.encode(str7, "UTF-8"));
                cr crVar2 = cr.a;
                return new em3(cr.a(t00.z("/api/premium/voucher-link", str8), (String) this.V, o.s0));
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                rw1 rw1Var = new rw1();
                for (mo2 mo2Var : (List) this.U) {
                    tw1 tw1Var2 = new tw1();
                    tw1Var2.y(Integer.valueOf(mo2Var.a), TranslateLanguage.INDONESIAN);
                    tw1Var2.y(mo2Var.b, "type");
                    tw1Var2.y(mo2Var.c, "title");
                    String str9 = mo2Var.d;
                    if (str9 == null) {
                        str9 = "";
                    }
                    tw1Var2.y(str9, "posterPath");
                    tw1Var2.y(mo2Var.f, TMDb3.Params.Key.YEAR);
                    tw1Var2.y(Double.valueOf(mo2Var.g), "vote");
                    tw1Var2.y(Long.valueOf(mo2Var.h), "addedAt");
                    rw1Var.put(tw1Var2);
                }
                rw1 rw1Var2 = new rw1();
                for (bo boVar : (List) this.V) {
                    tw1 tw1Var3 = new tw1();
                    tw1Var3.y(Integer.valueOf(boVar.a), TranslateLanguage.INDONESIAN);
                    tw1Var3.y(boVar.b, "type");
                    rw1Var2.put(tw1Var3);
                }
                cr crVar3 = cr.a;
                String str10 = (String) this.S;
                String str11 = (String) this.T;
                tw1 tw1Var4 = new tw1();
                tw1Var4.y(rw1Var, "items");
                tw1Var4.y(rw1Var2, "removed");
                return new em3(cr.g(str10, str11, tw1Var4, fq.W));
            case 3:
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                rw1 rw1Var3 = new rw1();
                Map map = (Map) this.T;
                Set set = (Set) this.U;
                for (Map.Entry entry : map.entrySet()) {
                    String str12 = (String) entry.getKey();
                    long jLongValue = ((Number) entry.getValue()).longValue();
                    tw1 tw1Var5 = new tw1();
                    tw1Var5.y(str12, "key");
                    tw1Var5.y(Long.valueOf(jLongValue), "positionMs");
                    if (set.contains(str12)) {
                        tw1Var5.z("exact", true);
                    }
                    rw1Var3.put(tw1Var5);
                }
                rw1 rw1Var4 = new rw1();
                Iterator it = ((Set) this.V).iterator();
                while (it.hasNext()) {
                    rw1Var4.put((String) it.next());
                }
                cr crVar4 = cr.a;
                String str13 = (String) this.S;
                tw1 tw1Var6 = new tw1();
                tw1Var6.y(rw1Var3, "items");
                tw1Var6.y(rw1Var4, "removed");
                return new em3(cr.g("/api/sync/resume", str13, tw1Var6, fq.X));
            case 4:
                List list = (List) this.V;
                String str14 = (String) this.S;
                BrowseActivity browseActivity = (BrowseActivity) this.U;
                ArrayList arrayList = browseActivity.s0;
                tk0 tk0Var5 = tk0.R;
                o56.d(obj);
                sk0 sk0Var = (sk0) this.T;
                try {
                    TmdbMovie tmdbMovie = (TmdbMovie) browseActivity.B0.get(str14);
                    browseActivity.A0 = tmdbMovie;
                    if (tmdbMovie == null || (posterUrl = tmdbMovie.getBackdropHeroUrl()) == null) {
                        posterUrl = tmdbMovie != null ? tmdbMovie.getPosterUrl() : null;
                    }
                    if (posterUrl != null && !browseActivity.I0.containsKey(posterUrl)) {
                        l46.c(sk0Var, null, new nw(browseActivity, posterUrl, null, 2), 3);
                    }
                    browseActivity.J0 = false;
                    if (tmdbMovie != null && (fwVar = browseActivity.K0) != null) {
                        fwVar.k(tmdbMovie);
                    }
                    arrayList.clear();
                    if (list.isEmpty()) {
                        int iHashCode = str14.hashCode();
                        if (iHashCode != -1068259517) {
                            if (iHashCode != 3714) {
                                if (iHashCode == 3208415 && str14.equals("home")) {
                                    browseActivity.I(true);
                                }
                            } else if (str14.equals("tv")) {
                                browseActivity.J(true);
                            }
                        } else if (str14.equals("movies")) {
                            browseActivity.G(true);
                        }
                    } else {
                        arrayList.addAll(list);
                        rn3 rn3Var = browseActivity.r0;
                        if (rn3Var == null) {
                            xv1.q("rowAdapter");
                            throw null;
                        }
                        rn3Var.notifyDataSetChanged();
                        rn3 rn3Var2 = browseActivity.r0;
                        if (rn3Var2 == null) {
                            xv1.q("rowAdapter");
                            throw null;
                        }
                        rn3Var2.e(pi5.a(browseActivity));
                        if (str14.equals("home")) {
                            browseActivity.W();
                        }
                    }
                    x4 x4Var = browseActivity.q0;
                    if (x4Var == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    x4Var.h.i0(0);
                    x4 x4Var2 = browseActivity.q0;
                    if (x4Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAlpha = x4Var2.h.animate().alpha(1.0f);
                    xv1.e(viewPropertyAnimatorAlpha, "alpha(...)");
                    x4 x4Var3 = browseActivity.q0;
                    if (x4Var3 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    e26.b(viewPropertyAnimatorAlpha, x4Var3.h, 150L).setInterpolator(new DecelerateInterpolator()).withEndAction(new mv(browseActivity, 11)).start();
                    browseActivity.X0 = false;
                    return pu4.a;
                } catch (Throwable th) {
                    browseActivity.X0 = false;
                    throw th;
                }
            case 5:
                tk0 tk0Var6 = tk0.R;
                o56.d(obj);
                th3 th3Var = (th3) this.T;
                if (!th3Var.R) {
                    try {
                        df6.o((Context) this.V, R.string.account_signed_out_offline, true);
                    } catch (Throwable th2) {
                        o56.a(th2);
                    }
                    break;
                }
                df1 df1Var = (df1) this.U;
                if (df1Var != null) {
                    df1Var.invoke(th3Var.R ? e64.R : e64.S);
                }
                return pu4.a;
            case 6:
                tk0 tk0Var7 = tk0.R;
                o56.d(obj);
                String str15 = (String) this.S;
                String str16 = (String) this.T;
                try {
                    jc4 jc4Var = jc4.a;
                    objA = jc4.a("https://" + str15 + ".wikipedia.org/w/api.php?action=query&format=json&formatversion=2&list=search&srsearch=" + str16 + "&srlimit=3&srprop=&srinfo=suggestion", true);
                    break;
                } catch (Throwable th3) {
                    objA = o56.a(th3);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                String str17 = (String) objA;
                if (str17 == null) {
                    jc4 jc4Var2 = jc4.a;
                    wh3 wh3Var = (wh3) this.V;
                    synchronized (jc4Var2) {
                        wh3Var.R++;
                    }
                    return j21.R;
                }
                try {
                    tw1 tw1VarT = new tw1(str17).t("query");
                    if (tw1VarT == null) {
                        objA2 = j21.R;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        tw1 tw1VarT2 = tw1VarT.t("searchinfo");
                        if (tw1VarT2 != null && (strW = tw1VarT2.w("suggestion", "")) != null) {
                            if (c24.J(strW)) {
                                strW = null;
                            }
                            if (strW != null) {
                                arrayList2.add(strW);
                            }
                        }
                        rw1 rw1VarS = tw1VarT.s("search");
                        int size = rw1VarS != null ? rw1VarS.R.size() : 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            xv1.c(rw1VarS);
                            tw1 tw1VarJ = rw1VarS.j(i3);
                            String strW2 = tw1VarJ != null ? tw1VarJ.w("title", "") : null;
                            if (strW2 == null) {
                                strW2 = "";
                            }
                            Pattern patternCompile = Pattern.compile("\\s*\\([^)]*\\)\\s*$");
                            xv1.e(patternCompile, "compile(...)");
                            String strReplaceAll = patternCompile.matcher(strW2).replaceAll("");
                            xv1.e(strReplaceAll, "replaceAll(...)");
                            String string = c24.p0(strReplaceAll).toString();
                            if (!c24.J(string)) {
                                arrayList2.add(string);
                            }
                        }
                        objA2 = arrayList2;
                    }
                } catch (Throwable th4) {
                    objA2 = o56.a(th4);
                }
                return objA2 instanceof dm3 ? j21.R : objA2;
            default:
                Context context = (Context) this.U;
                tk0 tk0Var8 = tk0.R;
                o56.d(obj);
                try {
                    File externalFilesDir = context.getExternalFilesDir(null);
                    if (externalFilesDir == null) {
                        try {
                            externalFilesDir = context.getCacheDir();
                        } catch (Throwable th5) {
                            th = th5;
                            httpURLConnection = null;
                            try {
                                th.getMessage();
                                if (httpURLConnection != null) {
                                    try {
                                        break;
                                    } catch (Throwable th6) {
                                    }
                                }
                                return null;
                            } finally {
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Throwable th7) {
                                        o56.a(th7);
                                    }
                                }
                            }
                        }
                    }
                    File file = new File(externalFilesDir, "ClipBox-update.apk");
                    if (file.exists()) {
                        file.delete();
                    }
                    URLConnection uRLConnectionOpenConnection = new URL((String) this.S).openConnection();
                    xv1.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setRequestProperty("User-Agent", "ClipBox-Updater");
                    httpURLConnection.setConnectTimeout(15000);
                    httpURLConnection.setReadTimeout(30000);
                    try {
                        int responseCode = httpURLConnection.getResponseCode();
                        if (200 > responseCode || responseCode >= 300) {
                            httpURLConnection.getResponseCode();
                            return null;
                        }
                        long contentLengthLong = httpURLConnection.getContentLengthLong();
                        InputStream inputStream = httpURLConnection.getInputStream();
                        ?? r0 = (u02) this.V;
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                byte[] bArr = new byte[65536];
                                int i4 = -1;
                                long j = 0;
                                while (true) {
                                    int i5 = inputStream.read(bArr);
                                    if (i5 == -1) {
                                        fileOutputStream.close();
                                        inputStream.close();
                                        try {
                                            httpURLConnection.disconnect();
                                            break;
                                        } catch (Throwable th8) {
                                            o56.a(th8);
                                        }
                                        return file;
                                    }
                                    fileOutputStream.write(bArr, i2, i5);
                                    j += (long) i5;
                                    if (contentLengthLong > 0 && (i = (int) ((((long) 100) * j) / contentLengthLong)) != i4) {
                                        r0.invoke(new Integer(i));
                                        i4 = i;
                                    }
                                    i2 = 0;
                                    try {
                                        throw th;
                                    } catch (Throwable th9) {
                                        s66.a(inputStream, th);
                                        throw th9;
                                    }
                                }
                            } catch (Throwable th10) {
                                try {
                                    throw th10;
                                } catch (Throwable th11) {
                                    s66.a(fileOutputStream, th10);
                                    throw th11;
                                }
                            }
                        } catch (Throwable th12) {
                            throw th12;
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        th.getMessage();
                        if (httpURLConnection != null) {
                            break;
                        }
                        return null;
                    }
                } catch (Throwable th14) {
                    th = th14;
                    httpURLConnection = null;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public mp(Context context, String str, df1 df1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 7;
        this.U = context;
        this.S = str;
        this.V = (u02) df1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mp(String str, Object obj, Object obj2, Object obj3, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.S = str;
        this.T = obj;
        this.U = obj2;
        this.V = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp(String str, String str2, wh3 wh3Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 6;
        jc4 jc4Var = jc4.a;
        this.S = str;
        this.T = str2;
        this.V = wh3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp(BrowseActivity browseActivity, String str, List list, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 4;
        this.U = browseActivity;
        this.S = str;
        this.V = list;
    }
}

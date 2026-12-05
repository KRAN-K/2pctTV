package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pp extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public /* synthetic */ Object S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public pp(ce0 ce0Var, bf1 bf1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 5;
        this.T = ce0Var;
        this.U = (u02) bf1Var;
    }

    public static final String d(Context context, String str) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open("plugins/".concat(str));
        xv1.e(inputStreamOpen, "open(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, u80.a), 8192);
        try {
            String strC = x86.c(bufferedReader);
            bufferedReader.close();
            return strC;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(bufferedReader, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [bf1, u02] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new pp((String) this.S, (String) this.T, (Integer) this.U, qj0Var, 0);
            case 1:
                return new pp((BrowseActivity) this.T, (String) this.S, (Bitmap) this.U, qj0Var);
            case 2:
                pp ppVar = new pp((PlayerActivity) this.T, (StreamSource) this.U, qj0Var, 2);
                ppVar.S = obj;
                return ppVar;
            case 3:
                pp ppVar2 = new pp((PlayerActivity) this.U, (String) this.S, qj0Var);
                ppVar2.T = obj;
                return ppVar2;
            case 4:
                pp ppVar3 = new pp((Context) this.T, (ce0) this.U, qj0Var, 4);
                ppVar3.S = obj;
                return ppVar3;
            case 5:
                pp ppVar4 = new pp((ce0) this.T, (bf1) this.U, qj0Var);
                ppVar4.S = obj;
                return ppVar4;
            case 6:
                pp ppVar5 = new pp((String) this.S, (StreamSource) this.U, qj0Var);
                ppVar5.T = obj;
                return ppVar5;
            case 7:
                return new pp((ArrayList) this.U, (String) this.S, (String) this.T, qj0Var);
            default:
                return new pp((rf1) this.S, (Context) this.T, (o42) this.U, qj0Var, 8);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((pp) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 1:
                pp ppVar = (pp) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                ppVar.invokeSuspend(pu4Var);
                return pu4Var;
            case 2:
                return ((pp) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 3:
                pp ppVar2 = (pp) create(sk0Var, qj0Var);
                pu4 pu4Var2 = pu4.a;
                ppVar2.invokeSuspend(pu4Var2);
                return pu4Var2;
            case 4:
                return ((pp) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 5:
                pp ppVar3 = (pp) create(sk0Var, qj0Var);
                pu4 pu4Var3 = pu4.a;
                ppVar3.invokeSuspend(pu4Var3);
                return pu4Var3;
            case 6:
                return ((pp) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 7:
                return ((pp) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            default:
                pp ppVar4 = (pp) create(sk0Var, qj0Var);
                pu4 pu4Var4 = pu4.a;
                ppVar4.invokeSuspend(pu4Var4);
                return pu4Var4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v60, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.Map] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        String strS;
        String str;
        String str2;
        String str3;
        String strConcat;
        String title;
        String title2;
        Object objA2;
        Object objA3;
        Object objA4;
        int i = 1;
        int i2 = 0;
        Object[] objArr = 0;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                cr crVar = cr.a;
                String str4 = (String) this.S;
                tw1 tw1Var = new tw1();
                String str5 = (String) this.T;
                Integer num = (Integer) this.U;
                tw1Var.y(str5, "code");
                if (num != null) {
                    tw1Var.y(num, "evict");
                }
                return new em3(cr.g("/api/auth/pair/approve", str4, tw1Var, o.j0));
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                ((BrowseActivity) this.T).I0.put((String) this.S, (Bitmap) this.U);
                return pu4.a;
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                PlayerActivity playerActivity = (PlayerActivity) this.T;
                StreamSource streamSource = (StreamSource) this.U;
                try {
                    mi3 mi3Var = PlayerActivity.b9;
                    objA = playerActivity.a1(streamSource);
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                StreamSource streamSource2 = (StreamSource) objA;
                if (streamSource2 == null) {
                    return null;
                }
                playerActivity.a9.add(streamSource2.getUrl());
                return streamSource2;
            case 3:
                PlayerActivity playerActivity2 = (PlayerActivity) this.U;
                ?? r6 = playerActivity2.R5;
                String str6 = "/sublanguageid-";
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                try {
                    MovieInfo movieInfo = playerActivity2.c3;
                    if (movieInfo == null || (strS = movieInfo.getImdbId()) == null || c24.J(strS) || strS.equals("_")) {
                        strS = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    String str7 = playerActivity2.U5;
                    String str8 = str7 != null ? (String) r6.get(str7) : null;
                    String str9 = str8 == null ? "all" : str8;
                    if (strS == null || c24.J(strS)) {
                        str = "https://api.subdl.com/api/v1/subtitles?film_name=";
                        str2 = "https://api.subdl.com/api/v1/subtitles?imdb_id=";
                        str3 = "https://rest.opensubtitles.org/search/imdbid-";
                        str6 = "/sublanguageid-";
                    } else {
                        str = "https://api.subdl.com/api/v1/subtitles?film_name=";
                        String strConcat2 = k24.u(strS, "tt", false) ? strS : "tt".concat(strS);
                        str2 = "https://api.subdl.com/api/v1/subtitles?imdb_id=";
                        StringBuilder sb = new StringBuilder("https://www.opensubtitles.org/en/search/sublanguageid-");
                        sb.append(str9);
                        str3 = "https://rest.opensubtitles.org/search/imdbid-";
                        sb.append("/imdbid-");
                        sb.append(strConcat2);
                        String string = sb.toString();
                        MovieInfo movieInfo2 = playerActivity2.c3;
                        if (movieInfo2 != null && xv1.a(movieInfo2.getType(), "tv") && movieInfo2.getSeason() != null && movieInfo2.getEpisode() != null) {
                            string = ((Object) string) + "/season-" + movieInfo2.getSeason() + "/episode-" + movieInfo2.getEpisode();
                        }
                        String strH = PlayerActivity.H(playerActivity2, ((Object) string) + "/xml");
                        if (strH != null) {
                            arrayList.addAll(PlayerActivity.V(playerActivity2, strH));
                        }
                    }
                    String strH2 = PlayerActivity.H(playerActivity2, "https://www.opensubtitles.org/en/search/sublanguageid-" + str9 + "/moviename-" + URLEncoder.encode((String) this.S, "UTF-8") + "/xml");
                    if (strH2 != null) {
                        arrayList.addAll(PlayerActivity.V(playerActivity2, strH2));
                    }
                    MovieInfo movieInfo3 = playerActivity2.c3;
                    if (xv1.a(movieInfo3 != null ? movieInfo3.getType() : null, "tv")) {
                        MovieInfo movieInfo4 = playerActivity2.c3;
                        if (movieInfo4 == null || (title2 = movieInfo4.getTitle()) == null) {
                            title2 = "";
                        }
                        if (!c24.J(title2)) {
                            String strH3 = PlayerActivity.H(playerActivity2, "https://www.opensubtitles.org/en/search/sublanguageid-" + str9 + "/moviename-" + URLEncoder.encode(title2, "UTF-8") + "/xml");
                            if (strH3 != null) {
                                arrayList.addAll(PlayerActivity.V(playerActivity2, strH3));
                            }
                        }
                    }
                    if (strS != null && !c24.J(strS)) {
                        ArrayList arrayListM1 = playerActivity2.M1(str3 + c24.O(7, c24.S(strS, "tt")) + (str8 != null ? str6.concat(str8) : ""));
                        if (arrayListM1 != null) {
                            arrayList.addAll(arrayListM1);
                        }
                    }
                    if (strS == null) {
                        strS = null;
                    } else if (k24.u(strS, "tt", false)) {
                        strS = c24.S(strS, "tt");
                    }
                    MovieInfo movieInfo5 = playerActivity2.c3;
                    String strEncode = (movieInfo5 == null || (title = movieInfo5.getTitle()) == null) ? null : URLEncoder.encode(title, "UTF-8");
                    if (strS != null) {
                        strConcat = str2.concat(strS);
                    } else {
                        strConcat = strEncode != null ? str.concat(strEncode) : null;
                    }
                    if (strConcat != null) {
                        ArrayList arrayListN1 = PlayerActivity.N1(strConcat + "&languages=" + (str7 == null ? ic0.a0(r6.keySet(), ",", null, null, null, 62) : str7));
                        String strA0 = ic0.a0(ic0.O(jc0.v(PlayerActivity.x2(playerActivity2.u1()), TranslateLanguage.ENGLISH)), ",", null, null, null, 62);
                        if (arrayListN1 == null || arrayListN1.isEmpty()) {
                            arrayListN1 = PlayerActivity.N1(strConcat + "&languages=" + strA0);
                        }
                        if (arrayListN1 != null) {
                            arrayList.addAll(arrayListN1);
                        }
                    }
                    playerActivity2.runOnUiThread(new p7(playerActivity2, arrayList, str7, str8, 14));
                    break;
                } catch (Exception e) {
                    Log.e("PlayerActivity", "Subtitle error: " + e.getMessage());
                    playerActivity2.runOnUiThread(new vz2(19, playerActivity2));
                }
                return pu4.a;
            case 4:
                tk0 tk0Var5 = tk0.R;
                o56.d(obj);
                Context context = (Context) this.T;
                ce0 ce0Var = (ce0) this.U;
                try {
                    Context applicationContext = context.getApplicationContext();
                    String str10 = "<!doctype html><html><head><meta charset=utf-8></head><body><script>" + d(applicationContext, "crypto-js.js") + "</script><script>" + d(applicationContext, "cheerio-lite.js") + "</script><script>" + d(applicationContext, "runtime.js") + "</script></body></html>";
                    WebView webView = new WebView(applicationContext);
                    WebSettings settings = webView.getSettings();
                    settings.setJavaScriptEnabled(true);
                    settings.setAllowFileAccess(false);
                    settings.setAllowContentAccess(false);
                    settings.setDomStorageEnabled(false);
                    settings.setDatabaseEnabled(false);
                    settings.setGeolocationEnabled(false);
                    settings.setCacheMode(2);
                    settings.setJavaScriptCanOpenWindowsAutomatically(false);
                    settings.setSupportMultipleWindows(false);
                    webView.setWebViewClient(new u7(str10, ce0Var, i));
                    webView.addJavascriptInterface(new s73(), "CBNative");
                    webView.loadUrl("https://appassets.androidplatform.net/clipbox-plugins.html");
                    y73 y73Var = y73.a;
                    y73.d = webView;
                    objA2 = pu4.a;
                    break;
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                ce0 ce0Var2 = (ce0) this.U;
                if (em3.a(objA2) != null) {
                    ce0Var2.c0(Boolean.FALSE);
                }
                return new em3(objA2);
            case 5:
                tk0 tk0Var6 = tk0.R;
                o56.d(obj);
                ce0 ce0Var3 = (ce0) this.T;
                try {
                    objA3 = ((u02) this.U).invoke();
                    break;
                } catch (Throwable th3) {
                    objA3 = o56.a(th3);
                }
                ce0Var3.c0(objA3 instanceof dm3 ? null : objA3);
                return pu4.a;
            case 6:
                tk0 tk0Var7 = tk0.R;
                o56.d(obj);
                String str11 = (String) this.S;
                StreamSource streamSource3 = (StreamSource) this.U;
                try {
                    d14 d14Var = d14.a;
                    objA4 = d14.c(str11, streamSource3);
                    break;
                } catch (Throwable th4) {
                    objA4 = o56.a(th4);
                }
                if (objA4 instanceof dm3) {
                    return null;
                }
                return objA4;
            case 7:
                tk0 tk0Var8 = tk0.R;
                o56.d(obj);
                ArrayList arrayList2 = (ArrayList) this.U;
                eu1 eu1VarD0 = ic0.D0(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                Iterator it = eu1VarD0.iterator();
                while (true) {
                    ez0 ez0Var = (ez0) it;
                    if (!ez0Var.S.hasNext()) {
                        if (arrayList3.isEmpty()) {
                            return arrayList2;
                        }
                        i44 i44Var = i44.a;
                        ArrayList arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList3.get(i3);
                            i3++;
                            arrayList4.add((String) ((du1) obj2).b);
                        }
                        List listB = i44.b((String) this.S, (String) this.T, arrayList4);
                        if (listB == null || listB.size() != arrayList3.size()) {
                            return null;
                        }
                        ArrayList arrayListY0 = ic0.y0(arrayList2);
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            arrayListY0.set(((du1) it2.next()).a, listB.get(i2));
                            i2++;
                        }
                        return arrayListY0;
                    }
                    Object next = ez0Var.next();
                    if (!c24.J((CharSequence) ((du1) next).b)) {
                        arrayList3.add(next);
                    }
                }
                break;
            default:
                tk0 tk0Var9 = tk0.R;
                o56.d(obj);
                x64 x64Var = x64.a;
                rf1 rf1Var = (rf1) this.S;
                Context context2 = (Context) this.T;
                o42 o42Var = (o42) this.U;
                x64.f = true;
                try {
                    rf1Var.invoke(context2, o42Var.a);
                    Object[] objArr2 = objArr == true ? 1 : 0;
                    return pu4.a;
                } finally {
                    x64.f = false;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pp(Context context, Object obj, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = context;
        this.U = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pp(Object obj, Object obj2, Object obj3, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp(String str, StreamSource streamSource, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 6;
        this.S = str;
        this.U = streamSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp(ArrayList arrayList, String str, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 7;
        this.U = arrayList;
        this.S = str;
        this.T = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp(BrowseActivity browseActivity, String str, Bitmap bitmap, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 1;
        this.T = browseActivity;
        this.S = str;
        this.U = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp(PlayerActivity playerActivity, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 3;
        this.U = playerActivity;
        this.S = str;
    }
}

package defpackage;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import com.google.ads.interactivemedia.v3.impl.data.zzck;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import fi.iki.elonen.NanoHTTPD;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.push.PushSyncWorker;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.scraper.Subtitle;
import org.clipbox.player.subtitle.WhisperNative;
import org.clipbox.player.tv.TvSearchActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zm extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public /* synthetic */ Object S;
    public /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm(Context context, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 13;
        this.S = context;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new zm((Context) this.S, (Uri) this.T, qj0Var, 0);
            case 1:
                return new zm((String) this.S, (List) this.T, qj0Var, 1);
            case 2:
                return new zm((Set) this.S, (String) this.T, qj0Var, 2);
            case 3:
                return new zm((String) this.S, (tw1) this.T, qj0Var, 3);
            case 4:
                zm zmVar = new zm((ClipBoxApplication) this.T, qj0Var, 4);
                zmVar.S = obj;
                return zmVar;
            case 5:
                zm zmVar2 = new zm((ud3) this.T, qj0Var, 5);
                zmVar2.S = obj;
                return zmVar2;
            case 6:
                zm zmVar3 = new zm((w22) this.T, qj0Var, 6);
                zmVar3.S = obj;
                return zmVar3;
            case 7:
                return new zm((df1) this.S, (k13) this.T, qj0Var, 7);
            case 8:
                return new zm((Subtitle) this.S, (PlayerActivity) this.T, qj0Var, 8);
            case 9:
                zm zmVar4 = new zm((PlayerActivity) this.T, qj0Var, 9);
                zmVar4.S = obj;
                return zmVar4;
            case 10:
                return new zm((k45) this.S, (PlayerActivity) this.T, qj0Var, 10);
            case 11:
                return new zm((PlayerActivity) this.S, (t73) this.T, qj0Var, 11);
            case 12:
                return new zm((ArrayList) this.S, (PlayerActivity) this.T, qj0Var, 12);
            case 13:
                zm zmVar5 = new zm((Context) this.S, qj0Var);
                zmVar5.T = obj;
                return zmVar5;
            case 14:
                return new zm((PushSyncWorker) this.S, (ko) this.T, qj0Var, 14);
            case 15:
                return new zm((y04) this.S, (StreamSource) this.T, qj0Var, 15);
            case 16:
                zm zmVar6 = new zm((File) this.T, qj0Var, 16);
                zmVar6.S = obj;
                return zmVar6;
            case 17:
                return new zm((Context) this.S, (tw1) this.T, qj0Var, 17);
            default:
                return new zm((TvSearchActivity) this.S, (List) this.T, qj0Var, 18);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.R) {
            case 0:
                return ((zm) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((zm) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((zm) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 3:
                return ((zm) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 4:
                zm zmVar = (zm) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var = pu4.a;
                zmVar.invokeSuspend(pu4Var);
                return pu4Var;
            case 5:
                return ((zm) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 6:
                zm zmVar2 = (zm) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var2 = pu4.a;
                zmVar2.invokeSuspend(pu4Var2);
                return pu4Var2;
            case 7:
                return ((zm) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 8:
                zm zmVar3 = (zm) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var3 = pu4.a;
                zmVar3.invokeSuspend(pu4Var3);
                return pu4Var3;
            case 9:
                zm zmVar4 = (zm) create((List) obj, (qj0) obj2);
                pu4 pu4Var4 = pu4.a;
                zmVar4.invokeSuspend(pu4Var4);
                return pu4Var4;
            case 10:
                return ((zm) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 11:
                return ((zm) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 12:
                zm zmVar5 = (zm) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var5 = pu4.a;
                zmVar5.invokeSuspend(pu4Var5);
                return pu4Var5;
            case 13:
                zm zmVar6 = (zm) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var6 = pu4.a;
                zmVar6.invokeSuspend(pu4Var6);
                return pu4Var6;
            case 14:
                return ((zm) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 15:
                return ((zm) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 16:
                return ((zm) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 17:
                zm zmVar7 = (zm) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var7 = pu4.a;
                zmVar7.invokeSuspend(pu4Var7);
                return pu4Var7;
            default:
                zm zmVar8 = (zm) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var8 = pu4.a;
                zmVar8.invokeSuspend(pu4Var8);
                return pu4Var8;
        }
    }

    /* JADX WARN: Type inference failed for: r2v70, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v70, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v73, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        int i2;
        Object objA;
        rx rxVarN;
        Object objA2;
        Bitmap bitmap;
        Object objA3;
        ?? r3;
        int i3 = this.R;
        String str = "";
        pu4 pu4Var = pu4.a;
        Boolean bool = null;
        string = null;
        String string = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        switch (i3) {
            case 0:
                Uri uri = (Uri) this.T;
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                try {
                    ContentResolver contentResolver = ((Context) this.S).getContentResolver();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                            inputStreamOpenInputStream.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                s66.a(inputStreamOpenInputStream, th);
                                throw th2;
                            }
                        }
                    }
                    int iMin = Math.min(options.outWidth, options.outHeight);
                    if (iMin > 512) {
                        i = 1;
                        while ((iMin / 2) / i >= 512) {
                            i *= 2;
                        }
                    } else {
                        i = 1;
                    }
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = i;
                    InputStream inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream2 == null) {
                        return null;
                    }
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options2);
                        inputStreamOpenInputStream2.close();
                        if (bitmapDecodeStream == null) {
                            return null;
                        }
                        int iMin2 = Math.min(bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, (bitmapDecodeStream.getWidth() - iMin2) / 2, (bitmapDecodeStream.getHeight() - iMin2) / 2, iMin2, iMin2);
                        xv1.e(bitmapCreateBitmap, "createBitmap(...)");
                        if (iMin2 > 512) {
                            bitmapCreateBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, 512, 512, true);
                        }
                        xv1.c(bitmapCreateBitmap);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        int i4 = 85;
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                        while (byteArrayOutputStream.size() > 70000 && i4 > 20) {
                            i4 -= 10;
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
                        }
                        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            s66.a(inputStreamOpenInputStream2, th3);
                            throw th4;
                        }
                    }
                } catch (Exception unused) {
                    return null;
                }
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                rw1 rw1Var = new rw1();
                for (b35 b35Var : (List) this.T) {
                    tw1 tw1Var = new tw1();
                    tw1Var.y(Integer.valueOf(b35Var.a), TranslateLanguage.INDONESIAN);
                    tw1Var.y(b35Var.b, "type");
                    tw1Var.y(b35Var.c, "title");
                    String str2 = b35Var.d;
                    if (str2 == null) {
                        str2 = "";
                    }
                    tw1Var.y(str2, "posterPath");
                    tw1Var.y(b35Var.f, TMDb3.Params.Key.YEAR);
                    tw1Var.y(Long.valueOf(b35Var.g / ((long) 1000)), "watchedAt");
                    rw1Var.put(tw1Var);
                }
                cr crVar = cr.a;
                String str3 = (String) this.S;
                tw1 tw1Var2 = new tw1();
                tw1Var2.y(rw1Var, "items");
                return new em3(cr.g("/api/sync/history", str3, tw1Var2, fq.T));
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                rw1 rw1Var2 = new rw1();
                for (String str4 : (Set) this.S) {
                    Integer numK = j24.k(c24.j0(str4, '_'));
                    if (numK != null) {
                        tw1 tw1Var3 = new tw1();
                        tw1Var3.y(numK, TranslateLanguage.INDONESIAN);
                        tw1Var3.y(c24.e0(str4, '_', ""), "type");
                        rw1Var2.put(tw1Var3);
                    }
                }
                cr crVar2 = cr.a;
                String str5 = (String) this.T;
                tw1 tw1Var4 = new tw1();
                tw1Var4.y(rw1Var2, "items");
                return new em3(cr.g("/api/sync/history/removals", str5, tw1Var4, fq.V));
            case 3:
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                cr crVar3 = cr.a;
                String str6 = (String) this.S;
                tw1 tw1Var5 = new tw1();
                tw1Var5.y(((tw1) this.T).toString(), "data");
                return new em3(cr.g("/api/sync/settings", str6, tw1Var5, fq.Y));
            case 4:
                tk0 tk0Var5 = tk0.R;
                o56.d(obj);
                ClipBoxApplication clipBoxApplication = (ClipBoxApplication) this.T;
                try {
                    j93 j93Var = j93.a;
                    j93.s(clipBoxApplication);
                    break;
                } catch (Throwable th5) {
                    o56.a(th5);
                }
                return pu4Var;
            case 5:
                tk0 tk0Var6 = tk0.R;
                o56.d(obj);
                kk0 kk0VarG = ((sk0) this.S).g();
                ud3 ud3Var = (ud3) this.T;
                try {
                    dx1 dx1Var = (dx1) kk0VarG.K(df6.Y);
                    if (dx1Var == null) {
                        throw new IllegalStateException(("Current context doesn't contain Job in it: " + kk0VarG).toString());
                    }
                    ab4 ab4Var = new ab4(dx1Var);
                    ab4Var.S = dx1Var instanceof nx1 ? ((nx1) dx1Var).P(true, true, ab4Var) : dx1Var.v(true, true, new n(1, ab4Var, sv1.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 10));
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ab4.T;
                    while (true) {
                        int i5 = atomicIntegerFieldUpdater.get(ab4Var);
                        if (i5 == 0) {
                            i2 = atomicIntegerFieldUpdater.compareAndSet(ab4Var, i5, 0) ? 2 : 2;
                        } else if (i5 != i2 && i5 != 3) {
                            ab4.c(i5);
                            throw null;
                        }
                    }
                    try {
                        return ud3Var.invoke();
                    } finally {
                        ab4Var.a();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 6:
                tk0 tk0Var7 = tk0.R;
                o56.d(obj);
                sk0 sk0Var = (sk0) this.S;
                w22 w22Var = (w22) this.T;
                f32 f32Var = w22Var.R;
                if (f32Var.d.compareTo(r22.S) >= 0) {
                    f32Var.a(w22Var);
                } else {
                    dx1 dx1Var2 = (dx1) sk0Var.g().K(df6.Y);
                    if (dx1Var2 != null) {
                        dx1Var2.d(null);
                    }
                }
                return pu4Var;
            case 7:
                tk0 tk0Var8 = tk0.R;
                o56.d(obj);
                return ((df1) this.S).invoke(((k13) this.T).a.a);
            case 8:
                tk0 tk0Var9 = tk0.R;
                o56.d(obj);
                Subtitle subtitle = (Subtitle) this.S;
                String language = subtitle.getLanguage();
                String label = subtitle.getLabel();
                if (label == null) {
                    label = zzck.UNKNOWN_CONTENT_TYPE;
                }
                PlayerActivity playerActivity = (PlayerActivity) this.T;
                String url = subtitle.getUrl();
                mi3 mi3Var = PlayerActivity.b9;
                playerActivity.D2(url, language, label);
                return pu4Var;
            case 9:
                tk0 tk0Var10 = tk0.R;
                o56.d(obj);
                ((PlayerActivity) this.T).t6 = ic0.w0((List) this.S);
                return pu4Var;
            case 10:
                tk0 tk0Var11 = tk0.R;
                o56.d(obj);
                k45 k45Var = (k45) this.S;
                PlayerActivity playerActivity2 = (PlayerActivity) this.T;
                k45Var.getClass();
                String absolutePath = k45.b(playerActivity2).getAbsolutePath();
                xv1.e(absolutePath, "getAbsolutePath(...)");
                WhisperNative whisperNative = WhisperNative.a;
                if (!((Boolean) WhisperNative.b.getValue()).booleanValue()) {
                    return null;
                }
                try {
                    objA = Long.valueOf(WhisperNative.a.nativeInit(absolutePath));
                    break;
                } catch (Throwable th6) {
                    objA = o56.a(th6);
                }
                Throwable thA = em3.a(objA);
                Object obj2 = objA;
                if (thA != null) {
                    obj2 = 0L;
                }
                long jLongValue = ((Number) obj2).longValue();
                if (jLongValue == 0) {
                    return null;
                }
                l45 l45Var = new l45();
                l45Var.R = jLongValue;
                return l45Var;
            case 11:
                tk0 tk0Var12 = tk0.R;
                o56.d(obj);
                PlayerActivity playerActivity3 = (PlayerActivity) this.S;
                StreamSource streamSource = ((t73) this.T).c;
                mi3 mi3Var2 = PlayerActivity.b9;
                ck3 ck3Var = new ck3();
                ck3Var.h(streamSource.getUrl());
                ck3Var.d("Range", "bytes=0-4095");
                Set<String> setKeySet = streamSource.getHeaders().keySet();
                if (setKeySet == null || !setKeySet.isEmpty()) {
                    Iterator<T> it = setKeySet.iterator();
                    do {
                        if (!it.hasNext()) {
                            ck3Var.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                        }
                    } while (!k24.n((String) it.next(), "User-Agent"));
                } else {
                    ck3Var.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                }
                for (Map.Entry<String, String> entry : streamSource.getHeaders().entrySet()) {
                    try {
                        ck3Var.d(entry.getKey(), entry.getValue());
                    } catch (Throwable th7) {
                        o56.a(th7);
                    }
                }
                ul3 ul3VarG = ((ut2) playerActivity3.W0.getValue()).b(ck3Var.b()).g();
                try {
                    int i6 = ul3VarG.U;
                    if (i6 == 416) {
                        ul3VarG.close();
                    } else if (400 <= i6 && i6 < 600) {
                        bool = Boolean.FALSE;
                        ul3VarG.close();
                    } else if (ul3VarG.f()) {
                        String strD = ul3VarG.W.d("Content-Type");
                        if (strD == null) {
                            strD = null;
                        }
                        if (strD != null) {
                            str = strD;
                        }
                        String lowerCase = str.toLowerCase(Locale.ROOT);
                        xv1.e(lowerCase, "toLowerCase(...)");
                        wl3 wl3Var = ul3VarG.X;
                        if (wl3Var == null || (rxVarN = wl3Var.n()) == null) {
                            ul3VarG.close();
                        } else {
                            rxVarN.F(4096L);
                            byte[] bArrJ = rxVarN.b().U((int) Math.min(4096L, rxVarN.b().S)).j();
                            int iMin3 = Math.min(bArrJ.length, 512);
                            Charset charset = u80.e;
                            String strU0 = c24.u0(new String(bArrJ, 0, iMin3, charset), 65279, ' ', '\n', '\r', '\t');
                            if (k24.u(strU0, "#EXTM3U", false)) {
                                bool = Boolean.TRUE;
                            } else if (k24.u(strU0, "<?xml", false) && c24.w(strU0, "<MPD", false)) {
                                bool = Boolean.TRUE;
                            } else if (k24.u(strU0, "<", false) || c24.w(lowerCase, NanoHTTPD.MIME_HTML, false) || c24.w(lowerCase, "json", false) || k24.u(strU0, "{", false)) {
                                bool = Boolean.FALSE;
                            } else if (k24.u(lowerCase, "video/", false) || k24.u(lowerCase, "audio/", false) || c24.w(lowerCase, "mpegurl", false) || c24.w(lowerCase, "dash+xml", false)) {
                                bool = Boolean.TRUE;
                            } else if (bArrJ.length >= 8 && new String(bArrJ, 4, 4, charset).equals("ftyp")) {
                                bool = Boolean.TRUE;
                            } else if (bArrJ.length >= 4 && bArrJ[0] == 26 && bArrJ[1] == 69 && bArrJ[2] == -33 && bArrJ[3] == -93) {
                                bool = Boolean.TRUE;
                            } else if (bArrJ.length != 0 && bArrJ[0] == 71) {
                                bool = Boolean.TRUE;
                            } else if (!c24.w(lowerCase, "octet-stream", false)) {
                                c24.w(lowerCase, "binary", false);
                            }
                            ul3VarG.close();
                        }
                    } else {
                        ul3VarG.close();
                    }
                    return bool;
                } catch (Throwable th8) {
                    try {
                        throw th8;
                    } catch (Throwable th9) {
                        s66.a(ul3VarG, th8);
                        throw th9;
                    }
                }
            case 12:
                PlayerActivity playerActivity4 = (PlayerActivity) this.T;
                tk0 tk0Var13 = tk0.R;
                o56.d(obj);
                ArrayList arrayList = (ArrayList) this.S;
                if (arrayList.isEmpty()) {
                    String string2 = playerActivity4.getString(R.string.subtitle_import_none);
                    xv1.e(string2, "getString(...)");
                    df6.p(playerActivity4, string2, false);
                } else {
                    ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList.get(i7);
                        i7++;
                        arrayList2.add((String) ((qw2) obj3).R);
                    }
                    k9 k9VarM = new j9(playerActivity4).setTitle(playerActivity4.getString(R.string.subtitle_import_picker_title)).b((String[]) arrayList2.toArray(new String[0]), new xz2(playerActivity4, arrayList)).setNegativeButton(android.R.string.cancel, null).m();
                    int i8 = gv0.a;
                    gv0.b(k9VarM);
                }
                return pu4Var;
            case 13:
                tk0 tk0Var14 = tk0.R;
                o56.d(obj);
                Context context = (Context) this.S;
                try {
                    df6.o(context, R.string.profile_gone, true);
                    break;
                } catch (Throwable th10) {
                    o56.a(th10);
                }
                ic3 ic3Var = ic3.a;
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                if (launchIntentForPackage != null || (launchIntentForPackage = context.getPackageManager().getLeanbackLaunchIntentForPackage(context.getPackageName())) != null) {
                    if (context instanceof Activity) {
                        try {
                            Activity activity = (Activity) context;
                            launchIntentForPackage.setFlags(launchIntentForPackage.getFlags() & (-268468225));
                            activity.startActivity(launchIntentForPackage);
                            activity.finishAffinity();
                        } catch (Throwable th11) {
                            o56.a(th11);
                        }
                    } else {
                        launchIntentForPackage.addFlags(268468224);
                        try {
                            context.startActivity(launchIntentForPackage);
                        } catch (Throwable th12) {
                            o56.a(th12);
                        }
                    }
                    break;
                }
                return pu4Var;
            case 14:
                tk0 tk0Var15 = tk0.R;
                o56.d(obj);
                PushSyncWorker pushSyncWorker = (PushSyncWorker) this.S;
                String str7 = ((ko) this.T).d;
                pushSyncWorker.getClass();
                try {
                    tt2 tt2Var = new tt2();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    tt2Var.b(10L, timeUnit);
                    tt2Var.e(15L, timeUnit);
                    ut2 ut2Var = new ut2(tt2Var);
                    ck3 ck3Var2 = new ck3();
                    ck3Var2.h(str7);
                    ul3 ul3VarG2 = ut2Var.b(ck3Var2.b()).g();
                    try {
                        wl3 wl3Var2 = ul3VarG2.X;
                        if (wl3Var2 != null) {
                            InputStream inputStreamA = wl3Var2.a();
                            try {
                                Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStreamA);
                                inputStreamA.close();
                                bitmap = bitmapDecodeStream2;
                            } catch (Throwable th13) {
                                try {
                                    throw th13;
                                } catch (Throwable th14) {
                                    s66.a(inputStreamA, th13);
                                    throw th14;
                                }
                            }
                        } else {
                            bitmap = null;
                        }
                        ul3VarG2.close();
                        objA2 = bitmap;
                        return (Bitmap) (objA2 instanceof dm3 ? null : objA2);
                    } catch (Throwable th15) {
                        try {
                            throw th15;
                        } catch (Throwable th16) {
                            s66.a(ul3VarG2, th15);
                            throw th16;
                        }
                    }
                } catch (Throwable th17) {
                    objA2 = o56.a(th17);
                }
                break;
            case 15:
                tk0 tk0Var16 = tk0.R;
                o56.d(obj);
                d14 d14Var = d14.a;
                return d14.c(((y04) this.S).b, (StreamSource) this.T);
            case 16:
                tk0 tk0Var17 = tk0.R;
                o56.d(obj);
                try {
                    objA3 = d14.b((File) this.T);
                    break;
                } catch (Throwable th18) {
                    objA3 = o56.a(th18);
                }
                if (objA3 instanceof dm3) {
                    return null;
                }
                return objA3;
            case 17:
                tk0 tk0Var18 = tk0.R;
                o56.d(obj);
                j93 j93Var2 = j93.a;
                Context context2 = (Context) this.S;
                SharedPreferences.Editor editorEdit = j93.v(context2).edit();
                tw1 tw1Var6 = (tw1) this.T;
                Iterator itN = tw1Var6.n();
                while (itN.hasNext()) {
                    String str8 = (String) itN.next();
                    x64 x64Var = x64.a;
                    xv1.c(str8);
                    if (x64.n(str8) && !x64.d.contains(str8)) {
                        Object objB = tw1Var6.b(str8);
                        j93 j93Var3 = j93.a;
                        Object obj4 = j93.v(context2).getAll().get(str8);
                        if (objB instanceof Boolean) {
                            editorEdit.putBoolean(str8, ((Boolean) objB).booleanValue());
                        } else if (objB instanceof String) {
                            editorEdit.putString(str8, (String) objB);
                        } else if (objB instanceof Number) {
                            if (obj4 instanceof Float) {
                                editorEdit.putFloat(str8, ((Number) objB).floatValue());
                            } else if (obj4 instanceof Long) {
                                editorEdit.putLong(str8, ((Number) objB).longValue());
                            } else if (obj4 instanceof Integer) {
                                editorEdit.putInt(str8, ((Number) objB).intValue());
                            } else if (str8.equals("subtitle_scale") || k24.u(str8, "wprog_", false)) {
                                editorEdit.putFloat(str8, ((Number) objB).floatValue());
                            } else {
                                Number number = (Number) objB;
                                if (number.doubleValue() != Math.floor(number.doubleValue())) {
                                    editorEdit.putFloat(str8, number.floatValue());
                                } else if (number.longValue() > 2147483647L || number.longValue() < -2147483648L) {
                                    editorEdit.putLong(str8, number.longValue());
                                } else {
                                    editorEdit.putInt(str8, number.intValue());
                                }
                            }
                        }
                    }
                }
                editorEdit.apply();
                return pu4Var;
            default:
                tk0 tk0Var19 = tk0.R;
                o56.d(obj);
                TvSearchActivity tvSearchActivity = (TvSearchActivity) this.S;
                String str9 = tvSearchActivity.r1;
                if (str9 == null || ((r3 = tvSearchActivity.w1) != 0 && r3.isEmpty())) {
                    str9 = null;
                } else {
                    Iterator it2 = r3.iterator();
                    do {
                        if (!it2.hasNext()) {
                            str9 = null;
                        }
                    } while (!k24.n(((TmdbMovie) it2.next()).getTitle(), str9));
                }
                if (str9 != null && !tvSearchActivity.w1.isEmpty()) {
                    string = tvSearchActivity.getString(R.string.tv_search_corrected_fmt, str9);
                }
                tvSearchActivity.R0(string);
                tvSearchActivity.z0(!tvSearchActivity.w1.isEmpty());
                if (tvSearchActivity.u1 && !((List) this.T).isEmpty()) {
                    tvSearchActivity.u1 = false;
                    tvSearchActivity.N(0);
                }
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zm(Object obj, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zm(Object obj, Object obj2, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }
}

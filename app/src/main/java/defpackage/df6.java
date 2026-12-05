package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.method.LinkMovementMethod;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.tv.widget.MaxHeightScrollView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class df6 implements kg0, xj0, jk0, t35, kl3, aq5 {
    public static df6 S;
    public static volatile Map g0;
    public static Cipher i0;
    public final /* synthetic */ int R;
    public static final df6 T = new df6(1);
    public static final df6 U = new df6(2);
    public static final df6 V = new df6(3);
    public static final /* synthetic */ df6 W = new df6(4);
    public static final String[] X = new String[0];
    public static final /* synthetic */ df6 Y = new df6(7);
    public static final df6 Z = new df6(10);
    public static final df6 a0 = new df6(11);
    public static final df6 b0 = new df6(12);
    public static final df6 c0 = new df6(13);
    public static final df6 d0 = new df6(14);
    public static final df6 e0 = new df6(15);
    public static final df6 f0 = new df6(16);
    public static final df6 h0 = new df6(21);
    public static final Object j0 = new Object();
    public static final Object k0 = new Object();
    public static final /* synthetic */ df6 l0 = new df6(23);
    public static final df6 m0 = new df6(24);
    public static final df6 n0 = new df6(25);
    public static final df6 o0 = new df6(26);
    public static final df6 p0 = new df6(27);
    public static final df6 q0 = new df6(28);
    public static final df6 r0 = new df6(29);

    public /* synthetic */ df6(int i) {
        this.R = i;
    }

    public static byte[] A(byte[] bArr, String str) throws dl5 {
        byte[] bArrDoFinal;
        int length = bArr.length;
        try {
            byte[] bArrE = gi5.e(str, false);
            int length2 = bArrE.length;
            if (length2 <= 16) {
                throw new dl5();
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(bArrE);
            byteBufferAllocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[length2 - 16];
            byteBufferAllocate.get(bArr2);
            byteBufferAllocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (j0) {
                B().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                bArrDoFinal = B().doFinal(bArr3);
            }
            return bArrDoFinal;
        } catch (IllegalArgumentException e) {
            throw new dl5(e);
        } catch (InvalidAlgorithmParameterException e2) {
            throw new dl5(e2);
        } catch (InvalidKeyException e3) {
            throw new dl5(e3);
        } catch (NoSuchAlgorithmException e4) {
            throw new dl5(e4);
        } catch (BadPaddingException e5) {
            throw new dl5(e5);
        } catch (IllegalBlockSizeException e6) {
            throw new dl5(e6);
        } catch (NoSuchPaddingException e7) {
            throw new dl5(e7);
        }
    }

    public static final Cipher B() {
        Cipher cipher;
        synchronized (k0) {
            try {
                if (i0 == null) {
                    i0 = Cipher.getInstance("AES/CBC/PKCS5Padding");
                }
                cipher = i0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cipher;
    }

    public static final List a(long j, int i, int i2) {
        rw1 rw1VarS;
        tw1 tw1VarT;
        tw3 tw3Var;
        if (i2 > 0) {
            StringBuilder sbK = sc0.k(i, i2, "https://api.aniskip.com/v2/skip-times/", "/", "?types=op&types=ed&episodeLength=");
            sbK.append(j / ((long) 1000));
            String strH = h(sbK.toString());
            if (strH != null) {
                tw1 tw1Var = new tw1(strH);
                if (tw1Var.p("found", false) && (rw1VarS = tw1Var.s("results")) != null) {
                    ArrayList arrayList = new ArrayList(2);
                    int size = rw1VarS.R.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        tw1 tw1VarJ = rw1VarS.j(i3);
                        if (tw1VarJ != null && (tw1VarT = tw1VarJ.t("interval")) != null) {
                            double d = 1000;
                            long jQ = (long) (tw1VarT.q("startTime", -1.0d) * d);
                            long jQ2 = (long) (tw1VarT.q("endTime", -1.0d) * d);
                            if (jQ >= 0 && jQ2 > jQ) {
                                String strW = tw1VarJ.w("skipType", "");
                                if (xv1.a(strW, "op")) {
                                    tw3Var = tw3.R;
                                } else if (xv1.a(strW, "ed")) {
                                    tw3Var = tw3.T;
                                }
                                arrayList.add(new uw3(tw3Var, jQ, jQ2));
                            }
                        }
                    }
                    arrayList.size();
                    return arrayList;
                }
            }
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00fa  */
    public static final List c(int i, int i2, int i3, long j, String str) {
        long j2;
        long jU;
        long jU2;
        uw3 uw3Var;
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        if (i <= 0) {
            if (str != null && !c24.J(str) && k24.u(c24.p0(str).toString(), "tt", false)) {
                sb.append("imdb_id=");
                sb.append(c24.p0(str).toString());
            }
            return j21.R;
        }
        sb.append("tmdb_id=");
        sb.append(i);
        sb.append("&season=");
        sb.append(i2);
        sb.append("&episode=");
        sb.append(i3);
        long j3 = 0;
        if (j > 0) {
            sb.append("&duration_ms=");
            sb.append(j);
        }
        String strH = h("https://api.theintrodb.org/v3/media?" + ((Object) sb));
        if (strH != null) {
            tw1 tw1Var = new tw1(strH);
            ArrayList arrayList = new ArrayList(4);
            qw2 qw2Var = new qw2("intro", tw3.R);
            qw2 qw2Var2 = new qw2("recap", tw3.S);
            tw3 tw3Var = tw3.T;
            for (qw2 qw2Var3 : jc0.v(qw2Var, qw2Var2, new qw2("credits", tw3Var), new qw2("preview", tw3Var))) {
                String str2 = (String) qw2Var3.R;
                tw3 tw3Var2 = (tw3) qw2Var3.S;
                rw1 rw1VarS = tw1Var.s(str2);
                if (rw1VarS != null) {
                    int size = rw1VarS.R.size();
                    int i5 = i4;
                    while (i5 < size) {
                        tw1 tw1VarJ = rw1VarS.j(i5);
                        if (tw1VarJ == null) {
                            j2 = j3;
                            i5 = i5;
                        } else {
                            j2 = j3;
                            if ((l(tw1VarJ, "start_ms") && tw1VarJ.u(-1L, "start_ms") == j2 && tw3Var2 != tw3.R) || (l(tw1VarJ, "end_ms") && tw1VarJ.u(-1L, "end_ms") == j2)) {
                                uw3Var = null;
                            } else {
                                if (l(tw1VarJ, "start_ms")) {
                                    jU = tw1VarJ.u(-1L, "start_ms");
                                } else if (tw3Var2 == tw3.R) {
                                    jU = j2;
                                } else {
                                    uw3Var = null;
                                }
                                if (l(tw1VarJ, "end_ms")) {
                                    jU2 = tw1VarJ.u(-1L, "end_ms");
                                } else if (tw3Var2 != tw3.T || j <= 0) {
                                    uw3Var = null;
                                } else {
                                    jU2 = j;
                                }
                                if (jU < j2 || jU2 <= jU) {
                                    uw3Var = null;
                                } else {
                                    uw3Var = new uw3(tw3Var2, jU, jU2);
                                }
                            }
                            if (uw3Var != null) {
                                arrayList.add(uw3Var);
                            }
                        }
                        i5++;
                        i4 = 0;
                        j3 = j2;
                    }
                }
            }
            arrayList.size();
            return arrayList;
        }
        return j21.R;
    }

    public static final void d(MaxHeightScrollView maxHeightScrollView, TextView textView) {
        if (textView.getHeight() <= (maxHeightScrollView.getHeight() - maxHeightScrollView.getPaddingTop()) - maxHeightScrollView.getPaddingBottom()) {
            return;
        }
        maxHeightScrollView.setFocusable(true);
        maxHeightScrollView.setFocusableInTouchMode(false);
        boolean z = xn4.a;
        xn4.e(maxHeightScrollView, 8.0f);
    }

    public static /* synthetic */ Object f(int i, int i2, sj0 sj0Var, Context context) {
        if ((i2 & 4) != 0) {
            i = 20;
        }
        return b0.e(10, i, sj0Var, context);
    }

    public static String h(String str) {
        Object objA;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            xv1.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(6000);
            httpURLConnection.setReadTimeout(6000);
            httpURLConnection.setRequestProperty("User-Agent", "ClipBox/1.0");
            int responseCode = httpURLConnection.getResponseCode();
            if (200 > responseCode || responseCode >= 300) {
                httpURLConnection.disconnect();
                return null;
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            xv1.e(inputStream, "getInputStream(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, u80.a), 8192);
            try {
                objA = x86.c(bufferedReader);
                bufferedReader.close();
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objA = o56.a(th3);
        }
        return (String) (objA instanceof dm3 ? null : objA);
    }

    public static Map i(Context context) {
        Object objA;
        int iG;
        try {
            HashMap map = new HashMap(4400);
            InputStream inputStreamOpen = context.getAssets().open("anime_tmdb_mal.txt");
            xv1.e(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, u80.a), 8192);
            try {
                for (String str : new nh0(new zg(bufferedReader, 2))) {
                    if (str.length() != 0 && str.charAt(0) != '#' && (iG = c24.G(str, ':', 0, 6)) > 0) {
                        String strSubstring = str.substring(0, iG);
                        xv1.e(strSubstring, "substring(...)");
                        Integer numK = j24.k(strSubstring);
                        if (numK != null) {
                            String strSubstring2 = str.substring(iG + 1);
                            xv1.e(strSubstring2, "substring(...)");
                            Integer numK2 = j24.k(strSubstring2);
                            if (numK2 != null) {
                                map.put(numK, numK2);
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                bufferedReader.close();
                map.size();
                objA = map;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objA = o56.a(th3);
        }
        Throwable thA = em3.a(objA);
        Object obj = objA;
        if (thA != null) {
            thA.getMessage();
            obj = k21.R;
        }
        return (Map) obj;
    }

    public static String j(zc zcVar) {
        Locale locale;
        String string = zcVar.getSharedPreferences("clipbox_prefs", 0).getString(TMDb3.Params.Key.LANGUAGE, "system");
        if (string == null) {
            string = "system";
        }
        Object obj = null;
        if (!string.equals("system")) {
            String language = new Locale(g62.d().getLanguage()).getLanguage();
            if (!k24.n(language, g62.e(string).getLanguage())) {
                LocaleList locales = zcVar.getResources().getConfiguration().getLocales();
                if (locales.isEmpty()) {
                    locales = null;
                }
                if (locales == null || (locale = locales.get(0)) == null) {
                    locale = zcVar.getResources().getConfiguration().locale;
                }
                if (!k24.n(language, new Locale(locale.getLanguage()).getLanguage())) {
                    for (Object obj2 : g62.a) {
                        if (k24.n(g62.e((String) obj2).getLanguage(), language)) {
                            obj = obj2;
                            break;
                        }
                    }
                    return (String) obj;
                }
            }
        }
        return null;
    }

    public static final boolean l(tw1 tw1Var, String str) {
        return tw1Var.a.containsKey(str) && !tw1Var.m(str);
    }

    public static void m(Activity activity, int i, boolean z) {
        xv1.f(activity, "activity");
        String string = activity.getString(i);
        xv1.e(string, "getString(...)");
        n(activity, string, z);
    }

    public static void n(Activity activity, String str, boolean z) {
        xv1.f(activity, "activity");
        xv1.f(str, "text");
        if (activity.isFinishing() || activity.isDestroyed()) {
            try {
                Context applicationContext = activity.getApplicationContext();
                xv1.e(applicationContext, "getApplicationContext(...)");
                w(applicationContext, str, z).show();
                return;
            } catch (Throwable th) {
                o56.a(th);
                return;
            }
        }
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        if (viewGroup == null) {
            return;
        }
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        TextView textView = (TextView) viewGroup.findViewWithTag("clipbox.tvtoast");
        if (textView == null) {
            textView = new TextView(activity);
            textView.setTag("clipbox.tvtoast");
            textView.setTextColor(-1);
            textView.setTextSize(18.0f);
            textView.setTypeface(Typeface.create("sans-serif-medium", 0));
            textView.setGravity(17);
            textView.setMaxLines(3);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-266593248);
            gradientDrawable.setCornerRadius((int) (displayMetrics.density * 28.0f));
            textView.setBackground(gradientDrawable);
            float f = displayMetrics.density;
            int i = (int) (28.0f * f);
            int i2 = (int) (14.0f * f);
            textView.setPadding(i, i2, i, i2);
            textView.setElevation((int) (8.0f * displayMetrics.density));
            textView.setFocusable(false);
            textView.setImportantForAccessibility(1);
            textView.setAccessibilityLiveRegion(1);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 81);
            layoutParams.bottomMargin = (int) (48.0f * displayMetrics.density);
            viewGroup.addView(textView, layoutParams);
            textView.setMaxWidth((int) (displayMetrics.widthPixels * 0.6f));
        }
        textView.bringToFront();
        textView.setText(str);
        textView.animate().cancel();
        Object tag = textView.getTag(org.clipbox.player.R.id.tv_toast_hide);
        Runnable runnable = tag instanceof Runnable ? (Runnable) tag : null;
        if (runnable != null) {
            textView.removeCallbacks(runnable);
        }
        textView.setAlpha(0.0f);
        textView.setTranslationY((int) (12.0f * displayMetrics.density));
        textView.animate().alpha(1.0f).translationY(0.0f).setDuration(180L).start();
        yc0 yc0Var = new yc0(textView, 2);
        textView.setTag(org.clipbox.player.R.id.tv_toast_hide, yc0Var);
        textView.postDelayed(yc0Var, z ? 3500L : 2200L);
    }

    public static void o(Context context, int i, boolean z) {
        xv1.f(context, "context");
        String string = context.getString(i);
        xv1.e(string, "getString(...)");
        p(context, string, z);
    }

    public static void p(Context context, String str, boolean z) {
        xv1.f(context, "context");
        Activity activityC = pa.c(context);
        if (activityC == null || !c96.c(context)) {
            w(context, str, z).show();
        } else {
            n(activityC, str, z);
        }
    }

    public static void q(final Context context, final TmdbMovie tmdbMovie, boolean z, bf1 bf1Var) {
        boolean zD;
        xv1.f(context, "context");
        xv1.f(tmdbMovie, "movie");
        final fv fvVar = new fv(context);
        View viewInflate = LayoutInflater.from(context).inflate(org.clipbox.player.R.layout.dialog_movie_options, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(org.clipbox.player.R.id.movieTitle)).setText(tmdbMovie.getTitle());
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(org.clipbox.player.R.id.btnMyList);
        ImageView imageView = (ImageView) viewInflate.findViewById(org.clipbox.player.R.id.iconMyList);
        TextView textView = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.labelMyList);
        boolean zIsEmpty = cw4.a(context).isEmpty();
        final boolean z2 = !zIsEmpty;
        final int i = 0;
        final int i2 = 1;
        if (zIsEmpty) {
            oo2 oo2Var = oo2.a;
            zD = oo2.d(context, tmdbMovie.getId(), tmdbMovie.getMediaType());
        } else {
            int id = tmdbMovie.getId();
            String mediaType = tmdbMovie.getMediaType();
            xv1.f(mediaType, "type");
            if (oo2.d(context, id, mediaType)) {
                zD = true;
            } else {
                List listA = cw4.a(context);
                if (!listA.isEmpty()) {
                    Iterator it = listA.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            bw4 bw4Var = (bw4) it.next();
                            CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                            if (cw4.b(context, bw4Var.a, id, mediaType)) {
                                zD = true;
                            }
                        }
                    }
                }
                zD = false;
            }
        }
        int i3 = org.clipbox.player.R.drawable.ic_plus;
        if (!zIsEmpty) {
            if (zD) {
                i3 = org.clipbox.player.R.drawable.ic_check;
            }
            imageView.setImageResource(i3);
            textView.setText(context.getString(org.clipbox.player.R.string.lists_add_to));
        } else if (zD) {
            imageView.setImageResource(org.clipbox.player.R.drawable.ic_check);
            textView.setText(context.getString(org.clipbox.player.R.string.remove_from_my_list));
        } else {
            imageView.setImageResource(org.clipbox.player.R.drawable.ic_plus);
            textView.setText(context.getString(org.clipbox.player.R.string.save_to_my_list));
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: cn2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TmdbMovie tmdbMovie2 = tmdbMovie;
                xv1.f(tmdbMovie2, "$movie");
                Context context2 = context;
                xv1.f(context2, "$context");
                mo2 mo2Var = new mo2(tmdbMovie2.getId(), tmdbMovie2.getMediaType(), tmdbMovie2.getTitle(), tmdbMovie2.getPosterPath(), tmdbMovie2.getBackdropPath(), tmdbMovie2.getYear(), tmdbMovie2.getVoteAverage());
                boolean z3 = z2;
                fv fvVar2 = fvVar;
                if (z3) {
                    fvVar2.dismiss();
                    w16.e(context2, mo2Var, null);
                    return;
                }
                oo2 oo2Var2 = oo2.a;
                String string = context2.getString(oo2.i(context2, mo2Var) ? org.clipbox.player.R.string.added_to_my_list : org.clipbox.player.R.string.removed_from_my_list);
                xv1.e(string, "getString(...)");
                df6.p(context2, string, false);
                fvVar2.dismiss();
            }
        });
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(org.clipbox.player.R.id.btnFavourites);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(org.clipbox.player.R.id.iconFavourites);
        TextView textView2 = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.labelFavourites);
        f91 f91Var = f91.a;
        if (f91.b(context, tmdbMovie.getId(), tmdbMovie.getMediaType())) {
            imageView2.setImageResource(org.clipbox.player.R.drawable.ic_star);
            imageView2.setImageTintList(ColorStateList.valueOf(Color.parseColor("#FFD700")));
            textView2.setText(context.getString(org.clipbox.player.R.string.remove_from_favourites));
        } else {
            imageView2.setImageResource(org.clipbox.player.R.drawable.ic_star);
            imageView2.setImageTintList(ColorStateList.valueOf(-1));
            textView2.setText(context.getString(org.clipbox.player.R.string.add_to_favourites));
        }
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: dn2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i;
                fv fvVar2 = fvVar;
                Context context2 = context;
                TmdbMovie tmdbMovie2 = tmdbMovie;
                switch (i4) {
                    case 0:
                        xv1.f(tmdbMovie2, "$movie");
                        xv1.f(context2, "$context");
                        mo2 mo2Var = new mo2(tmdbMovie2.getId(), tmdbMovie2.getMediaType(), tmdbMovie2.getTitle(), tmdbMovie2.getPosterPath(), tmdbMovie2.getBackdropPath(), tmdbMovie2.getYear(), tmdbMovie2.getVoteAverage());
                        f91 f91Var2 = f91.a;
                        String string = context2.getString(f91.f(context2, mo2Var) ? org.clipbox.player.R.string.added_to_favourites : org.clipbox.player.R.string.removed_from_favourites);
                        xv1.e(string, "getString(...)");
                        df6.p(context2, string, false);
                        fvVar2.dismiss();
                        break;
                    default:
                        xv1.f(tmdbMovie2, "$movie");
                        xv1.f(context2, "$context");
                        String str = xv1.a(tmdbMovie2.getMediaType(), "tv") ? "tv" : "movie";
                        oi1.G(context2, tmdbMovie2.getTitle(), "https://www.themoviedb.org/" + str + "/" + tmdbMovie2.getId());
                        fvVar2.dismiss();
                        break;
                }
            }
        });
        ((LinearLayout) viewInflate.findViewById(org.clipbox.player.R.id.btnShare)).setOnClickListener(new View.OnClickListener() { // from class: dn2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                fv fvVar2 = fvVar;
                Context context2 = context;
                TmdbMovie tmdbMovie2 = tmdbMovie;
                switch (i4) {
                    case 0:
                        xv1.f(tmdbMovie2, "$movie");
                        xv1.f(context2, "$context");
                        mo2 mo2Var = new mo2(tmdbMovie2.getId(), tmdbMovie2.getMediaType(), tmdbMovie2.getTitle(), tmdbMovie2.getPosterPath(), tmdbMovie2.getBackdropPath(), tmdbMovie2.getYear(), tmdbMovie2.getVoteAverage());
                        f91 f91Var2 = f91.a;
                        String string = context2.getString(f91.f(context2, mo2Var) ? org.clipbox.player.R.string.added_to_favourites : org.clipbox.player.R.string.removed_from_favourites);
                        xv1.e(string, "getString(...)");
                        df6.p(context2, string, false);
                        fvVar2.dismiss();
                        break;
                    default:
                        xv1.f(tmdbMovie2, "$movie");
                        xv1.f(context2, "$context");
                        String str = xv1.a(tmdbMovie2.getMediaType(), "tv") ? "tv" : "movie";
                        oi1.G(context2, tmdbMovie2.getTitle(), "https://www.themoviedb.org/" + str + "/" + tmdbMovie2.getId());
                        fvVar2.dismiss();
                        break;
                }
            }
        });
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(org.clipbox.player.R.id.btnRemoveContinue);
        if (z && d24.b(context, tmdbMovie.getId(), tmdbMovie.getMediaType())) {
            linearLayout3.setVisibility(0);
            linearLayout3.setOnClickListener(new m60(context, tmdbMovie, fvVar, bf1Var));
        } else {
            linearLayout3.setVisibility(8);
        }
        if (c96.c(context)) {
            viewInflate.setPadding(viewInflate.getPaddingLeft(), viewInflate.getPaddingTop(), viewInflate.getPaddingRight(), viewInflate.getPaddingBottom() + ((int) (context.getResources().getDisplayMetrics().heightPixels * 0.05f)));
        }
        fvVar.setContentView(viewInflate);
        BottomSheetBehavior bottomSheetBehaviorH = fvVar.h();
        bottomSheetBehaviorH.H(true);
        bottomSheetBehaviorH.A0 = true;
        bottomSheetBehaviorH.K(3);
        fvVar.setOnKeyListener(new k41(1, SystemClock.uptimeMillis()));
        fvVar.show();
    }

    public static void r(ye0 ye0Var, String str, CharSequence charSequence, View view, String str2, bf1 bf1Var, String str3, bf1 bf1Var2, String str4, s sVar, View view2, int i) {
        String string;
        CharSequence charSequence2 = (i & 4) != 0 ? null : charSequence;
        View view3 = (i & 8) != 0 ? null : view;
        if ((i & 16) != 0) {
            string = ye0Var.getString(R.string.ok);
            xv1.e(string, "getString(...)");
        } else {
            string = str2;
        }
        bf1 bf1Var3 = (i & 32) != 0 ? null : bf1Var;
        String str5 = (i & 64) != 0 ? null : str3;
        bf1 bf1Var4 = (i & 128) != 0 ? null : bf1Var2;
        String str6 = (i & 256) != 0 ? null : str4;
        final s sVar2 = (i & 512) != 0 ? null : sVar;
        boolean z = (i & 1024) != 0;
        View view4 = (i & 2048) == 0 ? view2 : null;
        xv1.f(ye0Var, "activity");
        xv1.f(str, "title");
        final ViewGroup viewGroup = (ViewGroup) ye0Var.findViewById(R.id.content);
        if (viewGroup == null) {
            return;
        }
        View currentFocus = ye0Var.getCurrentFocus();
        if (currentFocus == null) {
            WeakHashMap weakHashMap = cm4.a;
            currentFocus = cm4.a(ye0Var);
        }
        final View viewInflate = LayoutInflater.from(ye0Var).inflate(org.clipbox.player.R.layout.tv_notice, viewGroup, false);
        ((TextView) viewInflate.findViewById(org.clipbox.player.R.id.tvNoticeTitle)).setText(str);
        MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) viewInflate.findViewById(org.clipbox.player.R.id.tvNoticeScroll);
        TextView textView = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.tvNoticeBody);
        if (charSequence2 == null || c24.J(charSequence2)) {
            maxHeightScrollView.setVisibility(8);
        } else {
            textView.setText(charSequence2);
            xv1.c(maxHeightScrollView);
            if (!maxHeightScrollView.isLaidOut() || maxHeightScrollView.isLayoutRequested()) {
                maxHeightScrollView.addOnLayoutChangeListener(new l84(maxHeightScrollView, textView));
            } else {
                d(maxHeightScrollView, textView);
            }
        }
        if (view3 != null) {
            FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(org.clipbox.player.R.id.tvNoticeContent);
            frameLayout.addView(view3);
            frameLayout.setVisibility(0);
        }
        final bf1 bf1Var5 = bf1Var4;
        final rp4 rp4Var = new rp4(z, viewGroup, viewInflate, currentFocus, bf1Var5);
        hu2 hu2VarI = ye0Var.i();
        hu2VarI.getClass();
        hu2VarI.b(rp4Var);
        final long jUptimeMillis = SystemClock.uptimeMillis();
        TextView textView2 = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.tvNoticePositive);
        textView2.setText(string);
        final int i2 = 0;
        final bf1 bf1Var6 = bf1Var3;
        final View view5 = currentFocus;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: op4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                int i3 = i2;
                long j = jUptimeMillis;
                switch (i3) {
                    case 0:
                        if (SystemClock.uptimeMillis() - j >= 250) {
                            rp4 rp4Var2 = rp4Var;
                            rp4Var2.c(false);
                            rp4Var2.b();
                            View view7 = viewInflate;
                            ha6.e(view7);
                            View view8 = view5;
                            if (view8 == null || !view8.isAttachedToWindow()) {
                                view8 = null;
                            }
                            if (view8 != null && !view8.requestFocus()) {
                                view8.post(new w5(15, view8));
                            }
                            ViewGroup viewGroup2 = viewGroup;
                            viewGroup2.post(new my3(viewGroup2, view7, 7));
                            oa6.a(view7, new tm4(1, view7, viewGroup2));
                            bf1 bf1Var7 = bf1Var6;
                            if (bf1Var7 != null) {
                                bf1Var7.invoke();
                            }
                        }
                        break;
                    default:
                        if (SystemClock.uptimeMillis() - j >= 250) {
                            rp4 rp4Var3 = rp4Var;
                            rp4Var3.c(false);
                            rp4Var3.b();
                            View view9 = viewInflate;
                            ha6.e(view9);
                            View view10 = view5;
                            if (view10 == null || !view10.isAttachedToWindow()) {
                                view10 = null;
                            }
                            if (view10 != null && !view10.requestFocus()) {
                                view10.post(new w5(15, view10));
                            }
                            ViewGroup viewGroup3 = viewGroup;
                            viewGroup3.post(new my3(viewGroup3, view9, 7));
                            oa6.a(view9, new tm4(1, view9, viewGroup3));
                            bf1 bf1Var8 = bf1Var6;
                            if (bf1Var8 != null) {
                                bf1Var8.invoke();
                            }
                        }
                        break;
                }
            }
        });
        int i3 = 0;
        xn4.b(textView2, 28.0f, false, 8);
        TextView textView3 = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.tvNoticeNeutral);
        if (str6 != null) {
            textView3.setText(str6);
            textView3.setVisibility(0);
            textView3.setOnClickListener(new View.OnClickListener() { // from class: pp4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    bf1 bf1Var7;
                    if (SystemClock.uptimeMillis() - jUptimeMillis < 250 || (bf1Var7 = sVar2) == null) {
                        return;
                    }
                    bf1Var7.invoke();
                }
            });
            xn4.b(textView3, 28.0f, false, 8);
        }
        TextView textView4 = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.tvNoticeNegative);
        if (str5 != null) {
            textView4.setText(str5);
            textView4.setVisibility(0);
            final int i4 = 1;
            final View view6 = currentFocus;
            textView4.setOnClickListener(new View.OnClickListener() { // from class: op4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    int i5 = i4;
                    long j = jUptimeMillis;
                    switch (i5) {
                        case 0:
                            if (SystemClock.uptimeMillis() - j >= 250) {
                                rp4 rp4Var2 = rp4Var;
                                rp4Var2.c(false);
                                rp4Var2.b();
                                View view8 = viewInflate;
                                ha6.e(view8);
                                View view9 = view6;
                                if (view9 == null || !view9.isAttachedToWindow()) {
                                    view9 = null;
                                }
                                if (view9 != null && !view9.requestFocus()) {
                                    view9.post(new w5(15, view9));
                                }
                                ViewGroup viewGroup2 = viewGroup;
                                viewGroup2.post(new my3(viewGroup2, view8, 7));
                                oa6.a(view8, new tm4(1, view8, viewGroup2));
                                bf1 bf1Var7 = bf1Var5;
                                if (bf1Var7 != null) {
                                    bf1Var7.invoke();
                                }
                            }
                            break;
                        default:
                            if (SystemClock.uptimeMillis() - j >= 250) {
                                rp4 rp4Var3 = rp4Var;
                                rp4Var3.c(false);
                                rp4Var3.b();
                                View view10 = viewInflate;
                                ha6.e(view10);
                                View view11 = view6;
                                if (view11 == null || !view11.isAttachedToWindow()) {
                                    view11 = null;
                                }
                                if (view11 != null && !view11.requestFocus()) {
                                    view11.post(new w5(15, view11));
                                }
                                ViewGroup viewGroup3 = viewGroup;
                                viewGroup3.post(new my3(viewGroup3, view10, 7));
                                oa6.a(view10, new tm4(1, view10, viewGroup3));
                                bf1 bf1Var8 = bf1Var5;
                                if (bf1Var8 != null) {
                                    bf1Var8.invoke();
                                }
                            }
                            break;
                    }
                }
            });
            xn4.b(textView4, 28.0f, false, 8);
        }
        viewGroup.addView(viewInflate);
        ha6.i(viewGroup, viewInflate);
        if (view4 == null) {
            view4 = textView2;
        }
        view4.requestFocus();
        oa6.c(viewInflate, new qp4(viewInflate, viewGroup, view4, i3));
    }

    public static /* synthetic */ void s(Context context, TmdbMovie tmdbMovie, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        q(context, tmdbMovie, z, null);
    }

    public static final void t(Activity activity, LinearLayout linearLayout, float f, Typeface typeface, String str, boolean z, int i, bf1 bf1Var) {
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setGravity(17);
        linearLayout2.setBackground(activity.getResources().getDrawable(z ? org.clipbox.player.R.drawable.card_bg_red : org.clipbox.player.R.drawable.search_box_bg, activity.getTheme()));
        linearLayout2.setClickable(true);
        linearLayout2.setFocusable(true);
        int i2 = (int) (10 * f);
        linearLayout2.setPadding(i2, 0, i2, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, (int) (48 * f), 1.0f);
        layoutParams.setMarginEnd((int) (i * f));
        linearLayout2.setLayoutParams(layoutParams);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(14.0f);
        textView.setTypeface(typeface);
        textView.setMaxLines(1);
        textView.setGravity(17);
        textView.setTextColor(z ? -1 : activity.getResources().getColor(org.clipbox.player.R.color.text_secondary, activity.getTheme()));
        linearLayout2.addView(textView);
        linearLayout2.setOnClickListener(new yv(bf1Var, 2));
        linearLayout.addView(linearLayout2);
    }

    public static Dialog u(Activity activity, String str, String str2, View view, String str3, bf1 bf1Var, boolean z, String str4, bf1 bf1Var2, String str5, bf1 bf1Var3, boolean z2, int i) {
        LinearLayout linearLayout;
        String str6 = (i & 4) != 0 ? null : str2;
        View view2 = (i & 8) != 0 ? null : view;
        bf1 bf1Var4 = (i & 32) != 0 ? null : bf1Var;
        boolean z3 = (i & 64) != 0 ? true : z;
        String str7 = (i & 128) != 0 ? null : str4;
        bf1 bf1Var5 = (i & 256) != 0 ? null : bf1Var2;
        String str8 = (i & 512) != 0 ? null : str5;
        bf1 bf1Var6 = (i & 1024) != 0 ? null : bf1Var3;
        boolean z4 = (i & 2048) != 0 ? true : z2;
        xv1.f(activity, "act");
        xv1.f(str, "title");
        float f = activity.getResources().getDisplayMetrics().density;
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        Dialog dialog = new Dialog(activity);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        String str9 = str7;
        String str10 = str8;
        linearLayout2.setBackground(activity.getResources().getDrawable(org.clipbox.player.R.drawable.card_bg, activity.getTheme()));
        int i2 = (int) (24 * f);
        linearLayout2.setPadding(i2, i2, i2, i2);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(activity.getResources().getColor(org.clipbox.player.R.color.text_primary, activity.getTheme()));
        textView.setTextSize(17.0f);
        textView.setTypeface(typefaceCreate);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = (int) (20 * f);
        textView.setLayoutParams(layoutParams);
        linearLayout2.addView(textView);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(1);
        MaxHeightScrollView maxHeightScrollView = new MaxHeightScrollView(activity, null, R.attr.scrollViewStyle);
        int i3 = gv0.a;
        gv0.a(maxHeightScrollView);
        maxHeightScrollView.setFillViewport(false);
        maxHeightScrollView.setMaxHeightPx(((int) (((double) activity.getResources().getDisplayMetrics().heightPixels) * 0.9d)) - ((int) (172 * f)));
        maxHeightScrollView.addView(linearLayout3);
        if (str6 != null) {
            TextView textView2 = new TextView(activity);
            textView2.setText(str6);
            textView2.setTextColor(activity.getResources().getColor(org.clipbox.player.R.color.text_secondary, activity.getTheme()));
            textView2.setTextSize(14.0f);
            textView2.setLineSpacing(0.0f, 1.3f);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            textView2.setHighlightColor(0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.bottomMargin = (int) (16 * f);
            textView2.setLayoutParams(layoutParams2);
            linearLayout3.addView(textView2);
        }
        if (view2 != null) {
            linearLayout3.addView(view2);
        }
        if (str6 != null || view2 != null) {
            linearLayout2.addView(maxHeightScrollView);
        }
        LinearLayout linearLayout4 = new LinearLayout(activity);
        linearLayout4.setOrientation(0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = (int) (12 * f);
        linearLayout4.setLayoutParams(layoutParams3);
        if (str9 != null) {
            t(activity, linearLayout4, f, typefaceCreate, str9, false, 8, new s(bf1Var5, dialog, 7));
            linearLayout = linearLayout4;
        } else {
            linearLayout = linearLayout4;
        }
        if (str10 != null) {
            t(activity, linearLayout, f, typefaceCreate, str10, false, 8, new hv0(bf1Var6, 0));
        }
        t(activity, linearLayout, f, typefaceCreate, str3, true, 0, new r(bf1Var4, z3, dialog));
        linearLayout2.addView(linearLayout);
        dialog.setContentView(linearLayout2);
        dialog.setCancelable(z4);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setLayout((int) (((double) activity.getResources().getDisplayMetrics().widthPixels) * 0.9d), -2);
        }
        return dialog;
    }

    public static Toast w(Context context, CharSequence charSequence, boolean z) {
        xv1.f(context, "context");
        xv1.f(charSequence, "text");
        Toast toastMakeText = Toast.makeText(context, charSequence, z ? 1 : 0);
        if (Build.VERSION.SDK_INT == 25) {
            try {
                View view = toastMakeText.getView();
                if (view != null) {
                    Field declaredField = View.class.getDeclaredField("mContext");
                    declaredField.setAccessible(true);
                    Context context2 = view.getContext();
                    xv1.e(context2, "getContext(...)");
                    declaredField.set(view, new ye4(context2, 1));
                }
            } catch (Throwable th) {
                o56.a(th);
            }
        }
        xv1.c(toastMakeText);
        return toastMakeText;
    }

    public static void x(EditText editText, bf1 bf1Var, bf1 bf1Var2) {
        xv1.f(editText, "field");
        editText.setImeOptions((editText.getImeOptions() & (-256)) | (bf1Var.invoke() != null ? 5 : 6));
        editText.setOnFocusChangeListener(new vn4(editText.getOnFocusChangeListener(), bf1Var, editText));
        editText.setOnEditorActionListener(new ap4(bf1Var, bf1Var2));
    }

    public static String y(byte[] bArr, byte[] bArr2) throws dl5 {
        byte[] bArrDoFinal;
        byte[] iv;
        int length = bArr.length;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (j0) {
                B().init(1, secretKeySpec, (SecureRandom) null);
                bArrDoFinal = B().doFinal(bArr2);
                iv = B().getIV();
            }
            int length2 = bArrDoFinal.length + iv.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(iv).put(bArrDoFinal);
            byteBufferAllocate.flip();
            byte[] bArr3 = new byte[length2];
            byteBufferAllocate.get(bArr3);
            return Base64.encodeToString(bArr3, 2);
        } catch (InvalidKeyException e) {
            throw new dl5(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new dl5(e2);
        } catch (BadPaddingException e3) {
            throw new dl5(e3);
        } catch (IllegalBlockSizeException e4) {
            throw new dl5(e4);
        } catch (NoSuchPaddingException e5) {
            throw new dl5(e5);
        }
    }

    public static synchronized void z() {
        if (S == null) {
            S = new df6(0);
        }
    }

    @Override // defpackage.t35
    public String[] b() {
        return X;
    }

    @Override // defpackage.kg0
    public void configure(k31 k31Var) {
        ok okVar = ok.a;
        k31Var.registerEncoder(lt.class, okVar);
        k31Var.registerEncoder(hl.class, okVar);
        rk rkVar = rk.a;
        k31Var.registerEncoder(v62.class, rkVar);
        k31Var.registerEncoder(dm.class, rkVar);
        pk pkVar = pk.a;
        k31Var.registerEncoder(jb0.class, pkVar);
        k31Var.registerEncoder(ol.class, pkVar);
        nk nkVar = nk.a;
        k31Var.registerEncoder(z9.class, nkVar);
        k31Var.registerEncoder(el.class, nkVar);
        qk qkVar = qk.a;
        k31Var.registerEncoder(s62.class, qkVar);
        k31Var.registerEncoder(cm.class, qkVar);
        sk skVar = sk.a;
        k31Var.registerEncoder(hq2.class, skVar);
        k31Var.registerEncoder(fm.class, skVar);
    }

    @Override // defpackage.xj0
    public Object convert(Object obj) throws IOException {
        switch (this.R) {
            case 2:
                return (wl3) obj;
            case 3:
                ((wl3) obj).close();
                return null;
            case 13:
                String strQ = ((wl3) obj).q();
                if (strQ.length() == 1) {
                    return Character.valueOf(strQ.charAt(0));
                }
                throw new IOException("Expected body of length 1 for Character conversion but was " + strQ.length());
            case 14:
                return Integer.valueOf(((wl3) obj).q());
            default:
                return ((wl3) obj).q();
        }
    }

    @Override // defpackage.t35
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x03c2, code lost:
    
        if (r2 == r4) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e(int r26, int r27, defpackage.sj0 r28, android.content.Context r29) {
        /*
            Method dump skipped, instruction units count: 968
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df6.e(int, int, sj0, android.content.Context):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object g(int i, sj0 sj0Var) {
        rg3 rg3Var;
        Object objA;
        if (sj0Var instanceof rg3) {
            rg3Var = (rg3) sj0Var;
            int i2 = rg3Var.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rg3Var.T = i2 - Integer.MIN_VALUE;
            } else {
                rg3Var = new rg3(this, sj0Var);
            }
        } else {
            rg3Var = new rg3(this, sj0Var);
        }
        Object objB = rg3Var.R;
        tk0 tk0Var = tk0.R;
        int i3 = rg3Var.T;
        try {
            if (i3 == 0) {
                o56.d(objB);
                wb wbVar = new wb(i, null);
                rg3Var.T = 1;
                objB = e86.b(wbVar, rg3Var);
                if (objB == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objB);
            }
            objA = (List) objB;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return objA instanceof dm3 ? j21.R : objA;
    }

    @Override // defpackage.t35
    public ProxyControllerBoundaryInterface getProxyController() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.t35
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object k(MovieInfo movieInfo, sj0 sj0Var) {
        p83 p83Var;
        if (sj0Var instanceof p83) {
            p83Var = (p83) sj0Var;
            int i = p83Var.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                p83Var.T = i - Integer.MIN_VALUE;
            } else {
                p83Var = new p83(this, sj0Var);
            }
        } else {
            p83Var = new p83(this, sj0Var);
        }
        Object objA = p83Var.R;
        tk0 tk0Var = tk0.R;
        int i2 = p83Var.T;
        if (i2 == 0) {
            o56.d(objA);
            b41 b41VarD = c41.d();
            if (b41VarD != null) {
                o83 o83VarO = b41VarD.o();
                p83Var.T = 1;
                objA = o83VarO.a(movieInfo, p83Var);
                if (objA == tk0Var) {
                    return tk0Var;
                }
            }
            return j21.R;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o56.d(objA);
        List list = (List) objA;
        if (list != null) {
            return list;
        }
        return j21.R;
    }

    @Override // defpackage.aq5
    public Object zza() {
        throw new IllegalStateException();
    }

    @Override // defpackage.kl3
    public al3 v(al3 al3Var, lv2 lv2Var) {
        return al3Var;
    }
}

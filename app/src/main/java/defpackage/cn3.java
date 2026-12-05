package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.Spanned;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import com.google.crypto.tink.subtle.Base64;
import fi.iki.elonen.NanoHTTPD;
import java.util.regex.Pattern;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cn3 {
    public static final cn3 a = new cn3();

    public static void a(Activity activity, String str, String str2, bf1 bf1Var) {
        if (c24.J(str2) || !oi1.q(activity, str, c24.p0(str2).toString(), bf1Var)) {
            String string = c24.p0(str2).toString();
            if (string.length() != 0) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string));
                    intent.addFlags(268435456);
                    activity.startActivity(intent);
                } catch (Throwable th) {
                    o56.a(th);
                }
            }
            if (bf1Var != null) {
                bf1Var.invoke();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0248  */
    /* JADX WARN: Code duplicated, block: B:56:0x0269  */
    /* JADX WARN: Code duplicated, block: B:64:0x0299  */
    /* JADX WARN: Code duplicated, block: B:66:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:67:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:69:0x02ab  */
    public static void b(cn3 cn3Var, final Activity activity, String str, String str2, final ym3 ym3Var, final ym3 ym3Var2, we0 we0Var, ns3 ns3Var, int i) {
        View view;
        Object objA;
        Object obj;
        final int i2;
        j9 j9VarA;
        k9 k9VarCreate;
        Context context;
        Window window;
        View decorView;
        Window window2;
        View decorView2;
        String str3 = str2;
        final we0 we0Var2 = (i & 64) != 0 ? null : we0Var;
        ns3 ns3Var2 = (i & 128) != 0 ? null : ns3Var;
        cn3Var.getClass();
        xv1.f(activity, "activity");
        xv1.f(str, "title");
        xv1.f(str3, "html");
        xv1.f(ym3Var, "positive");
        String str4 = ym3Var.a;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int i3 = (int) (displayMetrics.heightPixels * 0.5f);
        th3 th3Var = new th3();
        boolean zC = c96.c(activity);
        yh3 yh3Var = new yh3();
        ni3 ni3Var = ni3.IGNORE_CASE;
        ns3 ns3Var3 = ns3Var2;
        Pattern patternCompile = Pattern.compile("<a\\s[^>]*href", hl0.y(2));
        xv1.e(patternCompile, "compile(...)");
        boolean zFind = patternCompile.matcher(str3).find();
        try {
            final WebView webView = new WebView(activity);
            webView.getSettings().setJavaScriptEnabled(false);
            webView.getSettings().setSupportZoom(false);
            webView.getSettings().setBuiltInZoomControls(false);
            webView.getSettings().setTextZoom(100);
            webView.setVerticalScrollBarEnabled(true);
            webView.setHorizontalScrollBarEnabled(false);
            webView.setScrollbarFadingEnabled(false);
            webView.setVerticalFadingEdgeEnabled(true);
            webView.setFadingEdgeLength((int) (40 * activity.getResources().getDisplayMetrics().density));
            webView.setOverScrollMode(2);
            webView.setLayerType(1, null);
            webView.setBackgroundColor(0);
            webView.setWebViewClient(new bn3(th3Var, zC, activity, we0Var2, yh3Var));
            webView.loadDataWithBaseURL(null, d24.e("\n        <html><head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n        <style>\n          body { background: transparent; color: #E9E9EE; font-family: sans-serif;\n                 font-size: 15px; line-height: 1.5; margin: 0; }\n          a { color: #FF4D6D; }\n          /* The remote's highlight on a link (television): the app's white ring, not Chromium's\n             orange default. Follows the link's own rounded corners. */\n          a:focus { outline: 3px solid #FFFFFF; outline-offset: 3px; }\n          img, video { max-width: 100%; height: auto; border-radius: 8px; }\n          table { width: 100%; border-collapse: collapse; }\n          td, th { border: 1px solid #333; padding: 6px; }\n          h1, h2, h3 { font-size: 17px; margin: 12px 0 6px; }\n        </style></head><body>" + str3 + "</body></html>\n    "), NanoHTTPD.MIME_HTML, "utf-8", null);
            int i4 = (int) (((float) 16) * displayMetrics.density);
            FrameLayout frameLayout = new FrameLayout(activity);
            frameLayout.setPadding(i4, i4 / 2, i4, 0);
            frameLayout.addView(webView, new FrameLayout.LayoutParams(-1, 1));
            final int i5 = 2;
            j9 j9VarA2 = new j9(activity).setTitle(str).setView(frameLayout).j(str4, new DialogInterface.OnClickListener() { // from class: tm3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i6) {
                    switch (i5) {
                        case 0:
                            ym3 ym3Var3 = ym3Var;
                            xv1.f(ym3Var3, "$positive");
                            Activity activity2 = activity;
                            xv1.f(activity2, "$activity");
                            bf1 bf1Var = ym3Var3.c;
                            if (bf1Var != null) {
                                bf1Var.invoke();
                            }
                            cn3.a(activity2, ym3Var3.a, ym3Var3.b, we0Var2);
                            break;
                        case 1:
                            Activity activity3 = activity;
                            xv1.f(activity3, "$activity");
                            ym3 ym3Var4 = ym3Var;
                            bf1 bf1Var2 = ym3Var4.c;
                            if (bf1Var2 != null) {
                                bf1Var2.invoke();
                            }
                            cn3.a(activity3, ym3Var4.a, ym3Var4.b, we0Var2);
                            break;
                        case 2:
                            ym3 ym3Var5 = ym3Var;
                            xv1.f(ym3Var5, "$positive");
                            Activity activity4 = activity;
                            xv1.f(activity4, "$activity");
                            bf1 bf1Var3 = ym3Var5.c;
                            if (bf1Var3 != null) {
                                bf1Var3.invoke();
                            }
                            cn3.a(activity4, ym3Var5.a, ym3Var5.b, we0Var2);
                            break;
                        default:
                            Activity activity5 = activity;
                            xv1.f(activity5, "$activity");
                            ym3 ym3Var6 = ym3Var;
                            bf1 bf1Var4 = ym3Var6.c;
                            if (bf1Var4 != null) {
                                bf1Var4.invoke();
                            }
                            cn3.a(activity5, ym3Var6.a, ym3Var6.b, we0Var2);
                            break;
                    }
                }
            }).a(true);
            final int i6 = 3;
            if (ym3Var2 != null) {
                j9VarA2.f(ym3Var2.a, new DialogInterface.OnClickListener() { // from class: tm3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i7) {
                        switch (i6) {
                            case 0:
                                ym3 ym3Var3 = ym3Var2;
                                xv1.f(ym3Var3, "$positive");
                                Activity activity2 = activity;
                                xv1.f(activity2, "$activity");
                                bf1 bf1Var = ym3Var3.c;
                                if (bf1Var != null) {
                                    bf1Var.invoke();
                                }
                                cn3.a(activity2, ym3Var3.a, ym3Var3.b, we0Var2);
                                break;
                            case 1:
                                Activity activity3 = activity;
                                xv1.f(activity3, "$activity");
                                ym3 ym3Var4 = ym3Var2;
                                bf1 bf1Var2 = ym3Var4.c;
                                if (bf1Var2 != null) {
                                    bf1Var2.invoke();
                                }
                                cn3.a(activity3, ym3Var4.a, ym3Var4.b, we0Var2);
                                break;
                            case 2:
                                ym3 ym3Var5 = ym3Var2;
                                xv1.f(ym3Var5, "$positive");
                                Activity activity4 = activity;
                                xv1.f(activity4, "$activity");
                                bf1 bf1Var3 = ym3Var5.c;
                                if (bf1Var3 != null) {
                                    bf1Var3.invoke();
                                }
                                cn3.a(activity4, ym3Var5.a, ym3Var5.b, we0Var2);
                                break;
                            default:
                                Activity activity5 = activity;
                                xv1.f(activity5, "$activity");
                                ym3 ym3Var6 = ym3Var2;
                                bf1 bf1Var4 = ym3Var6.c;
                                if (bf1Var4 != null) {
                                    bf1Var4.invoke();
                                }
                                cn3.a(activity5, ym3Var6.a, ym3Var6.b, we0Var2);
                                break;
                        }
                    }
                });
            }
            j9VarA2.h(new um3(we0Var2, 1));
            final k9 k9VarCreate2 = j9VarA2.create();
            xv1.e(k9VarCreate2, "create(...)");
            yh3Var.R = k9VarCreate2;
            if (zC) {
                xg1 xg1Var = new xg1(mi3.c(new mi3("<a\\s[^>]*href", ni3Var), str3));
                final int i7 = 0;
                while (xg1Var.hasNext()) {
                    xg1Var.next();
                    i7++;
                    if (i7 < 0) {
                        jc0.z();
                        throw null;
                    }
                }
                final wh3 wh3Var = new wh3();
                webView.setOnFocusChangeListener(new db0(wh3Var, 2));
                k9VarCreate2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: vm3
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i8, KeyEvent keyEvent) {
                        WebView webView2 = webView;
                        if (webView2.hasFocus() && keyEvent.getAction() == 0) {
                            k9 k9Var = k9VarCreate2;
                            if (i8 == 4) {
                                k9Var.cancel();
                                return true;
                            }
                            switch (i8) {
                                case Base64.Encoder.LINE_GROUPS /* 19 */:
                                    if (!webView2.canScrollVertically(-1)) {
                                        return true;
                                    }
                                    break;
                                case 20:
                                    if (!webView2.canScrollVertically(1)) {
                                        Button buttonG = k9Var.g(-1);
                                        if (buttonG != null) {
                                            buttonG.requestFocus();
                                            return true;
                                        }
                                        return true;
                                    }
                                    break;
                                case 21:
                                case 22:
                                    int i9 = i8 == 21 ? 1 : 0;
                                    wh3 wh3Var2 = wh3Var;
                                    if ((i9 == 0 || wh3Var2.R > 0) && (i9 != 0 || wh3Var2.R < i7 - 1)) {
                                        wh3Var2.R += i9 == 0 ? 1 : -1;
                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                        webView2.dispatchKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, 61, 0, i9));
                                        webView2.dispatchKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 1, 61, 0, i9));
                                        return true;
                                    }
                                    return true;
                            }
                        }
                        return false;
                    }
                });
                if (Build.VERSION.SDK_INT >= 26) {
                    webView.setDefaultFocusHighlightEnabled(false);
                }
                webView.setTag(R.id.tv_focus_applied, Boolean.TRUE);
            }
            k9VarCreate2.setOnDismissListener(new zt0(webView, 3));
            v13 v13Var = new v13(k9VarCreate2);
            th3 th3Var2 = new th3();
            wh3 wh3Var2 = new wh3();
            zm3 zm3Var = new zm3(webView, i3, wh3Var2, zC, zFind, frameLayout);
            wm3 wm3Var = new wm3(th3Var2, activity, zm3Var, wh3Var2, i3, webView, frameLayout, v13Var, k9VarCreate2, ns3Var3);
            try {
                k9VarCreate2.show();
            } catch (Throwable th) {
                o56.a(th);
            }
            v13Var.invoke(Float.valueOf(0.0f));
            wh3 wh3Var3 = new wh3();
            wh3Var3.R = -1;
            webView.postDelayed(new an3(k9VarCreate2, webView, th3Var2, th3Var, wh3Var3, new wh3(), wm3Var, zm3Var), 50L);
        } catch (Exception unused) {
            try {
                view = null;
                try {
                    Spanned spannedB = on1.b(str3, 63, new xm3(), null);
                    xv1.e(spannedB, "fromHtml(...)");
                    objA = c24.p0(spannedB);
                } catch (Throwable th2) {
                    th = th2;
                    objA = o56.a(th);
                    obj = str3;
                    if (!(objA instanceof dm3)) {
                        obj = objA;
                    }
                    final int i8 = 0;
                    i2 = 1;
                    j9VarA = new j9(activity).setTitle(str).d((CharSequence) obj).j(str4, new DialogInterface.OnClickListener() { // from class: tm3
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i9) {
                            switch (i8) {
                                case 0:
                                    ym3 ym3Var3 = ym3Var;
                                    xv1.f(ym3Var3, "$positive");
                                    Activity activity2 = activity;
                                    xv1.f(activity2, "$activity");
                                    bf1 bf1Var = ym3Var3.c;
                                    if (bf1Var != null) {
                                        bf1Var.invoke();
                                    }
                                    cn3.a(activity2, ym3Var3.a, ym3Var3.b, we0Var2);
                                    break;
                                case 1:
                                    Activity activity3 = activity;
                                    xv1.f(activity3, "$activity");
                                    ym3 ym3Var4 = ym3Var;
                                    bf1 bf1Var2 = ym3Var4.c;
                                    if (bf1Var2 != null) {
                                        bf1Var2.invoke();
                                    }
                                    cn3.a(activity3, ym3Var4.a, ym3Var4.b, we0Var2);
                                    break;
                                case 2:
                                    ym3 ym3Var5 = ym3Var;
                                    xv1.f(ym3Var5, "$positive");
                                    Activity activity4 = activity;
                                    xv1.f(activity4, "$activity");
                                    bf1 bf1Var3 = ym3Var5.c;
                                    if (bf1Var3 != null) {
                                        bf1Var3.invoke();
                                    }
                                    cn3.a(activity4, ym3Var5.a, ym3Var5.b, we0Var2);
                                    break;
                                default:
                                    Activity activity5 = activity;
                                    xv1.f(activity5, "$activity");
                                    ym3 ym3Var6 = ym3Var;
                                    bf1 bf1Var4 = ym3Var6.c;
                                    if (bf1Var4 != null) {
                                        bf1Var4.invoke();
                                    }
                                    cn3.a(activity5, ym3Var6.a, ym3Var6.b, we0Var2);
                                    break;
                            }
                        }
                    }).a(true);
                    if (ym3Var2 != null) {
                        j9VarA.f(ym3Var2.a, new DialogInterface.OnClickListener() { // from class: tm3
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i9) {
                                switch (i2) {
                                    case 0:
                                        ym3 ym3Var3 = ym3Var2;
                                        xv1.f(ym3Var3, "$positive");
                                        Activity activity2 = activity;
                                        xv1.f(activity2, "$activity");
                                        bf1 bf1Var = ym3Var3.c;
                                        if (bf1Var != null) {
                                            bf1Var.invoke();
                                        }
                                        cn3.a(activity2, ym3Var3.a, ym3Var3.b, we0Var2);
                                        break;
                                    case 1:
                                        Activity activity3 = activity;
                                        xv1.f(activity3, "$activity");
                                        ym3 ym3Var4 = ym3Var2;
                                        bf1 bf1Var2 = ym3Var4.c;
                                        if (bf1Var2 != null) {
                                            bf1Var2.invoke();
                                        }
                                        cn3.a(activity3, ym3Var4.a, ym3Var4.b, we0Var2);
                                        break;
                                    case 2:
                                        ym3 ym3Var5 = ym3Var2;
                                        xv1.f(ym3Var5, "$positive");
                                        Activity activity4 = activity;
                                        xv1.f(activity4, "$activity");
                                        bf1 bf1Var3 = ym3Var5.c;
                                        if (bf1Var3 != null) {
                                            bf1Var3.invoke();
                                        }
                                        cn3.a(activity4, ym3Var5.a, ym3Var5.b, we0Var2);
                                        break;
                                    default:
                                        Activity activity5 = activity;
                                        xv1.f(activity5, "$activity");
                                        ym3 ym3Var6 = ym3Var2;
                                        bf1 bf1Var4 = ym3Var6.c;
                                        if (bf1Var4 != null) {
                                            bf1Var4.invoke();
                                        }
                                        cn3.a(activity5, ym3Var6.a, ym3Var6.b, we0Var2);
                                        break;
                                }
                            }
                        });
                    }
                    j9VarA.h(new um3(we0Var2, 0));
                    k9VarCreate = j9VarA.create();
                    xv1.e(k9VarCreate, "create(...)");
                    k9VarCreate.show();
                    context = k9VarCreate.getContext();
                    xv1.e(context, "getContext(...)");
                    if (c96.c(context)) {
                        gv0.g(k9VarCreate);
                        window = k9VarCreate.getWindow();
                        if (window != null && (decorView = window.getDecorView()) != null) {
                            decorView.post(new ev1(k9VarCreate, 1));
                        }
                    } else {
                        int i9 = gv0.a;
                        window2 = k9VarCreate.getWindow();
                        if (window2 != null) {
                            decorView2 = window2.getDecorView();
                        } else {
                            decorView2 = view;
                        }
                        gv0.l(decorView2);
                    }
                    if (k9VarCreate.isShowing() || ns3Var3 == null) {
                    }
                    ns3Var3.invoke();
                    return;
                }
            } catch (Throwable th3) {
                th = th3;
                view = null;
            }
            obj = str3;
            if (!(objA instanceof dm3)) {
                obj = objA;
            }
            final int i10 = 0;
            i2 = 1;
            j9VarA = new j9(activity).setTitle(str).d((CharSequence) obj).j(str4, new DialogInterface.OnClickListener() { // from class: tm3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    switch (i10) {
                        case 0:
                            ym3 ym3Var3 = ym3Var;
                            xv1.f(ym3Var3, "$positive");
                            Activity activity2 = activity;
                            xv1.f(activity2, "$activity");
                            bf1 bf1Var = ym3Var3.c;
                            if (bf1Var != null) {
                                bf1Var.invoke();
                            }
                            cn3.a(activity2, ym3Var3.a, ym3Var3.b, we0Var2);
                            break;
                        case 1:
                            Activity activity3 = activity;
                            xv1.f(activity3, "$activity");
                            ym3 ym3Var4 = ym3Var;
                            bf1 bf1Var2 = ym3Var4.c;
                            if (bf1Var2 != null) {
                                bf1Var2.invoke();
                            }
                            cn3.a(activity3, ym3Var4.a, ym3Var4.b, we0Var2);
                            break;
                        case 2:
                            ym3 ym3Var5 = ym3Var;
                            xv1.f(ym3Var5, "$positive");
                            Activity activity4 = activity;
                            xv1.f(activity4, "$activity");
                            bf1 bf1Var3 = ym3Var5.c;
                            if (bf1Var3 != null) {
                                bf1Var3.invoke();
                            }
                            cn3.a(activity4, ym3Var5.a, ym3Var5.b, we0Var2);
                            break;
                        default:
                            Activity activity5 = activity;
                            xv1.f(activity5, "$activity");
                            ym3 ym3Var6 = ym3Var;
                            bf1 bf1Var4 = ym3Var6.c;
                            if (bf1Var4 != null) {
                                bf1Var4.invoke();
                            }
                            cn3.a(activity5, ym3Var6.a, ym3Var6.b, we0Var2);
                            break;
                    }
                }
            }).a(true);
            if (ym3Var2 != null) {
                j9VarA.f(ym3Var2.a, new DialogInterface.OnClickListener() { // from class: tm3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        switch (i2) {
                            case 0:
                                ym3 ym3Var3 = ym3Var2;
                                xv1.f(ym3Var3, "$positive");
                                Activity activity2 = activity;
                                xv1.f(activity2, "$activity");
                                bf1 bf1Var = ym3Var3.c;
                                if (bf1Var != null) {
                                    bf1Var.invoke();
                                }
                                cn3.a(activity2, ym3Var3.a, ym3Var3.b, we0Var2);
                                break;
                            case 1:
                                Activity activity3 = activity;
                                xv1.f(activity3, "$activity");
                                ym3 ym3Var4 = ym3Var2;
                                bf1 bf1Var2 = ym3Var4.c;
                                if (bf1Var2 != null) {
                                    bf1Var2.invoke();
                                }
                                cn3.a(activity3, ym3Var4.a, ym3Var4.b, we0Var2);
                                break;
                            case 2:
                                ym3 ym3Var5 = ym3Var2;
                                xv1.f(ym3Var5, "$positive");
                                Activity activity4 = activity;
                                xv1.f(activity4, "$activity");
                                bf1 bf1Var3 = ym3Var5.c;
                                if (bf1Var3 != null) {
                                    bf1Var3.invoke();
                                }
                                cn3.a(activity4, ym3Var5.a, ym3Var5.b, we0Var2);
                                break;
                            default:
                                Activity activity5 = activity;
                                xv1.f(activity5, "$activity");
                                ym3 ym3Var6 = ym3Var2;
                                bf1 bf1Var4 = ym3Var6.c;
                                if (bf1Var4 != null) {
                                    bf1Var4.invoke();
                                }
                                cn3.a(activity5, ym3Var6.a, ym3Var6.b, we0Var2);
                                break;
                        }
                    }
                });
            }
            j9VarA.h(new um3(we0Var2, 0));
            k9VarCreate = j9VarA.create();
            xv1.e(k9VarCreate, "create(...)");
            try {
                k9VarCreate.show();
            } catch (Throwable th4) {
                o56.a(th4);
            }
            context = k9VarCreate.getContext();
            xv1.e(context, "getContext(...)");
            if (c96.c(context)) {
                int i11 = gv0.a;
                window2 = k9VarCreate.getWindow();
                if (window2 != null) {
                    decorView2 = window2.getDecorView();
                } else {
                    decorView2 = view;
                }
                gv0.l(decorView2);
            } else {
                gv0.g(k9VarCreate);
                window = k9VarCreate.getWindow();
                if (window != null) {
                    decorView.post(new ev1(k9VarCreate, 1));
                }
            }
            if (k9VarCreate.isShowing()) {
            }
        }
    }
}

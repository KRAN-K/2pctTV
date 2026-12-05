package com.streamflixreborn.streamflix.utils;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.crypto.tink.subtle.Base64;
import com.streamflixreborn.streamflix.utils.WebViewResolver;
import defpackage.as1;
import defpackage.bf1;
import defpackage.c24;
import defpackage.cd2;
import defpackage.d96;
import defpackage.e40;
import defpackage.er4;
import defpackage.go2;
import defpackage.hz0;
import defpackage.j73;
import defpackage.jc0;
import defpackage.jo2;
import defpackage.k21;
import defpackage.k24;
import defpackage.my3;
import defpackage.o56;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rk3;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tf1;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.xv1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class WebViewResolver {
    private final String TAG;
    private final List<String> challengeKeywords;
    private final Context context;
    private float cursorX;
    private float cursorY;
    private Map<String, String> deferredLoadHeaders;
    private String deferredLoadUrl;
    private AlertDialog dialog;
    private final boolean isTv;
    private boolean loginKeyboardPrimed;
    private final Handler mainHandler;
    private final go2 mutex;
    private int pollingCount;
    private ImageView virtualCursor;
    private WebView webView;

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.WebViewResolver$get$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.WebViewResolver", f = "WebViewResolver.kt", l = {83}, m = "get")
    public static final class AnonymousClass1 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewResolver.this.get(null, null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.WebViewResolver$getResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.WebViewResolver", f = "WebViewResolver.kt", l = {534, 98}, m = "getResult")
    public static final class C04881 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C04881(qj0<? super C04881> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewResolver.this.getResult(null, null, null, null, null, null, false, this);
        }
    }

    public WebViewResolver(Context context) {
        xv1.f(context, "context");
        this.context = context;
        this.mutex = new jo2();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.TAG = "Cine24hBypass";
        this.deferredLoadHeaders = k21.R;
        this.isTv = context.getPackageManager().hasSystemFeature("android.software.leanback");
        this.challengeKeywords = jc0.v("Just a moment...", "cf-browser-verification", "challenge-running", "Checking your browser", "cloudflare");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkChallengeStatus(final WebView webView, final String str, final tf1 tf1Var, final e40 e40Var, final String str2, final tf1 tf1Var2) {
        if (e40Var.i() || this.webView == null) {
            return;
        }
        final CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            cookie = "";
        }
        final String str3 = cookie;
        final boolean zW = c24.w(str3, "cf_clearance", false);
        if (webView != null) {
            webView.evaluateJavascript("(function() { return document.documentElement.innerHTML; })();", new ValueCallback() { // from class: v35
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebViewResolver.checkChallengeStatus$lambda$6(this.a, tf1Var, str, str3, zW, webView, tf1Var2, cookieManager, e40Var, str2, (String) obj);
                }
            });
        }
    }

    public static /* synthetic */ void checkChallengeStatus$default(WebViewResolver webViewResolver, WebView webView, String str, tf1 tf1Var, e40 e40Var, String str2, tf1 tf1Var2, int i, Object obj) {
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            tf1Var2 = null;
        }
        webViewResolver.checkChallengeStatus(webView, str, tf1Var, e40Var, str2, tf1Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkChallengeStatus$lambda$6(WebViewResolver webViewResolver, tf1 tf1Var, String str, String str2, boolean z, WebView webView, tf1 tf1Var2, CookieManager cookieManager, e40 e40Var, String str3, String str4) {
        boolean z2;
        String string;
        xv1.f(webViewResolver, "this$0");
        xv1.f(str, "$currentUrl");
        xv1.f(str2, "$cookies");
        xv1.f(e40Var, "$continuation");
        boolean zBooleanValue = false;
        String strQ = (str4 == null || (string = c24.p0(str4).toString()) == null) ? "" : k24.q(k24.q(k24.q(c24.U(string, "\""), "\\u003C", "<", false), "\\\"", "\"", false), "\\n", "\n", false);
        List<String> list = webViewResolver.challengeKeywords;
        if (list != null && list.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            } else if (c24.w(strQ, (String) it.next(), true)) {
                z2 = true;
                break;
            }
        }
        boolean z3 = c24.w(strQ, "article", false) || c24.w(strQ, "iframe", false) || c24.w(strQ, "TPost", false) || c24.w(strQ, "grid-item", false) || c24.w(strQ, "optnslst", false);
        if (tf1Var != null) {
            zBooleanValue = ((Boolean) tf1Var.invoke(str, strQ, str2)).booleanValue();
        } else if ((!z2 && z3 && strQ.length() > 1000) || z) {
            zBooleanValue = true;
        }
        if (!webViewResolver.isTv && !webViewResolver.loginKeyboardPrimed && c24.w(str, "/login", true)) {
            webViewResolver.loginKeyboardPrimed = true;
            webViewResolver.primeLoginFocus(webView);
        }
        String str5 = tf1Var2 != null ? (String) tf1Var2.invoke(str, strQ, str2) : null;
        if (str5 != null && !c24.J(str5) && webView != null) {
            webView.evaluateJavascript(str5, null);
        }
        if (zBooleanValue) {
            cookieManager.flush();
            if (e40Var.a()) {
                webViewResolver.finalizeResult(webView, strQ, str, str3, e40Var);
                return;
            }
            return;
        }
        String str6 = strQ;
        if (webViewResolver.dialog == null && webViewResolver.getActivityContext() != null && (z2 || (webViewResolver.pollingCount >= 2 && !z3))) {
            webViewResolver.showVisibleChallenge(e40Var);
        }
        int i = webViewResolver.pollingCount + 1;
        webViewResolver.pollingCount = i;
        if (i < 80) {
            webViewResolver.mainHandler.postDelayed(new as1(webViewResolver, webView, str, tf1Var, e40Var, str3, tf1Var2), 2000L);
        } else if (e40Var.a()) {
            webViewResolver.finalizeResult(webView, str6, str, str3, e40Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkChallengeStatus$lambda$6$lambda$5(WebViewResolver webViewResolver, WebView webView, String str, tf1 tf1Var, e40 e40Var, String str2, tf1 tf1Var2) {
        xv1.f(webViewResolver, "this$0");
        xv1.f(str, "$currentUrl");
        xv1.f(e40Var, "$continuation");
        webViewResolver.checkChallengeStatus(webView, str, tf1Var, e40Var, str2, tf1Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanup() {
        WebViewResolver$cleanup$action$1 webViewResolver$cleanup$action$1 = new WebViewResolver$cleanup$action$1(this);
        if (xv1.a(Looper.myLooper(), Looper.getMainLooper())) {
            webViewResolver$cleanup$action$1.invoke();
        } else {
            this.mainHandler.post(new er4(webViewResolver$cleanup$action$1, 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cleanup$lambda$23(bf1 bf1Var) {
        xv1.f(bf1Var, "$tmp0");
        bf1Var.invoke();
    }

    private final void finalizeResult(WebView webView, final String str, final String str2, String str3, final e40 e40Var) {
        if (str3 != null && !c24.J(str3) && webView != null) {
            webView.evaluateJavascript(str3, new ValueCallback() { // from class: w35
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebViewResolver.finalizeResult$lambda$7(e40Var, str, str2, this, (String) obj);
                }
            });
            return;
        }
        e40Var.resumeWith(new Result(cd2.p("<html>", str, "</html>"), null, str2, 2, null));
        cleanup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finalizeResult$lambda$7(e40 e40Var, String str, String str2, WebViewResolver webViewResolver, String str3) {
        xv1.f(e40Var, "$continuation");
        xv1.f(str, "$html");
        xv1.f(webViewResolver, "this$0");
        if (e40Var.a()) {
            e40Var.resumeWith(new Result(cd2.p("<html>", str, "</html>"), str3 != null ? c24.p0(str3).toString() : null, str2));
        }
        webViewResolver.cleanup();
    }

    private final Activity findActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object get$default(WebViewResolver webViewResolver, String str, Map map, tf1 tf1Var, rf1 rf1Var, tf1 tf1Var2, boolean z, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            map = k21.R;
        }
        Map map2 = map;
        tf1 tf1Var3 = (i & 4) != 0 ? null : tf1Var;
        rf1 rf1Var2 = (i & 8) != 0 ? null : rf1Var;
        tf1 tf1Var4 = (i & 16) != 0 ? null : tf1Var2;
        if ((i & 32) != 0) {
            z = false;
        }
        return webViewResolver.get(str, map2, tf1Var3, rf1Var2, tf1Var4, z, qj0Var);
    }

    private final Activity getActivityContext() {
        return findActivity(this.context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getResult$default(WebViewResolver webViewResolver, String str, Map map, tf1 tf1Var, rf1 rf1Var, String str2, tf1 tf1Var2, boolean z, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            map = k21.R;
        }
        return webViewResolver.getResult(str, map, (i & 4) != 0 ? null : tf1Var, (i & 8) != 0 ? null : rf1Var, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : tf1Var2, (i & 64) != 0 ? false : z, qj0Var);
    }

    private final void primeLoginFocus(WebView webView) {
        if (webView == null) {
            return;
        }
        webView.post(new my3(webView, this, 17));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void primeLoginFocus$lambda$17(WebView webView, WebViewResolver webViewResolver) {
        xv1.f(webViewResolver, "this$0");
        webView.requestFocus();
        webView.requestFocusFromTouch();
        webViewResolver.showSoftKeyboard(webView);
        webView.evaluateJavascript("(function(){var el=document.querySelector('input[name=\"username\"], input[type=\"text\"], input:not([type]), input[type=\"email\"]'); if(el){el.focus(); el.click();} return true;})();", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetJavaScriptEnabled"})
    public final void setupWebView(String str, Map<String, String> map, tf1 tf1Var, rf1 rf1Var, String str2, tf1 tf1Var2, boolean z, e40 e40Var) {
        WebView webView = new WebView(this.context);
        webView.setBackgroundColor(-1);
        webView.setFocusable(!this.isTv);
        webView.setFocusableInTouchMode(!this.isTv);
        webView.setClickable(true);
        if (this.isTv) {
            webView.setLayerType(1, null);
        }
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setUserAgentString(NetworkClient.USER_AGENT);
        settings.setMixedContentMode(0);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(false);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        if (!this.isTv) {
            webView.setOnTouchListener(new hz0(this, 2));
        }
        webView.setWebChromeClient(new WebChromeClient() { // from class: com.streamflixreborn.streamflix.utils.WebViewResolver$setupWebView$1$3
            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView webView2, boolean z2, boolean z3, Message message) {
                String unused = this.this$0.TAG;
                return false;
            }
        });
        webView.setWebViewClient(new WebViewResolver$setupWebView$1$4(rf1Var, this, str, tf1Var, e40Var, str2, tf1Var2));
        this.webView = webView;
        if (z && getActivityContext() != null) {
            this.deferredLoadUrl = str;
            this.deferredLoadHeaders = map;
            showVisibleChallenge(e40Var);
        } else {
            WebView webView2 = this.webView;
            if (webView2 != null) {
                webView2.loadUrl(str, new HashMap(map));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupWebView$lambda$3$lambda$2(WebViewResolver webViewResolver, View view, MotionEvent motionEvent) {
        xv1.f(webViewResolver, "this$0");
        view.requestFocus();
        view.requestFocusFromTouch();
        webViewResolver.showSoftKeyboard(view);
        return false;
    }

    private final void showSoftKeyboard(View view) {
        if (view == null) {
            return;
        }
        Object systemService = this.context.getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.showSoftInput(view, 1);
    }

    private final void showVisibleChallenge(e40 e40Var) {
        if (this.dialog != null || this.webView == null) {
            return;
        }
        this.mainHandler.post(new my3(this, e40Var, 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVisibleChallenge$lambda$16(final WebViewResolver webViewResolver, final e40 e40Var) {
        Window window;
        String str;
        xv1.f(webViewResolver, "this$0");
        xv1.f(e40Var, "$continuation");
        try {
            final Activity activityContext = webViewResolver.getActivityContext();
            if (activityContext == null) {
                return;
            }
            RelativeLayout relativeLayout = new RelativeLayout(activityContext) { // from class: com.streamflixreborn.streamflix.utils.WebViewResolver$showVisibleChallenge$1$rootContainer$1
                @Override // android.view.ViewGroup, android.view.View
                public boolean dispatchKeyEvent(KeyEvent keyEvent) {
                    xv1.f(keyEvent, "event");
                    if (keyEvent.getAction() == 0) {
                        if (webViewResolver.isTv) {
                            int keyCode = keyEvent.getKeyCode();
                            if (keyCode != 66) {
                                switch (keyCode) {
                                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                                        webViewResolver.cursorY -= 45.0f;
                                        webViewResolver.updateCursorPosition();
                                        return true;
                                    case 20:
                                        webViewResolver.cursorY += 45.0f;
                                        webViewResolver.updateCursorPosition();
                                        return true;
                                    case 21:
                                        webViewResolver.cursorX -= 45.0f;
                                        webViewResolver.updateCursorPosition();
                                        return true;
                                    case 22:
                                        webViewResolver.cursorX += 45.0f;
                                        webViewResolver.updateCursorPosition();
                                        return true;
                                }
                            }
                            String unused = webViewResolver.TAG;
                            webViewResolver.simulateHumanMouseClick();
                            return true;
                        }
                        if (keyEvent.getKeyCode() == 4) {
                            String unused2 = webViewResolver.TAG;
                            AlertDialog alertDialog = webViewResolver.dialog;
                            if (alertDialog != null) {
                                alertDialog.cancel();
                            }
                            return true;
                        }
                    }
                    return super.dispatchKeyEvent(keyEvent);
                }
            };
            relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            relativeLayout.setBackgroundColor(-16777216);
            relativeLayout.setFocusable(webViewResolver.isTv);
            relativeLayout.setFocusableInTouchMode(webViewResolver.isTv);
            if (webViewResolver.isTv) {
                Button button = new Button(activityContext);
                button.setId(View.generateViewId());
                button.setText("Complete the check in the window, then press Back.");
                button.setBackgroundColor(Color.parseColor("#4CAF50"));
                button.setTextColor(-1);
                button.setTextSize(20.0f);
                button.setStateListAnimator(null);
                button.setFocusable(false);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, 200);
                layoutParams.addRule(10);
                relativeLayout.addView(button, layoutParams);
                FrameLayout frameLayout = new FrameLayout(activityContext);
                frameLayout.setId(View.generateViewId());
                frameLayout.setBackgroundColor(-1);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams2.addRule(3, button.getId());
                relativeLayout.addView(frameLayout, layoutParams2);
                WebView webView = webViewResolver.webView;
                ViewParent parent = webView != null ? webView.getParent() : null;
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(webViewResolver.webView);
                }
                frameLayout.addView(webViewResolver.webView, new FrameLayout.LayoutParams(-1, -1));
                ImageView imageView = new ImageView(activityContext);
                imageView.setImageResource(R.drawable.ic_menu_mylocation);
                imageView.setColorFilter(-65536);
                imageView.setLayoutParams(new FrameLayout.LayoutParams(80, 80));
                imageView.setElevation(100.0f);
                webViewResolver.virtualCursor = imageView;
                relativeLayout.addView(imageView);
            } else {
                WebView webView2 = webViewResolver.webView;
                ViewParent parent2 = webView2 != null ? webView2.getParent() : null;
                ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(webViewResolver.webView);
                }
                relativeLayout.addView(webViewResolver.webView, new RelativeLayout.LayoutParams(-1, -1));
            }
            AlertDialog alertDialogCreate = new AlertDialog.Builder(activityContext, R.style.Theme.DeviceDefault.NoActionBar.Fullscreen).setView(relativeLayout).setCancelable(true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: x35
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    WebViewResolver.showVisibleChallenge$lambda$16$lambda$12(this.R, e40Var, dialogInterface);
                }
            }).create();
            webViewResolver.dialog = alertDialogCreate;
            if (alertDialogCreate != null) {
                alertDialogCreate.show();
            }
            if (webViewResolver.isTv) {
                relativeLayout.post(new my3(webViewResolver, relativeLayout, 16));
            }
            if (webViewResolver.isTv && (str = webViewResolver.deferredLoadUrl) != null && !c24.J(str)) {
                Map<String, String> map = webViewResolver.deferredLoadHeaders;
                webViewResolver.deferredLoadUrl = null;
                webViewResolver.deferredLoadHeaders = k21.R;
                WebView webView3 = webViewResolver.webView;
                if (webView3 != null) {
                    webView3.post(new rk3(webViewResolver, str, map, 12));
                }
            }
            if (webViewResolver.isTv) {
                return;
            }
            AlertDialog alertDialog = webViewResolver.dialog;
            if (alertDialog != null && (window = alertDialog.getWindow()) != null) {
                window.setSoftInputMode(21);
            }
            WebView webView4 = webViewResolver.webView;
            if (webView4 != null) {
                webView4.requestFocus(130);
            }
            WebView webView5 = webViewResolver.webView;
            if (webView5 != null) {
                webView5.post(new j73(webViewResolver, 22));
            }
        } catch (Exception e) {
            Log.e(webViewResolver.TAG, "[WebView] CRITICAL UI ERROR", e);
            webViewResolver.cleanup();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVisibleChallenge$lambda$16$lambda$12(WebViewResolver webViewResolver, e40 e40Var, DialogInterface dialogInterface) {
        xv1.f(webViewResolver, "this$0");
        xv1.f(e40Var, "$continuation");
        if (e40Var.a()) {
            String url = webViewResolver.deferredLoadUrl;
            if (url == null) {
                WebView webView = webViewResolver.webView;
                url = webView != null ? webView.getUrl() : null;
            }
            e40Var.resumeWith(new Result("<html><body>User cancelled</body></html>", null, url, 2, null));
        }
        webViewResolver.cleanup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVisibleChallenge$lambda$16$lambda$13(WebViewResolver webViewResolver, WebViewResolver$showVisibleChallenge$1$rootContainer$1 webViewResolver$showVisibleChallenge$1$rootContainer$1) {
        xv1.f(webViewResolver, "this$0");
        xv1.f(webViewResolver$showVisibleChallenge$1$rootContainer$1, "$rootContainer");
        webViewResolver.cursorX = webViewResolver$showVisibleChallenge$1$rootContainer$1.getWidth() / 2.0f;
        webViewResolver.cursorY = webViewResolver$showVisibleChallenge$1$rootContainer$1.getHeight() / 2.0f;
        webViewResolver.updateCursorPosition();
        webViewResolver$showVisibleChallenge$1$rootContainer$1.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVisibleChallenge$lambda$16$lambda$14(WebViewResolver webViewResolver, String str, Map map) {
        xv1.f(webViewResolver, "this$0");
        xv1.f(map, "$pendingHeaders");
        WebView webView = webViewResolver.webView;
        if (webView != null) {
            webView.loadUrl(str, new HashMap(map));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVisibleChallenge$lambda$16$lambda$15(WebViewResolver webViewResolver) {
        xv1.f(webViewResolver, "this$0");
        WebView webView = webViewResolver.webView;
        if (webView != null) {
            webView.requestFocusFromTouch();
        }
        webViewResolver.showSoftKeyboard(webViewResolver.webView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void simulateHumanMouseClick() {
        final WebView webView = this.webView;
        if (webView != null) {
            int[] iArr = new int[2];
            webView.getLocationOnScreen(iArr);
            final float f = this.cursorX - iArr[0];
            final float f2 = this.cursorY - iArr[1];
            final long jUptimeMillis = SystemClock.uptimeMillis();
            final MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = 0;
            pointerProperties.toolType = 3;
            final MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.x = f;
            pointerCoords.y = f2;
            pointerCoords.pressure = 1.0f;
            pointerCoords.size = 1.0f;
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 7, 1, new MotionEvent.PointerProperties[]{pointerProperties}, new MotionEvent.PointerCoords[]{pointerCoords}, 0, 0, 1.0f, 1.0f, 0, 0, 8194, 0);
            webView.dispatchGenericMotionEvent(motionEventObtain);
            motionEventObtain.recycle();
            final MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 1, new MotionEvent.PointerProperties[]{pointerProperties}, new MotionEvent.PointerCoords[]{pointerCoords}, 0, 0, 1.0f, 1.0f, 0, 0, 8194, 0);
            webView.dispatchTouchEvent(motionEventObtain2);
            this.mainHandler.postDelayed(new Runnable() { // from class: u35
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewResolver.simulateHumanMouseClick$lambda$22$lambda$21(pointerCoords, jUptimeMillis, pointerProperties, webView, motionEventObtain2, this, f, f2);
                }
            }, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void simulateHumanMouseClick$lambda$22$lambda$21(MotionEvent.PointerCoords pointerCoords, long j, MotionEvent.PointerProperties pointerProperties, WebView webView, MotionEvent motionEvent, WebViewResolver webViewResolver, float f, float f2) {
        xv1.f(pointerCoords, "$coordM");
        xv1.f(pointerProperties, "$propM");
        xv1.f(webView, "$wv");
        xv1.f(webViewResolver, "this$0");
        pointerCoords.x += 1.0f;
        pointerCoords.y += 1.0f;
        MotionEvent motionEventObtain = MotionEvent.obtain(j, SystemClock.uptimeMillis(), 1, 1, new MotionEvent.PointerProperties[]{pointerProperties}, new MotionEvent.PointerCoords[]{pointerCoords}, 0, 0, 1.0f, 1.0f, 0, 0, 8194, 0);
        webView.dispatchTouchEvent(motionEventObtain);
        motionEvent.recycle();
        motionEventObtain.recycle();
        CookieManager.getInstance().flush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCursorPosition() {
        ImageView imageView = this.virtualCursor;
        if (imageView != null) {
            float f = 40;
            imageView.setTranslationX(this.cursorX - f);
            imageView.setTranslationY(this.cursorY - f);
            imageView.bringToFront();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object get(String str, Map<String, String> map, tf1 tf1Var, rf1 rf1Var, tf1 tf1Var2, boolean z, qj0<? super String> qj0Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object result = anonymousClass2.result;
        Object obj = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(result);
            anonymousClass2.label = 1;
            result = getResult(str, map, tf1Var, rf1Var, null, tf1Var2, z, anonymousClass2);
            if (result == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(result);
        }
        return ((Result) result).getHtml();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ee A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:13:0x0039, B:28:0x00ea, B:30:0x00ee, B:32:0x0101), top: B:41:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0101 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #1 {all -> 0x003e, blocks: (B:13:0x0039, B:28:0x00ea, B:30:0x00ee, B:32:0x0101), top: B:41:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00ee, please report this as an issue */
    public final Object getResult(String str, Map<String, String> map, tf1 tf1Var, rf1 rf1Var, String str2, tf1 tf1Var2, boolean z, qj0<? super Result> qj0Var) throws Throwable {
        C04881 c04881;
        go2 go2Var;
        String str3;
        tf1 tf1Var3;
        boolean z2;
        Map<String, String> map2;
        tf1 tf1Var4;
        rf1 rf1Var2;
        WebViewResolver webViewResolver;
        String str4;
        go2 go2Var2;
        WebViewResolver webViewResolver2;
        String str5;
        Result result;
        if (qj0Var instanceof C04881) {
            c04881 = (C04881) qj0Var;
            int i = c04881.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04881.label = i - Integer.MIN_VALUE;
            } else {
                c04881 = new C04881(qj0Var);
            }
        } else {
            c04881 = new C04881(qj0Var);
        }
        Object objF = c04881.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04881.label;
        try {
            if (i2 == 0) {
                o56.d(objF);
                go2 go2Var3 = this.mutex;
                c04881.L$0 = this;
                c04881.L$1 = str;
                c04881.L$2 = map;
                c04881.L$3 = tf1Var;
                c04881.L$4 = rf1Var;
                c04881.L$5 = str2;
                c04881.L$6 = tf1Var2;
                c04881.L$7 = go2Var3;
                c04881.Z$0 = z;
                c04881.label = 1;
                jo2 jo2Var = (jo2) go2Var3;
                if (jo2Var.d(c04881) != tk0Var) {
                    go2Var = jo2Var;
                    str3 = str2;
                    tf1Var3 = tf1Var2;
                    z2 = z;
                    map2 = map;
                    tf1Var4 = tf1Var;
                    rf1Var2 = rf1Var;
                    webViewResolver = this;
                    str4 = str;
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c04881.L$2;
                str5 = (String) c04881.L$1;
                webViewResolver2 = (WebViewResolver) c04881.L$0;
                try {
                    o56.d(objF);
                    result = (Result) objF;
                    if (result == null) {
                        Log.e(webViewResolver2.TAG, "[WebView] Global Timeout for " + str5);
                    }
                    if (result == null) {
                        result = new Result("<html><body>Timeout</body></html>", null, str5, 2, null);
                    }
                    ((jo2) go2Var2).e(null);
                    return result;
                } catch (Throwable th) {
                    th = th;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            boolean z3 = c04881.Z$0;
            go2Var = (go2) c04881.L$7;
            tf1 tf1Var5 = (tf1) c04881.L$6;
            String str6 = (String) c04881.L$5;
            rf1 rf1Var3 = (rf1) c04881.L$4;
            tf1 tf1Var6 = (tf1) c04881.L$3;
            Map<String, String> map3 = (Map) c04881.L$2;
            String str7 = (String) c04881.L$1;
            WebViewResolver webViewResolver3 = (WebViewResolver) c04881.L$0;
            o56.d(objF);
            str3 = str6;
            webViewResolver = webViewResolver3;
            rf1Var2 = rf1Var3;
            str4 = str7;
            tf1Var4 = tf1Var6;
            map2 = map3;
            z2 = z3;
            tf1Var3 = tf1Var5;
            String str8 = webViewResolver.TAG;
            webViewResolver.pollingCount = 0;
            webViewResolver.loginKeyboardPrimed = false;
            WebViewResolver$getResult$2$result$1 webViewResolver$getResult$2$result$1 = new WebViewResolver$getResult$2$result$1(webViewResolver, str4, map2, tf1Var4, rf1Var2, str3, tf1Var3, z2, null);
            c04881.L$0 = webViewResolver;
            c04881.L$1 = str4;
            c04881.L$2 = go2Var;
            c04881.L$3 = null;
            c04881.L$4 = null;
            c04881.L$5 = null;
            c04881.L$6 = null;
            c04881.L$7 = null;
            c04881.label = 2;
            objF = d96.f(120000L, webViewResolver$getResult$2$result$1, c04881);
            if (objF != tk0Var) {
                go2Var2 = go2Var;
                webViewResolver2 = webViewResolver;
                str5 = str4;
                result = (Result) objF;
                if (result == null) {
                    Log.e(webViewResolver2.TAG, "[WebView] Global Timeout for " + str5);
                }
                if (result == null) {
                    result = new Result("<html><body>Timeout</body></html>", null, str5, 2, null);
                }
                ((jo2) go2Var2).e(null);
                return result;
            }
            return tk0Var;
        } catch (Throwable th2) {
            th = th2;
            go2Var2 = go2Var;
            ((jo2) go2Var2).e(null);
            throw th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Result {
        private final String evaluatedValue;
        private final String finalUrl;
        private final String html;

        public Result(String str, String str2, String str3) {
            xv1.f(str, "html");
            this.html = str;
            this.evaluatedValue = str2;
            this.finalUrl = str3;
        }

        public static /* synthetic */ Result copy$default(Result result, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = result.html;
            }
            if ((i & 2) != 0) {
                str2 = result.evaluatedValue;
            }
            if ((i & 4) != 0) {
                str3 = result.finalUrl;
            }
            return result.copy(str, str2, str3);
        }

        public final String component1() {
            return this.html;
        }

        public final String component2() {
            return this.evaluatedValue;
        }

        public final String component3() {
            return this.finalUrl;
        }

        public final Result copy(String str, String str2, String str3) {
            xv1.f(str, "html");
            return new Result(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Result)) {
                return false;
            }
            Result result = (Result) obj;
            return xv1.a(this.html, result.html) && xv1.a(this.evaluatedValue, result.evaluatedValue) && xv1.a(this.finalUrl, result.finalUrl);
        }

        public final String getEvaluatedValue() {
            return this.evaluatedValue;
        }

        public final String getFinalUrl() {
            return this.finalUrl;
        }

        public final String getHtml() {
            return this.html;
        }

        public int hashCode() {
            int iHashCode = this.html.hashCode() * 31;
            String str = this.evaluatedValue;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.finalUrl;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String str = this.html;
            String str2 = this.evaluatedValue;
            return sc0.i(t00.t("Result(html=", str, ", evaluatedValue=", str2, ", finalUrl="), this.finalUrl, ")");
        }

        public /* synthetic */ Result(String str, String str2, String str3, int i, tp0 tp0Var) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }
}

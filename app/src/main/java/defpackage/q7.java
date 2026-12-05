package defpackage;

import android.R;
import android.hardware.camera2.CameraCaptureSession;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.media3.ui.DefaultTimeBar;
import com.google.android.material.button.MaterialButton;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PluginsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q7 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ q7(zr0 zr0Var, wm wmVar, ca4 ca4Var, vl vlVar) {
        this.R = 11;
        this.S = zr0Var;
        this.T = wmVar;
        this.U = vlVar;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r3v7, types: [df1, u02] */
    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        Object obj;
        int i = 3;
        WebView webView = null;
        int i2 = 0;
        boolean zBooleanValue = true;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        switch (this.R) {
            case 0:
                v7 v7Var = (v7) this.S;
                FrameLayout frameLayout = (FrameLayout) this.T;
                ProgressBar progressBar = (ProgressBar) this.U;
                if (v7Var.H) {
                    return;
                }
                try {
                    WebView webView2 = new WebView(v7Var.a);
                    v7Var.m = webView2;
                    webView2.setBackgroundColor(-16777216);
                    v7Var.E.a(webView2);
                    webView2.setDownloadListener(new f6(v7Var, c == true ? 1 : 0));
                    if (v7Var.e) {
                        try {
                            if (bd6.d("DOCUMENT_START_SCRIPT") && bd6.d("WEB_MESSAGE_LISTENER")) {
                                o35.b(webView2, "cbxAd", cu3.h("*"), new l7(v7Var, i2));
                                o35.a(webView2, "(function(){if(window.__cbxFind)return;window.__cbxFind=1;\nvar NEG=/^(x|\\u00d7|\\u2715|\\u2716|close|sluiten|skip|cancel|annuleren|no|nee|dismiss)$/i,\nPOS=/continu|doorgaan|verder|open|visit|bezoek|download|install|play|watch|start|get|learn|more|proceed|weiter|continuer|go\\b/i;\nfunction vis(e,w){var r=e.getBoundingClientRect();if(r.width<8||r.height<8)return null;\nif(r.bottom<0||r.right<0||r.top>w.innerHeight||r.left>w.innerWidth)return null;\nvar s=w.getComputedStyle(e);if(s.visibility==='hidden'||s.display==='none'||parseFloat(s.opacity)<0.1)return null;return r;}\nfunction cls(e){var c=e.className;return (c&&c.baseVal!==undefined?c.baseVal:(c||''))+' '+(e.id||'');}\nvar SEL='a[href],button,[onclick],[role=button],[role=link],input[type=button],input[type=submit]';\nfunction scan(doc,w,ox,oy,id,depth){var best=null,score=0,all=Math.max(1,w.innerWidth*w.innerHeight),\nels=doc.body?doc.body.getElementsByTagName('*'):[];\nfor(var i=0;i<els.length&&i<4000;i++){var e=els[i];if(e.closest&&e.closest('.rest'))continue;\nvar tag=e.tagName;if(tag==='IFRAME'||tag==='SCRIPT'||tag==='STYLE')continue;\nif(!(e.matches&&e.matches(SEL))){var c=w.getComputedStyle(e).cursor;if(c!=='pointer')continue;\nvar pe=e.parentElement;if(pe&&w.getComputedStyle(pe).cursor==='pointer')continue;}\nvar r=vis(e,w);if(!r)continue;\nvar t=(e.innerText||e.value||e.getAttribute('aria-label')||'').trim();\nif(NEG.test(t)||/close|dismiss|skip/i.test(cls(e)))continue;\nvar s=Math.min(r.width*r.height,all)/all+(POS.test(t)?1:0)+(e.tagName==='A'?0.2:0);\nif(s>score){score=s;best={r:r,t:t.slice(0,40),h:e.href||''};}}\nif(best&&window.cbxAd)cbxAd.postMessage(JSON.stringify({id:id,s:score,t:best.t,h:String(best.h),\nx:ox+best.r.left+best.r.width/2,y:oy+best.r.top+best.r.height/2}));\nif(depth>6)return;\nvar fr=doc.querySelectorAll('iframe');for(var j=0;j<fr.length;j++){var f=fr[j],q=vis(f,w);if(!q||!f.contentWindow)continue;\nvar fx=ox+q.left+f.clientLeft,fy=oy+q.top+f.clientTop,d2=null;\ntry{d2=f.contentDocument;}catch(x){}\nif(d2)scan(d2,f.contentWindow,fx,fy,id,depth+1);\nelse f.contentWindow.postMessage({cbx:'find',id:id,ox:fx,oy:fy},'*');}}\naddEventListener('message',function(ev){var d=ev.data;if(!d||d.cbx!=='find')return;scan(document,window,d.ox,d.oy,d.id,0);});\n})();", cu3.h("*"));
                            }
                        } catch (Throwable th) {
                            o56.a(th);
                        }
                    }
                    webView2.setWebChromeClient(new t7(v7Var, frameLayout));
                    webView2.setWebViewClient(new u7(v7Var, progressBar, i2));
                    if (v7Var.e) {
                        webView2.setFocusable(false);
                        webView2.setFocusableInTouchMode(false);
                    }
                    frameLayout.addView(webView2, 0, new FrameLayout.LayoutParams(-1, -1));
                    webView = webView2;
                    break;
                } catch (Throwable unused) {
                }
                if (webView == null) {
                    v7Var.d(true);
                    return;
                }
                v7.m(v7Var, webView, frameLayout);
                c8 c8Var = c8.a;
                s sVar = new s(v7Var, webView, i);
                Handler handler = new Handler(Looper.getMainLooper());
                if (c8.e || !c8.c) {
                    handler.post(new d3(sVar, 2));
                    return;
                }
                g gVar = new g(new th3(), sVar, i);
                ArrayList arrayList = c8.f;
                synchronized (arrayList) {
                    arrayList.add(gVar);
                }
                handler.postDelayed(gVar, 500L);
                return;
            case 1:
                d26.c((th3) this.S, (WebView) this.T, (u02) this.U, null);
                return;
            case 2:
                k65 k65Var = (k65) this.S;
                aj2 aj2Var = (aj2) this.T;
                IOException iOException = (IOException) this.U;
                u8 u8Var = (u8) k65Var.T;
                u8Var.U.handlePrepareError(u8Var, aj2Var.b, aj2Var.c, iOException);
                return;
            case 3:
                th3 th3Var = (th3) this.S;
                ?? r1 = (u02) this.T;
                View view = (View) this.U;
                th3Var.R = true;
                r1.invoke();
                view.setPressed(false);
                return;
            case 4:
                t65 t65Var = (t65) this.S;
                mc1 mc1Var = (mc1) this.T;
                ko0 ko0Var = (ko0) this.U;
                ck ckVar = (ck) t65Var.T;
                int i3 = lw4.a;
                g71 g71Var = ((d71) ckVar).R;
                g71Var.H0 = mc1Var;
                ap0 ap0Var = g71Var.j0;
                u9 u9VarP = ap0Var.p();
                ap0Var.q(u9VarP, 1009, new xo0(u9VarP, mc1Var, ko0Var, c2 == true ? 1 : 0));
                return;
            case 5:
                BrowseActivity browseActivity = (BrowseActivity) this.S;
                String str = (String) this.T;
                List list = (List) this.U;
                int i4 = BrowseActivity.p1;
                xv1.f(list, "$cache");
                l46.c(pi5.a(browseActivity), null, new mp(browseActivity, str, list, (qj0) null), 3);
                return;
            case 6:
                ImageView imageView = (ImageView) this.S;
                String str2 = (String) this.T;
                TextView textView = (TextView) this.U;
                int i5 = BrowseActivity.p1;
                xv1.f(imageView, "$logo");
                xv1.f(str2, "$key");
                if (xv1.a(imageView.getTag(), str2)) {
                    textView.setVisibility(8);
                    textView.setAlpha(1.0f);
                    return;
                }
                return;
            case 7:
                k00 k00Var = (k00) this.S;
                Executor executor = (Executor) this.T;
                m10 m10Var = (m10) this.U;
                h00 h00Var = k00Var.x;
                ((HashSet) h00Var.b).add(m10Var);
                ((ArrayMap) h00Var.c).put(m10Var, executor);
                return;
            case 8:
                ((y10) this.S).a.onSurfacePrepared((CameraCaptureSession) this.T, (Surface) this.U);
                return;
            case 9:
                t65 t65Var2 = (t65) this.S;
                rz rzVar = (rz) this.T;
                tl3 tl3Var = (tl3) this.U;
                qp0 qp0Var = (qp0) t65Var2.T;
                if (qp0Var.S.f()) {
                    rzVar.o(qp0Var, new IOException("Canceled"));
                    return;
                } else {
                    rzVar.z(qp0Var, tl3Var);
                    return;
                }
            case 10:
                ((rz) this.T).o((qp0) ((t65) this.S).T, (Throwable) this.U);
                return;
            case 11:
                zr0 zr0Var = (zr0) this.S;
                wm wmVar = (wm) this.T;
                String str3 = wmVar.a;
                vl vlVar = (vl) this.U;
                zr0Var.getClass();
                Logger logger = zr0.f;
                try {
                    nk4 nk4VarA = zr0Var.c.a(str3);
                    if (nk4VarA == null) {
                        String str4 = "Transport backend '" + str3 + "' is not registered";
                        logger.warning(str4);
                        new IllegalArgumentException(str4);
                    } else {
                        ((bo3) zr0Var.e).q(new w40(zr0Var, wmVar, ((d70) nk4VarA).a(vlVar), c3 == true ? 1 : 0));
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    return;
                }
            case 12:
                hs0 hs0Var = (hs0) this.S;
                Runnable runnable = (Runnable) this.T;
                Runnable runnable2 = (Runnable) this.U;
                if (hs0Var.a0) {
                    runnable.run();
                    return;
                } else {
                    runnable2.run();
                    return;
                }
            case 13:
                qy0 qy0Var = (qy0) this.S;
                ((ry0) this.T).a(qy0Var.a, qy0Var.b, (Exception) this.U);
                return;
            case 14:
                oz0 oz0Var = (oz0) this.S;
                Runnable runnable3 = (Runnable) this.T;
                Runnable runnable4 = (Runnable) this.U;
                if (oz0Var.W) {
                    runnable3.run();
                    return;
                } else {
                    runnable4.run();
                    return;
                }
            case 15:
                q11 q11Var = (q11) this.S;
                ea6 ea6Var = (ea6) this.T;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.U;
                try {
                    tb1 tb1VarB = r86.b(q11Var.R);
                    if (tb1VarB == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    sb1 sb1Var = (sb1) ((m11) tb1VarB.b);
                    synchronized (sb1Var.U) {
                        sb1Var.W = threadPoolExecutor;
                        break;
                    }
                    ((m11) tb1VarB.b).a(new p11(ea6Var, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    ea6Var.b(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 16:
                t65 t65Var3 = (t65) this.S;
                l52 l52Var = (l52) this.T;
                l52 l52Var2 = (l52) this.U;
                bo2 bo2Var = (bo2) t65Var3.S;
                if (l52Var != null) {
                    bo2Var.g(l52Var);
                }
                bo2Var.d(l52Var2);
                return;
            case 17:
                md2 md2Var = (md2) this.S;
                pt1 pt1Var = (pt1) this.T;
                aj2 aj2Var2 = (aj2) this.U;
                ap0 ap0Var2 = md2Var.c;
                dj3 dj3VarF = pt1Var.f();
                jl2 jl2Var = ap0Var2.U;
                sz2 sz2Var = ap0Var2.X;
                sz2Var.getClass();
                jl2Var.getClass();
                jl2Var.b = st1.m(dj3VarF);
                if (!dj3VarF.isEmpty()) {
                    jl2Var.e = (aj2) dj3VarF.get(0);
                    aj2Var2.getClass();
                    jl2Var.f = aj2Var2;
                }
                if (((aj2) jl2Var.d) == null) {
                    jl2Var.d = jl2.h(sz2Var, (st1) jl2Var.b, (aj2) jl2Var.e, (nb4) jl2Var.a);
                }
                jl2Var.q(sz2Var.B0());
                return;
            case 18:
                ih2 ih2Var = (ih2) this.S;
                Runnable runnable5 = (Runnable) this.T;
                gg2 gg2Var = (gg2) this.U;
                ih2Var.getClass();
                runnable5.run();
                ih2Var.g.g.L(gg2Var);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                eh2 eh2Var = (eh2) this.S;
                gg2 gg2Var2 = (gg2) this.T;
                KeyEvent keyEvent = (KeyEvent) this.U;
                ih2 ih2Var2 = eh2Var.b;
                if (ih2Var2.g(gg2Var2)) {
                    ih2Var2.a(keyEvent, false);
                } else {
                    uh2 uh2Var = ih2Var2.h;
                    ai2 ai2Var = gg2Var2.a;
                    ai2Var.getClass();
                    uh2Var.getClass();
                    uh2Var.U(1, new kh2(uh2Var, 7), ai2Var, true);
                }
                eh2Var.a = null;
                return;
            case 20:
                ih2 ih2Var3 = (ih2) this.S;
                ki2 ki2Var = (ki2) this.T;
                hg2 hg2Var = (hg2) this.U;
                if (ih2Var3.h()) {
                    return;
                }
                l73 l73Var = ih2Var3.s;
                ki2Var.getClass();
                k06.n(l73Var, hg2Var);
                return;
            case 21:
                fj2 fj2Var = (fj2) this.S;
                ((gj2) this.T).c(fj2Var.a, fj2Var.b, (xc2) this.U);
                return;
            case 22:
                rt0 rt0Var = (rt0) this.S;
                Pair pair = (Pair) this.T;
                ((ap0) ((oj2) rt0Var.T).i).a(((Integer) pair.first).intValue(), (aj2) pair.second, (Exception) this.U);
                return;
            case 23:
                CardView cardView = (CardView) this.S;
                PlayerActivity playerActivity = (PlayerActivity) this.T;
                MaterialButton materialButton = (MaterialButton) this.U;
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(cardView, "$card");
                xv1.f(playerActivity, "this$0");
                xv1.f(materialButton, "$btn");
                if (cardView.getVisibility() == 0) {
                    ViewGroup viewGroup = (ViewGroup) playerActivity.findViewById(R.id.content);
                    if ((viewGroup != null ? viewGroup.findViewById(org.clipbox.player.R.id.tvSheetRoot) : null) != null) {
                        return;
                    }
                    ViewGroup viewGroup2 = (ViewGroup) playerActivity.findViewById(R.id.content);
                    if ((viewGroup2 != null ? viewGroup2.findViewById(org.clipbox.player.R.id.tvChooserRoot) : null) != null) {
                        return;
                    }
                    materialButton.requestFocus();
                    return;
                }
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                th3 th3Var2 = (th3) this.S;
                PlayerActivity playerActivity2 = (PlayerActivity) this.T;
                k9 k9Var = (k9) this.U;
                mi3 mi3Var2 = PlayerActivity.b9;
                if (th3Var2.R) {
                    return;
                }
                th3Var2.R = true;
                try {
                    k9Var.dismiss();
                    break;
                } catch (Throwable th3) {
                    o56.a(th3);
                }
                df6.o(playerActivity2, org.clipbox.player.R.string.subtitle_none_found, false);
                return;
            case 25:
                yh3 yh3Var = (yh3) this.S;
                l13 l13Var = (l13) this.T;
                CountDownLatch countDownLatch = (CountDownLatch) this.U;
                try {
                    objA = l13Var.b.getUrl();
                    break;
                } catch (Throwable th4) {
                    objA = o56.a(th4);
                }
                yh3Var.R = objA instanceof dm3 ? null : objA;
                countDownLatch.countDown();
                return;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                PlayerActivity playerActivity3 = (PlayerActivity) this.S;
                String str5 = (String) this.T;
                List list2 = (List) this.U;
                ArrayList arrayList2 = playerActivity3.K0;
                xv1.f(str5, "$key");
                xv1.f(list2, "$batch");
                if (xv1.a(playerActivity3.L0, str5) && playerActivity3.M0) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : list2) {
                        t73 t73Var = (t73) obj2;
                        if (arrayList2 == null || !arrayList2.isEmpty()) {
                            int size = arrayList2.size();
                            int i6 = 0;
                            do {
                                if (i6 < size) {
                                    obj = arrayList2.get(i6);
                                    i6++;
                                }
                            } while (!xv1.a(((t73) obj).c.getUrl(), t73Var.c.getUrl()));
                        }
                        arrayList3.add(obj2);
                    }
                    arrayList2.addAll(arrayList3);
                    a63 a63Var = playerActivity3.G0;
                    if (a63Var != null) {
                        a63Var.invoke();
                    }
                    if (playerActivity3.O0) {
                        String str6 = playerActivity3.L0;
                        int size2 = arrayList3.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList3.get(i2);
                            i2++;
                            t73 t73Var2 = (t73) obj3;
                            String url = t73Var2.c.getUrl();
                            if (!playerActivity3.R0.containsKey(url) && playerActivity3.S0.add(url)) {
                                l46.c(pi5.a(playerActivity3), null, new q3((KeyEvent.Callback) playerActivity3, url, (Object) t73Var2, (Object) str6, (qj0) null, 8), 3);
                            }
                        }
                    }
                    if (playerActivity3.O0 && !playerActivity3.Q0 && playerActivity3.D0 == null) {
                        playerActivity3.Q0 = true;
                        c5 c5Var = playerActivity3.q0;
                        if (c5Var != null) {
                            c5Var.a.postDelayed(new s23(c4 == true ? 1 : 0, str5, playerActivity3), 3000L);
                            return;
                        } else {
                            xv1.q("binding");
                            throw null;
                        }
                    }
                    return;
                }
                return;
            case 27:
                cx3 cx3Var = (cx3) this.S;
                Object obj4 = this.T;
                PluginsActivity pluginsActivity = (PluginsActivity) this.U;
                int i7 = PluginsActivity.r0;
                cx3Var.a(3);
                if (!(obj4 instanceof dm3)) {
                    a83 a83Var = (a83) obj4;
                    LinearLayout linearLayout = pluginsActivity.q0;
                    if (linearLayout == null) {
                        xv1.q("container");
                        throw null;
                    }
                    String str7 = a83Var.b;
                    if (c24.J(str7)) {
                        str7 = a83Var.a;
                    }
                    cx3.g(linearLayout, pluginsActivity.getString(org.clipbox.player.R.string.plugins_add_ok, str7), 0).h();
                    pluginsActivity.x();
                }
                if (em3.a(obj4) != null) {
                    LinearLayout linearLayout2 = pluginsActivity.q0;
                    if (linearLayout2 != null) {
                        cx3.g(linearLayout2, linearLayout2.getResources().getText(org.clipbox.player.R.string.plugins_add_failed), 0).h();
                        return;
                    } else {
                        xv1.q("container");
                        throw null;
                    }
                }
                return;
            case 28:
                PluginsActivity pluginsActivity2 = (PluginsActivity) this.S;
                String str8 = (String) this.T;
                cx3 cx3Var2 = (cx3) this.U;
                int i8 = PluginsActivity.r0;
                pluginsActivity2.runOnUiThread(new q7(cx3Var2, c83.b(pluginsActivity2, str8), pluginsActivity2, 27));
                return;
            default:
                eb3 eb3Var = (eb3) this.S;
                s42 s42Var = (s42) this.T;
                y65 y65Var = (y65) this.U;
                try {
                    zBooleanValue = ((Boolean) s42Var.get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused2) {
                }
                synchronized (eb3Var.k) {
                    try {
                        d65 d65VarA = wv1.a(y65Var.T);
                        String str9 = d65VarA.a;
                        if (eb3Var.c(str9) == y65Var) {
                            eb3Var.b(str9);
                        }
                        z62.d().getClass();
                        ArrayList arrayList4 = eb3Var.j;
                        int size3 = arrayList4.size();
                        while (i2 < size3) {
                            Object obj5 = arrayList4.get(i2);
                            i2++;
                            ((y51) obj5).b(d65VarA, zBooleanValue);
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                    break;
                }
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q7(th3 th3Var, bf1 bf1Var, View view) {
        this.R = 3;
        this.S = th3Var;
        this.T = (u02) bf1Var;
        this.U = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q7(th3 th3Var, WebView webView, df1 df1Var) {
        this.R = 1;
        this.S = th3Var;
        this.T = webView;
        this.U = (u02) df1Var;
    }

    public /* synthetic */ q7(Object obj, Object obj2, Object obj3, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
    }
}

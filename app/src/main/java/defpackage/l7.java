package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.AutoCompleteTextView;
import androidx.core.view.accessibility.AccessibilityManagerCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.widget.NestedScrollView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.CheckableImageButton;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l7 implements n35, xz, it2, zg3, b52, ts0, xt2, AccessibilityViewCommand, AccessibilityManagerCompat.TouchExplorationStateChangeListener, uq2, zt, nf1, ur1, ib2, hh2, xi2, ri0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ l7(u9 u9Var, int i, long j, long j2) {
        this.R = 8;
        this.S = u9Var;
    }

    @Override // defpackage.xz
    public Object D(wz wzVar) {
        k00 k00Var = (k00) this.S;
        k00Var.c.execute(new g(k00Var, wzVar, 9));
        return "updateSessionConfigAsync";
    }

    @Override // defpackage.xt2
    public r55 E(View view, r55 r55Var) {
        DetailActivity detailActivity = (DetailActivity) this.S;
        int i = DetailActivity.P0;
        xv1.f(view, "<anonymous parameter 0>");
        p55 p55Var = r55Var.a;
        detailActivity.x0 = p55Var.f(1).b;
        int i2 = p55Var.f(2).d;
        a5 a5Var = detailActivity.q0;
        if (a5Var == null) {
            xv1.q("binding");
            throw null;
        }
        a5Var.z.setPadding(0, detailActivity.x0, 0, 0);
        a5 a5Var2 = detailActivity.q0;
        if (a5Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        MaterialToolbar materialToolbar = a5Var2.z;
        ViewGroup.LayoutParams layoutParams = materialToolbar.getLayoutParams();
        layoutParams.height = detailActivity.x() + detailActivity.x0;
        materialToolbar.setLayoutParams(layoutParams);
        a5 a5Var3 = detailActivity.q0;
        if (a5Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        View view2 = a5Var3.A;
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        layoutParams2.height = detailActivity.x() + detailActivity.x0;
        view2.setLayoutParams(layoutParams2);
        a5 a5Var4 = detailActivity.q0;
        if (a5Var4 == null) {
            xv1.q("binding");
            throw null;
        }
        NestedScrollView nestedScrollView = a5Var4.l;
        int paddingLeft = nestedScrollView.getPaddingLeft();
        a5 a5Var5 = detailActivity.q0;
        if (a5Var5 == null) {
            xv1.q("binding");
            throw null;
        }
        int paddingTop = a5Var5.l.getPaddingTop();
        a5 a5Var6 = detailActivity.q0;
        if (a5Var6 != null) {
            nestedScrollView.setPadding(paddingLeft, paddingTop, a5Var6.l.getPaddingRight(), i2);
            return r55Var;
        }
        xv1.q("binding");
        throw null;
    }

    @Override // defpackage.ib2
    public int a(Object obj) {
        mc1 mc1Var = (mc1) this.S;
        wa2 wa2Var = (wa2) obj;
        String str = wa2Var.b;
        return ((str.equals(mc1Var.m) || str.equals(jb2.b(mc1Var))) && wa2Var.c(mc1Var, false)) ? 1 : 0;
    }

    @Override // defpackage.ri0
    public void accept(Object obj) {
        ((l73) obj).b((gz2) this.S);
    }

    @Override // defpackage.nf1
    public Object apply(Object obj) {
        xi4 xi4Var = (xi4) obj;
        ((je1) this.S).getClass();
        return xi4Var;
    }

    @Override // defpackage.zt
    public long b(long j) {
        bb1 bb1Var = (bb1) this.S;
        return lw4.i((j * ((long) bb1Var.e)) / 1000000, 0L, bb1Var.j - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zg3
    public int c(int i, int i2) {
        CategoryActivity categoryActivity = (CategoryActivity) this.S;
        ArrayList arrayList = CategoryActivity.Z0;
        RecyclerView recyclerView = categoryActivity.D0;
        if (recyclerView == null) {
            xv1.q("rv");
            throw null;
        }
        View viewFindFocus = recyclerView.findFocus();
        if (viewFindFocus != null) {
            RecyclerView recyclerView2 = categoryActivity.D0;
            if (recyclerView2 == null) {
                xv1.q("rv");
                throw null;
            }
            int iIndexOfChild = recyclerView2.indexOfChild(viewFindFocus);
            if (iIndexOfChild < 0) {
                for (ViewParent parent = viewFindFocus.getParent(); parent != 0; parent = parent.getParent()) {
                    RecyclerView recyclerView3 = categoryActivity.D0;
                    if (recyclerView3 == null) {
                        xv1.q("rv");
                        throw null;
                    }
                    if (parent.equals(recyclerView3)) {
                        break;
                    }
                    ViewParent parent2 = parent.getParent();
                    RecyclerView recyclerView4 = categoryActivity.D0;
                    if (recyclerView4 == null) {
                        xv1.q("rv");
                        throw null;
                    }
                    if (xv1.a(parent2, recyclerView4)) {
                        RecyclerView recyclerView5 = categoryActivity.D0;
                        if (recyclerView5 != null) {
                            iIndexOfChild = recyclerView5.indexOfChild((View) parent);
                            break;
                        }
                        xv1.q("rv");
                        throw null;
                    }
                }
            }
            if (iIndexOfChild >= 0) {
                int i3 = i - 1;
                if (i2 == i3) {
                    return iIndexOfChild;
                }
                if (i2 == iIndexOfChild) {
                    return i3;
                }
            }
        }
        return i2;
    }

    @Override // defpackage.ur1
    public void d(fu3 fu3Var) {
        ((ap3) this.S).d(fu3Var);
    }

    @Override // defpackage.uq2
    public void e(rq2 rq2Var, int i) {
        StringBuilder sb = (StringBuilder) this.S;
        if (rq2Var instanceof tm0) {
            sb.append(((tm0) rq2Var).M());
        } else if (rq2Var instanceof qd0) {
            sb.append(((qd0) rq2Var).M());
        } else if (rq2Var instanceof yy) {
            sb.append(((yy) rq2Var).M());
        }
    }

    @Override // defpackage.hh2
    public void f(fg2 fg2Var, int i) {
        fg2Var.f(i, (oz2) this.S);
    }

    public h30 g(ah2 ah2Var) throws IOException {
        d70 d70Var = (d70) this.S;
        URL url = (URL) ah2Var.R;
        if (Log.isLoggable(gj5.c("CctTransportBackend"), 4)) {
            String.format("Making request to: %s", url);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(d70Var.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.8 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) ah2Var.T;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    ze1 ze1Var = d70Var.a;
                    hl hlVar = (hl) ah2Var.S;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    dy1 dy1Var = (dy1) ze1Var.S;
                    sz1 sz1Var = new sz1(bufferedWriter, dy1Var.R, dy1Var.S, dy1Var.T, dy1Var.U);
                    sz1Var.a(hlVar);
                    sz1Var.c();
                    sz1Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    if (Log.isLoggable(gj5.c("CctTransportBackend"), 4)) {
                        String.format("Status Code: %d", numValueOf);
                    }
                    gj5.a("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    gj5.a("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new h30(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new h30(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            h30 h30Var = new h30(responseCode, null, em.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return h30Var;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (ConnectException e) {
            e = e;
            gj5.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new h30(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            gj5.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new h30(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            gj5.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new h30(400, null, 0L);
        } catch (o31 e4) {
            e = e4;
            gj5.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new h30(400, null, 0L);
        }
    }

    public boolean h(b11 b11Var, int i, Bundle bundle) {
        yi0 m35Var;
        ce ceVar = (ce) this.S;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((vu1) b11Var.S).j();
                Parcelable parcelable = (Parcelable) ((vu1) b11Var.S).t();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception unused) {
                return false;
            }
        }
        vu1 vu1Var = (vu1) b11Var.S;
        ClipData clipData = new ClipData(vu1Var.getDescription(), new ClipData.Item(vu1Var.g()));
        if (i2 >= 31) {
            m35Var = new m35(clipData, 2);
        } else {
            zi0 zi0Var = new zi0();
            zi0Var.S = clipData;
            zi0Var.T = 2;
            m35Var = zi0Var;
        }
        m35Var.s(vu1Var.k());
        m35Var.setExtras(bundle);
        return zz4.i(ceVar, m35Var.build()) == null;
    }

    @Override // defpackage.ts0
    public dj3 i(int i, aj4 aj4Var, int[] iArr) {
        qs0 qs0Var = (qs0) this.S;
        pt1 pt1VarL = st1.l();
        for (int i2 = 0; i2 < aj4Var.a; i2++) {
            pt1VarL.a(new ns0(i, aj4Var, i2, qs0Var, iArr[i2]));
        }
        return pt1VarL.f();
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        switch (this.R) {
            case 7:
                ((v9) obj).c((fo0) this.S);
                break;
            case 8:
                ((v9) obj).l((u9) this.S);
                break;
            case 9:
                ((v9) obj).getClass();
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            default:
                ((qz2) obj).onMetadata((zk2) this.S);
                break;
            case 16:
                ((qz2) obj).onTrackSelectionParametersChanged((jj4) this.S);
                break;
            case 17:
                ((qz2) obj).onAudioAttributesChanged((ui) this.S);
                break;
            case 18:
                ((qz2) obj).onCues((il0) this.S);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((qz2) obj).onMediaMetadataChanged(((d71) this.S).R.E0);
                break;
        }
    }

    @Override // defpackage.it2
    public void l(Object obj) {
        ((y00) this.S).h(obj);
    }

    @Override // defpackage.xi2
    public Object m(ih2 ih2Var, gg2 gg2Var, int i) {
        return ih2Var.j(gg2Var, (st1) this.S);
    }

    @Override // defpackage.n35
    public void onPostMessage(WebView webView, l35 l35Var, Uri uri, boolean z, xw1 xw1Var) {
        Object objA;
        int iR;
        v7 v7Var = (v7) this.S;
        xv1.f(webView, "<anonymous parameter 0>");
        xv1.f(uri, "<anonymous parameter 2>");
        xv1.f(xw1Var, "<anonymous parameter 4>");
        try {
            String strA = l35Var.a();
            if (strA == null) {
                return;
            } else {
                objA = new tw1(strA);
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        tw1 tw1Var = (tw1) objA;
        if (tw1Var != null) {
            ArrayList arrayList = v7Var.y;
            WebView webView2 = v7Var.m;
            if (webView2 != null && (iR = tw1Var.r(0, TranslateLanguage.INDONESIAN)) == v7Var.x && arrayList.size() < 50) {
                if (v7Var.B != iR) {
                    arrayList.add(tw1Var);
                    if (v7Var.D != iR) {
                        v7Var.D = iR;
                        webView2.postDelayed(new j7(v7Var, webView2, iR, 1), 150L);
                        return;
                    }
                    return;
                }
                if (!arrayList.isEmpty() || v7Var.v || v7Var.H) {
                    return;
                }
                arrayList.add(tw1Var);
                v7Var.B = 0;
                v7Var.e(webView2, iR);
            }
        }
    }

    @Override // androidx.core.view.accessibility.AccessibilityManagerCompat.TouchExplorationStateChangeListener
    public void onTouchExplorationStateChanged(boolean z) {
        jz0 jz0Var = (jz0) this.S;
        AutoCompleteTextView autoCompleteTextView = jz0Var.h;
        if (autoCompleteTextView == null || autoCompleteTextView.getInputType() != 0) {
            return;
        }
        CheckableImageButton checkableImageButton = jz0Var.d;
        int i = z ? 2 : 1;
        WeakHashMap weakHashMap = zz4.a;
        checkableImageButton.setImportantForAccessibility(i);
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        DrawerLayout drawerLayout = (DrawerLayout) this.S;
        if (!DrawerLayout.m(view) || drawerLayout.h(view) == 2) {
            return false;
        }
        drawerLayout.c(view, true);
        return true;
    }

    public /* synthetic */ l7(u9 u9Var, fo0 fo0Var) {
        this.R = 7;
        this.S = fo0Var;
    }

    public /* synthetic */ l7(u9 u9Var, Object obj, long j) {
        this.R = 9;
        this.S = obj;
    }

    public /* synthetic */ l7(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }
}

package defpackage;

import android.app.Activity;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.work.impl.WorkDatabase;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.clipbox.player.R;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p7 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    public /* synthetic */ p7(hs0 hs0Var, e01 e01Var, wz wzVar) {
        this.R = 5;
        Map map = Collections.EMPTY_MAP;
        this.S = hs0Var;
        this.T = e01Var;
        this.U = map;
        this.V = wzVar;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0258  */
    /* JADX WARN: Code duplicated, block: B:165:0x0363  */
    /* JADX WARN: Code duplicated, block: B:166:0x0365  */
    /* JADX WARN: Code duplicated, block: B:180:0x0397  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v21, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r4v11, types: [bf1, u02] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z;
        View childAt;
        int i;
        Integer num;
        Integer num2;
        ArrayList arrayList;
        boolean z2;
        int i2 = -1;
        int i3 = 0;
        switch (this.R) {
            case 0:
                FrameLayout frameLayout = (FrameLayout) this.S;
                yh3 yh3Var = (yh3) this.U;
                v7 v7Var = (v7) this.V;
                FrameLayout frameLayout2 = (FrameLayout) this.T;
                int i4 = 0;
                xn4.b(frameLayout, -1.0f, false, 8);
                View view = (View) yh3Var.R;
                if (view != null) {
                    xn4.b(view, -1.0f, false, 8);
                }
                LinearLayout linearLayout = v7Var.t;
                if (linearLayout != null) {
                    xn4.b(linearLayout, -1.0f, false, 8);
                }
                LinearLayout linearLayout2 = v7Var.t;
                if (linearLayout2 != null) {
                    ArrayList arrayList2 = (ArrayList) yg.v(new View[]{linearLayout2, frameLayout, yh3Var.R});
                    int size = arrayList2.size();
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        View view2 = (View) obj;
                        if (view2.getId() == -1) {
                            view2.setId(View.generateViewId());
                        }
                    }
                    frameLayout.setNextFocusLeftId(linearLayout2.getId());
                    linearLayout2.setNextFocusRightId(frameLayout.getId());
                    linearLayout2.setNextFocusLeftId(linearLayout2.getId());
                    linearLayout2.setNextFocusUpId(linearLayout2.getId());
                    frameLayout.setNextFocusUpId(frameLayout.getId());
                    View view3 = (View) yh3Var.R;
                    if (view3 != null) {
                        linearLayout2.setNextFocusDownId(view3.getId());
                        frameLayout.setNextFocusDownId(view3.getId());
                        view3.setNextFocusUpId(frameLayout.getId());
                    }
                }
                xn4.h(frameLayout2, 0.0f, 6);
                frameLayout.requestFocus();
                return;
            case 1:
                ((CameraCaptureSession.CaptureCallback) ((i00) this.S).b).onCaptureCompleted((CameraCaptureSession) this.T, (CaptureRequest) this.U, (TotalCaptureResult) this.V);
                return;
            case 2:
                ((CameraCaptureSession.CaptureCallback) ((i00) this.S).b).onCaptureProgressed((CameraCaptureSession) this.T, (CaptureRequest) this.U, (CaptureResult) this.V);
                return;
            case 3:
                ((CameraCaptureSession.CaptureCallback) ((i00) this.S).b).onCaptureFailed((CameraCaptureSession) this.T, (CaptureRequest) this.U, (CaptureFailure) this.V);
                return;
            case 4:
                r74 r74Var = (r74) this.S;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.T;
                rg0 rg0Var = (rg0) this.U;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.V;
                synchronized (r74Var.S) {
                    try {
                        if (atomicBoolean.get()) {
                            atomicBoolean2.set(true);
                        } else {
                            r74Var.K(rg0Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 5:
                hs0 hs0Var = (hs0) this.S;
                e01 e01Var = (e01) this.T;
                Map map = Collections.EMPTY_MAP;
                wz wzVar = (wz) this.V;
                try {
                    hs0Var.R.e(e01Var);
                    wzVar.a(null);
                    return;
                } catch (RuntimeException e) {
                    wzVar.b(e);
                    return;
                }
            case 6:
                oz0 oz0Var = (oz0) this.S;
                e01 e01Var2 = (e01) this.T;
                Map map2 = Collections.EMPTY_MAP;
                wz wzVar2 = (wz) this.V;
                try {
                    oz0Var.R.e(e01Var2);
                    wzVar2.a(null);
                    return;
                } catch (RuntimeException e2) {
                    wzVar2.b(e2);
                    return;
                }
            case 7:
                Activity activity = (Activity) this.S;
                View view4 = (View) this.T;
                ?? r3 = (u02) this.U;
                ?? r4 = (u02) this.V;
                xv1.f(view4, "$targetView");
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                bd6.a(activity, view4, r3, r4);
                return;
            case 8:
                yi2 yi2Var = (yi2) this.S;
                gg2 gg2Var = (gg2) this.T;
                ih2 ih2Var = (ih2) this.U;
                kq1 kq1Var = (kq1) this.V;
                r74 r74Var2 = yi2Var.g;
                try {
                    yi2Var.h.remove(gg2Var);
                    if (!ih2Var.h()) {
                        ui2 ui2Var = (ui2) gg2Var.d;
                        r26.h(ui2Var);
                        IBinder iBinderAsBinder = ((jq1) ui2Var.R).asBinder();
                        eg2 eg2VarK = ih2Var.k(gg2Var);
                        if (r74Var2.Z(gg2Var)) {
                            qi5.g("Controller " + gg2Var + " has sent connection request multiple times");
                        }
                        r74Var2.n(iBinderAsBinder, gg2Var, eg2VarK.a, eg2VarK.b);
                        ne1 ne1VarV = r74Var2.V(gg2Var);
                        if (ne1VarV == null) {
                            qi5.g("Ignoring connection request from unknown controller info");
                        } else {
                            l73 l73Var = ih2Var.s;
                            e73 e73VarA0 = yi2Var.A0(l73Var.f1());
                            st1 st1Var = eg2VarK.c;
                            if (st1Var == null) {
                                st1Var = ih2Var.x;
                            }
                            ct3 ct3Var = eg2VarK.a;
                            oz2 oz2Var = eg2VarK.b;
                            oz2 oz2VarQ = l73Var.q();
                            ih2Var.j.a.getClass();
                            dh0 dh0Var = new dh0(yi2Var, st1Var, ct3Var, oz2Var, oz2VarQ, new Bundle(Bundle.EMPTY), ih2Var.y, e73VarA0);
                            if (!ih2Var.h()) {
                                try {
                                    ((jq1) kq1Var).m0(ne1VarV.y(), dh0Var.a(gg2Var.c));
                                    z = true;
                                } catch (RemoteException unused) {
                                    z = false;
                                }
                                if (z) {
                                    try {
                                        if (!ih2Var.w || !ih2.i(gg2Var)) {
                                            ih2Var.e.getClass();
                                            break;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (!z) {
                                            try {
                                                ((jq1) kq1Var).z0();
                                                break;
                                            } catch (RemoteException unused2) {
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                if (z) {
                                    return;
                                }
                            }
                        }
                    }
                    try {
                        ((jq1) kq1Var).z0();
                        return;
                    } catch (RemoteException unused3) {
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z = false;
                }
                break;
            case 9:
                ih2 ih2Var2 = (ih2) this.S;
                du3 du3Var = (du3) this.T;
                ri0 ri0Var = (ri0) this.U;
                s42 s42Var = (s42) this.V;
                if (ih2Var2.h()) {
                    du3Var.l(null);
                    return;
                }
                try {
                    ri0Var.accept(s42Var);
                    du3Var.l(null);
                    return;
                } catch (Throwable th4) {
                    du3Var.k(th4);
                    return;
                }
            case 10:
                ih2 ih2Var3 = (ih2) this.S;
                wi2 wi2Var = (wi2) this.T;
                gg2 gg2Var2 = (gg2) this.U;
                List list = (List) this.V;
                if (ih2Var3.h()) {
                    return;
                }
                wi2Var.a(ih2Var3.s, gg2Var2, list);
                return;
            case 11:
                ((gj2) this.T).d(((fj2) this.S).a, (aj2) this.U, (xc2) this.V);
                return;
            case 12:
                PlayerActivity playerActivity = (PlayerActivity) this.S;
                View view5 = (View) this.T;
                RecyclerView recyclerView = (RecyclerView) this.U;
                en1 en1Var = (en1) this.V;
                mi3 mi3Var = PlayerActivity.b9;
                if (playerActivity.isFinishing() || playerActivity.isDestroyed() || view5.hasFocus()) {
                    return;
                }
                c adapter = recyclerView.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                VerticalGridView verticalGridView = recyclerView instanceof VerticalGridView ? (VerticalGridView) recyclerView : null;
                if (recyclerView.getVisibility() != 0 || itemCount <= 0 || verticalGridView == null) {
                    TabLayout tabLayout = (TabLayout) view5.findViewById(R.id.serverTabLayout);
                    if (tabLayout != null) {
                        View childAt2 = tabLayout.getChildAt(0);
                        ViewGroup viewGroup = childAt2 instanceof ViewGroup ? (ViewGroup) childAt2 : null;
                        if (viewGroup != null) {
                            int selectedTabPosition = tabLayout.getSelectedTabPosition();
                            childAt = viewGroup.getChildAt(selectedTabPosition < 0 ? 0 : selectedTabPosition);
                        } else {
                            childAt = null;
                        }
                    } else {
                        childAt = null;
                    }
                    if (childAt == null || !childAt.requestFocus()) {
                        view5.requestFocus();
                        return;
                    }
                    return;
                }
                Iterator it = en1Var.b.iterator();
                int i5 = 0;
                while (it.hasNext()) {
                    if (((rs3) it.next()).d) {
                        i2 = i5;
                        if (i2 < 0) {
                            i = 0;
                        } else {
                            i = i2;
                        }
                        verticalGridView.setSelectedPosition(i);
                        verticalGridView.requestFocus();
                        return;
                    }
                    i5++;
                }
                if (i2 < 0) {
                    i = 0;
                } else {
                    i = i2;
                }
                verticalGridView.setSelectedPosition(i);
                verticalGridView.requestFocus();
                return;
            case 13:
                PlayerActivity playerActivity2 = (PlayerActivity) this.S;
                String str = (String) this.T;
                String str2 = (String) this.U;
                String str3 = (String) this.V;
                c5 c5Var = playerActivity2.q0;
                if (c5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var.g.setVisibility(8);
                playerActivity2.B0(new n13(str, PlayerActivity.x2(str2), (String) null, 0.0d, (Double) null, false, 0, 0, 508));
                String strU4 = playerActivity2.u4(str3);
                if (strU4 == null) {
                    strU4 = PlayerActivity.w2(PlayerActivity.x2(str2));
                }
                playerActivity2.H7 = strU4;
                return;
            case 14:
                PlayerActivity playerActivity3 = (PlayerActivity) this.S;
                ArrayList arrayList3 = (ArrayList) this.T;
                String str4 = (String) this.U;
                String str5 = (String) this.V;
                String str6 = "";
                View viewFindViewById = playerActivity3.findViewById(R.id.blockingOverlay);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                if (arrayList3.isEmpty()) {
                    df6.o(playerActivity3, playerActivity3.e4() ? R.string.err_service_unavailable : R.string.subtitle_not_found, false);
                    return;
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    if (hashSet.add(((m13) obj2).c)) {
                        arrayList4.add(obj2);
                    }
                }
                if (str4 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    int size3 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        m13 m13Var = (m13) obj3;
                        String str7 = m13Var.i;
                        String str8 = m13Var.b;
                        if (str7 != null || k24.n(str8, str4) || ((str5 != null && k24.n(str8, str5)) || k24.u(str8, str4, true))) {
                            arrayList5.add(obj3);
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        arrayList4 = arrayList5;
                    }
                }
                try {
                    StreamSource streamSource = playerActivity3.D0;
                    String path = Uri.parse(streamSource != null ? streamSource.getUrl() : null).getPath();
                    if (path == null) {
                        path = "";
                    }
                    String upperCase = c24.g0(path, '/').toUpperCase(Locale.ROOT);
                    xv1.e(upperCase, "toUpperCase(...)");
                    str6 = upperCase;
                } catch (Exception unused4) {
                }
                MovieInfo movieInfo = playerActivity3.c3;
                Integer season = movieInfo != null ? movieInfo.getSeason() : null;
                MovieInfo movieInfo2 = playerActivity3.c3;
                Integer episode = movieInfo2 != null ? movieInfo2.getEpisode() : null;
                MovieInfo movieInfo3 = playerActivity3.c3;
                if (!xv1.a(movieInfo3 != null ? movieInfo3.getType() : null, "tv") || season == null || episode == null) {
                    num = season;
                    num2 = episode;
                    arrayList = arrayList4;
                } else {
                    String string = season.toString();
                    String string2 = episode.toString();
                    String strO = c24.O(2, string);
                    String strO2 = c24.O(2, string2);
                    arrayList = new ArrayList();
                    int size4 = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size4) {
                        int i8 = size4;
                        Object obj4 = arrayList4.get(i7);
                        int i9 = i7 + 1;
                        m13 m13Var2 = (m13) obj4;
                        Integer num3 = season;
                        Integer num4 = episode;
                        String upperCase2 = m13Var2.a.toUpperCase(Locale.ROOT);
                        xv1.e(upperCase2, "toUpperCase(...)");
                        boolean z3 = xv1.a(m13Var2.d, string) && xv1.a(m13Var2.e, string2);
                        if (c24.w(upperCase2, sc0.g("S", strO, "E", strO2), false) || c24.w(upperCase2, sc0.g("S", string, "E", string2), false)) {
                            z2 = true;
                        } else {
                            if (c24.w(upperCase2, string + "X" + strO2, false)) {
                                z2 = true;
                            } else {
                                if (c24.w(upperCase2, string + "X" + string2, false)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                        if (z3 || z2) {
                            arrayList.add(obj4);
                        }
                        size4 = i8;
                        i7 = i9;
                        season = num3;
                        episode = num4;
                    }
                    num = season;
                    num2 = episode;
                }
                if (arrayList.isEmpty() && !arrayList4.isEmpty()) {
                    df6.o(playerActivity3, R.string.player_no_episode_match, false);
                    PlayerActivity.f0(playerActivity3, arrayList4);
                    return;
                } else if (arrayList.isEmpty()) {
                    df6.o(playerActivity3, playerActivity3.e4() ? R.string.err_service_unavailable : R.string.subtitle_not_found, false);
                    return;
                } else {
                    PlayerActivity.f0(playerActivity3, ic0.o0(new e53(str6, num, num2), arrayList));
                    return;
                }
            case 15:
                List list2 = (List) this.S;
                d65 d65Var = (d65) this.T;
                hg0 hg0Var = (hg0) this.U;
                WorkDatabase workDatabase = (WorkDatabase) this.V;
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    ((jp3) it2.next()).d(d65Var.a);
                }
                np3.b(hg0Var, workDatabase, list2);
                return;
            case 16:
                ta4 ta4Var = (ta4) this.S;
                Surface surface = (Surface) this.T;
                zz zzVar = (zz) this.U;
                r54 r54Var = (r54) this.V;
                ej5.a("TextureViewImpl");
                w40 w40Var = ta4Var.l;
                if (w40Var != null) {
                    w40Var.c();
                    ta4Var.l = null;
                }
                surface.release();
                if (ta4Var.g == zzVar) {
                    ta4Var.g = null;
                }
                if (ta4Var.h == r54Var) {
                    ta4Var.h = null;
                    return;
                }
                return;
            default:
                th3 th3Var = (th3) this.S;
                View view6 = (View) this.T;
                fr4 fr4Var = (fr4) this.U;
                bf1 bf1Var = (bf1) this.V;
                if (th3Var.R || xv1.a(view6.getTag(R.id.tv_reveal_dismissing), Boolean.TRUE)) {
                    return;
                }
                th3Var.R = true;
                if (view6.getViewTreeObserver().isAlive()) {
                    view6.getViewTreeObserver().removeOnPreDrawListener(fr4Var);
                }
                view6.animate().cancel();
                view6.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).withEndAction(new er4(bf1Var, 0)).start();
                return;
        }
    }

    public /* synthetic */ p7(oz0 oz0Var, e01 e01Var, wz wzVar) {
        this.R = 6;
        Map map = Collections.EMPTY_MAP;
        this.S = oz0Var;
        this.T = e01Var;
        this.U = map;
        this.V = wzVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ p7(Activity activity, View view, bf1 bf1Var, bf1 bf1Var2) {
        this.R = 7;
        this.S = activity;
        this.T = view;
        this.U = (u02) bf1Var;
        this.V = (u02) bf1Var2;
    }

    public /* synthetic */ p7(FrameLayout frameLayout, yh3 yh3Var, v7 v7Var, FrameLayout frameLayout2) {
        this.R = 0;
        this.S = frameLayout;
        this.U = yh3Var;
        this.V = v7Var;
        this.T = frameLayout2;
    }

    public /* synthetic */ p7(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.V = obj4;
    }
}

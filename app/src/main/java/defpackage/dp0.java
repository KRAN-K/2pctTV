package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.os.Trace;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.leanback.widget.VerticalGridView;
import androidx.media3.ui.DefaultTimeBar;
import androidx.media3.ui.PlayerControlView;
import com.google.android.material.button.MaterialButton;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import org.clipbox.player.R;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.DevicesActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dp0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ dp0(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    private final void a() {
        sb1 sb1Var = (sb1) this.S;
        synchronized (sb1Var.U) {
            try {
                if (sb1Var.Y == null) {
                    return;
                }
                try {
                    cc1 cc1VarC = sb1Var.c();
                    int i = cc1VarC.e;
                    if (i == 2) {
                        synchronized (sb1Var.U) {
                        }
                    }
                    if (i != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                    }
                    try {
                        int i2 = wi4.a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        hl0 hl0Var = sb1Var.T;
                        Context context = sb1Var.R;
                        hl0Var.getClass();
                        Typeface typefaceC = ht4.a.c(context, new cc1[]{cc1VarC}, 0);
                        MappedByteBuffer mappedByteBufferE = bb6.e(cc1VarC.a, sb1Var.R);
                        if (mappedByteBufferE == null || typefaceC == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            r74 r74Var = new r74(typefaceC, l06.a(mappedByteBufferE));
                            Trace.endSection();
                            Trace.endSection();
                            synchronized (sb1Var.U) {
                                try {
                                    ea6 ea6Var = sb1Var.Y;
                                    if (ea6Var != null) {
                                        ea6Var.c(r74Var);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            sb1Var.b();
                        } catch (Throwable th2) {
                            int i3 = wi4.a;
                            Trace.endSection();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        int i4 = wi4.a;
                        Trace.endSection();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    synchronized (sb1Var.U) {
                        try {
                            ea6 ea6Var2 = sb1Var.Y;
                            if (ea6Var2 != null) {
                                ea6Var2.b(th4);
                            }
                            sb1Var.b();
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        View actionView;
        View viewFindViewById;
        View viewFindViewById2;
        View viewF;
        int width;
        int i = 0;
        switch (this.R) {
            case 0:
                np0 np0Var = (np0) this.S;
                if (np0Var.k0 >= 300000) {
                    np0Var.s.k();
                    np0Var.k0 = 0L;
                    return;
                }
                return;
            case 1:
                eq0 eq0Var = (eq0) this.S;
                if (eq0Var.T) {
                    return;
                }
                ny0 ny0Var = eq0Var.S;
                if (ny0Var != null) {
                    ny0Var.d(eq0Var.R);
                }
                eq0Var.U.n.remove(eq0Var);
                eq0Var.T = true;
                return;
            case 2:
                ((cq0) this.S).d(null);
                return;
            case 3:
                ((l54) this.S).close();
                return;
            case 4:
                hs0 hs0Var = (hs0) this.S;
                hs0Var.a0 = true;
                hs0Var.a();
                return;
            case 5:
                ((DefaultTimeBar) this.S).lambda$new$0();
                return;
            case 6:
                ((zz) this.S).cancel(true);
                return;
            case 7:
                final DetailActivity detailActivity = (DetailActivity) this.S;
                int i2 = DetailActivity.P0;
                boolean z = xn4.a;
                a5 a5Var = detailActivity.q0;
                if (a5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                FrameLayout frameLayout = a5Var.a;
                xv1.e(frameLayout, "getRoot(...)");
                int i3 = 6;
                xn4.h(frameLayout, 0.0f, 6);
                a5 a5Var2 = detailActivity.q0;
                if (a5Var2 == null) {
                    xv1.q("binding");
                    throw null;
                }
                xn4.h(a5Var2.z, 0.0f, 6);
                if (c96.c(detailActivity)) {
                    a5 a5Var3 = detailActivity.q0;
                    if (a5Var3 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    MaterialButton materialButton = a5Var3.v;
                    if (materialButton.getVisibility() == 0) {
                        materialButton.setFocusable(true);
                        materialButton.setFocusableInTouchMode(true);
                        materialButton.requestFocus();
                    }
                }
                if (c96.c(detailActivity) && !detailActivity.D0) {
                    detailActivity.D0 = true;
                    a5 a5Var4 = detailActivity.q0;
                    if (a5Var4 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    NestedScrollView nestedScrollView = a5Var4.l;
                    int i4 = (int) (96 * detailActivity.getResources().getDisplayMetrics().density);
                    nestedScrollView.setClipToPadding(false);
                    nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), nestedScrollView.getPaddingTop(), nestedScrollView.getPaddingRight(), nestedScrollView.getPaddingBottom() + i4);
                }
                if (c96.c(detailActivity)) {
                    a5 a5Var5 = detailActivity.q0;
                    if (a5Var5 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    final NestedScrollView nestedScrollView2 = a5Var5.l;
                    final int i5 = (int) (48 * detailActivity.getResources().getDisplayMetrics().density);
                    a5 a5Var6 = detailActivity.q0;
                    if (a5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var6.a.getViewTreeObserver().addOnGlobalFocusChangeListener(new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: yt0
                        @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
                        public final void onGlobalFocusChanged(View view, View view2) {
                            int i6 = DetailActivity.P0;
                            if (view2 == null) {
                                return;
                            }
                            for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
                                NestedScrollView nestedScrollView3 = nestedScrollView2;
                                if (parent == nestedScrollView3) {
                                    a5 a5Var7 = detailActivity.q0;
                                    if (a5Var7 == null) {
                                        xv1.q("binding");
                                        throw null;
                                    }
                                    if (view2.getId() == (a5Var7.v.getVisibility() == 0 ? R.id.playButton : R.id.myListButton)) {
                                        nestedScrollView3.post(new dp0(nestedScrollView3, 8));
                                        return;
                                    } else {
                                        nestedScrollView3.post(new k7(view2, nestedScrollView3, i5, 7));
                                        return;
                                    }
                                }
                            }
                        }
                    });
                }
                if (c96.c(detailActivity)) {
                    a5 a5Var7 = detailActivity.q0;
                    if (a5Var7 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    MaterialButton materialButton2 = a5Var7.v;
                    materialButton2.setNextFocusLeftId(materialButton2.getId());
                    materialButton2.setNextFocusRightId(materialButton2.getId());
                    a5 a5Var8 = detailActivity.q0;
                    if (a5Var8 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    MaterialButton materialButton3 = a5Var8.w;
                    materialButton3.setNextFocusLeftId(materialButton3.getId());
                    materialButton3.setNextFocusRightId(materialButton3.getId());
                    a5 a5Var9 = detailActivity.q0;
                    if (a5Var9 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    MaterialButton materialButton4 = a5Var9.u;
                    if (a5Var9 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    MaterialButton materialButton5 = a5Var9.C;
                    materialButton4.setNextFocusLeftId(materialButton4.getId());
                    materialButton4.setNextFocusRightId(materialButton5.getId());
                    materialButton5.setNextFocusLeftId(materialButton4.getId());
                    materialButton5.setNextFocusRightId(materialButton5.getId());
                }
                if (c96.c(detailActivity)) {
                    a5 a5Var10 = detailActivity.q0;
                    if (a5Var10 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    MenuItem menuItemFindItem = a5Var10.z.getMenu().findItem(R.id.action_bar_icons);
                    if (menuItemFindItem == null || (actionView = menuItemFindItem.getActionView()) == null || (viewFindViewById = actionView.findViewById(R.id.actionShare)) == null || (viewFindViewById2 = actionView.findViewById(R.id.actionFavourite)) == null) {
                        return;
                    }
                    detailActivity.F0 = viewFindViewById;
                    a5 a5Var11 = detailActivity.q0;
                    if (a5Var11 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    detailActivity.G0 = yg.v(new View[]{viewFindViewById, viewFindViewById2, (ImageButton) as3.g(as3.e(new zg(a5Var11.z, i3), fq.l0))});
                    detailActivity.J(false);
                    List<View> listO0 = ic0.o0(new be2(17), detailActivity.G0);
                    for (View view : listO0) {
                        if (view.getId() == -1) {
                            view.setId(View.generateViewId());
                        }
                    }
                    for (Object obj : listO0) {
                        int i6 = i + 1;
                        if (i < 0) {
                            jc0.A();
                            throw null;
                        }
                        View view2 = (View) obj;
                        View view3 = (View) ic0.W(i - 1, listO0);
                        if (view3 == null) {
                            view3 = view2;
                        }
                        view2.setNextFocusLeftId(view3.getId());
                        View view4 = (View) ic0.W(i6, listO0);
                        if (view4 == null) {
                            view4 = view2;
                        }
                        view2.setNextFocusRightId(view4.getId());
                        i = i6;
                    }
                    return;
                }
                return;
            case 8:
                NestedScrollView nestedScrollView3 = (NestedScrollView) this.S;
                int i7 = DetailActivity.P0;
                nestedScrollView3.u(0 - nestedScrollView3.getScrollX(), 0 - nestedScrollView3.getScrollY(), false);
                return;
            case 9:
                DevicesActivity devicesActivity = (DevicesActivity) this.S;
                int i8 = DevicesActivity.s0;
                if (c96.c(devicesActivity)) {
                    boolean z2 = xn4.a;
                    jl2 jl2Var = devicesActivity.q0;
                    if (jl2Var != null) {
                        xn4.d((NestedScrollView) jl2Var.b);
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                boolean z3 = xn4.a;
                jl2 jl2Var2 = devicesActivity.q0;
                if (jl2Var2 != null) {
                    xn4.d((CoordinatorLayout) jl2Var2.a);
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 10:
                ((DrawerLayout) this.S).e(false);
                return;
            case 11:
                fy0 fy0Var = (fy0) this.S;
                DrawerLayout drawerLayout = fy0Var.d;
                int i9 = fy0Var.b.o;
                int i10 = fy0Var.a;
                boolean z4 = i10 == 3;
                if (z4) {
                    viewF = drawerLayout.f(3);
                    width = (viewF != null ? -viewF.getWidth() : 0) + i9;
                } else {
                    viewF = drawerLayout.f(5);
                    width = drawerLayout.getWidth() - i9;
                }
                if (viewF != null) {
                    if (((!z4 || viewF.getLeft() >= width) && (z4 || viewF.getLeft() <= width)) || drawerLayout.h(viewF) != 0) {
                        return;
                    }
                    cy0 cy0Var = (cy0) viewF.getLayoutParams();
                    fy0Var.b.s(viewF, width, viewF.getTop());
                    cy0Var.c = true;
                    drawerLayout.invalidate();
                    View viewF2 = drawerLayout.f(i10 == 3 ? 5 : 3);
                    if (viewF2 != null) {
                        drawerLayout.c(viewF2, true);
                    }
                    if (drawerLayout.n0) {
                        return;
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    while (i < childCount) {
                        drawerLayout.getChildAt(i).dispatchTouchEvent(motionEventObtain);
                        i++;
                    }
                    motionEventObtain.recycle();
                    drawerLayout.n0 = true;
                    return;
                }
                return;
            case 12:
                jz0 jz0Var = (jz0) this.S;
                boolean zIsPopupShowing = jz0Var.h.isPopupShowing();
                jz0Var.s(zIsPopupShowing);
                jz0Var.m = zIsPopupShowing;
                return;
            case 13:
                oz0 oz0Var = (oz0) this.S;
                oz0Var.W = true;
                oz0Var.a();
                return;
            case 14:
                pz0 pz0Var = (pz0) ((qc0) this.S).V;
                if (pz0Var != null) {
                    Iterator it = pz0Var.values().iterator();
                    while (it.hasNext()) {
                        ((k54) it.next()).b();
                    }
                    return;
                }
                return;
            case 15:
                h73 h73Var = (h73) this.S;
                try {
                    synchronized (h73Var) {
                    }
                    try {
                        h73Var.a.c(h73Var.d, h73Var.e);
                        return;
                    } finally {
                        h73Var.b(true);
                    }
                } catch (q61 e) {
                    qi5.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    throw new RuntimeException(e);
                }
            case 16:
                ArrayList arrayList = (ArrayList) this.S;
                try {
                    Set set = q21.a;
                    p21 p21VarA = q21.a();
                    if (p21VarA != null) {
                        p21VarA.i();
                    }
                    break;
                } catch (Throwable th) {
                    o56.a(th);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    String str = (String) obj2;
                    try {
                        ck3 ck3Var = new ck3();
                        ck3Var.h("https://" + str + "/");
                        ck3Var.f("HEAD", null);
                        ck3Var.d("User-Agent", "Mozilla/5.0");
                        dk3 dk3VarB = ck3Var.b();
                        ConcurrentHashMap concurrentHashMap = v04.a;
                        v04.c().b(dk3VarB).g().close();
                    } catch (Throwable th2) {
                        o56.a(th2);
                    }
                }
                return;
            case 17:
                a();
                return;
            case 18:
                ((ScheduledFuture) this.S).cancel(true);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((wz) this.S).a(null);
                return;
            case 20:
                ((b11) this.S).D();
                return;
            case 21:
                gs1 gs1Var = (gs1) this.S;
                synchronized (gs1Var.l0) {
                    try {
                        gs1Var.n0 = null;
                        ws1 ws1Var = gs1Var.m0;
                        if (ws1Var != null) {
                            gs1Var.m0 = null;
                            gs1Var.e(ws1Var);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            case 22:
                ((sd2) this.S).n = -1;
                return;
            case 23:
                ((rf2) this.S).b();
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                l65 l65Var = (l65) this.S;
                h92 h92Var = (h92) l65Var.S;
                if (h92Var != null) {
                    h92Var.b((g92) l65Var.T, (View) l65Var.U, true);
                    return;
                }
                return;
            case 25:
                FrameLayout frameLayout2 = (FrameLayout) this.S;
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(frameLayout2, "$knob");
                frameLayout2.animate().scaleX(1.0f).scaleY(1.0f).setDuration(140L).start();
                return;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                VerticalGridView verticalGridView = (VerticalGridView) this.S;
                mi3 mi3Var2 = PlayerActivity.b9;
                verticalGridView.requestFocus();
                return;
            case 27:
                Toast toast = (Toast) this.S;
                mi3 mi3Var3 = PlayerActivity.b9;
                try {
                    toast.cancel();
                    return;
                } catch (Throwable th4) {
                    o56.a(th4);
                    return;
                }
            case 28:
                ((MaterialButton) this.S).requestFocus();
                return;
            default:
                ((PlayerControlView) this.S).updateProgress();
                return;
        }
    }

    public /* synthetic */ dp0(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj2;
    }
}

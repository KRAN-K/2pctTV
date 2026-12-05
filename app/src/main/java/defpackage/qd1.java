package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Rational;
import android.util.Size;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.leanback.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.g;
import com.google.android.gms.cast.MediaInfo;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class qd1 implements i5, xz, an0, fg1, fk, im2, zs1, xj0, wm0, pt3, xj2, x93, hz4, ua2 {
    public final /* synthetic */ int R;
    public Object S;

    public /* synthetic */ qd1(int i, boolean z) {
        this.R = i;
    }

    public static fu3 U(ws1 ws1Var) {
        if (ws1Var == null) {
            return null;
        }
        return new fu3(ws1Var, new Size(ws1Var.getWidth(), ws1Var.getHeight()), new t10(new b8((Object) null, ws1Var.D().b(), x84.b)));
    }

    @Override // defpackage.pt3
    public void B(at3 at3Var, boolean z) {
        y50 y50Var = (y50) at3Var;
        xv1.f(y50Var, "s");
        PlayerActivity playerActivity = (PlayerActivity) this.S;
        mi3 mi3Var = PlayerActivity.b9;
        playerActivity.b3(y50Var);
    }

    @Override // defpackage.fk
    public void C() {
        ((ta2) this.S).F1 = true;
    }

    @Override // defpackage.xz
    public Object D(wz wzVar) {
        switch (this.R) {
            case 1:
                gg1 gg1Var = (gg1) this.S;
                n26.f("The result can only set once!", gg1Var.S == null);
                gg1Var.S = wzVar;
                return "FutureChain[" + gg1Var + "]";
            default:
                c42 c42Var = (c42) this.S;
                n26.f("The result can only set once!", c42Var.W == null);
                c42Var.W = wzVar;
                return "ListFuture[" + this + "]";
        }
    }

    @Override // defpackage.zs1
    public void E(ys1 ys1Var, Executor executor) {
        ((ea) this.S).E(new p00(this, ys1Var, 21), executor);
    }

    @Override // defpackage.fk
    public void F(jv5 jv5Var) {
        t65 t65Var = ((ta2) this.S).x1;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new xj(t65Var, jv5Var, 1));
        }
    }

    @Override // defpackage.pt3
    public void G(at3 at3Var, String str) {
        y50 y50Var = (y50) at3Var;
        xv1.f(y50Var, "s");
        xv1.f(str, "sid");
        PlayerActivity playerActivity = (PlayerActivity) this.S;
        mi3 mi3Var = PlayerActivity.b9;
        playerActivity.b3(y50Var);
    }

    @Override // defpackage.pt3
    public void H(at3 at3Var) {
        xv1.f((y50) at3Var, "s");
        PlayerActivity playerActivity = (PlayerActivity) this.S;
        playerActivity.runOnUiThread(new vz2(20, playerActivity));
    }

    @Override // defpackage.an0
    public bn0 I() {
        return new ll1(((sp5) this.S).I());
    }

    @Override // defpackage.hz4
    public View J(int i) {
        return ((e) this.S).w(i);
    }

    @Override // defpackage.pt3
    public void L(at3 at3Var, String str) {
        xv1.f((y50) at3Var, "s");
        xv1.f(str, "sid");
    }

    @Override // defpackage.zs1
    public int M() {
        return ((ea) this.S).M();
    }

    @Override // defpackage.hz4
    public int N(View view) {
        return ((e) this.S).F(view) + ((ViewGroup.MarginLayoutParams) ((dh3) view.getLayoutParams())).rightMargin;
    }

    @Override // defpackage.fk
    public void O() {
        h71 h71Var = ((ta2) this.S).x0;
        if (h71Var != null) {
            h71Var.a();
        }
    }

    @Override // defpackage.zs1
    public ws1 P() {
        return U(((ea) this.S).P());
    }

    @Override // defpackage.pt3
    public void Q(at3 at3Var, int i) {
        xv1.f((y50) at3Var, "s");
    }

    public void R(Object obj, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        wi1 wi1Var;
        int i7;
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.S;
        r74 r74Var = gridLayoutManager.X;
        View view = (View) obj;
        if (i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE) {
            if (gridLayoutManager.V.c) {
                q45 q45Var = (q45) r74Var.U;
                i4 = q45Var.i - q45Var.k;
            } else {
                i4 = ((q45) r74Var.U).j;
            }
        }
        if (gridLayoutManager.V.c) {
            i5 = i4 - i2;
            i6 = i4;
        } else {
            i6 = i2 + i4;
            i5 = i4;
        }
        int iB1 = (gridLayoutManager.b1(i3) + ((q45) r74Var.V).j) - gridLayoutManager.J;
        lt2 lt2Var = gridLayoutManager.c0;
        if (((ei) lt2Var.U) != null) {
            SparseArray<Parcelable> sparseArray = (SparseArray) ((ei) lt2Var.U).f(Integer.toString(i));
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
            }
        }
        gridLayoutManager.g1(view, i3, i5, i6, iB1);
        if (!gridLayoutManager.v.g) {
            gridLayoutManager.C1();
        }
        if ((gridLayoutManager.C & 3) == 1 || (wi1Var = gridLayoutManager.G) == null) {
            return;
        }
        GridLayoutManager gridLayoutManager2 = wi1Var.t;
        if (wi1Var.r && (i7 = wi1Var.s) != 0) {
            wi1Var.s = gridLayoutManager2.m1(i7, true);
        }
        int i8 = wi1Var.s;
        if (i8 != 0 && (i8 <= 0 || !gridLayoutManager2.e1())) {
            if (wi1Var.s >= 0) {
                return;
            }
            if (gridLayoutManager2.H() != 0 && gridLayoutManager2.r.I(0) == null) {
                return;
            }
        }
        wi1Var.a = gridLayoutManager2.E;
        wi1Var.j();
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new rj2((Context) this.S, 2);
    }

    public pd2 T() {
        pd2 pd2Var = (pd2) this.S;
        if (pd2Var.R == null) {
            throw new IllegalArgumentException("media cannot be null.");
        }
        if (!Double.isNaN(pd2Var.U) && pd2Var.U < 0.0d) {
            throw new IllegalArgumentException("startTime cannot be negative or NaN.");
        }
        if (Double.isNaN(pd2Var.V)) {
            throw new IllegalArgumentException("playbackDuration cannot be NaN.");
        }
        if (Double.isNaN(pd2Var.W) || pd2Var.W < 0.0d) {
            throw new IllegalArgumentException("preloadTime cannot be negative or Nan.");
        }
        return pd2Var;
    }

    public int V(int i, boolean z, Object[] objArr, boolean z2) {
        int i2;
        View viewS;
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.S;
        View viewD = gridLayoutManager.B.d(i - gridLayoutManager.w);
        vi1 vi1Var = (vi1) viewD.getLayoutParams();
        gridLayoutManager.r.M(viewD);
        vi1Var.getClass();
        if (!((vi1) viewD.getLayoutParams()).a.isRemoved()) {
            if (z2) {
                if (z) {
                    gridLayoutManager.b(viewD, -1, true);
                } else {
                    gridLayoutManager.b(viewD, 0, true);
                }
            } else if (z) {
                gridLayoutManager.b(viewD, -1, false);
            } else {
                gridLayoutManager.b(viewD, 0, false);
            }
            int i3 = gridLayoutManager.I;
            if (i3 != -1) {
                viewD.setVisibility(i3);
            }
            wi1 wi1Var = gridLayoutManager.G;
            if (wi1Var != null) {
                GridLayoutManager gridLayoutManager2 = wi1Var.t;
                if (!wi1Var.r && (i2 = wi1Var.s) != 0) {
                    int i4 = i2 > 0 ? gridLayoutManager2.E + gridLayoutManager2.T : gridLayoutManager2.E - gridLayoutManager2.T;
                    View view = null;
                    while (wi1Var.s != 0 && (viewS = wi1Var.b.h0.s(i4)) != null) {
                        if (viewS.getVisibility() == 0 && (!gridLayoutManager2.R() || viewS.hasFocusable())) {
                            gridLayoutManager2.E = i4;
                            int i5 = wi1Var.s;
                            if (i5 > 0) {
                                wi1Var.s = i5 - 1;
                            } else {
                                wi1Var.s = i5 + 1;
                            }
                            view = viewS;
                        }
                        i4 = wi1Var.s > 0 ? i4 + gridLayoutManager2.T : i4 - gridLayoutManager2.T;
                    }
                    if (view != null && gridLayoutManager2.R()) {
                        gridLayoutManager2.C |= 32;
                        view.requestFocus();
                        gridLayoutManager2.C &= -33;
                    }
                }
            }
            if (viewD.findFocus() != null) {
                ((vi1) viewD.getLayoutParams()).getClass();
            }
            int i6 = gridLayoutManager.C;
            if ((i6 & 3) != 1) {
                if (i == gridLayoutManager.E && gridLayoutManager.G == null) {
                    gridLayoutManager.T0();
                }
            } else if ((i6 & 4) == 0) {
                int i7 = i6 & 16;
                if (i7 == 0 && i == gridLayoutManager.E) {
                    gridLayoutManager.T0();
                } else if (i7 != 0 && i >= gridLayoutManager.E && viewD.hasFocusable()) {
                    gridLayoutManager.E = i;
                    gridLayoutManager.C &= -17;
                    gridLayoutManager.T0();
                }
            }
            gridLayoutManager.i1(viewD);
        }
        objArr[0] = viewD;
        return gridLayoutManager.s == 0 ? GridLayoutManager.Y0(viewD) : GridLayoutManager.X0(viewD);
    }

    public int W() {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.S;
        return gridLayoutManager.v.b() + gridLayoutManager.w;
    }

    public int X(int i) {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.S;
        View viewS = gridLayoutManager.s(i - gridLayoutManager.w);
        return (gridLayoutManager.C & 262144) != 0 ? gridLayoutManager.t.b(viewS) : gridLayoutManager.t.e(viewS);
    }

    public int Y(int i) {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.S;
        View viewS = gridLayoutManager.s(i - gridLayoutManager.w);
        Rect rect = GridLayoutManager.f0;
        gridLayoutManager.B(viewS, rect);
        return gridLayoutManager.s == 0 ? rect.width() : rect.height();
    }

    public void Z() {
        View view = (View) this.S;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // defpackage.ua2
    public void a(int i, hg0 hg0Var, long j, int i2) {
        ((MediaCodec) this.S).queueSecureInputBuffer(i, 0, (MediaCodec.CryptoInfo) hg0Var.i, j, i2);
    }

    @Override // defpackage.fg1
    public void b(Throwable th) throws Exception {
        switch (this.R) {
            case 5:
                ((ws1) this.S).close();
                break;
        }
    }

    public void b0(ff2 ff2Var, oe2 oe2Var, Collection collection) {
        qf2 qf2Var = (qf2) this.S;
        if (ff2Var != qf2Var.w || oe2Var == null) {
            if (ff2Var == qf2Var.u) {
                if (oe2Var != null) {
                    qf2Var.o(qf2Var.t, oe2Var);
                }
                qf2Var.t.n(collection);
                return;
            }
            return;
        }
        sf2 sf2Var = qf2Var.v.a;
        String strD = oe2Var.d();
        tf2 tf2Var = new tf2(sf2Var, strD, qf2Var.b(sf2Var, strD));
        tf2Var.i(oe2Var);
        if (qf2Var.t == tf2Var) {
            return;
        }
        qf2Var.h(qf2Var, tf2Var, qf2Var.w, 3, qf2Var.v, collection);
        qf2Var.v = null;
        qf2Var.w = null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    public void c0(g gVar, ru0 ru0Var, ru0 ru0Var2) {
        boolean zG;
        RecyclerView recyclerView = (RecyclerView) this.S;
        recyclerView.getClass();
        gVar.setIsRecyclable(false);
        gr0 gr0Var = (gr0) recyclerView.H0;
        if (ru0Var != null) {
            gr0Var.getClass();
            int i = ru0Var.a;
            int i2 = ru0Var2.a;
            if (i == i2 && ru0Var.b == ru0Var2.b) {
                gr0Var.l(gVar);
                gVar.itemView.setAlpha(0.0f);
                gr0Var.i.add(gVar);
                zG = true;
            } else {
                zG = gr0Var.g(gVar, i, ru0Var.b, i2, ru0Var2.b);
            }
        } else {
            gr0Var.l(gVar);
            gVar.itemView.setAlpha(0.0f);
            gr0Var.i.add(gVar);
            zG = true;
        }
        if (zG) {
            recyclerView.Y();
        }
    }

    @Override // defpackage.zs1
    public void close() {
        ((ea) this.S).close();
    }

    @Override // defpackage.xj0
    public Object convert(Object obj) {
        return Optional.ofNullable(((xj0) this.S).convert((wl3) obj));
    }

    @Override // defpackage.ua2
    public void d(Bundle bundle) {
        ((MediaCodec) this.S).setParameters(bundle);
    }

    public void d0(g gVar, ru0 ru0Var, ru0 ru0Var2) {
        boolean zG;
        RecyclerView recyclerView = (RecyclerView) this.S;
        recyclerView.T.m(gVar);
        recyclerView.h(gVar);
        gVar.setIsRecyclable(false);
        gr0 gr0Var = (gr0) recyclerView.H0;
        gr0Var.getClass();
        int i = ru0Var.a;
        int i2 = ru0Var.b;
        View view = gVar.itemView;
        int left = ru0Var2 == null ? view.getLeft() : ru0Var2.a;
        int top = ru0Var2 == null ? view.getTop() : ru0Var2.b;
        if (gVar.isRemoved() || (i == left && i2 == top)) {
            gr0Var.l(gVar);
            gr0Var.h.add(gVar);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = gr0Var.g(gVar, i, i2, left, top);
        }
        if (zG) {
            recyclerView.Y();
        }
    }

    @Override // defpackage.ua2
    public void e(int i, int i2, long j, int i3) {
        ((MediaCodec) this.S).queueInputBuffer(i, 0, i2, j, i3);
    }

    public void e0(int i) {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.S;
        View viewS = gridLayoutManager.s(i - gridLayoutManager.w);
        if ((gridLayoutManager.C & 3) == 1) {
            gridLayoutManager.D0(gridLayoutManager.B, gridLayoutManager.a.D(viewS), viewS);
        } else {
            gridLayoutManager.x0(viewS, gridLayoutManager.B);
        }
    }

    @Override // defpackage.fk
    public void f(long j) {
        t65 t65Var = ((ta2) this.S).x1;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new xj(t65Var, j));
        }
    }

    @Override // defpackage.wm0
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor p() {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) ((ze1) this.S).S;
        try {
            Os.lseek(parcelFileDescriptor.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
            return parcelFileDescriptor;
        } catch (ErrnoException e) {
            throw new IOException(e);
        }
    }

    @Override // defpackage.pt3
    public void g(at3 at3Var, int i) {
        xv1.f((y50) at3Var, "s");
        PlayerActivity playerActivity = (PlayerActivity) this.S;
        playerActivity.runOnUiThread(new vz2(22, playerActivity));
    }

    public void g0(k65 k65Var, z7 z7Var, d3 d3Var) {
        pc pcVar = r35.b;
        pc pcVar2 = r35.f;
        List listUnmodifiableList = Collections.unmodifiableList((ArrayList) k65Var.S);
        String[][] strArr = (String[][]) Array.newInstance((Class<?>) String.class, listUnmodifiableList.size(), 2);
        for (int i = 0; i < listUnmodifiableList.size(); i++) {
            String[] strArr2 = strArr[i];
            ((be3) listUnmodifiableList.get(i)).getClass();
            strArr2[0] = "*";
            strArr[i][1] = ((be3) listUnmodifiableList.get(i)).a;
        }
        String[] strArr3 = (String[]) Collections.unmodifiableList((ArrayList) k65Var.T).toArray(new String[0]);
        if (pcVar.b()) {
            if (((ProxyControllerBoundaryInterface) this.S) == null) {
                this.S = s35.a.getProxyController();
            }
            ((ProxyControllerBoundaryInterface) this.S).setProxyOverride(strArr, strArr3, d3Var, z7Var);
        } else {
            if (!pcVar.b() || !pcVar2.b()) {
                throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
            }
            if (((ProxyControllerBoundaryInterface) this.S) == null) {
                this.S = s35.a.getProxyController();
            }
            ((ProxyControllerBoundaryInterface) this.S).setProxyOverride(strArr, strArr3, d3Var, z7Var, false);
        }
    }

    @Override // defpackage.zs1
    public int getHeight() {
        return ((ea) this.S).getHeight();
    }

    @Override // defpackage.zs1
    public Surface getSurface() {
        return ((ea) this.S).getSurface();
    }

    @Override // defpackage.zs1
    public int getWidth() {
        return ((ea) this.S).getWidth();
    }

    @Override // defpackage.zs1
    public ws1 h() {
        return U(((ea) this.S).h());
    }

    @Override // defpackage.zs1
    public int i() {
        return ((ea) this.S).i();
    }

    @Override // defpackage.xj2
    public boolean j(zj2 zj2Var, MenuItem menuItem) {
        s83 s83Var = ((t83) this.S).d;
        if (s83Var == null) {
            return false;
        }
        s83Var.onMenuItemClick(menuItem);
        return true;
    }

    @Override // defpackage.fk
    public void k() {
        ((ta2) this.S).H1 = true;
    }

    @Override // defpackage.i5
    public void l(Object obj) {
        h5 h5Var = (h5) obj;
        ud1 ud1Var = (ud1) this.S;
        rd1 rd1Var = (rd1) ud1Var.D.pollFirst();
        if (rd1Var == null) {
            return;
        }
        String str = rd1Var.R;
        int i = rd1Var.S;
        ed1 ed1VarH = ud1Var.c.H(str);
        if (ed1VarH == null) {
            return;
        }
        ed1VarH.q(i, h5Var.R, h5Var.S);
    }

    @Override // defpackage.hz4
    public int m(View view) {
        return ((e) this.S).C(view) - ((ViewGroup.MarginLayoutParams) ((dh3) view.getLayoutParams())).leftMargin;
    }

    @Override // defpackage.zs1
    public void n() {
        ((ea) this.S).n();
    }

    @Override // defpackage.fk
    public void o() {
        h71 h71Var = ((ta2) this.S).x0;
        if (h71Var != null) {
            h71Var.a.z0 = true;
        }
    }

    @Override // defpackage.fk
    public void onSkipSilenceEnabledChanged(boolean z) {
        t65 t65Var = ((ta2) this.S).x1;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new bk(0, t65Var, z));
        }
    }

    @Override // defpackage.fg1
    public void onSuccess(Object obj) {
        switch (this.R) {
            case 5:
                break;
            default:
                ((f54) this.S).run();
                break;
        }
    }

    @Override // defpackage.hz4
    public int q() {
        return ((e) this.S).K();
    }

    @Override // defpackage.fk
    public void r(int i, long j, long j2) {
        t65 t65Var = ((ta2) this.S).x1;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new ak(t65Var, i, j, j2, 0));
        }
    }

    @Override // defpackage.fk
    public void s(jv5 jv5Var) {
        t65 t65Var = ((ta2) this.S).x1;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new xj(t65Var, jv5Var, 2));
        }
    }

    @Override // defpackage.pt3
    public void t(at3 at3Var, int i) {
        xv1.f((y50) at3Var, "s");
        rm1 rm1Var = rm1.h;
        ed6.d();
        PlayerActivity playerActivity = (PlayerActivity) this.S;
        playerActivity.runOnUiThread(new vz2(21, playerActivity));
    }

    @Override // defpackage.fk
    public void u() {
        ws0 ws0Var;
        ta2 ta2Var = (ta2) this.S;
        synchronized (ta2Var.R) {
            ws0Var = ta2Var.h0;
        }
        if (ws0Var != null) {
            synchronized (ws0Var.c) {
                ws0Var.g.getClass();
            }
        }
    }

    @Override // defpackage.x93
    public void v(r54 r54Var) {
        ia3 u54Var;
        if (!a96.b()) {
            yf3.c(((ha3) this.S).getContext()).execute(new mz0(this, r54Var, 23));
            return;
        }
        ej5.a("PreviewView");
        x20 x20Var = r54Var.d;
        ((ha3) this.S).c0 = x20Var.n();
        ja3 ja3Var = ((ha3) this.S).b0;
        Rect rectB = x20Var.f().b();
        ja3Var.getClass();
        new Rational(rectB.width(), rectB.height());
        synchronized (ja3Var) {
            ja3Var.b = rectB;
        }
        r54Var.b(yf3.c(((ha3) this.S).getContext()), new w40(this, x20Var, r54Var, 8));
        ha3 ha3Var = (ha3) this.S;
        ia3 ia3Var = ha3Var.S;
        ea3 ea3Var = ha3Var.R;
        if (!(ia3Var instanceof u54) || ha3.b(r54Var, ea3Var)) {
            ha3 ha3Var2 = (ha3) this.S;
            if (ha3.b(r54Var, ha3Var2.R)) {
                ha3 ha3Var3 = (ha3) this.S;
                ta4 ta4Var = new ta4(ha3Var3, ha3Var3.U);
                ta4Var.i = false;
                ta4Var.k = new AtomicReference();
                u54Var = ta4Var;
            } else {
                ha3 ha3Var4 = (ha3) this.S;
                u54Var = new u54(ha3Var4, ha3Var4.U);
            }
            ha3Var2.S = u54Var;
        }
        v20 v20VarN = x20Var.n();
        ha3 ha3Var5 = (ha3) this.S;
        pf0 pf0Var = new pf0(v20VarN, ha3Var5.W, ha3Var5.S);
        ((ha3) this.S).a0.set(pf0Var);
        x20Var.e().c(yf3.c(((ha3) this.S).getContext()), pf0Var);
        ((ha3) this.S).S.g(r54Var, new w40(this, pf0Var, x20Var, 9));
        ha3 ha3Var6 = (ha3) this.S;
        if (ha3Var6.indexOfChild(ha3Var6.T) == -1) {
            ha3 ha3Var7 = (ha3) this.S;
            ha3Var7.addView(ha3Var7.T);
        }
    }

    @Override // defpackage.hz4
    public int w() {
        e eVar = (e) this.S;
        return eVar.n - eVar.L();
    }

    @Override // defpackage.pt3
    public void x(at3 at3Var) {
        xv1.f((y50) at3Var, "s");
    }

    @Override // defpackage.pt3
    public void y(at3 at3Var, int i) {
        xv1.f((y50) at3Var, "s");
    }

    @Override // defpackage.fk
    public void z(Exception exc) {
        qi5.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        t65 t65Var = ((ta2) this.S).x1;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new yj(t65Var, exc, 1));
        }
    }

    public /* synthetic */ qd1(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    public qd1(MediaInfo mediaInfo) {
        this.R = 11;
        pd2 pd2Var = new pd2(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.S = pd2Var;
            return;
        }
        throw new IllegalArgumentException("media cannot be null.");
    }

    public qd1(tw1 tw1Var) {
        this.R = 11;
        this.S = new pd2(tw1Var);
    }

    public qd1(ParcelFileDescriptor parcelFileDescriptor) {
        this.R = 18;
        this.S = new ze1(parcelFileDescriptor, 13);
    }

    public qd1(int i) {
        this.R = i;
        switch (i) {
            case 6:
                this.S = new HashMap();
                new HashMap();
                break;
            case 15:
                this.S = new em2(500L);
                break;
            case 25:
                this.S = new LinkedHashSet();
                break;
            default:
                this.S = new jx2(10);
                break;
        }
    }

    @Override // defpackage.ua2
    public void A() {
    }

    @Override // defpackage.wm0
    public void c() {
    }

    @Override // defpackage.ua2
    public void flush() {
    }

    @Override // defpackage.ua2
    public void shutdown() {
    }

    @Override // defpackage.ua2
    public void start() {
    }

    private final void a0(Throwable th) {
    }

    @Override // defpackage.xj2
    public void K(zj2 zj2Var) {
    }
}

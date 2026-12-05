package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e50 extends ik2 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public final Context S;
    public final int T;
    public final int U;
    public final boolean V;
    public final Handler W;
    public View e0;
    public View f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public int j0;
    public int k0;
    public boolean m0;
    public pk2 n0;
    public ViewTreeObserver o0;
    public PopupWindow.OnDismissListener p0;
    public boolean q0;
    public final ArrayList X = new ArrayList();
    public final ArrayList Y = new ArrayList();
    public final oe Z = new oe(this, 2);
    public final i6 a0 = new i6(this, 2);
    public final hn3 b0 = new hn3(this, 15);
    public int c0 = 0;
    public int d0 = 0;
    public boolean l0 = false;

    public e50(Context context, View view, int i, boolean z) {
        this.S = context;
        this.e0 = view;
        this.U = i;
        this.V = z;
        this.g0 = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.T = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.W = new Handler();
    }

    @Override // defpackage.nv3
    public final boolean a() {
        ArrayList arrayList = this.Y;
        return arrayList.size() > 0 && ((d50) arrayList.get(0)).a.q0.isShowing();
    }

    @Override // defpackage.qk2
    public final boolean b(t24 t24Var) {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d50 d50Var = (d50) obj;
            if (t24Var == d50Var.b) {
                d50Var.a.T.requestFocus();
                return true;
            }
        }
        if (!t24Var.hasVisibleItems()) {
            return false;
        }
        n(t24Var);
        pk2 pk2Var = this.n0;
        if (pk2Var != null) {
            pk2Var.F(t24Var);
        }
        return true;
    }

    @Override // defpackage.qk2
    public final boolean c() {
        return false;
    }

    @Override // defpackage.qk2
    public final void d(zj2 zj2Var, boolean z) {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (zj2Var == ((d50) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((d50) arrayList.get(i2)).b.c(false);
        }
        d50 d50Var = (d50) arrayList.remove(i);
        zj2 zj2Var2 = d50Var.b;
        ok2 ok2Var = d50Var.a;
        he heVar = ok2Var.q0;
        zj2Var2.r(this);
        if (this.q0) {
            lk2.b(heVar, null);
            heVar.setAnimationStyle(0);
        }
        ok2Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.g0 = ((d50) arrayList.get(size2 - 1)).c;
        } else {
            this.g0 = this.e0.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((d50) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        pk2 pk2Var = this.n0;
        if (pk2Var != null) {
            pk2Var.d(zj2Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.o0;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.o0.removeGlobalOnLayoutListener(this.Z);
            }
            this.o0 = null;
        }
        this.f0.removeOnAttachStateChangeListener(this.a0);
        this.p0.onDismiss();
    }

    @Override // defpackage.nv3
    public final void dismiss() {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        if (size > 0) {
            d50[] d50VarArr = (d50[]) arrayList.toArray(new d50[size]);
            for (int i = size - 1; i >= 0; i--) {
                d50 d50Var = d50VarArr[i];
                if (d50Var.a.q0.isShowing()) {
                    d50Var.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.nv3
    public final void f() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.X;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w((zj2) obj);
        }
        arrayList.clear();
        View view = this.e0;
        this.f0 = view;
        if (view != null) {
            boolean z = this.o0 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.o0 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.Z);
            }
            this.f0.addOnAttachStateChangeListener(this.a0);
        }
    }

    @Override // defpackage.qk2
    public final void h(pk2 pk2Var) {
        this.n0 = pk2Var;
    }

    @Override // defpackage.qk2
    public final void j() {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((d50) obj).a.T.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((wj2) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.nv3
    public final dz0 k() {
        ArrayList arrayList = this.Y;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d50) t00.h(1, arrayList)).a.T;
    }

    @Override // defpackage.qk2
    public final Parcelable m() {
        return null;
    }

    @Override // defpackage.ik2
    public final void n(zj2 zj2Var) {
        zj2Var.b(this, this.S);
        if (a()) {
            w(zj2Var);
        } else {
            this.X.add(zj2Var);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d50 d50Var;
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                d50Var = null;
                break;
            }
            d50Var = (d50) arrayList.get(i);
            if (!d50Var.a.q0.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (d50Var != null) {
            d50Var.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.ik2
    public final void p(View view) {
        if (this.e0 != view) {
            this.e0 = view;
            this.d0 = Gravity.getAbsoluteGravity(this.c0, view.getLayoutDirection());
        }
    }

    @Override // defpackage.ik2
    public final void q(boolean z) {
        this.l0 = z;
    }

    @Override // defpackage.ik2
    public final void r(int i) {
        if (this.c0 != i) {
            this.c0 = i;
            this.d0 = Gravity.getAbsoluteGravity(i, this.e0.getLayoutDirection());
        }
    }

    @Override // defpackage.ik2
    public final void s(int i) {
        this.h0 = true;
        this.j0 = i;
    }

    @Override // defpackage.ik2
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.p0 = onDismissListener;
    }

    @Override // defpackage.ik2
    public final void u(boolean z) {
        this.m0 = z;
    }

    @Override // defpackage.ik2
    public final void v(int i) {
        this.i0 = true;
        this.k0 = i;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:111:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0105  */
    /* JADX WARN: Code duplicated, block: B:57:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:64:0x014a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0156  */
    /* JADX WARN: Code duplicated, block: B:68:0x0159  */
    /* JADX WARN: Code duplicated, block: B:69:0x015b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x0165  */
    /* JADX WARN: Code duplicated, block: B:77:0x016f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0174  */
    /* JADX WARN: Code duplicated, block: B:80:0x0187  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b4 A[PHI: r5
  0x01b4: PHI (r5v17 int) = (r5v9 int), (r5v18 int) binds: [B:88:0x01b6, B:86:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01dd  */
    public final void w(zj2 zj2Var) {
        boolean z;
        int i;
        d50 d50Var;
        View childAt;
        Rect rect;
        Rect rect2;
        int i2;
        he heVar;
        dz0 dz0Var;
        int[] iArr;
        Rect rect3;
        int i3;
        boolean z2;
        int[] iArr2;
        int[] iArr3;
        int i4;
        int i5;
        int width;
        Method method;
        MenuItem item;
        wj2 wj2Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.S;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        wj2 wj2Var2 = new wj2(zj2Var, layoutInflaterFrom, this.V, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.l0) {
            wj2Var2.T = true;
        } else if (a()) {
            int size = zj2Var.W.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = zj2Var.getItem(i6);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i6++;
            }
            wj2Var2.T = z;
        }
        int iO = ik2.o(wj2Var2, context, this.T);
        ok2 ok2Var = new ok2(context, null, this.U, 0);
        ok2Var.t0 = this.b0;
        ok2Var.g0 = this;
        ok2Var.q0.setOnDismissListener(this);
        ok2Var.f0 = this.e0;
        ok2Var.c0 = this.d0;
        ok2Var.p0 = true;
        ok2Var.q0.setFocusable(true);
        ok2Var.q0.setInputMethodMode(2);
        ok2Var.p(wj2Var2);
        ok2Var.r(iO);
        ok2Var.c0 = this.d0;
        ArrayList arrayList = this.Y;
        if (arrayList.size() > 0) {
            d50Var = (d50) t00.h(1, arrayList);
            zj2 zj2Var2 = d50Var.b;
            int size2 = zj2Var2.W.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size2) {
                    item = null;
                    break;
                }
                item = zj2Var2.getItem(i7);
                if (item.hasSubMenu() && zj2Var == item.getSubMenu()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (item == null) {
                i = 1;
                childAt = null;
            } else {
                dz0 dz0Var2 = d50Var.a.T;
                ListAdapter adapter = dz0Var2.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    wj2Var = (wj2) headerViewListAdapter.getWrappedAdapter();
                } else {
                    wj2Var = (wj2) adapter;
                    headersCount = 0;
                }
                int count = wj2Var.getCount();
                i = 1;
                int i8 = 0;
                while (true) {
                    if (i8 >= count) {
                        i8 = -1;
                        break;
                    } else if (item == wj2Var.getItem(i8)) {
                        break;
                    } else {
                        i8++;
                    }
                }
                if (i8 != -1 && (firstVisiblePosition = (i8 + headersCount) - dz0Var2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < dz0Var2.getChildCount()) {
                    childAt = dz0Var2.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                i2 = Build.VERSION.SDK_INT;
                heVar = ok2Var.q0;
                if (i2 <= 28) {
                    method = ok2.u0;
                    if (method != null) {
                        try {
                            method.invoke(heVar, Boolean.FALSE);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    mk2.a(heVar, false);
                }
                lk2.a(ok2Var.q0, null);
                dz0Var = ((d50) arrayList.get(arrayList.size() - 1)).a.T;
                iArr = new int[2];
                dz0Var.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.f0.getWindowVisibleDisplayFrame(rect3);
                if (this.g0 == i) {
                    if (dz0Var.getWidth() + iArr[0] + iO > rect3.right) {
                        i3 = 0;
                    } else {
                        i3 = 1;
                    }
                } else if (iArr[0] - iO < 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.g0 = i3;
                if (Build.VERSION.SDK_INT >= 26) {
                    ok2Var.f0 = childAt;
                    i5 = 0;
                    i4 = 0;
                } else {
                    iArr2 = new int[2];
                    this.e0.getLocationOnScreen(iArr2);
                    iArr3 = new int[2];
                    childAt.getLocationOnScreen(iArr3);
                    if ((this.d0 & 7) == 5) {
                        iArr2[0] = this.e0.getWidth() + iArr2[0];
                        iArr3[0] = childAt.getWidth() + iArr3[0];
                    }
                    i4 = iArr3[0] - iArr2[0];
                    i5 = iArr3[1] - iArr2[1];
                }
                if ((this.d0 & 5) == 5) {
                    if (z2) {
                        width = i4 + iO;
                    } else {
                        iO = childAt.getWidth();
                        width = i4 - iO;
                    }
                } else if (z2) {
                    width = i4 + childAt.getWidth();
                } else {
                    width = i4 - iO;
                }
                ok2Var.W = width;
                ok2Var.b0 = true;
                ok2Var.a0 = true;
                ok2Var.l(i5);
            } else {
                if (this.h0) {
                    ok2Var.W = this.j0;
                }
                if (this.i0) {
                    ok2Var.l(this.k0);
                }
                rect = this.R;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                ok2Var.o0 = rect2;
            }
            arrayList.add(new d50(ok2Var, zj2Var, this.g0));
            ok2Var.f();
            dz0 dz0Var3 = ok2Var.T;
            dz0Var3.setOnKeyListener(this);
            if (d50Var == null || !this.m0 || zj2Var.d0 == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) dz0Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(zj2Var.d0);
            dz0Var3.addHeaderView(frameLayout, null, false);
            ok2Var.f();
            return;
        }
        i = 1;
        d50Var = null;
        childAt = null;
        if (childAt != null) {
            i2 = Build.VERSION.SDK_INT;
            heVar = ok2Var.q0;
            if (i2 <= 28) {
                method = ok2.u0;
                if (method != null) {
                    method.invoke(heVar, Boolean.FALSE);
                }
            } else {
                mk2.a(heVar, false);
            }
            lk2.a(ok2Var.q0, null);
            dz0Var = ((d50) arrayList.get(arrayList.size() - 1)).a.T;
            iArr = new int[2];
            dz0Var.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.f0.getWindowVisibleDisplayFrame(rect3);
            if (this.g0 == i) {
                if (dz0Var.getWidth() + iArr[0] + iO > rect3.right) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
            } else if (iArr[0] - iO < 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            if (i3 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.g0 = i3;
            if (Build.VERSION.SDK_INT >= 26) {
                ok2Var.f0 = childAt;
                i5 = 0;
                i4 = 0;
            } else {
                iArr2 = new int[2];
                this.e0.getLocationOnScreen(iArr2);
                iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.d0 & 7) == 5) {
                    iArr2[0] = this.e0.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                }
                i4 = iArr3[0] - iArr2[0];
                i5 = iArr3[1] - iArr2[1];
            }
            if ((this.d0 & 5) == 5) {
                if (z2) {
                    width = i4 + iO;
                } else {
                    iO = childAt.getWidth();
                    width = i4 - iO;
                }
            } else if (z2) {
                width = i4 + childAt.getWidth();
            } else {
                width = i4 - iO;
            }
            ok2Var.W = width;
            ok2Var.b0 = true;
            ok2Var.a0 = true;
            ok2Var.l(i5);
        } else {
            if (this.h0) {
                ok2Var.W = this.j0;
            }
            if (this.i0) {
                ok2Var.l(this.k0);
            }
            rect = this.R;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            ok2Var.o0 = rect2;
        }
        arrayList.add(new d50(ok2Var, zj2Var, this.g0));
        ok2Var.f();
        dz0 dz0Var4 = ok2Var.T;
        dz0Var4.setOnKeyListener(this);
        if (d50Var == null) {
        }
    }

    @Override // defpackage.qk2
    public final void g(Parcelable parcelable) {
    }
}

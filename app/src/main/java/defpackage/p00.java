package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.Surface;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p00 implements kh, xz, gi4, c52, b52, x71, q54, ts0, th2, ri0, xi2, ys1, zn3, wp2, vr {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ p00(pf0 pf0Var, v20 v20Var, ArrayList arrayList) {
        this.R = 22;
        this.S = v20Var;
        this.T = arrayList;
    }

    @Override // defpackage.xz
    public Object D(wz wzVar) {
        switch (this.R) {
            case 1:
                w30 w30Var = (w30) this.S;
                ScanQrActivity scanQrActivity = (ScanQrActivity) this.T;
                Executor executor = w30Var.d;
                executor.execute(new v30(w30Var, scanQrActivity, executor, 1, wzVar, SystemClock.elapsedRealtime()));
                return "CameraX initInternal";
            case 22:
                v20 v20Var = (v20) this.S;
                ArrayList arrayList = (ArrayList) this.T;
                h00 h00Var = new h00(wzVar, v20Var);
                arrayList.add(h00Var);
                v20Var.c(a66.a(), h00Var);
                return "waitForCaptureResult";
            case 23:
                xa3 xa3Var = (xa3) this.S;
                w30 w30Var2 = (w30) this.T;
                xv1.f(xa3Var, "this$0");
                synchronized (xa3Var.a) {
                    s70 s70VarH = di5.h(gg1.b(gt1.T), new li2(new y(w30Var2, 13), 5), a66.a());
                    s70VarH.a(new lg1(s70VarH, new h93(13, wzVar, w30Var2, false), 0), a66.a());
                }
                return "ProcessCameraProvider-initializeCameraX";
            case 27:
                r54 r54Var = (r54) this.S;
                ((AtomicReference) this.T).set(wzVar);
                return "SurfaceRequest-surface-recreation(" + r54Var.hashCode() + ")";
            default:
                ta4 ta4Var = (ta4) this.S;
                Surface surface = (Surface) this.T;
                ej5.a("TextureViewImpl");
                ta4Var.h.a(surface, a66.a(), new s40(wzVar, 3));
                return "provideSurface[request=" + ta4Var.h + " surface=" + surface + "]";
        }
    }

    @Override // defpackage.th2
    public void a(gg2 gg2Var) {
        switch (this.R) {
            case 13:
                uh2 uh2Var = (uh2) this.S;
                Bundle bundle = (Bundle) this.T;
                ih2 ih2Var = uh2Var.h;
                if (bundle == null) {
                    Bundle bundle2 = Bundle.EMPTY;
                }
                ih2Var.l(gg2Var);
                break;
            default:
                uh2 uh2Var2 = (uh2) this.S;
                String str = ((dc2) this.T).R;
                if (TextUtils.isEmpty(str)) {
                    qi5.g("onRemoveQueueItem(): Media ID shouldn't be null");
                } else {
                    l73 l73Var = uh2Var2.h.s;
                    if (l73Var.q0(17)) {
                        qb4 qb4VarB0 = l73Var.B0();
                        pb4 pb4Var = new pb4();
                        for (int i = 0; i < qb4VarB0.getWindowCount(); i++) {
                            if (TextUtils.equals(qb4VarB0.getWindow(i, pb4Var).c.a, str)) {
                                l73Var.Q(i);
                            }
                        }
                    } else {
                        qi5.g("Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    }
                }
                break;
        }
    }

    @Override // defpackage.ri0
    public void accept(Object obj) {
        switch (this.R) {
            case 15:
                yi2 yi2Var = (yi2) this.S;
                jj4 jj4VarB = (jj4) this.T;
                l73 l73Var = (l73) obj;
                yi2Var.getClass();
                ut1 ut1Var = jj4VarB.A;
                if (!ut1Var.isEmpty()) {
                    ij4 ij4VarC = jj4VarB.a().c();
                    uu4 uu4VarJ = ut1Var.values().iterator();
                    while (uu4VarJ.hasNext()) {
                        fj4 fj4Var = (fj4) uu4VarJ.next();
                        aj4 aj4Var = (aj4) yi2Var.i.Y.get(fj4Var.a.b);
                        if (aj4Var == null || fj4Var.a.a != aj4Var.a) {
                            ij4VarC.a(fj4Var);
                        } else {
                            ij4VarC.a(new fj4(aj4Var, fj4Var.b));
                        }
                    }
                    jj4VarB = ij4VarC.b();
                }
                l73Var.O(jj4VarB);
                break;
            default:
                yi2 yi2Var2 = (yi2) this.S;
                gg2 gg2Var = (gg2) this.T;
                ih2 ih2Var = (ih2) yi2Var2.e.get();
                if (ih2Var != null && !ih2Var.h()) {
                    ih2Var.f(gg2Var, false);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.zn3
    public Object apply(Object obj) {
        bo3 bo3Var = (bo3) this.S;
        wm wmVar = (wm) this.T;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        wl wlVar = bo3Var.U;
        ArrayList arrayListK = bo3Var.k(sQLiteDatabase, wmVar, wlVar.b);
        for (ra3 ra3Var : ra3.values()) {
            if (ra3Var != wmVar.c) {
                int size = wlVar.b - arrayListK.size();
                if (size <= 0) {
                    break;
                }
                l65 l65VarA = wm.a();
                l65VarA.H(wmVar.a);
                if (ra3Var == null) {
                    throw new NullPointerException("Null priority");
                }
                l65VarA.U = ra3Var;
                l65VarA.T = wmVar.b;
                arrayListK.addAll(bo3Var.k(sQLiteDatabase, l65VarA.d(), size));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < arrayListK.size(); i++) {
            sb.append(((im) arrayListK.get(i)).a);
            if (i < arrayListK.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j), hashSet);
                }
                hashSet.add(new ao3(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListK.listIterator();
        while (listIterator.hasNext()) {
            im imVar = (im) listIterator.next();
            long j2 = imVar.a;
            if (map.containsKey(Long.valueOf(j2))) {
                jl2 jl2VarC = imVar.c.c();
                for (ao3 ao3Var : (Set) map.get(Long.valueOf(j2))) {
                    jl2VarC.a(ao3Var.a, ao3Var.b);
                }
                listIterator.set(new im(j2, imVar.b, jl2VarC.e()));
            }
        }
        return arrayListK;
    }

    @Override // defpackage.q54
    public void b(tm tmVar) {
        hs0 hs0Var = (hs0) this.S;
        r54 r54Var = (r54) this.T;
        hs0Var.getClass();
        pg1 pg1Var = (r54Var.c.a() && tmVar.d) ? pg1.T : pg1.S;
        av2 av2Var = hs0Var.R;
        sg1.d(av2Var.a, true);
        sg1.c(av2Var.c);
        if (av2Var.l != pg1Var) {
            av2Var.l = pg1Var;
            av2Var.k(av2Var.m);
        }
    }

    @Override // defpackage.x71
    public u71[] c() {
        rr0 rr0Var = (rr0) this.S;
        mc1 mc1Var = (mc1) this.T;
        return new u71[]{rr0Var.c.c(mc1Var) ? new i34(rr0Var.c.g(mc1Var), mc1Var) : new qr0(mc1Var)};
    }

    @Override // defpackage.c52
    public void e(Object obj, db1 db1Var) {
        v9 v9Var = (v9) obj;
        v9Var.d((sz2) this.T, new t65(db1Var, ((ap0) this.S).V));
    }

    @Override // defpackage.wp2
    public void f(NestedScrollView nestedScrollView, int i) {
        e66.b((View) this.T, (NestedScrollView) this.S);
    }

    @Override // defpackage.ys1
    public void h(zs1 zs1Var) {
        switch (this.R) {
            case 21:
                qd1 qd1Var = (qd1) this.S;
                ys1 ys1Var = (ys1) this.T;
                qd1Var.getClass();
                ys1Var.h(qd1Var);
                break;
            default:
                m40 m40Var = (m40) this.S;
                ys1 ys1Var2 = (ys1) this.T;
                m40Var.getClass();
                ys1Var2.h(m40Var);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    @Override // defpackage.ts0
    public dj3 i(int i, aj4 aj4Var, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        aj4 aj4Var2 = aj4Var;
        switch (this.R) {
            case 10:
                qs0 qs0Var = (qs0) this.S;
                int i6 = ((int[]) this.T)[i];
                int i7 = qs0Var.i;
                int i8 = qs0Var.j;
                boolean z = qs0Var.k;
                if (i7 == Integer.MAX_VALUE || i8 == Integer.MAX_VALUE) {
                    i2 = Integer.MAX_VALUE;
                } else {
                    int i9 = Integer.MAX_VALUE;
                    for (int i10 = 0; i10 < aj4Var2.a; i10++) {
                        mc1 mc1Var = aj4Var2.d[i10];
                        int i11 = mc1Var.s;
                        int i12 = mc1Var.t;
                        if (i11 > 0 && i12 > 0) {
                            if (!z) {
                                i4 = i7;
                                i5 = i8;
                            } else if ((i11 > i12) != (i7 > i8)) {
                                i5 = i7;
                                i4 = i8;
                            } else {
                                i4 = i7;
                                i5 = i8;
                            }
                            int i13 = i11 * i5;
                            int i14 = i12 * i4;
                            Point point = i13 >= i14 ? new Point(i4, lw4.f(i14, i11)) : new Point(lw4.f(i13, i12), i5);
                            int i15 = mc1Var.s;
                            int i16 = i15 * i12;
                            if (i15 >= ((int) (point.x * 0.98f)) && i12 >= ((int) (point.y * 0.98f)) && i16 < i9) {
                                i9 = i16;
                            }
                        }
                    }
                    i2 = i9;
                }
                pt1 pt1VarL = st1.l();
                int i17 = 0;
                while (i17 < aj4Var2.a) {
                    mc1 mc1Var2 = aj4Var2.d[i17];
                    int i18 = mc1Var2.s;
                    int i19 = (i18 == -1 || (i3 = mc1Var2.t) == -1) ? -1 : i18 * i3;
                    pt1VarL.a(new vs0(i, aj4Var2, i17, qs0Var, iArr[i17], i6, i2 == Integer.MAX_VALUE || (i19 != -1 && i19 <= i2)));
                    i17++;
                    aj4Var2 = aj4Var;
                }
                return pt1VarL.f();
            default:
                qs0 qs0Var2 = (qs0) this.S;
                String str = (String) this.T;
                pt1 pt1VarL2 = st1.l();
                for (int i20 = 0; i20 < aj4Var2.a; i20++) {
                    pt1VarL2.a(new ss0(i, aj4Var2, i20, qs0Var2, iArr[i20], str));
                }
                return pt1VarL2.f();
        }
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        switch (this.R) {
            case 5:
                ((v9) obj).q((u9) this.S, (mj4) this.T);
                break;
            case 6:
                ((v9) obj).s((u9) this.S, (ez2) this.T);
                break;
            default:
                ((v9) obj).o((u9) this.S, (xc2) this.T);
                break;
        }
    }

    @Override // defpackage.xi2
    public Object m(ih2 ih2Var, gg2 gg2Var, int i) {
        switch (this.R) {
            case 17:
                return ih2Var.h() ? dc6.f(new tt3(-100)) : lw4.d0((s42) ((xi2) this.S).m(ih2Var, gg2Var, i), new w40(ih2Var, gg2Var, (ki2) this.T, 6));
            default:
                return ih2Var.h() ? dc6.f(new tt3(-100)) : lw4.d0((s42) ((xi2) this.S).m(ih2Var, gg2Var, i), new w40(ih2Var, gg2Var, (wi2) this.T, 7));
        }
    }

    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v33, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v35, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.gi4
    public boolean onMenuItemClick(MenuItem menuItem) {
        List<TmdbMovie> list;
        int i = this.R;
        int i2 = 2;
        Object obj = this.T;
        Object obj2 = this.S;
        int i3 = 1;
        int i4 = 0;
        switch (i) {
            case 3:
                CategoryActivity categoryActivity = (CategoryActivity) obj2;
                MaterialToolbar materialToolbar = (MaterialToolbar) obj;
                ArrayList arrayList = CategoryActivity.Z0;
                ArrayList arrayList2 = categoryActivity.q0;
                LinkedHashSet linkedHashSet = categoryActivity.y0;
                int itemId = menuItem.getItemId();
                if (itemId == R.id.action_select) {
                    if (arrayList2 == null || !arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj3 = arrayList2.get(i5);
                            i5++;
                            if (((TmdbMovie) obj3).getId() != -1) {
                                categoryActivity.x0 = true;
                                linkedHashSet.clear();
                                MenuItem menuItemFindItem = materialToolbar.getMenu().findItem(R.id.action_select);
                                if (menuItemFindItem != null) {
                                    menuItemFindItem.setVisible(false);
                                }
                                MenuItem menuItemFindItem2 = materialToolbar.getMenu().findItem(R.id.action_filter);
                                if (menuItemFindItem2 != null) {
                                    menuItemFindItem2.setVisible(false);
                                }
                                MenuItem menuItemFindItem3 = materialToolbar.getMenu().findItem(R.id.action_select_all);
                                if (menuItemFindItem3 != null) {
                                    menuItemFindItem3.setVisible(true);
                                }
                                MenuItem menuItemFindItem4 = materialToolbar.getMenu().findItem(R.id.action_delete);
                                if (menuItemFindItem4 != null) {
                                    menuItemFindItem4.setVisible(true);
                                }
                                materialToolbar.setTitle(categoryActivity.L());
                                p60 p60Var = categoryActivity.C0;
                                if (p60Var == null) {
                                    xv1.q("gridAdapter");
                                    throw null;
                                }
                                p60Var.notifyDataSetChanged();
                            }
                        }
                    }
                } else if (itemId == R.id.action_select_all) {
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj4 = arrayList2.get(i6);
                        i6++;
                        if (((TmdbMovie) obj4).getId() != -1) {
                            arrayList3.add(obj4);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                    int size3 = arrayList3.size();
                    while (i4 < size3) {
                        Object obj5 = arrayList3.get(i4);
                        i4++;
                        TmdbMovie tmdbMovie = (TmdbMovie) obj5;
                        arrayList4.add(tmdbMovie.getId() + "_" + tmdbMovie.getMediaType());
                    }
                    if (linkedHashSet.size() == arrayList4.size()) {
                        linkedHashSet.clear();
                    } else {
                        linkedHashSet.clear();
                        linkedHashSet.addAll(arrayList4);
                    }
                    materialToolbar.setTitle(categoryActivity.L());
                    p60 p60Var2 = categoryActivity.C0;
                    if (p60Var2 == null) {
                        xv1.q("gridAdapter");
                        throw null;
                    }
                    p60Var2.notifyDataSetChanged();
                } else if (itemId != R.id.action_delete) {
                    String[] strArr = (String[]) ex.e(categoryActivity).toArray(new String[0]);
                    j9 j9Var = new j9(categoryActivity);
                    j9Var.l(R.string.filter_title);
                    j9Var.k(strArr, categoryActivity.G0.ordinal(), new i60(categoryActivity, i4));
                    k9 k9VarM = j9Var.setNegativeButton(android.R.string.cancel, null).m();
                    int i7 = gv0.a;
                    gv0.b(k9VarM);
                } else if (linkedHashSet.isEmpty()) {
                    categoryActivity.z(materialToolbar);
                } else {
                    int size4 = linkedHashSet.size();
                    j9 j9Var2 = new j9(categoryActivity);
                    j9Var2.a.f = categoryActivity.getResources().getQuantityString(R.plurals.remove_items_fmt, size4, Integer.valueOf(size4));
                    j9Var2.setPositiveButton(R.string.dialog_yes, new j60(categoryActivity, materialToolbar, i4)).setNegativeButton(R.string.dialog_no, null).m();
                }
                return true;
            case 12:
                HistoryActivity historyActivity = (HistoryActivity) obj2;
                MaterialToolbar materialToolbar2 = (MaterialToolbar) obj;
                int i8 = HistoryActivity.C0;
                LinkedHashSet linkedHashSet2 = historyActivity.y0;
                if (menuItem.getItemId() == R.id.action_select) {
                    if (!historyActivity.u0.isEmpty()) {
                        historyActivity.x0 = true;
                        linkedHashSet2.clear();
                        menuItem.setVisible(false);
                        MenuItem menuItemFindItem5 = materialToolbar2.getMenu().findItem(R.id.action_filter);
                        if (menuItemFindItem5 != null) {
                            menuItemFindItem5.setVisible(false);
                        }
                        MenuItem menuItemFindItem6 = materialToolbar2.getMenu().findItem(R.id.action_select_all);
                        if (menuItemFindItem6 != null) {
                            menuItemFindItem6.setVisible(true);
                        }
                        MenuItem menuItemFindItem7 = materialToolbar2.getMenu().findItem(R.id.action_delete);
                        if (menuItemFindItem7 != null) {
                            menuItemFindItem7.setVisible(true);
                        }
                        materialToolbar2.setTitle(historyActivity.getString(R.string.select_items_to_remove));
                        RecyclerView recyclerView = historyActivity.q0;
                        if (recyclerView == null) {
                            xv1.q("rv");
                            throw null;
                        }
                        c adapter = recyclerView.getAdapter();
                        if (adapter != null) {
                            adapter.notifyDataSetChanged();
                        }
                    }
                } else if (menuItem.getItemId() == R.id.action_delete) {
                    if (linkedHashSet2.isEmpty()) {
                        historyActivity.x0 = false;
                        MenuItem menuItemFindItem8 = materialToolbar2.getMenu().findItem(R.id.action_select);
                        if (menuItemFindItem8 != null) {
                            menuItemFindItem8.setVisible(true);
                        }
                        MenuItem menuItemFindItem9 = materialToolbar2.getMenu().findItem(R.id.action_filter);
                        if (menuItemFindItem9 != null) {
                            menuItemFindItem9.setVisible(true);
                        }
                        MenuItem menuItemFindItem10 = materialToolbar2.getMenu().findItem(R.id.action_select_all);
                        if (menuItemFindItem10 != null) {
                            menuItemFindItem10.setVisible(false);
                        }
                        menuItem.setVisible(false);
                        materialToolbar2.setTitle(historyActivity.getString(R.string.nav_history));
                        RecyclerView recyclerView2 = historyActivity.q0;
                        if (recyclerView2 == null) {
                            xv1.q("rv");
                            throw null;
                        }
                        c adapter2 = recyclerView2.getAdapter();
                        if (adapter2 != null) {
                            adapter2.notifyDataSetChanged();
                        }
                    } else {
                        j9 j9Var3 = new j9(historyActivity);
                        j9Var3.a.f = materialToolbar2.getResources().getQuantityString(R.plurals.remove_items_fmt, linkedHashSet2.size(), Integer.valueOf(linkedHashSet2.size()));
                        j9Var3.setPositiveButton(R.string.dialog_yes, new sx(historyActivity, materialToolbar2, menuItem, i3)).setNegativeButton(R.string.dialog_no, null).m();
                    }
                } else if (menuItem.getItemId() == R.id.action_select_all) {
                    if (historyActivity.x0 && !historyActivity.u0.isEmpty()) {
                        RecyclerView recyclerView3 = historyActivity.q0;
                        if (recyclerView3 == null) {
                            xv1.q("rv");
                            throw null;
                        }
                        c adapter3 = recyclerView3.getAdapter();
                        jl1 jl1Var = adapter3 instanceof jl1 ? (jl1) adapter3 : null;
                        if (jl1Var != null && (list = jl1Var.a) != null) {
                            if (linkedHashSet2.size() == list.size()) {
                                linkedHashSet2.clear();
                                menuItem.setIcon(R.drawable.ic_select_all);
                            } else {
                                linkedHashSet2.clear();
                                ArrayList arrayList5 = new ArrayList(kc0.B(list, 10));
                                for (TmdbMovie tmdbMovie2 : list) {
                                    arrayList5.add(tmdbMovie2.getId() + "_" + tmdbMovie2.getMediaType());
                                }
                                linkedHashSet2.addAll(arrayList5);
                                menuItem.setIcon(R.drawable.ic_deselect_all);
                            }
                            RecyclerView recyclerView4 = historyActivity.q0;
                            if (recyclerView4 == null) {
                                xv1.q("rv");
                                throw null;
                            }
                            c adapter4 = recyclerView4.getAdapter();
                            if (adapter4 != null) {
                                adapter4.notifyDataSetChanged();
                            }
                            materialToolbar2.setTitle(linkedHashSet2.isEmpty() ? historyActivity.getString(R.string.select_items_to_remove) : historyActivity.getString(R.string.items_selected_fmt, Integer.valueOf(linkedHashSet2.size())));
                        }
                    }
                } else if (menuItem.getItemId() == R.id.action_filter) {
                    String[] strArr2 = {historyActivity.getString(R.string.sort_popular), historyActivity.getString(R.string.sort_rating), historyActivity.getString(R.string.sort_newest), historyActivity.getString(R.string.sort_title), historyActivity.getString(R.string.sort_title_desc)};
                    j9 j9Var4 = new j9(historyActivity);
                    j9Var4.l(R.string.filter_title);
                    j9Var4.k(strArr2, historyActivity.w0, new i60(historyActivity, i2));
                    k9 k9VarM2 = j9Var4.setNegativeButton(android.R.string.cancel, null).m();
                    int i9 = gv0.a;
                    gv0.b(k9VarM2);
                }
                return true;
            default:
                MyListActivity myListActivity = (MyListActivity) obj2;
                MaterialToolbar materialToolbar3 = (MaterialToolbar) obj;
                int i10 = MyListActivity.G0;
                LinkedHashSet linkedHashSet3 = myListActivity.A0;
                if (menuItem.getItemId() == R.id.action_select) {
                    ViewPager2 viewPager2 = myListActivity.q0;
                    if (viewPager2 == null) {
                        xv1.q("viewPager");
                        throw null;
                    }
                    if (!myListActivity.B(viewPager2.getCurrentItem()).isEmpty() || (!myListActivity.y() && (!myListActivity.s0.isEmpty() || !myListActivity.t0.isEmpty()))) {
                        myListActivity.z0 = true;
                        linkedHashSet3.clear();
                        menuItem.setVisible(false);
                        MenuItem menuItemFindItem11 = materialToolbar3.getMenu().findItem(R.id.action_filter);
                        if (menuItemFindItem11 != null) {
                            menuItemFindItem11.setVisible(false);
                        }
                        MenuItem menuItemFindItem12 = materialToolbar3.getMenu().findItem(R.id.action_select_all);
                        if (menuItemFindItem12 != null) {
                            menuItemFindItem12.setVisible(true);
                        }
                        MenuItem menuItemFindItem13 = materialToolbar3.getMenu().findItem(R.id.action_delete);
                        if (menuItemFindItem13 != null) {
                            menuItemFindItem13.setVisible(true);
                        }
                        materialToolbar3.setTitle(myListActivity.getString(R.string.select_items_to_remove));
                        ViewPager2 viewPager3 = myListActivity.q0;
                        if (viewPager3 == null) {
                            xv1.q("viewPager");
                            throw null;
                        }
                        c adapter5 = viewPager3.getAdapter();
                        if (adapter5 != null) {
                            adapter5.notifyDataSetChanged();
                        }
                        myListActivity.C();
                    }
                } else if (menuItem.getItemId() == R.id.action_new_list) {
                    w16.c(myListActivity, new qo2(myListActivity, i2));
                } else {
                    int i11 = 3;
                    if (menuItem.getItemId() == R.id.action_list_settings) {
                        bw4 bw4VarA = myListActivity.A();
                        if (bw4VarA != null) {
                            w16.d(myListActivity, bw4VarA.a, new ro2(myListActivity, i11));
                        }
                    } else if (menuItem.getItemId() == R.id.action_delete) {
                        if (linkedHashSet3.isEmpty()) {
                            myListActivity.z0 = false;
                            MenuItem menuItemFindItem14 = materialToolbar3.getMenu().findItem(R.id.action_select);
                            if (menuItemFindItem14 != null) {
                                menuItemFindItem14.setVisible(true);
                            }
                            MenuItem menuItemFindItem15 = materialToolbar3.getMenu().findItem(R.id.action_filter);
                            if (menuItemFindItem15 != null) {
                                menuItemFindItem15.setVisible(true);
                            }
                            MenuItem menuItemFindItem16 = materialToolbar3.getMenu().findItem(R.id.action_select_all);
                            if (menuItemFindItem16 != null) {
                                menuItemFindItem16.setVisible(false);
                            }
                            menuItem.setVisible(false);
                            materialToolbar3.setTitle(myListActivity.F());
                            ViewPager2 viewPager4 = myListActivity.q0;
                            if (viewPager4 == null) {
                                xv1.q("viewPager");
                                throw null;
                            }
                            c adapter6 = viewPager4.getAdapter();
                            if (adapter6 != null) {
                                adapter6.notifyDataSetChanged();
                            }
                        } else {
                            j9 j9Var5 = new j9(myListActivity);
                            j9Var5.a.f = materialToolbar3.getResources().getQuantityString(R.plurals.remove_items_fmt, linkedHashSet3.size(), Integer.valueOf(linkedHashSet3.size()));
                            j9Var5.setPositiveButton(R.string.dialog_yes, new sx(myListActivity, materialToolbar3, menuItem, i11)).setNegativeButton(R.string.dialog_no, null).m();
                        }
                    } else if (menuItem.getItemId() == R.id.action_select_all) {
                        if (myListActivity.z0) {
                            ViewPager2 viewPager5 = myListActivity.q0;
                            if (viewPager5 == null) {
                                xv1.q("viewPager");
                                throw null;
                            }
                            List<TmdbMovie> listB = myListActivity.B(viewPager5.getCurrentItem());
                            if (!c24.J(myListActivity.r0)) {
                                ArrayList arrayList6 = new ArrayList();
                                for (Object obj6 : listB) {
                                    String lowerCase = ((TmdbMovie) obj6).getTitle().toLowerCase(Locale.ROOT);
                                    xv1.e(lowerCase, "toLowerCase(...)");
                                    if (c24.w(lowerCase, myListActivity.r0, false)) {
                                        arrayList6.add(obj6);
                                    }
                                }
                                listB = arrayList6;
                            }
                            if (linkedHashSet3.size() == listB.size()) {
                                linkedHashSet3.clear();
                                menuItem.setIcon(R.drawable.ic_select_all);
                            } else {
                                linkedHashSet3.clear();
                                ArrayList arrayList7 = new ArrayList(kc0.B(listB, 10));
                                for (TmdbMovie tmdbMovie3 : listB) {
                                    arrayList7.add(tmdbMovie3.getId() + "_" + tmdbMovie3.getMediaType());
                                }
                                linkedHashSet3.addAll(arrayList7);
                                menuItem.setIcon(R.drawable.ic_deselect_all);
                            }
                            ViewPager2 viewPager6 = myListActivity.q0;
                            if (viewPager6 == null) {
                                xv1.q("viewPager");
                                throw null;
                            }
                            c adapter7 = viewPager6.getAdapter();
                            if (adapter7 != null) {
                                adapter7.notifyDataSetChanged();
                            }
                            materialToolbar3.setTitle(linkedHashSet3.isEmpty() ? myListActivity.getString(R.string.select_items_to_remove) : myListActivity.getString(R.string.items_selected_fmt, Integer.valueOf(linkedHashSet3.size())));
                        }
                    } else if (menuItem.getItemId() == R.id.action_filter) {
                        String[] strArr3 = {myListActivity.getString(R.string.sort_popular), myListActivity.getString(R.string.sort_rating), myListActivity.getString(R.string.sort_newest), myListActivity.getString(R.string.sort_title), myListActivity.getString(R.string.sort_title_desc)};
                        j9 j9Var6 = new j9(myListActivity);
                        j9Var6.l(R.string.filter_title);
                        j9Var6.k(strArr3, myListActivity.y0, new i60(myListActivity, i11));
                        k9 k9VarM3 = j9Var6.setNegativeButton(android.R.string.cancel, null).m();
                        int i12 = gv0.a;
                        gv0.b(k9VarM3);
                    }
                }
                return true;
        }
    }

    public /* synthetic */ p00(uh2 uh2Var, bt3 bt3Var, Bundle bundle) {
        this.R = 13;
        this.S = uh2Var;
        this.T = bundle;
    }

    public /* synthetic */ p00(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    @Override // defpackage.kh
    /* JADX INFO: renamed from: apply */
    public s42 mo0apply(Object obj) {
        y40 y40Var = (y40) this.S;
        it1 it1Var = (it1) this.T;
        y40Var.a();
        it1Var.a();
        return y40Var.l();
    }
}

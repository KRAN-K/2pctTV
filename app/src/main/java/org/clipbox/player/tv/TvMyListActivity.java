package org.clipbox.player.tv;

import android.content.Intent;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.b35;
import defpackage.bf1;
import defpackage.bw4;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cw4;
import defpackage.d35;
import defpackage.di5;
import defpackage.f62;
import defpackage.f74;
import defpackage.f91;
import defpackage.g53;
import defpackage.hp4;
import defpackage.ip4;
import defpackage.ix2;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ko4;
import defpackage.l46;
import defpackage.le4;
import defpackage.lo4;
import defpackage.me4;
import defpackage.mo2;
import defpackage.oi1;
import defpackage.oo2;
import defpackage.pi5;
import defpackage.q42;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.sp4;
import defpackage.v66;
import defpackage.xv1;
import defpackage.y;
import defpackage.yn4;
import defpackage.z5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvMyListActivity extends lo4 {
    public static final /* synthetic */ int n1 = 0;
    public boolean l1;
    public final f74 k1 = di5.e(new ip4(this, 2));
    public final ip4 m1 = new ip4(this, 1);

    public static TmdbMovie N0(mo2 mo2Var) {
        return new TmdbMovie(mo2Var.a, mo2Var.c, mo2Var.d, mo2Var.e, "", mo2Var.f, mo2Var.g, mo2Var.b, null, 0, false, null, null, 7936, null);
    }

    public static Integer P0(String str) {
        if (!k24.u(str, "u", false)) {
            str = null;
        }
        if (str != null) {
            return j24.k(c24.z(1, str));
        }
        return null;
    }

    @Override // defpackage.lo4
    public final boolean A() {
        Integer numP0 = P0(O0());
        if (numP0 == null) {
            return false;
        }
        int iIntValue = numP0.intValue();
        oi1.r(this, iIntValue, new hp4(this, iIntValue, 1));
        return true;
    }

    @Override // defpackage.lo4
    public final boolean D0() {
        return !O0().equals("lists");
    }

    @Override // defpackage.lo4
    public final boolean E0() {
        return true;
    }

    @Override // defpackage.lo4
    public final String F() {
        String strO0 = O0();
        if (strO0.equals("favourites")) {
            String string = getString(R.string.tv_empty_favourites);
            xv1.e(string, "getString(...)");
            return string;
        }
        if (strO0.equals("history")) {
            String string2 = getString(R.string.tv_empty_history);
            xv1.e(string2, "getString(...)");
            return string2;
        }
        if (Q0().contains(strO0)) {
            String string3 = getString(R.string.lists_empty);
            xv1.e(string3, "getString(...)");
            return string3;
        }
        if (strO0.equals("lists")) {
            return "";
        }
        String string4 = getString(R.string.tv_empty_watchlist);
        xv1.e(string4, "getString(...)");
        return string4;
    }

    @Override // defpackage.lo4
    public final boolean F0() {
        return !O0().equals("lists");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.lo4
    public final int H0(String str) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        switch (str.hashCode()) {
            case -1068259517:
                if (str.equals("movies")) {
                    return R.drawable.ic_tab_movies;
                }
                break;
            case -905838985:
                if (str.equals("series")) {
                    return R.drawable.ic_tab_tv;
                }
                break;
            case -279939603:
                if (str.equals("watchlist")) {
                    return R.drawable.ic_tab_mylist;
                }
                break;
            case 102982549:
                if (str.equals("lists")) {
                    return R.drawable.ic_user_list;
                }
                break;
            case 586052842:
                if (str.equals("favourites")) {
                    return R.drawable.ic_star;
                }
                break;
            case 926934164:
                if (str.equals("history")) {
                    return R.drawable.ic_history;
                }
                break;
        }
        if (k24.u(str, "u", false)) {
            return R.drawable.ic_user_list;
        }
        return 0;
    }

    @Override // defpackage.lo4
    public final List I(TmdbMovie tmdbMovie) {
        int iIntValue;
        bw4 bw4VarE;
        xv1.f(tmdbMovie, "m");
        Integer numP0 = P0(O0());
        if (numP0 == null || (bw4VarE = cw4.e(this, (iIntValue = numP0.intValue()))) == null) {
            return j21.R;
        }
        String str = bw4VarE.b;
        String string = getString(R.string.lists_remove_from_fmt, str);
        xv1.e(string, "getString(...)");
        return v66.p(new sp4(R.drawable.ic_trash, new g53(this, iIntValue, tmdbMovie, str, 3), string));
    }

    @Override // defpackage.lo4
    public final List I0() {
        return ((Integer) this.k1.getValue()) != null ? j21.R : jc0.v(new qw2("watchlist", getString(R.string.tab_mylist)), new qw2("favourites", getString(R.string.tab_favourites)), new qw2("history", getString(R.string.nav_history)), new qw2("lists", getString(R.string.tab_personal_lists)));
    }

    @Override // defpackage.lo4
    public final boolean L() {
        return true;
    }

    public final ArrayList M0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TmdbMovie tmdbMovie = (TmdbMovie) obj;
            me4 me4Var = me4.a;
            if (!me4.P(tmdbMovie.getId(), tmdbMovie.getMediaType())) {
                arrayList2.add(obj);
            }
        }
        List list = ix2.a;
        if (!ix2.h(this)) {
            return arrayList2;
        }
        if (!this.l1) {
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                me4 me4Var2 = me4.a;
                if (!me4.w(((TmdbMovie) obj2).getId())) {
                    arrayList3.add(obj2);
                }
            }
            int i4 = 10;
            ArrayList arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj3;
                arrayList4.add(new qw2(Integer.valueOf(tmdbMovie2.getId()), tmdbMovie2.getMediaType()));
            }
            if (!arrayList4.isEmpty()) {
                this.l1 = true;
                l46.c(pi5.a(this), null, new le4(this, arrayList4, null, i4), 3);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size4 = arrayList2.size();
        while (i < size4) {
            Object obj4 = arrayList2.get(i);
            i++;
            TmdbMovie tmdbMovie3 = (TmdbMovie) obj4;
            List list2 = ix2.a;
            me4 me4Var3 = me4.a;
            if (!ix2.c(this, me4.m(tmdbMovie3.getId()), me4.w(tmdbMovie3.getId()))) {
                arrayList5.add(obj4);
            }
        }
        return arrayList5;
    }

    public final String O0() {
        String str = this.U0;
        return c24.J(str) ? b0() : str;
    }

    public final List Q0() {
        Integer num = (Integer) this.k1.getValue();
        return jc0.w(num != null ? cd2.l(num.intValue(), "u") : null);
    }

    @Override // defpackage.lo4
    public final qw2 Y() {
        if (O0().equals("lists")) {
            return new qw2(getString(R.string.lists_new), Integer.valueOf(R.drawable.ic_plus));
        }
        return null;
    }

    @Override // defpackage.lo4
    public final String b0() {
        String stringExtra;
        String strL;
        Integer num = (Integer) this.k1.getValue();
        if (num != null && (strL = cd2.l(num.intValue(), "u")) != null) {
            return strL;
        }
        Intent intent = getIntent();
        String str = null;
        if (intent != null && (stringExtra = intent.getStringExtra("tv_mylist_tab")) != null && (stringExtra.equals("history") || stringExtra.equals("favourites") || stringExtra.equals("lists"))) {
            str = stringExtra;
        }
        return str == null ? "watchlist" : str;
    }

    @Override // defpackage.lo4
    public final bf1 d0() {
        Integer numP0 = P0(O0());
        if (numP0 != null) {
            return new hp4(this, numP0.intValue(), 0);
        }
        return null;
    }

    @Override // defpackage.lo4
    public final Object e0(int i, String str, qj0 qj0Var) {
        String posterPath;
        Object obj;
        if (xv1.a(str, "favourites")) {
            f91 f91Var = f91.a;
            List listA = f91.a(this);
            ArrayList arrayList = new ArrayList(kc0.B(listA, 10));
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(N0((mo2) it.next()));
            }
            return M0(arrayList);
        }
        if (xv1.a(str, "history")) {
            d35 d35Var = d35.a;
            List<b35> listB = d35.b(this);
            ArrayList arrayList2 = new ArrayList(kc0.B(listB, 10));
            for (b35 b35Var : listB) {
                arrayList2.add(new TmdbMovie(b35Var.a, b35Var.c, b35Var.d, b35Var.e, "", b35Var.f, b35Var.h, b35Var.b, null, 0, false, null, null, 7936, null));
            }
            return M0(arrayList2);
        }
        int i2 = 0;
        if (xv1.a(str, "movies")) {
            oo2 oo2Var = oo2.a;
            List listA2 = oo2.a(this);
            ArrayList arrayList3 = new ArrayList(kc0.B(listA2, 10));
            Iterator it2 = listA2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(N0((mo2) it2.next()));
            }
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList3.size();
            while (i2 < size) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                if (!xv1.a(((TmdbMovie) obj2).getMediaType(), "tv")) {
                    arrayList4.add(obj2);
                }
            }
            return M0(arrayList4);
        }
        if (xv1.a(str, "series")) {
            oo2 oo2Var2 = oo2.a;
            List listA3 = oo2.a(this);
            ArrayList arrayList5 = new ArrayList(kc0.B(listA3, 10));
            Iterator it3 = listA3.iterator();
            while (it3.hasNext()) {
                arrayList5.add(N0((mo2) it3.next()));
            }
            ArrayList arrayList6 = new ArrayList();
            int size2 = arrayList5.size();
            while (i2 < size2) {
                Object obj3 = arrayList5.get(i2);
                i2++;
                if (xv1.a(((TmdbMovie) obj3).getMediaType(), "tv")) {
                    arrayList6.add(obj3);
                }
            }
            return M0(arrayList6);
        }
        if (Q0().contains(str)) {
            CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
            Integer numP0 = P0(str);
            return M0(cw4.f(this, numP0 != null ? numP0.intValue() : 0));
        }
        if (!xv1.a(str, "lists")) {
            oo2 oo2Var3 = oo2.a;
            List listA4 = oo2.a(this);
            ArrayList arrayList7 = new ArrayList(kc0.B(listA4, 10));
            Iterator it4 = listA4.iterator();
            while (it4.hasNext()) {
                arrayList7.add(N0((mo2) it4.next()));
            }
            return M0(arrayList7);
        }
        List<bw4> listA5 = cw4.a(this);
        ArrayList arrayList8 = new ArrayList(kc0.B(listA5, 10));
        for (bw4 bw4Var : listA5) {
            CopyOnWriteArrayList copyOnWriteArrayList2 = cw4.a;
            ArrayList arrayListM0 = M0(cw4.f(this, bw4Var.a));
            int i3 = -(bw4Var.a + 100);
            String strM = cd2.m(arrayListM0.size(), bw4Var.b, "  ·  ");
            int size3 = arrayListM0.size();
            int i4 = 0;
            do {
                posterPath = null;
                if (i4 >= size3) {
                    obj = null;
                    break;
                }
                obj = arrayListM0.get(i4);
                i4++;
            } while (((TmdbMovie) obj).getPosterPath() == null);
            TmdbMovie tmdbMovie = (TmdbMovie) obj;
            if (tmdbMovie != null) {
                posterPath = tmdbMovie.getPosterPath();
            }
            arrayList8.add(new TmdbMovie(i3, strM, posterPath, null, "", "", 0.0d, "list", null, 0, false, null, null, 7936, null));
        }
        return arrayList8;
    }

    @Override // defpackage.lo4
    public final String j0() {
        return O0().equals("history") ? "history" : "mylist";
    }

    @Override // defpackage.lo4
    public final boolean k0() {
        return O0().equals("history");
    }

    @Override // defpackage.lo4
    public final boolean l0(TmdbMovie tmdbMovie) {
        xv1.f(tmdbMovie, "m");
        Integer numValueOf = xv1.a(tmdbMovie.getMediaType(), "list") ? Integer.valueOf((-tmdbMovie.getId()) - 100) : null;
        if (numValueOf == null) {
            return false;
        }
        oi1.r(this, numValueOf.intValue(), new ip4(this, 0));
        return true;
    }

    @Override // defpackage.lo4
    public final void m0() {
        y yVar = new y(this, 18);
        String string = getString(R.string.lists_new);
        xv1.e(string, "getString(...)");
        z5 z5Var = new z5(this, yVar, 17);
        String string2 = getString(R.string.lists_name_hint);
        xv1.e(string2, "getString(...)");
        List listP = v66.p(new yn4(string2, "", 2));
        String string3 = getString(R.string.lists_create);
        xv1.e(string3, "getString(...)");
        oi1.x(this, string, null, listP, string3, new f62(3, z5Var), 36);
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onStart() {
        super.onStart();
        CopyOnWriteArraySet copyOnWriteArraySet = q42.a;
        ip4 ip4Var = this.m1;
        xv1.f(ip4Var, "l");
        q42.a.add(ip4Var);
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onStop() {
        CopyOnWriteArraySet copyOnWriteArraySet = q42.a;
        ip4 ip4Var = this.m1;
        xv1.f(ip4Var, "l");
        q42.a.remove(ip4Var);
        super.onStop();
    }

    @Override // defpackage.lo4
    public final void p0(TmdbMovie tmdbMovie) {
        xv1.f(tmdbMovie, "m");
        Integer numValueOf = xv1.a(tmdbMovie.getMediaType(), "list") ? Integer.valueOf((-tmdbMovie.getId()) - 100) : null;
        if (numValueOf != null) {
            startActivity(new Intent(this, (Class<?>) TvMyListActivity.class).putExtra("tv_mylist_user_list", numValueOf.intValue()));
        } else {
            super.p0(tmdbMovie);
        }
    }

    @Override // defpackage.lo4
    public final String q0() {
        String strO0 = O0();
        if (strO0.equals("history")) {
            String string = getString(R.string.nav_history);
            xv1.e(string, "getString(...)");
            return string;
        }
        if (strO0.equals("lists")) {
            String string2 = getString(R.string.tab_personal_lists);
            xv1.e(string2, "getString(...)");
            return string2;
        }
        if (!Q0().contains(strO0)) {
            if (strO0.equals("favourites")) {
                String string3 = getString(R.string.tab_favourites);
                xv1.e(string3, "getString(...)");
                return string3;
            }
            String string4 = getString(R.string.tab_mylist);
            xv1.e(string4, "getString(...)");
            return string4;
        }
        Integer numP0 = P0(O0());
        if (numP0 != null) {
            bw4 bw4VarE = cw4.e(this, numP0.intValue());
            String str = bw4VarE != null ? bw4VarE.b : null;
            if (str != null) {
                return str;
            }
        }
        String string5 = getString(R.string.tab_mylist);
        xv1.e(string5, "getString(...)");
        return string5;
    }

    @Override // defpackage.lo4
    public final bf1 x0(TmdbMovie tmdbMovie) {
        xv1.f(tmdbMovie, "movie");
        if (O0().equals("history")) {
            return new ko4(this, tmdbMovie, 2);
        }
        return null;
    }

    @Override // defpackage.lo4
    public final void y0(Set set) {
        String strB0 = this.U0;
        if (c24.J(strB0)) {
            strB0 = b0();
        }
        if (strB0.equals("favourites")) {
            f91 f91Var = f91.a;
            f91.d(this, set);
            return;
        }
        if (strB0.equals("history")) {
            d35 d35Var = d35.a;
            d35.h(this, set);
        } else if (!Q0().contains(strB0)) {
            oo2 oo2Var = oo2.a;
            oo2.g(this, set);
        } else {
            CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
            Integer numP0 = P0(this.U0);
            cw4.g(this, numP0 != null ? numP0.intValue() : 0, set);
        }
    }
}

package org.clipbox.player.tv;

import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.c24;
import defpackage.cu3;
import defpackage.cx;
import defpackage.dx;
import defpackage.e86;
import defpackage.ec4;
import defpackage.ex;
import defpackage.h66;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jw0;
import defpackage.kc0;
import defpackage.ky2;
import defpackage.l46;
import defpackage.le4;
import defpackage.lo4;
import defpackage.me4;
import defpackage.nn4;
import defpackage.o56;
import defpackage.pi5;
import defpackage.pm4;
import defpackage.q3;
import defpackage.qj0;
import defpackage.qr4;
import defpackage.qw2;
import defpackage.qw4;
import defpackage.r72;
import defpackage.sj0;
import defpackage.sr4;
import defpackage.tk0;
import defpackage.tr4;
import defpackage.tz3;
import defpackage.ur4;
import defpackage.v01;
import defpackage.vj1;
import defpackage.xn4;
import defpackage.xo2;
import defpackage.xq;
import defpackage.xv1;
import defpackage.y2;
import defpackage.y60;
import defpackage.yh3;
import defpackage.yr0;
import defpackage.zm;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvSearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvSearchActivity extends lo4 {
    public static final /* synthetic */ int z1 = 0;
    public EditText k1;
    public TextView l1;
    public View m1;
    public final xo2 n1;
    public boolean o1;
    public String p1;
    public View q1;
    public String r1;
    public final Handler s1;
    public boolean t1;
    public boolean u1;
    public tz3 v1;
    public Object w1;
    public String x1;
    public cx y1;

    public TvSearchActivity() {
        xo2 xo2Var = new xo2();
        j21 j21Var = j21.R;
        xo2Var.b = j21Var;
        this.n1 = xo2Var;
        this.p1 = "";
        this.s1 = new Handler(Looper.getMainLooper());
        this.w1 = j21Var;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Collection] */
    @Override // defpackage.lo4
    public final String F() {
        if (this.p1.length() < 2) {
            String string = getString(R.string.tv_search_prompt);
            xv1.e(string, "getString(...)");
            return string;
        }
        if (this.w1.isEmpty()) {
            String string2 = getString(R.string.tv_search_no_results, this.p1);
            xv1.e(string2, "getString(...)");
            return string2;
        }
        String string3 = getString(R.string.search_filter_no_matches);
        xv1.e(string3, "getString(...)");
        return string3;
    }

    @Override // defpackage.lo4
    public final Set G0() {
        return cu3.h(TMDb3.Params.Key.YEAR);
    }

    @Override // defpackage.lo4
    public final boolean H() {
        return xv1.a(N0(), Boolean.TRUE) || super.H();
    }

    @Override // defpackage.lo4
    public final List I0() {
        return jc0.v(new qw2("all", getString(R.string.search_filter_all)), new qw2("movies", getString(R.string.search_filter_movies)), new qw2("series", getString(R.string.search_filter_series)), new qw2("top", getString(R.string.search_filter_top_rated)), new qw2("new", getString(R.string.search_filter_newest)), new qw2(TMDb3.Params.Key.YEAR, getString(R.string.browse_year)));
    }

    public final void M0(String str) {
        if (c24.J(str)) {
            return;
        }
        tz3 tz3Var = this.v1;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        this.s1.removeCallbacksAndMessages(null);
        this.t1 = true;
        EditText editText = this.k1;
        if (editText == null) {
            xv1.q("field");
            throw null;
        }
        editText.setText(str);
        EditText editText2 = this.k1;
        if (editText2 == null) {
            xv1.q("field");
            throw null;
        }
        editText2.setSelection(str.length());
        EditText editText3 = this.k1;
        if (editText3 == null) {
            xv1.q("field");
            throw null;
        }
        editText3.clearComposingText();
        Object systemService = getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            EditText editText4 = this.k1;
            if (editText4 == null) {
                xv1.q("field");
                throw null;
            }
            inputMethodManager.hideSoftInputFromWindow(editText4.getWindowToken(), 0);
        }
        this.t1 = false;
        if (!str.equals(this.p1)) {
            this.y1 = null;
            P0();
        }
        this.p1 = str;
        this.u1 = true;
        S0(j21.R);
        R0(null);
        View view = this.m1;
        if (view == null) {
            xv1.q("clearHistory");
            throw null;
        }
        view.setVisibility(8);
        try {
            if (str.length() >= 2) {
                h66.a(this, str);
            }
        } catch (Throwable th) {
            o56.a(th);
        }
        w0();
    }

    public final Boolean N0() {
        EditText editText = this.k1;
        if (editText == null) {
            xv1.q("field");
            throw null;
        }
        if (editText.requestFocus()) {
            return Boolean.TRUE;
        }
        return null;
    }

    public final void O0() {
        if (this.q1 == null) {
            return;
        }
        EditText editText = this.k1;
        if (editText == null) {
            xv1.q("field");
            throw null;
        }
        Editable text = editText.getText();
        xv1.e(text, "getText(...)");
        boolean zJ = c24.J(text);
        if (zJ) {
            View view = this.q1;
            if (view == null) {
                xv1.q("clearQuery");
                throw null;
            }
            if (view.hasFocus()) {
                EditText editText2 = this.k1;
                if (editText2 == null) {
                    xv1.q("field");
                    throw null;
                }
                editText2.requestFocus();
            }
        }
        View view2 = this.q1;
        if (view2 != null) {
            view2.setVisibility(!zJ ? 0 : 8);
        } else {
            xv1.q("clearQuery");
            throw null;
        }
    }

    public final void P0() {
        Object obj;
        cx cxVar = this.y1;
        int i = 0;
        String string = null;
        if (cxVar != null) {
            ArrayList arrayListF = ex.f(this);
            int size = arrayListF.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayListF.get(i2);
                    i2++;
                }
            } while (!xv1.a(((qw2) obj).S, cxVar));
            qw2 qw2Var = (qw2) obj;
            if (qw2Var != null) {
                string = (String) qw2Var.R;
            }
        }
        if (string == null) {
            string = getString(R.string.browse_year);
            xv1.e(string, "getString(...)");
        }
        boolean z = cxVar != null;
        pm4 pm4Var = this.T0;
        if (pm4Var != null) {
            LinkedHashSet linkedHashSet = pm4Var.g;
            ArrayList arrayList = pm4Var.f;
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    i = -1;
                    break;
                }
                Object obj2 = arrayList.get(i3);
                i3++;
                if (xv1.a(((qw2) obj2).R, TMDb3.Params.Key.YEAR)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            arrayList.set(i, new qw2(TMDb3.Params.Key.YEAR, string));
            if (z) {
                linkedHashSet.add(TMDb3.Params.Key.YEAR);
            } else {
                linkedHashSet.remove(TMDb3.Params.Key.YEAR);
            }
            pm4Var.notifyItemChanged(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c2 A[PHI: r0
  0x00c2: PHI (r0v10 java.util.List) = (r0v9 java.util.List), (r0v15 java.util.List), (r0v17 java.util.List) binds: [B:30:0x00ac, B:32:0x00b2, B:36:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    public final void Q0() {
        EditText editText = this.k1;
        qj0 qj0Var = null;
        if (editText == null) {
            xv1.q("field");
            throw null;
        }
        String string = c24.p0(editText.getText().toString()).toString();
        tz3 tz3Var = this.v1;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        int length = string.length();
        List list = j21.R;
        if (length != 0) {
            R0(null);
            View view = this.m1;
            if (view == null) {
                xv1.q("clearHistory");
                throw null;
            }
            view.setVisibility(8);
            me4 me4Var = me4.a;
            List listO = me4.o(string);
            if (listO == null && (listO = me4.n(string)) == null) {
                listO = ec4.h(string);
                if (listO.isEmpty()) {
                    listO = null;
                }
                if (listO != null) {
                    list = listO;
                }
            } else {
                list = listO;
            }
            S0(T0(string, list));
            if (string.length() == 0) {
                return;
            }
            this.v1 = l46.c(pi5.a(this), null, new q3((Object) list, (Object) this, string, qj0Var, 26), 3);
            return;
        }
        this.r1 = null;
        List<String> listC = h66.c(this);
        if (listC.isEmpty()) {
            S0(list);
            R0(null);
            View view2 = this.m1;
            if (view2 == null) {
                xv1.q("clearHistory");
                throw null;
            }
            view2.setVisibility(8);
            U().setVisibility(4);
            return;
        }
        R0(getString(R.string.tv_search_recent));
        View view3 = this.m1;
        if (view3 == null) {
            xv1.q("clearHistory");
            throw null;
        }
        int i = 0;
        view3.setVisibility(0);
        ArrayList arrayList = new ArrayList(kc0.B(listC, 10));
        for (String str : listC) {
            arrayList.add(new ur4(str, R.drawable.ic_history, new tr4(this, str, i), new tr4(this, str, 1), 4));
        }
        S0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    public final void R0(String str) {
        String str2;
        TextView textView = this.l1;
        if (textView == null) {
            xv1.q("note");
            throw null;
        }
        if (str == null) {
            str2 = "";
        } else {
            str2 = str.length() > 0 ? str : null;
            if (str2 == null) {
                str2 = "";
            }
        }
        textView.setText(str2);
        TextView textView2 = this.l1;
        if (textView2 != null) {
            textView2.setVisibility((str == null || str.length() == 0) ? 8 : 0);
        } else {
            xv1.q("note");
            throw null;
        }
    }

    public final void S0(List list) {
        xo2 xo2Var = this.n1;
        xo2Var.getClass();
        xo2Var.b = list;
        xo2Var.notifyDataSetChanged();
        this.o1 = !list.isEmpty();
        X().setVisibility(this.o1 ? 0 : 8);
        U().setVisibility(this.o1 ? 4 : 0);
        if (this.o1) {
            z0(false);
            View viewFindViewById = findViewById(R.id.tvGridEmpty);
            if (viewFindViewById == null) {
                return;
            }
            viewFindViewById.setVisibility(8);
        }
    }

    public final ArrayList T0(String str, List list) {
        List listC = h66.c(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            String str2 = (String) obj;
            if (c24.w(str2, str, true) && !str2.equalsIgnoreCase(str)) {
                arrayList.add(obj);
            }
        }
        List listP0 = ic0.p0(arrayList, 1);
        ArrayList arrayList2 = new ArrayList(kc0.B(listP0, 10));
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            arrayList2.add(new qw2((String) it.next(), Boolean.TRUE));
        }
        ArrayList arrayList3 = new ArrayList(kc0.B(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new qw2((String) it2.next(), Boolean.FALSE));
        }
        ArrayList arrayListI0 = ic0.i0(arrayList3, arrayList2);
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size = arrayListI0.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayListI0.get(i);
            i++;
            String lowerCase = ((String) ((qw2) obj2).R).toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList4.add(obj2);
            }
        }
        List<qw2> listP1 = ic0.p0(arrayList4, 10);
        ArrayList arrayList5 = new ArrayList(kc0.B(listP1, 10));
        for (qw2 qw2Var : listP1) {
            String str3 = (String) qw2Var.R;
            arrayList5.add(new ur4(str3, ((Boolean) qw2Var.S).booleanValue() ? R.drawable.ic_history : R.drawable.ic_search, null, new tr4(this, str3, 2), 12));
        }
        return arrayList5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01e7, code lost:
    
        if (defpackage.xv1.a(r0, java.lang.Boolean.TRUE) != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00cc, code lost:
    
        if (r3.requestFocus() != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x015f, code lost:
    
        if (N(0) == true) goto L136;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.lo4, defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r13) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.tv.TvSearchActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x013b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:41:0x0119  */
    /* JADX WARN: Code duplicated, block: B:47:0x0130  */
    /* JADX WARN: Code duplicated, block: B:50:0x0141  */
    /* JADX WARN: Code duplicated, block: B:57:0x0164  */
    /* JADX WARN: Code duplicated, block: B:61:0x0180  */
    /* JADX WARN: Code duplicated, block: B:65:0x018a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0193  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01c9 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00f0, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Iterable, java.lang.Object] */
    @Override // defpackage.lo4
    public final Object e0(int i, String str, qj0 qj0Var) {
        sr4 sr4Var;
        String str2;
        TvSearchActivity tvSearchActivity;
        String str3;
        yh3 yh3Var;
        String str4;
        cx cxVar;
        Object obj;
        vj1 vj1Var;
        zm zmVar;
        ?? r3;
        String str5;
        Integer numK;
        int iIntValue;
        List list;
        Iterable iterableC;
        HashSet hashSet;
        ArrayList arrayList;
        TmdbMovie tmdbMovie;
        ArrayList arrayList2;
        ArrayList arrayList3;
        if (qj0Var instanceof sr4) {
            sr4Var = (sr4) qj0Var;
            int i2 = sr4Var.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sr4Var.X = i2 - Integer.MIN_VALUE;
            } else {
                sr4Var = new sr4(this, (sj0) qj0Var);
            }
        } else {
            sr4Var = new sr4(this, (sj0) qj0Var);
        }
        Object obj2 = sr4Var.V;
        tk0 tk0Var = tk0.R;
        int i3 = sr4Var.X;
        int i4 = 18;
        int i5 = 3;
        qj0 qj0Var2 = null;
        if (i3 == 0) {
            o56.d(obj2);
            str2 = this.p1;
            if (str2.length() < 2) {
                return j21.R;
            }
            if (str2.equals(this.x1)) {
                tvSearchActivity = this;
                str3 = str;
                cxVar = tvSearchActivity.y1;
                if (cxVar != null) {
                    ?? r4 = tvSearchActivity.w1;
                    ArrayList arrayList4 = new ArrayList();
                    while (r4.hasNext()) {
                        numK = j24.k(((TmdbMovie) obj).getYear());
                        if (numK != null) {
                            iIntValue = numK.intValue();
                            int i6 = cxVar.a;
                            if (iIntValue > cxVar.b) {
                            }
                        }
                    }
                    obj = arrayList4;
                } else {
                    obj = tvSearchActivity.w1;
                }
                yr0 yr0Var = jw0.a;
                vj1Var = r72.a;
                zmVar = new zm(tvSearchActivity, obj, qj0Var2, i4);
                sr4Var.R = str3;
                sr4Var.S = obj;
                sr4Var.T = null;
                sr4Var.U = null;
                sr4Var.X = 3;
                if (l46.g(vj1Var, zmVar, sr4Var) != tk0Var) {
                    r3 = obj;
                    str5 = str3;
                    switch (str5.hashCode()) {
                        case -1068259517:
                            if (str5.equals("movies")) {
                                arrayList2 = new ArrayList();
                                for (Object obj3 : r3) {
                                    if (xv1.a(((TmdbMovie) obj3).getMediaType(), "movie")) {
                                        arrayList2.add(obj3);
                                    }
                                }
                                return arrayList2;
                            }
                            return r3;
                        case -905838985:
                            if (str5.equals("series")) {
                                arrayList3 = new ArrayList();
                                for (Object obj4 : r3) {
                                    if (xv1.a(((TmdbMovie) obj4).getMediaType(), "tv")) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                return arrayList3;
                            }
                            return r3;
                        case 108960:
                            if (str5.equals("new")) {
                                return ic0.o0(new nn4(2), r3);
                            }
                            return r3;
                        case 115029:
                            if (str5.equals("top")) {
                                return ic0.o0(new dx(new nn4(1), i4), r3);
                            }
                            return r3;
                        default:
                            return r3;
                    }
                }
            } else {
                yr0 yr0Var2 = jw0.a;
                vj1 vj1Var2 = r72.a;
                xq xqVar = new xq(this, qj0Var2, i5);
                sr4Var.R = this;
                sr4Var.S = str;
                sr4Var.T = str2;
                sr4Var.X = 1;
                if (l46.g(vj1Var2, xqVar, sr4Var) != tk0Var) {
                    tvSearchActivity = this;
                    str3 = str;
                }
            }
            return tk0Var;
        }
        if (i3 == 1) {
            String str6 = sr4Var.T;
            str3 = (String) sr4Var.S;
            TvSearchActivity tvSearchActivity2 = (TvSearchActivity) sr4Var.R;
            o56.d(obj2);
            str2 = str6;
            tvSearchActivity = tvSearchActivity2;
        } else {
            if (i3 == 2) {
                yh3Var = sr4Var.U;
                String str7 = sr4Var.T;
                String str8 = (String) sr4Var.S;
                tvSearchActivity = (TvSearchActivity) sr4Var.R;
                o56.d(obj2);
                str4 = str7;
                str3 = str8;
                list = (List) obj2;
                if (yh3Var.R != null) {
                    iterableC = (List) ic0.U(list);
                } else {
                    iterableC = kc0.C(list);
                }
                qw4.b(sr4Var.getContext());
                tvSearchActivity.x1 = str4;
                hashSet = new HashSet();
                arrayList = new ArrayList();
                for (Object obj5 : iterableC) {
                    tmdbMovie = (TmdbMovie) obj5;
                    if (hashSet.add(tmdbMovie.getId() + "_" + tmdbMovie.getMediaType())) {
                        arrayList.add(obj5);
                    }
                }
                tvSearchActivity.w1 = arrayList;
                tvSearchActivity.r1 = (String) yh3Var.R;
                cxVar = tvSearchActivity.y1;
                if (cxVar != null) {
                    ?? r5 = tvSearchActivity.w1;
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj6 : r5) {
                        numK = j24.k(((TmdbMovie) obj6).getYear());
                        if (numK != null) {
                            iIntValue = numK.intValue();
                            int i7 = cxVar.a;
                            if (iIntValue > cxVar.b && i7 <= iIntValue) {
                                arrayList5.add(obj6);
                            }
                        }
                    }
                    obj = arrayList5;
                } else {
                    obj = tvSearchActivity.w1;
                }
                yr0 yr0Var3 = jw0.a;
                vj1Var = r72.a;
                zmVar = new zm(tvSearchActivity, obj, qj0Var2, i4);
                sr4Var.R = str3;
                sr4Var.S = obj;
                sr4Var.T = null;
                sr4Var.U = null;
                sr4Var.X = 3;
                if (l46.g(vj1Var, zmVar, sr4Var) != tk0Var) {
                    r3 = obj;
                    str5 = str3;
                }
                return tk0Var;
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = (List) sr4Var.S;
            str5 = (String) sr4Var.R;
            o56.d(obj2);
            r3 = list2;
        }
        switch (str5.hashCode()) {
            case -1068259517:
                if (str5.equals("movies")) {
                    arrayList2 = new ArrayList();
                    while (r2.hasNext()) {
                        if (xv1.a(((TmdbMovie) obj3).getMediaType(), "movie")) {
                            arrayList2.add(obj3);
                        }
                    }
                    return arrayList2;
                }
                return r3;
            case -905838985:
                if (str5.equals("series")) {
                    arrayList3 = new ArrayList();
                    while (r2.hasNext()) {
                        if (xv1.a(((TmdbMovie) obj4).getMediaType(), "tv")) {
                            arrayList3.add(obj4);
                        }
                    }
                    return arrayList3;
                }
                return r3;
            case 108960:
                if (str5.equals("new")) {
                    return ic0.o0(new nn4(2), r3);
                }
                return r3;
            case 115029:
                if (str5.equals("top")) {
                    return ic0.o0(new dx(new nn4(1), i4), r3);
                }
                return r3;
            default:
                return r3;
        }
        yh3Var = new yh3();
        le4 le4Var = new le4(str2, yh3Var, qj0Var2, 12);
        sr4Var.R = tvSearchActivity;
        sr4Var.S = str3;
        sr4Var.T = str2;
        sr4Var.U = yh3Var;
        sr4Var.X = 2;
        Object objB = e86.b(le4Var, sr4Var);
        if (objB != tk0Var) {
            str4 = str2;
            obj2 = objB;
            list = (List) obj2;
            if (yh3Var.R != null) {
                iterableC = (List) ic0.U(list);
            } else {
                iterableC = kc0.C(list);
            }
            qw4.b(sr4Var.getContext());
            tvSearchActivity.x1 = str4;
            hashSet = new HashSet();
            arrayList = new ArrayList();
            while (r1.hasNext()) {
                tmdbMovie = (TmdbMovie) obj5;
                if (hashSet.add(tmdbMovie.getId() + "_" + tmdbMovie.getMediaType())) {
                    arrayList.add(obj5);
                }
            }
            tvSearchActivity.w1 = arrayList;
            tvSearchActivity.r1 = (String) yh3Var.R;
            cxVar = tvSearchActivity.y1;
            if (cxVar != null) {
                ?? r6 = tvSearchActivity.w1;
                ArrayList arrayList6 = new ArrayList();
                while (r4.hasNext()) {
                    numK = j24.k(((TmdbMovie) obj6).getYear());
                    if (numK != null) {
                        iIntValue = numK.intValue();
                        int i8 = cxVar.a;
                        if (iIntValue > cxVar.b) {
                        }
                    }
                }
                obj = arrayList6;
            } else {
                obj = tvSearchActivity.w1;
            }
            yr0 yr0Var4 = jw0.a;
            vj1Var = r72.a;
            zmVar = new zm(tvSearchActivity, obj, qj0Var2, i4);
            sr4Var.R = str3;
            sr4Var.S = obj;
            sr4Var.T = null;
            sr4Var.U = null;
            sr4Var.X = 3;
            if (l46.g(vj1Var, zmVar, sr4Var) != tk0Var) {
                r3 = obj;
                str5 = str3;
                switch (str5.hashCode()) {
                    case -1068259517:
                        if (str5.equals("movies")) {
                            arrayList2 = new ArrayList();
                            while (r2.hasNext()) {
                                if (xv1.a(((TmdbMovie) obj3).getMediaType(), "movie")) {
                                    arrayList2.add(obj3);
                                }
                            }
                            return arrayList2;
                        }
                        return r3;
                    case -905838985:
                        if (str5.equals("series")) {
                            arrayList3 = new ArrayList();
                            while (r2.hasNext()) {
                                if (xv1.a(((TmdbMovie) obj4).getMediaType(), "tv")) {
                                    arrayList3.add(obj4);
                                }
                            }
                            return arrayList3;
                        }
                        return r3;
                    case 108960:
                        if (str5.equals("new")) {
                            return ic0.o0(new nn4(2), r3);
                        }
                        return r3;
                    case 115029:
                        if (str5.equals("top")) {
                            return ic0.o0(new dx(new nn4(1), i4), r3);
                        }
                        return r3;
                    default:
                        return r3;
                }
            }
        }
        return tk0Var;
    }

    @Override // defpackage.lo4
    public final String j0() {
        return "search";
    }

    @Override // defpackage.lo4
    public final void n0() {
        final int i = 0;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.tv_search_field, (ViewGroup) V(), false);
        V().addView(viewInflate);
        V().setVisibility(0);
        View viewFindViewById = viewInflate.findViewById(R.id.tvSearchField);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.k1 = (EditText) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.tvSearchNote);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.l1 = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.tvSearchClear);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.m1 = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.tvSearchClearQuery);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.q1 = viewFindViewById4;
        boolean z = xn4.a;
        View view = this.m1;
        if (view == null) {
            xv1.q("clearHistory");
            throw null;
        }
        xn4.b(view, 28.0f, false, 8);
        View view2 = this.q1;
        if (view2 == null) {
            xv1.q("clearQuery");
            throw null;
        }
        xn4.b(view2, 28.0f, false, 8);
        View view3 = this.q1;
        if (view3 == null) {
            xv1.q("clearQuery");
            throw null;
        }
        view3.setOnClickListener(new View.OnClickListener(this) { // from class: rr4
            public final /* synthetic */ TvSearchActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                int i2 = i;
                TvSearchActivity tvSearchActivity = this.S;
                switch (i2) {
                    case 0:
                        int i3 = TvSearchActivity.z1;
                        tz3 tz3Var = tvSearchActivity.v1;
                        if (tz3Var != null) {
                            tz3Var.d(null);
                        }
                        tvSearchActivity.s1.removeCallbacksAndMessages(null);
                        tvSearchActivity.p1 = "";
                        tz3 tz3Var2 = tvSearchActivity.Y0;
                        if (tz3Var2 != null && tz3Var2.a()) {
                            tz3 tz3Var3 = tvSearchActivity.Y0;
                            if (tz3Var3 != null) {
                                tz3Var3.d(null);
                            }
                            tvSearchActivity.B0();
                        }
                        tvSearchActivity.t1 = true;
                        EditText editText = tvSearchActivity.k1;
                        if (editText == null) {
                            xv1.q("field");
                            throw null;
                        }
                        editText.setText("");
                        tvSearchActivity.t1 = false;
                        tvSearchActivity.y1 = null;
                        tvSearchActivity.P0();
                        tvSearchActivity.z0(false);
                        tvSearchActivity.Q0();
                        tvSearchActivity.O0();
                        EditText editText2 = tvSearchActivity.k1;
                        if (editText2 != null) {
                            editText2.requestFocus();
                            return;
                        } else {
                            xv1.q("field");
                            throw null;
                        }
                    default:
                        int i4 = TvSearchActivity.z1;
                        xv1.f(tvSearchActivity, "this$0");
                        tvSearchActivity.getSharedPreferences("clipbox_search_history", 0).edit().remove("queries").apply();
                        tvSearchActivity.Q0();
                        EditText editText3 = tvSearchActivity.k1;
                        if (editText3 != null) {
                            editText3.requestFocus();
                            return;
                        } else {
                            xv1.q("field");
                            throw null;
                        }
                }
            }
        });
        final int i2 = 1;
        boolean z2 = getResources().getConfiguration().getLayoutDirection() == 1;
        if (z2) {
            View view4 = this.q1;
            if (view4 == null) {
                xv1.q("clearQuery");
                throw null;
            }
            view4.setNextFocusLeftId(R.id.tvSearchClear);
            View view5 = this.m1;
            if (view5 == null) {
                xv1.q("clearHistory");
                throw null;
            }
            view5.setNextFocusRightId(R.id.tvSearchField);
            View view6 = this.q1;
            if (view6 == null) {
                xv1.q("clearQuery");
                throw null;
            }
            view6.setNextFocusRightId(R.id.tvSearchField);
        } else {
            View view7 = this.q1;
            if (view7 == null) {
                xv1.q("clearQuery");
                throw null;
            }
            view7.setNextFocusRightId(R.id.tvSearchClear);
            View view8 = this.m1;
            if (view8 == null) {
                xv1.q("clearHistory");
                throw null;
            }
            view8.setNextFocusLeftId(R.id.tvSearchField);
            View view9 = this.q1;
            if (view9 == null) {
                xv1.q("clearQuery");
                throw null;
            }
            view9.setNextFocusLeftId(R.id.tvSearchField);
        }
        View view10 = this.m1;
        if (view10 == null) {
            xv1.q("clearHistory");
            throw null;
        }
        view10.setOnClickListener(new View.OnClickListener(this) { // from class: rr4
            public final /* synthetic */ TvSearchActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view11) {
                int i3 = i2;
                TvSearchActivity tvSearchActivity = this.S;
                switch (i3) {
                    case 0:
                        int i4 = TvSearchActivity.z1;
                        tz3 tz3Var = tvSearchActivity.v1;
                        if (tz3Var != null) {
                            tz3Var.d(null);
                        }
                        tvSearchActivity.s1.removeCallbacksAndMessages(null);
                        tvSearchActivity.p1 = "";
                        tz3 tz3Var2 = tvSearchActivity.Y0;
                        if (tz3Var2 != null && tz3Var2.a()) {
                            tz3 tz3Var3 = tvSearchActivity.Y0;
                            if (tz3Var3 != null) {
                                tz3Var3.d(null);
                            }
                            tvSearchActivity.B0();
                        }
                        tvSearchActivity.t1 = true;
                        EditText editText = tvSearchActivity.k1;
                        if (editText == null) {
                            xv1.q("field");
                            throw null;
                        }
                        editText.setText("");
                        tvSearchActivity.t1 = false;
                        tvSearchActivity.y1 = null;
                        tvSearchActivity.P0();
                        tvSearchActivity.z0(false);
                        tvSearchActivity.Q0();
                        tvSearchActivity.O0();
                        EditText editText2 = tvSearchActivity.k1;
                        if (editText2 != null) {
                            editText2.requestFocus();
                            return;
                        } else {
                            xv1.q("field");
                            throw null;
                        }
                    default:
                        int i5 = TvSearchActivity.z1;
                        xv1.f(tvSearchActivity, "this$0");
                        tvSearchActivity.getSharedPreferences("clipbox_search_history", 0).edit().remove("queries").apply();
                        tvSearchActivity.Q0();
                        EditText editText3 = tvSearchActivity.k1;
                        if (editText3 != null) {
                            editText3.requestFocus();
                            return;
                        } else {
                            xv1.q("field");
                            throw null;
                        }
                }
            }
        });
        EditText editText = this.k1;
        if (editText == null) {
            xv1.q("field");
            throw null;
        }
        editText.setNextFocusDownId(R.id.tvGridOverlay);
        View view11 = this.m1;
        if (view11 == null) {
            xv1.q("clearHistory");
            throw null;
        }
        view11.setNextFocusDownId(R.id.tvGridOverlay);
        if (z2) {
            View view12 = this.m1;
            if (view12 == null) {
                xv1.q("clearHistory");
                throw null;
            }
            view12.setNextFocusLeftId(R.id.tvSearchClear);
        } else {
            View view13 = this.m1;
            if (view13 == null) {
                xv1.q("clearHistory");
                throw null;
            }
            view13.setNextFocusRightId(R.id.tvSearchClear);
        }
        X().setAdapter(this.n1);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.tv_safe_horizontal);
        int i3 = 9;
        int i4 = (int) (9 * getResources().getDisplayMetrics().density);
        X().setPadding(dimensionPixelSize, i4, dimensionPixelSize, i4 * 3);
        X().setVerticalFadingEdgeEnabled(true);
        X().setFadingEdgeLength(i4 * 2);
        X().setWindowAlignment(3);
        X().setWindowAlignmentOffsetPercent(65.0f);
        X().setWindowAlignmentOffset(i4);
        z0(false);
        EditText editText2 = this.k1;
        if (editText2 == null) {
            xv1.q("field");
            throw null;
        }
        xn4.f(editText2, 28.0f);
        EditText editText3 = this.k1;
        if (editText3 == null) {
            xv1.q("field");
            throw null;
        }
        editText3.addTextChangedListener(new y60(this, 5));
        EditText editText4 = this.k1;
        if (editText4 == null) {
            xv1.q("field");
            throw null;
        }
        editText4.setOnEditorActionListener(new y2(this, i3));
        EditText editText5 = this.k1;
        if (editText5 == null) {
            xv1.q("field");
            throw null;
        }
        editText5.post(new qr4(this, i2));
        Q0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r14v16, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Iterable, java.lang.Object] */
    @Override // defpackage.lo4
    public final void o0(String str) {
        ?? arrayList;
        xv1.f(str, TranslateLanguage.INDONESIAN);
        if (str.equals(TMDb3.Params.Key.YEAR)) {
            String str2 = this.U0;
            if (xv1.a(str2, "movies")) {
                ?? r14 = this.w1;
                arrayList = new ArrayList();
                for (Object obj : r14) {
                    if (xv1.a(((TmdbMovie) obj).getMediaType(), "movie")) {
                        arrayList.add(obj);
                    }
                }
            } else if (xv1.a(str2, "series")) {
                ?? r15 = this.w1;
                arrayList = new ArrayList();
                for (Object obj2 : r15) {
                    if (xv1.a(((TmdbMovie) obj2).getMediaType(), "tv")) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = this.w1;
            }
            ArrayList arrayListF = ex.f(this);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayListF.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayListF.get(i2);
                i2++;
                cx cxVar = (cx) ((qw2) obj3).S;
                if (cxVar != null) {
                    if (arrayList == 0 || !arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Integer numK = j24.k(((TmdbMovie) it.next()).getYear());
                            if (numK != null) {
                                int iIntValue = numK.intValue();
                                int i3 = cxVar.a;
                                if (iIntValue > cxVar.b || i3 > iIntValue) {
                                }
                            }
                        }
                    }
                }
                arrayList2.add(obj3);
            }
            if (arrayList2.size() >= 2 || this.y1 != null) {
                int size2 = arrayList2.size();
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    if (i5 >= size2) {
                        i4 = -1;
                        break;
                    }
                    Object obj4 = arrayList2.get(i5);
                    i5++;
                    if (xv1.a(((qw2) obj4).S, this.y1)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                int i6 = i4 < 0 ? 0 : i4;
                String string = getString(R.string.browse_year);
                xv1.e(string, "getString(...)");
                ArrayList arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj5 = arrayList2.get(i);
                    i++;
                    arrayList3.add((String) ((qw2) obj5).R);
                }
                v01.A(this, string, arrayList3, i6, null, null, null, new ky2(i6, this, arrayList2, 3), 240);
            }
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        this.s1.removeCallbacksAndMessages(null);
        tz3 tz3Var = this.v1;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        super.onDestroy();
    }

    @Override // defpackage.lo4, defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.k1 == null) {
            return;
        }
        if (c24.J(this.p1)) {
            Q0();
            return;
        }
        EditText editText = this.k1;
        if (editText == null) {
            xv1.q("field");
            throw null;
        }
        if (!xv1.a(editText.getText().toString(), this.p1)) {
            this.t1 = true;
            EditText editText2 = this.k1;
            if (editText2 == null) {
                xv1.q("field");
                throw null;
            }
            editText2.setText(this.p1);
            EditText editText3 = this.k1;
            if (editText3 == null) {
                xv1.q("field");
                throw null;
            }
            editText3.setSelection(this.p1.length());
            this.t1 = false;
        }
        O0();
    }

    @Override // defpackage.lo4
    public final String q0() {
        String string = getString(R.string.tab_search);
        xv1.e(string, "getString(...)");
        return string;
    }

    @Override // defpackage.lo4
    public final boolean r0() {
        return false;
    }

    @Override // defpackage.lo4
    public final boolean z(View view) {
        xv1.f(view, "v");
        EditText editText = this.k1;
        if (editText == null) {
            return false;
        }
        if (view == editText) {
            return lo4.E(view);
        }
        boolean z = xn4.a;
        return xn4.o(view, X()) && view.getId() == R.id.tvCell;
    }
}

package defpackage;

import android.view.View;
import android.widget.TextView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.SearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pq3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ SearchActivity U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pq3(SearchActivity searchActivity, String str, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = searchActivity;
        this.V = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                pq3 pq3Var = new pq3(this.U, this.V, qj0Var, 0);
                pq3Var.T = obj;
                return pq3Var;
            default:
                pq3 pq3Var2 = new pq3(this.U, this.V, qj0Var, 1);
                pq3Var2.T = obj;
                return pq3Var2;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((pq3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0149 A[LOOP:0: B:86:0x0145->B:88:0x0149, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x017e  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b1  */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x0149, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x017e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        yh3 yh3Var;
        HashSet hashSet;
        int size;
        int i;
        ArrayList arrayList;
        TmdbMovie tmdbMovie;
        int i2 = this.R;
        Object obj2 = "call to 'resume' before 'invoke' with coroutine";
        SearchActivity searchActivity = this.U;
        qj0 qj0Var = null;
        String str = this.V;
        switch (i2) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    sk0 sk0Var = (sk0) this.T;
                    mv1 mv1Var = new mv1(2, searchActivity.R0, 1);
                    ArrayList arrayList2 = new ArrayList(kc0.B(mv1Var, 10));
                    Iterator it = mv1Var.iterator();
                    while (true) {
                        lv1 lv1Var = (lv1) it;
                        if (lv1Var.T) {
                            arrayList2.add(l46.a(sk0Var, null, new wb(str, lv1Var.nextInt(), (qj0) null, 4), 3));
                        } else {
                            this.S = 1;
                            obj = x26.c(arrayList2, this);
                            if (obj == tk0Var) {
                                return tk0Var;
                            }
                        }
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                return kc0.C((Iterable) obj);
            default:
                ArrayList arrayList3 = searchActivity.r0;
                tk0 tk0Var2 = tk0.R;
                int i4 = this.S;
                int i5 = 0;
                pu4 pu4Var = pu4.a;
                try {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            Object obj3 = (yh3) this.T;
                            o56.d(obj);
                            obj2 = obj3;
                        } else {
                            if (i4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            o56.d(obj);
                        }
                        List list = (List) obj;
                        hashSet = new HashSet();
                        size = arrayList3.size();
                        i = 0;
                        while (i < size) {
                            Object obj4 = arrayList3.get(i);
                            i++;
                            TmdbMovie tmdbMovie2 = (TmdbMovie) obj4;
                            hashSet.add(tmdbMovie2.getId() + "_" + tmdbMovie2.getMediaType());
                        }
                        arrayList = new ArrayList();
                        for (Object obj5 : list) {
                            tmdbMovie = (TmdbMovie) obj5;
                            if (hashSet.add(tmdbMovie.getId() + "_" + tmdbMovie.getMediaType())) {
                                arrayList.add(obj5);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            arrayList3.addAll(arrayList);
                            searchActivity.x(false);
                        }
                        return pu4Var;
                    }
                    o56.d(obj);
                    yh3 yh3Var2 = new yh3();
                    me4 me4Var = me4.a;
                    qq3 qq3Var = new qq3(yh3Var2, 0);
                    this.T = yh3Var2;
                    this.S = 1;
                    obj = me4.t0(str, 0, qq3Var, this, 6);
                    obj2 = yh3Var2;
                    if (obj == tk0Var2) {
                        return tk0Var2;
                    }
                    objA = (List) obj;
                    yh3Var = obj2;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                    yh3Var = obj2;
                }
                if (objA instanceof dm3) {
                    objA = j21.R;
                }
                List list2 = (List) objA;
                View view = searchActivity.H0;
                if (view == null) {
                    xv1.q("blockingOverlay");
                    throw null;
                }
                view.setVisibility(8);
                arrayList3.clear();
                arrayList3.addAll(list2);
                if (!searchActivity.L0) {
                    searchActivity.s0 = iq3.R;
                    ChipGroup chipGroup = searchActivity.M0;
                    if (chipGroup != null) {
                        View childAt = chipGroup.getChildAt(0);
                        Chip chip = childAt instanceof Chip ? (Chip) childAt : null;
                        if (chip != null) {
                            chip.setChecked(true);
                        }
                    }
                }
                searchActivity.L0 = false;
                searchActivity.N0 = null;
                searchActivity.z();
                searchActivity.x(true);
                TextView textView = searchActivity.C0;
                if (textView == null) {
                    xv1.q("emptyText");
                    throw null;
                }
                textView.setVisibility(list2.isEmpty() ? 0 : 8);
                TextView textView2 = searchActivity.C0;
                if (textView2 == null) {
                    xv1.q("emptyText");
                    throw null;
                }
                textView2.setText(searchActivity.getString(R.string.search_no_results_fmt, str));
                String str2 = (String) yh3Var.R;
                if (str2 == null || list2.isEmpty()) {
                    str2 = null;
                } else {
                    Iterator it2 = list2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            str2 = null;
                        }
                    } while (!k24.n(((TmdbMovie) it2.next()).getTitle(), str2));
                }
                if (str2 == null || list2.isEmpty()) {
                    TextView textView3 = searchActivity.D0;
                    if (textView3 == null) {
                        xv1.q("correctedNote");
                        throw null;
                    }
                    textView3.setVisibility(8);
                } else {
                    TextView textView4 = searchActivity.D0;
                    if (textView4 == null) {
                        xv1.q("correctedNote");
                        throw null;
                    }
                    textView4.setText(searchActivity.getString(R.string.search_corrected_fmt, str2));
                    TextView textView5 = searchActivity.D0;
                    if (textView5 == null) {
                        xv1.q("correctedNote");
                        throw null;
                    }
                    textView5.setVisibility(0);
                }
                if (!list2.isEmpty()) {
                    String str3 = (String) yh3Var.R;
                    if (str3 != null) {
                        str = str3;
                    }
                    pq3 pq3Var = new pq3(searchActivity, str, qj0Var, i5);
                    this.T = null;
                    this.S = 2;
                    obj = e86.b(pq3Var, this);
                    if (obj == tk0Var2) {
                        return tk0Var2;
                    }
                    List list3 = (List) obj;
                    hashSet = new HashSet();
                    size = arrayList3.size();
                    i = 0;
                    while (i < size) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        TmdbMovie tmdbMovie3 = (TmdbMovie) obj6;
                        hashSet.add(tmdbMovie3.getId() + "_" + tmdbMovie3.getMediaType());
                    }
                    arrayList = new ArrayList();
                    while (r14.hasNext()) {
                        tmdbMovie = (TmdbMovie) obj5;
                        if (hashSet.add(tmdbMovie.getId() + "_" + tmdbMovie.getMediaType())) {
                            arrayList.add(obj5);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        arrayList3.addAll(arrayList);
                        searchActivity.x(false);
                    }
                }
                return pu4Var;
        }
    }
}

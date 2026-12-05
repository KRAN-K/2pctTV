package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import defpackage.b11;
import defpackage.c90;
import defpackage.d26;
import defpackage.dh3;
import defpackage.gh3;
import defpackage.gr0;
import defpackage.hh3;
import defpackage.ih3;
import defpackage.kj4;
import defpackage.mh3;
import defpackage.n2;
import defpackage.o2;
import defpackage.oa0;
import defpackage.qh3;
import defpackage.rh3;
import defpackage.ru0;
import defpackage.sc0;
import defpackage.t00;
import defpackage.ur;
import defpackage.zz4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    public int f;
    public hh3 g;
    public final /* synthetic */ RecyclerView h;

    public f(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.e = 2;
        this.f = 2;
    }

    public final void a(g gVar, boolean z) {
        RecyclerView.l(gVar);
        View view = gVar.itemView;
        RecyclerView recyclerView = this.h;
        rh3 rh3Var = recyclerView.g1;
        if (rh3Var != null) {
            qh3 qh3Var = rh3Var.e;
            zz4.m(view, qh3Var != null ? (o2) qh3Var.e.remove(view) : null);
        }
        if (z) {
            ih3 ih3Var = recyclerView.i0;
            ArrayList arrayList = recyclerView.j0;
            if (ih3Var != null) {
                ((ur) ih3Var).a(gVar);
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ur) ((ih3) arrayList.get(i))).a(gVar);
            }
            c cVar = recyclerView.g0;
            if (cVar != null) {
                cVar.onViewRecycled(gVar);
            }
            if (recyclerView.Z0 != null) {
                recyclerView.a0.u(gVar);
            }
            if (RecyclerView.u1) {
                Objects.toString(gVar);
            }
        }
        gVar.mBindingAdapter = null;
        gVar.mOwnerRecyclerView = null;
        c().b(gVar);
    }

    public final int b(int i) {
        RecyclerView recyclerView = this.h;
        if (i >= 0 && i < recyclerView.Z0.b()) {
            return !recyclerView.Z0.g ? i : recyclerView.V.g(i, 0);
        }
        StringBuilder sbL = sc0.l(i, "invalid position ", ". State item count is ");
        sbL.append(recyclerView.Z0.b());
        sbL.append(recyclerView.C());
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public final hh3 c() {
        if (this.g == null) {
            this.g = new hh3();
            e();
        }
        return this.g;
    }

    public final View d(int i) {
        return l(i, Long.MAX_VALUE).itemView;
    }

    public final void e() {
        RecyclerView recyclerView;
        c cVar;
        hh3 hh3Var = this.g;
        if (hh3Var == null || (cVar = (recyclerView = this.h).g0) == null || !recyclerView.n0) {
            return;
        }
        hh3Var.c.add(cVar);
    }

    public final void f(c cVar, boolean z) {
        hh3 hh3Var = this.g;
        if (hh3Var != null) {
            SparseArray sparseArray = hh3Var.a;
            Set set = hh3Var.c;
            set.remove(cVar);
            if (set.size() != 0 || z) {
                return;
            }
            for (int i = 0; i < sparseArray.size(); i++) {
                ArrayList arrayList = ((gh3) sparseArray.get(sparseArray.keyAt(i))).a;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    d26.a(((g) arrayList.get(i2)).itemView);
                }
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h(size);
        }
        arrayList.clear();
        if (RecyclerView.z1) {
            oa0 oa0Var = this.h.Y0;
            int[] iArr = oa0Var.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            oa0Var.d = 0;
        }
    }

    public final void h(int i) {
        boolean z = RecyclerView.t1;
        ArrayList arrayList = this.c;
        g gVar = (g) arrayList.get(i);
        if (RecyclerView.u1) {
            Objects.toString(gVar);
        }
        a(gVar, true);
        arrayList.remove(i);
    }

    public final void i(View view) {
        g gVarN = RecyclerView.N(view);
        boolean zIsTmpDetached = gVarN.isTmpDetached();
        RecyclerView recyclerView = this.h;
        if (zIsTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (gVarN.isScrap()) {
            gVarN.unScrap();
        } else if (gVarN.wasReturnedFromScrap()) {
            gVarN.clearReturnedFromScrapFlag();
        }
        j(gVarN);
        if (recyclerView.H0 == null || gVarN.isRecyclable()) {
            return;
        }
        recyclerView.H0.d(gVarN);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1 A[LOOP:2: B:57:0x00b6->B:61:0x00c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x00c4 A[EDGE_INSN: B:87:0x00c4->B:62:0x00c4 BREAK  A[LOOP:1: B:53:0x00a3->B:60:0x00be], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00c4 A[EDGE_INSN: B:88:0x00c4->B:62:0x00c4 BREAK  A[LOOP:1: B:53:0x00a3->B:60:0x00be, LOOP_LABEL: LOOP:1: B:53:0x00a3->B:60:0x00be], SYNTHETIC] */
    public final void j(g gVar) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        RecyclerView recyclerView = this.h;
        oa0 oa0Var = recyclerView.Y0;
        boolean z2 = false;
        boolean z3 = true;
        if (gVar.isScrap() || gVar.itemView.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(gVar.isScrap());
            sb.append(" isAttached:");
            sb.append(gVar.itemView.getParent() != null);
            sb.append(recyclerView.C());
            throw new IllegalArgumentException(sb.toString());
        }
        if (gVar.isTmpDetached()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(gVar);
            throw new IllegalArgumentException(t00.n(recyclerView, sb2));
        }
        if (gVar.shouldIgnore()) {
            throw new IllegalArgumentException(t00.n(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
        boolean zDoesTransientStatePreventRecycling = gVar.doesTransientStatePreventRecycling();
        c cVar = recyclerView.g0;
        boolean z4 = cVar != null && zDoesTransientStatePreventRecycling && cVar.onFailedToRecycleView(gVar);
        boolean z5 = RecyclerView.t1;
        ArrayList arrayList = this.c;
        if (z5 && arrayList.contains(gVar)) {
            StringBuilder sb3 = new StringBuilder("cached view received recycle internal? ");
            sb3.append(gVar);
            throw new IllegalArgumentException(t00.n(recyclerView, sb3));
        }
        if (z4 || gVar.isRecyclable()) {
            if (this.f <= 0 || gVar.hasAnyOfTheFlags(526)) {
                z = false;
            } else {
                int size = arrayList.size();
                if (size >= this.f && size > 0) {
                    h(0);
                    size--;
                }
                if (RecyclerView.z1 && size > 0) {
                    int i5 = gVar.mPosition;
                    if (oa0Var.c != null) {
                        int i6 = oa0Var.d * 2;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= i6) {
                                i = size - 1;
                                loop1: while (i >= 0) {
                                    i2 = ((g) arrayList.get(i)).mPosition;
                                    if (oa0Var.c != null) {
                                        break;
                                    }
                                    i3 = oa0Var.d * 2;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < i3) {
                                            break loop1;
                                        } else if (oa0Var.c[i4] == i2) {
                                            break;
                                        } else {
                                            i4 += 2;
                                        }
                                    }
                                    i--;
                                }
                                size = i + 1;
                            } else if (oa0Var.c[i7] != i5) {
                                i7 += 2;
                            }
                        }
                    } else {
                        i = size - 1;
                        loop1: while (i >= 0) {
                            i2 = ((g) arrayList.get(i)).mPosition;
                            if (oa0Var.c != null) {
                                break;
                                break;
                            }
                            i3 = oa0Var.d * 2;
                            i4 = 0;
                            while (true) {
                                if (i4 < i3) {
                                    break loop1;
                                    break loop1;
                                } else if (oa0Var.c[i4] == i2) {
                                    break;
                                } else {
                                    i4 += 2;
                                }
                            }
                            i--;
                        }
                        size = i + 1;
                    }
                }
                arrayList.add(size, gVar);
                z = true;
            }
            if (z) {
                z3 = false;
            } else {
                a(gVar, true);
            }
            z2 = z;
        } else {
            if (RecyclerView.u1) {
                recyclerView.C();
            }
            z3 = false;
        }
        recyclerView.a0.u(gVar);
        if (z2 || z3 || !zDoesTransientStatePreventRecycling) {
            return;
        }
        d26.a(gVar.itemView);
        gVar.mBindingAdapter = null;
        gVar.mOwnerRecyclerView = null;
    }

    public final void k(View view) {
        d dVar;
        g gVarN = RecyclerView.N(view);
        boolean zHasAnyOfTheFlags = gVarN.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.h;
        if (!zHasAnyOfTheFlags && gVarN.isUpdated() && (dVar = recyclerView.H0) != null) {
            gr0 gr0Var = (gr0) dVar;
            if (gVarN.getUnmodifiedPayloads().isEmpty() && gr0Var.g && !gVarN.isInvalid()) {
                if (this.b == null) {
                    this.b = new ArrayList();
                }
                gVarN.setScrapContainer(this, true);
                this.b.add(gVarN);
                return;
            }
        }
        if (gVarN.isInvalid() && !gVarN.isRemoved() && !recyclerView.g0.hasStableIds()) {
            throw new IllegalArgumentException(t00.n(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        gVarN.setScrapContainer(this, false);
        this.a.add(gVarN);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:121:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:123:0x0207  */
    /* JADX WARN: Code duplicated, block: B:124:0x0210  */
    /* JADX WARN: Code duplicated, block: B:126:0x0216  */
    /* JADX WARN: Code duplicated, block: B:128:0x021e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0235  */
    /* JADX WARN: Code duplicated, block: B:134:0x0240  */
    /* JADX WARN: Code duplicated, block: B:136:0x0248  */
    /* JADX WARN: Code duplicated, block: B:138:0x0252  */
    /* JADX WARN: Code duplicated, block: B:140:0x0260  */
    /* JADX WARN: Code duplicated, block: B:142:0x026e  */
    /* JADX WARN: Code duplicated, block: B:155:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:170:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:173:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:175:0x0309  */
    /* JADX WARN: Code duplicated, block: B:177:0x0311  */
    /* JADX WARN: Code duplicated, block: B:179:0x0319  */
    /* JADX WARN: Code duplicated, block: B:182:0x032c A[LOOP:3: B:178:0x0317->B:182:0x032c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:183:0x032f A[EDGE_INSN: B:183:0x032f->B:184:0x0330 BREAK  A[LOOP:3: B:178:0x0317->B:182:0x032c]] */
    /* JADX WARN: Code duplicated, block: B:185:0x0332  */
    /* JADX WARN: Code duplicated, block: B:188:0x033a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0342  */
    /* JADX WARN: Code duplicated, block: B:196:0x0356  */
    /* JADX WARN: Code duplicated, block: B:198:0x035a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:207:0x0386  */
    /* JADX WARN: Code duplicated, block: B:211:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:219:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:225:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:227:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:233:0x0407  */
    /* JADX WARN: Code duplicated, block: B:235:0x040b  */
    /* JADX WARN: Code duplicated, block: B:242:0x043c  */
    /* JADX WARN: Code duplicated, block: B:244:0x0448  */
    /* JADX WARN: Code duplicated, block: B:248:0x0453  */
    /* JADX WARN: Code duplicated, block: B:249:0x0465  */
    /* JADX WARN: Code duplicated, block: B:252:0x046d  */
    /* JADX WARN: Code duplicated, block: B:256:0x0488  */
    /* JADX WARN: Code duplicated, block: B:259:0x0495  */
    /* JADX WARN: Code duplicated, block: B:262:0x049e  */
    /* JADX WARN: Code duplicated, block: B:264:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:266:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:267:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:271:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:273:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:276:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:278:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:279:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:281:0x04d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:284:0x04de  */
    /* JADX WARN: Code duplicated, block: B:287:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:291:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:292:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:294:0x0501  */
    /* JADX WARN: Code duplicated, block: B:295:0x050d  */
    /* JADX WARN: Code duplicated, block: B:298:0x0514 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:300:0x0517  */
    /* JADX WARN: Code duplicated, block: B:311:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x02bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x032f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x0325 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0080 A[EDGE_INSN: B:35:0x0080->B:36:0x0081 BREAK  A[LOOP:0: B:14:0x0024->B:20:0x003e]] */
    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:70:0x010d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0113  */
    /* JADX WARN: Code duplicated, block: B:74:0x0122 A[EDGE_INSN: B:74:0x0122->B:95:0x019c BREAK  A[LOOP:1: B:43:0x0092->B:55:0x00be]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0131  */
    /* JADX WARN: Code duplicated, block: B:77:0x0145  */
    /* JADX WARN: Code duplicated, block: B:79:0x0159  */
    /* JADX WARN: Code duplicated, block: B:81:0x016d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0174  */
    /* JADX WARN: Code duplicated, block: B:96:0x019e  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a4  */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x0145, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x0159, please report this as an issue */
    public final g l(int i, long j) {
        g gVar;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z2;
        long j2;
        long j3;
        int itemViewType;
        boolean z3;
        long nanoTime;
        long j4;
        AccessibilityManager accessibilityManager;
        boolean z4;
        boolean z5;
        Object[] objArr;
        View view;
        rh3 rh3Var;
        qh3 qh3Var;
        View.AccessibilityDelegate accessibilityDelegateD;
        long j5;
        ViewGroup.LayoutParams layoutParams;
        dh3 dh3Var;
        int iG;
        int itemViewType2;
        g gVarCreateViewHolder;
        long nanoTime2;
        long j6;
        RecyclerView recyclerViewH;
        long j7;
        boolean z6;
        gh3 gh3Var;
        g gVar2;
        ArrayList arrayList3;
        int size;
        long itemId;
        int size2;
        int size3;
        g gVar3;
        g gVar4;
        int size4;
        int i2;
        ArrayList arrayList4;
        int size5;
        int i3;
        View view2;
        int size6;
        int i4;
        g gVar5;
        g gVarN;
        kj4 kj4Var;
        c90 c90Var;
        int iIndexOfChild;
        int iD;
        g gVarN2;
        int i5;
        boolean z7;
        g gVar6;
        int size7;
        int iG2;
        RecyclerView recyclerView = this.h;
        mh3 mh3Var = recyclerView.Z0;
        if (i < 0 || i >= mh3Var.b()) {
            StringBuilder sbK = sc0.k(i, i, "Invalid item position ", "(", "). Item count:");
            sbK.append(mh3Var.b());
            sbK.append(recyclerView.C());
            throw new IndexOutOfBoundsException(sbK.toString());
        }
        o2 o2Var = null;
        if (mh3Var.g) {
            ArrayList arrayList5 = this.b;
            if (arrayList5 != null && (size7 = arrayList5.size()) != 0) {
                int i6 = 0;
                while (true) {
                    if (i6 >= size7) {
                        if (recyclerView.g0.hasStableIds() && (iG2 = recyclerView.V.g(i, 0)) > 0 && iG2 < recyclerView.g0.getItemCount()) {
                            long itemId2 = recyclerView.g0.getItemId(iG2);
                            int i7 = 0;
                            while (true) {
                                if (i7 >= size7) {
                                    gVar = null;
                                    break;
                                }
                                g gVar7 = (g) this.b.get(i7);
                                if (!gVar7.wasReturnedFromScrap() && gVar7.getItemId() == itemId2) {
                                    gVar7.addFlags(32);
                                    gVar = gVar7;
                                    break;
                                }
                                i7++;
                            }
                        } else {
                            gVar = null;
                            break;
                        }
                    } else {
                        gVar = (g) this.b.get(i6);
                        if (!gVar.wasReturnedFromScrap() && gVar.getLayoutPosition() == i) {
                            gVar.addFlags(32);
                            break;
                        }
                        i6++;
                    }
                }
            } else {
                gVar = null;
                break;
            }
            if (gVar != null) {
                z = true;
            }
            arrayList = this.a;
            arrayList2 = this.c;
            if (gVar == null) {
                size4 = arrayList.size();
                i2 = 0;
                while (true) {
                    if (i2 < size4) {
                        arrayList4 = (ArrayList) recyclerView.W.V;
                        size5 = arrayList4.size();
                        i3 = 0;
                        while (true) {
                            if (i3 < size5) {
                                z2 = true;
                                view2 = null;
                                break;
                            }
                            view2 = (View) arrayList4.get(i3);
                            gVarN2 = RecyclerView.N(view2);
                            z2 = true;
                            if (gVarN2.getLayoutPosition() != i && !gVarN2.isInvalid() && !gVarN2.isRemoved()) {
                                break;
                            }
                            i3++;
                        }
                        if (view2 != null) {
                            size6 = arrayList2.size();
                            i4 = 0;
                            while (true) {
                                if (i4 < size6) {
                                    gVar = null;
                                    break;
                                }
                                gVar5 = (g) arrayList2.get(i4);
                                if (gVar5.isInvalid() && gVar5.getLayoutPosition() == i && !gVar5.isAttachedToTransitionOverlay()) {
                                    arrayList2.remove(i4);
                                    if (RecyclerView.u1) {
                                        gVar5.toString();
                                    }
                                    gVar = gVar5;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            gVarN = RecyclerView.N(view2);
                            kj4Var = recyclerView.W;
                            c90Var = (c90) kj4Var.U;
                            iIndexOfChild = ((RecyclerView) ((b11) kj4Var.T).S).indexOfChild(view2);
                            if (iIndexOfChild >= 0) {
                                throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                            }
                            if (c90Var.C(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                            }
                            c90Var.t(iIndexOfChild);
                            kj4Var.O(view2);
                            iD = recyclerView.W.D(view2);
                            if (iD != -1) {
                                StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                                sb.append(gVarN);
                                throw new IllegalStateException(t00.n(recyclerView, sb));
                            }
                            recyclerView.W.q(iD);
                            k(view2);
                            gVarN.addFlags(8224);
                            gVar = gVarN;
                            break;
                        }
                    } else {
                        gVar6 = (g) arrayList.get(i2);
                        if (gVar6.wasReturnedFromScrap() && gVar6.getLayoutPosition() == i && !gVar6.isInvalid() && (mh3Var.g || !gVar6.isRemoved())) {
                            gVar6.addFlags(32);
                            gVar = gVar6;
                            z2 = true;
                            break;
                        }
                        i2++;
                    }
                }
                if (gVar != null) {
                    if (gVar.isRemoved()) {
                        i5 = gVar.mPosition;
                        if (i5 >= 0 || i5 >= recyclerView.g0.getItemCount()) {
                            StringBuilder sb2 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                            sb2.append(gVar);
                            throw new IndexOutOfBoundsException(t00.n(recyclerView, sb2));
                        }
                        z7 = ((mh3Var.g || recyclerView.g0.getItemViewType(gVar.mPosition) == gVar.getItemViewType()) && (!recyclerView.g0.hasStableIds() || gVar.getItemId() == recyclerView.g0.getItemId(gVar.mPosition))) ? z2 : false;
                    } else {
                        if (!RecyclerView.t1 && !mh3Var.g) {
                            throw new IllegalStateException(t00.n(recyclerView, new StringBuilder("should not receive a removed view unless it is pre layout")));
                        }
                        z7 = mh3Var.g;
                    }
                    if (z7) {
                        z = z2;
                    } else {
                        gVar.addFlags(4);
                        if (gVar.isScrap()) {
                            recyclerView.removeDetachedView(gVar.itemView, false);
                            gVar.unScrap();
                        } else if (gVar.wasReturnedFromScrap()) {
                            gVar.clearReturnedFromScrapFlag();
                        }
                        j(gVar);
                        gVar = null;
                    }
                }
            } else {
                z2 = true;
            }
            if (gVar == null) {
                iG = recyclerView.V.g(i, 0);
                if (iG >= 0) {
                    j2 = 3;
                    if (iG < recyclerView.g0.getItemCount()) {
                        itemViewType2 = recyclerView.g0.getItemViewType(iG);
                        if (recyclerView.g0.hasStableIds()) {
                            itemId = recyclerView.g0.getItemId(iG);
                            size2 = arrayList.size() - 1;
                            while (true) {
                                if (size2 >= 0) {
                                    j3 = 4;
                                    size3 = arrayList2.size() - 1;
                                    while (true) {
                                        if (size3 >= 0) {
                                            gVar3 = (g) arrayList2.get(size3);
                                            if (gVar3.getItemId() == itemId || gVar3.isAttachedToTransitionOverlay()) {
                                                size3--;
                                            } else {
                                                if (itemViewType2 == gVar3.getItemViewType()) {
                                                    arrayList2.remove(size3);
                                                    gVar = gVar3;
                                                    break;
                                                }
                                                h(size3);
                                            }
                                        }
                                        gVar = null;
                                        break;
                                    }
                                }
                                gVar4 = (g) arrayList.get(size2);
                                if (gVar4.getItemId() != itemId && !gVar4.wasReturnedFromScrap()) {
                                    j3 = 4;
                                    if (itemViewType2 == gVar4.getItemViewType()) {
                                        gVar4.addFlags(32);
                                        if (gVar4.isRemoved() && !mh3Var.g) {
                                            gVar4.setFlags(2, 14);
                                        }
                                        gVar = gVar4;
                                        break;
                                    }
                                    arrayList.remove(size2);
                                    recyclerView.removeDetachedView(gVar4.itemView, false);
                                    g gVarN3 = RecyclerView.N(gVar4.itemView);
                                    gVarN3.mScrapContainer = null;
                                    gVarN3.mInChangeScrap = false;
                                    gVarN3.clearReturnedFromScrapFlag();
                                    j(gVarN3);
                                }
                                size2--;
                            }
                            if (gVar != null) {
                                gVar.mPosition = iG;
                                z = z2;
                            }
                        } else {
                            j3 = 4;
                        }
                        if (gVar == null) {
                            boolean z8 = RecyclerView.t1;
                            gh3Var = (gh3) c().a.get(itemViewType2);
                            if (gh3Var != null) {
                                gVar2 = null;
                                break;
                            }
                            arrayList3 = gh3Var.a;
                            if (arrayList3.isEmpty()) {
                                size = arrayList3.size() - 1;
                                while (true) {
                                    if (size >= 0) {
                                        gVar2 = null;
                                        break;
                                    }
                                    if (!((g) arrayList3.get(size)).isAttachedToTransitionOverlay()) {
                                        gVar2 = (g) arrayList3.remove(size);
                                        break;
                                    }
                                    size--;
                                }
                            } else {
                                gVar2 = null;
                                break;
                            }
                            if (gVar2 != null) {
                                gVar2.resetInternal();
                                boolean z9 = RecyclerView.t1;
                            }
                            gVar = gVar2;
                        }
                        if (gVar == null) {
                            long nanoTime3 = recyclerView.getNanoTime();
                            if (j != Long.MAX_VALUE) {
                                j7 = this.g.a(itemViewType2).c;
                                if (j7 != 0 || j7 + nanoTime3 < j) {
                                    z6 = z2;
                                } else {
                                    z6 = false;
                                }
                                if (!z6) {
                                    return null;
                                }
                            }
                            gVarCreateViewHolder = recyclerView.g0.createViewHolder(recyclerView, itemViewType2);
                            if (RecyclerView.z1 && (recyclerViewH = RecyclerView.H(gVarCreateViewHolder.itemView)) != null) {
                                gVarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewH);
                            }
                            nanoTime2 = recyclerView.getNanoTime() - nanoTime3;
                            gh3 gh3VarA = this.g.a(itemViewType2);
                            j6 = gh3VarA.c;
                            if (j6 != 0) {
                                nanoTime2 = (nanoTime2 / j3) + ((j6 / j3) * 3);
                            }
                            gh3VarA.c = nanoTime2;
                            gVar = gVarCreateViewHolder;
                        }
                    }
                }
                StringBuilder sbK2 = sc0.k(i, iG, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
                sbK2.append(mh3Var.b());
                sbK2.append(recyclerView.C());
                throw new IndexOutOfBoundsException(sbK2.toString());
            }
            j2 = 3;
            j3 = 4;
            if (z && !mh3Var.g && gVar.hasAnyOfTheFlags(8192)) {
                gVar.setFlags(0, 8192);
                if (mh3Var.j) {
                    d.b(gVar);
                    d dVar = recyclerView.H0;
                    gVar.getUnmodifiedPayloads();
                    dVar.getClass();
                    ru0 ru0Var = new ru0();
                    ru0Var.b(gVar);
                    recyclerView.b0(gVar, ru0Var);
                }
            }
            if (mh3Var.g || !gVar.isBound()) {
                if (gVar.isBound() || gVar.needsUpdate() || gVar.isInvalid()) {
                    if (!RecyclerView.t1 && gVar.isRemoved()) {
                        StringBuilder sb3 = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                        sb3.append(gVar);
                        throw new IllegalStateException(t00.n(recyclerView, sb3));
                    }
                    int iG3 = recyclerView.V.g(i, 0);
                    gVar.mBindingAdapter = null;
                    gVar.mOwnerRecyclerView = recyclerView;
                    itemViewType = gVar.getItemViewType();
                    long nanoTime4 = recyclerView.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        j5 = this.g.a(itemViewType).d;
                        if (j5 != 0 || j5 + nanoTime4 < j) {
                        }
                    }
                    if (gVar.isTmpDetached()) {
                        recyclerView.attachViewToParent(gVar.itemView, recyclerView.getChildCount(), gVar.itemView.getLayoutParams());
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    recyclerView.g0.bindViewHolder(gVar, iG3);
                    if (z3) {
                        recyclerView.detachViewFromParent(gVar.itemView);
                    }
                    nanoTime = recyclerView.getNanoTime() - nanoTime4;
                    gh3 gh3VarA2 = this.g.a(gVar.getItemViewType());
                    j4 = gh3VarA2.d;
                    if (j4 != 0) {
                        nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                    }
                    gh3VarA2.d = nanoTime;
                    accessibilityManager = recyclerView.w0;
                    if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                        z4 = z2;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        view = gVar.itemView;
                        WeakHashMap weakHashMap = zz4.a;
                        if (view.getImportantForAccessibility() == 0) {
                            z5 = z2;
                            view.setImportantForAccessibility(z5 ? 1 : 0);
                        } else {
                            z5 = z2;
                        }
                        rh3Var = recyclerView.g1;
                        if (rh3Var != null) {
                            qh3Var = rh3Var.e;
                            if (qh3Var != null) {
                                accessibilityDelegateD = zz4.d(view);
                                if (accessibilityDelegateD != null) {
                                    if (accessibilityDelegateD instanceof n2) {
                                        o2Var = ((n2) accessibilityDelegateD).a;
                                    } else {
                                        o2Var = new o2(accessibilityDelegateD);
                                    }
                                }
                                if (o2Var != null && o2Var != qh3Var) {
                                    qh3Var.e.put(view, o2Var);
                                }
                            }
                            zz4.m(view, qh3Var);
                        }
                    } else {
                        z5 = z2;
                    }
                    if (mh3Var.g) {
                        gVar.mPreLayoutPosition = i;
                    }
                    objArr = z5 ? 1 : 0;
                }
                layoutParams = gVar.itemView.getLayoutParams();
                if (layoutParams == null) {
                    dh3Var = (dh3) recyclerView.generateDefaultLayoutParams();
                    gVar.itemView.setLayoutParams(dh3Var);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    dh3Var = (dh3) layoutParams;
                } else {
                    dh3Var = (dh3) recyclerView.generateLayoutParams(layoutParams);
                    gVar.itemView.setLayoutParams(dh3Var);
                }
                dh3Var.a = gVar;
                if (z || objArr == null) {
                    z5 = false;
                }
                dh3Var.d = z5;
                return gVar;
            }
            gVar.mPreLayoutPosition = i;
            objArr = null;
            z5 = z2;
            layoutParams = gVar.itemView.getLayoutParams();
            if (layoutParams == null) {
                dh3Var = (dh3) recyclerView.generateDefaultLayoutParams();
                gVar.itemView.setLayoutParams(dh3Var);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                dh3Var = (dh3) recyclerView.generateLayoutParams(layoutParams);
                gVar.itemView.setLayoutParams(dh3Var);
            } else {
                dh3Var = (dh3) layoutParams;
            }
            dh3Var.a = gVar;
            if (z) {
                z5 = false;
            } else {
                z5 = false;
            }
            dh3Var.d = z5;
            return gVar;
        }
        gVar = null;
        z = false;
        arrayList = this.a;
        arrayList2 = this.c;
        if (gVar == null) {
            size4 = arrayList.size();
            i2 = 0;
            while (true) {
                if (i2 < size4) {
                    arrayList4 = (ArrayList) recyclerView.W.V;
                    size5 = arrayList4.size();
                    i3 = 0;
                    while (true) {
                        if (i3 < size5) {
                            z2 = true;
                            view2 = null;
                            break;
                        }
                        view2 = (View) arrayList4.get(i3);
                        gVarN2 = RecyclerView.N(view2);
                        z2 = true;
                        if (gVarN2.getLayoutPosition() != i) {
                        }
                        i3++;
                    }
                    if (view2 != null) {
                        size6 = arrayList2.size();
                        i4 = 0;
                        while (true) {
                            if (i4 < size6) {
                                gVar = null;
                                break;
                            }
                            gVar5 = (g) arrayList2.get(i4);
                            if (gVar5.isInvalid()) {
                            }
                            i4++;
                        }
                    } else {
                        gVarN = RecyclerView.N(view2);
                        kj4Var = recyclerView.W;
                        c90Var = (c90) kj4Var.U;
                        iIndexOfChild = ((RecyclerView) ((b11) kj4Var.T).S).indexOfChild(view2);
                        if (iIndexOfChild >= 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                        }
                        if (c90Var.C(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                        }
                        c90Var.t(iIndexOfChild);
                        kj4Var.O(view2);
                        iD = recyclerView.W.D(view2);
                        if (iD != -1) {
                            StringBuilder sb4 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb4.append(gVarN);
                            throw new IllegalStateException(t00.n(recyclerView, sb4));
                        }
                        recyclerView.W.q(iD);
                        k(view2);
                        gVarN.addFlags(8224);
                        gVar = gVarN;
                        break;
                    }
                } else {
                    gVar6 = (g) arrayList.get(i2);
                    if (gVar6.wasReturnedFromScrap()) {
                    }
                    i2++;
                }
            }
            if (gVar != null) {
                if (gVar.isRemoved()) {
                    i5 = gVar.mPosition;
                    if (i5 >= 0) {
                    }
                    StringBuilder sb5 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                    sb5.append(gVar);
                    throw new IndexOutOfBoundsException(t00.n(recyclerView, sb5));
                }
                if (!RecyclerView.t1) {
                }
                z7 = mh3Var.g;
                if (z7) {
                    gVar.addFlags(4);
                    if (gVar.isScrap()) {
                        recyclerView.removeDetachedView(gVar.itemView, false);
                        gVar.unScrap();
                    } else if (gVar.wasReturnedFromScrap()) {
                        gVar.clearReturnedFromScrapFlag();
                    }
                    j(gVar);
                    gVar = null;
                } else {
                    z = z2;
                }
            }
        } else {
            z2 = true;
        }
        if (gVar == null) {
            iG = recyclerView.V.g(i, 0);
            if (iG >= 0) {
                j2 = 3;
                if (iG < recyclerView.g0.getItemCount()) {
                    itemViewType2 = recyclerView.g0.getItemViewType(iG);
                    if (recyclerView.g0.hasStableIds()) {
                        itemId = recyclerView.g0.getItemId(iG);
                        size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 >= 0) {
                                j3 = 4;
                                size3 = arrayList2.size() - 1;
                                while (true) {
                                    if (size3 >= 0) {
                                        gVar3 = (g) arrayList2.get(size3);
                                        if (gVar3.getItemId() == itemId) {
                                        }
                                        size3--;
                                    }
                                    gVar = null;
                                    break;
                                }
                            }
                            gVar4 = (g) arrayList.get(size2);
                            if (gVar4.getItemId() != itemId) {
                            }
                            size2--;
                        }
                        if (gVar != null) {
                            gVar.mPosition = iG;
                            z = z2;
                        }
                    } else {
                        j3 = 4;
                    }
                    if (gVar == null) {
                        boolean z10 = RecyclerView.t1;
                        gh3Var = (gh3) c().a.get(itemViewType2);
                        if (gh3Var != null) {
                            gVar2 = null;
                            break;
                        }
                        arrayList3 = gh3Var.a;
                        if (arrayList3.isEmpty()) {
                            gVar2 = null;
                            break;
                        }
                        size = arrayList3.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                gVar2 = null;
                                break;
                            }
                            if (!((g) arrayList3.get(size)).isAttachedToTransitionOverlay()) {
                                gVar2 = (g) arrayList3.remove(size);
                                break;
                            }
                            size--;
                        }
                        if (gVar2 != null) {
                            gVar2.resetInternal();
                            boolean z11 = RecyclerView.t1;
                        }
                        gVar = gVar2;
                    }
                    if (gVar == null) {
                        long nanoTime5 = recyclerView.getNanoTime();
                        if (j != Long.MAX_VALUE) {
                            j7 = this.g.a(itemViewType2).c;
                            if (j7 != 0) {
                                z6 = z2;
                            } else {
                                z6 = z2;
                            }
                            if (!z6) {
                                return null;
                            }
                        }
                        gVarCreateViewHolder = recyclerView.g0.createViewHolder(recyclerView, itemViewType2);
                        if (RecyclerView.z1) {
                            gVarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewH);
                        }
                        nanoTime2 = recyclerView.getNanoTime() - nanoTime5;
                        gh3 gh3VarA3 = this.g.a(itemViewType2);
                        j6 = gh3VarA3.c;
                        if (j6 != 0) {
                            nanoTime2 = (nanoTime2 / j3) + ((j6 / j3) * 3);
                        }
                        gh3VarA3.c = nanoTime2;
                        gVar = gVarCreateViewHolder;
                    }
                }
            }
            StringBuilder sbK3 = sc0.k(i, iG, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
            sbK3.append(mh3Var.b());
            sbK3.append(recyclerView.C());
            throw new IndexOutOfBoundsException(sbK3.toString());
        }
        j2 = 3;
        j3 = 4;
        if (z) {
            gVar.setFlags(0, 8192);
            if (mh3Var.j) {
                d.b(gVar);
                d dVar2 = recyclerView.H0;
                gVar.getUnmodifiedPayloads();
                dVar2.getClass();
                ru0 ru0Var2 = new ru0();
                ru0Var2.b(gVar);
                recyclerView.b0(gVar, ru0Var2);
            }
        }
        if (mh3Var.g) {
            if (gVar.isBound()) {
                if (!RecyclerView.t1) {
                }
                int iG4 = recyclerView.V.g(i, 0);
                gVar.mBindingAdapter = null;
                gVar.mOwnerRecyclerView = recyclerView;
                itemViewType = gVar.getItemViewType();
                long nanoTime6 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j5 = this.g.a(itemViewType).d;
                    if (j5 != 0) {
                    }
                }
                if (gVar.isTmpDetached()) {
                    recyclerView.attachViewToParent(gVar.itemView, recyclerView.getChildCount(), gVar.itemView.getLayoutParams());
                    z3 = z2;
                } else {
                    z3 = false;
                }
                recyclerView.g0.bindViewHolder(gVar, iG4);
                if (z3) {
                    recyclerView.detachViewFromParent(gVar.itemView);
                }
                nanoTime = recyclerView.getNanoTime() - nanoTime6;
                gh3 gh3VarA4 = this.g.a(gVar.getItemViewType());
                j4 = gh3VarA4.d;
                if (j4 != 0) {
                    nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                }
                gh3VarA4.d = nanoTime;
                accessibilityManager = recyclerView.w0;
                if (accessibilityManager == null) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if (z4) {
                    view = gVar.itemView;
                    WeakHashMap weakHashMap2 = zz4.a;
                    if (view.getImportantForAccessibility() == 0) {
                        z5 = z2;
                        view.setImportantForAccessibility(z5 ? 1 : 0);
                    } else {
                        z5 = z2;
                    }
                    rh3Var = recyclerView.g1;
                    if (rh3Var != null) {
                        qh3Var = rh3Var.e;
                        if (qh3Var != null) {
                            accessibilityDelegateD = zz4.d(view);
                            if (accessibilityDelegateD != null) {
                                if (accessibilityDelegateD instanceof n2) {
                                    o2Var = ((n2) accessibilityDelegateD).a;
                                } else {
                                    o2Var = new o2(accessibilityDelegateD);
                                }
                            }
                            if (o2Var != null) {
                                qh3Var.e.put(view, o2Var);
                            }
                        }
                        zz4.m(view, qh3Var);
                    }
                } else {
                    z5 = z2;
                }
                if (mh3Var.g) {
                    gVar.mPreLayoutPosition = i;
                }
                objArr = z5 ? 1 : 0;
            } else {
                if (!RecyclerView.t1) {
                }
                int iG5 = recyclerView.V.g(i, 0);
                gVar.mBindingAdapter = null;
                gVar.mOwnerRecyclerView = recyclerView;
                itemViewType = gVar.getItemViewType();
                long nanoTime7 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j5 = this.g.a(itemViewType).d;
                    if (j5 != 0) {
                    }
                }
                if (gVar.isTmpDetached()) {
                    recyclerView.attachViewToParent(gVar.itemView, recyclerView.getChildCount(), gVar.itemView.getLayoutParams());
                    z3 = z2;
                } else {
                    z3 = false;
                }
                recyclerView.g0.bindViewHolder(gVar, iG5);
                if (z3) {
                    recyclerView.detachViewFromParent(gVar.itemView);
                }
                nanoTime = recyclerView.getNanoTime() - nanoTime7;
                gh3 gh3VarA5 = this.g.a(gVar.getItemViewType());
                j4 = gh3VarA5.d;
                if (j4 != 0) {
                    nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                }
                gh3VarA5.d = nanoTime;
                accessibilityManager = recyclerView.w0;
                if (accessibilityManager == null) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if (z4) {
                    view = gVar.itemView;
                    WeakHashMap weakHashMap3 = zz4.a;
                    if (view.getImportantForAccessibility() == 0) {
                        z5 = z2;
                        view.setImportantForAccessibility(z5 ? 1 : 0);
                    } else {
                        z5 = z2;
                    }
                    rh3Var = recyclerView.g1;
                    if (rh3Var != null) {
                        qh3Var = rh3Var.e;
                        if (qh3Var != null) {
                            accessibilityDelegateD = zz4.d(view);
                            if (accessibilityDelegateD != null) {
                                if (accessibilityDelegateD instanceof n2) {
                                    o2Var = ((n2) accessibilityDelegateD).a;
                                } else {
                                    o2Var = new o2(accessibilityDelegateD);
                                }
                            }
                            if (o2Var != null) {
                                qh3Var.e.put(view, o2Var);
                            }
                        }
                        zz4.m(view, qh3Var);
                    }
                } else {
                    z5 = z2;
                }
                if (mh3Var.g) {
                    gVar.mPreLayoutPosition = i;
                }
                objArr = z5 ? 1 : 0;
            }
        } else if (gVar.isBound()) {
            if (!RecyclerView.t1) {
            }
            int iG6 = recyclerView.V.g(i, 0);
            gVar.mBindingAdapter = null;
            gVar.mOwnerRecyclerView = recyclerView;
            itemViewType = gVar.getItemViewType();
            long nanoTime8 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                j5 = this.g.a(itemViewType).d;
                if (j5 != 0) {
                }
            }
            if (gVar.isTmpDetached()) {
                recyclerView.attachViewToParent(gVar.itemView, recyclerView.getChildCount(), gVar.itemView.getLayoutParams());
                z3 = z2;
            } else {
                z3 = false;
            }
            recyclerView.g0.bindViewHolder(gVar, iG6);
            if (z3) {
                recyclerView.detachViewFromParent(gVar.itemView);
            }
            nanoTime = recyclerView.getNanoTime() - nanoTime8;
            gh3 gh3VarA6 = this.g.a(gVar.getItemViewType());
            j4 = gh3VarA6.d;
            if (j4 != 0) {
                nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
            }
            gh3VarA6.d = nanoTime;
            accessibilityManager = recyclerView.w0;
            if (accessibilityManager == null) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (z4) {
                view = gVar.itemView;
                WeakHashMap weakHashMap4 = zz4.a;
                if (view.getImportantForAccessibility() == 0) {
                    z5 = z2;
                    view.setImportantForAccessibility(z5 ? 1 : 0);
                } else {
                    z5 = z2;
                }
                rh3Var = recyclerView.g1;
                if (rh3Var != null) {
                    qh3Var = rh3Var.e;
                    if (qh3Var != null) {
                        accessibilityDelegateD = zz4.d(view);
                        if (accessibilityDelegateD != null) {
                            if (accessibilityDelegateD instanceof n2) {
                                o2Var = ((n2) accessibilityDelegateD).a;
                            } else {
                                o2Var = new o2(accessibilityDelegateD);
                            }
                        }
                        if (o2Var != null) {
                            qh3Var.e.put(view, o2Var);
                        }
                    }
                    zz4.m(view, qh3Var);
                }
            } else {
                z5 = z2;
            }
            if (mh3Var.g) {
                gVar.mPreLayoutPosition = i;
            }
            objArr = z5 ? 1 : 0;
        } else {
            if (!RecyclerView.t1) {
            }
            int iG7 = recyclerView.V.g(i, 0);
            gVar.mBindingAdapter = null;
            gVar.mOwnerRecyclerView = recyclerView;
            itemViewType = gVar.getItemViewType();
            long nanoTime9 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                j5 = this.g.a(itemViewType).d;
                if (j5 != 0) {
                }
            }
            if (gVar.isTmpDetached()) {
                recyclerView.attachViewToParent(gVar.itemView, recyclerView.getChildCount(), gVar.itemView.getLayoutParams());
                z3 = z2;
            } else {
                z3 = false;
            }
            recyclerView.g0.bindViewHolder(gVar, iG7);
            if (z3) {
                recyclerView.detachViewFromParent(gVar.itemView);
            }
            nanoTime = recyclerView.getNanoTime() - nanoTime9;
            gh3 gh3VarA7 = this.g.a(gVar.getItemViewType());
            j4 = gh3VarA7.d;
            if (j4 != 0) {
                nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
            }
            gh3VarA7.d = nanoTime;
            accessibilityManager = recyclerView.w0;
            if (accessibilityManager == null) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (z4) {
                view = gVar.itemView;
                WeakHashMap weakHashMap5 = zz4.a;
                if (view.getImportantForAccessibility() == 0) {
                    z5 = z2;
                    view.setImportantForAccessibility(z5 ? 1 : 0);
                } else {
                    z5 = z2;
                }
                rh3Var = recyclerView.g1;
                if (rh3Var != null) {
                    qh3Var = rh3Var.e;
                    if (qh3Var != null) {
                        accessibilityDelegateD = zz4.d(view);
                        if (accessibilityDelegateD != null) {
                            if (accessibilityDelegateD instanceof n2) {
                                o2Var = ((n2) accessibilityDelegateD).a;
                            } else {
                                o2Var = new o2(accessibilityDelegateD);
                            }
                        }
                        if (o2Var != null) {
                            qh3Var.e.put(view, o2Var);
                        }
                    }
                    zz4.m(view, qh3Var);
                }
            } else {
                z5 = z2;
            }
            if (mh3Var.g) {
                gVar.mPreLayoutPosition = i;
            }
            objArr = z5 ? 1 : 0;
        }
        layoutParams = gVar.itemView.getLayoutParams();
        if (layoutParams == null) {
            dh3Var = (dh3) recyclerView.generateDefaultLayoutParams();
            gVar.itemView.setLayoutParams(dh3Var);
        } else if (recyclerView.checkLayoutParams(layoutParams)) {
            dh3Var = (dh3) recyclerView.generateLayoutParams(layoutParams);
            gVar.itemView.setLayoutParams(dh3Var);
        } else {
            dh3Var = (dh3) layoutParams;
        }
        dh3Var.a = gVar;
        if (z) {
            z5 = false;
        } else {
            z5 = false;
        }
        dh3Var.d = z5;
        return gVar;
    }

    public final void m(g gVar) {
        if (gVar.mInChangeScrap) {
            this.b.remove(gVar);
        } else {
            this.a.remove(gVar);
        }
        gVar.mScrapContainer = null;
        gVar.mInChangeScrap = false;
        gVar.clearReturnedFromScrapFlag();
    }

    public final void n() {
        e eVar = this.h.h0;
        this.f = this.e + (eVar != null ? eVar.j : 0);
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
            h(size);
        }
    }
}

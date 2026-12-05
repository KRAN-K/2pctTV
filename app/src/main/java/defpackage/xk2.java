package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xk2 extends lf0 {
    public static final tc2 Y;
    public final cj2[] R;
    public final qb4[] S;
    public final ArrayList T;
    public final hl0 U;
    public int V;
    public long[][] W;
    public am0 X;

    static {
        hc2 hc2Var = new hc2();
        qt1 qt1Var = st1.S;
        dj3 dj3Var = dj3.V;
        List list = Collections.EMPTY_LIST;
        dj3 dj3Var2 = dj3.V;
        mc2 mc2Var = new mc2();
        Y = new tc2("MergingMediaSource", new jc2(hc2Var), null, new nc2(mc2Var), bd2.J, pc2.d);
    }

    public xk2(cj2... cj2VarArr) {
        hl0 hl0Var = new hl0(1);
        this.R = cj2VarArr;
        this.U = hl0Var;
        this.T = new ArrayList(Arrays.asList(cj2VarArr));
        this.V = -1;
        this.S = new qb4[cj2VarArr.length];
        this.W = new long[0][];
        new HashMap();
        cu3.c(8, "expectedKeys");
        cu3.c(2, "expectedValuesPerKey");
        new un2(ud0.a(8)).W = new tn2();
    }

    @Override // defpackage.cj2
    public final boolean canUpdateMediaItem(tc2 tc2Var) {
        cj2[] cj2VarArr = this.R;
        return cj2VarArr.length > 0 && cj2VarArr[0].canUpdateMediaItem(tc2Var);
    }

    @Override // defpackage.cj2
    public final jd2 createPeriod(aj2 aj2Var, p9 p9Var, long j) {
        cj2[] cj2VarArr = this.R;
        int length = cj2VarArr.length;
        jd2[] jd2VarArr = new jd2[length];
        qb4[] qb4VarArr = this.S;
        int indexOfPeriod = qb4VarArr[0].getIndexOfPeriod(aj2Var.a);
        for (int i = 0; i < length; i++) {
            jd2VarArr[i] = cj2VarArr[i].createPeriod(aj2Var.a(qb4VarArr[i].getUidOfPeriod(indexOfPeriod)), p9Var, j - this.W[indexOfPeriod][i]);
        }
        return new wk2(this.U, this.W[indexOfPeriod], jd2VarArr);
    }

    @Override // defpackage.cj2
    public final tc2 getMediaItem() {
        cj2[] cj2VarArr = this.R;
        return cj2VarArr.length > 0 ? cj2VarArr[0].getMediaItem() : Y;
    }

    @Override // defpackage.lf0
    public final aj2 getMediaPeriodIdForChildMediaPeriodId(Object obj, aj2 aj2Var) {
        if (((Integer) obj).intValue() == 0) {
            return aj2Var;
        }
        return null;
    }

    @Override // defpackage.lf0, defpackage.cj2
    public final void maybeThrowSourceInfoRefreshError() throws am0 {
        am0 am0Var = this.X;
        if (am0Var != null) {
            throw am0Var;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // defpackage.lf0
    public final void onChildSourceInfoRefreshed(Object obj, cj2 cj2Var, qb4 qb4Var) {
        Integer num = (Integer) obj;
        if (this.X != null) {
            return;
        }
        if (this.V == -1) {
            this.V = qb4Var.getPeriodCount();
        } else if (qb4Var.getPeriodCount() != this.V) {
            this.X = new am0();
            return;
        }
        int length = this.W.length;
        qb4[] qb4VarArr = this.S;
        if (length == 0) {
            this.W = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.V, qb4VarArr.length);
        }
        ArrayList arrayList = this.T;
        arrayList.remove(cj2Var);
        qb4VarArr[num.intValue()] = qb4Var;
        if (arrayList.isEmpty()) {
            refreshSourceInfo(qb4VarArr[0]);
        }
    }

    @Override // defpackage.lf0, defpackage.fs
    public final void prepareSourceInternal(pj4 pj4Var) {
        super.prepareSourceInternal(pj4Var);
        int i = 0;
        while (true) {
            cj2[] cj2VarArr = this.R;
            if (i >= cj2VarArr.length) {
                return;
            }
            prepareChildSource(Integer.valueOf(i), cj2VarArr[i]);
            i++;
        }
    }

    @Override // defpackage.cj2
    public final void releasePeriod(jd2 jd2Var) {
        wk2 wk2Var = (wk2) jd2Var;
        int i = 0;
        while (true) {
            cj2[] cj2VarArr = this.R;
            if (i >= cj2VarArr.length) {
                return;
            }
            cj2 cj2Var = cj2VarArr[i];
            jd2 jd2Var2 = wk2Var.R[i];
            if (jd2Var2 instanceof ib4) {
                jd2Var2 = ((ib4) jd2Var2).R;
            }
            cj2Var.releasePeriod(jd2Var2);
            i++;
        }
    }

    @Override // defpackage.lf0, defpackage.fs
    public final void releaseSourceInternal() {
        super.releaseSourceInternal();
        Arrays.fill(this.S, (Object) null);
        this.V = -1;
        this.X = null;
        ArrayList arrayList = this.T;
        arrayList.clear();
        Collections.addAll(arrayList, this.R);
    }

    @Override // defpackage.cj2
    public final void updateMediaItem(tc2 tc2Var) {
        this.R[0].updateMediaItem(tc2Var);
    }
}

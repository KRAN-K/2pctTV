package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h44 extends v54 implements rf1 {
    public Object[] R;
    public int S;
    public final /* synthetic */ ArrayList T;
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ df1 X;
    public final /* synthetic */ df1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h44(ArrayList arrayList, int i, String str, String str2, df1 df1Var, df1 df1Var2, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = arrayList;
        this.U = i;
        this.V = str;
        this.W = str2;
        this.X = df1Var;
        this.Y = df1Var2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new h44(this.T, this.U, this.V, this.W, this.X, this.Y, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((h44) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        List list;
        List[] listArr;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            ArrayList arrayList = this.T;
            if (arrayList.isEmpty()) {
                return j21.R;
            }
            ArrayList arrayListM = ic0.M(arrayList, 180);
            List[] listArr2 = new List[arrayListM.size()];
            AtomicInteger atomicInteger = new AtomicInteger(0);
            int iD = q46.d(this.U, 0, jc0.u(arrayListM));
            List listP0 = ic0.p0((Iterable) arrayListM.get(iD), 12);
            List listP = ic0.P((Iterable) arrayListM.get(iD), 12);
            String str = this.V;
            String str2 = this.W;
            List listB = i44.b(str, str2, listP0);
            if (listB == null) {
                return null;
            }
            boolean zIsEmpty = listP.isEmpty();
            obj2 = null;
            df1 df1Var = this.Y;
            df1 df1Var2 = this.X;
            if (zIsEmpty) {
                listArr2 = listArr2;
                list = listP0;
            } else {
                if (df1Var2 != null) {
                    df1Var2.invoke(new Integer(i44.c(atomicInteger.addAndGet(listP0.size()), arrayList.size())));
                }
                if (df1Var != null) {
                    int size = 0;
                    for (int i2 = 0; i2 < iD; i2++) {
                        size = ((List) arrayListM.get(i2)).size() + size;
                    }
                    eu1 eu1VarD0 = ic0.D0(listB);
                    int iC = q82.c(kc0.B(eu1VarD0, 10));
                    if (iC < 16) {
                        iC = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
                    Iterator it = eu1VarD0.iterator();
                    while (true) {
                        ez0 ez0Var = (ez0) it;
                        list = listP0;
                        if (!ez0Var.S.hasNext()) {
                            break;
                        }
                        du1 du1Var = (du1) ez0Var.next();
                        linkedHashMap.put(Integer.valueOf(du1Var.a + size), (String) du1Var.b);
                        listP0 = list;
                    }
                    df1Var.invoke(linkedHashMap);
                } else {
                    list = listP0;
                }
                List listB2 = i44.b(str, str2, listP);
                if (listB2 == null) {
                    return null;
                }
                listB = ic0.i0(listB2, listB);
            }
            listArr2[iD] = listB;
            if (df1Var2 != null) {
                df1Var2.invoke(new Integer(i44.c(atomicInteger.addAndGet(((List) arrayListM.get(iD)).size() - list.size()), arrayList.size())));
            }
            if (df1Var != null) {
                HashMap map = new HashMap();
                Iterator it2 = arrayListM.iterator();
                int i3 = 0;
                int size2 = 0;
                while (it2.hasNext()) {
                    int i4 = i3 + 1;
                    List list2 = (List) it2.next();
                    List list3 = listArr2[i3];
                    if (list3 != null) {
                        int i5 = 0;
                        for (Object obj3 : list3) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                jc0.A();
                                throw null;
                            }
                            map.put(Integer.valueOf(i5 + size2), (String) obj3);
                            it2 = it2;
                            i5 = i6;
                        }
                    }
                    size2 += list2.size();
                    it2 = it2;
                    i3 = i4;
                }
                df1Var.invoke(map);
            }
            int i7 = sr3.a;
            g44 g44Var = new g44(iD, null, this.X, new rr3(4), str, str2, arrayListM, arrayList, atomicInteger, listArr2);
            List[] listArr3 = listArr2;
            this.R = listArr3;
            this.S = 1;
            if (e86.b(g44Var, this) == tk0Var) {
                return tk0Var;
            }
            listArr = listArr3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            listArr = (List[]) this.R;
            o56.d(obj);
            obj2 = null;
        }
        for (List list4 : listArr) {
            if (list4 == null) {
                return obj2;
            }
        }
        return kc0.C(yg.v(listArr));
    }
}

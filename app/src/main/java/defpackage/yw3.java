package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yw3 extends cm3 implements rf1 {
    public Object R;
    public Iterator S;
    public int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Iterator Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw3(int i, int i2, Iterator it, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = i;
        this.X = i2;
        this.Y = it;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        yw3 yw3Var = new yw3(this.W, this.X, this.Y, qj0Var);
        yw3Var.V = obj;
        return yw3Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((yw3) create((xr3) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:60:0x0136  */
    /* JADX WARN: Code duplicated, block: B:62:0x0149  */
    /* JADX WARN: Code duplicated, block: B:64:0x014f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x007d A[SYNTHETIC] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i;
        en3 en3Var;
        xr3 xr3Var;
        Iterator it;
        ArrayList arrayList;
        xr3 xr3Var2;
        Iterator it2;
        int i2;
        Object next;
        int i3;
        Object[] objArr;
        en3 en3Var2;
        xr3 xr3Var3;
        Object next2;
        int i4;
        Object[] array;
        tk0 tk0Var = tk0.R;
        int i5 = this.U;
        int i6 = this.X;
        boolean z = true;
        int i7 = this.W;
        if (i5 == 0) {
            o56.d(obj);
            xr3 xr3Var4 = (xr3) this.V;
            int i8 = i7 <= 1024 ? i7 : 1024;
            i = i6 - i7;
            Iterator it3 = this.Y;
            if (i >= 0) {
                arrayList = new ArrayList(i8);
                xr3Var2 = xr3Var4;
                it2 = it3;
                i2 = 0;
                while (it2.hasNext()) {
                    next = it2.next();
                    if (i2 > 0) {
                        i2--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == i7) {
                            this.V = xr3Var2;
                            this.R = arrayList;
                            this.S = it2;
                            this.T = i;
                            this.U = 1;
                            xr3Var2.b(arrayList, this);
                            tk0 tk0Var2 = tk0.R;
                            return tk0Var;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.V = null;
                    this.R = null;
                    this.S = null;
                    this.U = 2;
                    xr3Var2.b(arrayList, this);
                    tk0 tk0Var3 = tk0.R;
                    return tk0Var;
                }
            } else {
                en3Var = new en3(new Object[i8], 0);
                xr3Var = xr3Var4;
                it = it3;
                while (true) {
                    i3 = en3Var.S;
                    objArr = en3Var.R;
                    if (it.hasNext()) {
                        en3Var2 = en3Var;
                        xr3Var3 = xr3Var;
                        break;
                    }
                    next2 = it.next();
                    if (en3Var.d() != i3) {
                        throw new IllegalStateException("ring buffer is full");
                    }
                    int i9 = en3Var.T;
                    boolean z2 = z;
                    int i10 = en3Var.U;
                    objArr[(i9 + i10) % i3] = next2;
                    en3Var.U = i10 + 1;
                    if (en3Var.d() != i3) {
                        if (en3Var.U < i7) {
                            ArrayList arrayList2 = new ArrayList(en3Var);
                            this.V = xr3Var;
                            this.R = en3Var;
                            this.S = it;
                            this.U = 3;
                            xr3Var.b(arrayList2, this);
                            tk0 tk0Var4 = tk0.R;
                            return tk0Var;
                        }
                        i4 = i3 + (i3 >> 1) + 1;
                        if (i4 > i7) {
                            i4 = i7;
                        }
                        if (en3Var.T == 0) {
                            array = Arrays.copyOf(objArr, i4);
                            xv1.e(array, "copyOf(...)");
                        } else {
                            array = en3Var.toArray(new Object[i4]);
                        }
                        en3Var = new en3(array, en3Var.U);
                    }
                    z = z2;
                }
                if (en3Var2.U > i6) {
                    ArrayList arrayList3 = new ArrayList(en3Var2);
                    this.V = xr3Var3;
                    this.R = en3Var2;
                    this.S = null;
                    this.U = 4;
                    xr3Var3.b(arrayList3, this);
                    tk0 tk0Var5 = tk0.R;
                    return tk0Var;
                }
                if (!en3Var2.isEmpty()) {
                    this.V = null;
                    this.R = null;
                    this.S = null;
                    this.U = 5;
                    xr3Var3.b(en3Var2, this);
                    tk0 tk0Var6 = tk0.R;
                    return tk0Var;
                }
            }
        } else if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 3) {
                    it = this.S;
                    en3Var = (en3) this.R;
                    xr3Var = (xr3) this.V;
                    o56.d(obj);
                    en3Var.e(i6);
                    while (true) {
                        i3 = en3Var.S;
                        objArr = en3Var.R;
                        if (it.hasNext()) {
                            en3Var2 = en3Var;
                            xr3Var3 = xr3Var;
                            break;
                        }
                        next2 = it.next();
                        if (en3Var.d() != i3) {
                            throw new IllegalStateException("ring buffer is full");
                        }
                        int i11 = en3Var.T;
                        boolean z3 = z;
                        int i12 = en3Var.U;
                        objArr[(i11 + i12) % i3] = next2;
                        en3Var.U = i12 + 1;
                        if (en3Var.d() != i3) {
                            if (en3Var.U < i7) {
                                ArrayList arrayList4 = new ArrayList(en3Var);
                                this.V = xr3Var;
                                this.R = en3Var;
                                this.S = it;
                                this.U = 3;
                                xr3Var.b(arrayList4, this);
                                tk0 tk0Var7 = tk0.R;
                                return tk0Var;
                            }
                            i4 = i3 + (i3 >> 1) + 1;
                            if (i4 > i7) {
                                i4 = i7;
                            }
                            if (en3Var.T == 0) {
                                array = Arrays.copyOf(objArr, i4);
                                xv1.e(array, "copyOf(...)");
                            } else {
                                array = en3Var.toArray(new Object[i4]);
                            }
                            en3Var = new en3(array, en3Var.U);
                        }
                        z = z3;
                    }
                } else if (i5 == 4) {
                    en3Var2 = (en3) this.R;
                    xr3Var3 = (xr3) this.V;
                    o56.d(obj);
                    en3Var2.e(i6);
                } else if (i5 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (en3Var2.U > i6) {
                    ArrayList arrayList5 = new ArrayList(en3Var2);
                    this.V = xr3Var3;
                    this.R = en3Var2;
                    this.S = null;
                    this.U = 4;
                    xr3Var3.b(arrayList5, this);
                    tk0 tk0Var8 = tk0.R;
                    return tk0Var;
                }
                if (!en3Var2.isEmpty()) {
                    this.V = null;
                    this.R = null;
                    this.S = null;
                    this.U = 5;
                    xr3Var3.b(en3Var2, this);
                    tk0 tk0Var9 = tk0.R;
                    return tk0Var;
                }
            }
            o56.d(obj);
        } else {
            i2 = this.T;
            it2 = this.S;
            xr3Var2 = (xr3) this.V;
            o56.d(obj);
            arrayList = new ArrayList(i7);
            i = i2;
            while (it2.hasNext()) {
                next = it2.next();
                if (i2 > 0) {
                    i2--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == i7) {
                        this.V = xr3Var2;
                        this.R = arrayList;
                        this.S = it2;
                        this.T = i;
                        this.U = 1;
                        xr3Var2.b(arrayList, this);
                        tk0 tk0Var10 = tk0.R;
                        return tk0Var;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.V = null;
                this.R = null;
                this.S = null;
                this.U = 2;
                xr3Var2.b(arrayList, this);
                tk0 tk0Var11 = tk0.R;
                return tk0Var;
            }
        }
        return pu4.a;
    }
}

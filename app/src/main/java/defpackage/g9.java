package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g9 extends Handler {
    public final /* synthetic */ int a = 0;
    public WeakReference b;

    public /* synthetic */ g9() {
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ef2 ef2Var;
        li2 li2Var;
        gf2 gf2Var;
        qf2 qf2Var;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i == -3 || i == -2 || i == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.b.get(), message.what);
                    break;
                } else if (i == 1) {
                    ((DialogInterface) message.obj).dismiss();
                    break;
                }
                break;
            default:
                si3 si3Var = (si3) this.b.get();
                if (si3Var != null) {
                    SparseArray sparseArray = si3Var.h;
                    yi3 yi3Var = si3Var.i;
                    ArrayList arrayList = yi3Var.b0;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle bundlePeekData = message.peekData();
                    int i5 = 0;
                    ti3 ti3Var = null;
                    switch (i2) {
                        case 0:
                            if (i3 == si3Var.g) {
                                si3Var.g = 0;
                                if (yi3Var.e0 == si3Var) {
                                    yi3Var.l();
                                }
                            }
                            if (((vi3) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (si3Var.f == 0 && i3 == si3Var.g && i4 >= 1) {
                                    si3Var.g = 0;
                                    si3Var.f = i4;
                                    if2 if2VarB = if2.b(bundle);
                                    if (yi3Var.e0 == si3Var) {
                                        yi3Var.g(if2VarB);
                                    }
                                    if (yi3Var.e0 == si3Var) {
                                        yi3Var.f0 = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((ti3) arrayList.get(i5)).b(yi3Var.e0);
                                            i5++;
                                        }
                                        qe2 qe2Var = yi3Var.V;
                                        if (qe2Var != null) {
                                            si3 si3Var2 = yi3Var.e0;
                                            int i6 = si3Var2.d;
                                            si3Var2.d = i6 + 1;
                                            si3Var2.b(10, i6, 0, qe2Var.a, null);
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                vi3 vi3Var = (vi3) sparseArray.get(i3);
                                if (vi3Var != null) {
                                    sparseArray.remove(i3);
                                    vi3Var.a(bundle2);
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                if (bundlePeekData != null) {
                                    bundlePeekData.getString("error");
                                }
                                Bundle bundle3 = (Bundle) obj;
                                if (((vi3) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    Objects.toString(bundle3);
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (si3Var.f != 0) {
                                    if2 if2VarB2 = if2.b(bundle4);
                                    if (yi3Var.e0 == si3Var) {
                                        yi3Var.g(if2VarB2);
                                    }
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                vi3 vi3Var2 = (vi3) sparseArray.get(i3);
                                if (!bundle5.containsKey("routeId")) {
                                    vi3Var2.getClass();
                                    Objects.toString(bundle5);
                                } else {
                                    sparseArray.remove(i3);
                                    vi3Var2.a(bundle5);
                                }
                            }
                            break;
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (si3Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    oe2 oe2Var = bundle7 != null ? new oe2(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            ef2Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            ef2Var = new ef2(bundle9 != null ? new oe2(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(ef2Var);
                                    }
                                    if (yi3Var.e0 == si3Var) {
                                        int size3 = arrayList.size();
                                        while (i5 < size3) {
                                            Object obj3 = arrayList.get(i5);
                                            i5++;
                                            ti3 ti3Var2 = (ti3) obj3;
                                            if (ti3Var2.a() == i4) {
                                                ti3Var = ti3Var2;
                                                if (ti3Var instanceof wi3) {
                                                    ((wi3) ti3Var).l(oe2Var, arrayList2);
                                                }
                                                break;
                                            }
                                        }
                                        if (ti3Var instanceof wi3) {
                                            ((wi3) ti3Var).l(oe2Var, arrayList2);
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (yi3Var.e0 == si3Var) {
                                int size4 = arrayList.size();
                                while (i5 < size4) {
                                    Object obj4 = arrayList.get(i5);
                                    i5++;
                                    ti3 ti3Var3 = (ti3) obj4;
                                    if (ti3Var3.a() == i4) {
                                        ti3Var = ti3Var3;
                                        li2Var = yi3Var.g0;
                                        if (li2Var != null && (ti3Var instanceof gf2)) {
                                            gf2Var = (gf2) ti3Var;
                                            qf2Var = (qf2) ((pr0) li2Var.S).c;
                                            if (qf2Var.u == gf2Var) {
                                                qf2Var.j(qf2Var.c(), 2);
                                            }
                                        }
                                        arrayList.remove(ti3Var);
                                        ti3Var.c();
                                        yi3Var.m();
                                        break;
                                    }
                                }
                                li2Var = yi3Var.g0;
                                if (li2Var != null) {
                                    gf2Var = (gf2) ti3Var;
                                    qf2Var = (qf2) ((pr0) li2Var.S).c;
                                    if (qf2Var.u == gf2Var) {
                                        qf2Var.j(qf2Var.c(), 2);
                                    }
                                }
                                arrayList.remove(ti3Var);
                                ti3Var.c();
                                yi3Var.m();
                            }
                            break;
                    }
                    int i8 = yi3.h0;
                }
                break;
        }
    }

    public g9(si3 si3Var) {
        this.b = new WeakReference(si3Var);
    }
}

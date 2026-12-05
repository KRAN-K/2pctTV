package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nb0 extends u02 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nb0(Object obj, int i) {
        super(2);
        this.R = i;
        this.S = obj;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9 A[LOOP:0: B:27:0x0076->B:38:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:70:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f8 A[SYNTHETIC] */
    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        Object next;
        qw2 qw2Var;
        Object next2;
        String str;
        String str2;
        switch (this.R) {
            case 0:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                xv1.f(str3, "old");
                xv1.f(str4, "new");
                j93 j93Var = j93.a;
                ClipBoxApplication clipBoxApplication = (ClipBoxApplication) this.S;
                xv1.f(clipBoxApplication, "ctx");
                j93.f.put(str3, str4);
                if (xv1.a(j93Var.d(clipBoxApplication), str3)) {
                    j93Var.x(clipBoxApplication).edit().putString("auth_token", str4).apply();
                }
                return pu4.a;
            case 1:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Number) obj2).intValue();
                xv1.f(charSequence, "$this$$receiver");
                int I = c24.I(charSequence, (char[]) this.S, iIntValue, false);
                if (I < 0) {
                    return null;
                }
                return new qw2(Integer.valueOf(I), 1);
            default:
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                xv1.f(charSequence2, "$this$$receiver");
                List list = (List) this.S;
                if (list.size() == 1) {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str5 = (String) list.get(0);
                    int iH = c24.H(charSequence2, str5, iIntValue2, false, 4);
                    if (iH < 0) {
                        qw2Var = null;
                    } else {
                        qw2Var = new qw2(Integer.valueOf(iH), str5);
                    }
                } else {
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    mv1 mv1Var = new mv1(iIntValue2, charSequence2.length(), 1);
                    boolean z = charSequence2 instanceof String;
                    int i4 = mv1Var.T;
                    int i5 = mv1Var.S;
                    if (z) {
                        if ((i4 <= 0 || iIntValue2 > i5) && (i4 >= 0 || i5 > iIntValue2)) {
                            qw2Var = null;
                        } else {
                            int i6 = iIntValue2;
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str2 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str = (String) next2;
                                    if (str != null) {
                                        qw2Var = new qw2(Integer.valueOf(i6), str);
                                    } else if (i6 != i5) {
                                        i6 += i4;
                                    } else {
                                        qw2Var = null;
                                    }
                                } while (!k24.o(0, i6, str2.length(), str2, (String) charSequence2, false));
                                str = (String) next2;
                                if (str != null) {
                                    qw2Var = new qw2(Integer.valueOf(i6), str);
                                } else if (i6 != i5) {
                                    i6 += i4;
                                } else {
                                    qw2Var = null;
                                }
                            }
                        }
                    } else if ((i4 <= 0 || iIntValue2 > i5) && (i4 >= 0 || i5 > iIntValue2)) {
                        qw2Var = null;
                    } else {
                        while (true) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    int i7 = i5;
                                    String str6 = (String) next;
                                    int i8 = i4;
                                    i = iIntValue2;
                                    i2 = i8;
                                    i3 = i7;
                                    if (!c24.R(str6, 0, charSequence2, i, str6.length(), false)) {
                                        i4 = i2;
                                        iIntValue2 = i;
                                        i5 = i3;
                                    }
                                } else {
                                    int i9 = i4;
                                    i = iIntValue2;
                                    i2 = i9;
                                    i3 = i5;
                                    next = null;
                                }
                            }
                            String str7 = (String) next;
                            if (str7 != null) {
                                qw2Var = new qw2(Integer.valueOf(i), str7);
                            } else if (i != i3) {
                                int i10 = i + i2;
                                i4 = i2;
                                iIntValue2 = i10;
                                i5 = i3;
                            } else {
                                qw2Var = null;
                            }
                        }
                    }
                }
                if (qw2Var != null) {
                    return new qw2(qw2Var.R, Integer.valueOf(((String) qw2Var.S).length()));
                }
                return null;
        }
    }
}

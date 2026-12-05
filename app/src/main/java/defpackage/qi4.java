package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qi4 implements q34, y71 {
    public static final byte[] Y = {0, 7, 8, 15};
    public static final byte[] Z = {0, 119, -120, -1};
    public static final byte[] a0 = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object R;
    public Object S;
    public Object T;
    public Object U;
    public Object V;
    public Object W;
    public Object X;

    public /* synthetic */ qi4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.U = obj4;
        this.V = obj5;
        this.W = obj6;
        this.X = obj7;
    }

    public static byte[] a(int i, int i2, j70 j70Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) j70Var.i(i2);
        }
        return bArr;
    }

    public static int[] b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = d(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                iArr[i] = d(255, (i & 1) != 0 ? 127 : 0, (i & 2) != 0 ? 127 : 0, (i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = d(63, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & 136;
                if (i2 == 0) {
                    iArr[i] = d(255, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = d(127, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = d(255, ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = d(255, ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int d(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static qi4 e(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_change_username, (ViewGroup) null, false);
        int i = R.id.cancelButton;
        LinearLayout linearLayout = (LinearLayout) bc6.a(R.id.cancelButton, viewInflate);
        if (linearLayout != null) {
            i = R.id.dialogError;
            TextView textView = (TextView) bc6.a(R.id.dialogError, viewInflate);
            if (textView != null) {
                i = R.id.dialogTitle;
                TextView textView2 = (TextView) bc6.a(R.id.dialogTitle, viewInflate);
                if (textView2 != null) {
                    i = R.id.newUsernameInput;
                    EditText editText = (EditText) bc6.a(R.id.newUsernameInput, viewInflate);
                    if (editText != null) {
                        i = R.id.saveButton;
                        LinearLayout linearLayout2 = (LinearLayout) bc6.a(R.id.saveButton, viewInflate);
                        if (linearLayout2 != null) {
                            i = R.id.saveLabel;
                            TextView textView3 = (TextView) bc6.a(R.id.saveLabel, viewInflate);
                            if (textView3 != null) {
                                return new qi4((LinearLayout) viewInflate, linearLayout, textView, textView2, editText, linearLayout2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:119:0x0203 A[LOOP:3: B:87:0x0156->B:119:0x0203, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ff A[SYNTHETIC] */
    public static void f(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        char c;
        char c2;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2;
        int i11;
        j70 j70Var = new j70(bArr, bArr.length);
        int i12 = i2;
        int i13 = i3;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (j70Var.b() != 0) {
            int i14 = 8;
            int i15 = j70Var.i(8);
            if (i15 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (i15) {
                    case 16:
                        if (i == 3) {
                            bArr2 = bArrA == null ? Z : bArrA;
                        } else if (i == 2) {
                            bArr2 = bArrA3 == null ? Y : bArrA3;
                        } else {
                            bArr2 = null;
                        }
                        boolean z3 = false;
                        while (true) {
                            int i19 = j70Var.i(2);
                            if (i19 != 0) {
                                i4 = i19;
                                i5 = 1;
                            } else {
                                if (j70Var.h()) {
                                    int i20 = j70Var.i(3) + 3;
                                    i4 = j70Var.i(2);
                                    i5 = i20;
                                } else {
                                    if (j70Var.h()) {
                                        i5 = 1;
                                        c = '\b';
                                        c2 = 4;
                                    } else {
                                        int i21 = j70Var.i(2);
                                        if (i21 == 0) {
                                            c = '\b';
                                            c2 = 4;
                                            z3 = true;
                                        } else if (i21 == 1) {
                                            c = '\b';
                                            c2 = 4;
                                            i5 = 2;
                                        } else if (i21 == 2) {
                                            c = '\b';
                                            c2 = 4;
                                            i5 = j70Var.i(4) + 12;
                                            i4 = j70Var.i(2);
                                            z3 = z3;
                                        } else if (i21 != 3) {
                                            z3 = z3;
                                            c = '\b';
                                            c2 = 4;
                                        } else {
                                            c = '\b';
                                            int i22 = j70Var.i(8) + 29;
                                            i4 = j70Var.i(2);
                                            z3 = z3;
                                            i5 = i22;
                                            c2 = 4;
                                        }
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    i4 = 0;
                                }
                                if (i5 == 0 && paint != null) {
                                    if (bArr2 != 0) {
                                        i4 = bArr2[i4];
                                    }
                                    paint.setColor(iArr[i4]);
                                    canvas.drawRect(i12, i13, i12 + i5, i13 + 1, paint);
                                }
                                i12 += i5;
                                if (z3) {
                                    j70Var.c();
                                } else {
                                    paint = paint;
                                    z3 = z3;
                                }
                            }
                            c = '\b';
                            c2 = 4;
                            if (i5 == 0) {
                            }
                            i12 += i5;
                            if (z3) {
                                j70Var.c();
                            } else {
                                paint = paint;
                                z3 = z3;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr3 = i == 3 ? bArrA2 == null ? a0 : bArrA2 : null;
                        boolean z4 = false;
                        while (true) {
                            int i23 = j70Var.i(i18);
                            if (i23 != 0) {
                                z = z4;
                                i8 = i23;
                                i6 = 1;
                            } else if (j70Var.h()) {
                                if (j70Var.h()) {
                                    int i24 = j70Var.i(i17);
                                    if (i24 == 0) {
                                        z = z4;
                                        i6 = 1;
                                    } else if (i24 != 1) {
                                        if (i24 == i17) {
                                            i6 = j70Var.i(i18) + 9;
                                            i7 = j70Var.i(i18);
                                        } else if (i24 != i16) {
                                            z = z4;
                                            i6 = 0;
                                        } else {
                                            i6 = j70Var.i(i14) + 25;
                                            i7 = j70Var.i(i18);
                                        }
                                        i8 = i7;
                                    } else {
                                        z = z4;
                                        i6 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i6 = j70Var.i(i17) + 4;
                                    i8 = j70Var.i(i18);
                                }
                                z = z4;
                            } else {
                                int i25 = j70Var.i(i16);
                                if (i25 != 0) {
                                    i6 = i25 + 2;
                                    z = z4;
                                } else {
                                    z = true;
                                    i6 = 0;
                                }
                                i8 = 0;
                            }
                            if (i6 == 0 || paint == 0) {
                                i9 = i16;
                                i10 = i17;
                            } else {
                                if (bArr3 != 0) {
                                    i8 = bArr3[i8];
                                }
                                paint.setColor(iArr[i8]);
                                i9 = i16;
                                i10 = 2;
                                canvas.drawRect(i12, i13, i12 + i6, i13 + 1, paint);
                            }
                            i12 += i6;
                            if (z) {
                                j70Var.c();
                            } else {
                                z4 = z;
                                i16 = i9;
                                i17 = i10;
                                i18 = 4;
                                i14 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        boolean z5 = false;
                        while (true) {
                            int i26 = j70Var.i(8);
                            if (i26 != 0) {
                                z2 = z5;
                                i11 = 1;
                            } else if (j70Var.h()) {
                                z2 = z5;
                                i11 = j70Var.i(7);
                                i26 = j70Var.i(8);
                            } else {
                                int i27 = j70Var.i(7);
                                if (i27 != 0) {
                                    z2 = z5;
                                    i11 = i27;
                                    i26 = 0;
                                } else {
                                    z2 = true;
                                    i26 = 0;
                                    i11 = 0;
                                }
                            }
                            if (i11 != 0 && paint != 0) {
                                paint.setColor(iArr[i26]);
                                canvas.drawRect(i12, i13, i12 + i11, i13 + 1, paint);
                            }
                            i12 += i11;
                            if (!z2) {
                                z5 = z2;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (i15) {
                            case 32:
                                bArrA3 = a(4, 4, j70Var);
                                break;
                            case 33:
                                bArrA = a(4, 8, j70Var);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, j70Var);
                                break;
                        }
                        break;
                }
            } else {
                i13 += 2;
                i12 = i2;
            }
        }
    }

    public static uz0 g(j70 j70Var, int i) {
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 8;
        int i8 = j70Var.i(8);
        j70Var.t(8);
        int i9 = 2;
        int i10 = i - 2;
        int i11 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrB = b();
        int[] iArrC = c();
        while (i10 > 0) {
            int i12 = j70Var.i(i7);
            int i13 = j70Var.i(i7);
            if ((i13 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (i13 & 64) != 0 ? iArrB : iArrC;
            }
            if ((i13 & 1) != 0) {
                i5 = j70Var.i(i7);
                i6 = j70Var.i(i7);
                i2 = j70Var.i(i7);
                i4 = j70Var.i(i7);
                i3 = i10 - 6;
            } else {
                int i14 = j70Var.i(6) << i9;
                int i15 = j70Var.i(4) << 4;
                i2 = j70Var.i(4) << 4;
                i3 = i10 - 4;
                i4 = j70Var.i(i9) << 6;
                i5 = i14;
                i6 = i15;
            }
            if (i5 == 0) {
                i6 = i11;
                i2 = i6;
                i4 = 255;
            }
            double d = i5;
            double d2 = i6 - 128;
            double d3 = i2 - 128;
            iArr[i12] = d((byte) (255 - (i4 & 255)), lw4.h((int) ((1.402d * d2) + d), 0, 255), lw4.h((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), lw4.h((int) ((d3 * 1.772d) + d), 0, 255));
            i10 = i3;
            i11 = 0;
            i8 = i8;
            iArrC = iArrC;
            i7 = 8;
            i9 = 2;
        }
        return new uz0(i8, iArr2, iArrB, iArrC);
    }

    public static wz0 i(j70 j70Var) {
        byte[] bArr;
        int i = j70Var.i(16);
        j70Var.t(4);
        int i2 = j70Var.i(2);
        boolean zH = j70Var.h();
        j70Var.t(1);
        byte[] bArr2 = lw4.f;
        if (i2 != 1) {
            if (i2 == 0) {
                int i3 = j70Var.i(16);
                int i4 = j70Var.i(16);
                if (i3 > 0) {
                    bArr2 = new byte[i3];
                    j70Var.l(i3, bArr2);
                }
                if (i4 > 0) {
                    bArr = new byte[i4];
                    j70Var.l(i4, bArr);
                }
            }
            return new wz0(i, zH, bArr2, bArr);
        }
        j70Var.t(j70Var.i(8) * 16);
        bArr = bArr2;
        return new wz0(i, zH, bArr2, bArr);
    }

    @Override // defpackage.fd3
    public Object get() {
        return new nv4((Context) ((fd3) this.R).get(), (al2) ((fd3) this.S).get(), (p51) ((fd3) this.T).get(), (ah2) ((l65) this.U).get(), (Executor) ((fd3) this.V).get(), (a74) ((fd3) this.W).get(), new s14(10), new t14(5), (hb0) ((fd3) this.X).get());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:103:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:106:0x030e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0314  */
    /* JADX WARN: Code duplicated, block: B:110:0x0317  */
    /* JADX WARN: Code duplicated, block: B:111:0x031a  */
    /* JADX WARN: Code duplicated, block: B:113:0x033e  */
    /* JADX WARN: Code duplicated, block: B:117:0x036a  */
    /* JADX WARN: Code duplicated, block: B:119:0x036f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0377  */
    /* JADX WARN: Code duplicated, block: B:122:0x037a  */
    /* JADX WARN: Code duplicated, block: B:123:0x0381  */
    /* JADX WARN: Code duplicated, block: B:125:0x039e  */
    /* JADX WARN: Code duplicated, block: B:86:0x026e  */
    /* JADX WARN: Code duplicated, block: B:94:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:99:0x02f1  */
    @Override // defpackage.q34
    public void q(byte[] bArr, int i, int i2, p34 p34Var, ri0 ri0Var) {
        int i3;
        ArrayList arrayList;
        SparseArray sparseArray;
        int i4;
        kl0 kl0Var;
        yz0 yz0Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        uz0 uz0Var;
        SparseArray sparseArray2;
        int i11;
        yz0 yz0Var2;
        int i12;
        int i13;
        char c;
        char c2;
        int i14;
        int i15;
        char c3;
        int i16;
        int iKeyAt;
        zz0 zz0Var;
        wz0 wz0Var;
        wz0 wz0Var2;
        yz0 yz0Var3;
        int i17;
        int i18;
        int i19;
        Paint paint;
        int i20;
        int[] iArr;
        yz0 yz0Var4;
        int i21;
        int i22;
        int i23;
        int i24;
        j70 j70Var = new j70(bArr, i + i2);
        j70Var.q(i);
        Paint paint2 = (Paint) this.S;
        Canvas canvas = (Canvas) this.T;
        a01 a01Var = (a01) this.W;
        while (j70Var.b() >= 48 && j70Var.i(8) == 15) {
            int i25 = j70Var.i(8);
            int i26 = 16;
            int i27 = j70Var.i(16);
            int i28 = j70Var.i(16);
            int iF = j70Var.f() + i28;
            if (i28 * 8 > j70Var.b()) {
                qi5.g("Data field length exceeds limit");
                j70Var.t(j70Var.b());
            } else {
                int i29 = 4;
                switch (i25) {
                    case 16:
                        if (i27 == a01Var.a) {
                            lt2 lt2Var = a01Var.i;
                            int i30 = 8;
                            j70Var.i(8);
                            int i31 = j70Var.i(4);
                            int i32 = j70Var.i(2);
                            j70Var.t(2);
                            int i33 = i28 - 2;
                            SparseArray sparseArray3 = new SparseArray();
                            while (i33 > 0) {
                                int i34 = j70Var.i(i30);
                                j70Var.t(i30);
                                i33 -= 6;
                                sparseArray3.put(i34, new xz0(j70Var.i(16), j70Var.i(16)));
                                i30 = 8;
                            }
                            lt2 lt2Var2 = new lt2(i31, i32, sparseArray3);
                            if (i32 != 0) {
                                a01Var.i = lt2Var2;
                                a01Var.c.clear();
                                a01Var.d.clear();
                                a01Var.e.clear();
                            } else if (lt2Var != null && lt2Var.S != i31) {
                                a01Var.i = lt2Var2;
                            }
                        }
                        break;
                    case 17:
                        lt2 lt2Var3 = a01Var.i;
                        SparseArray sparseArray4 = a01Var.c;
                        if (i27 == a01Var.a && lt2Var3 != null) {
                            int i35 = j70Var.i(8);
                            j70Var.t(4);
                            boolean zH = j70Var.h();
                            j70Var.t(3);
                            int i36 = j70Var.i(16);
                            int i37 = j70Var.i(16);
                            j70Var.i(3);
                            int i38 = j70Var.i(3);
                            j70Var.t(2);
                            int i39 = j70Var.i(8);
                            int i40 = j70Var.i(8);
                            int i41 = j70Var.i(4);
                            int i42 = j70Var.i(2);
                            j70Var.t(2);
                            int i43 = i28 - 10;
                            SparseArray sparseArray5 = new SparseArray();
                            while (i43 > 0) {
                                int i44 = j70Var.i(i26);
                                int i45 = j70Var.i(2);
                                j70Var.i(2);
                                int i46 = j70Var.i(12);
                                j70Var.t(i29);
                                int i47 = j70Var.i(12);
                                int i48 = i43 - 6;
                                if (i45 == 1 || i45 == 2) {
                                    j70Var.i(8);
                                    j70Var.i(8);
                                    i43 -= 8;
                                } else {
                                    i43 = i48;
                                }
                                sparseArray5.put(i44, new zz0(i46, i47));
                                i29 = 4;
                                i26 = 16;
                            }
                            yz0 yz0Var5 = new yz0(i35, zH, i36, i37, i38, i39, i40, i41, i42, sparseArray5);
                            if (lt2Var3.T == 0 && (yz0Var4 = (yz0) sparseArray4.get(i35)) != null) {
                                SparseArray sparseArray6 = yz0Var4.j;
                                for (int i49 = 0; i49 < sparseArray6.size(); i49++) {
                                    yz0Var5.j.put(sparseArray6.keyAt(i49), (zz0) sparseArray6.valueAt(i49));
                                }
                            }
                            sparseArray4.put(yz0Var5.a, yz0Var5);
                        }
                        break;
                    case 18:
                        if (i27 == a01Var.a) {
                            uz0 uz0VarG = g(j70Var, i28);
                            a01Var.d.put(uz0VarG.a, uz0VarG);
                        } else if (i27 == a01Var.b) {
                            uz0 uz0VarG2 = g(j70Var, i28);
                            a01Var.f.put(uz0VarG2.a, uz0VarG2);
                        }
                        break;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        if (i27 == a01Var.a) {
                            wz0 wz0VarI = i(j70Var);
                            a01Var.e.put(wz0VarI.a, wz0VarI);
                        } else if (i27 == a01Var.b) {
                            wz0 wz0VarI2 = i(j70Var);
                            a01Var.g.put(wz0VarI2.a, wz0VarI2);
                        }
                        break;
                    case 20:
                        if (i27 == a01Var.a) {
                            j70Var.t(4);
                            boolean zH2 = j70Var.h();
                            j70Var.t(3);
                            int i50 = j70Var.i(16);
                            int i51 = j70Var.i(16);
                            if (zH2) {
                                int i52 = j70Var.i(16);
                                i21 = j70Var.i(16);
                                i24 = j70Var.i(16);
                                i22 = j70Var.i(16);
                                i23 = i52;
                            } else {
                                i21 = i50;
                                i22 = i51;
                                i23 = 0;
                                i24 = 0;
                            }
                            a01Var.h = new vz0(i50, i51, i23, i21, i24, i22);
                        }
                        break;
                }
                j70Var.u(iF - j70Var.f());
            }
        }
        lt2 lt2Var4 = a01Var.i;
        if (lt2Var4 == null) {
            qt1 qt1Var = st1.S;
            kl0Var = new kl0(-9223372036854775807L, -9223372036854775807L, dj3.V);
        } else {
            vz0 vz0Var = a01Var.h;
            if (vz0Var == null) {
                vz0Var = (vz0) this.U;
            }
            Bitmap bitmap = (Bitmap) this.X;
            if (bitmap != null) {
                i3 = 1;
                if (vz0Var.a + 1 != bitmap.getWidth() || vz0Var.b + 1 != ((Bitmap) this.X).getHeight()) {
                }
                arrayList = new ArrayList();
                sparseArray = (SparseArray) lt2Var4.U;
                i4 = 0;
                while (i4 < sparseArray.size()) {
                    canvas.save();
                    xz0 xz0Var = (xz0) sparseArray.valueAt(i4);
                    yz0Var = (yz0) a01Var.c.get(sparseArray.keyAt(i4));
                    i5 = xz0Var.a + vz0Var.c;
                    i6 = xz0Var.b + vz0Var.e;
                    i7 = yz0Var.c;
                    int i53 = yz0Var.f;
                    i8 = yz0Var.d;
                    i9 = i5 + i7;
                    i10 = i6 + i8;
                    SparseArray sparseArray7 = sparseArray;
                    canvas.clipRect(i5, i6, Math.min(i9, vz0Var.d), Math.min(i10, vz0Var.f));
                    uz0Var = (uz0) a01Var.d.get(i53);
                    if (uz0Var == null && (uz0Var = (uz0) a01Var.f.get(i53)) == null) {
                        uz0Var = (uz0) this.V;
                    }
                    sparseArray2 = yz0Var.j;
                    vz0 vz0Var2 = vz0Var;
                    i11 = 0;
                    while (i11 < sparseArray2.size()) {
                        iKeyAt = sparseArray2.keyAt(i11);
                        int i54 = i4;
                        zz0Var = (zz0) sparseArray2.valueAt(i11);
                        SparseArray sparseArray8 = sparseArray2;
                        wz0Var = (wz0) a01Var.e.get(iKeyAt);
                        if (wz0Var == null) {
                            wz0Var = (wz0) a01Var.g.get(iKeyAt);
                        }
                        wz0Var2 = wz0Var;
                        if (wz0Var2 != null) {
                            if (wz0Var2.b) {
                                paint = null;
                            } else {
                                paint = (Paint) this.R;
                            }
                            int i55 = i5;
                            i20 = yz0Var.e;
                            int i56 = i55 + zz0Var.a;
                            int i57 = zz0Var.b + i6;
                            if (i20 == 3) {
                                iArr = uz0Var.d;
                            } else if (i20 == 2) {
                                iArr = uz0Var.c;
                            } else {
                                iArr = uz0Var.b;
                            }
                            int i58 = i8;
                            Paint paint3 = paint;
                            yz0 yz0Var6 = yz0Var;
                            int[] iArr2 = iArr;
                            yz0Var3 = yz0Var6;
                            i17 = i55;
                            i18 = i11;
                            i19 = i58;
                            f(wz0Var2.c, iArr2, i20, i56, i57, paint3, canvas);
                            f(wz0Var2.d, iArr2, i20, i56, i57 + 1, paint3, canvas);
                        } else {
                            yz0Var3 = yz0Var;
                            i17 = i5;
                            i18 = i11;
                            i19 = i8;
                        }
                        i11 = i18 + 1;
                        yz0Var = yz0Var3;
                        i5 = i17;
                        sparseArray2 = sparseArray8;
                        i4 = i54;
                        a01Var = a01Var;
                        i7 = i7;
                        i8 = i19;
                    }
                    a01 a01Var2 = a01Var;
                    int i59 = i4;
                    yz0Var2 = yz0Var;
                    i12 = i5;
                    int i60 = i7;
                    int i61 = i8;
                    if (yz0Var2.b) {
                        i15 = yz0Var2.e;
                        if (i15 == 3) {
                            i16 = uz0Var.d[yz0Var2.g];
                            c3 = 2;
                        } else {
                            c3 = 2;
                            if (i15 == 2) {
                                i16 = uz0Var.c[yz0Var2.h];
                            } else {
                                i16 = uz0Var.b[yz0Var2.i];
                            }
                        }
                        paint2.setColor(i16);
                        i13 = i12;
                        c2 = c3;
                        i14 = 0;
                        c = 3;
                        canvas.drawRect(i13, i6, i9, i10, paint2);
                    } else {
                        i13 = i12;
                        c = 3;
                        c2 = 2;
                        i14 = 0;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) this.X, i13, i6, i60, i61);
                    float f = vz0Var2.a;
                    float f2 = i6;
                    float f3 = vz0Var2.b;
                    arrayList.add(new fl0(null, null, null, bitmapCreateBitmap, f2 / f3, 0, 0, i13 / f, 0, Integer.MIN_VALUE, -3.4028235E38f, i60 / f, i61 / f3, false, -16777216, Integer.MIN_VALUE, 0.0f));
                    canvas.drawColor(i14, PorterDuff.Mode.CLEAR);
                    canvas.restore();
                    i4 = i59 + 1;
                    vz0Var = vz0Var2;
                    arrayList = arrayList;
                    sparseArray = sparseArray7;
                    a01Var = a01Var2;
                }
                kl0Var = new kl0(-9223372036854775807L, -9223372036854775807L, arrayList);
            } else {
                i3 = 1;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(vz0Var.a + i3, vz0Var.b + i3, Bitmap.Config.ARGB_8888);
            this.X = bitmapCreateBitmap2;
            canvas.setBitmap(bitmapCreateBitmap2);
            arrayList = new ArrayList();
            sparseArray = (SparseArray) lt2Var4.U;
            i4 = 0;
            while (i4 < sparseArray.size()) {
                canvas.save();
                xz0 xz0Var2 = (xz0) sparseArray.valueAt(i4);
                yz0Var = (yz0) a01Var.c.get(sparseArray.keyAt(i4));
                i5 = xz0Var2.a + vz0Var.c;
                i6 = xz0Var2.b + vz0Var.e;
                i7 = yz0Var.c;
                int i510 = yz0Var.f;
                i8 = yz0Var.d;
                i9 = i5 + i7;
                i10 = i6 + i8;
                SparseArray sparseArray9 = sparseArray;
                canvas.clipRect(i5, i6, Math.min(i9, vz0Var.d), Math.min(i10, vz0Var.f));
                uz0Var = (uz0) a01Var.d.get(i510);
                if (uz0Var == null) {
                    uz0Var = (uz0) this.V;
                }
                sparseArray2 = yz0Var.j;
                vz0 vz0Var3 = vz0Var;
                i11 = 0;
                while (i11 < sparseArray2.size()) {
                    iKeyAt = sparseArray2.keyAt(i11);
                    int i511 = i4;
                    zz0Var = (zz0) sparseArray2.valueAt(i11);
                    SparseArray sparseArray10 = sparseArray2;
                    wz0Var = (wz0) a01Var.e.get(iKeyAt);
                    if (wz0Var == null) {
                        wz0Var = (wz0) a01Var.g.get(iKeyAt);
                    }
                    wz0Var2 = wz0Var;
                    if (wz0Var2 != null) {
                        if (wz0Var2.b) {
                            paint = null;
                        } else {
                            paint = (Paint) this.R;
                        }
                        int i512 = i5;
                        i20 = yz0Var.e;
                        int i513 = i512 + zz0Var.a;
                        int i514 = zz0Var.b + i6;
                        if (i20 == 3) {
                            iArr = uz0Var.d;
                        } else if (i20 == 2) {
                            iArr = uz0Var.c;
                        } else {
                            iArr = uz0Var.b;
                        }
                        int i515 = i8;
                        Paint paint4 = paint;
                        yz0 yz0Var7 = yz0Var;
                        int[] iArr3 = iArr;
                        yz0Var3 = yz0Var7;
                        i17 = i512;
                        i18 = i11;
                        i19 = i515;
                        f(wz0Var2.c, iArr3, i20, i513, i514, paint4, canvas);
                        f(wz0Var2.d, iArr3, i20, i513, i514 + 1, paint4, canvas);
                    } else {
                        yz0Var3 = yz0Var;
                        i17 = i5;
                        i18 = i11;
                        i19 = i8;
                    }
                    i11 = i18 + 1;
                    yz0Var = yz0Var3;
                    i5 = i17;
                    sparseArray2 = sparseArray10;
                    i4 = i511;
                    a01Var = a01Var;
                    i7 = i7;
                    i8 = i19;
                }
                a01 a01Var3 = a01Var;
                int i516 = i4;
                yz0Var2 = yz0Var;
                i12 = i5;
                int i62 = i7;
                int i63 = i8;
                if (yz0Var2.b) {
                    i15 = yz0Var2.e;
                    if (i15 == 3) {
                        i16 = uz0Var.d[yz0Var2.g];
                        c3 = 2;
                    } else {
                        c3 = 2;
                        if (i15 == 2) {
                            i16 = uz0Var.c[yz0Var2.h];
                        } else {
                            i16 = uz0Var.b[yz0Var2.i];
                        }
                    }
                    paint2.setColor(i16);
                    i13 = i12;
                    c2 = c3;
                    i14 = 0;
                    c = 3;
                    canvas.drawRect(i13, i6, i9, i10, paint2);
                } else {
                    i13 = i12;
                    c = 3;
                    c2 = 2;
                    i14 = 0;
                }
                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap((Bitmap) this.X, i13, i6, i62, i63);
                float f4 = vz0Var3.a;
                float f5 = i6;
                float f6 = vz0Var3.b;
                arrayList.add(new fl0(null, null, null, bitmapCreateBitmap3, f5 / f6, 0, 0, i13 / f4, 0, Integer.MIN_VALUE, -3.4028235E38f, i62 / f4, i63 / f6, false, -16777216, Integer.MIN_VALUE, 0.0f));
                canvas.drawColor(i14, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i4 = i516 + 1;
                vz0Var = vz0Var3;
                arrayList = arrayList;
                sparseArray = sparseArray9;
                a01Var = a01Var3;
            }
            kl0Var = new kl0(-9223372036854775807L, -9223372036854775807L, arrayList);
        }
        ri0Var.accept(kl0Var);
    }

    @Override // defpackage.q34
    public void reset() {
        a01 a01Var = (a01) this.W;
        a01Var.c.clear();
        a01Var.d.clear();
        a01Var.e.clear();
        a01Var.f.clear();
        a01Var.g.clear();
        a01Var.h = null;
        a01Var.i = null;
    }

    @Override // defpackage.q34
    public int s() {
        return 2;
    }
}

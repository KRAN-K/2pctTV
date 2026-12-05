package defpackage;

import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.Rating;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import com.google.android.material.navigation.NavigationView;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.clipbox.player.R;
import org.clipbox.player.ui.AboutActivity;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.SettingsActivity;
import org.clipbox.player.ui.SupportActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b11 implements uq2, z71, i5, kh, xj0, yr3, fg1, rz, l92, zy4, xj2, sz, gt2, hz4, qk3, y71, km0 {
    public final /* synthetic */ int R;
    public Object S;

    public /* synthetic */ b11(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x029c  */
    /* JADX WARN: Multi-variable type inference failed */
    public void A(int i, int i2, v71 v71Var) throws nx2 {
        int i3;
        int i4;
        int i5;
        long j;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ja2 ja2Var = (ja2) this.S;
        uw4 uw4Var = ja2Var.b;
        SparseArray sparseArray = ja2Var.c;
        jx2 jx2Var = ja2Var.k;
        jx2 jx2Var2 = ja2Var.i;
        int i11 = 1;
        int i12 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (ja2Var.I != 2) {
                    return;
                }
                ia2 ia2Var = (ia2) sparseArray.get(ja2Var.O);
                int i13 = ja2Var.R;
                jx2 jx2Var3 = ja2Var.p;
                if (i13 != 4 || !"V_VP9".equals(ia2Var.b)) {
                    v71Var.s(i2);
                    return;
                } else {
                    jx2Var3.D(i2);
                    v71Var.readFully(jx2Var3.a, 0, i2);
                    return;
                }
            }
            if (i == 16877) {
                ja2Var.c(i);
                ia2 ia2Var2 = ja2Var.w;
                int i14 = ia2Var2.g;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    v71Var.s(i2);
                    return;
                }
                byte[] bArr = new byte[i2];
                ia2Var2.O = bArr;
                v71Var.readFully(bArr, 0, i2);
                return;
            }
            if (i == 16981) {
                ja2Var.c(i);
                byte[] bArr2 = new byte[i2];
                ja2Var.w.i = bArr2;
                v71Var.readFully(bArr2, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr3 = new byte[i2];
                v71Var.readFully(bArr3, 0, i2);
                ja2Var.c(i);
                ja2Var.w.j = new cj4(1, bArr3, 0, 0);
                return;
            }
            if (i == 21419) {
                Arrays.fill(jx2Var.a, (byte) 0);
                v71Var.readFully(jx2Var.a, 4 - i2, i2);
                jx2Var.G(0);
                ja2Var.y = (int) jx2Var.w();
                return;
            }
            if (i == 25506) {
                ja2Var.c(i);
                byte[] bArr4 = new byte[i2];
                ja2Var.w.k = bArr4;
                v71Var.readFully(bArr4, 0, i2);
                return;
            }
            if (i != 30322) {
                throw nx2.a(null, "Unexpected id: " + i);
            }
            ja2Var.c(i);
            byte[] bArr5 = new byte[i2];
            ja2Var.w.w = bArr5;
            v71Var.readFully(bArr5, 0, i2);
            return;
        }
        if (ja2Var.I == 0) {
            ja2Var.O = (int) uw4Var.e(v71Var, false, true, 8);
            ja2Var.P = uw4Var.d;
            ja2Var.K = -9223372036854775807L;
            ja2Var.I = 1;
            jx2Var2.D(0);
        }
        ia2 ia2Var3 = (ia2) sparseArray.get(ja2Var.O);
        if (ia2Var3 == null) {
            v71Var.s(i2 - ja2Var.P);
            ja2Var.I = 0;
            return;
        }
        ia2Var3.Y.getClass();
        if (ja2Var.I == 1) {
            ja2Var.j(v71Var, 3);
            int i15 = (jx2Var2.a[2] & 6) >> 1;
            int i16 = 255;
            if (i15 == 0) {
                ja2Var.M = 1;
                int[] iArr = ja2Var.N;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                ja2Var.N = iArr;
                iArr[0] = (i2 - ja2Var.P) - 3;
            } else {
                ja2Var.j(v71Var, 4);
                int i17 = (jx2Var2.a[3] & 255) + 1;
                ja2Var.M = i17;
                int[] iArr2 = ja2Var.N;
                if (iArr2 == null) {
                    iArr2 = new int[i17];
                } else if (iArr2.length < i17) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i17)];
                }
                ja2Var.N = iArr2;
                if (i15 == 2) {
                    int i18 = (i2 - ja2Var.P) - 4;
                    int i19 = ja2Var.M;
                    Arrays.fill(iArr2, 0, i19, i18 / i19);
                } else {
                    if (i15 == 1) {
                        int i20 = 0;
                        int i21 = 0;
                        int i22 = 4;
                        while (true) {
                            i7 = ja2Var.M - 1;
                            if (i20 >= i7) {
                                break;
                            }
                            ja2Var.N[i20] = 0;
                            while (true) {
                                i8 = i22 + 1;
                                ja2Var.j(v71Var, i8);
                                int i23 = jx2Var2.a[i22] & 255;
                                int[] iArr3 = ja2Var.N;
                                i9 = iArr3[i20] + i23;
                                iArr3[i20] = i9;
                                if (i23 != 255) {
                                    break;
                                } else {
                                    i22 = i8;
                                }
                            }
                            i21 += i9;
                            i20++;
                            i22 = i8;
                        }
                        ja2Var.N[i7] = ((i2 - ja2Var.P) - i22) - i21;
                    } else {
                        if (i15 != 3) {
                            throw nx2.a(null, "Unexpected lacing value: " + i15);
                        }
                        int i24 = 0;
                        int i25 = 0;
                        int i26 = 4;
                        while (true) {
                            int i27 = ja2Var.M - i11;
                            if (i24 >= i27) {
                                i3 = i11;
                                i4 = i12;
                                ja2Var.N[i27] = ((i2 - ja2Var.P) - i26) - i25;
                                break;
                            }
                            ja2Var.N[i24] = i12;
                            int i28 = i26 + 1;
                            ja2Var.j(v71Var, i28);
                            if (jx2Var2.a[i26] == 0) {
                                throw nx2.a(null, "No valid varint length mask found");
                            }
                            int i29 = i11;
                            int i30 = i12;
                            while (true) {
                                if (i30 >= 8) {
                                    i5 = i12;
                                    j = 0;
                                    i6 = i28;
                                    break;
                                }
                                int i31 = i29 << (7 - i30);
                                i5 = i12;
                                if ((jx2Var2.a[i26] & i31) != 0) {
                                    i6 = i28 + i30;
                                    ja2Var.j(v71Var, i6);
                                    j = jx2Var2.a[i26] & i16 & (~i31);
                                    while (i28 < i6) {
                                        j = (j << 8) | ((long) (jx2Var2.a[i28] & i16));
                                        i28++;
                                        i16 = 255;
                                    }
                                    if (i24 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i30 * 7) + 6)) - 1;
                                    break;
                                }
                                i30++;
                                i12 = i5;
                                i16 = 255;
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                throw nx2.a(null, "EBML lacing sample size out of range.");
                            }
                            int i32 = (int) j;
                            int[] iArr4 = ja2Var.N;
                            if (i24 != 0) {
                                i32 += iArr4[i24 - 1];
                            }
                            iArr4[i24] = i32;
                            i25 += i32;
                            i24++;
                            i26 = i6;
                            i11 = i29;
                            i12 = i5;
                            i16 = 255;
                        }
                    }
                    byte[] bArr6 = jx2Var2.a;
                    ja2Var.J = ja2Var.m((bArr6[i3] & 255) | (bArr6[i4] << 8)) + ja2Var.D;
                    if (ia2Var3.d != 2 || (i == 163 && (jx2Var2.a[2] & 128) == 128)) {
                        i10 = i3;
                    } else {
                        i10 = i4;
                    }
                    ja2Var.Q = i10;
                    ja2Var.I = 2;
                    ja2Var.L = i4;
                }
            }
            i3 = 1;
            i4 = 0;
            byte[] bArr7 = jx2Var2.a;
            ja2Var.J = ja2Var.m((bArr7[i3] & 255) | (bArr7[i4] << 8)) + ja2Var.D;
            if (ia2Var3.d != 2) {
                i10 = i3;
            } else {
                i10 = i3;
            }
            ja2Var.Q = i10;
            ja2Var.I = 2;
            ja2Var.L = i4;
        } else {
            i3 = 1;
        }
        if (i == 163) {
            while (true) {
                int i33 = ja2Var.L;
                if (i33 >= ja2Var.M) {
                    ja2Var.I = 0;
                    return;
                }
                ja2Var.e(ia2Var3, ((long) ((ja2Var.L * ia2Var3.e) / 1000)) + ja2Var.J, ja2Var.Q, ja2Var.n(v71Var, ia2Var3, ja2Var.N[i33], false), 0);
                ja2Var.L++;
            }
        } else {
            while (true) {
                int i34 = ja2Var.L;
                if (i34 >= ja2Var.M) {
                    return;
                }
                int[] iArr5 = ja2Var.N;
                boolean z = i3;
                iArr5[i34] = ja2Var.n(v71Var, ia2Var3, iArr5[i34], z);
                ja2Var.L += z ? 1 : 0;
            }
        }
    }

    @Override // defpackage.km0
    public long B(long j, long j2) {
        return 1L;
    }

    public void C(int i, long j) throws nx2 {
        ja2 ja2Var = (ja2) this.S;
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw nx2.a(null, "ContentEncodingOrder " + j + " not supported");
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw nx2.a(null, "ContentEncodingScope " + j + " not supported");
        }
        switch (i) {
            case 131:
                ja2Var.c(i);
                ja2Var.w.d = (int) j;
                return;
            case 136:
                ja2Var.c(i);
                ja2Var.w.W = j == 1;
                return;
            case 155:
                ja2Var.K = ja2Var.m(j);
                return;
            case 159:
                ja2Var.c(i);
                ja2Var.w.P = (int) j;
                return;
            case 176:
                ja2Var.c(i);
                ja2Var.w.m = (int) j;
                return;
            case 179:
                ja2Var.a(i);
                ja2Var.E.e(ja2Var.m(j));
                return;
            case 186:
                ja2Var.c(i);
                ja2Var.w.n = (int) j;
                return;
            case 215:
                ja2Var.c(i);
                ja2Var.w.c = (int) j;
                return;
            case 231:
                ja2Var.D = ja2Var.m(j);
                return;
            case 238:
                ja2Var.R = (int) j;
                return;
            case 241:
                if (ja2Var.G) {
                    return;
                }
                ja2Var.a(i);
                ja2Var.F.e(j);
                ja2Var.G = true;
                return;
            case 251:
                ja2Var.S = true;
                return;
            case 16871:
                ja2Var.c(i);
                ja2Var.w.g = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw nx2.a(null, "ContentCompAlgo " + j + " not supported");
            case 17029:
                if (j < 1 || j > 2) {
                    throw nx2.a(null, "DocTypeReadVersion " + j + " not supported");
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw nx2.a(null, "EBMLReadVersion " + j + " not supported");
            case 18401:
                if (j == 5) {
                    return;
                }
                throw nx2.a(null, "ContentEncAlgo " + j + " not supported");
            case 18408:
                if (j == 1) {
                    return;
                }
                throw nx2.a(null, "AESSettingsCipherMode " + j + " not supported");
            case 21420:
                ja2Var.z = j + ja2Var.s;
                return;
            case 21432:
                int i2 = (int) j;
                ja2Var.c(i);
                if (i2 == 0) {
                    ja2Var.w.x = 0;
                    return;
                }
                if (i2 == 1) {
                    ja2Var.w.x = 2;
                    return;
                } else if (i2 == 3) {
                    ja2Var.w.x = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    ja2Var.w.x = 3;
                    return;
                }
            case 21680:
                ja2Var.c(i);
                ja2Var.w.p = (int) j;
                return;
            case 21682:
                ja2Var.c(i);
                ja2Var.w.r = (int) j;
                return;
            case 21690:
                ja2Var.c(i);
                ja2Var.w.q = (int) j;
                return;
            case 21930:
                ja2Var.c(i);
                ja2Var.w.V = j == 1;
                return;
            case 21938:
                ja2Var.c(i);
                ia2 ia2Var = ja2Var.w;
                ia2Var.y = true;
                ia2Var.o = (int) j;
                return;
            case 21998:
                ja2Var.c(i);
                ja2Var.w.f = (int) j;
                return;
            case 22186:
                ja2Var.c(i);
                ja2Var.w.S = j;
                return;
            case 22203:
                ja2Var.c(i);
                ja2Var.w.T = j;
                return;
            case 25188:
                ja2Var.c(i);
                ja2Var.w.Q = (int) j;
                return;
            case 30114:
                ja2Var.T = j;
                return;
            case 30321:
                ja2Var.c(i);
                int i3 = (int) j;
                if (i3 == 0) {
                    ja2Var.w.s = 0;
                    return;
                }
                if (i3 == 1) {
                    ja2Var.w.s = 1;
                    return;
                } else if (i3 == 2) {
                    ja2Var.w.s = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    ja2Var.w.s = 3;
                    return;
                }
            case 2352003:
                ja2Var.c(i);
                ja2Var.w.e = (int) j;
                return;
            case 2807729:
                ja2Var.t = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        ja2Var.c(i);
                        int i4 = (int) j;
                        if (i4 == 1) {
                            ja2Var.w.B = 2;
                            return;
                        } else {
                            if (i4 != 2) {
                                return;
                            }
                            ja2Var.w.B = 1;
                            return;
                        }
                    case 21946:
                        ja2Var.c(i);
                        int iG = rc0.g((int) j);
                        if (iG != -1) {
                            ja2Var.w.A = iG;
                            return;
                        }
                        return;
                    case 21947:
                        ja2Var.c(i);
                        ja2Var.w.y = true;
                        int iF = rc0.f((int) j);
                        if (iF != -1) {
                            ja2Var.w.z = iF;
                            return;
                        }
                        return;
                    case 21948:
                        ja2Var.c(i);
                        ja2Var.w.C = (int) j;
                        return;
                    case 21949:
                        ja2Var.c(i);
                        ja2Var.w.D = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public void D() {
        xl1 xl1Var = (xl1) this.S;
        int i = xl1Var.i0 - 1;
        xl1Var.i0 = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (wm1 wm1Var : xl1Var.k0) {
            wm1Var.f();
            i2 += wm1Var.z0.a;
        }
        aj4[] aj4VarArr = new aj4[i2];
        int i3 = 0;
        for (wm1 wm1Var2 : xl1Var.k0) {
            wm1Var2.f();
            int i4 = wm1Var2.z0.a;
            int i5 = 0;
            while (i5 < i4) {
                wm1Var2.f();
                aj4VarArr[i3] = wm1Var2.z0.a(i5);
                i5++;
                i3++;
            }
        }
        xl1Var.j0 = new bj4(aj4VarArr);
        xl1Var.h0.f(xl1Var);
    }

    public void E(String str, Bitmap bitmap) {
        Integer num = (Integer) ed2.T.getOrDefault(str, null);
        if (num != null && num.intValue() != 2) {
            throw new IllegalArgumentException(cd2.p("The ", str, " key cannot be used to put a Bitmap"));
        }
        ((Bundle) this.S).putParcelable(str, bitmap);
    }

    public void F(long j, String str) {
        Integer num = (Integer) ed2.T.getOrDefault(str, null);
        if (num != null && num.intValue() != 0) {
            throw new IllegalArgumentException(cd2.p("The ", str, " key cannot be used to put a long"));
        }
        ((Bundle) this.S).putLong(str, j);
    }

    /* JADX WARN: Switch 'out' block B:35:0x007d for B:14:0x0037 already processed. Defaulting to fallback option. */
    public void G(String str, vf3 vf3Var) {
        float f = vf3Var.S;
        int i = vf3Var.R;
        Object obj = null;
        Integer num = (Integer) ed2.T.getOrDefault(str, null);
        if (num != null && num.intValue() != 3) {
            throw new IllegalArgumentException(cd2.p("The ", str, " key cannot be used to put a Rating"));
        }
        Bundle bundle = (Bundle) this.S;
        if (vf3Var.T != null) {
            obj = vf3Var.T;
        } else {
            if (vf3Var.e()) {
                switch (i) {
                    case 1:
                        vf3Var.T = Rating.newHeartRating(i == 1 && f == 1.0f);
                        break;
                    case 2:
                        vf3Var.T = Rating.newThumbRating(i == 2 && f == 1.0f);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        vf3Var.T = Rating.newStarRating(i, vf3Var.d());
                        break;
                    case 6:
                        if (i != 6 || !vf3Var.e()) {
                            f = -1.0f;
                        }
                        vf3Var.T = Rating.newPercentageRating(f);
                        break;
                }
            } else {
                vf3Var.T = Rating.newUnratedRating(i);
            }
            obj = vf3Var.T;
        }
        bundle.putParcelable(str, (Parcelable) obj);
    }

    public void H(String str, String str2) {
        Integer num = (Integer) ed2.T.getOrDefault(str, null);
        if (num != null && num.intValue() != 1) {
            throw new IllegalArgumentException(cd2.p("The ", str, " key cannot be used to put a String"));
        }
        ((Bundle) this.S).putCharSequence(str, str2);
    }

    public void I(CharSequence charSequence, String str) {
        Integer num = (Integer) ed2.T.getOrDefault(str, null);
        if (num != null && num.intValue() != 1) {
            throw new IllegalArgumentException(cd2.p("The ", str, " key cannot be used to put a CharSequence"));
        }
        ((Bundle) this.S).putCharSequence(str, charSequence);
    }

    @Override // defpackage.hz4
    public View J(int i) {
        return ((e) this.S).w(i);
    }

    public void L(int i) {
        RecyclerView recyclerView = (RecyclerView) this.S;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.r(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // defpackage.hz4
    public int N(View view) {
        return ((e) this.S).A(view) + ((ViewGroup.MarginLayoutParams) ((dh3) view.getLayoutParams())).bottomMargin;
    }

    @Override // defpackage.km0
    public long a(long j) {
        return 0L;
    }

    @Override // defpackage.kh
    /* JADX INFO: renamed from: apply */
    public s42 mo0apply(Object obj) {
        return di5.c(((ag1) this.S).apply(obj));
    }

    @Override // defpackage.fg1
    public void b(Throwable th) throws Exception {
        ((fs1) this.S).close();
    }

    @Override // defpackage.xj0
    public Object convert(Object obj) {
        Charset charsetA;
        wl3 wl3Var = (wl3) obj;
        vl3 vl3Var = wl3Var.R;
        if (vl3Var == null) {
            rx rxVarN = wl3Var.n();
            tj2 tj2VarK = wl3Var.k();
            if (tj2VarK == null || (charsetA = tj2VarK.a(u80.a)) == null) {
                charsetA = u80.a;
            }
            vl3Var = new vl3(rxVarN, charsetA);
            wl3Var.R = vl3Var;
        }
        jz1 jz1Var = new jz1(vl3Var);
        jz1Var.S = false;
        try {
            Object obj2 = ((ys4) this.S).read(jz1Var);
            if (jz1Var.b0() != kz1.a0) {
                throw new ry1("JSON document was not fully consumed.");
            }
            wl3Var.close();
            return obj2;
        } catch (Throwable th) {
            wl3Var.close();
            throw th;
        }
    }

    @Override // defpackage.z71
    public Object create() {
        ne1 ne1Var = (ne1) this.S;
        return new wn0((fj0) ne1Var.T, (l65) ne1Var.U);
    }

    @Override // defpackage.zy4
    public void d() {
        nb2 nb2Var = (nb2) this.S;
        r26.h(nb2Var.J1);
        h93 h93Var = nb2Var.y1;
        Surface surface = nb2Var.J1;
        Handler handler = (Handler) h93Var.S;
        if (handler != null) {
            handler.post(new xy4(h93Var, surface, SystemClock.elapsedRealtime()));
        }
        nb2Var.M1 = true;
    }

    @Override // defpackage.uq2
    public void e(rq2 rq2Var, int i) {
        StringBuilder sb = (StringBuilder) this.S;
        if (rq2Var instanceof ha4) {
            ha4 ha4Var = (ha4) rq2Var;
            String strM = ha4Var.M();
            if (c11.Z(ha4Var.R) || (ha4Var instanceof yy)) {
                sb.append(strM);
                return;
            } else {
                a24.a(strM, sb, ha4.P(sb));
                return;
            }
        }
        if (rq2Var instanceof c11) {
            c11 c11Var = (c11) rq2Var;
            if (sb.length() > 0) {
                if ((c11Var.U.U || c11Var.x("br")) && !ha4.P(sb)) {
                    sb.append(' ');
                }
            }
        }
    }

    @Override // defpackage.km0
    public long g(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.fd3
    public Object get() {
        return new pp3((Context) ((fd3) this.S).get(), Integer.valueOf(pp3.U).intValue(), "com.google.android.datatransport.events");
    }

    @Override // defpackage.km0
    public long h(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // defpackage.km0
    public sf3 i(long j) {
        return (sf3) this.S;
    }

    @Override // defpackage.xj2
    public boolean j(zj2 zj2Var, MenuItem menuItem) {
        Intent intent;
        sp2 sp2Var = ((NavigationView) this.S).d0;
        if (sp2Var == null) {
            return false;
        }
        BrowseActivity browseActivity = ((pv) sp2Var).R;
        int i = BrowseActivity.p1;
        xv1.f(menuItem, "item");
        int itemId = menuItem.getItemId();
        if (itemId == R.id.nav_mylist) {
            intent = new Intent(browseActivity, (Class<?>) MyListActivity.class);
        } else if (itemId == R.id.nav_history) {
            intent = new Intent(browseActivity, (Class<?>) HistoryActivity.class);
        } else if (itemId == R.id.nav_settings) {
            intent = new Intent(browseActivity, (Class<?>) SettingsActivity.class);
        } else if (itemId == R.id.nav_about) {
            intent = new Intent(browseActivity, (Class<?>) AboutActivity.class);
        } else {
            intent = itemId == R.id.nav_support ? new Intent(browseActivity, (Class<?>) SupportActivity.class) : null;
        }
        if (intent != null) {
            pa.f(browseActivity, intent);
        } else {
            x4 x4Var = browseActivity.q0;
            if (x4Var == null) {
                xv1.q("binding");
                throw null;
            }
            x4Var.e.d(true);
        }
        return menuItem.getItemId() == R.id.nav_home;
    }

    @Override // defpackage.uq2
    public void k(rq2 rq2Var, int i) {
        StringBuilder sb = (StringBuilder) this.S;
        if (rq2Var instanceof c11) {
            c11 c11Var = (c11) rq2Var;
            rq2 rq2VarY = rq2Var.y();
            if (c11Var.U.U) {
                if (((rq2VarY instanceof ha4) || ((rq2VarY instanceof c11) && !((c11) rq2VarY).U.V)) && !ha4.P(sb)) {
                    sb.append(' ');
                }
            }
        }
    }

    @Override // defpackage.i5
    public void l(Object obj) {
        Map map = (Map) obj;
        ud1 ud1Var = (ud1) this.S;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        rd1 rd1Var = (rd1) ud1Var.D.pollFirst();
        if (rd1Var == null) {
            return;
        }
        ud1Var.c.H(rd1Var.R);
    }

    @Override // defpackage.hz4
    public int m(View view) {
        return ((e) this.S).G(view) - ((ViewGroup.MarginLayoutParams) ((dh3) view.getLayoutParams())).topMargin;
    }

    @Override // defpackage.gt2
    public void n(Object obj) {
        ((si0) this.S).accept(obj);
    }

    @Override // defpackage.rz
    public void o(mz mzVar, Throwable th) {
        ((f40) this.S).resumeWith(o56.a(th));
    }

    @Override // defpackage.gt2
    public void onError(Throwable th) {
        ej5.c("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
    }

    @Override // defpackage.fg1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }

    @Override // defpackage.km0
    public long p(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.hz4
    public int q() {
        return ((e) this.S).M();
    }

    @Override // defpackage.sz
    public void r(gg3 gg3Var, ul3 ul3Var) {
        ((du3) this.S).l(ul3Var);
    }

    @Override // defpackage.yr3
    public void s(zr3 zr3Var) {
        xl1 xl1Var = (xl1) this.S;
        xl1Var.h0.s(xl1Var);
    }

    @Override // defpackage.zy4
    public void t() {
        ((nb2) this.S).I0(0, 1);
    }

    public String toString() {
        switch (this.R) {
            case 15:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.S).flattenToShortString() + " }";
            case 25:
                return super.toString() + "{fragment=" + ((ok3) this.S) + "}";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.km0
    public boolean u() {
        return true;
    }

    @Override // defpackage.km0
    public long v() {
        return 0L;
    }

    @Override // defpackage.hz4
    public int w() {
        e eVar = (e) this.S;
        return eVar.o - eVar.J();
    }

    @Override // defpackage.sz
    public void x(gg3 gg3Var, IOException iOException) {
        ((du3) this.S).k(iOException);
    }

    @Override // defpackage.km0
    public long y(long j) {
        return 1L;
    }

    @Override // defpackage.rz
    public void z(mz mzVar, tl3 tl3Var) {
        f40 f40Var = (f40) this.S;
        if (tl3Var.a.f()) {
            f40Var.resumeWith(tl3Var.b);
        } else {
            f40Var.resumeWith(o56.a(new sp1(tl3Var)));
        }
    }

    public b11(jj jjVar, ys4 ys4Var) {
        this.R = 6;
        this.S = ys4Var;
    }

    public b11(View view) {
        this.R = 28;
        if (Build.VERSION.SDK_INT >= 30) {
            nx3 nx3Var = new nx3(view, 26);
            nx3Var.T = view;
            this.S = nx3Var;
            return;
        }
        this.S = new qd1(view, 26);
    }

    public b11(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.R = 9;
        if (Build.VERSION.SDK_INT >= 25) {
            this.S = new uu1(uri, clipDescription, uri2);
        } else {
            this.S = new ah2(uri, clipDescription, uri2);
        }
    }

    public b11(int i) {
        this.R = i;
        switch (i) {
            case 14:
                this.S = new Bundle();
                break;
            default:
                this.S = null;
                break;
        }
    }

    @Override // defpackage.xj2
    public void K(zj2 zj2Var) {
    }

    @Override // defpackage.km0
    public long c(long j, long j2) {
        return j2;
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.media.MediaDrmException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hl0 implements lm1, p61, b81, z91, ag1, f93, z71, ot2 {
    public static hl0 S;
    public final /* synthetic */ int R;

    public /* synthetic */ hl0(int i) {
        this.R = i;
    }

    public static byte[] A(st1 st1Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(st1Var.size());
        int size = st1Var.size();
        int i = 0;
        while (i < size) {
            Object obj = st1Var.get(i);
            i++;
            fl0 fl0Var = (fl0) obj;
            Bundle bundleB = fl0Var.b();
            Bitmap bitmap = fl0Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                r26.g(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                bundleB.putByteArray(fl0.w, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(bundleB);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static boolean B(t11 t11Var, Editable editable, int i, int i2, boolean z) {
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z2) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z2) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z2 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i2, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z3) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                ot4[] ot4VarArr = (ot4[]) editable.getSpans(selectionStart, iMin, ot4.class);
                if (ot4VarArr != null && ot4VarArr.length > 0) {
                    for (ot4 ot4Var : ot4VarArr) {
                        int spanStart = editable.getSpanStart(ot4Var);
                        int spanEnd = editable.getSpanEnd(ot4Var);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    t11Var.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    t11Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean C(int i, int i2, String str) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && kw4.q(str.charAt(i + 1)) != -1 && kw4.q(str.charAt(i3)) != -1;
    }

    public static s42 D(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((tc2) it.next()).b == null) {
                UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
                et1 et1Var = new et1();
                et1Var.k(unsupportedOperationException);
                return et1Var;
            }
        }
        return dc6.f(list);
    }

    public static String E(int i, String str, int i2, int i3) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        xv1.f(str, "<this>");
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                hx hxVar = new hx();
                hxVar.d0(i, iCharCount, str);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iQ = kw4.q(str.charAt(iCharCount + 1));
                        int iQ2 = kw4.q(str.charAt(i4));
                        if (iQ == -1 || iQ2 == -1) {
                            hxVar.f0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            hxVar.Y((iQ << 4) + iQ2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        hxVar.Y(32);
                        iCharCount++;
                    } else {
                        hxVar.f0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return hxVar.L();
            }
            iCharCount++;
        }
        String strSubstring = str.substring(i, i2);
        xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static ArrayList F(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iG = c24.G(str, '&', i, 4);
            if (iG == -1) {
                iG = str.length();
            }
            int iG2 = c24.G(str, '=', i, 4);
            if (iG2 == -1 || iG2 > iG) {
                String strSubstring = str.substring(i, iG);
                xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring);
                arrayList.add(null);
            } else {
                String strSubstring2 = str.substring(i, iG2);
                xv1.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring2);
                String strSubstring3 = str.substring(iG2 + 1, iG);
                xv1.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring3);
            }
            i = iG + 1;
        }
        return arrayList;
    }

    public static void G(List list, StringBuilder sb) {
        xv1.f(list, "<this>");
        kv1 kv1VarG = q46.g(q46.h(0, list.size()), 2);
        int i = kv1VarG.R;
        int i2 = kv1VarG.S;
        int i3 = kv1VarG.T;
        if ((i3 <= 0 || i > i2) && (i3 >= 0 || i2 > i)) {
            return;
        }
        while (true) {
            String str = (String) list.get(i);
            String str2 = (String) list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i == i2) {
                return;
            } else {
                i += i3;
            }
        }
    }

    public static final String x(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        byte[] bArr3 = PublicSuffixDatabase.e;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 > -1 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte b = bArr2[i10][i11];
                    byte[] bArr4 = kw4.a;
                    int i13 = b & 255;
                    z = z2;
                    i3 = i13;
                }
                byte b2 = bArr[i7 + i12];
                byte[] bArr5 = kw4.a;
                i4 = i3 - (b2 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z2 = z;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    int length3 = bArr2.length;
                    for (int i15 = i10 + 1; i15 < length3; i15++) {
                        length2 += bArr2[i15].length;
                    }
                    if (length2 >= i14) {
                        if (length2 <= i14) {
                            Charset charset = StandardCharsets.UTF_8;
                            xv1.e(charset, "UTF_8");
                            return new String(bArr, i7, i9, charset);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }

    public static final int y(int i) {
        return (i & 2) != 0 ? i | 64 : i;
    }

    public static String z(int i, int i2, int i3, String str, String str2) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        xv1.f(str, "<this>");
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 128;
            int i6 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || c24.x(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !C(iCharCount, length, str)))) || (iCodePointAt == 43 && z3)))) {
                hx hxVar = new hx();
                hxVar.d0(i4, iCharCount, str);
                hx hxVar2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z3) {
                            hxVar.e0(z ? "+" : "%2B");
                        } else if (iCodePointAt2 < i6 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i5 && !z4) || c24.x(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z || (z2 && !C(iCharCount, length, str)))))) {
                            if (hxVar2 == null) {
                                hxVar2 = new hx();
                            }
                            hxVar2.f0(iCodePointAt2);
                            while (!hxVar2.v()) {
                                byte b = hxVar2.readByte();
                                hxVar.Y(37);
                                char[] cArr = cq1.k;
                                hxVar.Y(cArr[((b & 255) >> 4) & 15]);
                                hxVar.Y(cArr[b & 15]);
                            }
                        } else {
                            hxVar.f0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 128;
                    i6 = 32;
                }
                return hxVar.L();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i4, length);
        xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @Override // defpackage.z91
    public Class a() {
        return ParcelFileDescriptor.class;
    }

    @Override // defpackage.ot2
    public long b(v71 v71Var) {
        return -1L;
    }

    @Override // defpackage.p61
    public Map c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.z71
    public Object create() {
        try {
            return new ho3(MessageDigest.getInstance("SHA-256"));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // defpackage.p61
    public o61 d() {
        throw new IllegalStateException();
    }

    @Override // defpackage.f93
    public CharSequence e(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        if (TextUtils.isEmpty(null)) {
            return listPreference.R.getString(R.string.not_set);
        }
        return null;
    }

    public boolean equals(Object obj) {
        switch (this.R) {
            case 16:
                return obj == null || obj == this;
            default:
                return super.equals(obj);
        }
    }

    @Override // defpackage.p61
    public dl0 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.lm1
    public ox2 g(hm1 hm1Var, dm1 dm1Var) {
        return new km1(hm1Var, dm1Var);
    }

    @Override // defpackage.z91
    public Object h(File file) {
        return ParcelFileDescriptor.open(file, 268435456);
    }

    public int hashCode() {
        switch (this.R) {
            case 16:
                return 0;
            default:
                return super.hashCode();
        }
    }

    @Override // defpackage.p61
    public byte[] i() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // defpackage.p61
    public void j(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.ot2
    public vq3 m() {
        return new cn(-9223372036854775807L);
    }

    @Override // defpackage.p61
    public byte[] n(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.p61
    public void p(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.p61
    public n61 q(byte[] bArr, List list, int i, HashMap map) {
        throw new IllegalStateException();
    }

    @Override // defpackage.p61
    public int r() {
        return 1;
    }

    @Override // defpackage.lm1
    public ox2 t() {
        return new km1(hm1.n, null);
    }

    public String toString() {
        switch (this.R) {
            case 16:
                return "null";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.p61
    public boolean v(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.z91
    public void w(Object obj) throws IOException {
        ((ParcelFileDescriptor) obj).close();
    }

    @Override // defpackage.p61
    public void release() {
    }

    @Override // defpackage.ag1
    public Object apply(Object obj) {
        return obj;
    }

    @Override // defpackage.b81
    public void k(Object obj) {
    }

    @Override // defpackage.p61
    public void l(byte[] bArr) {
    }

    @Override // defpackage.p61
    public void o(qk5 qk5Var) {
    }

    @Override // defpackage.ot2
    public void u(long j) {
    }
}

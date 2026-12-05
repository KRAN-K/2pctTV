package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.view.Surface;
import android.view.View;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.internal.ChunkedAesCmacImpl;
import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i2 implements x71, xt2, PrimitiveConstructor.PrimitiveConstructionFunction, nf1, x93, ys1, b52, c52 {
    public final /* synthetic */ int R;

    public /* synthetic */ i2(int i) {
        this.R = i;
    }

    public static Bitmap a(int i, byte[] bArr) throws os1 {
        try {
            return c36.a(i, bArr);
        } catch (nx2 e) {
            throw new os1("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i + ")", e);
        } catch (IOException e2) {
            throw new os1(e2);
        }
    }

    @Override // defpackage.xt2
    public r55 E(View view, r55 r55Var) {
        xv1.f(view, "v");
        bv1 bv1VarF = r55Var.a.f(128);
        xv1.e(bv1VarF, "getInsets(...)");
        view.setPadding(bv1VarF.a, bv1VarF.b, bv1VarF.c, bv1VarF.d);
        return r55Var;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0120  */
    /* JADX WARN: Code duplicated, block: B:68:0x0174  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35, types: [android.text.Spannable, android.text.SpannableString] */
    @Override // defpackage.nf1
    public Object apply(Object obj) {
        ?? r15;
        Bitmap bitmapDecodeByteArray;
        float f;
        int i;
        float f2;
        int i2;
        int i3;
        boolean z;
        switch (this.R) {
            case 6:
                return ((u71) obj).b().getClass().getSimpleName();
            case 7:
            case 8:
            default:
                return st1.q(Integer.valueOf(((u90) obj).R));
            case 9:
                Bundle bundle = (Bundle) obj;
                ?? charSequence = bundle.getCharSequence(fl0.r);
                int i4 = 1;
                if (charSequence != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(fl0.s);
                    if (parcelableArrayList != null) {
                        charSequence = SpannableString.valueOf(charSequence);
                        int size = parcelableArrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = parcelableArrayList.get(i5);
                            i5++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i6 = bundle2.getInt(nl0.a);
                            int i7 = bundle2.getInt(nl0.b);
                            int i8 = bundle2.getInt(nl0.c);
                            int i9 = bundle2.getInt(nl0.d, -1);
                            Bundle bundle3 = bundle2.getBundle(nl0.e);
                            if (i9 == i4) {
                                bundle3.getClass();
                                String string = bundle3.getString(vn3.c);
                                string.getClass();
                                charSequence.setSpan(new vn3(string, bundle3.getInt(vn3.d)), i6, i7, i8);
                            } else if (i9 == 2) {
                                bundle3.getClass();
                                charSequence.setSpan(new aa4(bundle3.getInt(aa4.d), bundle3.getInt(aa4.e), bundle3.getInt(aa4.f)), i6, i7, i8);
                            } else if (i9 == 3) {
                                charSequence.setSpan(new gn1(), i6, i7, i8);
                            }
                            i4 = 1;
                        }
                    }
                    r15 = charSequence;
                } else {
                    r15 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(fl0.t);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(fl0.u);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap = (Bitmap) bundle.getParcelable(fl0.v);
                if (bitmap != null) {
                    bitmapDecodeByteArray = bitmap;
                } else {
                    byte[] byteArray = bundle.getByteArray(fl0.w);
                    bitmapDecodeByteArray = byteArray != null ? BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length) : null;
                }
                String str = fl0.x;
                if (bundle.containsKey(str)) {
                    String str2 = fl0.y;
                    if (bundle.containsKey(str2)) {
                        f = bundle.getFloat(str);
                        i = bundle.getInt(str2);
                    } else {
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                    }
                } else {
                    f = -3.4028235E38f;
                    i = Integer.MIN_VALUE;
                }
                String str3 = fl0.z;
                int i10 = bundle.containsKey(str3) ? bundle.getInt(str3) : Integer.MIN_VALUE;
                String str4 = fl0.A;
                float f3 = bundle.containsKey(str4) ? bundle.getFloat(str4) : -3.4028235E38f;
                String str5 = fl0.B;
                int i11 = bundle.containsKey(str5) ? bundle.getInt(str5) : Integer.MIN_VALUE;
                String str6 = fl0.D;
                if (bundle.containsKey(str6)) {
                    String str7 = fl0.C;
                    if (bundle.containsKey(str7)) {
                        f2 = bundle.getFloat(str6);
                        i2 = bundle.getInt(str7);
                    } else {
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                    }
                } else {
                    f2 = -3.4028235E38f;
                    i2 = Integer.MIN_VALUE;
                }
                String str8 = fl0.E;
                float f4 = bundle.containsKey(str8) ? bundle.getFloat(str8) : -3.4028235E38f;
                String str9 = fl0.F;
                float f5 = bundle.containsKey(str9) ? bundle.getFloat(str9) : -3.4028235E38f;
                String str10 = fl0.G;
                if (bundle.containsKey(str10)) {
                    i3 = bundle.getInt(str10);
                    z = true;
                } else {
                    i3 = -16777216;
                    z = false;
                }
                int i12 = i3;
                boolean z2 = !bundle.getBoolean(fl0.H, false) ? false : z;
                String str11 = fl0.I;
                int i13 = bundle.containsKey(str11) ? bundle.getInt(str11) : Integer.MIN_VALUE;
                String str12 = fl0.J;
                return new fl0(r15, alignment2, alignment4, bitmapDecodeByteArray, f, i, i10, f3, i11, i2, f2, f4, f5, z2, i12, i13, bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f);
            case 10:
                long j = ((kl0) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
        }
    }

    @Override // defpackage.x71
    public u71[] c() {
        switch (this.R) {
            case 0:
                return new u71[]{new j2()};
            case 1:
                return new u71[]{new l2()};
            default:
                return new u71[]{new v8(0)};
        }
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public Object constructPrimitive(Key key) {
        return new ChunkedAesCmacImpl((AesCmacKey) key);
    }

    @Override // defpackage.c52
    public void e(Object obj, db1 db1Var) {
    }

    @Override // defpackage.ys1
    public void h(zs1 zs1Var) throws Exception {
        try {
            ws1 ws1VarH = zs1Var.h();
            if (ws1VarH != null) {
                a96.a();
                ws1VarH.toString();
                ej5.h("CaptureNode");
                ws1VarH.close();
            }
        } catch (IllegalStateException unused) {
        }
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        v9 v9Var = (v9) obj;
        switch (this.R) {
            case 12:
                v9Var.getClass();
                break;
            case 13:
                v9Var.getClass();
                break;
            case 14:
                v9Var.getClass();
                break;
            case 15:
                v9Var.getClass();
                break;
            case 16:
                v9Var.getClass();
                break;
            case 17:
                v9Var.getClass();
                break;
            case 18:
                v9Var.getClass();
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                v9Var.getClass();
                break;
            case 20:
                v9Var.getClass();
                break;
            case 21:
                v9Var.getClass();
                break;
            case 22:
                v9Var.getClass();
                break;
            case 23:
                v9Var.getClass();
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                v9Var.getClass();
                break;
            case 25:
                v9Var.getClass();
                break;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
            default:
                v9Var.getClass();
                break;
            case 27:
                v9Var.getClass();
                break;
            case 28:
                v9Var.getClass();
                break;
        }
    }

    @Override // defpackage.x93
    public void v(r54 r54Var) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(r54Var.b.getWidth(), r54Var.b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        r54Var.a(surface, a66.a(), new o30(surface, surfaceTexture, 0));
    }

    public /* synthetic */ i2(k65 k65Var) {
        this.R = 8;
    }
}

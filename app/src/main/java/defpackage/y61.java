package defpackage;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionMediaSource;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.mac.internal.ChunkedHmacImpl;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y61 implements b52, x71, nf1, PrimitiveConstructor.PrimitiveConstructionFunction, lr1, ImaServerSideAdInsertionMediaSource.StreamEventListener, eb2, ib2, hh2, xi2, ri0 {
    public final /* synthetic */ int R;

    public /* synthetic */ y61(int i) {
        this.R = i;
    }

    @Override // defpackage.ib2
    public int a(Object obj) {
        wa2 wa2Var = (wa2) obj;
        switch (this.R) {
            case 11:
                String str = wa2Var.a;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (lw4.a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            default:
                return wa2Var.a.startsWith("OMX.google") ? 1 : 0;
        }
    }

    @Override // defpackage.ri0
    public void accept(Object obj) {
        l73 l73Var = (l73) obj;
        switch (this.R) {
            case 21:
                l73Var.pause();
                break;
            case 22:
                l73Var.g0();
                break;
            case 23:
                l73Var.E0();
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                l73Var.M0();
                break;
            case 25:
            default:
                l73Var.K0();
                break;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                l73Var.V();
                break;
            case 27:
                l73Var.E();
                break;
        }
    }

    @Override // defpackage.nf1
    public Object apply(Object obj) {
        switch (this.R) {
            case 4:
                Bundle bundle = (Bundle) obj;
                String string = bundle.getString(s02.c);
                String string2 = bundle.getString(s02.d);
                string2.getClass();
                return new s02(string, string2);
            case 6:
                wm1 wm1Var = (wm1) obj;
                wm1Var.f();
                return st1.m(ui5.h(new ca4(4), wm1Var.z0.b));
            case 13:
                x04 x04Var = (x04) obj;
                x04Var.getClass();
                Bundle bundle2 = new Bundle();
                int i = x04Var.R;
                if (i != 0) {
                    bundle2.putInt(x04.U, i);
                }
                int i2 = x04Var.S;
                if (i2 != 0) {
                    bundle2.putInt(x04.V, i2);
                }
                int i3 = x04Var.T;
                if (i3 != 0) {
                    bundle2.putInt(x04.W, i3);
                }
                return bundle2;
            case 14:
                sc2 sc2Var = (sc2) obj;
                sc2Var.getClass();
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable(sc2.h, sc2Var.a);
                String str = sc2Var.b;
                if (str != null) {
                    bundle3.putString(sc2.i, str);
                }
                String str2 = sc2Var.c;
                if (str2 != null) {
                    bundle3.putString(sc2.j, str2);
                }
                int i4 = sc2Var.d;
                if (i4 != 0) {
                    bundle3.putInt(sc2.k, i4);
                }
                int i5 = sc2Var.e;
                if (i5 != 0) {
                    bundle3.putInt(sc2.l, i5);
                }
                String str3 = sc2Var.f;
                if (str3 != null) {
                    bundle3.putString(sc2.m, str3);
                }
                String str4 = sc2Var.g;
                if (str4 != null) {
                    bundle3.putString(sc2.n, str4);
                }
                return bundle3;
            default:
                Bundle bundle4 = (Bundle) obj;
                Uri uri = (Uri) bundle4.getParcelable(sc2.h);
                uri.getClass();
                String string3 = bundle4.getString(sc2.i);
                String string4 = bundle4.getString(sc2.j);
                int i6 = bundle4.getInt(sc2.k, 0);
                int i7 = bundle4.getInt(sc2.l, 0);
                String string5 = bundle4.getString(sc2.m);
                String string6 = bundle4.getString(sc2.n);
                rc2 rc2Var = new rc2(uri);
                rc2Var.b = nl2.n(string3);
                rc2Var.c = string4;
                rc2Var.d = i6;
                rc2Var.e = i7;
                rc2Var.f = string5;
                rc2Var.g = string6;
                return new sc2(rc2Var);
        }
    }

    @Override // defpackage.lr1
    public boolean b(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    @Override // defpackage.x71
    public u71[] c() {
        switch (this.R) {
            case 2:
                return new u71[]{new ya1()};
            default:
                return new u71[]{new pb1()};
        }
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public Object constructPrimitive(Key key) {
        return new ChunkedHmacImpl((HmacKey) key);
    }

    @Override // defpackage.hh2
    public void f(fg2 fg2Var, int i) {
        switch (this.R) {
            case 16:
                fg2Var.getClass();
                break;
            case 17:
                fg2Var.getClass();
                break;
            default:
                fg2Var.a(i);
                break;
        }
    }

    @Override // defpackage.eb2
    public List h(String str, boolean z, boolean z2) {
        return jb2.e(str, z, z2);
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        qz2 qz2Var = (qz2) obj;
        switch (this.R) {
            case 0:
                qz2Var.onPlayerError(new q61(2, 1003, new ke0("Player release timed out.")));
                break;
            default:
                qz2Var.onRenderedFirstFrame();
                break;
        }
    }

    @Override // defpackage.xi2
    public Object m(ih2 ih2Var, gg2 gg2Var, int i) {
        switch (this.R) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ih2Var.getClass();
                throw new ClassCastException();
            case 20:
                ih2Var.getClass();
                throw new ClassCastException();
            case 25:
                return ih2Var.l(gg2Var);
            default:
                ih2Var.getClass();
                throw new ClassCastException();
        }
    }

    @Override // androidx.media3.exoplayer.ima.ImaServerSideAdInsertionMediaSource.StreamEventListener
    public void onStreamIdChanged(tc2 tc2Var, String str) {
        ImaServerSideAdInsertionMediaSource.AdsLoader.Builder.lambda$new$0(tc2Var, str);
    }
}

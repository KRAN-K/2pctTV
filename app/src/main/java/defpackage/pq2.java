package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pq2 implements uu2, tc6 {
    public static pq2 V;
    public int R;
    public final Object S;
    public final Object T;
    public final Object U;

    public /* synthetic */ pq2(gs5 gs5Var, String str, int i, SharedPreferences sharedPreferences) {
        this.S = gs5Var;
        this.T = str;
        this.R = i;
        this.U = sharedPreferences;
    }

    public static void b(int i, pq2 pq2Var) {
        synchronized (pq2Var.U) {
            try {
                if (pq2Var.R == i) {
                    return;
                }
                pq2Var.R = i;
                for (WeakReference weakReference : (CopyOnWriteArrayList) pq2Var.T) {
                    op0 op0Var = (op0) weakReference.get();
                    if (op0Var != null) {
                        op0Var.a(i);
                    } else {
                        ((CopyOnWriteArrayList) pq2Var.T).remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized pq2 c(Context context) {
        try {
            if (V == null) {
                V = new pq2(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return V;
    }

    @Override // defpackage.tc6
    public byte[] a(int i, byte[] bArr) throws InvalidAlgorithmParameterException {
        ek6 ek6Var = (ek6) this.S;
        if (i > this.R) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        ((Mac) ek6Var.get()).update(bArr);
        return Arrays.copyOf(((Mac) ek6Var.get()).doFinal(), i);
    }

    public int d() {
        int i;
        synchronized (this.U) {
            i = this.R;
        }
        return i;
    }

    public int e() {
        int i = this.R;
        if (i != 2) {
            return i != 3 ? 0 : 512;
        }
        return 2048;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0037  */
    @Override // defpackage.uu2
    public void onSuccess(Object obj) {
        qc0 qc0Var;
        gs5 gs5Var = (gs5) this.S;
        String str = (String) this.T;
        int i = this.R;
        SharedPreferences sharedPreferences = (SharedPreferences) this.U;
        Bundle bundle = (Bundle) obj;
        ot3 ot3Var = gs5Var.a;
        k26.h(ot3Var);
        th5 th5Var = gs5Var.b;
        if (i == 3) {
            qc0Var = new qc0(gs5Var, gs5Var.c, str);
            ot3Var.a(new yb4(qc0Var, 12));
            if (th5Var != null) {
                cx5 cx5Var = new cx5(qc0Var, 1);
                th5.i.a("register callback = %s", cx5Var);
                k26.c();
                th5Var.b.add(cx5Var);
            }
        } else if (i == 2) {
            i = 2;
            qc0Var = new qc0(gs5Var, gs5Var.c, str);
            ot3Var.a(new yb4(qc0Var, 12));
            if (th5Var != null) {
                cx5 cx5Var2 = new cx5(qc0Var, 1);
                th5.i.a("register callback = %s", cx5Var2);
                k26.c();
                th5Var.b.add(cx5Var2);
            }
        }
        if (i == 1 || i == 2) {
            jz5 jz5Var = new jz5(sharedPreferences, gs5Var, gs5Var.c, bundle, str);
            ot3Var.a(new j85(jz5Var, 7));
            if (th5Var != null) {
                cx5 cx5Var3 = new cx5(jz5Var, 0);
                th5.i.a("register callback = %s", cx5Var3);
                k26.c();
                th5Var.b.add(cx5Var3);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public pq2(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        int i;
        ek6 ek6Var = new ek6(this);
        this.S = ek6Var;
        if (!zj5.c(2)) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.T = str;
        this.U = secretKeySpec;
        if (secretKeySpec.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str.hashCode()) {
            case -1823053428:
                if (str.equals("HMACSHA1")) {
                    this.R = 20;
                    ek6Var.get();
                    return;
                }
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
            case 392315023:
                if (str.equals("HMACSHA224")) {
                    i = 28;
                    this.R = i;
                    ek6Var.get();
                    return;
                }
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
            case 392315118:
                if (str.equals("HMACSHA256")) {
                    i = 32;
                    this.R = i;
                    ek6Var.get();
                    return;
                }
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
            case 392316170:
                if (str.equals("HMACSHA384")) {
                    i = 48;
                    this.R = i;
                    ek6Var.get();
                    return;
                }
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
            case 392317873:
                if (str.equals("HMACSHA512")) {
                    i = 64;
                    this.R = i;
                    ek6Var.get();
                    return;
                }
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
        }
    }

    public pq2(Context context) {
        this.S = new Handler(Looper.getMainLooper());
        this.T = new CopyOnWriteArrayList();
        this.U = new Object();
        this.R = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new td(this, 6), intentFilter);
    }

    public pq2(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        List listUnmodifiableList;
        this.S = str;
        this.R = i2;
        if (arrayList == null) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.T = listUnmodifiableList;
        this.U = bArr;
    }
}

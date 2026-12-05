package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x8 implements bn0 {
    public final bn0 R;
    public final byte[] S;
    public final byte[] T;
    public CipherInputStream U;

    public x8(bn0 bn0Var, byte[] bArr, byte[] bArr2) {
        this.R = bn0Var;
        this.S = bArr;
        this.T = bArr2;
    }

    @Override // defpackage.bn0
    public final void close() {
        if (this.U != null) {
            this.U = null;
            this.R.close();
        }
    }

    @Override // defpackage.bn0
    public final long e(in0 in0Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.S, "AES"), new IvParameterSpec(this.T));
                gn0 gn0Var = new gn0(this.R, in0Var);
                this.U = new CipherInputStream(gn0Var, cipher);
                gn0Var.a();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // defpackage.bn0
    public final void f(pj4 pj4Var) {
        pj4Var.getClass();
        this.R.f(pj4Var);
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        return this.R.getUri();
    }

    @Override // defpackage.bn0
    public final Map o() {
        return this.R.o();
    }

    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        this.U.getClass();
        int i3 = this.U.read(bArr, i, i2);
        if (i3 < 0) {
            return -1;
        }
        return i3;
    }
}

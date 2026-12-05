package defpackage;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.ViewConfiguration;
import androidx.camera.camera2.internal.compat.quirk.UseTorchAsFlashQuirk;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.Provider;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t14 implements im2, xb0, ey4, zy4, dg6, yy5, vj4, ck6 {
    public final /* synthetic */ int R;

    public /* synthetic */ t14(int i) {
        this.R = i;
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new u14(r74Var.y(Uri.class, InputStream.class), 0);
    }

    public m2 a(Context context, String str, m01 m01Var) {
        m2 m2Var = new m2();
        m2Var.a = 0;
        m2Var.b = 0;
        m2Var.c = 0;
        int iG = m01Var.g(context, str, true);
        m2Var.b = iG;
        if (iG != 0) {
            m2Var.c = 1;
            return m2Var;
        }
        int i = m01Var.i(context, str);
        m2Var.a = i;
        if (i != 0) {
            m2Var.c = -1;
        }
        return m2Var;
    }

    @Override // defpackage.vj4
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.ck6
    public /* bridge */ /* synthetic */ Object b(String str, Provider provider) {
        switch (this.R) {
            case 18:
                return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
            default:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    @Override // defpackage.xb0
    public long e() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.ey4
    public void h(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new dy4((ByteBuffer) obj));
    }

    public t14(rk1 rk1Var) {
        this.R = 6;
        rk1Var.g(UseTorchAsFlashQuirk.class);
    }

    public t14(ScanQrActivity scanQrActivity, ki2 ki2Var) {
        this.R = 11;
        ViewConfiguration.get(scanQrActivity).getScaledTouchSlop();
        new GestureDetector(scanQrActivity, new u75(this, 0));
    }

    @Override // defpackage.zy4
    public void d() {
    }

    @Override // defpackage.zy4
    public void t() {
    }
}

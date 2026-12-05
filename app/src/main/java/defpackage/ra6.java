package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ra6 {
    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] b(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static void c(PlayerActivity playerActivity, View view) {
        ViewGroup viewGroup;
        if (view == null || (viewGroup = (ViewGroup) playerActivity.findViewById(R.id.content)) == null || view.getParent() != viewGroup) {
            return;
        }
        Object tag = view.getTag(org.clipbox.player.R.id.tv_sheet_back);
        yt2 yt2Var = tag instanceof yt2 ? (yt2) tag : null;
        if (yt2Var != null) {
            yt2Var.c(false);
            yt2Var.b();
        }
        ha6.e(view);
        oa6.a(view, new tm4(3, view, viewGroup));
        Object tag2 = view.getTag(org.clipbox.player.R.id.tv_sheet_restore);
        View view2 = tag2 instanceof View ? (View) tag2 : null;
        if (view2 != null) {
            View view3 = view2.isAttachedToWindow() ? view2 : null;
            if (view3 != null) {
                view3.post(new w5(23, view3));
            }
        }
    }
}

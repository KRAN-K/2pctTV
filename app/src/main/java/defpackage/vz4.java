package defpackage;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class vz4 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static bj0 b(View view, bj0 bj0Var) {
        ContentInfo contentInfoM = bj0Var.a.m();
        Objects.requireNonNull(contentInfoM);
        ContentInfo contentInfoM2 = aj.m(contentInfoM);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoM2);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoM2 ? bj0Var : new bj0(new qk5(contentInfoPerformReceiveContent));
    }

    public static void c(View view, String[] strArr, su2 su2Var) {
        if (su2Var == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new wz4(su2Var));
        }
    }
}

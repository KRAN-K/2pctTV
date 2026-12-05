package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.HorizontalScrollView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.clipbox.player.ui.SearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b71 implements b52, th2, s83, z64 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ b71(int i, Object obj, Object obj2) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    @Override // defpackage.th2
    public void a(gg2 gg2Var) {
        byte[] byteArray;
        uh2 uh2Var = (uh2) this.S;
        dc2 dc2Var = (dc2) this.T;
        if (TextUtils.isEmpty(dc2Var.R)) {
            qi5.g("onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = h22.a;
        String str = dc2Var.R;
        hc2 hc2Var = new hc2();
        qt1 qt1Var = st1.S;
        dj3 dj3Var = dj3.V;
        List list = Collections.EMPTY_LIST;
        mc2 mc2Var = new mc2();
        pc2 pc2Var = pc2.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        ah2 ah2Var = new ah2();
        ah2Var.R = dc2Var.Y;
        pc2 pc2Var2 = new pc2(ah2Var);
        CharSequence charSequence = dc2Var.S;
        zc2 zc2Var = new zc2();
        zc2Var.f = dc2Var.T;
        zc2Var.g = dc2Var.U;
        zc2Var.m = dc2Var.W;
        zc2Var.i = h22.c(null);
        Bitmap bitmap = dc2Var.V;
        int i2 = 0;
        int i3 = 3;
        if (bitmap != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (IOException e) {
                qi5.h("Failed to convert iconBitmap to artworkData", e);
                byteArray = null;
            }
            zc2Var.k = byteArray == null ? null : (byte[]) byteArray.clone();
            zc2Var.l = 3;
        }
        Bundle bundle = dc2Var.X;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle2.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j == 0) {
                i3 = 0;
            } else if (j == 1) {
                i3 = 1;
            } else if (j == 2) {
                i3 = 2;
            } else if (j != 3) {
                if (j == 4) {
                    i3 = 4;
                } else if (j == 5) {
                    i3 = 5;
                } else if (j == 6) {
                    i3 = 6;
                } else {
                    i3 = 0;
                }
            }
            zc2Var.p = Integer.valueOf(i3);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        zc2Var.q = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            zc2Var.G = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            zc2Var.a = charSequence;
        } else {
            zc2Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            zc2Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            zc2Var.H = bundle2;
        }
        zc2Var.r = Boolean.TRUE;
        s42 s42VarJ = uh2Var.h.j(gg2Var, st1.q(new tc2(str2, new jc2(hc2Var), null, new nc2(mc2Var), new bd2(zc2Var), pc2Var2)));
        s42VarJ.a(new kg1(s42VarJ, new ne1(uh2Var, gg2Var, this.R), i2), qv0.R);
    }

    @Override // defpackage.z64
    public Object execute() {
        nv4 nv4Var = (nv4) this.S;
        nv4Var.d.R((wm) this.T, this.R + 1, false);
        return null;
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        rz2 rz2Var = (rz2) this.S;
        rz2 rz2Var2 = (rz2) this.T;
        qz2 qz2Var = (qz2) obj;
        int i = this.R;
        qz2Var.onPositionDiscontinuity(i);
        qz2Var.onPositionDiscontinuity(rz2Var, rz2Var2, i);
    }

    @Override // defpackage.s83
    public void onMenuItemClick(MenuItem menuItem) {
        SearchActivity searchActivity = (SearchActivity) this.S;
        ArrayList arrayList = (ArrayList) this.T;
        int i = SearchActivity.S0;
        if (menuItem.getItemId() != this.R) {
            searchActivity.N0 = (cx) ((qw2) arrayList.get(menuItem.getItemId())).S;
            searchActivity.z();
            View view = searchActivity.K0;
            HorizontalScrollView horizontalScrollView = view instanceof HorizontalScrollView ? (HorizontalScrollView) view : null;
            if (horizontalScrollView != null) {
                horizontalScrollView.post(new j73(horizontalScrollView, 7));
            }
            searchActivity.x(true);
        }
    }

    public /* synthetic */ b71(Object obj, Object obj2, int i) {
        this.S = obj;
        this.T = obj2;
        this.R = i;
    }
}

package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zi0 implements yi0, aj0 {
    public final /* synthetic */ int R;
    public Object S;
    public int T;
    public int U;
    public Object V;
    public Cloneable W;

    public /* synthetic */ zi0() {
        this.R = 0;
    }

    public void a(r55 r55Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e55 e55Var = (e55) it.next();
            if ((e55Var.a.c() & 8) != 0) {
                ((View) this.V).setTranslationY(ab.c(this.U, e55Var.a.b(), 0));
                return;
            }
        }
    }

    @Override // defpackage.yi0
    public bj0 build() {
        return new bj0(new zi0(this));
    }

    @Override // defpackage.aj0
    public int h() {
        return this.U;
    }

    @Override // defpackage.aj0
    public ClipData i() {
        return (ClipData) this.S;
    }

    @Override // defpackage.aj0
    public ContentInfo m() {
        return null;
    }

    @Override // defpackage.aj0
    public int n() {
        return this.T;
    }

    @Override // defpackage.yi0
    public void s(Uri uri) {
        this.V = uri;
    }

    @Override // defpackage.yi0
    public void setExtras(Bundle bundle) {
        this.W = bundle;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.R) {
            case 1:
                Uri uri = (Uri) this.V;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.S).getDescription());
                sb.append(", source=");
                int i = this.T;
                if (i == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i != 4) {
                    strValueOf = i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i2 = this.U;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return sc0.i(sb, ((Bundle) this.W) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    @Override // defpackage.yi0
    public void v(int i) {
        this.U = i;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [int[], java.lang.Cloneable] */
    public zi0(View view) {
        this.R = 2;
        this.W = new int[2];
        this.V = view;
    }

    public zi0(zi0 zi0Var) {
        this.R = 1;
        ClipData clipData = (ClipData) zi0Var.S;
        clipData.getClass();
        this.S = clipData;
        int i = zi0Var.T;
        n26.c(i, "source", 0, 5);
        this.T = i;
        int i2 = zi0Var.U;
        if ((i2 & 1) == i2) {
            this.U = i2;
            this.V = (Uri) zi0Var.V;
            this.W = (Bundle) zi0Var.W;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i2) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}

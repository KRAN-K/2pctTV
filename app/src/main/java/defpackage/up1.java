package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class up1 {
    static {
        uy uyVar = uy.U;
        rv5.p("\"\\");
        rv5.p("\t ,=");
    }

    public static final boolean a(ul3 ul3Var) {
        if (xv1.a(ul3Var.R.b, "HEAD")) {
            return false;
        }
        int i = ul3Var.U;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || kw4.j(ul3Var) != -1) {
            return true;
        }
        String strD = ul3Var.W.d("Transfer-Encoding");
        if (strD == null) {
            strD = null;
        }
        return "chunked".equalsIgnoreCase(strD);
    }

    public static final void b(zj0 zj0Var, cq1 cq1Var, sk1 sk1Var) {
        List listUnmodifiableList;
        xv1.f(zj0Var, "<this>");
        xv1.f(cq1Var, "url");
        xv1.f(sk1Var, "headers");
        if (zj0Var == zj0.g) {
            return;
        }
        Pattern pattern = yj0.j;
        List listI = sk1Var.i("Set-Cookie");
        int size = listI.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            yj0 yj0VarE = t76.e(cq1Var, (String) listI.get(i));
            if (yj0VarE != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(yj0VarE);
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            xv1.e(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
        } else {
            listUnmodifiableList = j21.R;
        }
        if (listUnmodifiableList.isEmpty()) {
            return;
        }
        zj0Var.saveFromResponse(cq1Var, listUnmodifiableList);
    }
}

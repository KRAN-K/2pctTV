package defpackage;

import android.net.Uri;
import android.webkit.ValueCallback;
import java.util.ArrayList;
import org.clipbox.player.ui.AdPageActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h6 implements ValueCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Object objA;
        Object objA2;
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                q6 q6Var = (q6) obj2;
                try {
                    ww1 ww1Var = new ww1("[" + ((String) obj) + "]", new im0(16));
                    ArrayList arrayList = new ArrayList();
                    if (ww1Var.c() != '[') {
                        throw ww1Var.f("A JSONArray text must start with '['");
                    }
                    char c = ww1Var.c();
                    if (c == 0) {
                        throw ww1Var.f("Expected a ',' or ']'");
                    }
                    if (c != ']') {
                        ww1Var.a();
                        while (true) {
                            if (ww1Var.c() == ',') {
                                ww1Var.a();
                                arrayList.add(tw1.c);
                            } else {
                                ww1Var.a();
                                arrayList.add(ww1Var.e());
                            }
                            char c2 = ww1Var.c();
                            if (c2 == 0) {
                                throw ww1Var.f("Expected a ',' or ']'");
                            }
                            if (c2 == ',') {
                                char c3 = ww1Var.c();
                                if (c3 == 0) {
                                    throw ww1Var.f("Expected a ',' or ']'");
                                }
                                if (c3 != ']' && c3 != ',') {
                                    ww1Var.a();
                                }
                            } else if (c2 != ']') {
                                throw ww1Var.f("Expected a ',' or ']'");
                            }
                        }
                    }
                    Object obj3 = arrayList.size() <= 0 ? null : arrayList.get(0);
                    objA = tw1.c.equals(obj3) ? "" : obj3.toString();
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    String str = (String) objA;
                    String str2 = str != null ? str : "";
                    if (q6Var.l || c24.J(str2) || str2.equals("null")) {
                        return;
                    }
                    try {
                        objA2 = Uri.parse(str2);
                        break;
                    } catch (Throwable th) {
                        objA2 = o56.a(th);
                    }
                    Uri uri = (Uri) (objA2 instanceof dm3 ? null : objA2);
                    if (uri != null) {
                        q6Var.l = true;
                        q6Var.k = 0L;
                        int i2 = AdPageActivity.D0;
                        c26.b(q6Var.a, uri);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    objA = o56.a(th2);
                }
                break;
            default:
                String str3 = (String) obj;
                xv1.a(str3, "\"ok\"");
                ((ce0) obj2).c0(Boolean.valueOf(xv1.a(str3, "\"ok\"")));
                return;
        }
    }
}

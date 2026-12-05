package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.MediaCodecInfo;
import android.view.View;
import android.widget.TextView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import org.clipbox.player.tv.TvMyListActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(Object obj, int i) {
        super(1);
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Object obj2 = this.S;
        switch (i) {
            case 0:
                return obj == ((z) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    View view = (View) obj2;
                    view.post(new w5(1, view));
                }
                return pu4Var;
            case 2:
                xv1.f((IOException) obj, TranslateLanguage.ITALIAN);
                byte[] bArr = kw4.a;
                ((dw0) obj2).Z = true;
                return pu4Var;
            case 3:
                String str = (String) obj;
                xv1.f(str, TranslateLanguage.ITALIAN);
                mi3 mi3Var = an1.a;
                return an1.f(((xm1) obj2).c, str);
            case 4:
                Throwable th = (Throwable) obj;
                hx1 hx1Var = (hx1) obj2;
                if (th == null) {
                    if (!hx1Var.R.isDone()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                } else if (th instanceof CancellationException) {
                    hx1Var.R.cancel(true);
                } else {
                    eu3 eu3Var = hx1Var.R;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    eu3Var.j(th);
                }
                return pu4Var;
            case 5:
                return ((a92) obj2).e(((Number) obj).intValue());
            case 6:
                String str2 = (String) obj;
                xv1.f(str2, "mime");
                MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) obj2;
                xv1.e(mediaCodecInfoArr, "$list");
                int i2 = 0;
                for (MediaCodecInfo mediaCodecInfo : mediaCodecInfoArr) {
                    if (!mediaCodecInfo.isEncoder()) {
                        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                        xv1.e(supportedTypes, "getSupportedTypes(...)");
                        for (String str3 : supportedTypes) {
                            if (k24.n(str3, str2)) {
                                i2++;
                            }
                            break;
                        }
                    }
                }
                return cd2.m(i2, c24.S(str2, "audio/"), "=");
            case 7:
                Map.Entry entry = (Map.Entry) obj;
                xv1.f(entry, TranslateLanguage.ITALIAN);
                HashMap map = (HashMap) obj2;
                String strY2 = PlayerActivity.y2((String) entry.getKey());
                if (strY2 == null) {
                    strY2 = "";
                }
                Integer num = (Integer) map.get(strY2);
                if (num == null) {
                    num = 0;
                }
                return Integer.valueOf(-num.intValue());
            case 8:
                ((wh3) obj2).R = ((Number) obj).intValue();
                return pu4Var;
            case 9:
                o13 o13Var = (o13) obj;
                xv1.f(o13Var, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(Math.abs(o13Var.a - ((o13) obj2).a) < 90000);
            case 10:
                CharSequence charSequence = (CharSequence) obj;
                xv1.f(charSequence, "txt");
                ((TextView) obj2).setText(charSequence);
                return pu4Var;
            case 11:
                int iIntValue = ((Number) obj).intValue();
                StringBuilder sb = new StringBuilder();
                r73 r73Var = (r73) obj2;
                sb.append(r73Var.e[iIntValue]);
                sb.append(": ");
                sb.append(r73Var.h(iIntValue).a());
                return sb.toString();
            case 12:
                w30 w30Var = (w30) obj;
                xa3 xa3Var = xa3.g;
                xv1.e(w30Var, "cameraX");
                xa3Var.d = w30Var;
                Context contextA = m76.a((ScanQrActivity) obj2);
                xv1.e(contextA, "getApplicationContext(context)");
                xa3Var.e = contextA;
                return xa3Var;
            case 13:
                return ((w30) obj2).j;
            case 14:
                ((Boolean) obj).getClass();
                ((s) obj2).invoke();
                return pu4Var;
            case 15:
                ((rr3) obj2).c();
                return pu4Var;
            case 16:
                int iIntValue2 = ((Number) obj).intValue();
                StringBuilder sb2 = new StringBuilder();
                gs3 gs3Var = (gs3) obj2;
                sb2.append(gs3Var.e[iIntValue2]);
                sb2.append(": ");
                sb2.append(gs3Var.f[iIntValue2].a());
                return sb2.toString();
            case 17:
                mv1 mv1Var = (mv1) obj;
                xv1.f(mv1Var, TranslateLanguage.ITALIAN);
                return c24.d0((CharSequence) obj2, mv1Var);
            case 18:
                bw4 bw4Var = (bw4) obj;
                xv1.f(bw4Var, "made");
                TvMyListActivity tvMyListActivity = (TvMyListActivity) obj2;
                tvMyListActivity.startActivity(new Intent(tvMyListActivity, (Class<?>) TvMyListActivity.class).putExtra("tv_mylist_user_list", bw4Var.a));
                return pu4Var;
            default:
                hm4 hm4Var = (hm4) obj;
                xv1.f(hm4Var, "t");
                ((lr4) obj2).e.invoke(hm4Var.b, new gm4(hm4Var.d, hm4Var.a));
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(HashMap map, PlayerActivity playerActivity) {
        super(1);
        this.R = 7;
        this.S = map;
    }
}

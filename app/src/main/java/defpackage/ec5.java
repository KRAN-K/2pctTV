package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ec5 extends lh5 {
    public final /* synthetic */ int o;
    public final /* synthetic */ sj3 p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ec5(sj3 sj3Var, Object obj, int i) {
        super(sj3Var, false);
        this.o = i;
        this.p = sj3Var;
        this.q = obj;
    }

    @Override // defpackage.lh5
    public final void p() {
        int i = this.o;
        int i2 = 0;
        Object obj = this.q;
        sj3 sj3Var = this.p;
        switch (i) {
            case 0:
                xe5 xe5Var = sj3Var.c;
                cf5 cf5VarQ = q();
                ja4 ja4Var = (ja4) obj;
                xe5Var.getClass();
                tw1 tw1Var = new tw1();
                long jB = xe5Var.b();
                try {
                    tw1Var.y(Long.valueOf(jB), "requestId");
                    tw1Var.y("EDIT_TRACKS_INFO", "type");
                    tw1Var.y(ja4Var.d(), "textTrackStyle");
                    tw1Var.y(Long.valueOf(xe5Var.o()), "mediaSessionId");
                    break;
                } catch (sw1 unused) {
                }
                xe5Var.c(jB, tw1Var.toString());
                xe5Var.q.a(jB, cf5VarQ);
                return;
            case 1:
                xe5 xe5Var2 = sj3Var.c;
                cf5 cf5VarQ2 = q();
                int[] iArr = (int[]) obj;
                xe5Var2.getClass();
                tw1 tw1Var2 = new tw1();
                long jB2 = xe5Var2.b();
                try {
                    tw1Var2.y(Long.valueOf(jB2), "requestId");
                    tw1Var2.y("QUEUE_GET_ITEMS", "type");
                    tw1Var2.y(Long.valueOf(xe5Var2.o()), "mediaSessionId");
                    rw1 rw1Var = new rw1();
                    int length = iArr.length;
                    while (i2 < length) {
                        rw1Var.put(Integer.valueOf(iArr[i2]));
                        i2++;
                    }
                    tw1Var2.y(rw1Var, "itemIds");
                    break;
                } catch (sw1 unused2) {
                }
                xe5Var2.c(jB2, tw1Var2.toString());
                xe5Var2.t.a(jB2, cf5VarQ2);
                return;
            case 2:
                xe5 xe5Var3 = sj3Var.c;
                cf5 cf5VarQ3 = q();
                yc2 yc2Var = (yc2) obj;
                xe5Var3.getClass();
                MediaInfo mediaInfo = yc2Var.R;
                od2 od2Var = yc2Var.S;
                if (mediaInfo == null && od2Var == null) {
                    throw new IllegalArgumentException("MediaInfo and MediaQueueData should not be both null");
                }
                long[] jArr = yc2Var.W;
                tw1 tw1Var3 = new tw1();
                try {
                    MediaInfo mediaInfo2 = yc2Var.R;
                    if (mediaInfo2 != null) {
                        tw1Var3.y(mediaInfo2.d(), "media");
                    }
                    if (od2Var != null) {
                        tw1Var3.y(od2Var.d(), "queueData");
                    }
                    tw1Var3.A(yc2Var.T, "autoplay");
                    long j = yc2Var.U;
                    if (j != -1) {
                        Pattern pattern = z50.a;
                        tw1Var3.y(Double.valueOf(j / 1000.0d), "currentTime");
                    }
                    tw1Var3.y(Double.valueOf(yc2Var.V), "playbackRate");
                    tw1Var3.A(yc2Var.Z, "credentials");
                    tw1Var3.A(yc2Var.a0, "credentialsType");
                    tw1Var3.A(yc2Var.b0, "atvCredentials");
                    tw1Var3.A(yc2Var.c0, "atvCredentialsType");
                    if (jArr != null) {
                        rw1 rw1Var2 = new rw1();
                        while (i2 < jArr.length) {
                            rw1Var2.l(i2, Long.valueOf(jArr[i2]));
                            i2++;
                        }
                        tw1Var3.y(rw1Var2, "activeTrackIds");
                    }
                    tw1Var3.A(yc2Var.Y, "customData");
                    tw1Var3.y(Long.valueOf(yc2Var.d0), "requestId");
                    break;
                } catch (sw1 e) {
                    a72 a72Var = yc2.e0;
                    Log.e(a72Var.a, a72Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    tw1Var3 = new tw1();
                }
                long jB3 = xe5Var3.b();
                try {
                    tw1Var3.y(Long.valueOf(jB3), "requestId");
                    tw1Var3.y("LOAD", "type");
                    break;
                } catch (sw1 unused3) {
                }
                xe5Var3.c(jB3, tw1Var3.toString());
                xe5Var3.j.a(jB3, cf5VarQ3);
                return;
            default:
                xe5 xe5Var4 = sj3Var.c;
                cf5 cf5VarQ4 = q();
                xe5Var4.getClass();
                tw1 tw1Var4 = new tw1();
                long jB4 = xe5Var4.b();
                long j2 = ((cg2) obj).a;
                try {
                    tw1Var4.y(Long.valueOf(jB4), "requestId");
                    tw1Var4.y("SEEK", "type");
                    tw1Var4.y(Long.valueOf(xe5Var4.o()), "mediaSessionId");
                    Pattern pattern2 = z50.a;
                    tw1Var4.y(Double.valueOf(j2 / 1000.0d), "currentTime");
                    break;
                } catch (sw1 unused4) {
                }
                xe5Var4.c(jB4, tw1Var4.toString());
                xe5Var4.g = Long.valueOf(j2);
                xe5Var4.m.a(jB4, new h93(xe5Var4, cf5VarQ4, 19));
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec5(sj3 sj3Var, int[] iArr) {
        super(sj3Var, true);
        this.o = 1;
        this.p = sj3Var;
        this.q = iArr;
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.api.CastMember;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.DevicesActivity;
import org.clipbox.player.ui.LockActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.ProfileEditActivity;
import org.clipbox.player.ui.RegisterActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rq extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq(int i, qj0 qj0Var, df1 df1Var, PlayerActivity playerActivity) {
        super(2, qj0Var);
        this.R = 20;
        this.T = df1Var;
        this.U = playerActivity;
        this.S = i;
    }

    private final Object d(Object obj) {
        qg3 qg3Var;
        Throwable th;
        Object objA;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            qg3 qg3Var2 = (qg3) this.U;
            try {
                me4 me4Var = me4.a;
                int i2 = qg3Var2.a;
                String str = qg3Var2.b;
                this.T = qg3Var2;
                this.S = 1;
                Object objQ0 = me4.a.q0(i2, 1, this, str);
                if (objQ0 == tk0Var) {
                    return tk0Var;
                }
                qg3Var = qg3Var2;
                obj = objQ0;
            } catch (Throwable th2) {
                qg3Var = qg3Var2;
                th = th2;
                objA = o56.a(th);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qg3Var = (qg3) this.T;
            try {
                o56.d(obj);
            } catch (Throwable th3) {
                th = th3;
                objA = o56.a(th);
            }
        }
        objA = (List) obj;
        if (objA instanceof dm3) {
            objA = j21.R;
        }
        return new qw2(qg3Var, objA);
    }

    private final Object f(Object obj) {
        RegisterActivity registerActivity = (RegisterActivity) this.U;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            mk4 mk4Var = mk4.a;
            String str = (String) this.T;
            this.S = 1;
            obj = mk4.b(registerActivity, str, this);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        String str2 = (String) obj;
        if (!registerActivity.isFinishing() && !registerActivity.isDestroyed()) {
            g5 g5Var = registerActivity.q0;
            if (g5Var == null) {
                xv1.q("binding");
                throw null;
            }
            g5Var.d.setText(str2);
        }
        return pu4.a;
    }

    private final Object g(Object obj) {
        jq3 jq3Var = (jq3) this.U;
        String str = (String) this.T;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            zq0 zq0Var = jw0.b;
            ip ipVar = new ip(str, null, 10);
            this.S = 1;
            obj = l46.g(zq0Var, ipVar, this);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            kq3.d.put(str, bitmap);
            if (xv1.a(jq3Var.a.getTag(), str)) {
                jq3Var.a.setImageBitmap(bitmap);
            }
        }
        return pu4.a;
    }

    private final Object h(Object obj) {
        Object objA;
        hc4 hc4Var = (hc4) this.U;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        try {
            if (i == 0) {
                o56.d(obj);
                me4 me4Var = me4.a;
                String str = hc4Var.a;
                this.S = 1;
                obj = me4.c(str, this);
                if (obj == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
            }
            objA = (TmdbMovie) obj;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        TmdbMovie tmdbMovie = (TmdbMovie) objA;
        if (tmdbMovie != null) {
            return new qw2(tmdbMovie, new Integer(hc4Var.b));
        }
        return null;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new rq(this.S, (String) this.T, (String) this.U, qj0Var);
            case 1:
                rq rqVar = new rq((BrowseActivity) this.U, qj0Var, 1);
                rqVar.T = obj;
                return rqVar;
            case 2:
                return new rq((String) this.T, (i50) this.U, qj0Var, 2);
            case 3:
                return new rq((String) this.T, (n60) this.U, qj0Var, 3);
            case 4:
                return new rq(4, qj0Var, (CategoryActivity) this.U, (String) this.T);
            case 5:
                rq rqVar2 = new rq((vz) this.U, qj0Var, 5);
                rqVar2.T = obj;
                return rqVar2;
            case 6:
                rq rqVar3 = new rq((ClipBoxApplication) this.U, qj0Var, 6);
                rqVar3.T = obj;
                return rqVar3;
            case 7:
                rq rqVar4 = new rq((rh0) this.U, qj0Var, 7);
                rqVar4.T = obj;
                return rqVar4;
            case 8:
                return new rq((DetailActivity) this.T, (MovieInfo) this.U, qj0Var, 8);
            case 9:
                return new rq((String) this.T, (DevicesActivity) this.U, qj0Var, 9);
            case 10:
                return new rq(10, qj0Var, (il1) this.U, (String) this.T);
            case 11:
                return new rq((String) this.T, (fn1) this.U, qj0Var, 11);
            case 12:
                return new rq(12, qj0Var, (LockActivity) this.U, (String) this.T);
            case 13:
                return new rq(13, qj0Var, (uo2) this.U, (String) this.T);
            case 14:
                return new rq(14, qj0Var, (ImageView) this.U, (String) this.T);
            case 15:
                return new rq((MyListActivity) this.U, qj0Var, 15);
            case 16:
                return new rq((PlayerActivity) this.T, (m90) this.U, qj0Var, 16);
            case 17:
                rq rqVar5 = new rq((MovieInfo) this.U, qj0Var, 17);
                rqVar5.T = obj;
                return rqVar5;
            case 18:
                return new rq((y50) this.T, (PlayerActivity) this.U, qj0Var, 18);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new rq((String) this.T, (MovieInfo) this.U, qj0Var, 19);
            case 20:
                return new rq(this.S, qj0Var, (df1) this.T, (PlayerActivity) this.U);
            case 21:
                return new rq((rf1) this.T, (MovieInfo) this.U, qj0Var, 21);
            case 22:
                return new rq((String) this.T, (PremiumActivity) this.U, qj0Var, 22);
            case 23:
                return new rq((ProfileEditActivity) this.T, (xb3) this.U, qj0Var, 23);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                rq rqVar6 = new rq((qg3) this.U, qj0Var, 24);
                rqVar6.T = obj;
                return rqVar6;
            case 25:
                return new rq(25, qj0Var, (RegisterActivity) this.U, (String) this.T);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                rq rqVar7 = new rq((rf1) this.U, qj0Var, 26);
                rqVar7.T = obj;
                return rqVar7;
            case 27:
                return new rq((String) this.T, (jq3) this.U, qj0Var, 27);
            case 28:
                rq rqVar8 = new rq((hc4) this.U, qj0Var, 28);
                rqVar8.T = obj;
                return rqVar8;
            default:
                return new rq((CastMember) this.U, qj0Var, 29);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 3:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 4:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 5:
                return ((rq) create((ib3) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 6:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 7:
                return ((rq) create((ib3) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 8:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 9:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 10:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 11:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 12:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 13:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 14:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 15:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 16:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 17:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 18:
                ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
                return tk0.R;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 20:
                rq rqVar = (rq) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var = pu4.a;
                rqVar.invokeSuspend(pu4Var);
                return pu4Var;
            case 21:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 22:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 23:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 25:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 27:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 28:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((rq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x02e7 A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0303 A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x031d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0320 A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0326 A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0333 A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x033d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0343  */
    /* JADX WARN: Code duplicated, block: B:154:0x0344  */
    /* JADX WARN: Code duplicated, block: B:158:0x0355 A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0359 A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0360  */
    /* JADX WARN: Code duplicated, block: B:165:0x0369 A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x037b A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0388 A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0399  */
    /* JADX WARN: Code duplicated, block: B:175:0x03a3 A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x03a7 A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x03ab A[Catch: all -> 0x0314, TryCatch #3 {all -> 0x0314, blocks: (B:124:0x02d9, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:132:0x02f3, B:134:0x0303, B:136:0x030f, B:139:0x0317, B:143:0x0320, B:145:0x0326, B:148:0x032d, B:150:0x0333, B:156:0x0346, B:158:0x0355, B:160:0x0359, B:163:0x0361, B:165:0x0369, B:166:0x036c, B:168:0x037b, B:170:0x0388, B:174:0x039f, B:175:0x03a3, B:176:0x03a6, B:177:0x03a7, B:178:0x03aa, B:179:0x03ab, B:180:0x03ae), top: B:539:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x03bc A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:183:0x03ba -> B:185:0x03bd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:126:0x02e7
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 2674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rq(int i, qj0 qj0Var, Object obj, String str) {
        super(2, qj0Var);
        this.R = i;
        this.U = obj;
        this.T = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq(int i, String str, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 0;
        this.S = i;
        this.T = str;
        this.U = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rq(Object obj, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rq(Object obj, Object obj2, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = obj;
        this.U = obj2;
    }
}

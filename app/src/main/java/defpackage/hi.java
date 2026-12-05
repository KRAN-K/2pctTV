package defpackage;

import android.os.Process;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hi extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hi(int i, int i2, qj0 qj0Var) {
        super(i, qj0Var);
        this.R = i2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                hi hiVar = new hi(2, 0, qj0Var);
                hiVar.T = obj;
                return hiVar;
            case 1:
                hi hiVar2 = new hi(2, 1, qj0Var);
                hiVar2.T = obj;
                return hiVar2;
            case 2:
                hi hiVar3 = new hi(2, 2, qj0Var);
                hiVar3.T = obj;
                return hiVar3;
            case 3:
                hi hiVar4 = new hi(2, 3, qj0Var);
                hiVar4.T = obj;
                return hiVar4;
            case 4:
                hi hiVar5 = new hi(2, 4, qj0Var);
                hiVar5.T = obj;
                return hiVar5;
            case 5:
                hi hiVar6 = new hi(2, 5, qj0Var);
                hiVar6.T = obj;
                return hiVar6;
            case 6:
                hi hiVar7 = new hi(2, 6, qj0Var);
                hiVar7.T = obj;
                return hiVar7;
            case 7:
                hi hiVar8 = new hi(2, 7, qj0Var);
                hiVar8.T = obj;
                return hiVar8;
            case 8:
                hi hiVar9 = new hi(2, 8, qj0Var);
                hiVar9.T = obj;
                return hiVar9;
            case 9:
                hi hiVar10 = new hi(2, 9, qj0Var);
                hiVar10.T = obj;
                return hiVar10;
            case 10:
                hi hiVar11 = new hi(2, 10, qj0Var);
                hiVar11.T = obj;
                return hiVar11;
            case 11:
                hi hiVar12 = new hi(2, 11, qj0Var);
                hiVar12.T = obj;
                return hiVar12;
            case 12:
                hi hiVar13 = new hi(2, 12, qj0Var);
                hiVar13.T = obj;
                return hiVar13;
            case 13:
                hi hiVar14 = new hi(2, 13, qj0Var);
                hiVar14.T = obj;
                return hiVar14;
            case 14:
                hi hiVar15 = new hi(2, 14, qj0Var);
                hiVar15.T = obj;
                return hiVar15;
            case 15:
                hi hiVar16 = new hi(2, 15, qj0Var);
                hiVar16.T = obj;
                return hiVar16;
            case 16:
                hi hiVar17 = new hi(2, 16, qj0Var);
                hiVar17.T = obj;
                return hiVar17;
            case 17:
                hi hiVar18 = new hi(2, 17, qj0Var);
                hiVar18.T = obj;
                return hiVar18;
            case 18:
                hi hiVar19 = new hi(2, 18, qj0Var);
                hiVar19.T = obj;
                return hiVar19;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                hi hiVar20 = new hi(2, 19, qj0Var);
                hiVar20.T = obj;
                return hiVar20;
            case 20:
                hi hiVar21 = new hi(2, 20, qj0Var);
                hiVar21.T = obj;
                return hiVar21;
            case 21:
                hi hiVar22 = new hi(2, 21, qj0Var);
                hiVar22.T = obj;
                return hiVar22;
            case 22:
                hi hiVar23 = new hi(2, 22, qj0Var);
                hiVar23.T = obj;
                return hiVar23;
            case 23:
                hi hiVar24 = new hi(2, 23, qj0Var);
                hiVar24.T = obj;
                return hiVar24;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                hi hiVar25 = new hi(2, 24, qj0Var);
                hiVar25.T = obj;
                return hiVar25;
            case 25:
                hi hiVar26 = new hi(2, 25, qj0Var);
                hiVar26.T = obj;
                return hiVar26;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                hi hiVar27 = new hi(2, 26, qj0Var);
                hiVar27.T = obj;
                return hiVar27;
            case 27:
                hi hiVar28 = new hi(2, 27, qj0Var);
                hiVar28.T = obj;
                return hiVar28;
            case 28:
                hi hiVar29 = new hi(2, 28, qj0Var);
                hiVar29.T = obj;
                return hiVar29;
            default:
                hi hiVar30 = new hi(2, 29, qj0Var);
                hiVar30.T = obj;
                return hiVar30;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((hi) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((hi) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((hi) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 3:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 4:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 5:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 6:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 7:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 8:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 9:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 10:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 11:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 12:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 13:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 14:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 15:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 16:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 17:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 18:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 20:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 21:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 22:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 23:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 25:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 27:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 28:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((hi) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        go2 go2Var;
        go2 go2Var2;
        go2 go2Var3;
        Object objF;
        Object objB;
        String quality;
        Object objK;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                try {
                    try {
                        if (i == 0) {
                            o56.d(obj);
                            jo2 jo2Var = ni.f;
                            this.T = jo2Var;
                            this.S = 1;
                            Object objD = jo2Var.d(this);
                            go2Var = jo2Var;
                            if (objD == tk0Var) {
                                return tk0Var;
                            }
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                go2Var2 = (go2) this.T;
                                try {
                                    o56.d(obj);
                                    go2Var3 = go2Var2;
                                    ((jo2) go2Var3).e(null);
                                    return pu4.a;
                                } catch (Throwable th) {
                                    th = th;
                                    ((jo2) go2Var2).e(null);
                                    throw th;
                                }
                            }
                            go2 go2Var4 = (go2) this.T;
                            o56.d(obj);
                            go2Var = go2Var4;
                        }
                        ni niVar = ni.a;
                        this.T = go2Var;
                        this.S = 2;
                        if (niVar.c(true, true, this) == tk0Var) {
                            return tk0Var;
                        }
                        go2Var3 = go2Var;
                        ((jo2) go2Var3).e(null);
                        return pu4.a;
                    } catch (Throwable th2) {
                        th = th2;
                        go2Var2 = go2Var;
                        ((jo2) go2Var2).e(null);
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        o56.a(th3);
                    } finally {
                        ni niVar2 = ni.a;
                        ni.j = false;
                    }
                    break;
                }
                break;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            o56.d(obj);
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            o56.d(obj);
                            objF = obj;
                        }
                        return pu4.a;
                    }
                    o56.d(obj);
                    me4 me4Var = me4.a;
                    this.S = 1;
                    if (me4Var.F("movie", this) == tk0Var2) {
                        return tk0Var2;
                    }
                    me4 me4Var2 = me4.a;
                    this.S = 2;
                    objF = me4Var2.F("tv", this);
                    if (objF == tk0Var2) {
                        return tk0Var2;
                    }
                    break;
                } catch (Throwable th4) {
                    o56.a(th4);
                }
                return pu4.a;
            case 2:
                tk0 tk0Var3 = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    this.T = (sk0) this.T;
                    this.S = 1;
                    if (x86.a(6000L, this) == tk0Var3) {
                        return tk0Var3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                Process.setThreadPriority(10);
                try {
                    zd3 zd3Var = zd3.a;
                    new Integer(zd3.h().size());
                    break;
                } catch (Throwable th5) {
                    o56.a(th5);
                }
                try {
                    new Integer(((Map) q12.a.getValue()).size());
                    break;
                } catch (Throwable th6) {
                    o56.a(th6);
                }
                Process.setThreadPriority(0);
                return pu4.a;
            case 3:
                tk0 tk0Var4 = tk0.R;
                int i4 = this.S;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD = c41.d();
                o12 o12VarT = b41VarD != null ? b41VarD.t() : null;
                Object objB2 = o12VarT != null ? o12VarT.b(movieInfo, null, "Citadel", this) : null;
                return objB2 == tk0Var4 ? tk0Var4 : objB2;
            case 4:
                tk0 tk0Var5 = tk0.R;
                int i5 = this.S;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo2 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD2 = c41.d();
                o12 o12VarI = b41VarD2 != null ? b41VarD2.i() : null;
                Object objB3 = o12VarI != null ? o12VarI.b(movieInfo2, null, "VidSrcBuzz", this) : null;
                return objB3 == tk0Var5 ? tk0Var5 : objB3;
            case 5:
                tk0 tk0Var6 = tk0.R;
                int i6 = this.S;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo3 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD3 = c41.d();
                uv3 uv3VarF = b41VarD3 != null ? b41VarD3.f() : null;
                Object objC = uv3VarF != null ? uv3VarF.c(movieInfo3, this) : null;
                return objC == tk0Var6 ? tk0Var6 : objC;
            case 6:
                tk0 tk0Var7 = tk0.R;
                int i7 = this.S;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo4 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD4 = c41.d();
                uv3 uv3VarB = b41VarD4 != null ? b41VarD4.b() : null;
                Object objC2 = uv3VarB != null ? uv3VarB.c(movieInfo4, this) : null;
                return objC2 == tk0Var7 ? tk0Var7 : objC2;
            case 7:
                tk0 tk0Var8 = tk0.R;
                int i8 = this.S;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo5 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD5 = c41.d();
                zx4 zx4VarE = b41VarD5 != null ? b41VarD5.e() : null;
                Object objB4 = zx4VarE != null ? zx4VarE.b(movieInfo5, TranslateLanguage.ENGLISH, "VidRockNet", this) : null;
                return objB4 == tk0Var8 ? tk0Var8 : objB4;
            case 8:
                tk0 tk0Var9 = tk0.R;
                int i9 = this.S;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo6 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD6 = c41.d();
                uv3 uv3VarJ = b41VarD6 != null ? b41VarD6.j() : null;
                Object objC3 = uv3VarJ != null ? uv3VarJ.c(movieInfo6, this) : null;
                return objC3 == tk0Var9 ? tk0Var9 : objC3;
            case 9:
                tk0 tk0Var10 = tk0.R;
                int i10 = this.S;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo7 = (MovieInfo) this.T;
                Set set = q21.a;
                this.S = 1;
                p21 p21VarA = q21.a();
                Object objL = p21VarA != null ? p21VarA.l(movieInfo7, this) : null;
                return objL == tk0Var10 ? tk0Var10 : objL;
            case 10:
                tk0 tk0Var11 = tk0.R;
                int i11 = this.S;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo8 = (MovieInfo) this.T;
                Set set2 = q21.a;
                this.S = 1;
                p21 p21VarA2 = q21.a();
                Object objC4 = p21VarA2 != null ? p21VarA2.c(movieInfo8, this) : null;
                return objC4 == tk0Var11 ? tk0Var11 : objC4;
            case 11:
                tk0 tk0Var12 = tk0.R;
                int i12 = this.S;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo9 = (MovieInfo) this.T;
                Set set3 = q21.a;
                this.S = 1;
                p21 p21VarA3 = q21.a();
                Object objB5 = p21VarA3 != null ? p21VarA3.b(movieInfo9, this) : null;
                return objB5 == tk0Var12 ? tk0Var12 : objB5;
            case 12:
                tk0 tk0Var13 = tk0.R;
                int i13 = this.S;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo10 = (MovieInfo) this.T;
                Set set4 = q21.a;
                this.S = 1;
                p21 p21VarA4 = q21.a();
                Object objJ = p21VarA4 != null ? p21VarA4.j(movieInfo10, this) : null;
                return objJ == tk0Var13 ? tk0Var13 : objJ;
            case 13:
                tk0 tk0Var14 = tk0.R;
                int i14 = this.S;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo11 = (MovieInfo) this.T;
                Set set5 = q21.a;
                this.S = 1;
                p21 p21VarA5 = q21.a();
                Object objA = p21VarA5 != null ? p21VarA5.a(movieInfo11, this) : null;
                return objA == tk0Var14 ? tk0Var14 : objA;
            case 14:
                tk0 tk0Var15 = tk0.R;
                int i15 = this.S;
                if (i15 == 0) {
                    o56.d(obj);
                    MovieInfo movieInfo12 = (MovieInfo) this.T;
                    this.S = 1;
                    b41 b41VarD7 = c41.d();
                    objB = b41VarD7 != null ? b41VarD7.g().b(movieInfo12, this) : null;
                    if (objB == tk0Var15) {
                        return tk0Var15;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objB = obj;
                }
                StreamSource streamSource = (StreamSource) objB;
                if (streamSource == null) {
                    return null;
                }
                Set set6 = q21.a;
                String url = streamSource.getUrl();
                Map<String, String> headers = streamSource.getHeaders();
                xv1.f(url, "url");
                xv1.f(headers, "headers");
                p21 p21VarA6 = q21.a();
                Integer numD = p21VarA6 != null ? p21VarA6.d(url, headers, true) : null;
                if (numD == null) {
                    return null;
                }
                Integer num = new Integer(numD.intValue());
                Integer num2 = num.intValue() > 0 ? num : null;
                if (num2 == null || (quality = num2.toString()) == null) {
                    quality = streamSource.getQuality();
                }
                return StreamSource.copy$default(streamSource, null, null, quality, null, null, null, 0, 123, null);
            case 15:
                tk0 tk0Var16 = tk0.R;
                int i16 = this.S;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo13 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD8 = c41.d();
                uv3 uv3VarQ = b41VarD8 != null ? b41VarD8.q() : null;
                Object objC5 = uv3VarQ != null ? uv3VarQ.c(movieInfo13, this) : null;
                return objC5 == tk0Var16 ? tk0Var16 : objC5;
            case 16:
                tk0 tk0Var17 = tk0.R;
                int i17 = this.S;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo14 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD9 = c41.d();
                v90 v90VarU = b41VarD9 != null ? b41VarD9.u() : null;
                Object objB6 = v90VarU != null ? v90VarU.b(movieInfo14, this) : null;
                return objB6 == tk0Var17 ? tk0Var17 : objB6;
            case 17:
                tk0 tk0Var18 = tk0.R;
                int i18 = this.S;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo15 = (MovieInfo) this.T;
                Set set7 = q21.a;
                this.S = 1;
                p21 p21VarA7 = q21.a();
                Object objA2 = p21VarA7 != null ? p21VarA7.a(movieInfo15, this) : null;
                return objA2 == tk0Var18 ? tk0Var18 : objA2;
            case 18:
                tk0 tk0Var19 = tk0.R;
                int i19 = this.S;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo16 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD10 = c41.d();
                uv3 uv3VarQ2 = b41VarD10 != null ? b41VarD10.q() : null;
                Object objC6 = uv3VarQ2 != null ? uv3VarQ2.c(movieInfo16, this) : null;
                return objC6 == tk0Var19 ? tk0Var19 : objC6;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                tk0 tk0Var20 = tk0.R;
                int i20 = this.S;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo17 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD11 = c41.d();
                v90 v90VarU2 = b41VarD11 != null ? b41VarD11.u() : null;
                Object objB7 = v90VarU2 != null ? v90VarU2.b(movieInfo17, this) : null;
                return objB7 == tk0Var20 ? tk0Var20 : objB7;
            case 20:
                tk0 tk0Var21 = tk0.R;
                int i21 = this.S;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo18 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD12 = c41.d();
                o12 o12VarT2 = b41VarD12 != null ? b41VarD12.t() : null;
                Object objB8 = o12VarT2 != null ? o12VarT2.b(movieInfo18, null, "Citadel", this) : null;
                return objB8 == tk0Var21 ? tk0Var21 : objB8;
            case 21:
                tk0 tk0Var22 = tk0.R;
                int i22 = this.S;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo19 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD13 = c41.d();
                o12 o12VarI2 = b41VarD13 != null ? b41VarD13.i() : null;
                Object objB9 = o12VarI2 != null ? o12VarI2.b(movieInfo19, null, "VidSrcBuzz", this) : null;
                return objB9 == tk0Var22 ? tk0Var22 : objB9;
            case 22:
                tk0 tk0Var23 = tk0.R;
                int i23 = this.S;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo20 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD14 = c41.d();
                uv3 uv3VarF2 = b41VarD14 != null ? b41VarD14.f() : null;
                Object objC7 = uv3VarF2 != null ? uv3VarF2.c(movieInfo20, this) : null;
                return objC7 == tk0Var23 ? tk0Var23 : objC7;
            case 23:
                tk0 tk0Var24 = tk0.R;
                int i24 = this.S;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo21 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD15 = c41.d();
                uv3 uv3VarJ2 = b41VarD15 != null ? b41VarD15.j() : null;
                Object objC8 = uv3VarJ2 != null ? uv3VarJ2.c(movieInfo21, this) : null;
                return objC8 == tk0Var24 ? tk0Var24 : objC8;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                tk0 tk0Var25 = tk0.R;
                int i25 = this.S;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo22 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD16 = c41.d();
                Object objB10 = b41VarD16 != null ? b41VarD16.g().b(movieInfo22, this) : null;
                return objB10 == tk0Var25 ? tk0Var25 : objB10;
            case 25:
                tk0 tk0Var26 = tk0.R;
                int i26 = this.S;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo23 = (MovieInfo) this.T;
                Set set8 = q21.a;
                this.S = 1;
                p21 p21VarA8 = q21.a();
                Object objG = p21VarA8 != null ? p21VarA8.g(movieInfo23, "VidCore", this) : null;
                return objG == tk0Var26 ? tk0Var26 : objG;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                tk0 tk0Var27 = tk0.R;
                int i27 = this.S;
                if (i27 == 0) {
                    o56.d(obj);
                    MovieInfo movieInfo24 = (MovieInfo) this.T;
                    df6 df6Var = df6.a0;
                    this.S = 1;
                    objK = df6Var.k(movieInfo24, this);
                    if (objK == tk0Var27) {
                        return tk0Var27;
                    }
                } else {
                    if (i27 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objK = obj;
                }
                return ic0.V((List) objK);
            case 27:
                tk0 tk0Var28 = tk0.R;
                int i28 = this.S;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo25 = (MovieInfo) this.T;
                Set set9 = q21.a;
                this.S = 1;
                p21 p21VarA9 = q21.a();
                Object objL2 = p21VarA9 != null ? p21VarA9.l(movieInfo25, this) : null;
                return objL2 == tk0Var28 ? tk0Var28 : objL2;
            case 28:
                tk0 tk0Var29 = tk0.R;
                int i29 = this.S;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo26 = (MovieInfo) this.T;
                Set set10 = q21.a;
                this.S = 1;
                p21 p21VarA10 = q21.a();
                Object objC9 = p21VarA10 != null ? p21VarA10.c(movieInfo26, this) : null;
                return objC9 == tk0Var29 ? tk0Var29 : objC9;
            default:
                tk0 tk0Var30 = tk0.R;
                int i30 = this.S;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo27 = (MovieInfo) this.T;
                Set set11 = q21.a;
                this.S = 1;
                p21 p21VarA11 = q21.a();
                Object objB11 = p21VarA11 != null ? p21VarA11.b(movieInfo27, this) : null;
                return objB11 == tk0Var30 ? tk0Var30 : objB11;
        }
    }
}

package defpackage;

import android.graphics.Bitmap;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tw extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ TmdbMovie U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tw(TmdbMovie tmdbMovie, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = tmdbMovie;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                tw twVar = new tw(this.U, qj0Var, 0);
                twVar.T = obj;
                return twVar;
            case 1:
                tw twVar2 = new tw(this.U, qj0Var, 1);
                twVar2.T = obj;
                return twVar2;
            case 2:
                tw twVar3 = new tw(this.U, qj0Var, 2);
                twVar3.T = obj;
                return twVar3;
            case 3:
                tw twVar4 = new tw(this.U, qj0Var, 3);
                twVar4.T = obj;
                return twVar4;
            default:
                tw twVar5 = new tw(this.U, qj0Var, 4);
                twVar5.T = obj;
                return twVar5;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((tw) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        Object objA3;
        Object objA4;
        Object objA5;
        int i = this.R;
        pu4 pu4Var = pu4.a;
        TmdbMovie tmdbMovie = this.U;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    sk0 sk0Var = (sk0) this.T;
                    me4 me4Var = me4.a;
                    int id = tmdbMovie.getId();
                    String mediaType = tmdbMovie.getMediaType();
                    this.T = sk0Var;
                    this.S = 1;
                    if (me4.z(id, mediaType, this) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                String backdropUrl = tmdbMovie.getBackdropUrl();
                if (backdropUrl == null) {
                    backdropUrl = tmdbMovie.getPosterUrl();
                }
                if (backdropUrl == null) {
                    return pu4Var;
                }
                x83 x83Var = x83.a;
                if (x83.c(backdropUrl)) {
                    return pu4Var;
                }
                try {
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    InputStream inputStreamE = v04.e(backdropUrl);
                    if (inputStreamE != null) {
                        try {
                            objA = x83.a(0, v46.b(inputStreamE));
                            inputStreamE.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                s66.a(inputStreamE, th);
                                throw th2;
                            }
                        }
                    } else {
                        objA = null;
                    }
                } catch (Throwable th3) {
                    objA = o56.a(th3);
                }
                Bitmap bitmap = (Bitmap) (objA instanceof dm3 ? null : objA);
                if (bitmap == null) {
                    return pu4Var;
                }
                x83 x83Var2 = x83.a;
                x83.d(backdropUrl, bitmap);
                return pu4Var;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    sk0 sk0Var2 = (sk0) this.T;
                    me4 me4Var2 = me4.a;
                    int id2 = tmdbMovie.getId();
                    String mediaType2 = tmdbMovie.getMediaType();
                    this.T = sk0Var2;
                    this.S = 1;
                    if (me4.z(id2, mediaType2, this) == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                String backdropUrl2 = tmdbMovie.getBackdropUrl();
                if (backdropUrl2 == null) {
                    backdropUrl2 = tmdbMovie.getPosterUrl();
                }
                if (backdropUrl2 == null) {
                    return pu4Var;
                }
                x83 x83Var3 = x83.a;
                if (x83.c(backdropUrl2)) {
                    return pu4Var;
                }
                try {
                    ConcurrentHashMap concurrentHashMap2 = v04.a;
                    InputStream inputStreamE2 = v04.e(backdropUrl2);
                    if (inputStreamE2 != null) {
                        try {
                            objA2 = x83.a(0, v46.b(inputStreamE2));
                            inputStreamE2.close();
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                s66.a(inputStreamE2, th4);
                                throw th5;
                            }
                        }
                    } else {
                        objA2 = null;
                    }
                } catch (Throwable th6) {
                    objA2 = o56.a(th6);
                }
                Bitmap bitmap2 = (Bitmap) (objA2 instanceof dm3 ? null : objA2);
                if (bitmap2 == null) {
                    return pu4Var;
                }
                x83 x83Var4 = x83.a;
                x83.d(backdropUrl2, bitmap2);
                return pu4Var;
            case 2:
                tk0 tk0Var3 = tk0.R;
                int i4 = this.S;
                if (i4 == 0) {
                    o56.d(obj);
                    sk0 sk0Var3 = (sk0) this.T;
                    me4 me4Var3 = me4.a;
                    int id3 = tmdbMovie.getId();
                    String mediaType3 = tmdbMovie.getMediaType();
                    this.T = sk0Var3;
                    this.S = 1;
                    if (me4.z(id3, mediaType3, this) == tk0Var3) {
                        return tk0Var3;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                String backdropUrl3 = tmdbMovie.getBackdropUrl();
                if (backdropUrl3 == null) {
                    backdropUrl3 = tmdbMovie.getPosterUrl();
                }
                if (backdropUrl3 == null) {
                    return pu4Var;
                }
                x83 x83Var5 = x83.a;
                if (x83.c(backdropUrl3)) {
                    return pu4Var;
                }
                try {
                    ConcurrentHashMap concurrentHashMap3 = v04.a;
                    InputStream inputStreamE3 = v04.e(backdropUrl3);
                    if (inputStreamE3 != null) {
                        try {
                            objA3 = x83.a(0, v46.b(inputStreamE3));
                            inputStreamE3.close();
                        } catch (Throwable th7) {
                            try {
                                throw th7;
                            } catch (Throwable th8) {
                                s66.a(inputStreamE3, th7);
                                throw th8;
                            }
                        }
                    } else {
                        objA3 = null;
                    }
                } catch (Throwable th9) {
                    objA3 = o56.a(th9);
                }
                Bitmap bitmap3 = (Bitmap) (objA3 instanceof dm3 ? null : objA3);
                if (bitmap3 == null) {
                    return pu4Var;
                }
                x83 x83Var6 = x83.a;
                x83.d(backdropUrl3, bitmap3);
                return pu4Var;
            case 3:
                tk0 tk0Var4 = tk0.R;
                int i5 = this.S;
                if (i5 == 0) {
                    o56.d(obj);
                    sk0 sk0Var4 = (sk0) this.T;
                    me4 me4Var4 = me4.a;
                    int id4 = tmdbMovie.getId();
                    String mediaType4 = tmdbMovie.getMediaType();
                    this.T = sk0Var4;
                    this.S = 1;
                    if (me4.z(id4, mediaType4, this) == tk0Var4) {
                        return tk0Var4;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                String backdropUrl4 = tmdbMovie.getBackdropUrl();
                if (backdropUrl4 == null) {
                    backdropUrl4 = tmdbMovie.getPosterUrl();
                }
                if (backdropUrl4 == null) {
                    return pu4Var;
                }
                x83 x83Var7 = x83.a;
                if (x83.c(backdropUrl4)) {
                    return pu4Var;
                }
                try {
                    ConcurrentHashMap concurrentHashMap4 = v04.a;
                    InputStream inputStreamE4 = v04.e(backdropUrl4);
                    if (inputStreamE4 != null) {
                        try {
                            objA4 = x83.a(0, v46.b(inputStreamE4));
                            inputStreamE4.close();
                        } catch (Throwable th10) {
                            try {
                                throw th10;
                            } catch (Throwable th11) {
                                s66.a(inputStreamE4, th10);
                                throw th11;
                            }
                        }
                    } else {
                        objA4 = null;
                    }
                } catch (Throwable th12) {
                    objA4 = o56.a(th12);
                }
                Bitmap bitmap4 = (Bitmap) (objA4 instanceof dm3 ? null : objA4);
                if (bitmap4 == null) {
                    return pu4Var;
                }
                x83 x83Var8 = x83.a;
                x83.d(backdropUrl4, bitmap4);
                return pu4Var;
            default:
                tk0 tk0Var5 = tk0.R;
                int i6 = this.S;
                if (i6 == 0) {
                    o56.d(obj);
                    sk0 sk0Var5 = (sk0) this.T;
                    me4 me4Var5 = me4.a;
                    int id5 = tmdbMovie.getId();
                    String mediaType5 = tmdbMovie.getMediaType();
                    this.T = sk0Var5;
                    this.S = 1;
                    if (me4.z(id5, mediaType5, this) == tk0Var5) {
                        return tk0Var5;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                String backdropUrl5 = tmdbMovie.getBackdropUrl();
                if (backdropUrl5 == null) {
                    backdropUrl5 = tmdbMovie.getPosterUrl();
                }
                if (backdropUrl5 == null) {
                    return pu4Var;
                }
                x83 x83Var9 = x83.a;
                if (x83.c(backdropUrl5)) {
                    return pu4Var;
                }
                try {
                    ConcurrentHashMap concurrentHashMap5 = v04.a;
                    InputStream inputStreamE5 = v04.e(backdropUrl5);
                    if (inputStreamE5 != null) {
                        try {
                            objA5 = x83.a(0, v46.b(inputStreamE5));
                            inputStreamE5.close();
                        } catch (Throwable th13) {
                            try {
                                throw th13;
                            } catch (Throwable th14) {
                                s66.a(inputStreamE5, th13);
                                throw th14;
                            }
                        }
                    } else {
                        objA5 = null;
                    }
                } catch (Throwable th15) {
                    objA5 = o56.a(th15);
                }
                Bitmap bitmap5 = (Bitmap) (objA5 instanceof dm3 ? null : objA5);
                if (bitmap5 == null) {
                    return pu4Var;
                }
                x83 x83Var10 = x83.a;
                x83.d(backdropUrl5, bitmap5);
                return pu4Var;
        }
    }
}

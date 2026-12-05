package defpackage;

import java.util.List;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zc4 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ TmdbMovie T;
    public final /* synthetic */ List U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ ClipBoxApplication X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc4(boolean z, TmdbMovie tmdbMovie, List list, boolean z2, boolean z3, ClipBoxApplication clipBoxApplication, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = z;
        this.T = tmdbMovie;
        this.U = list;
        this.V = z2;
        this.W = z3;
        this.X = clipBoxApplication;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new zc4(this.S, this.T, this.U, this.V, this.W, this.X, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((zc4) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code duplicated, block: B:23:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        String str;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        boolean z = true;
        TmdbMovie tmdbMovie = this.T;
        if (i == 0) {
            o56.d(obj);
            if (this.S) {
                me4 me4Var = me4.a;
                int id = tmdbMovie.getId();
                String mediaType = tmdbMovie.getMediaType();
                this.R = 1;
                obj = me4Var.v(id, this, mediaType);
                if (obj == tk0Var) {
                    return tk0Var;
                }
            } else {
                str = (String) me4.q.get(new Integer(tmdbMovie.getId()));
            }
            if (str == null) {
                this.U.add(new qw2(new Integer(tmdbMovie.getId()), tmdbMovie.getMediaType()));
            }
            if (!this.V) {
                me4 me4Var2 = me4.a;
                if (!me4.S(str)) {
                    if (!this.W) {
                        z = false;
                    } else if (str != null) {
                        List list = ix2.a;
                        if (!ix2.b(this.X, str)) {
                            z = false;
                        }
                    }
                }
            } else if (!this.W) {
                z = false;
            } else if (str != null) {
                List list2 = ix2.a;
                if (!ix2.b(this.X, str)) {
                    z = false;
                }
            }
            return new qw2(tmdbMovie, Boolean.valueOf(z));
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o56.d(obj);
        str = (String) obj;
        if (str == null) {
            this.U.add(new qw2(new Integer(tmdbMovie.getId()), tmdbMovie.getMediaType()));
        }
        if (!this.V) {
            me4 me4Var3 = me4.a;
            if (!me4.S(str)) {
                if (!this.W) {
                    z = false;
                } else if (str != null) {
                    List list3 = ix2.a;
                    if (!ix2.b(this.X, str)) {
                        z = false;
                    }
                }
            }
        } else if (!this.W) {
            z = false;
        } else if (str != null) {
            List list4 = ix2.a;
            if (!ix2.b(this.X, str)) {
                z = false;
            }
        }
        return new qw2(tmdbMovie, Boolean.valueOf(z));
    }
}

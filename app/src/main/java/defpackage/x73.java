package defpackage;

import android.content.Context;
import java.io.Serializable;
import java.util.List;
import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x73 extends v54 implements rf1 {
    public or3 R;
    public Context S;
    public z73 T;
    public String U;
    public String V;
    public MovieInfo W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ z73 a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ MovieInfo d0;
    public final /* synthetic */ z5 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x73(Context context, z73 z73Var, String str, String str2, MovieInfo movieInfo, z5 z5Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.Z = context;
        this.a0 = z73Var;
        this.b0 = str;
        this.c0 = str2;
        this.d0 = movieInfo;
        this.e0 = z5Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        x73 x73Var = new x73(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, qj0Var);
        x73Var.Y = obj;
        return x73Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((x73) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws Throwable {
        sk0 sk0Var;
        String str;
        z73 z73Var;
        Context context;
        String str2;
        MovieInfo movieInfo;
        or3 or3Var;
        or3 or3Var2;
        Integer season;
        Integer episode;
        x73 x73Var;
        Throwable th;
        or3 or3Var3;
        List listO0;
        z5 z5Var;
        tk0 tk0Var = tk0.R;
        int i = this.X;
        try {
            try {
                if (i == 0) {
                    o56.d(obj);
                    sk0Var = (sk0) this.Y;
                    rr3 rr3Var = y73.i;
                    this.Y = sk0Var;
                    this.R = rr3Var;
                    Context context2 = this.Z;
                    this.S = context2;
                    z73 z73Var2 = this.a0;
                    this.T = z73Var2;
                    String str3 = this.b0;
                    this.U = str3;
                    String str4 = this.c0;
                    this.V = str4;
                    MovieInfo movieInfo2 = this.d0;
                    this.W = movieInfo2;
                    this.X = 1;
                    if (rr3Var.a(this) != tk0Var) {
                        str = str3;
                        z73Var = z73Var2;
                        context = context2;
                        str2 = str4;
                        movieInfo = movieInfo2;
                        or3Var = rr3Var;
                    }
                    return tk0Var;
                }
                if (i == 1) {
                    movieInfo = this.W;
                    String str5 = this.V;
                    String str6 = this.U;
                    z73 z73Var3 = this.T;
                    Context context3 = this.S;
                    or3 or3Var4 = this.R;
                    sk0Var = (sk0) this.Y;
                    o56.d(obj);
                    str2 = str5;
                    context = context3;
                    str = str6;
                    z73Var = z73Var3;
                    or3Var = or3Var4;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    or3 or3Var5 = this.R;
                    try {
                        o56.d(obj);
                        x73Var = this;
                        or3Var2 = or3Var5;
                    } catch (Throwable th2) {
                        th = th2;
                        or3Var3 = or3Var5;
                        ((rr3) or3Var3).c();
                        throw th;
                    }
                }
                try {
                    List list = (List) obj;
                    ((rr3) or3Var2).c();
                    listO0 = ic0.o0(new p42(11), list);
                    z5Var = x73Var.e0;
                    if (!listO0.isEmpty()) {
                        try {
                            z5Var.invoke(listO0);
                            return listO0;
                        } catch (Throwable th3) {
                            o56.a(th3);
                        }
                    }
                    return listO0;
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    or3Var3 = or3Var2;
                    ((rr3) or3Var3).c();
                    throw th;
                }
                Serializable serializableB = y73.b(context, z73Var, str, str2, season, episode, x73Var);
                if (serializableB != tk0Var) {
                    or3Var2 = or3Var;
                    obj = serializableB;
                    List list2 = (List) obj;
                    ((rr3) or3Var2).c();
                    listO0 = ic0.o0(new p42(11), list2);
                    z5Var = x73Var.e0;
                    if (!listO0.isEmpty()) {
                        z5Var.invoke(listO0);
                        return listO0;
                    }
                    return listO0;
                }
                return tk0Var;
            } catch (Throwable th5) {
                th = th5;
                or3Var2 = or3Var;
                th = th;
                or3Var3 = or3Var2;
                ((rr3) or3Var3).c();
                throw th;
            }
            y73 y73Var = y73.a;
            season = movieInfo.getSeason();
            episode = movieInfo.getEpisode();
            this.Y = sk0Var;
            this.R = or3Var;
            this.S = null;
            this.T = null;
            this.U = null;
            this.V = null;
            this.W = null;
            this.X = 2;
            x73Var = this;
        } catch (Throwable th6) {
            th = th6;
        }
    }
}

package defpackage;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.push.PushSyncWorker;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class he3 extends sj0 {
    public PushSyncWorker R;
    public SharedPreferences S;
    public List T;
    public Iterator U;
    public ko V;
    public Object W;
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ PushSyncWorker Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he3(PushSyncWorker pushSyncWorker, sj0 sj0Var) {
        super(sj0Var);
        this.Z = pushSyncWorker;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return this.Z.f(this);
    }
}

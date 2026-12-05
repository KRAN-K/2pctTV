package defpackage;

import com.google.mlkit.nl.translate.Translator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e44 extends sj0 {
    public i44 R;
    public List S;
    public df1 T;
    public Translator U;
    public String[] V;
    public AtomicInteger W;
    public Iterator X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ i44 Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e44(i44 i44Var, sj0 sj0Var) {
        super(sj0Var);
        this.Z = i44Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return this.Z.i(null, null, null, null, this);
    }
}

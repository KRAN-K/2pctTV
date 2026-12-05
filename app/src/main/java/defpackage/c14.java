package defpackage;

import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.scraper.StreamSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class c14 extends sj0 {
    public d14 R;
    public StreamSource S;
    public df1 T;
    public rf1 U;
    public rf1 V;
    public ArrayList W;
    public File X;
    public a14 Y;
    public byte[] Z;
    public Iterator a0;
    public List b0;
    public File c0;
    public xh3 d0;
    public Closeable e0;
    public BufferedOutputStream f0;
    public Iterator g0;
    public y04 h0;
    public long i0;
    public long j0;
    public int k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ d14 m0;
    public int n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c14(d14 d14Var, sj0 sj0Var) {
        super(sj0Var);
        this.m0 = d14Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.l0 = obj;
        this.n0 |= Integer.MIN_VALUE;
        return this.m0.e(null, null, null, null, null, this);
    }
}

package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.media.CamcorderProfile;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.cast.CastKeepAliveService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mv5 implements kg0, s22, hy, im2, b00, zs2 {
    public static final mv5 S = new mv5(0);
    public static final mv5 T = new mv5(1);
    public static final mv5 U = new mv5(2);
    public static final mv5 V = new mv5(3);
    public static final mv5 W = new mv5(4);
    public static final mv5 X = new mv5(5);
    public static final mv5 Y = new mv5(6);
    public static final mv5 Z = new mv5(7);
    public static final mv5 a0 = new mv5(8);
    public static final mv5 b0 = new mv5(9);
    public static final mv5 c0 = new mv5(10);
    public static final mv5 d0 = new mv5(11);
    public static final mv5 e0 = new mv5(12);
    public static final mv5 f0 = new mv5(13);
    public static final mv5 g0 = new mv5(14);
    public static final mv5 h0 = new mv5(15);
    public final /* synthetic */ int R;

    public /* synthetic */ mv5(int i) {
        this.R = i;
    }

    public static mv5 g(Context context, int i) {
        n26.a("Cannot create a CalendarItemStyle with a styleResId of 0", i != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, af3.u);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        tj5.b(context, typedArrayObtainStyledAttributes, 4);
        tj5.b(context, typedArrayObtainStyledAttributes, 9);
        tj5.b(context, typedArrayObtainStyledAttributes, 7);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        uu3.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new x(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        mv5 mv5Var = new mv5(23);
        n26.d(rect.left);
        n26.d(rect.top);
        n26.d(rect.right);
        n26.d(rect.bottom);
        return mv5Var;
    }

    public static void h(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            Intent intent = new Intent(context.getApplicationContext(), (Class<?>) CastKeepAliveService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                jj0.b(applicationContext, intent);
            } else {
                applicationContext.startService(intent);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new iy(new jv5(21), 0);
    }

    @Override // defpackage.hy
    public Class a() {
        return ByteBuffer.class;
    }

    @Override // defpackage.b00
    public CamcorderProfile b(int i, int i2) {
        return CamcorderProfile.get(i, i2);
    }

    @Override // defpackage.kg0
    public void configure(k31 k31Var) {
        k31Var.registerEncoder(i36.class, ht5.a);
        k31Var.registerEncoder(fb6.class, vz5.a);
        k31Var.registerEncoder(s36.class, it5.a);
        k31Var.registerEncoder(i46.class, mt5.a);
        k31Var.registerEncoder(c46.class, kt5.a);
        k31Var.registerEncoder(f46.class, nt5.a);
        k31Var.registerEncoder(p16.class, kq5.a);
        k31Var.registerEncoder(n16.class, iq5.a);
        k31Var.registerEncoder(o26.class, qs5.a);
        k31Var.registerEncoder(ha6.class, qy5.a);
        k31Var.registerEncoder(l16.class, hq5.a);
        k31Var.registerEncoder(k16.class, fq5.a);
        k31Var.registerEncoder(y66.class, sv5.a);
        k31Var.registerEncoder(ed6.class, vr5.a);
        k31Var.registerEncoder(k26.class, hs5.a);
        k31Var.registerEncoder(e26.class, rr5.a);
        k31Var.registerEncoder(a76.class, tv5.a);
        k31Var.registerEncoder(ca6.class, ky5.a);
        k31Var.registerEncoder(ea6.class, ny5.a);
        k31Var.registerEncoder(aa6.class, iy5.a);
        k31Var.registerEncoder(q46.class, yt5.a);
        k31Var.registerEncoder(bd6.class, ro5.a);
        k31Var.registerEncoder(t46.class, cu5.a);
        k31Var.registerEncoder(d24.class, dw5.a);
        k31Var.registerEncoder(y76.class, hw5.a);
        k31Var.registerEncoder(w76.class, gw5.a);
        k31Var.registerEncoder(t76.class, fw5.a);
        k31Var.registerEncoder(q86.class, tw5.a);
        k31Var.registerEncoder(r86.class, vw5.a);
        k31Var.registerEncoder(v86.class, zw5.a);
        k31Var.registerEncoder(u86.class, ww5.a);
        k31Var.registerEncoder(o46.class, xt5.a);
        k31Var.registerEncoder(x86.class, fx5.a);
        k31Var.registerEncoder(y86.class, gx5.a);
        k31Var.registerEncoder(a96.class, ix5.a);
        k31Var.registerEncoder(c96.class, kx5.a);
        k31Var.registerEncoder(j96.class, qx5.a);
        k31Var.registerEncoder(i96.class, rx5.a);
        k31Var.registerEncoder(o86.class, ow5.a);
        k31Var.registerEncoder(s26.class, ys5.a);
        k31Var.registerEncoder(j86.class, qw5.a);
        k31Var.registerEncoder(h86.class, pw5.a);
        k31Var.registerEncoder(m86.class, rw5.a);
        k31Var.registerEncoder(ga6.class, oy5.a);
        k31Var.registerEncoder(wb6.class, e06.a);
        k31Var.registerEncoder(q06.class, cp5.a);
        k31Var.registerEncoder(o06.class, yo5.a);
        k31Var.registerEncoder(m06.class, wo5.a);
        k31Var.registerEncoder(p06.class, ap5.a);
        k31Var.registerEncoder(u06.class, hp5.a);
        k31Var.registerEncoder(s06.class, ep5.a);
        k31Var.registerEncoder(y06.class, lp5.a);
        k31Var.registerEncoder(z06.class, np5.a);
        k31Var.registerEncoder(b16.class, vp5.a);
        k31Var.registerEncoder(ga5.class, yp5.a);
        k31Var.registerEncoder(d16.class, zp5.a);
        k31Var.registerEncoder(kk5.class, ko5.a);
        k31Var.registerEncoder(ok5.class, po5.a);
        k31Var.registerEncoder(nk5.class, oo5.a);
        k31Var.registerEncoder(q26.class, vs5.a);
        k31Var.registerEncoder(t16.class, lq5.a);
        k31Var.registerEncoder(ph5.class, cl5.a);
        k31Var.registerEncoder(mh5.class, fl5.a);
        k31Var.registerEncoder(c26.class, lr5.a);
        k31Var.registerEncoder(uh5.class, gl5.a);
        k31Var.registerEncoder(rh5.class, jl5.a);
        k31Var.registerEncoder(vi5.class, dm5.a);
        k31Var.registerEncoder(ui5.class, gm5.a);
        k31Var.registerEncoder(bi5.class, ll5.a);
        k31Var.registerEncoder(yh5.class, nl5.a);
        k31Var.registerEncoder(mj5.class, rm5.a);
        k31Var.registerEncoder(lj5.class, tm5.a);
        k31Var.registerEncoder(qj5.class, an5.a);
        k31Var.registerEncoder(pj5.class, dn5.a);
        k31Var.registerEncoder(jk5.class, fo5.a);
        k31Var.registerEncoder(ik5.class, io5.a);
        k31Var.registerEncoder(tj5.class, ln5.a);
        k31Var.registerEncoder(sj5.class, on5.a);
        k31Var.registerEncoder(vj5.class, pn5.a);
        k31Var.registerEncoder(uj5.class, sn5.a);
        k31Var.registerEncoder(sc6.class, uy5.a);
        k31Var.registerEncoder(yb6.class, mq5.a);
        k31Var.registerEncoder(mc6.class, vt5.a);
        k31Var.registerEncoder(dc6.class, tt5.a);
        k31Var.registerEncoder(ac6.class, yr5.a);
        k31Var.registerEncoder(qc6.class, sy5.a);
        k31Var.registerEncoder(pc6.class, ry5.a);
        k31Var.registerEncoder(vc6.class, vy5.a);
        k31Var.registerEncoder(bc6.class, rs5.a);
        k31Var.registerEncoder(ad6.class, h06.a);
        k31Var.registerEncoder(zc6.class, j06.a);
        k31Var.registerEncoder(xc6.class, f06.a);
        k31Var.registerEncoder(la6.class, zy5.a);
        k31Var.registerEncoder(p26.class, ts5.a);
        k31Var.registerEncoder(w26.class, zs5.a);
        k31Var.registerEncoder(l06.class, to5.a);
        k31Var.registerEncoder(l26.class, ks5.a);
        k31Var.registerEncoder(r26.class, xs5.a);
        k31Var.registerEncoder(d26.class, or5.a);
        k31Var.registerEncoder(w16.class, qq5.a);
        k31Var.registerEncoder(x16.class, tq5.a);
        k31Var.registerEncoder(u16.class, oq5.a);
        k31Var.registerEncoder(y16.class, vq5.a);
        k31Var.registerEncoder(l46.class, st5.a);
        k31Var.registerEncoder(j46.class, ot5.a);
        k31Var.registerEncoder(kh5.class, pk5.a);
        k31Var.registerEncoder(mb6.class, b06.a);
        k31Var.registerEncoder(ub6.class, d06.a);
        k31Var.registerEncoder(nb6.class, c06.a);
        k31Var.registerEncoder(k06.class, qo5.a);
        k31Var.registerEncoder(i16.class, eq5.a);
        k31Var.registerEncoder(g16.class, cq5.a);
        k31Var.registerEncoder(f16.class, bq5.a);
        k31Var.registerEncoder(cu3.class, kv5.a);
        k31Var.registerEncoder(w66.class, qv5.a);
        k31Var.registerEncoder(v66.class, lv5.a);
        k31Var.registerEncoder(si5.class, yl5.a);
        k31Var.registerEncoder(qi5.class, bm5.a);
        k31Var.registerEncoder(b76.class, uv5.a);
        k31Var.registerEncoder(h76.class, yv5.a);
        k31Var.registerEncoder(d76.class, vv5.a);
        k31Var.registerEncoder(e76.class, xv5.a);
        k31Var.registerEncoder(gj5.class, km5.a);
        k31Var.registerEncoder(ej5.class, lm5.a);
        k31Var.registerEncoder(ua6.class, nz5.a);
        k31Var.registerEncoder(sa6.class, mz5.a);
        k31Var.registerEncoder(hb6.class, wz5.a);
        k31Var.registerEncoder(jb6.class, zz5.a);
        k31Var.registerEncoder(a86.class, jw5.a);
        k31Var.registerEncoder(e86.class, nw5.a);
        k31Var.registerEncoder(b86.class, kw5.a);
        k31Var.registerEncoder(d86.class, mw5.a);
        k31Var.registerEncoder(n26.class, os5.a);
        k31Var.registerEncoder(nj5.class, vm5.a);
        k31Var.registerEncoder(q82.class, zm5.a);
        k31Var.registerEncoder(m26.class, ls5.a);
        k31Var.registerEncoder(j26.class, bs5.a);
        k31Var.registerEncoder(i76.class, zv5.a);
        k31Var.registerEncoder(m76.class, cw5.a);
        k31Var.registerEncoder(k76.class, bw5.a);
        k31Var.registerEncoder(kj5.class, pm5.a);
        k31Var.registerEncoder(jj5.class, qm5.a);
        k31Var.registerEncoder(e66.class, wu5.a);
        k31Var.registerEncoder(g66.class, xu5.a);
        k31Var.registerEncoder(h66.class, zu5.a);
        k31Var.registerEncoder(ki5.class, sl5.a);
        k31Var.registerEncoder(hi5.class, ul5.a);
        k31Var.registerEncoder(y56.class, su5.a);
        k31Var.registerEncoder(a66.class, uu5.a);
        k31Var.registerEncoder(d66.class, vu5.a);
        k31Var.registerEncoder(gi5.class, pl5.a);
        k31Var.registerEncoder(di5.class, ql5.a);
        k31Var.registerEncoder(j66.class, av5.a);
        k31Var.registerEncoder(k66.class, cv5.a);
        k31Var.registerEncoder(bs3.class, ev5.a);
        k31Var.registerEncoder(n66.class, fv5.a);
        k31Var.registerEncoder(pi5.class, vl5.a);
        k31Var.registerEncoder(ni5.class, xl5.a);
        k31Var.registerEncoder(pa6.class, bz5.a);
        k31Var.registerEncoder(oa6.class, cz5.a);
        k31Var.registerEncoder(x26.class, bt5.a);
        k31Var.registerEncoder(b36.class, et5.a);
        k31Var.registerEncoder(a36.class, dt5.a);
        k31Var.registerEncoder(c36.class, gt5.a);
        k31Var.registerEncoder(m96.class, ux5.a);
        k31Var.registerEncoder(n96.class, wx5.a);
        k31Var.registerEncoder(bk5.class, yn5.a);
        k31Var.registerEncoder(ak5.class, ao5.a);
        k31Var.registerEncoder(wa6.class, oz5.a);
        k31Var.registerEncoder(f96.class, lx5.a);
        k31Var.registerEncoder(a70.class, ox5.a);
        k31Var.registerEncoder(zj5.class, un5.a);
        k31Var.registerEncoder(xj5.class, wn5.a);
        k31Var.registerEncoder(ra6.class, lz5.a);
        k31Var.registerEncoder(w56.class, fu5.a);
        k31Var.registerEncoder(o56.class, ru5.a);
        k31Var.registerEncoder(h56.class, nu5.a);
        k31Var.registerEncoder(f56.class, lu5.a);
        k31Var.registerEncoder(j56.class, ou5.a);
        k31Var.registerEncoder(l56.class, pu5.a);
        k31Var.registerEncoder(d56.class, ju5.a);
        k31Var.registerEncoder(v46.class, eu5.a);
        k31Var.registerEncoder(b56.class, iu5.a);
        k31Var.registerEncoder(y46.class, hu5.a);
        k31Var.registerEncoder(r66.class, hv5.a);
        k31Var.registerEncoder(a26.class, gr5.a);
        k31Var.registerEncoder(p66.class, gv5.a);
        k31Var.registerEncoder(s66.class, iv5.a);
        k31Var.registerEncoder(j5.class, dr5.a);
        k31Var.registerEncoder(b26.class, ir5.a);
        k31Var.registerEncoder(ja6.class, wy5.a);
        k31Var.registerEncoder(v96.class, xx5.a);
        k31Var.registerEncoder(bb6.class, tz5.a);
        k31Var.registerEncoder(z96.class, zx5.a);
        k31Var.registerEncoder(w96.class, yx5.a);
        k31Var.registerEncoder(ya6.class, pz5.a);
        k31Var.registerEncoder(fk5.class, co5.a);
        k31Var.registerEncoder(ck5.class, do5.a);
        k31Var.registerEncoder(za6.class, qz5.a);
        k31Var.registerEncoder(z16.class, zq5.a);
    }

    @Override // defpackage.s22
    public void d(b32 b32Var) {
        b32Var.j();
    }

    @Override // defpackage.hy
    public Object e(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    @Override // defpackage.b00
    public boolean f(int i, int i2) {
        return CamcorderProfile.hasProfile(i, i2);
    }

    @Override // defpackage.zs2
    public Object i() {
        switch (this.R) {
            case 27:
                return new ArrayDeque();
            case 28:
                return new ConcurrentHashMap();
            default:
                return new x32(true);
        }
    }

    @Override // defpackage.s22
    public void c(b32 b32Var) {
    }
}

package defpackage;

import java.nio.ByteBuffer;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ap3 implements i5, ur1 {
    public final /* synthetic */ ScanQrActivity R;

    public /* synthetic */ ap3(ScanQrActivity scanQrActivity) {
        this.R = scanQrActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ur1
    public void d(fu3 fu3Var) {
        Object objA;
        ScanQrActivity scanQrActivity = this.R;
        hn3 hn3Var = scanQrActivity.B0;
        try {
            if (scanQrActivity.w0.get()) {
                fu3Var.close();
                return;
            }
            qk5 qk5Var = fu3Var.S.e()[0];
            ByteBuffer byteBufferV = qk5Var.v();
            xv1.e(byteBufferV, "getBuffer(...)");
            byte[] bArr = new byte[byteBufferV.remaining()];
            byteBufferV.get(bArr);
            int iX = qk5Var.x();
            int i = fu3Var.X;
            try {
                objA = (String) hn3Var.n(new v06(new r74(new wy2(bArr, iX, i, fu3Var.W, i))), scanQrActivity.C0).S;
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            String str = (String) objA;
            hn3Var.getClass();
            if (str != null) {
                scanQrActivity.runOnUiThread(new mz0(scanQrActivity, str, 28));
            }
            fu3Var.close();
        } catch (Throwable th2) {
            fu3Var.close();
            throw th2;
        }
    }

    @Override // defpackage.i5
    public void l(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = ScanQrActivity.E0;
        ScanQrActivity scanQrActivity = this.R;
        if (zBooleanValue) {
            scanQrActivity.y();
        } else {
            scanQrActivity.x();
        }
    }
}

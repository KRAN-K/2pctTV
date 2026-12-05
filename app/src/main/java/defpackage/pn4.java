package defpackage;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.ImageView;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pn4 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public final /* synthetic */ boolean T;
    public /* synthetic */ Object U;
    public final /* synthetic */ KeyEvent.Callback V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn4(zc zcVar, boolean z, k9 k9Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = zcVar;
        this.T = z;
        this.W = k9Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new pn4((String) this.U, (ImageView) this.V, this.T, (qn4) this.W, qj0Var);
            default:
                pn4 pn4Var = new pn4((zc) this.V, this.T, (k9) this.W, qj0Var);
                pn4Var.U = obj;
                return pn4Var;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((pn4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        KeyEvent.Callback callback = this.V;
        Bitmap bitmapK = null;
        boolean z = this.T;
        pu4 pu4Var = pu4.a;
        final int i2 = 1;
        switch (i) {
            case 0:
                String str = (String) this.U;
                ImageView imageView = (ImageView) callback;
                tk0 tk0Var = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    zo4 zo4Var = zo4.a;
                    this.S = 1;
                    obj = zo4.a.a(str, 0, (6 & 4) == 0, this);
                    if (obj == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                Bitmap bitmap = (Bitmap) obj;
                if (!xv1.a(imageView.getTag(), str)) {
                    return pu4Var;
                }
                if (!z) {
                    if (bitmap == null) {
                        return pu4Var;
                    }
                    imageView.setImageBitmap(bitmap);
                    if (imageView.getAlpha() >= 1.0f) {
                        return pu4Var;
                    }
                    imageView.animate().cancel();
                    imageView.animate().alpha(1.0f).setDuration(220L).start();
                    return pu4Var;
                }
                nj0 nj0Var = qn4.g;
                if (bitmap != null) {
                    ao4 ao4Var = ao4.a;
                    bitmapK = ao4.k(bitmap, 128, 11);
                    if (bitmapK == null) {
                        bitmapK = bitmap;
                    }
                }
                if (bitmapK != null) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(imageView.getResources(), bitmapK);
                    bitmapDrawable.setFilterBitmap(true);
                    imageView.setImageDrawable(bitmapDrawable);
                    if (imageView.getAlpha() >= 1.0f) {
                        return pu4Var;
                    }
                    imageView.animate().cancel();
                    imageView.animate().alpha(1.0f).setDuration(220L).start();
                    return pu4Var;
                }
                if (bitmap == null) {
                    return pu4Var;
                }
                imageView.setImageBitmap(bitmap);
                if (imageView.getAlpha() >= 1.0f) {
                    return pu4Var;
                }
                imageView.animate().cancel();
                imageView.animate().alpha(1.0f).setDuration(220L).start();
                return pu4Var;
            default:
                final zc zcVar = (zc) callback;
                tk0 tk0Var2 = tk0.R;
                int i4 = this.S;
                if (i4 == 0) {
                    o56.d(obj);
                    this.U = (sk0) this.U;
                    this.S = 1;
                    obj = l46.g(jw0.b, new ki(2, 12, null), this);
                    if (obj == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                hv4 hv4Var = (hv4) obj;
                k9 k9Var = (k9) this.W;
                if (k9Var != null) {
                    try {
                        k9Var.dismiss();
                    } catch (Throwable th) {
                        o56.a(th);
                    }
                    break;
                }
                if (zcVar.isFinishing() || zcVar.isDestroyed()) {
                    return pu4Var;
                }
                final int i5 = 0;
                if (!(hv4Var instanceof fv4)) {
                    if (xv1.a(hv4Var, gv4.b)) {
                        if (!z) {
                            return pu4Var;
                        }
                        df6.o(zcVar, R.string.update_up_to_date, false);
                        return pu4Var;
                    }
                    if (!xv1.a(hv4Var, gv4.a)) {
                        return pu4Var;
                    }
                    df6.o(zcVar, R.string.update_unavailable, true);
                    return pu4Var;
                }
                if (!z) {
                    String str2 = ((fv4) hv4Var).a.b;
                    j93 j93Var = j93.a;
                    String string = j93.v(zcVar).getString("update_muted_version", "");
                    if (str2.equals(string != null ? string : "")) {
                        return pu4Var;
                    }
                }
                final iv4 iv4Var = ((fv4) hv4Var).a;
                String str3 = iv4Var.d;
                if (zcVar.isFinishing() || zcVar.isDestroyed()) {
                    return pu4Var;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(zcVar.getString(R.string.update_available_msg_fmt, iv4Var.b));
                if (!c24.J(str3)) {
                    sb.append("\n\n");
                    sb.append(c24.m0(400, str3));
                }
                String string2 = sb.toString();
                xv1.e(string2, "toString(...)");
                j9 j9Var = new j9(zcVar);
                j9Var.l(R.string.update_available_title);
                if (c96.c(zcVar)) {
                    j9Var.a.f = string2;
                } else {
                    int i6 = gv0.a;
                    j9Var.setView(gv0.f(zcVar, string2));
                }
                k9 k9VarM = j9Var.setPositiveButton(R.string.update_download, new DialogInterface.OnClickListener() { // from class: jv4
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i7) {
                        int i8 = i5;
                        iv4 iv4Var2 = iv4Var;
                        zc zcVar2 = zcVar;
                        switch (i8) {
                            case 0:
                                oi1.i(zcVar2, new ko4(zcVar2, iv4Var2, 10));
                                break;
                            default:
                                j93 j93Var2 = j93.a;
                                j93.v(zcVar2).edit().putString("update_muted_version", iv4Var2.b).apply();
                                break;
                        }
                    }
                }).setNegativeButton(R.string.update_later, null).g(R.string.update_dont_remind, new DialogInterface.OnClickListener() { // from class: jv4
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i7) {
                        int i8 = i2;
                        iv4 iv4Var2 = iv4Var;
                        zc zcVar2 = zcVar;
                        switch (i8) {
                            case 0:
                                oi1.i(zcVar2, new ko4(zcVar2, iv4Var2, 10));
                                break;
                            default:
                                j93 j93Var2 = j93.a;
                                j93.v(zcVar2).edit().putString("update_muted_version", iv4Var2.b).apply();
                                break;
                        }
                    }
                }).m();
                int i7 = gv0.a;
                gv0.m(k9VarM);
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn4(String str, ImageView imageView, boolean z, qn4 qn4Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = str;
        this.V = imageView;
        this.T = z;
        this.W = qn4Var;
    }
}

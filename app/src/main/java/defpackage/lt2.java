package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lt2 implements ci, an0, xt2 {
    public static final byte[] V = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};
    public static final byte[] W = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    public final /* synthetic */ int R;
    public int S;
    public int T;
    public Object U;

    public /* synthetic */ lt2(int i, boolean z) {
        this.R = i;
    }

    public static void g(ByteBuffer byteBuffer, long j, int i, int i2, boolean z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i);
        byteBuffer.putInt(0);
        long j2 = i2;
        l26.b(j2, "out of range: %s", (j2 >> 8) == 0);
        byteBuffer.put((byte) j2);
    }

    @Override // defpackage.xt2
    public r55 E(View view, r55 r55Var) {
        View view2 = (View) this.U;
        int i = r55Var.a.f(7).b;
        int i2 = this.S;
        if (i2 >= 0) {
            view2.getLayoutParams().height = i2 + i;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.T + i, view2.getPaddingRight(), view2.getPaddingBottom());
        return r55Var;
    }

    @Override // defpackage.an0
    public bn0 I() {
        return new vq0(this.S, this.T, (h93) this.U);
    }

    @Override // defpackage.ci
    public int a() {
        return this.S;
    }

    @Override // defpackage.ci
    public int b() {
        return this.T;
    }

    @Override // defpackage.ci
    public int c() {
        int i = this.S;
        return i == -1 ? ((jx2) this.U).y() : i;
    }

    public void d() {
        int i;
        int i2;
        int i3 = this.S;
        if (i3 == 2) {
            if (this.T <= 0) {
                throw new IllegalArgumentException();
            }
            ei eiVar = (ei) this.U;
            if (eiVar != null) {
                synchronized (eiVar) {
                    i2 = eiVar.T;
                }
                if (i2 == this.T) {
                    return;
                }
            }
            this.U = new ei(this.T);
            return;
        }
        if (i3 != 3 && i3 != 1) {
            this.U = null;
            return;
        }
        ei eiVar2 = (ei) this.U;
        if (eiVar2 != null) {
            synchronized (eiVar2) {
                i = eiVar2.T;
            }
            if (i == Integer.MAX_VALUE) {
                return;
            }
        }
        this.U = new ei(Integer.MAX_VALUE);
    }

    public byte e(int i, int i2) {
        return ((byte[][]) this.U)[i2][i];
    }

    public void f(int i, int i2, int i3) {
        ((byte[][]) this.U)[i2][i] = (byte) i3;
    }

    public String toString() {
        switch (this.R) {
            case 2:
                int i = this.S;
                int i2 = this.T;
                StringBuilder sb = new StringBuilder((i * 2 * i2) + 2);
                for (int i3 = 0; i3 < i2; i3++) {
                    byte[] bArr = ((byte[][]) this.U)[i3];
                    for (int i4 = 0; i4 < i; i4++) {
                        byte b = bArr[i4];
                        if (b == 0) {
                            sb.append(" 0");
                        } else if (b != 1) {
                            sb.append("  ");
                        } else {
                            sb.append(" 1");
                        }
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public lt2(int i, int i2, int i3) {
        this.R = i3;
        switch (i3) {
            case 6:
                this.U = null;
                this.S = i;
                int i4 = i2 & 7;
                this.T = i4 == 0 ? 8 : i4;
                break;
            default:
                this.U = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
                this.S = i;
                this.T = i2;
                break;
        }
    }

    public lt2(int i) {
        this.R = i;
        switch (i) {
            case 6:
                this.U = new lt2[256];
                this.S = 0;
                this.T = 0;
                break;
            default:
                this.U = new h93(10);
                this.S = 8000;
                this.T = 8000;
                break;
        }
    }

    public lt2(Context context, XmlResourceParser xmlResourceParser) {
        this.R = 3;
        this.U = new ArrayList();
        this.T = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), ef3.h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.S = typedArrayObtainStyledAttributes.getResourceId(index, this.S);
            } else if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.T);
                this.T = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new ei0().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public lt2(View view, int i, int i2) {
        this.R = 7;
        this.S = i;
        this.U = view;
        this.T = i2;
    }

    public lt2(int i, int i2, SparseArray sparseArray) {
        this.R = 5;
        this.S = i;
        this.T = i2;
        this.U = sparseArray;
    }

    public lt2(yh yhVar, mc1 mc1Var) {
        this.R = 1;
        jx2 jx2Var = yhVar.T;
        this.U = jx2Var;
        jx2Var.G(12);
        int iY = jx2Var.y();
        if ("audio/raw".equals(mc1Var.m)) {
            int iA = lw4.A(mc1Var.C, mc1Var.A);
            if (iY == 0 || iY % iA != 0) {
                qi5.g("Audio sample size mismatch. stsd sample size: " + iA + ", stsz sample size: " + iY);
                iY = iA;
            }
        }
        this.S = iY == 0 ? -1 : iY;
        this.T = jx2Var.y();
    }
}

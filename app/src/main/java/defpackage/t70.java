package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t70 extends Property {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t70(Class cls, String str, int i) {
        super(cls, str);
        this.a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(((na0) obj).Y);
            case 6:
                return Float.valueOf(((na0) obj).Z);
            case 7:
                return Float.valueOf(((xx0) obj).b());
            case 8:
                return Float.valueOf(((SwitchCompat) obj).t0);
            case 9:
                return Float.valueOf(k15.a.b((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                w70 w70Var = (w70) obj;
                PointF pointF = (PointF) obj2;
                w70Var.getClass();
                w70Var.a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                w70Var.b = iRound;
                int i = w70Var.f + 1;
                w70Var.f = i;
                if (i == w70Var.g) {
                    k15.a(w70Var.e, w70Var.a, iRound, w70Var.c, w70Var.d);
                    w70Var.f = 0;
                    w70Var.g = 0;
                }
                break;
            case 1:
                w70 w70Var2 = (w70) obj;
                PointF pointF2 = (PointF) obj2;
                w70Var2.getClass();
                w70Var2.c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                w70Var2.d = iRound2;
                int i2 = w70Var2.g + 1;
                w70Var2.g = i2;
                if (w70Var2.f == i2) {
                    k15.a(w70Var2.e, w70Var2.a, w70Var2.b, w70Var2.c, iRound2);
                    w70Var2.f = 0;
                    w70Var2.g = 0;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                k15.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                k15.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                k15.a(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case 5:
                na0 na0Var = (na0) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                na0Var.Y = fFloatValue;
                int i3 = (int) (fFloatValue * 5400.0f);
                a91 a91Var = na0Var.V;
                ArrayList arrayList = (ArrayList) na0Var.S;
                iy0 iy0Var = (iy0) arrayList.get(0);
                float f = na0Var.Y * 1520.0f;
                iy0Var.a = (-20.0f) + f;
                iy0Var.b = f;
                for (int i4 = 0; i4 < 4; i4++) {
                    float f2 = 667;
                    iy0Var.b = (a91Var.getInterpolation((i3 - na0.b0[i4]) / f2) * 250.0f) + iy0Var.b;
                    iy0Var.a = (a91Var.getInterpolation((i3 - na0.c0[i4]) / f2) * 250.0f) + iy0Var.a;
                }
                float f3 = iy0Var.a;
                float f4 = iy0Var.b;
                iy0Var.a = (((f4 - f3) * na0Var.Z) + f3) / 360.0f;
                iy0Var.b = f4 / 360.0f;
                for (int i5 = 0; i5 < 4; i5++) {
                    float f5 = (i3 - na0.d0[i5]) / 333;
                    if (f5 >= 0.0f && f5 <= 1.0f) {
                        int i6 = i5 + na0Var.X;
                        int[] iArr = na0Var.W.c;
                        int length = i6 % iArr.length;
                        int length2 = (length + 1) % iArr.length;
                        int i7 = iArr[length];
                        int i8 = iArr[length2];
                        float interpolation = a91Var.getInterpolation(f5);
                        iy0 iy0Var2 = (iy0) arrayList.get(0);
                        Integer numValueOf = Integer.valueOf(i7);
                        Integer numValueOf2 = Integer.valueOf(i8);
                        int iIntValue = numValueOf.intValue();
                        float f6 = ((iIntValue >> 24) & 255) / 255.0f;
                        int iIntValue2 = numValueOf2.intValue();
                        float f7 = ((iIntValue2 >> 24) & 255) / 255.0f;
                        float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
                        float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
                        float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
                        float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
                        float fPow5 = (float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d);
                        float fPow6 = (float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d);
                        float fB = sc0.b(f7, f6, interpolation, f6);
                        float fB2 = sc0.b(fPow4, fPow, interpolation, fPow);
                        float fB3 = sc0.b(fPow5, fPow2, interpolation, fPow2);
                        float fB4 = sc0.b(fPow6, fPow3, interpolation, fPow3);
                        float fPow7 = ((float) Math.pow(fB2, 0.45454545454545453d)) * 255.0f;
                        float fPow8 = ((float) Math.pow(fB3, 0.45454545454545453d)) * 255.0f;
                        iy0Var2.c = Integer.valueOf(Math.round(((float) Math.pow(fB4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fB * 255.0f) << 24) | (Math.round(fPow8) << 8)).intValue();
                        ((au1) na0Var.R).invalidateSelf();
                    }
                    break;
                }
                ((au1) na0Var.R).invalidateSelf();
                break;
            case 6:
                ((na0) obj).Z = ((Float) obj2).floatValue();
                break;
            case 7:
                xx0 xx0Var = (xx0) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                if (xx0Var.Y != fFloatValue2) {
                    xx0Var.Y = fFloatValue2;
                    xx0Var.invalidateSelf();
                }
                break;
            case 8:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 9:
                k15.a.c((View) obj, ((Float) obj2).floatValue());
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}

package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import java.io.InputStream;
import java.security.KeyFactory;
import java.security.Provider;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class n34 implements o34, im2, lj3, yy5, dg6, vj4, cm5, ck6 {
    public static n34 R;

    public /* synthetic */ n34(p76 p76Var) {
    }

    public static RectF a(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.y0 || !(view instanceof m84)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        m84 m84Var = (m84) view;
        int contentWidth = m84Var.getContentWidth();
        int contentHeight = m84Var.getContentHeight();
        int iB = (int) sc6.b(m84Var.getContext(), 24);
        if (contentWidth < iB) {
            contentWidth = iB;
        }
        int right = (m84Var.getRight() + m84Var.getLeft()) / 2;
        int bottom = (m84Var.getBottom() + m84Var.getTop()) / 2;
        int i = contentWidth / 2;
        return new RectF(right - i, bottom - (contentHeight / 2), i + right, (right / 2) + bottom);
    }

    public static Path d(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean h(int i, byte[] bArr) {
        int iA;
        int i2 = 0;
        while (i2 < i && bArr[i2] >= 0) {
            i2++;
        }
        if (i2 >= i) {
            iA = 0;
            break;
        }
        while (true) {
            if (i2 >= i) {
                iA = 0;
                break;
            }
            int i3 = i2 + 1;
            iA = bArr[i2];
            if (iA < 0) {
                if (iA >= -32) {
                    if (iA >= -16) {
                        if (i3 < i - 2) {
                            int i4 = i2 + 2;
                            int i5 = bArr[i3];
                            if (i5 <= -65) {
                                if ((((i5 + 112) + (iA << 28)) >> 30) == 0) {
                                    int i6 = i2 + 3;
                                    if (bArr[i4] <= -65) {
                                        i2 += 4;
                                        if (bArr[i6] > -65) {
                                        }
                                    }
                                }
                            }
                            iA = -1;
                            break;
                        }
                        iA = ps5.a(i3, bArr, i);
                        break;
                    }
                    if (i3 < i - 1) {
                        int i7 = i2 + 2;
                        char c = bArr[i3];
                        if (c <= -65 && ((iA != -32 || c >= -96) && (iA != -19 || c < -96))) {
                            i2 += 3;
                            if (bArr[i7] > -65) {
                            }
                        }
                        iA = -1;
                        break;
                    }
                    iA = ps5.a(i3, bArr, i);
                    break;
                }
                if (i3 < i) {
                    if (iA >= -62) {
                        i2 += 2;
                        if (bArr[i3] > -65) {
                        }
                    }
                    iA = -1;
                    break;
                }
                break;
            }
            i2 = i3;
        }
        return iA == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean i(byte[] bArr, int i, int i2) {
        int iA;
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            iA = 0;
            break;
        }
        while (true) {
            if (i >= i2) {
                iA = 0;
                break;
            }
            int i3 = i + 1;
            iA = bArr[i];
            if (iA < 0) {
                if (iA >= -32) {
                    if (iA >= -16) {
                        if (i3 < i2 - 2) {
                            int i4 = i + 2;
                            int i5 = bArr[i3];
                            if (i5 <= -65) {
                                if ((((i5 + 112) + (iA << 28)) >> 30) == 0) {
                                    int i6 = i + 3;
                                    if (bArr[i4] <= -65) {
                                        i += 4;
                                        if (bArr[i6] > -65) {
                                        }
                                    }
                                }
                            }
                            iA = -1;
                            break;
                        }
                        iA = id5.a(i3, bArr, i2);
                        break;
                    }
                    if (i3 < i2 - 1) {
                        int i7 = i + 2;
                        char c = bArr[i3];
                        if (c <= -65 && ((iA != -32 || c >= -96) && (iA != -19 || c < -96))) {
                            i += 3;
                            if (bArr[i7] > -65) {
                            }
                        }
                        iA = -1;
                        break;
                    }
                    iA = id5.a(i3, bArr, i2);
                    break;
                }
                if (i3 < i2) {
                    if (iA >= -62) {
                        i += 2;
                        if (bArr[i3] > -65) {
                        }
                    }
                    iA = -1;
                    break;
                }
                break;
            }
            i = i3;
        }
        return iA == 0;
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new u14(r74Var.y(wh1.class, InputStream.class), 1);
    }

    @Override // defpackage.lj3
    public void accept(Object obj, Object obj2) {
        fs5 fs5Var = (fs5) ((al5) obj).getService();
        s56 s56Var = new s56((i94) obj2);
        fs5Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.appset.internal.IAppSetService");
        int i = aj5.a;
        parcelObtain.writeInt(1);
        a66.q(a66.p(20293, parcelObtain), parcelObtain);
        parcelObtain.writeStrongBinder(s56Var);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            fs5Var.e.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    @Override // defpackage.vj4
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.ck6
    public /* bridge */ /* synthetic */ Object b(String str, Provider provider) {
        return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
    }

    @Override // defpackage.o34
    public boolean c(mc1 mc1Var) {
        return false;
    }

    public boolean e(CharSequence charSequence) {
        return false;
    }

    public void f(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        RectF rectFA = a(tabLayout, view);
        RectF rectFA2 = a(tabLayout, view2);
        drawable.setBounds(ab.c((int) rectFA.left, f, (int) rectFA2.left), drawable.getBounds().top, ab.c((int) rectFA.right, f, (int) rectFA2.right), drawable.getBounds().bottom);
    }

    @Override // defpackage.o34
    public q34 g(mc1 mc1Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // defpackage.o34
    public int m(mc1 mc1Var) {
        return 1;
    }
}

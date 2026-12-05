package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ei0 {
    public static final int[] d = {0, 4, 8};
    public static final SparseIntArray e;
    public static final SparseIntArray f;
    public final HashMap a = new HashMap();
    public final boolean b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(MlKitException.NOT_ENOUGH_SPACE, 6);
        sparseIntArray.append(MlKitException.MODEL_HASH_MISMATCH, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(MlKitException.MODEL_HASH_MISMATCH, 85);
        sparseIntArray2.append(MlKitException.NOT_ENOUGH_SPACE, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] c(kr krVar, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = krVar.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            Object obj = null;
            try {
                iIntValue = ue3.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, TranslateLanguage.INDONESIAN, context.getPackageName());
            }
            if (iIntValue == 0 && krVar.isInEditMode() && (krVar.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) krVar.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.g0;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.g0.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    public static zh0 d(Context context, AttributeSet attributeSet, boolean z) {
        boolean z2;
        int i;
        zh0 zh0Var = new zh0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? ef3.c : ef3.a);
        ci0 ci0Var = zh0Var.b;
        di0 di0Var = zh0Var.e;
        bi0 bi0Var = zh0Var.c;
        ai0 ai0Var = zh0Var.d;
        int[] iArr = d;
        String[] strArr = kh5.a;
        SparseIntArray sparseIntArray = e;
        if (z) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            yh0 yh0Var = new yh0();
            yh0Var.a = new int[10];
            yh0Var.b = new int[10];
            yh0Var.c = 0;
            yh0Var.d = new int[10];
            yh0Var.e = new float[10];
            yh0Var.f = 0;
            yh0Var.g = new int[5];
            yh0Var.h = new String[5];
            yh0Var.i = 0;
            yh0Var.j = new int[4];
            yh0Var.k = new boolean[4];
            yh0Var.l = 0;
            bi0Var.getClass();
            ai0Var.getClass();
            di0Var.getClass();
            int i2 = 0;
            while (i2 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                int[] iArr2 = iArr;
                switch (f.get(index)) {
                    case 2:
                        i = i2;
                        yh0Var.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.I));
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        Integer.toHexString(index);
                        sparseIntArray.get(index);
                        i = i2;
                        break;
                    case 5:
                        i = i2;
                        yh0Var.c(5, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 6:
                        i = i2;
                        yh0Var.b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, ai0Var.C));
                        break;
                    case 7:
                        i = i2;
                        yh0Var.b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, ai0Var.D));
                        break;
                    case 8:
                        i = i2;
                        yh0Var.b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.J));
                        break;
                    case 11:
                        i = i2;
                        yh0Var.b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.P));
                        break;
                    case 12:
                        i = i2;
                        yh0Var.b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.Q));
                        break;
                    case 13:
                        i = i2;
                        yh0Var.b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.M));
                        break;
                    case 14:
                        i = i2;
                        yh0Var.b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.O));
                        break;
                    case 15:
                        i = i2;
                        yh0Var.b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.R));
                        break;
                    case 16:
                        i = i2;
                        yh0Var.b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.N));
                        break;
                    case 17:
                        i = i2;
                        yh0Var.b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, ai0Var.d));
                        break;
                    case 18:
                        i = i2;
                        yh0Var.b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, ai0Var.e));
                        break;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, ai0Var.f), 19);
                        break;
                    case 20:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, ai0Var.w), 20);
                        break;
                    case 21:
                        i = i2;
                        yh0Var.b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, ai0Var.c));
                        break;
                    case 22:
                        i = i2;
                        yh0Var.b(22, iArr2[typedArrayObtainStyledAttributes.getInt(index, ci0Var.a)]);
                        break;
                    case 23:
                        i = i2;
                        yh0Var.b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, ai0Var.b));
                        break;
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        i = i2;
                        yh0Var.b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.F));
                        break;
                    case 27:
                        i = i2;
                        yh0Var.b(27, typedArrayObtainStyledAttributes.getInt(index, ai0Var.E));
                        break;
                    case 28:
                        i = i2;
                        yh0Var.b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.G));
                        break;
                    case 31:
                        i = i2;
                        yh0Var.b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.K));
                        break;
                    case 34:
                        i = i2;
                        yh0Var.b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.H));
                        break;
                    case 37:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, ai0Var.x), 37);
                        break;
                    case 38:
                        i = i2;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, zh0Var.a);
                        zh0Var.a = resourceId;
                        yh0Var.b(38, resourceId);
                        break;
                    case 39:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, ai0Var.U), 39);
                        break;
                    case 40:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, ai0Var.T), 40);
                        break;
                    case 41:
                        i = i2;
                        yh0Var.b(41, typedArrayObtainStyledAttributes.getInt(index, ai0Var.V));
                        break;
                    case 42:
                        i = i2;
                        yh0Var.b(42, typedArrayObtainStyledAttributes.getInt(index, ai0Var.W));
                        break;
                    case 43:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, ci0Var.c), 43);
                        break;
                    case 44:
                        i = i2;
                        yh0Var.d(44, true);
                        yh0Var.a(typedArrayObtainStyledAttributes.getDimension(index, di0Var.m), 44);
                        break;
                    case 45:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, di0Var.b), 45);
                        break;
                    case 46:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, di0Var.c), 46);
                        break;
                    case 47:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, di0Var.d), 47);
                        break;
                    case 48:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, di0Var.e), 48);
                        break;
                    case 49:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getDimension(index, di0Var.f), 49);
                        break;
                    case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getDimension(index, di0Var.g), 50);
                        break;
                    case 51:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getDimension(index, di0Var.i), 51);
                        break;
                    case 52:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getDimension(index, di0Var.j), 52);
                        break;
                    case 53:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getDimension(index, di0Var.k), 53);
                        break;
                    case 54:
                        i = i2;
                        yh0Var.b(54, typedArrayObtainStyledAttributes.getInt(index, ai0Var.X));
                        break;
                    case 55:
                        i = i2;
                        yh0Var.b(55, typedArrayObtainStyledAttributes.getInt(index, ai0Var.Y));
                        break;
                    case 56:
                        i = i2;
                        yh0Var.b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.Z));
                        break;
                    case 57:
                        i = i2;
                        yh0Var.b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.a0));
                        break;
                    case 58:
                        i = i2;
                        yh0Var.b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.b0));
                        break;
                    case 59:
                        i = i2;
                        yh0Var.b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.c0));
                        break;
                    case 60:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, di0Var.a), 60);
                        break;
                    case 62:
                        i = i2;
                        yh0Var.b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.A));
                        break;
                    case 63:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, ai0Var.B), 63);
                        break;
                    case 64:
                        i = i2;
                        yh0Var.b(64, f(typedArrayObtainStyledAttributes, index, bi0Var.a));
                        break;
                    case 65:
                        i = i2;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            yh0Var.c(65, typedArrayObtainStyledAttributes.getString(index));
                        } else {
                            yh0Var.c(65, strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)]);
                        }
                        break;
                    case 66:
                        i = i2;
                        yh0Var.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, bi0Var.e), 67);
                        break;
                    case 68:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, ci0Var.d), 68);
                        break;
                    case 69:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, 1.0f), 69);
                        break;
                    case 70:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, 1.0f), 70);
                        break;
                    case 71:
                        i = i2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i = i2;
                        yh0Var.b(72, typedArrayObtainStyledAttributes.getInt(index, ai0Var.f0));
                        break;
                    case 73:
                        i = i2;
                        yh0Var.b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.g0));
                        break;
                    case 74:
                        i = i2;
                        yh0Var.c(74, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        i = i2;
                        yh0Var.d(75, typedArrayObtainStyledAttributes.getBoolean(index, ai0Var.n0));
                        break;
                    case 76:
                        i = i2;
                        yh0Var.b(76, typedArrayObtainStyledAttributes.getInt(index, bi0Var.c));
                        break;
                    case 77:
                        i = i2;
                        yh0Var.c(77, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        i = i2;
                        yh0Var.b(78, typedArrayObtainStyledAttributes.getInt(index, ci0Var.b));
                        break;
                    case 79:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, bi0Var.d), 79);
                        break;
                    case 80:
                        i = i2;
                        yh0Var.d(80, typedArrayObtainStyledAttributes.getBoolean(index, ai0Var.l0));
                        break;
                    case 81:
                        i = i2;
                        yh0Var.d(81, typedArrayObtainStyledAttributes.getBoolean(index, ai0Var.m0));
                        break;
                    case 82:
                        i = i2;
                        yh0Var.b(82, typedArrayObtainStyledAttributes.getInteger(index, bi0Var.b));
                        break;
                    case 83:
                        i = i2;
                        yh0Var.b(83, f(typedArrayObtainStyledAttributes, index, di0Var.h));
                        break;
                    case 84:
                        i = i2;
                        yh0Var.b(84, typedArrayObtainStyledAttributes.getInteger(index, bi0Var.g));
                        break;
                    case 85:
                        i = i2;
                        yh0Var.a(typedArrayObtainStyledAttributes.getFloat(index, bi0Var.f), 85);
                        break;
                    case 86:
                        i = i2;
                        int i3 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i3 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            bi0Var.i = resourceId2;
                            yh0Var.b(89, resourceId2);
                            if (bi0Var.i != -1) {
                                yh0Var.b(88, -2);
                            }
                        } else if (i3 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            bi0Var.h = string;
                            yh0Var.c(90, string);
                            if (bi0Var.h.indexOf("/") > 0) {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                bi0Var.i = resourceId3;
                                yh0Var.b(89, resourceId3);
                                yh0Var.b(88, -2);
                            } else {
                                yh0Var.b(88, -1);
                            }
                        } else {
                            yh0Var.b(88, typedArrayObtainStyledAttributes.getInteger(index, bi0Var.i));
                        }
                        break;
                    case 87:
                        i = i2;
                        Integer.toHexString(index);
                        sparseIntArray.get(index);
                        break;
                    case 93:
                        i = i2;
                        yh0Var.b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.L));
                        break;
                    case 94:
                        i = i2;
                        yh0Var.b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ai0Var.S));
                        break;
                    case 95:
                        i = i2;
                        g(yh0Var, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        i = i2;
                        g(yh0Var, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        i = i2;
                        yh0Var.b(97, typedArrayObtainStyledAttributes.getInt(index, ai0Var.o0));
                        break;
                    case 98:
                        int i4 = um2.k0;
                        i = i2;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            zh0Var.a = typedArrayObtainStyledAttributes.getResourceId(index, zh0Var.a);
                        }
                        break;
                    case 99:
                        yh0Var.d(99, typedArrayObtainStyledAttributes.getBoolean(index, ai0Var.g));
                        i = i2;
                        break;
                }
                i2 = i + 1;
                iArr = iArr2;
            }
        } else {
            int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount2; i5++) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index2 != 1 && 23 != index2 && 24 != index2) {
                    bi0Var.getClass();
                    ai0Var.getClass();
                    di0Var.getClass();
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        ai0Var.p = f(typedArrayObtainStyledAttributes, index2, ai0Var.p);
                        break;
                    case 2:
                        ai0Var.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.I);
                        break;
                    case 3:
                        ai0Var.o = f(typedArrayObtainStyledAttributes, index2, ai0Var.o);
                        break;
                    case 4:
                        ai0Var.n = f(typedArrayObtainStyledAttributes, index2, ai0Var.n);
                        break;
                    case 5:
                        ai0Var.y = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 6:
                        ai0Var.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, ai0Var.C);
                        break;
                    case 7:
                        ai0Var.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, ai0Var.D);
                        break;
                    case 8:
                        ai0Var.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.J);
                        break;
                    case 9:
                        ai0Var.v = f(typedArrayObtainStyledAttributes, index2, ai0Var.v);
                        break;
                    case 10:
                        ai0Var.u = f(typedArrayObtainStyledAttributes, index2, ai0Var.u);
                        break;
                    case 11:
                        ai0Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.P);
                        break;
                    case 12:
                        ai0Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.Q);
                        break;
                    case 13:
                        ai0Var.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.M);
                        break;
                    case 14:
                        ai0Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.O);
                        break;
                    case 15:
                        ai0Var.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.R);
                        break;
                    case 16:
                        ai0Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.N);
                        break;
                    case 17:
                        ai0Var.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, ai0Var.d);
                        break;
                    case 18:
                        ai0Var.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, ai0Var.e);
                        break;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        ai0Var.f = typedArrayObtainStyledAttributes.getFloat(index2, ai0Var.f);
                        break;
                    case 20:
                        ai0Var.w = typedArrayObtainStyledAttributes.getFloat(index2, ai0Var.w);
                        break;
                    case 21:
                        ai0Var.c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, ai0Var.c);
                        break;
                    case 22:
                        int i6 = typedArrayObtainStyledAttributes.getInt(index2, ci0Var.a);
                        ci0Var.a = i6;
                        ci0Var.a = iArr[i6];
                        break;
                    case 23:
                        ai0Var.b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, ai0Var.b);
                        break;
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        ai0Var.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.F);
                        break;
                    case 25:
                        ai0Var.h = f(typedArrayObtainStyledAttributes, index2, ai0Var.h);
                        break;
                    case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                        ai0Var.i = f(typedArrayObtainStyledAttributes, index2, ai0Var.i);
                        break;
                    case 27:
                        ai0Var.E = typedArrayObtainStyledAttributes.getInt(index2, ai0Var.E);
                        break;
                    case 28:
                        ai0Var.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.G);
                        break;
                    case 29:
                        ai0Var.j = f(typedArrayObtainStyledAttributes, index2, ai0Var.j);
                        break;
                    case 30:
                        ai0Var.k = f(typedArrayObtainStyledAttributes, index2, ai0Var.k);
                        break;
                    case 31:
                        ai0Var.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.K);
                        break;
                    case 32:
                        ai0Var.s = f(typedArrayObtainStyledAttributes, index2, ai0Var.s);
                        break;
                    case 33:
                        ai0Var.t = f(typedArrayObtainStyledAttributes, index2, ai0Var.t);
                        break;
                    case 34:
                        ai0Var.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.H);
                        break;
                    case 35:
                        ai0Var.m = f(typedArrayObtainStyledAttributes, index2, ai0Var.m);
                        break;
                    case 36:
                        ai0Var.l = f(typedArrayObtainStyledAttributes, index2, ai0Var.l);
                        break;
                    case 37:
                        ai0Var.x = typedArrayObtainStyledAttributes.getFloat(index2, ai0Var.x);
                        break;
                    case 38:
                        zh0Var.a = typedArrayObtainStyledAttributes.getResourceId(index2, zh0Var.a);
                        break;
                    case 39:
                        ai0Var.U = typedArrayObtainStyledAttributes.getFloat(index2, ai0Var.U);
                        break;
                    case 40:
                        ai0Var.T = typedArrayObtainStyledAttributes.getFloat(index2, ai0Var.T);
                        break;
                    case 41:
                        ai0Var.V = typedArrayObtainStyledAttributes.getInt(index2, ai0Var.V);
                        break;
                    case 42:
                        ai0Var.W = typedArrayObtainStyledAttributes.getInt(index2, ai0Var.W);
                        break;
                    case 43:
                        ci0Var.c = typedArrayObtainStyledAttributes.getFloat(index2, ci0Var.c);
                        break;
                    case 44:
                        di0Var.l = true;
                        di0Var.m = typedArrayObtainStyledAttributes.getDimension(index2, di0Var.m);
                        break;
                    case 45:
                        di0Var.b = typedArrayObtainStyledAttributes.getFloat(index2, di0Var.b);
                        break;
                    case 46:
                        di0Var.c = typedArrayObtainStyledAttributes.getFloat(index2, di0Var.c);
                        break;
                    case 47:
                        di0Var.d = typedArrayObtainStyledAttributes.getFloat(index2, di0Var.d);
                        break;
                    case 48:
                        di0Var.e = typedArrayObtainStyledAttributes.getFloat(index2, di0Var.e);
                        break;
                    case 49:
                        di0Var.f = typedArrayObtainStyledAttributes.getDimension(index2, di0Var.f);
                        break;
                    case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                        di0Var.g = typedArrayObtainStyledAttributes.getDimension(index2, di0Var.g);
                        break;
                    case 51:
                        di0Var.i = typedArrayObtainStyledAttributes.getDimension(index2, di0Var.i);
                        break;
                    case 52:
                        di0Var.j = typedArrayObtainStyledAttributes.getDimension(index2, di0Var.j);
                        break;
                    case 53:
                        di0Var.k = typedArrayObtainStyledAttributes.getDimension(index2, di0Var.k);
                        break;
                    case 54:
                        ai0Var.X = typedArrayObtainStyledAttributes.getInt(index2, ai0Var.X);
                        break;
                    case 55:
                        ai0Var.Y = typedArrayObtainStyledAttributes.getInt(index2, ai0Var.Y);
                        break;
                    case 56:
                        ai0Var.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.Z);
                        break;
                    case 57:
                        ai0Var.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.a0);
                        break;
                    case 58:
                        ai0Var.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.b0);
                        break;
                    case 59:
                        ai0Var.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.c0);
                        break;
                    case 60:
                        di0Var.a = typedArrayObtainStyledAttributes.getFloat(index2, di0Var.a);
                        break;
                    case 61:
                        ai0Var.z = f(typedArrayObtainStyledAttributes, index2, ai0Var.z);
                        break;
                    case 62:
                        ai0Var.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.A);
                        break;
                    case 63:
                        ai0Var.B = typedArrayObtainStyledAttributes.getFloat(index2, ai0Var.B);
                        break;
                    case 64:
                        bi0Var.a = f(typedArrayObtainStyledAttributes, index2, bi0Var.a);
                        break;
                    case 65:
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index2);
                            bi0Var.getClass();
                        } else {
                            String str = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            bi0Var.getClass();
                        }
                        break;
                    case 66:
                        z2 = false;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        bi0Var.getClass();
                        break;
                    case 67:
                        bi0Var.e = typedArrayObtainStyledAttributes.getFloat(index2, bi0Var.e);
                        break;
                    case 68:
                        ci0Var.d = typedArrayObtainStyledAttributes.getFloat(index2, ci0Var.d);
                        break;
                    case 69:
                        ai0Var.d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        ai0Var.e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        ai0Var.f0 = typedArrayObtainStyledAttributes.getInt(index2, ai0Var.f0);
                        break;
                    case 73:
                        ai0Var.g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.g0);
                        break;
                    case 74:
                        ai0Var.j0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        ai0Var.n0 = typedArrayObtainStyledAttributes.getBoolean(index2, ai0Var.n0);
                        break;
                    case 76:
                        bi0Var.c = typedArrayObtainStyledAttributes.getInt(index2, bi0Var.c);
                        break;
                    case 77:
                        ai0Var.k0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        ci0Var.b = typedArrayObtainStyledAttributes.getInt(index2, ci0Var.b);
                        break;
                    case 79:
                        bi0Var.d = typedArrayObtainStyledAttributes.getFloat(index2, bi0Var.d);
                        break;
                    case 80:
                        ai0Var.l0 = typedArrayObtainStyledAttributes.getBoolean(index2, ai0Var.l0);
                        break;
                    case 81:
                        ai0Var.m0 = typedArrayObtainStyledAttributes.getBoolean(index2, ai0Var.m0);
                        break;
                    case 82:
                        bi0Var.b = typedArrayObtainStyledAttributes.getInteger(index2, bi0Var.b);
                        break;
                    case 83:
                        di0Var.h = f(typedArrayObtainStyledAttributes, index2, di0Var.h);
                        break;
                    case 84:
                        bi0Var.g = typedArrayObtainStyledAttributes.getInteger(index2, bi0Var.g);
                        break;
                    case 85:
                        bi0Var.f = typedArrayObtainStyledAttributes.getFloat(index2, bi0Var.f);
                        break;
                    case 86:
                        int i7 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i7 == 1) {
                            bi0Var.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        } else if (i7 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            bi0Var.h = string2;
                            if (string2.indexOf("/") > 0) {
                                bi0Var.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index2, bi0Var.i);
                        }
                        break;
                    case 87:
                        Integer.toHexString(index2);
                        sparseIntArray.get(index2);
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        Integer.toHexString(index2);
                        sparseIntArray.get(index2);
                        break;
                    case 91:
                        ai0Var.q = f(typedArrayObtainStyledAttributes, index2, ai0Var.q);
                        break;
                    case 92:
                        ai0Var.r = f(typedArrayObtainStyledAttributes, index2, ai0Var.r);
                        break;
                    case 93:
                        ai0Var.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.L);
                        break;
                    case 94:
                        ai0Var.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, ai0Var.S);
                        break;
                    case 95:
                        z2 = false;
                        g(ai0Var, typedArrayObtainStyledAttributes, index2, 0);
                        break;
                    case 96:
                        g(ai0Var, typedArrayObtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        ai0Var.o0 = typedArrayObtainStyledAttributes.getInt(index2, ai0Var.o0);
                        break;
                }
            }
            if (ai0Var.j0 != null) {
                ai0Var.i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return zh0Var;
    }

    public static int f(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x005e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    public static void g(Object obj, TypedArray typedArray, int i, int i2) {
        int dimensionPixelSize;
        yh0 yh0Var;
        ai0 ai0Var;
        uh0 uh0Var;
        if (obj == null) {
            return;
        }
        int i3 = typedArray.peekValue(i).type;
        boolean z = true;
        int i4 = 0;
        if (i3 != 3) {
            if (i3 != 5) {
                dimensionPixelSize = typedArray.getInt(i, 0);
                if (dimensionPixelSize == -4) {
                    i4 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z = false;
                }
                if (obj instanceof uh0) {
                    uh0Var = (uh0) obj;
                    if (i2 == 0) {
                        ((ViewGroup.MarginLayoutParams) uh0Var).width = i4;
                        uh0Var.W = z;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) uh0Var).height = i4;
                        uh0Var.X = z;
                        return;
                    }
                }
                if (obj instanceof ai0) {
                    ai0Var = (ai0) obj;
                    if (i2 == 0) {
                        ai0Var.b = i4;
                        ai0Var.l0 = z;
                        return;
                    } else {
                        ai0Var.c = i4;
                        ai0Var.m0 = z;
                        return;
                    }
                }
                if (obj instanceof yh0) {
                    yh0Var = (yh0) obj;
                    if (i2 == 0) {
                        yh0Var.b(23, i4);
                        yh0Var.d(80, z);
                        return;
                    } else {
                        yh0Var.b(21, i4);
                        yh0Var.d(81, z);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i, 0);
            z = false;
            i4 = dimensionPixelSize;
            if (obj instanceof uh0) {
                uh0Var = (uh0) obj;
                if (i2 == 0) {
                    ((ViewGroup.MarginLayoutParams) uh0Var).width = i4;
                    uh0Var.W = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) uh0Var).height = i4;
                    uh0Var.X = z;
                    return;
                }
            }
            if (obj instanceof ai0) {
                ai0Var = (ai0) obj;
                if (i2 == 0) {
                    ai0Var.b = i4;
                    ai0Var.l0 = z;
                    return;
                } else {
                    ai0Var.c = i4;
                    ai0Var.m0 = z;
                    return;
                }
            }
            if (obj instanceof yh0) {
                yh0Var = (yh0) obj;
                if (i2 == 0) {
                    yh0Var.b(23, i4);
                    yh0Var.d(80, z);
                    return;
                } else {
                    yh0Var.b(21, i4);
                    yh0Var.d(81, z);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof uh0) {
                    uh0 uh0Var2 = (uh0) obj;
                    if (i2 == 0) {
                        ((ViewGroup.MarginLayoutParams) uh0Var2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) uh0Var2).height = 0;
                    }
                    h(uh0Var2, strTrim2);
                    return;
                }
                if (obj instanceof ai0) {
                    ((ai0) obj).y = strTrim2;
                    return;
                } else {
                    if (obj instanceof yh0) {
                        ((yh0) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f2 = Float.parseFloat(strTrim2);
                    if (obj instanceof uh0) {
                        uh0 uh0Var3 = (uh0) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) uh0Var3).width = 0;
                            uh0Var3.H = f2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) uh0Var3).height = 0;
                            uh0Var3.I = f2;
                            return;
                        }
                    }
                    if (obj instanceof ai0) {
                        ai0 ai0Var2 = (ai0) obj;
                        if (i2 == 0) {
                            ai0Var2.b = 0;
                            ai0Var2.U = f2;
                            return;
                        } else {
                            ai0Var2.c = 0;
                            ai0Var2.T = f2;
                            return;
                        }
                    }
                    if (obj instanceof yh0) {
                        yh0 yh0Var2 = (yh0) obj;
                        if (i2 == 0) {
                            yh0Var2.b(23, 0);
                            yh0Var2.a(f2, 39);
                            return;
                        } else {
                            yh0Var2.b(21, 0);
                            yh0Var2.a(f2, 40);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof uh0) {
                        uh0 uh0Var4 = (uh0) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) uh0Var4).width = 0;
                            uh0Var4.R = fMax;
                            uh0Var4.L = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) uh0Var4).height = 0;
                            uh0Var4.S = fMax;
                            uh0Var4.M = 2;
                            return;
                        }
                    }
                    if (obj instanceof ai0) {
                        ai0 ai0Var3 = (ai0) obj;
                        if (i2 == 0) {
                            ai0Var3.b = 0;
                            ai0Var3.d0 = fMax;
                            ai0Var3.X = 2;
                            return;
                        } else {
                            ai0Var3.c = 0;
                            ai0Var3.e0 = fMax;
                            ai0Var3.Y = 2;
                            return;
                        }
                    }
                    if (obj instanceof yh0) {
                        yh0 yh0Var3 = (yh0) obj;
                        if (i2 == 0) {
                            yh0Var3.b(23, 0);
                            yh0Var3.b(54, 2);
                        } else {
                            yh0Var3.b(21, 0);
                            yh0Var3.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void h(uh0 uh0Var, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i = 0;
            int i2 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i2 = i;
                i = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f3 = Float.parseFloat(strSubstring4);
                        if (f2 > 0.0f && f3 > 0.0f) {
                            if (i2 == 1) {
                                Math.abs(f3 / f2);
                            } else {
                                Math.abs(f2 / f3);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        uh0Var.G = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        HashSet hashSet;
        int i;
        HashMap map;
        ei0 ei0Var = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = ei0Var.c;
        HashSet<Integer> hashSet2 = new HashSet(map2.keySet());
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!map2.containsKey(Integer.valueOf(id))) {
                try {
                    childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                }
            } else {
                if (ei0Var.b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && map2.containsKey(Integer.valueOf(id))) {
                    hashSet2.remove(Integer.valueOf(id));
                    zh0 zh0Var = (zh0) map2.get(Integer.valueOf(id));
                    if (zh0Var != null) {
                        ci0 ci0Var = zh0Var.b;
                        ai0 ai0Var = zh0Var.d;
                        di0 di0Var = zh0Var.e;
                        if (childAt instanceof kr) {
                            ai0Var.h0 = 1;
                            kr krVar = (kr) childAt;
                            krVar.setId(id);
                            krVar.setType(ai0Var.f0);
                            krVar.setMargin(ai0Var.g0);
                            krVar.setAllowsGoneWidget(ai0Var.n0);
                            int[] iArr = ai0Var.i0;
                            if (iArr != null) {
                                krVar.setReferencedIds(iArr);
                            } else {
                                String str = ai0Var.j0;
                                if (str != null) {
                                    int[] iArrC = c(krVar, str);
                                    ai0Var.i0 = iArrC;
                                    krVar.setReferencedIds(iArrC);
                                }
                            }
                        }
                        uh0 uh0Var = (uh0) childAt.getLayoutParams();
                        uh0Var.a();
                        zh0Var.a(uh0Var);
                        HashMap map3 = zh0Var.f;
                        Class<?> cls = childAt.getClass();
                        for (String str2 : map3.keySet()) {
                            ph0 ph0Var = (ph0) map3.get(str2);
                            HashSet hashSet3 = hashSet2;
                            String strZ = !ph0Var.a ? t00.z("set", str2) : str2;
                            int i3 = i2;
                            try {
                                int iB = t00.B(ph0Var.b);
                                Class cls2 = Float.TYPE;
                                Class cls3 = Integer.TYPE;
                                switch (iB) {
                                    case 0:
                                        map = map3;
                                        cls.getMethod(strZ, cls3).invoke(childAt, Integer.valueOf(ph0Var.c));
                                        break;
                                    case 1:
                                        map = map3;
                                        cls.getMethod(strZ, cls2).invoke(childAt, Float.valueOf(ph0Var.d));
                                        break;
                                    case 2:
                                        map = map3;
                                        cls.getMethod(strZ, cls3).invoke(childAt, Integer.valueOf(ph0Var.g));
                                        break;
                                    case 3:
                                        Method method = cls.getMethod(strZ, Drawable.class);
                                        map = map3;
                                        try {
                                            ColorDrawable colorDrawable = new ColorDrawable();
                                            colorDrawable.setColor(ph0Var.g);
                                            method.invoke(childAt, colorDrawable);
                                        } catch (IllegalAccessException e2) {
                                            e = e2;
                                            StringBuilder sbS = t00.s(" Custom Attribute \"", str2, "\" not found on ");
                                            sbS.append(cls.getName());
                                            Log.e("TransitionLayout", sbS.toString(), e);
                                        } catch (NoSuchMethodException e3) {
                                            e = e3;
                                            Log.e("TransitionLayout", cls.getName() + " must have a method " + strZ, e);
                                        } catch (InvocationTargetException e4) {
                                            e = e4;
                                            StringBuilder sbS2 = t00.s(" Custom Attribute \"", str2, "\" not found on ");
                                            sbS2.append(cls.getName());
                                            Log.e("TransitionLayout", sbS2.toString(), e);
                                        }
                                        break;
                                    case 4:
                                        cls.getMethod(strZ, CharSequence.class).invoke(childAt, ph0Var.e);
                                        map = map3;
                                        break;
                                    case 5:
                                        cls.getMethod(strZ, Boolean.TYPE).invoke(childAt, Boolean.valueOf(ph0Var.f));
                                        map = map3;
                                        break;
                                    case 6:
                                        cls.getMethod(strZ, cls2).invoke(childAt, Float.valueOf(ph0Var.d));
                                        map = map3;
                                        break;
                                    case 7:
                                        cls.getMethod(strZ, cls3).invoke(childAt, Integer.valueOf(ph0Var.c));
                                        map = map3;
                                        break;
                                    default:
                                        map = map3;
                                        break;
                                }
                            } catch (IllegalAccessException e5) {
                                e = e5;
                                map = map3;
                            } catch (NoSuchMethodException e6) {
                                e = e6;
                                map = map3;
                            } catch (InvocationTargetException e7) {
                                e = e7;
                                map = map3;
                            }
                            hashSet2 = hashSet3;
                            i2 = i3;
                            map3 = map;
                        }
                        hashSet = hashSet2;
                        i = i2;
                        childAt.setLayoutParams(uh0Var);
                        if (ci0Var.b == 0) {
                            childAt.setVisibility(ci0Var.a);
                        }
                        childAt.setAlpha(ci0Var.c);
                        childAt.setRotation(di0Var.a);
                        childAt.setRotationX(di0Var.b);
                        childAt.setRotationY(di0Var.c);
                        childAt.setScaleX(di0Var.d);
                        childAt.setScaleY(di0Var.e);
                        if (di0Var.h != -1) {
                            View viewFindViewById = ((View) childAt.getParent()).findViewById(di0Var.h);
                            if (viewFindViewById != null) {
                                float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    float left = right - childAt.getLeft();
                                    float top = bottom - childAt.getTop();
                                    childAt.setPivotX(left);
                                    childAt.setPivotY(top);
                                }
                            }
                        } else {
                            if (!Float.isNaN(di0Var.f)) {
                                childAt.setPivotX(di0Var.f);
                            }
                            if (!Float.isNaN(di0Var.g)) {
                                childAt.setPivotY(di0Var.g);
                            }
                        }
                        childAt.setTranslationX(di0Var.i);
                        childAt.setTranslationY(di0Var.j);
                        childAt.setTranslationZ(di0Var.k);
                        if (di0Var.l) {
                            childAt.setElevation(di0Var.m);
                        }
                    }
                }
                i2 = i + 1;
                ei0Var = this;
                hashSet2 = hashSet;
            }
            hashSet = hashSet2;
            i = i2;
            i2 = i + 1;
            ei0Var = this;
            hashSet2 = hashSet;
        }
        for (Integer num : hashSet2) {
            zh0 zh0Var2 = (zh0) map2.get(num);
            if (zh0Var2 != null) {
                ai0 ai0Var2 = zh0Var2.d;
                if (ai0Var2.h0 == 1) {
                    Context context = constraintLayout.getContext();
                    kr krVar2 = new kr(context);
                    krVar2.R = new int[32];
                    krVar2.a0 = new HashMap();
                    krVar2.T = context;
                    lr lrVar = new lr();
                    lrVar.s0 = 0;
                    lrVar.t0 = true;
                    lrVar.u0 = 0;
                    lrVar.v0 = false;
                    krVar2.d0 = lrVar;
                    krVar2.U = lrVar;
                    krVar2.i();
                    krVar2.setVisibility(8);
                    krVar2.setId(num.intValue());
                    int[] iArr2 = ai0Var2.i0;
                    if (iArr2 != null) {
                        krVar2.setReferencedIds(iArr2);
                    } else {
                        String str3 = ai0Var2.j0;
                        if (str3 != null) {
                            int[] iArrC2 = c(krVar2, str3);
                            ai0Var2.i0 = iArrC2;
                            krVar2.setReferencedIds(iArrC2);
                        }
                    }
                    krVar2.setType(ai0Var2.f0);
                    krVar2.setMargin(ai0Var2.g0);
                    uh0 uh0VarG = ConstraintLayout.g();
                    krVar2.i();
                    zh0Var2.a(uh0VarG);
                    constraintLayout.addView(krVar2, uh0VarG);
                }
                if (ai0Var2.a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    uh0 uh0VarG2 = ConstraintLayout.g();
                    zh0Var2.a(uh0VarG2);
                    constraintLayout.addView(guideline, uh0VarG2);
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt2 = constraintLayout.getChildAt(i4);
            if (childAt2 instanceof sh0) {
                ((sh0) childAt2).e(constraintLayout);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i;
        HashMap map;
        int i2;
        ei0 ei0Var = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = ei0Var.c;
        map2.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            uh0 uh0Var = (uh0) childAt.getLayoutParams();
            int id = childAt.getId();
            if (ei0Var.b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map2.containsKey(Integer.valueOf(id))) {
                map2.put(Integer.valueOf(id), new zh0());
            }
            zh0 zh0Var = (zh0) map2.get(Integer.valueOf(id));
            if (zh0Var == null) {
                i = childCount;
                map = map2;
                i2 = i3;
            } else {
                ci0 ci0Var = zh0Var.b;
                ai0 ai0Var = zh0Var.d;
                di0 di0Var = zh0Var.e;
                i = childCount;
                HashMap map3 = new HashMap();
                map = map2;
                Class<?> cls = childAt.getClass();
                i2 = i3;
                HashMap map4 = ei0Var.a;
                for (String str : map4.keySet()) {
                    ph0 ph0Var = (ph0) map4.get(str);
                    HashMap map5 = map4;
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new ph0(ph0Var, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            map3.put(str, new ph0(ph0Var, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e2) {
                        StringBuilder sbS = t00.s(" Custom Attribute \"", str, "\" not found on ");
                        sbS.append(cls.getName());
                        Log.e("TransitionLayout", sbS.toString(), e2);
                    } catch (NoSuchMethodException e3) {
                        Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e3);
                    } catch (InvocationTargetException e4) {
                        StringBuilder sbS2 = t00.s(" Custom Attribute \"", str, "\" not found on ");
                        sbS2.append(cls.getName());
                        Log.e("TransitionLayout", sbS2.toString(), e4);
                    }
                    map4 = map5;
                }
                zh0Var.f = map3;
                zh0Var.a = id;
                ai0Var.h = uh0Var.e;
                ai0Var.i = uh0Var.f;
                ai0Var.j = uh0Var.g;
                ai0Var.k = uh0Var.h;
                ai0Var.l = uh0Var.i;
                ai0Var.m = uh0Var.j;
                ai0Var.n = uh0Var.k;
                ai0Var.o = uh0Var.l;
                ai0Var.p = uh0Var.m;
                ai0Var.q = uh0Var.n;
                ai0Var.r = uh0Var.o;
                ai0Var.s = uh0Var.s;
                ai0Var.t = uh0Var.t;
                ai0Var.u = uh0Var.u;
                ai0Var.v = uh0Var.v;
                ai0Var.w = uh0Var.E;
                ai0Var.x = uh0Var.F;
                ai0Var.y = uh0Var.G;
                ai0Var.z = uh0Var.p;
                ai0Var.A = uh0Var.q;
                ai0Var.B = uh0Var.r;
                ai0Var.C = uh0Var.T;
                ai0Var.D = uh0Var.U;
                ai0Var.E = uh0Var.V;
                ai0Var.f = uh0Var.c;
                ai0Var.d = uh0Var.a;
                ai0Var.e = uh0Var.b;
                ai0Var.b = ((ViewGroup.MarginLayoutParams) uh0Var).width;
                ai0Var.c = ((ViewGroup.MarginLayoutParams) uh0Var).height;
                ai0Var.F = ((ViewGroup.MarginLayoutParams) uh0Var).leftMargin;
                ai0Var.G = ((ViewGroup.MarginLayoutParams) uh0Var).rightMargin;
                ai0Var.H = ((ViewGroup.MarginLayoutParams) uh0Var).topMargin;
                ai0Var.I = ((ViewGroup.MarginLayoutParams) uh0Var).bottomMargin;
                ai0Var.L = uh0Var.D;
                ai0Var.T = uh0Var.I;
                ai0Var.U = uh0Var.H;
                ai0Var.W = uh0Var.K;
                ai0Var.V = uh0Var.J;
                ai0Var.l0 = uh0Var.W;
                ai0Var.m0 = uh0Var.X;
                ai0Var.X = uh0Var.L;
                ai0Var.Y = uh0Var.M;
                ai0Var.Z = uh0Var.P;
                ai0Var.a0 = uh0Var.Q;
                ai0Var.b0 = uh0Var.N;
                ai0Var.c0 = uh0Var.O;
                ai0Var.d0 = uh0Var.R;
                ai0Var.e0 = uh0Var.S;
                ai0Var.k0 = uh0Var.Y;
                ai0Var.N = uh0Var.x;
                ai0Var.P = uh0Var.z;
                ai0Var.M = uh0Var.w;
                ai0Var.O = uh0Var.y;
                ai0Var.R = uh0Var.A;
                ai0Var.Q = uh0Var.B;
                ai0Var.S = uh0Var.C;
                ai0Var.o0 = uh0Var.Z;
                ai0Var.J = uh0Var.getMarginEnd();
                ai0Var.K = uh0Var.getMarginStart();
                ci0Var.a = childAt.getVisibility();
                ci0Var.c = childAt.getAlpha();
                di0Var.a = childAt.getRotation();
                di0Var.b = childAt.getRotationX();
                di0Var.c = childAt.getRotationY();
                di0Var.d = childAt.getScaleX();
                di0Var.e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    di0Var.f = pivotX;
                    di0Var.g = pivotY;
                }
                di0Var.i = childAt.getTranslationX();
                di0Var.j = childAt.getTranslationY();
                di0Var.k = childAt.getTranslationZ();
                if (di0Var.l) {
                    di0Var.m = childAt.getElevation();
                }
                if (childAt instanceof kr) {
                    kr krVar = (kr) childAt;
                    ai0Var.n0 = krVar.getAllowsGoneWidget();
                    ai0Var.i0 = krVar.getReferencedIds();
                    ai0Var.f0 = krVar.getType();
                    ai0Var.g0 = krVar.getMargin();
                }
            }
            i3 = i2 + 1;
            ei0Var = this;
            childCount = i;
            map2 = map;
        }
    }

    public final void e(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    zh0 zh0VarD = d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        zh0VarD.d.a = true;
                    }
                    this.c.put(Integer.valueOf(zh0VarD.a), zh0VarD);
                }
            }
        } catch (IOException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e2);
        } catch (XmlPullParserException e3) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e3);
        }
    }
}

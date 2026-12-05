package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.work.impl.WorkDatabase_Impl;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.android.gms.cast.CastDevice;
import com.google.crypto.tink.subtle.Base64;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l65 implements k31, vy0, l83, xs1, an0, fg1, y71 {
    public static final tg5 V = new tg5(1);
    public final /* synthetic */ int R;
    public Object S;
    public Object T;
    public Object U;

    public /* synthetic */ l65(int i, boolean z) {
        this.R = i;
    }

    public static l65 D(Context context, AttributeSet attributeSet, int[] iArr) {
        return new l65(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static l65 E(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new l65(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static void J(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static void K(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Size size2 = (Size) list.get(i);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static fq0 g(lc2 lc2Var) {
        lt2 lt2Var = new lt2(4);
        Uri uri = lc2Var.b;
        qa1 qa1Var = new qa1(uri == null ? null : uri.toString(), lc2Var.f, lt2Var);
        uu4 uu4VarJ = lc2Var.c.entrySet().iterator();
        while (uu4VarJ.hasNext()) {
            Map.Entry entry = (Map.Entry) uu4VarJ.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) qa1Var.e)) {
                ((HashMap) qa1Var.e).put(str, str2);
            }
        }
        HashMap map = new HashMap();
        UUID uuid = wy.a;
        im0 im0Var = new im0(2);
        UUID uuid2 = lc2Var.a;
        uuid2.getClass();
        boolean z = lc2Var.d;
        boolean z2 = lc2Var.e;
        int[] iArrI = ex2.i(lc2Var.g);
        for (int i : iArrI) {
            boolean z3 = true;
            if (i != 2 && i != 1) {
                z3 = false;
            }
            r26.c(z3);
        }
        fq0 fq0Var = new fq0(uuid2, qa1Var, map, z, (int[]) iArrI.clone(), z2, im0Var);
        byte[] bArr = lc2Var.h;
        byte[] bArrCopyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        r26.g(fq0Var.m.isEmpty());
        fq0Var.v = bArrCopyOf;
        return fq0Var;
    }

    public static boolean j(Editable editable, KeyEvent keyEvent, boolean z) {
        ot4[] ot4VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (ot4VarArr = (ot4[]) editable.getSpans(selectionStart, selectionEnd, ot4.class)) != null && ot4VarArr.length > 0) {
                for (ot4 ot4Var : ot4VarArr) {
                    int spanStart = editable.getSpanStart(ot4Var);
                    int spanEnd = editable.getSpanEnd(ot4Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static ArrayList s(ArrayList arrayList) {
        Object obj;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(ch.a);
        arrayList2.add(ch.c);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Size size2 = (Size) obj2;
            Rational rational = new Rational(size2.getWidth(), size2.getHeight());
            if (!arrayList2.contains(rational)) {
                int size3 = arrayList2.size();
                int i2 = 0;
                do {
                    if (i2 >= size3) {
                        arrayList2.add(rational);
                        break;
                    }
                    obj = arrayList2.get(i2);
                    i2++;
                } while (!ch.a((Rational) obj, size2));
            }
        }
        return arrayList2;
    }

    public static Rational w(int i, boolean z) {
        if (i == -1) {
            return null;
        }
        if (i == 0) {
            return z ? ch.a : ch.b;
        }
        if (i == 1) {
            return z ? ch.c : ch.d;
        }
        ej5.b("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i);
        return null;
    }

    public static HashMap x(ArrayList arrayList) {
        HashMap map = new HashMap();
        ArrayList arrayListS = s(arrayList);
        int size = arrayListS.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListS.get(i2);
            i2++;
            map.put((Rational) obj, new ArrayList());
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Size size3 = (Size) obj2;
            for (Rational rational : map.keySet()) {
                if (ch.a(rational, size3)) {
                    ((List) map.get(rational)).add(size3);
                }
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public void A(bn0 bn0Var, Uri uri, Map map, long j, long j2, sc3 sc3Var) throws y84 {
        mq0 mq0Var = new mq0(bn0Var, j, j2);
        this.U = mq0Var;
        if (((u71) this.T) != null) {
            return;
        }
        u71[] u71VarArrG = ((x71) this.S).g(uri, map);
        int length = u71VarArrG.length;
        qt1 qt1Var = st1.S;
        cu3.c(length, "expectedSize");
        pt1 pt1Var = new pt1(length);
        boolean z = true;
        if (u71VarArrG.length == 1) {
            this.T = u71VarArrG[0];
        } else {
            for (u71 u71Var : u71VarArrG) {
                try {
                    if (u71Var.f(mq0Var)) {
                        this.T = u71Var;
                        mq0Var.W = 0;
                        break;
                    }
                    pt1Var.c(u71Var.h());
                    boolean z2 = ((u71) this.T) != null || mq0Var.U == j;
                    r26.g(z2);
                    mq0Var.W = 0;
                } catch (EOFException unused) {
                    if (((u71) this.T) != null || mq0Var.U == j) {
                    }
                } catch (Throwable th) {
                    if (((u71) this.T) == null && mq0Var.U != j) {
                        z = false;
                    }
                    r26.g(z);
                    mq0Var.W = 0;
                    throw th;
                }
                r26.g(z2);
                mq0Var.W = 0;
            }
            if (((u71) this.T) == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                y11 y11Var = new y11(", ");
                Iterator it = ui5.h(new i2(6), st1.n(u71VarArrG)).iterator();
                StringBuilder sb2 = new StringBuilder();
                y11Var.a(sb2, it);
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String string = sb.toString();
                uri.getClass();
                dj3 dj3VarF = pt1Var.f();
                y84 y84Var = new y84(string, null, false, 1);
                st1.m(dj3VarF);
                throw y84Var;
            }
        }
        ((u71) this.T).l(sc3Var);
    }

    @Override // defpackage.xs1
    public ImageHeaderParser$ImageType B() throws Throwable {
        List list = (List) this.T;
        qd1 qd1Var = (qd1) this.U;
        b96 b96Var = (b96) this.S;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ps1 ps1Var = (ps1) list.get(i);
            tg3 tg3Var = null;
            try {
                tg3 tg3Var2 = new tg3(new FileInputStream(qd1Var.p().getFileDescriptor()), b96Var);
                try {
                    ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = ps1Var.c(tg3Var2);
                    try {
                        tg3Var2.close();
                    } catch (IOException unused) {
                    }
                    qd1Var.p();
                    if (imageHeaderParser$ImageTypeC != ImageHeaderParser$ImageType.UNKNOWN) {
                        return imageHeaderParser$ImageTypeC;
                    }
                } catch (Throwable th) {
                    th = th;
                    tg3Var = tg3Var2;
                    if (tg3Var != null) {
                        try {
                            tg3Var.close();
                        } catch (IOException unused2) {
                        }
                    }
                    qd1Var.p();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public String C() {
        if (!z()) {
            throw new NoSuchElementException();
        }
        String str = (String) this.U;
        this.U = null;
        return str;
    }

    public Object F(CharSequence charSequence, int i, int i2, int i3, boolean z, x11 x11Var) {
        int i4;
        char c;
        z11 z11Var = new z11((gl2) ((r74) this.T).U);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zG = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (true) {
                if (iCharCount < i2 && i5 < i3 && zG) {
                    SparseArray sparseArray = ((gl2) z11Var.e).a;
                    gl2 gl2Var = sparseArray == null ? null : (gl2) sparseArray.get(iCodePointAt);
                    if (z11Var.a == 2) {
                        if (gl2Var != null) {
                            z11Var.e = gl2Var;
                            z11Var.c++;
                        } else {
                            if (iCodePointAt == 65038) {
                                z11Var.c();
                            } else if (iCodePointAt != 65039) {
                                gl2 gl2Var2 = (gl2) z11Var.e;
                                if (gl2Var2.b != null) {
                                    if (z11Var.c != 1) {
                                        z11Var.f = gl2Var2;
                                        z11Var.c();
                                    } else if (z11Var.d()) {
                                        z11Var.f = (gl2) z11Var.e;
                                        z11Var.c();
                                    } else {
                                        z11Var.c();
                                    }
                                    c = 3;
                                } else {
                                    z11Var.c();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (gl2Var == null) {
                        z11Var.c();
                        c = 1;
                    } else {
                        z11Var.a = 2;
                        z11Var.e = gl2Var;
                        z11Var.c = 1;
                        c = 2;
                    }
                    z11Var.b = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                        if (iCharCount >= i2) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && y(charSequence, i4, iCharCount, ((gl2) z11Var.f).b)) {
                            break;
                        }
                        zG = x11Var.g(charSequence, i4, iCharCount, ((gl2) z11Var.f).b);
                        i5++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (z11Var.a == 2 && ((gl2) z11Var.e).b != null && ((z11Var.c > 1 || z11Var.d()) && i5 < i3 && zG && (z || !y(charSequence, i4, iCharCount, ((gl2) z11Var.e).b)))) {
            x11Var.g(charSequence, i4, iCharCount, ((gl2) z11Var.e).b);
        }
        return x11Var.d();
    }

    public void G() {
        ((TypedArray) this.T).recycle();
    }

    public void H(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.S = str;
    }

    @Override // defpackage.an0
    public bn0 I() {
        return new vt2((lz) this.T, (String) this.U, (h93) this.S);
    }

    @Override // defpackage.l83
    public boolean a(Object obj) {
        if (obj instanceof a81) {
            ((a81) obj).a().a = true;
        }
        ((b81) this.T).k(obj);
        return ((n83) this.U).a(obj);
    }

    @Override // defpackage.fg1
    public void b(Throwable th) {
        switch (this.R) {
            case 22:
                ((pf0) this.U).W = null;
                ArrayList arrayList = (ArrayList) this.S;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((v20) this.T).k((m10) obj);
                    }
                    arrayList.clear();
                }
                break;
            default:
                wz wzVar = (wz) this.T;
                if (!(th instanceof CancellationException)) {
                    wzVar.a(null);
                } else {
                    n26.f(null, wzVar.b(new p54(sc0.i(new StringBuilder(), (String) this.U, " cancelled."), th)));
                }
                break;
        }
    }

    @Override // defpackage.l83
    public Object c() {
        Object objC = ((n83) this.U).c();
        if (objC == null) {
            objC = ((z71) this.S).create();
            if (Log.isLoggable("FactoryPools", 2)) {
                objC.getClass().toString();
            }
        }
        if (objC instanceof a81) {
            ((a81) objC).a().a = false;
        }
        return objC;
    }

    public wm d() {
        String strConcat = ((String) this.S) == null ? " backendName" : "";
        if (((ra3) this.U) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new wm((String) this.S, (byte[]) this.T, (ra3) this.U);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    public String e(int i, String str, long j, long j2) {
        ArrayList arrayList = (ArrayList) this.S;
        ArrayList arrayList2 = (ArrayList) this.U;
        ArrayList arrayList3 = (ArrayList) this.T;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            sb.append((String) arrayList.get(i2));
            if (((Integer) arrayList3.get(i2)).intValue() == 1) {
                sb.append(str);
            } else if (((Integer) arrayList3.get(i2)).intValue() == 2) {
                sb.append(String.format(Locale.US, (String) arrayList2.get(i2), Long.valueOf(j)));
            } else if (((Integer) arrayList3.get(i2)).intValue() == 3) {
                sb.append(String.format(Locale.US, (String) arrayList2.get(i2), Integer.valueOf(i)));
            } else if (((Integer) arrayList3.get(i2)).intValue() == 4) {
                sb.append(String.format(Locale.US, (String) arrayList2.get(i2), Long.valueOf(j2)));
            }
        }
        sb.append((String) arrayList.get(arrayList3.size()));
        return sb.toString();
    }

    public void f() {
        ah2 ah2Var = (ah2) this.S;
        if (ah2Var != null) {
            int i = ((qf2) this.U).l.V;
            pg2 pg2Var = (pg2) ah2Var.R;
            pg2Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            pg2Var.a.setPlaybackToLocal(builder.build());
            this.T = null;
        }
    }

    @Override // defpackage.fd3
    public Object get() {
        switch (this.R) {
            case 23:
                return new ah2((Context) ((fd3) this.S).get(), (p51) ((fd3) this.T).get(), (jm) ((im0) this.U).get());
            default:
                return new qk4(new s14(10), new t14(5), (ip3) ((qc0) this.S).get(), (nv4) ((qi4) this.T).get(), (r74) ((r74) this.U).get());
        }
    }

    public void h(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.S;
        workDatabase_Impl.b();
        q74 q74Var = (q74) this.T;
        we1 we1VarA = q74Var.a();
        if (str == null) {
            we1VarA.H(1);
        } else {
            we1VarA.h(1, str);
        }
        workDatabase_Impl.c();
        try {
            we1VarA.a();
            workDatabase_Impl.o();
        } finally {
            workDatabase_Impl.k();
            q74Var.d(we1VarA);
        }
    }

    @Override // defpackage.xs1
    public int i() throws Throwable {
        List list = (List) this.T;
        qd1 qd1Var = (qd1) this.U;
        b96 b96Var = (b96) this.S;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ps1 ps1Var = (ps1) list.get(i);
            tg3 tg3Var = null;
            try {
                tg3 tg3Var2 = new tg3(new FileInputStream(qd1Var.p().getFileDescriptor()), b96Var);
                try {
                    int iB = ps1Var.b(tg3Var2, b96Var);
                    try {
                        tg3Var2.close();
                    } catch (IOException unused) {
                    }
                    qd1Var.p();
                    if (iB != -1) {
                        return iB;
                    }
                } catch (Throwable th) {
                    th = th;
                    tg3Var = tg3Var2;
                    if (tg3Var != null) {
                        try {
                            tg3Var.close();
                        } catch (IOException unused2) {
                        }
                    }
                    qd1Var.p();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return -1;
    }

    public uy0 k(tc2 tc2Var) {
        fq0 fq0Var;
        tc2Var.b.getClass();
        lc2 lc2Var = tc2Var.b.c;
        if (lc2Var == null) {
            return uy0.a;
        }
        synchronized (this.S) {
            try {
                if (!lc2Var.equals((lc2) this.T)) {
                    this.T = lc2Var;
                    this.U = g(lc2Var);
                }
                fq0Var = (fq0) this.U;
                fq0Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return fq0Var;
    }

    public ColorStateList l(int i) {
        int resourceId;
        ColorStateList colorStateListB;
        TypedArray typedArray = (TypedArray) this.T;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListB = yf3.b((Context) this.S, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListB;
    }

    public long m() {
        mq0 mq0Var = (mq0) this.U;
        if (mq0Var != null) {
            return mq0Var.U;
        }
        return -1L;
    }

    public Drawable n(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.T;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : l26.h((Context) this.S, resourceId);
    }

    public Drawable o(int i) {
        int resourceId;
        Drawable drawableD;
        if (!((TypedArray) this.T).hasValue(i) || (resourceId = ((TypedArray) this.T).getResourceId(i, 0)) == 0) {
            return null;
        }
        ae aeVarA = ae.a();
        Context context = (Context) this.S;
        synchronized (aeVarA) {
            drawableD = aeVarA.a.d(context, resourceId, true);
        }
        return drawableD;
    }

    @Override // defpackage.fg1
    public void onSuccess(Object obj) {
        switch (this.R) {
            case 22:
                ((pf0) this.U).W = null;
                break;
            default:
                di5.g(true, (s42) this.S, (wz) this.T, a66.a());
                break;
        }
    }

    @Override // defpackage.xs1
    public Bitmap p(BitmapFactory.Options options) {
        return BitmapFactory.decodeFileDescriptor(((qd1) this.U).p().getFileDescriptor(), null, options);
    }

    public Typeface q(int i, int i2, ze zeVar) {
        int resourceId = ((TypedArray) this.T).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.U) == null) {
            this.U = new TypedValue();
        }
        Context context = (Context) this.S;
        TypedValue typedValue = (TypedValue) this.U;
        ThreadLocal threadLocal = ql3.a;
        if (context.isRestricted()) {
            return null;
        }
        return ql3.a(context, resourceId, typedValue, i2, zeVar, true, false);
    }

    public Size[] r(int i) {
        List arrayList;
        ArrayList arrayList2;
        HashMap map = (HashMap) this.U;
        if (map.containsKey(Integer.valueOf(i))) {
            if (((Size[]) map.get(Integer.valueOf(i))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) map.get(Integer.valueOf(i))).clone();
        }
        Size[] outputSizes = ((StreamConfigurationMap) ((b11) this.S).S).getOutputSizes(i);
        if (outputSizes == null || outputSizes.length == 0) {
            ej5.h("StreamConfigurationMapCompat");
            return outputSizes;
        }
        sp5 sp5Var = (sp5) this.T;
        sp5Var.getClass();
        ArrayList arrayList3 = new ArrayList(Arrays.asList(outputSizes));
        if (((ExtraSupportedOutputSizeQuirk) sp5Var.R) != null) {
            Size[] sizeArr = (i == 34 && "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL)) ? new Size[]{new Size(1440, 1080), new Size(960, 720)} : new Size[0];
            if (sizeArr.length > 0) {
                arrayList3.addAll(Arrays.asList(sizeArr));
            }
        }
        y11 y11Var = (y11) sp5Var.S;
        y11Var.getClass();
        if (((ExcludedSupportedSizesQuirk) vu0.a.h(ExcludedSupportedSizesQuirk.class)) == null) {
            arrayList = new ArrayList();
        } else {
            String str = y11Var.S;
            String str2 = Build.BRAND;
            if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) {
                arrayList2 = new ArrayList();
                if (str.equals("0") && i == 256) {
                    arrayList2.add(new Size(4160, 3120));
                    arrayList2.add(new Size(4000, 3000));
                }
            } else if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
                arrayList2 = new ArrayList();
                if (str.equals("0") && i == 256) {
                    arrayList2.add(new Size(4160, 3120));
                    arrayList2.add(new Size(4000, 3000));
                }
            } else if ("HUAWEI".equalsIgnoreCase(str2) && "HWANE".equalsIgnoreCase(Build.DEVICE)) {
                arrayList2 = new ArrayList();
                if (str.equals("0") && (i == 34 || i == 35)) {
                    arrayList2.add(new Size(720, 720));
                    arrayList2.add(new Size(400, 400));
                }
            } else if (ExcludedSupportedSizesQuirk.c()) {
                arrayList2 = new ArrayList();
                if (str.equals("0")) {
                    if (i == 34) {
                        arrayList2.add(new Size(4128, 3096));
                        arrayList2.add(new Size(4128, 2322));
                        arrayList2.add(new Size(3088, 3088));
                        arrayList2.add(new Size(3264, 2448));
                        arrayList2.add(new Size(3264, 1836));
                        arrayList2.add(new Size(2048, 1536));
                        arrayList2.add(new Size(2048, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    } else if (i == 35) {
                        arrayList2.add(new Size(4128, 2322));
                        arrayList2.add(new Size(3088, 3088));
                        arrayList2.add(new Size(3264, 2448));
                        arrayList2.add(new Size(3264, 1836));
                        arrayList2.add(new Size(2048, 1536));
                        arrayList2.add(new Size(2048, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    }
                } else if (str.equals("1") && (i == 34 || i == 35)) {
                    arrayList2.add(new Size(3264, 2448));
                    arrayList2.add(new Size(3264, 1836));
                    arrayList2.add(new Size(2448, 2448));
                    arrayList2.add(new Size(1920, 1920));
                    arrayList2.add(new Size(2048, 1536));
                    arrayList2.add(new Size(2048, 1152));
                    arrayList2.add(new Size(1920, 1080));
                }
            } else if (ExcludedSupportedSizesQuirk.b()) {
                arrayList2 = new ArrayList();
                if (str.equals("0")) {
                    if (i == 34) {
                        arrayList2.add(new Size(4128, 3096));
                        arrayList2.add(new Size(4128, 2322));
                        arrayList2.add(new Size(3088, 3088));
                        arrayList2.add(new Size(3264, 2448));
                        arrayList2.add(new Size(3264, 1836));
                        arrayList2.add(new Size(2048, 1536));
                        arrayList2.add(new Size(2048, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    } else if (i == 35) {
                        arrayList2.add(new Size(2048, 1536));
                        arrayList2.add(new Size(2048, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    }
                } else if (str.equals("1") && (i == 34 || i == 35)) {
                    arrayList2.add(new Size(2576, 1932));
                    arrayList2.add(new Size(2560, 1440));
                    arrayList2.add(new Size(1920, 1920));
                    arrayList2.add(new Size(2048, 1536));
                    arrayList2.add(new Size(2048, 1152));
                    arrayList2.add(new Size(1920, 1080));
                }
            } else if ("REDMI".equalsIgnoreCase(str2) && "joyeuse".equalsIgnoreCase(Build.DEVICE)) {
                arrayList2 = new ArrayList();
                if (str.equals("0") && i == 256) {
                    arrayList2.add(new Size(9280, 6944));
                }
            } else {
                ej5.h("ExcludedSupportedSizesQuirk");
                arrayList = Collections.EMPTY_LIST;
            }
            arrayList = arrayList2;
        }
        if (!arrayList.isEmpty()) {
            arrayList3.removeAll(arrayList);
        }
        if (arrayList3.isEmpty()) {
            ej5.h("OutputSizesCorrector");
        }
        Size[] sizeArr2 = (Size[]) arrayList3.toArray(new Size[0]);
        map.put(Integer.valueOf(i), sizeArr2);
        return (Size[]) sizeArr2.clone();
    }

    @Override // defpackage.k31
    public /* bridge */ /* synthetic */ k31 registerEncoder(Class cls, at2 at2Var) {
        ((HashMap) this.S).put(cls, at2Var);
        ((HashMap) this.T).remove(cls);
        return this;
    }

    public int t(lx4 lx4Var) {
        ArrayList arrayList = (ArrayList) this.S;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            pl2 pl2Var = (pl2) obj;
            int i3 = pl2Var.d;
            dm2 dm2Var = pl2Var.a;
            int iA = dm2Var.a(lx4Var);
            int iA2 = iA + 4;
            int iOrdinal = dm2Var.ordinal();
            int i4 = 4;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    iA2 = ((i3 / 2) * 11) + iA2 + (i3 % 2 != 1 ? 0 : 6);
                } else if (iOrdinal == 4) {
                    iA2 += pl2Var.a() * 8;
                } else if (iOrdinal == 5) {
                    iA2 = iA + 12;
                } else if (iOrdinal == 6) {
                    iA2 += i3 * 13;
                }
            } else {
                int i5 = ((i3 / 3) * 10) + iA2;
                int i6 = i3 % 3;
                if (i6 != 1) {
                    i4 = i6 == 2 ? 7 : 0;
                }
                iA2 = i5 + i4;
            }
            i += iA2;
        }
        return i;
    }

    public String toString() {
        switch (this.R) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.S;
                int size = arrayList.size();
                pl2 pl2Var = null;
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    pl2 pl2Var2 = (pl2) obj;
                    if (pl2Var != null) {
                        sb.append(",");
                    }
                    sb.append(pl2Var2.toString());
                    pl2Var = pl2Var2;
                }
                return sb.toString();
            case 20:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.S);
                sb2.append('{');
                rt0 rt0Var = (rt0) ((rt0) this.T).T;
                String str = "";
                while (rt0Var != null) {
                    Object obj2 = rt0Var.S;
                    sb2.append(str);
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    rt0Var = (rt0) rt0Var.T;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    public ArrayList v(xv4 xv4Var) {
        Size[] sizeArr;
        Rational rational;
        v20 v20Var = (v20) this.S;
        us1 us1Var = (us1) xv4Var;
        List list = (List) us1Var.b(us1.w, null);
        ArrayList arrayList = list != null ? new ArrayList(list) : null;
        if (arrayList != null) {
            return arrayList;
        }
        vk3 vk3Var = (vk3) us1Var.b(us1.v, null);
        List list2 = (List) us1Var.b(us1.u, null);
        int iP = xv4Var.p();
        if (list2 == null) {
            sizeArr = null;
            break;
        }
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                sizeArr = null;
                break;
            }
            Pair pair = (Pair) it.next();
            if (((Integer) pair.first).intValue() == iP) {
                sizeArr = (Size[]) pair.second;
                break;
            }
        }
        List listAsList = sizeArr == null ? null : Arrays.asList(sizeArr);
        if (listAsList == null) {
            listAsList = v20Var.j(iP);
        }
        ArrayList arrayList2 = new ArrayList(listAsList);
        Collections.sort(arrayList2, new wd0(true));
        if (arrayList2.isEmpty()) {
            ej5.h("SupportedOutputSizesCollector");
        }
        int i = 0;
        if (vk3Var != null) {
            Size size = (Size) ((us1) xv4Var).b(us1.t, null);
            us1Var.w();
            if (!((Boolean) xv4Var.b(xv4.M, Boolean.FALSE)).booleanValue()) {
                xv4Var.p();
            }
            vk3 vk3Var2 = (vk3) us1Var.e(us1.v);
            Rational rational2 = (Rational) this.T;
            v01 v01Var = vk3Var2.a;
            HashMap mapX = x(arrayList2);
            boolean z = rational2 == null || rational2.getNumerator() >= rational2.getDenominator();
            v01Var.getClass();
            Rational rationalW = w(0, z);
            ArrayList arrayList3 = new ArrayList(mapX.keySet());
            Collections.sort(arrayList3, new bh(rationalW, rational2));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList3.get(i2);
                i2++;
                Rational rational3 = (Rational) obj;
                linkedHashMap.put(rational3, (List) mapX.get(rational3));
            }
            if (size != null) {
                Size size3 = qw3.a;
                int height = size.getHeight() * size.getWidth();
                Iterator it2 = linkedHashMap.keySet().iterator();
                while (it2.hasNext()) {
                    List<Size> list3 = (List) linkedHashMap.get((Rational) it2.next());
                    ArrayList arrayList4 = new ArrayList();
                    for (Size size4 : list3) {
                        if (qw3.a(size4) <= height) {
                            arrayList4.add(size4);
                        }
                    }
                    list3.clear();
                    list3.addAll(arrayList4);
                }
            }
            wk3 wk3Var = vk3Var2.b;
            if (wk3Var != null) {
                Iterator it3 = linkedHashMap.keySet().iterator();
                while (it3.hasNext()) {
                    List list4 = (List) linkedHashMap.get((Rational) it3.next());
                    if (!list4.isEmpty()) {
                        int i3 = wk3Var.b;
                        if (!wk3Var.equals(wk3.c)) {
                            Size size5 = wk3Var.a;
                            if (i3 == 0) {
                                boolean zContains = list4.contains(size5);
                                list4.clear();
                                if (zContains) {
                                    list4.add(size5);
                                }
                            } else if (i3 == 1) {
                                J(list4, size5, true);
                            } else if (i3 == 2) {
                                J(list4, size5, false);
                            } else if (i3 == 3) {
                                K(list4, size5, true);
                            } else if (i3 == 4) {
                                K(list4, size5, false);
                            }
                        }
                    }
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = linkedHashMap.values().iterator();
            while (it4.hasNext()) {
                for (Size size6 : (List) it4.next()) {
                    if (!arrayList5.contains(size6)) {
                        arrayList5.add(size6);
                    }
                }
            }
            return arrayList5;
        }
        ij1 ij1Var = (ij1) this.U;
        ij1Var.getClass();
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        ArrayList arrayList6 = new ArrayList(arrayList2);
        Collections.sort(arrayList6, new wd0(true));
        ArrayList arrayList7 = new ArrayList();
        us1 us1Var2 = (us1) xv4Var;
        Size size7 = (Size) us1Var2.b(us1.t, null);
        Size size8 = (Size) arrayList6.get(0);
        if (size7 == null) {
            size7 = size8;
        } else if (qw3.a(size8) < size7.getHeight() * size7.getWidth()) {
            size7 = size8;
        }
        Size sizeA = ij1Var.a(us1Var2);
        Size size9 = qw3.b;
        int iA = qw3.a(size9);
        if (qw3.a(size7) < iA) {
            size9 = qw3.a;
        } else if (sizeA != null) {
            if (sizeA.getHeight() * sizeA.getWidth() < iA) {
                size9 = sizeA;
            }
        }
        int size10 = arrayList6.size();
        int i4 = 0;
        while (i4 < size10) {
            Object obj2 = arrayList6.get(i4);
            i4++;
            Size size11 = (Size) obj2;
            if (qw3.a(size11) <= size7.getWidth() * size7.getHeight()) {
                if (size11.getHeight() * size11.getWidth() >= qw3.a(size9) && !arrayList7.contains(size11)) {
                    arrayList7.add(size11);
                }
            }
        }
        if (arrayList7.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size9 + "\nmaxSize = " + size7 + "\ninitial size list: " + arrayList6);
        }
        pl plVar = us1.n;
        if (us1Var2.h(plVar)) {
            rational = w(((Integer) us1Var2.e(plVar)).intValue(), ij1Var.c);
        } else {
            Size sizeA2 = ij1Var.a(us1Var2);
            if (sizeA2 != null) {
                ArrayList arrayListS = s(arrayList7);
                int size12 = arrayListS.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size12) {
                        rational = new Rational(sizeA2.getWidth(), sizeA2.getHeight());
                        break;
                    }
                    Object obj3 = arrayListS.get(i5);
                    i5++;
                    Rational rational4 = (Rational) obj3;
                    if (ch.a(rational4, sizeA2)) {
                        rational = rational4;
                        break;
                    }
                }
            } else {
                rational = null;
            }
        }
        if (sizeA == null) {
            sizeA = (Size) us1Var2.b(us1.s, null);
        }
        ArrayList arrayList8 = new ArrayList();
        new HashMap();
        if (rational == null) {
            arrayList8.addAll(arrayList7);
            if (sizeA != null) {
                J(arrayList8, sizeA, true);
                return arrayList8;
            }
        } else {
            HashMap mapX2 = x(arrayList7);
            if (sizeA != null) {
                Iterator it5 = mapX2.keySet().iterator();
                while (it5.hasNext()) {
                    J((List) mapX2.get((Rational) it5.next()), sizeA, true);
                }
            }
            ArrayList arrayList9 = new ArrayList(mapX2.keySet());
            Collections.sort(arrayList9, new bh(rational, (Rational) ij1Var.d));
            int size13 = arrayList9.size();
            while (i < size13) {
                Object obj4 = arrayList9.get(i);
                i++;
                for (Size size14 : (List) mapX2.get((Rational) obj4)) {
                    if (!arrayList8.contains(size14)) {
                        arrayList8.add(size14);
                    }
                }
            }
        }
        return arrayList8;
    }

    public boolean y(CharSequence charSequence, int i, int i2, nt4 nt4Var) {
        if ((nt4Var.c & 3) == 0) {
            k11 k11Var = (k11) this.U;
            dl2 dl2VarB = nt4Var.b();
            int iA = dl2VarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) dl2VarB.U).getShort(iA + dl2VarB.R);
            }
            oq0 oq0Var = (oq0) k11Var;
            oq0Var.getClass();
            ThreadLocal threadLocal = oq0.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = oq0Var.a;
            String string = sb.toString();
            int i3 = pw2.a;
            boolean zA = ow2.a(textPaint, string);
            int i4 = nt4Var.c & 4;
            nt4Var.c = zA ? i4 | 2 : i4 | 1;
        }
        return (nt4Var.c & 3) == 2;
    }

    public boolean z() throws IOException {
        String strTrim;
        ArrayDeque arrayDeque = (ArrayDeque) this.T;
        if (((String) this.U) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.U = str;
                return true;
            }
            do {
                String line = ((BufferedReader) this.S).readLine();
                this.U = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.U = strTrim;
            } while (strTrim.isEmpty());
        }
        return true;
    }

    public /* synthetic */ l65(Object obj, Object obj2, Object obj3, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
    }

    public /* synthetic */ l65(Object obj, Object obj2, Object obj3, int i, boolean z) {
        this.R = i;
        this.U = obj;
        this.S = obj2;
        this.T = obj3;
    }

    public l65(int i) {
        this.R = i;
        switch (i) {
            case 11:
                this.S = new Object();
                break;
            case 16:
                this.S = new kw1(1);
                kw1 kw1Var = new kw1(0);
                this.T = kw1Var;
                this.U = kw1Var;
                break;
            default:
                this.S = new HashMap();
                this.T = new HashMap();
                this.U = V;
                break;
        }
    }

    public l65(CastDevice castDevice, bk6 bk6Var) {
        this.R = 7;
        k26.i(castDevice, "CastDevice parameter cannot be null");
        this.S = castDevice;
        this.T = bk6Var;
    }

    public l65(WorkDatabase_Impl workDatabase_Impl) {
        this.R = 0;
        this.S = workDatabase_Impl;
        new qt0(workDatabase_Impl, 4);
        this.T = new q74(workDatabase_Impl, 2);
        this.U = new q74(workDatabase_Impl, 3);
    }

    @Override // defpackage.xs1
    public void u() {
    }

    public l65(StreamConfigurationMap streamConfigurationMap, sp5 sp5Var) {
        this.R = 24;
        this.U = new HashMap();
        new HashMap();
        new HashMap();
        this.S = new b11(streamConfigurationMap, 29);
        this.T = sp5Var;
    }

    public l65(g92 g92Var, View view) {
        Object h92Var;
        this.R = 17;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            h92Var = new j92();
        } else {
            h92Var = i >= 33 ? new h92() : null;
        }
        this.S = h92Var;
        this.T = g92Var;
        this.U = view;
    }

    public l65(x71 x71Var) {
        this.R = 5;
        this.S = x71Var;
    }

    public l65(Context context, TypedArray typedArray) {
        this.R = 27;
        this.S = context;
        this.T = typedArray;
    }

    public l65(v20 v20Var, Size size) {
        Rational rational;
        this.R = 25;
        this.S = v20Var;
        v20Var.a();
        v20Var.e();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List listJ = v20Var.j(256);
            if (listJ.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(listJ, new wd0(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.T = rational;
        ij1 ij1Var = new ij1();
        ij1Var.a = v20Var.a();
        ij1Var.b = v20Var.e();
        ij1Var.d = rational;
        boolean z = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z = false;
        }
        ij1Var.c = z;
        this.U = ij1Var;
    }

    public l65(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, b96 b96Var) {
        this.R = 15;
        j26.c(b96Var, "Argument must not be null");
        this.S = b96Var;
        j26.c(arrayList, "Argument must not be null");
        this.T = arrayList;
        this.U = new qd1(parcelFileDescriptor);
    }

    public l65(byte[] bArr, s42 s42Var) {
        this.R = 6;
        this.S = bArr;
        this.T = null;
        this.U = s42Var;
    }

    public l65(ut2 ut2Var) {
        this.R = 21;
        this.T = ut2Var;
        this.S = new h93(10);
    }

    public l65(Uri uri, s42 s42Var) {
        this.R = 6;
        this.S = null;
        this.T = uri;
        this.U = s42Var;
    }

    public l65(r74 r74Var, gl0 gl0Var, oq0 oq0Var, Set set) {
        this.R = 12;
        this.S = gl0Var;
        this.T = r74Var;
        this.U = oq0Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            F(str, 0, str.length(), 1, true, new y11(str, 0));
        }
    }

    public l65(String str) {
        this.R = 20;
        rt0 rt0Var = new rt0(12, false);
        this.T = rt0Var;
        this.U = rt0Var;
        this.S = str;
    }

    public l65(hn3 hn3Var) {
        this.R = 3;
        this.R = 3;
        this.S = hn3Var;
        this.T = Choreographer.getInstance();
        this.U = new ya(this);
    }

    public l65(qa1 qa1Var, lx4 lx4Var, ol2 ol2Var) {
        dm2 dm2Var;
        int i;
        int i2;
        this.R = 19;
        this.U = qa1Var;
        this.S = new ArrayList();
        ol2 ol2Var2 = ol2Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            dm2Var = dm2.ECI;
            i = 1;
            if (ol2Var2 == null) {
                break;
            }
            int i5 = ol2Var2.c;
            int i6 = i3 + ol2Var2.d;
            ol2 ol2Var3 = ol2Var2.e;
            int i7 = i4;
            dm2 dm2Var2 = ol2Var2.a;
            boolean z = (dm2Var2 == dm2.BYTE && ol2Var3 == null && i5 != 0) || !(ol2Var3 == null || i5 == ol2Var3.c);
            i = z ? 1 : i7;
            if (ol2Var3 == null || ol2Var3.a != dm2Var2 || z) {
                ((ArrayList) this.S).add(0, new pl2(this, dm2Var2, ol2Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.S).add(0, new pl2(this, dm2Var, ol2Var2.b, ol2Var2.c, 0));
            }
            i4 = i;
            ol2Var2 = ol2Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = qa1Var.c;
        p41 p41Var = (p41) qa1Var.e;
        if (z2) {
            pl2 pl2Var = (pl2) ((ArrayList) this.S).get(0);
            if (pl2Var != null && pl2Var.a != dm2Var && i8 != 0) {
                ((ArrayList) this.S).add(0, new pl2(this, dm2Var, 0, 0, 0));
            }
            ((ArrayList) this.S).add(((pl2) ((ArrayList) this.S).get(0)).a == dm2Var ? 1 : 0, new pl2(this, dm2.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i9 = lx4Var.a;
        int i10 = 26;
        int iB = t00.B(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (iB == 0) {
            i10 = 9;
        } else if (iB != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int iT = t(lx4Var);
        while (i9 < i10 && !h31.c(iT, lx4.c(i9), p41Var)) {
            i9++;
        }
        while (i9 > i && h31.c(iT, lx4.c(i9 - 1), p41Var)) {
            i9--;
        }
        this.T = lx4.c(i9);
    }

    public l65(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.R = 14;
        this.T = arrayDeque;
        this.S = bufferedReader;
    }

    public l65(qf2 qf2Var, ah2 ah2Var) {
        this.R = 18;
        this.U = qf2Var;
        this.S = ah2Var;
    }
}

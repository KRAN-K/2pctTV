package defpackage;

import android.R;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.media.MediaCodec;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.lang.reflect.Constructor;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class rt0 implements fl3, fg1, gj2, ry0 {
    public static final int[] U = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public final /* synthetic */ int R;
    public Object S;
    public Object T;

    public /* synthetic */ rt0(int i, Object obj, Object obj2, boolean z) {
        this.R = i;
        this.T = obj;
        this.S = obj2;
    }

    public static String H(rt0 rt0Var) {
        Collection<String> collection = (Collection) rt0Var.T;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) rt0Var.S;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                throw new IllegalArgumentException("Invalid application ID: ".concat(str));
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (collection != null) {
            if (collection.isEmpty()) {
                throw new IllegalArgumentException("Must specify at least one namespace");
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String string : collection) {
                z50.b(string);
                if (!z) {
                    sb.append(",");
                }
                if (!z50.a.matcher(string).matches()) {
                    StringBuilder sb2 = new StringBuilder(string.length());
                    for (int i = 0; i < string.length(); i++) {
                        char cCharAt = string.charAt(i);
                        if ((cCharAt < 'A' || cCharAt > 'Z') && ((cCharAt < 'a' || cCharAt > 'z') && !((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '_' || cCharAt == '-' || cCharAt == '.' || cCharAt == ':'))) {
                            sb2.append(String.format("%%%04x", Integer.valueOf(cCharAt)));
                        } else {
                            sb2.append(cCharAt);
                        }
                    }
                    string = sb2.toString();
                }
                sb.append(string);
                z = false;
            }
        }
        if (str == null && collection == null) {
            sb.append("/");
        }
        if (collection == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    public void B(j83 j83Var, Object obj) {
        HashMap map = (HashMap) this.T;
        zi1 zi1Var = (zi1) map.get(j83Var);
        if (zi1Var == null) {
            zi1Var = new zi1(j83Var);
            zi1Var.d = zi1Var;
            zi1 zi1Var2 = (zi1) this.S;
            zi1Var.d = zi1Var2.d;
            zi1Var.c = zi1Var2;
            zi1Var2.d = zi1Var;
            zi1Var.d.c = zi1Var;
            map.put(j83Var, zi1Var);
        } else {
            j83Var.a();
        }
        if (zi1Var.b == null) {
            zi1Var.b = new ArrayList();
        }
        zi1Var.b.add(obj);
    }

    public void C(hm3 hm3Var, Object obj) {
        if (((EnumMap) this.T) == null) {
            this.T = new EnumMap(hm3.class);
        }
        ((EnumMap) this.T).put(hm3Var, obj);
    }

    public void D(Object obj) {
        e41 e41Var = (e41) this.S;
        ArrayDeque arrayDeque = (ArrayDeque) ((SoftReference) e41Var.get()).get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            e41Var.set(new SoftReference(arrayDeque));
        }
        if (arrayDeque.size() < 12) {
            arrayDeque.push(obj);
        }
    }

    public Object E() {
        zi1 zi1Var = (zi1) this.S;
        zi1 zi1Var2 = zi1Var.d;
        while (true) {
            boolean zEquals = zi1Var2.equals(zi1Var);
            Object obj = zi1Var2.a;
            if (zEquals) {
                return null;
            }
            ArrayList arrayList = zi1Var2.b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? zi1Var2.b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            zi1 zi1Var3 = zi1Var2.d;
            zi1Var3.c = zi1Var2.c;
            zi1Var2.c.d = zi1Var3;
            ((HashMap) this.T).remove(obj);
            ((j83) obj).a();
            zi1Var2 = zi1Var2.d;
        }
    }

    public void F(boolean z) {
        d21 d21Var = (d21) ((sp5) ((qk5) this.T).S).S;
        if (d21Var.T != z) {
            if (d21Var.S != null) {
                n11 n11VarA = n11.a();
                c21 c21Var = d21Var.S;
                n11VarA.getClass();
                n26.e(c21Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = n11VarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    n11VarA.b.remove(c21Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            d21Var.T = z;
            if (z) {
                d21.a(d21Var.R, n11.a().b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable G(Drawable drawable, boolean z) {
        if (drawable instanceof z65) {
            ((a75) ((z65) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = G(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                    layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                    layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                    layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                    layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                    layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                    layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                    layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                    layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                    layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.T) == null) {
                    this.T = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    @Override // defpackage.ry0
    public void a(int i, aj2 aj2Var, Exception exc) {
        Pair pairU = u(i, aj2Var);
        if (pairU != null) {
            ((o74) ((oj2) this.T).j).c(new q7(this, pairU, exc, 22));
        }
    }

    @Override // defpackage.fg1
    public void b(Throwable th) {
        switch (this.R) {
            case 4:
                break;
            default:
                int i = ((k54) this.S).f;
                if (i == 2 && (th instanceof CancellationException)) {
                    ej5.a("SurfaceProcessorNode");
                } else {
                    h86.b(i);
                    ej5.i("SurfaceProcessorNode");
                }
                break;
        }
    }

    @Override // defpackage.gj2
    public void c(int i, aj2 aj2Var, xc2 xc2Var) {
        Pair pairU = u(i, aj2Var);
        if (pairU != null) {
            ((o74) ((oj2) this.T).j).c(new jj2(this, pairU, xc2Var, 1));
        }
    }

    @Override // defpackage.gj2
    public void d(int i, aj2 aj2Var, xc2 xc2Var) {
        Pair pairU = u(i, aj2Var);
        if (pairU != null) {
            ((o74) ((oj2) this.T).j).c(new jj2(this, pairU, xc2Var, 0));
        }
    }

    @Override // defpackage.ry0
    public void e(int i, aj2 aj2Var, int i2) {
        Pair pairU = u(i, aj2Var);
        if (pairU != null) {
            ((o74) ((oj2) this.T).j).c(new k7(this, pairU, i2, 11));
        }
    }

    @Override // defpackage.gj2
    public void f(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        Pair pairU = u(i, aj2Var);
        if (pairU != null) {
            ((o74) ((oj2) this.T).j).c(new kj2(this, pairU, r52Var, xc2Var, 1));
        }
    }

    @Override // defpackage.gj2
    public void g(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        Pair pairU = u(i, aj2Var);
        if (pairU != null) {
            ((o74) ((oj2) this.T).j).c(new kj2(this, pairU, r52Var, xc2Var, 0));
        }
    }

    public Object h() {
        e41 e41Var = (e41) this.S;
        ArrayDeque arrayDeque = (ArrayDeque) ((SoftReference) e41Var.get()).get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            e41Var.set(new SoftReference(arrayDeque));
        }
        return !arrayDeque.isEmpty() ? arrayDeque.pop() : ((Supplier) this.T).get();
    }

    @Override // defpackage.gj2
    public void i(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        Pair pairU = u(i, aj2Var);
        if (pairU != null) {
            ((o74) ((oj2) this.T).j).c(new kj2(this, pairU, r52Var, xc2Var, 2));
        }
    }

    @Override // defpackage.gj2
    public void j(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var, IOException iOException, boolean z) {
        Pair pairU = u(i, aj2Var);
        if (pairU != null) {
            ((o74) ((oj2) this.T).j).c(new el1(this, pairU, r52Var, xc2Var, iOException, z, 2));
        }
    }

    @Override // defpackage.ry0
    public void k(int i, aj2 aj2Var) {
        Pair pairU = u(i, aj2Var);
        if (pairU != null) {
            ((o74) ((oj2) this.T).j).c(new lj2(this, pairU, 0));
        }
    }

    @Override // defpackage.j31
    public boolean l(Object obj, File file, lv2 lv2Var) {
        return ((gu) this.T).l(new ku((ju) this.S, ((BitmapDrawable) ((al3) obj).get()).getBitmap()), file, lv2Var);
    }

    @Override // defpackage.ry0
    public void m(int i, aj2 aj2Var) {
        Pair pairU = u(i, aj2Var);
        if (pairU != null) {
            ((o74) ((oj2) this.T).j).c(new lj2(this, pairU, 2));
        }
    }

    @Override // defpackage.fl3
    public int n(lv2 lv2Var) {
        return 2;
    }

    @Override // defpackage.ry0
    public void o(int i, aj2 aj2Var) {
        Pair pairU = u(i, aj2Var);
        if (pairU != null) {
            ((o74) ((oj2) this.T).j).c(new lj2(this, pairU, 1));
        }
    }

    @Override // defpackage.fg1
    public void onSuccess(Object obj) {
        switch (this.R) {
            case 4:
                ((x00) this.T).d0.remove((y40) this.S);
                int iB = t00.B(((x00) this.T).y0);
                if (iB != 1 && iB != 4) {
                    if (iB == 5 || (iB == 6 && ((x00) this.T).b0 != 0)) {
                        ((x00) this.T).t("Camera reopen required. Checking if the current camera can be closed safely.");
                    }
                }
                if (((x00) this.T).d0.isEmpty()) {
                    x00 x00Var = (x00) this.T;
                    if (x00Var.a0 != null) {
                        x00Var.t("closing camera");
                        ((x00) this.T).a0.close();
                        ((x00) this.T).a0 = null;
                    }
                }
                break;
            default:
                l54 l54Var = (l54) obj;
                l54Var.getClass();
                hs0 hs0Var = (hs0) ((ah2) this.T).R;
                if (!hs0Var.V.get()) {
                    g gVar = new g(hs0Var, l54Var, 24);
                    Objects.requireNonNull(l54Var);
                    hs0Var.b(gVar, new dp0(l54Var, 3));
                } else {
                    l54Var.close();
                }
                break;
        }
    }

    public void p() {
        this.S = null;
        this.T = null;
    }

    public byte[] q(n51 n51Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.T;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.S;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(n51Var.R);
            dataOutputStream.writeByte(0);
            String str = n51Var.S;
            if (str == null) {
                str = "";
            }
            dataOutputStream.writeBytes(str);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(n51Var.T);
            dataOutputStream.writeLong(n51Var.U);
            dataOutputStream.write(n51Var.V);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Object r(j83 j83Var) {
        HashMap map = (HashMap) this.T;
        zi1 zi1Var = (zi1) map.get(j83Var);
        if (zi1Var == null) {
            zi1Var = new zi1(j83Var);
            map.put(j83Var, zi1Var);
        } else {
            j83Var.a();
        }
        zi1 zi1Var2 = zi1Var.d;
        zi1Var2.c = zi1Var.c;
        zi1Var.c.d = zi1Var2;
        zi1 zi1Var3 = (zi1) this.S;
        zi1Var.d = zi1Var3;
        zi1 zi1Var4 = zi1Var3.c;
        zi1Var.c = zi1Var4;
        zi1Var4.d = zi1Var;
        zi1Var.d.c = zi1Var;
        ArrayList arrayList = zi1Var.b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return zi1Var.b.remove(size - 1);
        }
        return null;
    }

    public LinkedHashSet s() {
        LinkedHashSet linkedHashSet;
        synchronized (this.S) {
            linkedHashSet = new LinkedHashSet(((LinkedHashMap) this.T).values());
        }
        return linkedHashSet;
    }

    public ArrayList t(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.S;
        gn3 gn3VarF = gn3.f(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            gn3VarF.H(1);
        } else {
            gn3VarF.h(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(gn3VarF);
        try {
            ArrayList arrayList = new ArrayList(cursorM.getCount());
            while (cursorM.moveToNext()) {
                arrayList.add(cursorM.isNull(0) ? null : cursorM.getString(0));
            }
            return arrayList;
        } finally {
            cursorM.close();
            gn3VarF.k();
        }
    }

    public String toString() {
        switch (this.R) {
            case 10:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                zi1 zi1Var = (zi1) this.S;
                zi1 zi1Var2 = zi1Var.c;
                boolean z = false;
                while (!zi1Var2.equals(zi1Var)) {
                    sb.append('{');
                    sb.append(zi1Var2.a);
                    sb.append(':');
                    ArrayList arrayList = zi1Var2.b;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    zi1Var2 = zi1Var2.c;
                    z = true;
                }
                if (z) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            case 11:
            case 12:
            case 15:
            case 16:
            default:
                return super.toString();
            case 13:
                String str = "[ ";
                if (((ox3) this.S) != null) {
                    for (int i = 0; i < 9; i++) {
                        str = str + ((ox3) this.S).Y[i] + " ";
                    }
                }
                return str + "] " + ((ox3) this.S);
            case 14:
                return (String) this.S;
            case 17:
                return ((String) this.S) + ", " + ((String) this.T);
            case 18:
                return "Bounds{lower=" + ((bv1) this.S) + " upper=" + ((bv1) this.T) + "}";
        }
    }

    public Pair u(int i, aj2 aj2Var) {
        aj2 aj2VarA;
        nj2 nj2Var = (nj2) this.S;
        aj2 aj2Var2 = null;
        if (aj2Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= nj2Var.c.size()) {
                    aj2VarA = null;
                    break;
                }
                if (((aj2) nj2Var.c.get(i2)).d == aj2Var.d) {
                    Object obj = aj2Var.a;
                    Object obj2 = nj2Var.b;
                    int i3 = p73.j;
                    aj2VarA = aj2Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (aj2VarA == null) {
                return null;
            }
            aj2Var2 = aj2VarA;
        }
        return Pair.create(Integer.valueOf(i + nj2Var.d), aj2Var2);
    }

    public u71 v(Object... objArr) {
        Constructor constructorA;
        synchronized (((AtomicBoolean) this.T)) {
            if (!((AtomicBoolean) this.T).get()) {
                try {
                    constructorA = ((wo0) this.S).a();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.T).set(true);
                    constructorA = null;
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
            constructorA = null;
        }
        if (constructorA == null) {
            return null;
        }
        try {
            return (u71) constructorA.newInstance(objArr);
        } catch (Exception e2) {
            throw new IllegalStateException("Unexpected error creating extractor", e2);
        }
    }

    public KeyListener w(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((sp5) ((qk5) this.T).S).getClass();
        if (keyListener instanceof w11) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new w11(keyListener);
    }

    public void x(l00 l00Var) {
        synchronized (this.S) {
            try {
                l00Var.getClass();
                for (String str : new LinkedHashSet(l00Var.f)) {
                    ej5.a("CameraRepository");
                    ((LinkedHashMap) this.T).put(str, l00Var.a(str));
                }
            } catch (n30 e) {
                throw new lu1(e);
            }
        }
    }

    public void y(AttributeSet attributeSet, int i) {
        switch (this.R) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.S;
                l65 l65VarE = l65.E(absSeekBar.getContext(), attributeSet, U, i);
                Drawable drawableO = l65VarE.o(0);
                if (drawableO != null) {
                    if (drawableO instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableO;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawableG = G(animationDrawable.getFrame(i2), true);
                            drawableG.setLevel(ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS);
                            animationDrawable2.addFrame(drawableG, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS);
                        drawableO = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableO);
                }
                Drawable drawableO2 = l65VarE.o(1);
                if (drawableO2 != null) {
                    absSeekBar.setProgressDrawable(G(drawableO2, false));
                }
                l65VarE.G();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.S).getContext().obtainStyledAttributes(attributeSet, lf3.i, i, 0);
                try {
                    boolean z = true;
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    F(z);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public t11 z(InputConnection inputConnection, EditorInfo editorInfo) {
        qk5 qk5Var = (qk5) this.T;
        if (inputConnection == null) {
            qk5Var.getClass();
            inputConnection = null;
        } else {
            sp5 sp5Var = (sp5) qk5Var.S;
            sp5Var.getClass();
            if (!(inputConnection instanceof t11)) {
                inputConnection = new t11((EditText) sp5Var.R, inputConnection, editorInfo);
            }
        }
        return (t11) inputConnection;
    }

    public /* synthetic */ rt0(int i, boolean z) {
        this.R = i;
    }

    public /* synthetic */ rt0(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    public rt0(WorkDatabase_Impl workDatabase_Impl) {
        this.R = 0;
        this.S = workDatabase_Impl;
        this.T = new qt0(workDatabase_Impl, 0);
    }

    public rt0(Supplier supplier) {
        this.R = 15;
        this.T = supplier;
        this.S = new e41(new r80(5), 1);
    }

    public rt0(ta3 ta3Var) {
        this.R = 13;
        this.T = ta3Var;
    }

    public rt0(String str) {
        this.R = 14;
        System.currentTimeMillis();
        this.S = str;
        this.T = null;
    }

    public rt0(int i) {
        this.R = i;
        switch (i) {
            case 8:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.S = byteArrayOutputStream;
                this.T = new DataOutputStream(byteArrayOutputStream);
                break;
            case 10:
                this.S = new zi1(null);
                this.T = new HashMap();
                break;
            case 20:
                this.S = new ArrayList();
                this.T = new ArrayList();
                new ArrayList();
                break;
            default:
                this.S = new Object();
                this.T = new LinkedHashMap();
                new HashSet();
                break;
        }
    }

    private final void A(Throwable th) {
    }

    public rt0(AbsSeekBar absSeekBar) {
        this.R = 1;
        this.S = absSeekBar;
    }

    public rt0(EditText editText) {
        this.R = 2;
        this.S = editText;
        this.T = new qk5(editText);
    }

    public rt0(MediaCodec.CryptoInfo cryptoInfo) {
        this.R = 6;
        this.S = cryptoInfo;
        this.T = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public rt0(wo0 wo0Var) {
        this.R = 7;
        this.S = wo0Var;
        this.T = new AtomicBoolean(false);
    }
}

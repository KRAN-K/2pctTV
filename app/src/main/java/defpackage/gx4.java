package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gx4 extends xw4 {
    public static final PorterDuff.Mode a0 = PorterDuff.Mode.SRC_IN;
    public ex4 S;
    public PorterDuffColorFilter T;
    public ColorFilter U;
    public boolean V;
    public boolean W;
    public final float[] X;
    public final Matrix Y;
    public final Rect Z;

    public gx4() {
        this.W = true;
        this.X = new float[9];
        this.Y = new Matrix();
        this.Z = new Rect();
        ex4 ex4Var = new ex4();
        ex4Var.c = null;
        ex4Var.d = a0;
        ex4Var.b = new dx4();
        this.S = ex4Var;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.R;
        if (drawable == null) {
            return false;
        }
        mx0.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.Z;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.U;
        if (colorFilter == null) {
            colorFilter = this.T;
        }
        Matrix matrix = this.Y;
        canvas.getMatrix(matrix);
        float[] fArr = this.X;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && nx0.a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        ex4 ex4Var = this.S;
        Bitmap bitmap = ex4Var.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != ex4Var.f.getHeight()) {
            ex4Var.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            ex4Var.k = true;
        }
        if (this.W) {
            ex4 ex4Var2 = this.S;
            if (ex4Var2.k || ex4Var2.g != ex4Var2.c || ex4Var2.h != ex4Var2.d || ex4Var2.j != ex4Var2.e || ex4Var2.i != ex4Var2.b.getRootAlpha()) {
                ex4 ex4Var3 = this.S;
                ex4Var3.f.eraseColor(0);
                Canvas canvas2 = new Canvas(ex4Var3.f);
                dx4 dx4Var = ex4Var3.b;
                dx4Var.a(dx4Var.g, dx4.p, canvas2, iMin, iMin2);
                ex4 ex4Var4 = this.S;
                ex4Var4.g = ex4Var4.c;
                ex4Var4.h = ex4Var4.d;
                ex4Var4.i = ex4Var4.b.getRootAlpha();
                ex4Var4.j = ex4Var4.e;
                ex4Var4.k = false;
            }
        } else {
            ex4 ex4Var5 = this.S;
            ex4Var5.f.eraseColor(0);
            Canvas canvas3 = new Canvas(ex4Var5.f);
            dx4 dx4Var2 = ex4Var5.b;
            dx4Var2.a(dx4Var2.g, dx4.p, canvas3, iMin, iMin2);
        }
        ex4 ex4Var6 = this.S;
        if (ex4Var6.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (ex4Var6.l == null) {
                Paint paint2 = new Paint();
                ex4Var6.l = paint2;
                paint2.setFilterBitmap(true);
            }
            ex4Var6.l.setAlpha(ex4Var6.b.getRootAlpha());
            ex4Var6.l.setColorFilter(colorFilter);
            paint = ex4Var6.l;
        }
        canvas.drawBitmap(ex4Var6.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.R;
        return drawable != null ? drawable.getAlpha() : this.S.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.R;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.S.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.R;
        return drawable != null ? mx0.c(drawable) : this.U;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.R != null) {
            return new fx4(this.R.getConstantState());
        }
        this.S.a = getChangingConfigurations();
        return this.S;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.R;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.S.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.R;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.S.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.R;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.R;
        return drawable != null ? drawable.isAutoMirrored() : this.S.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.R;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        ex4 ex4Var = this.S;
        if (ex4Var == null) {
            return false;
        }
        dx4 dx4Var = ex4Var.b;
        if (dx4Var.n == null) {
            dx4Var.n = Boolean.valueOf(dx4Var.g.a());
        }
        if (dx4Var.n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.S.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.V && super.mutate() == this) {
            ex4 ex4Var = this.S;
            ex4 ex4Var2 = new ex4();
            ex4Var2.c = null;
            ex4Var2.d = a0;
            if (ex4Var != null) {
                ex4Var2.a = ex4Var.a;
                dx4 dx4Var = new dx4(ex4Var.b);
                ex4Var2.b = dx4Var;
                if (ex4Var.b.e != null) {
                    dx4Var.e = new Paint(ex4Var.b.e);
                }
                if (ex4Var.b.d != null) {
                    ex4Var2.b.d = new Paint(ex4Var.b.d);
                }
                ex4Var2.c = ex4Var.c;
                ex4Var2.d = ex4Var.d;
                ex4Var2.e = ex4Var.e;
            }
            this.S = ex4Var2;
            this.V = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.R;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        ex4 ex4Var = this.S;
        ColorStateList colorStateList = ex4Var.c;
        if (colorStateList == null || (mode = ex4Var.d) == null) {
            z = false;
        } else {
            this.T = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        dx4 dx4Var = ex4Var.b;
        if (dx4Var.n == null) {
            dx4Var.n = Boolean.valueOf(dx4Var.g.a());
        }
        if (dx4Var.n.booleanValue()) {
            boolean zB = ex4Var.b.g.b(iArr);
            ex4Var.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.S.b.getRootAlpha() != i) {
            this.S.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.S.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.U = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.R;
        if (drawable != null) {
            j96.c(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.R;
        if (drawable != null) {
            mx0.h(drawable, colorStateList);
            return;
        }
        ex4 ex4Var = this.S;
        if (ex4Var.c != colorStateList) {
            ex4Var.c = colorStateList;
            this.T = a(colorStateList, ex4Var.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.R;
        if (drawable != null) {
            mx0.i(drawable, mode);
            return;
        }
        ex4 ex4Var = this.S;
        if (ex4Var.d != mode) {
            ex4Var.d = mode;
            this.T = a(ex4Var.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.R;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        char c;
        int i2;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.R;
        if (drawable != null) {
            mx0.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        ex4 ex4Var = this.S;
        ex4Var.b = new dx4();
        TypedArray typedArrayD = ya6.d(resources, theme, attributeSet, sn0.a);
        ex4 ex4Var2 = this.S;
        dx4 dx4Var = ex4Var2.b;
        int i3 = !ya6.c(xmlPullParser, "tintMode") ? -1 : typedArrayD.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        ex4Var2.d = mode;
        ColorStateList colorStateListA = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayD.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i5 >= 28 && i5 <= 31) {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = typedArrayD.getResources();
                int resourceId = typedArrayD.getResourceId(1, 0);
                ThreadLocal threadLocal = dd0.a;
                try {
                    colorStateListA = dd0.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            ex4Var2.c = colorStateList;
        }
        boolean z = ex4Var2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayD.getBoolean(5, z);
        }
        ex4Var2.e = z;
        float f = dx4Var.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayD.getFloat(7, f);
        }
        dx4Var.j = f;
        float f2 = dx4Var.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayD.getFloat(8, f2);
        }
        dx4Var.k = f2;
        if (dx4Var.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 > 0.0f) {
            dx4Var.h = typedArrayD.getDimension(3, dx4Var.h);
            float dimension = typedArrayD.getDimension(2, dx4Var.i);
            dx4Var.i = dimension;
            if (dx4Var.h <= 0.0f) {
                throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = dx4Var.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = typedArrayD.getFloat(4, alpha);
                }
                dx4Var.setAlpha(alpha);
                String string = typedArrayD.getString(0);
                if (string != null) {
                    dx4Var.m = string;
                    dx4Var.o.put(string, dx4Var);
                }
                typedArrayD.recycle();
                ex4Var.a = getChangingConfigurations();
                ex4Var.k = true;
                ex4 ex4Var3 = this.S;
                dx4 dx4Var2 = ex4Var3.b;
                ArrayDeque arrayDeque = new ArrayDeque();
                ax4 ax4Var = dx4Var2.g;
                tg tgVar = dx4Var2.o;
                arrayDeque.push(ax4Var);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z2 = true;
                while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        ax4 ax4Var2 = (ax4) arrayDeque.peek();
                        i = depth;
                        if ("path".equals(name)) {
                            zw4 zw4Var = new zw4();
                            zw4Var.e = 0.0f;
                            zw4Var.g = 1.0f;
                            zw4Var.h = 1.0f;
                            zw4Var.i = 0.0f;
                            zw4Var.j = 1.0f;
                            zw4Var.k = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            zw4Var.l = cap2;
                            Paint.Join join2 = Paint.Join.MITER;
                            zw4Var.m = join2;
                            zw4Var.n = 4.0f;
                            TypedArray typedArrayD2 = ya6.d(resources, theme, attributeSet, sn0.c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = typedArrayD2.getString(0);
                                if (string2 != null) {
                                    zw4Var.b = string2;
                                }
                                String string3 = typedArrayD2.getString(2);
                                if (string3 != null) {
                                    zw4Var.a = n16.D(string3);
                                }
                                zw4Var.f = ya6.b(typedArrayD2, xmlPullParser, theme, "fillColor", 1);
                                float f3 = zw4Var.h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f3 = typedArrayD2.getFloat(12, f3);
                                }
                                zw4Var.h = f3;
                                int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayD2.getInt(8, -1) : -1;
                                Paint.Cap cap3 = zw4Var.l;
                                if (i6 == 0) {
                                    cap = cap2;
                                } else if (i6 != 1) {
                                    cap = i6 != 2 ? cap3 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                zw4Var.l = cap;
                                int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayD2.getInt(9, -1) : -1;
                                Paint.Join join3 = zw4Var.m;
                                if (i7 == 0) {
                                    join = join2;
                                } else if (i7 != 1) {
                                    join = i7 != 2 ? join3 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                zw4Var.m = join;
                                float f4 = zw4Var.n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f4 = typedArrayD2.getFloat(10, f4);
                                }
                                zw4Var.n = f4;
                                zw4Var.d = ya6.b(typedArrayD2, xmlPullParser, theme, "strokeColor", 3);
                                float f5 = zw4Var.g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f5 = typedArrayD2.getFloat(11, f5);
                                }
                                zw4Var.g = f5;
                                float f6 = zw4Var.e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f6 = typedArrayD2.getFloat(4, f6);
                                }
                                zw4Var.e = f6;
                                float f7 = zw4Var.j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f7 = typedArrayD2.getFloat(6, f7);
                                }
                                zw4Var.j = f7;
                                float f8 = zw4Var.k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f8 = typedArrayD2.getFloat(7, f8);
                                }
                                zw4Var.k = f8;
                                float f9 = zw4Var.i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f9 = typedArrayD2.getFloat(5, f9);
                                }
                                zw4Var.i = f9;
                                int i8 = zw4Var.c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i8 = typedArrayD2.getInt(13, i8);
                                }
                                zw4Var.c = i8;
                            }
                            typedArrayD2.recycle();
                            ax4Var2.b.add(zw4Var);
                            if (zw4Var.getPathName() != null) {
                                tgVar.put(zw4Var.getPathName(), zw4Var);
                            }
                            ex4Var3.a = ex4Var3.a;
                            z2 = false;
                            c = '\b';
                        } else {
                            c = '\b';
                            if ("clip-path".equals(name)) {
                                yw4 yw4Var = new yw4();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray typedArrayD3 = ya6.d(resources, theme, attributeSet, sn0.d);
                                    String string4 = typedArrayD3.getString(0);
                                    if (string4 != null) {
                                        yw4Var.b = string4;
                                    }
                                    String string5 = typedArrayD3.getString(1);
                                    if (string5 != null) {
                                        yw4Var.a = n16.D(string5);
                                    }
                                    yw4Var.c = !ya6.c(xmlPullParser, "fillType") ? 0 : typedArrayD3.getInt(2, 0);
                                    typedArrayD3.recycle();
                                }
                                ax4Var2.b.add(yw4Var);
                                if (yw4Var.getPathName() != null) {
                                    tgVar.put(yw4Var.getPathName(), yw4Var);
                                }
                                ex4Var3.a = ex4Var3.a;
                            } else if ("group".equals(name)) {
                                ax4 ax4Var3 = new ax4();
                                TypedArray typedArrayD4 = ya6.d(resources, theme, attributeSet, sn0.b);
                                float f10 = ax4Var3.c;
                                if (ya6.c(xmlPullParser, "rotation")) {
                                    f10 = typedArrayD4.getFloat(5, f10);
                                }
                                ax4Var3.c = f10;
                                ax4Var3.d = typedArrayD4.getFloat(1, ax4Var3.d);
                                ax4Var3.e = typedArrayD4.getFloat(2, ax4Var3.e);
                                float f11 = ax4Var3.f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f11 = typedArrayD4.getFloat(3, f11);
                                }
                                ax4Var3.f = f11;
                                float f12 = ax4Var3.g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f12 = typedArrayD4.getFloat(4, f12);
                                }
                                ax4Var3.g = f12;
                                float f13 = ax4Var3.h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f13 = typedArrayD4.getFloat(6, f13);
                                }
                                ax4Var3.h = f13;
                                float f14 = ax4Var3.i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f14 = typedArrayD4.getFloat(7, f14);
                                }
                                ax4Var3.i = f14;
                                String string6 = typedArrayD4.getString(0);
                                if (string6 != null) {
                                    ax4Var3.k = string6;
                                }
                                ax4Var3.c();
                                typedArrayD4.recycle();
                                ax4Var2.b.add(ax4Var3);
                                arrayDeque.push(ax4Var3);
                                if (ax4Var3.getGroupName() != null) {
                                    tgVar.put(ax4Var3.getGroupName(), ax4Var3);
                                }
                                ex4Var3.a = ex4Var3.a;
                            }
                        }
                        i2 = 1;
                    } else {
                        i = depth;
                        c = '\b';
                        i2 = 1;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i4 = i2;
                    depth = i;
                }
                if (!z2) {
                    this.T = a(ex4Var.c, ex4Var.d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public gx4(ex4 ex4Var) {
        this.W = true;
        this.X = new float[9];
        this.Y = new Matrix();
        this.Z = new Rect();
        this.S = ex4Var;
        this.T = a(ex4Var.c, ex4Var.d);
    }
}

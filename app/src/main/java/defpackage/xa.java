package defpackage;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xa extends xw4 implements Animatable {
    public final Context T;
    public x3 U = null;
    public ArrayList V = null;
    public final ua W = new ua(this);
    public final va S = new va();

    public xa(Context context, int i) {
        this.T = context;
    }

    @Override // defpackage.xw4, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.R;
        if (drawable != null) {
            mx0.a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.R;
        if (drawable != null) {
            return mx0.b(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        va vaVar = this.S;
        vaVar.a.draw(canvas);
        if (vaVar.b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.R;
        return drawable != null ? drawable.getAlpha() : this.S.a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.R;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.S.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.R;
        return drawable != null ? mx0.c(drawable) : this.S.a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.R != null) {
            return new wa(this.R.getConstantState(), 0);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.R;
        return drawable != null ? drawable.getIntrinsicHeight() : this.S.a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.R;
        return drawable != null ? drawable.getIntrinsicWidth() : this.S.a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.R;
        return drawable != null ? drawable.getOpacity() : this.S.a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        va vaVar;
        Drawable drawable = this.R;
        if (drawable != null) {
            mx0.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            vaVar = this.S;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayD = ya6.d(resources, theme, attributeSet, sn0.e);
                    int resourceId = typedArrayD.getResourceId(0, 0);
                    if (resourceId != 0) {
                        gx4 gx4Var = new gx4();
                        ThreadLocal threadLocal = ql3.a;
                        gx4Var.R = ll3.a(resources, resourceId, theme);
                        new fx4(gx4Var.R.getConstantState());
                        gx4Var.W = false;
                        gx4Var.setCallback(this.W);
                        gx4 gx4Var2 = vaVar.a;
                        if (gx4Var2 != null) {
                            gx4Var2.setCallback(null);
                        }
                        vaVar.a = gx4Var;
                    }
                    typedArrayD.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, sn0.f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.T;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        animatorLoadAnimator.setTarget(vaVar.a.S.b.o.getOrDefault(string, null));
                        if (vaVar.c == null) {
                            vaVar.c = new ArrayList();
                            vaVar.d = new tg();
                        }
                        vaVar.c.add(animatorLoadAnimator);
                        vaVar.d.put(animatorLoadAnimator, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (vaVar.b == null) {
            vaVar.b = new AnimatorSet();
        }
        vaVar.b.playTogether(vaVar.c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.R;
        return drawable != null ? drawable.isAutoMirrored() : this.S.a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.R;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.S.b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.R;
        return drawable != null ? drawable.isStateful() : this.S.a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.S.a.setBounds(rect);
        }
    }

    @Override // defpackage.xw4, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        Drawable drawable = this.R;
        return drawable != null ? drawable.setLevel(i) : this.S.a.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.R;
        return drawable != null ? drawable.setState(iArr) : this.S.a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.S.a.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.S.a.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.S.a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.R;
        if (drawable != null) {
            j96.c(drawable, i);
        } else {
            this.S.a.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.R;
        if (drawable != null) {
            mx0.h(drawable, colorStateList);
        } else {
            this.S.a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.R;
        if (drawable != null) {
            mx0.i(drawable, mode);
        } else {
            this.S.a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.R;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.S.a.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.R;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        va vaVar = this.S;
        if (vaVar.b.isStarted()) {
            return;
        }
        vaVar.b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.R;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.S.b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fd0 extends View {
    public final float R;
    public final Paint S;
    public final Paint T;
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public float a0;
    public float b0;
    public float c0;
    public float d0;
    public float e0;
    public float f0;
    public df1 g0;

    public fd0(Context context) {
        super(context, null, 0);
        float f = getResources().getDisplayMetrics().density;
        this.R = f;
        this.S = new Paint(1);
        this.T = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(2.0f * f);
        paint.setColor(-1);
        this.U = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(f * 4.0f);
        paint2.setColor(1711276032);
        this.V = paint2;
        this.W = new Paint(1);
        this.f0 = 1.0f;
        if (Build.VERSION.SDK_INT < 28) {
            setLayerType(1, null);
        }
        setFocusable(true);
        setClickable(true);
    }

    public final int getColor() {
        return Color.HSVToColor(new float[]{this.a0, this.b0, this.f0});
    }

    public final df1 getOnColorChanged() {
        return this.g0;
    }

    public final float getValue() {
        return this.f0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xv1.f(canvas, "canvas");
        float f = this.e0;
        if (f <= 0.0f) {
            return;
        }
        canvas.drawCircle(this.c0, this.d0, f, this.S);
        float f2 = this.f0;
        if (f2 < 1.0f) {
            int iArgb = Color.argb((int) ((1.0f - f2) * 255), 0, 0, 0);
            Paint paint = this.T;
            paint.setColor(iArgb);
            canvas.drawCircle(this.c0, this.d0, this.e0, paint);
        }
        double radians = Math.toRadians(this.a0);
        float fCos = this.c0 + ((float) (Math.cos(radians) * ((double) this.b0) * ((double) this.e0)));
        float fSin = this.d0 + ((float) (Math.sin(radians) * ((double) this.b0) * ((double) this.e0)));
        int color = getColor();
        Paint paint2 = this.W;
        paint2.setColor(color);
        float f3 = this.R;
        canvas.drawCircle(fCos, fSin, f3 * 9.0f, paint2);
        canvas.drawCircle(fCos, fSin, f3 * 9.0f, this.V);
        Paint paint3 = this.U;
        canvas.drawCircle(fCos, fSin, 9.0f * f3, paint3);
        if (isFocused()) {
            paint3.setColor(-1);
            paint3.setStrokeWidth(3.0f * f3);
            canvas.drawCircle(this.c0, this.d0, (f3 * 2.0f) + this.e0, paint3);
            paint3.setStrokeWidth(f3 * 2.0f);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        invalidate();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        xv1.f(keyEvent, "event");
        switch (i) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                float f = this.b0;
                if (f >= 1.0f) {
                    return super.onKeyDown(i, keyEvent);
                }
                float f2 = f + 0.08f;
                this.b0 = f2 <= 1.0f ? f2 : 1.0f;
                break;
            case 20:
                float f3 = this.b0;
                if (f3 <= 0.0f) {
                    return super.onKeyDown(i, keyEvent);
                }
                float f4 = f3 - 0.08f;
                this.b0 = f4 >= 0.0f ? f4 : 0.0f;
                break;
            case 21:
                this.a0 = ((this.a0 - 15.0f) + 360.0f) % 360.0f;
                if (this.b0 <= 0.01f) {
                    this.b0 = 1.0f;
                }
                break;
            case 22:
                this.a0 = (this.a0 + 15.0f) % 360.0f;
                if (this.b0 <= 0.01f) {
                    this.b0 = 1.0f;
                }
                break;
            default:
                return super.onKeyDown(i, keyEvent);
        }
        invalidate();
        df1 df1Var = this.g0;
        if (df1Var == null) {
            return true;
        }
        df1Var.invoke(Integer.valueOf(getColor()));
        return true;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c0 = i / 2.0f;
        this.d0 = i2 / 2.0f;
        this.e0 = (Math.min(i, i2) / 2.0f) - (this.R * 4.0f);
        int[] iArr = new int[361];
        for (int i5 = 0; i5 < 361; i5++) {
            iArr[i5] = Color.HSVToColor(new float[]{i5, 1.0f, 1.0f});
        }
        this.S.setShader(new ComposeShader(new SweepGradient(this.c0, this.d0, iArr, (float[]) null), new RadialGradient(this.c0, this.d0, this.e0, -1, 16777215, Shader.TileMode.CLAMP), PorterDuff.Mode.SRC_OVER));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xv1.f(motionEvent, "event");
        int action = motionEvent.getAction();
        if (action != 0 && action != 1 && action != 2) {
            return super.onTouchEvent(motionEvent);
        }
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        float x = motionEvent.getX() - this.c0;
        float y = motionEvent.getY() - this.d0;
        this.b0 = q46.c(((float) Math.sqrt((y * y) + (x * x))) / this.e0, 0.0f, 1.0f);
        this.a0 = (float) ((Math.toDegrees(Math.atan2(y, x)) + 360.0d) % 360.0d);
        invalidate();
        df1 df1Var = this.g0;
        if (df1Var != null) {
            df1Var.invoke(Integer.valueOf(getColor()));
        }
        return true;
    }

    public final void setColorSilently(int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        this.a0 = fArr[0];
        this.b0 = fArr[1];
        this.f0 = q46.c(fArr[2], 0.0f, 1.0f);
        invalidate();
    }

    public final void setOnColorChanged(df1 df1Var) {
        this.g0 = df1Var;
    }

    public final void setValue(float f) {
        this.f0 = q46.c(f, 0.0f, 1.0f);
        invalidate();
        df1 df1Var = this.g0;
        if (df1Var != null) {
            df1Var.invoke(Integer.valueOf(getColor()));
        }
    }
}

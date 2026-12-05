package androidx.media3.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import defpackage.el0;
import defpackage.fl0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class CanvasSubtitleOutput extends View implements SubtitleView.Output {
    private float bottomPaddingFraction;
    private List<fl0> cues;
    private final List<SubtitlePainter> painters;
    private CaptionStyleCompat style;
    private float textSize;
    private int textSizeType;

    public CanvasSubtitleOutput(Context context) {
        this(context, null);
    }

    private static fl0 repositionVerticalCue(fl0 fl0Var) {
        el0 el0VarA = fl0Var.a();
        float f = fl0Var.e;
        el0VarA.h = -3.4028235E38f;
        el0VarA.i = Integer.MIN_VALUE;
        el0VarA.c = null;
        if (fl0Var.f == 0) {
            el0VarA.e = 1.0f - f;
            el0VarA.f = 0;
        } else {
            el0VarA.e = (-f) - 1.0f;
            el0VarA.f = 1;
        }
        int i = fl0Var.g;
        if (i == 0) {
            el0VarA.g = 2;
        } else if (i == 2) {
            el0VarA.g = 0;
        }
        return el0VarA.a();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<fl0> list = this.cues;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i = paddingBottom - paddingTop;
        float fResolveTextSize = SubtitleViewUtils.resolveTextSize(this.textSizeType, this.textSize, height, i);
        if (fResolveTextSize <= 0.0f) {
            return;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            fl0 fl0VarRepositionVerticalCue = list.get(i2);
            if (fl0VarRepositionVerticalCue.p != Integer.MIN_VALUE) {
                fl0VarRepositionVerticalCue = repositionVerticalCue(fl0VarRepositionVerticalCue);
            }
            this.painters.get(i2).draw(fl0VarRepositionVerticalCue, this.style, fResolveTextSize, SubtitleViewUtils.resolveTextSize(fl0VarRepositionVerticalCue.n, fl0VarRepositionVerticalCue.o, height, i), this.bottomPaddingFraction, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    @Override // androidx.media3.ui.SubtitleView.Output
    public void update(List<fl0> list, CaptionStyleCompat captionStyleCompat, float f, int i, float f2) {
        this.cues = list;
        this.style = captionStyleCompat;
        this.textSize = f;
        this.textSizeType = i;
        this.bottomPaddingFraction = f2;
        while (this.painters.size() < list.size()) {
            this.painters.add(new SubtitlePainter(getContext()));
        }
        invalidate();
    }

    public CanvasSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.painters = new ArrayList();
        this.cues = Collections.EMPTY_LIST;
        this.textSizeType = 0;
        this.textSize = 0.0533f;
        this.style = CaptionStyleCompat.DEFAULT;
        this.bottomPaddingFraction = 0.08f;
    }
}

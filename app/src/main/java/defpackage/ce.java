package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ce extends EditText implements tu2 {
    public final i8 R;
    public final ef S;
    public final h93 T;
    public final qa4 U;
    public final rt0 V;
    public be W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        zb4.a(context);
        ua4.a(getContext(), this);
        i8 i8Var = new i8(this);
        this.R = i8Var;
        i8Var.l(attributeSet, R.attr.editTextStyle);
        ef efVar = new ef(this);
        this.S = efVar;
        efVar.f(attributeSet, R.attr.editTextStyle);
        efVar.b();
        h93 h93Var = new h93(2);
        h93Var.S = this;
        this.T = h93Var;
        this.U = new qa4();
        rt0 rt0Var = new rt0(this);
        this.V = rt0Var;
        rt0Var.y(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerW = rt0Var.w(keyListener);
        if (keyListenerW == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerW);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    private be getSuperCaller() {
        if (this.W == null) {
            this.W = new be(this);
        }
        return this.W;
    }

    @Override // defpackage.tu2
    public final bj0 a(bj0 bj0Var) {
        return this.U.a(this, bj0Var);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.a();
        }
        ef efVar = this.S;
        if (efVar != null) {
            efVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return y86.f(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        i8 i8Var = this.R;
        if (i8Var != null) {
            return i8Var.h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        i8 i8Var = this.R;
        if (i8Var != null) {
            return i8Var.i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.S.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.S.e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        h93 h93Var;
        if (Build.VERSION.SDK_INT >= 28 || (h93Var = this.T) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) h93Var.T;
        return textClassifier == null ? ye.a((TextView) h93Var.S) : textClassifier;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[PHI: r1
  0x0058: PHI (r1v10 java.lang.String[]) = (r1v5 java.lang.String[]), (r1v11 java.lang.String[]) binds: [B:30:0x006b, B:22:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        String[] strArrG;
        String[] stringArray;
        InputConnection tu1Var;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.S.getClass();
        ef.h(editorInfo, inputConnectionOnCreateInputConnection, this);
        k26.l(editorInfo, inputConnectionOnCreateInputConnection, this);
        if (inputConnectionOnCreateInputConnection != null && (i = Build.VERSION.SDK_INT) <= 30 && (strArrG = zz4.g(this)) != null) {
            if (i >= 25) {
                editorInfo.contentMimeTypes = strArrG;
            } else {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArrG);
                editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArrG);
            }
            l7 l7Var = new l7(this, 25);
            if (i >= 25) {
                tu1Var = new su1(inputConnectionOnCreateInputConnection, l7Var);
            } else {
                String[] strArr = mh5.a;
                if (i >= 25) {
                    stringArray = editorInfo.contentMimeTypes;
                    if (stringArray != null) {
                        strArr = stringArray;
                    }
                } else {
                    Bundle bundle = editorInfo.extras;
                    if (bundle != null) {
                        stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        if (stringArray == null) {
                            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        }
                        if (stringArray != null) {
                            strArr = stringArray;
                        }
                    }
                }
                if (strArr.length != 0) {
                    tu1Var = new tu1(inputConnectionOnCreateInputConnection, l7Var);
                }
            }
            inputConnectionOnCreateInputConnection = tu1Var;
        }
        return this.V.z(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean zA = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && zz4.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                toString();
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                zA = ke.a(dragEvent, this, activity);
            }
        }
        if (zA) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        yi0 m35Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || zz4.g(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                m35Var = new m35(primaryClip, 1);
            } else {
                zi0 zi0Var = new zi0();
                zi0Var.S = primaryClip;
                zi0Var.T = 1;
                m35Var = zi0Var;
            }
            m35Var.v(i == 16908322 ? 0 : 1);
            zz4.i(this, m35Var.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.o(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ef efVar = this.S;
        if (efVar != null) {
            efVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ef efVar = this.S;
        if (efVar != null) {
            efVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(y86.g(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.V.F(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.V.w(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.u(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ef efVar = this.S;
        efVar.l(colorStateList);
        efVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ef efVar = this.S;
        efVar.m(mode);
        efVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ef efVar = this.S;
        if (efVar != null) {
            efVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        h93 h93Var;
        if (Build.VERSION.SDK_INT >= 28 || (h93Var = this.T) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            h93Var.T = textClassifier;
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}

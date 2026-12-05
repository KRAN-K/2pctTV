package defpackage;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r11 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile r11 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new wx3(cls, charSequence) : super.newEditable(charSequence);
    }
}

package defpackage;

import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x14 implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        z14 z14Var = (z14) obj;
        CharSequence charSequence = (CharSequence) obj2;
        qw4.h(z14Var.a);
        if (!z14Var.c) {
            z14Var.a.append(z14Var.b);
        }
        z14Var.a.append((Object) charSequence);
        z14Var.c = false;
    }
}

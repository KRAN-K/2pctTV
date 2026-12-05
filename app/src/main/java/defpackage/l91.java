package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final enum l91 extends s91 {
    public l91() {
        super("IDENTITY", 0);
    }

    @Override // defpackage.s91
    public final String b(Field field) {
        return field.getName();
    }
}

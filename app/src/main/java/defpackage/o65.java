package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class o65 {
    public final UUID a;
    public final q65 b;
    public final Set c;

    public o65(UUID uuid, q65 q65Var, Set set) {
        xv1.f(uuid, TranslateLanguage.INDONESIAN);
        xv1.f(q65Var, "workSpec");
        xv1.f(set, "tags");
        this.a = uuid;
        this.b = q65Var;
        this.c = set;
    }
}

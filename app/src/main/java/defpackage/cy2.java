package defpackage;

import android.app.Person;
import android.graphics.drawable.Icon;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class cy2 {
    public static dy2 a(Person person) {
        CharSequence name = person.getName();
        IconCompat iconCompatB = person.getIcon() != null ? IconCompat.b(person.getIcon()) : null;
        String uri = person.getUri();
        String key = person.getKey();
        boolean zIsBot = person.isBot();
        boolean zIsImportant = person.isImportant();
        dy2 dy2Var = new dy2();
        dy2Var.a = name;
        dy2Var.b = iconCompatB;
        dy2Var.c = uri;
        dy2Var.d = key;
        dy2Var.e = zIsBot;
        dy2Var.f = zIsImportant;
        return dy2Var;
    }

    public static Person b(dy2 dy2Var) {
        Person.Builder name = new Person.Builder().setName(dy2Var.a);
        IconCompat iconCompat = dy2Var.b;
        Icon iconF = null;
        if (iconCompat != null) {
            iconCompat.getClass();
            iconF = dr1.f(iconCompat, null);
        }
        return name.setIcon(iconF).setUri(dy2Var.c).setKey(dy2Var.d).setBot(dy2Var.e).setImportant(dy2Var.f).build();
    }
}

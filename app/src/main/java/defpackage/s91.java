package defpackage;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class s91 {
    public static final l91 R;
    public static final /* synthetic */ s91[] S;

    static {
        l91 l91Var = new l91();
        R = l91Var;
        S = new s91[]{l91Var, new s91() { // from class: m91
            @Override // defpackage.s91
            public final String b(Field field) {
                return s91.c(field.getName());
            }
        }, new s91() { // from class: n91
            @Override // defpackage.s91
            public final String b(Field field) {
                return s91.c(s91.a(field.getName(), ' '));
            }
        }, new s91() { // from class: o91
            @Override // defpackage.s91
            public final String b(Field field) {
                return s91.a(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        }, new s91() { // from class: p91
            @Override // defpackage.s91
            public final String b(Field field) {
                return s91.a(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        }, new s91() { // from class: q91
            @Override // defpackage.s91
            public final String b(Field field) {
                return s91.a(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        }, new s91() { // from class: r91
            @Override // defpackage.s91
            public final String b(Field field) {
                return s91.a(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        }};
    }

    public static String a(String str, char c) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static String c(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    break;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i) + upperCase + str.substring(i + 1);
            }
        }
        return str;
    }

    public static s91 valueOf(String str) {
        return (s91) Enum.valueOf(s91.class, str);
    }

    public static s91[] values() {
        return (s91[]) S.clone();
    }

    public abstract String b(Field field);
}

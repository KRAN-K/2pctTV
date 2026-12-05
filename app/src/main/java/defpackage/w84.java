package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w84 implements Cloneable {
    public static final HashMap b0 = new HashMap();
    public String R;
    public final String S;
    public String T;
    public boolean U = true;
    public boolean V = true;
    public boolean W = false;
    public boolean X = false;
    public boolean Y = false;
    public boolean Z = false;
    public boolean a0 = false;

    static {
        String[] strArr = {"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", TranslateLanguage.CROATIAN, "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", TranslateLanguage.TURKISH, TranslateLanguage.THAI, "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "svg", "math", "center", "template", "dir", "applet", "marquee", "listing"};
        String[] strArr2 = {"meta", "link", "base", "frame", "img", "br", "wbr", "embed", TranslateLanguage.CROATIAN, "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};
        String[] strArr3 = {"title", "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", TranslateLanguage.THAI, "td", "script", "style", "ins", "del", "s", "button"};
        HashMap map = new HashMap();
        map.put("http://www.w3.org/1998/Math/MathML", new String[]{"math", "mi", "mo", "msup", "mn", "mtext"});
        map.put("http://www.w3.org/2000/svg", new String[]{"svg", "text"});
        final int i = 0;
        a(strArr, new Consumer() { // from class: u84
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                w84 w84Var = (w84) obj;
                switch (i) {
                    case 0:
                        w84Var.U = true;
                        w84Var.V = true;
                        break;
                    case 1:
                        w84Var.U = false;
                        w84Var.V = false;
                        break;
                    case 2:
                        w84Var.W = true;
                        break;
                    case 3:
                        w84Var.V = false;
                        break;
                    case 4:
                        w84Var.Y = true;
                        break;
                    case 5:
                        w84Var.Z = true;
                        break;
                    default:
                        w84Var.a0 = true;
                        break;
                }
            }
        });
        final int i2 = 1;
        a(new String[]{"object", "base", "font", "tt", "i", "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "rtc", "a", "img", "br", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", "summary", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", "s", "strike", "nobr", "rb", "text", "mi", "mo", "msup", "mn", "mtext"}, new Consumer() { // from class: u84
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                w84 w84Var = (w84) obj;
                switch (i2) {
                    case 0:
                        w84Var.U = true;
                        w84Var.V = true;
                        break;
                    case 1:
                        w84Var.U = false;
                        w84Var.V = false;
                        break;
                    case 2:
                        w84Var.W = true;
                        break;
                    case 3:
                        w84Var.V = false;
                        break;
                    case 4:
                        w84Var.Y = true;
                        break;
                    case 5:
                        w84Var.Z = true;
                        break;
                    default:
                        w84Var.a0 = true;
                        break;
                }
            }
        });
        final int i3 = 2;
        a(strArr2, new Consumer() { // from class: u84
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                w84 w84Var = (w84) obj;
                switch (i3) {
                    case 0:
                        w84Var.U = true;
                        w84Var.V = true;
                        break;
                    case 1:
                        w84Var.U = false;
                        w84Var.V = false;
                        break;
                    case 2:
                        w84Var.W = true;
                        break;
                    case 3:
                        w84Var.V = false;
                        break;
                    case 4:
                        w84Var.Y = true;
                        break;
                    case 5:
                        w84Var.Z = true;
                        break;
                    default:
                        w84Var.a0 = true;
                        break;
                }
            }
        });
        final int i4 = 3;
        a(strArr3, new Consumer() { // from class: u84
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                w84 w84Var = (w84) obj;
                switch (i4) {
                    case 0:
                        w84Var.U = true;
                        w84Var.V = true;
                        break;
                    case 1:
                        w84Var.U = false;
                        w84Var.V = false;
                        break;
                    case 2:
                        w84Var.W = true;
                        break;
                    case 3:
                        w84Var.V = false;
                        break;
                    case 4:
                        w84Var.Y = true;
                        break;
                    case 5:
                        w84Var.Z = true;
                        break;
                    default:
                        w84Var.a0 = true;
                        break;
                }
            }
        });
        final int i5 = 4;
        a(new String[]{"pre", "plaintext", "title", "textarea"}, new Consumer() { // from class: u84
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                w84 w84Var = (w84) obj;
                switch (i5) {
                    case 0:
                        w84Var.U = true;
                        w84Var.V = true;
                        break;
                    case 1:
                        w84Var.U = false;
                        w84Var.V = false;
                        break;
                    case 2:
                        w84Var.W = true;
                        break;
                    case 3:
                        w84Var.V = false;
                        break;
                    case 4:
                        w84Var.Y = true;
                        break;
                    case 5:
                        w84Var.Z = true;
                        break;
                    default:
                        w84Var.a0 = true;
                        break;
                }
            }
        });
        final int i6 = 5;
        a(new String[]{"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"}, new Consumer() { // from class: u84
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                w84 w84Var = (w84) obj;
                switch (i6) {
                    case 0:
                        w84Var.U = true;
                        w84Var.V = true;
                        break;
                    case 1:
                        w84Var.U = false;
                        w84Var.V = false;
                        break;
                    case 2:
                        w84Var.W = true;
                        break;
                    case 3:
                        w84Var.V = false;
                        break;
                    case 4:
                        w84Var.Y = true;
                        break;
                    case 5:
                        w84Var.Z = true;
                        break;
                    default:
                        w84Var.a0 = true;
                        break;
                }
            }
        });
        final int i7 = 6;
        a(ak5.a, new Consumer() { // from class: u84
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                w84 w84Var = (w84) obj;
                switch (i7) {
                    case 0:
                        w84Var.U = true;
                        w84Var.V = true;
                        break;
                    case 1:
                        w84Var.U = false;
                        w84Var.V = false;
                        break;
                    case 2:
                        w84Var.W = true;
                        break;
                    case 3:
                        w84Var.V = false;
                        break;
                    case 4:
                        w84Var.Y = true;
                        break;
                    case 5:
                        w84Var.Z = true;
                        break;
                    default:
                        w84Var.a0 = true;
                        break;
                }
            }
        });
        for (Map.Entry entry : map.entrySet()) {
            a((String[]) entry.getValue(), new nr3(entry, 1));
        }
    }

    public w84(String str, String str2, String str3) {
        this.R = str;
        this.S = str2;
        this.T = str3;
    }

    public static void a(String[] strArr, Consumer consumer) {
        for (String str : strArr) {
            HashMap map = b0;
            w84 w84Var = (w84) map.get(str);
            if (w84Var == null) {
                w84Var = new w84(str, str, "http://www.w3.org/1999/xhtml");
                map.put(str, w84Var);
            }
            consumer.accept(w84Var);
        }
    }

    public static w84 b(String str, String str2, String str3, lx2 lx2Var) {
        qw4.h(str);
        String strTrim = str.trim();
        qw4.f(strTrim);
        qw4.h(str3);
        HashMap map = b0;
        w84 w84Var = (w84) map.get(strTrim);
        if (w84Var != null && w84Var.T.equals(str3)) {
            return w84Var;
        }
        if (!lx2Var.a) {
            strTrim = str2;
        }
        w84 w84Var2 = (w84) map.get(str2);
        if (w84Var2 == null || !w84Var2.T.equals(str3)) {
            w84 w84Var3 = new w84(strTrim, str2, str3);
            w84Var3.U = false;
            return w84Var3;
        }
        if (!lx2Var.a || strTrim.equals(str2)) {
            return w84Var2;
        }
        try {
            w84 w84Var4 = (w84) super.clone();
            w84Var4.R = strTrim;
            return w84Var4;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final Object clone() {
        try {
            return (w84) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w84)) {
            return false;
        }
        w84 w84Var = (w84) obj;
        return this.R.equals(w84Var.R) && this.W == w84Var.W && this.V == w84Var.V && this.U == w84Var.U && this.Y == w84Var.Y && this.X == w84Var.X && this.Z == w84Var.Z && this.a0 == w84Var.a0;
    }

    public final int hashCode() {
        return Objects.hash(this.R, Boolean.valueOf(this.U), Boolean.valueOf(this.V), Boolean.valueOf(this.W), Boolean.valueOf(this.X), Boolean.valueOf(this.Y), Boolean.valueOf(this.Z), Boolean.valueOf(this.a0));
    }

    public final String toString() {
        return this.R;
    }
}

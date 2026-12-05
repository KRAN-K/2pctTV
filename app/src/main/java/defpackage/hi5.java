package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class hi5 {
    public static final String[] a = {"base", "basefont", "bgsound", "command", "link"};
    public static final String[] b = {"noframes", "style"};
    public static final String[] c = {"body", "br", "html"};
    public static final String[] d = {"body", "br", "html"};
    public static final String[] e = {"body", "br", "head", "html"};
    public static final String[] f = {"basefont", "bgsound", "link", "meta", "noframes", "style"};
    public static final String[] g = {"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "template", "title"};
    public static final String[] h = {"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};
    public static final String[] i = {"h1", "h2", "h3", "h4", "h5", "h6"};
    public static final String[] j = {"address", "div", "p"};
    public static final String[] k = {"dd", "dt"};
    public static final String[] l = {"applet", "marquee", "object"};
    public static final String[] m = {"param", "source", "track"};
    public static final String[] n = {"caption", "col", "colgroup", "frame", "head", "tbody", "td", "tfoot", TranslateLanguage.THAI, "thead", TranslateLanguage.TURKISH};
    public static final String[] o = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};
    public static final String[] p = {"body", "dd", "dt", "html", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", TranslateLanguage.THAI, "thead", TranslateLanguage.TURKISH};
    public static final String[] q = {"a", "b", "big", "code", "em", "font", "i", "nobr", "s", "small", "strike", "strong", "tt", "u"};
    public static final String[] r = {"tbody", "tfoot", "thead"};
    public static final String[] s = {"td", TranslateLanguage.THAI, TranslateLanguage.TURKISH};
    public static final String[] t = {"script", "style", "template"};
    public static final String[] u = {"td", TranslateLanguage.THAI};
    public static final String[] v = {"body", "caption", "col", "colgroup", "html"};
    public static final String[] w = {"table", "tbody", "tfoot", "thead", TranslateLanguage.TURKISH};
    public static final String[] x = {"caption", "col", "colgroup", "tbody", "td", "tfoot", TranslateLanguage.THAI, "thead", TranslateLanguage.TURKISH};
    public static final String[] y = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", TranslateLanguage.THAI, "thead", TranslateLanguage.TURKISH};
    public static final String[] z = {"table", "tbody", "tfoot", "thead", TranslateLanguage.TURKISH};
    public static final String[] A = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
    public static final String[] B = {"body", "caption", "col", "colgroup", "html", "td", TranslateLanguage.THAI, TranslateLanguage.TURKISH};
    public static final String[] C = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", TranslateLanguage.TURKISH};
    public static final String[] D = {"body", "caption", "col", "colgroup", "html", "td", TranslateLanguage.THAI};
    public static final String[] E = {"input", "keygen", "textarea"};
    public static final String[] F = {"caption", "table", "tbody", "td", "tfoot", TranslateLanguage.THAI, "thead", TranslateLanguage.TURKISH};
    public static final String[] G = {"tbody", "tfoot", "thead"};
    public static final String[] H = {"head", "noscript"};
    public static final String[] I = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", TranslateLanguage.THAI, "thead", TranslateLanguage.TURKISH};
    public static final String[] J = {"base", "basefont", "bgsound", "link", "meta", "noframes", "script", "style", "template", "title"};
    public static final String[] K = {"caption", "colgroup", "tbody", "tfoot", "thead"};
    public static final String[] L = {"b", "big", "blockquote", "body", "br", "center", "code", "dd", "div", "dl", "dt", "em", "embed", "h1", "h2", "h3", "h4", "h5", "h6", "head", TranslateLanguage.CROATIAN, "i", "img", "li", "listing", "menu", "meta", "nobr", "ol", "p", "pre", "ruby", "s", "small", "span", "strike", "strong", "sub", "sup", "table", "tt", "u", "ul", "var"};

    public static final void a(j05 j05Var, t65 t65Var, f32 f32Var) {
        AutoCloseable autoCloseable;
        xv1.f(t65Var, "registry");
        xv1.f(f32Var, "lifecycle");
        k05 k05Var = j05Var.a;
        if (k05Var != null) {
            synchronized (k05Var.a) {
                autoCloseable = (AutoCloseable) k05Var.b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        po3 po3Var = (po3) autoCloseable;
        if (po3Var == null || po3Var.T) {
            return;
        }
        po3Var.a(t65Var, f32Var);
        r22 r22Var = f32Var.d;
        if (r22Var == r22.S || r22Var.compareTo(r22.U) >= 0) {
            t65Var.v();
        } else {
            f32Var.a(new ir0(f32Var, t65Var, 1));
        }
    }
}

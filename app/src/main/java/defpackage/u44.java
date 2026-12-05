package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u44 extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public u44(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        ColorStateList colorStateList;
        t44 t44Var = new t44(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i) {
                if (!z2) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lf3.p);
                        t44Var.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        t44Var.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        t44Var.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        t44Var.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        t44Var.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        t44Var.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        l65 l65VarD = l65.D(context, attributeSet, lf3.q);
                        TypedArray typedArray = (TypedArray) l65VarD.T;
                        t44Var.i = typedArray.getResourceId(2, 0);
                        t44Var.j = (typedArray.getInt(5, t44Var.c) & (-65536)) | (typedArray.getInt(6, t44Var.d) & 65535);
                        t44Var.k = typedArray.getText(7);
                        t44Var.l = typedArray.getText(8);
                        t44Var.m = typedArray.getResourceId(0, 0);
                        String string = typedArray.getString(9);
                        t44Var.n = string == null ? (char) 0 : string.charAt(0);
                        t44Var.o = typedArray.getInt(16, 4096);
                        String string2 = typedArray.getString(10);
                        t44Var.p = string2 == null ? (char) 0 : string2.charAt(0);
                        t44Var.q = typedArray.getInt(20, 4096);
                        if (typedArray.hasValue(11)) {
                            t44Var.r = typedArray.getBoolean(11, false) ? 1 : 0;
                        } else {
                            t44Var.r = t44Var.e;
                        }
                        t44Var.s = typedArray.getBoolean(3, false);
                        t44Var.t = typedArray.getBoolean(4, t44Var.f);
                        t44Var.u = typedArray.getBoolean(1, t44Var.g);
                        t44Var.v = typedArray.getInt(21, -1);
                        t44Var.y = typedArray.getString(12);
                        t44Var.w = typedArray.getResourceId(13, 0);
                        t44Var.x = typedArray.getString(15);
                        String string3 = typedArray.getString(14);
                        if (string3 != null && t44Var.w == 0 && t44Var.x == null) {
                            t44Var.z = (ek2) t44Var.a(string3, f, this.b);
                        } else {
                            t44Var.z = null;
                        }
                        t44Var.A = typedArray.getText(17);
                        t44Var.B = typedArray.getText(22);
                        if (typedArray.hasValue(19)) {
                            t44Var.D = vx0.c(typedArray.getInt(19, -1), t44Var.D);
                            colorStateList = null;
                        } else {
                            colorStateList = null;
                            t44Var.D = null;
                        }
                        if (typedArray.hasValue(18)) {
                            t44Var.C = l65VarD.l(18);
                        } else {
                            t44Var.C = colorStateList;
                        }
                        l65VarD.G();
                        t44Var.h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        t44Var.h = true;
                        SubMenu subMenuAddSubMenu = t44Var.a.addSubMenu(t44Var.b, t44Var.i, t44Var.j, t44Var.k);
                        t44Var.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z2 = true;
                    }
                }
                z = z;
            } else if (eventType != 3) {
                z = z;
            } else {
                String name3 = xmlPullParser.getName();
                if (z2 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z2 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        t44Var.b = 0;
                        t44Var.c = 0;
                        t44Var.d = 0;
                        t44Var.e = 0;
                        t44Var.f = true;
                        t44Var.g = true;
                    } else if (name3.equals("item")) {
                        if (!t44Var.h) {
                            ek2 ek2Var = t44Var.z;
                            if (ek2Var == null || !ek2Var.b.hasSubMenu()) {
                                t44Var.h = true;
                                t44Var.b(t44Var.a.add(t44Var.b, t44Var.i, t44Var.j, t44Var.k));
                            } else {
                                t44Var.h = true;
                                t44Var.b(t44Var.a.addSubMenu(t44Var.b, t44Var.i, t44Var.j, t44Var.k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z = true;
                    }
                    z = z;
                }
            }
            eventType = xmlPullParser.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof zj2)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof zj2) {
                    zj2 zj2Var = (zj2) menu;
                    if (!zj2Var.g0) {
                        zj2Var.w();
                        z = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((zj2) menu).v();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z) {
                ((zj2) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}

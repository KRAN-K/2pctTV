package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.widget.ImageView;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ne1 implements p61, eg1, bu {
    public static final y61 V = new y61(5);
    public final /* synthetic */ int R;
    public int S;
    public Object T;
    public Object U;

    public ne1(int i, byte b) {
        this.R = i;
        switch (i) {
            case 12:
                this.T = new Object();
                this.U = new tg();
                break;
            case 17:
                this.T = new Object[8];
                this.S = 0;
                break;
            case 18:
                this.T = new Object[8];
                this.S = 0;
                break;
        }
    }

    public static ne1 k(Resources resources, int i, Resources.Theme theme) {
        int next;
        float f;
        float f2;
        Shader.TileMode tileMode;
        Object radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        int i2 = 3;
        Object obj = null;
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = dd0.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new ne1(obj, colorStateListB, colorStateListB.getDefaultColor(), i2);
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayD = ya6.d(resources, theme, attributeSetAsAttributeSet, gf3.d);
        float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayD.getFloat(8, 0.0f) : 0.0f;
        float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayD.getFloat(9, 0.0f) : 0.0f;
        float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayD.getFloat(10, 0.0f) : 0.0f;
        float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayD.getFloat(11, 0.0f) : 0.0f;
        float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayD.getFloat(3, 0.0f) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayD.getFloat(4, 0.0f) : 0.0f;
        int i3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayD.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayD.getColor(0, 0) : 0;
        boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayD.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayD.getColor(1, 0) : 0;
        int i4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayD.getInt(6, 0) : 0;
        float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayD.getFloat(5, 0.0f) : 0.0f;
        typedArrayD.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f10 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f4;
            if (next2 == 1) {
                f2 = f5;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f5;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayD2 = ya6.d(resources, theme, attributeSetAsAttributeSet, gf3.e);
                boolean zHasValue = typedArrayD2.hasValue(0);
                boolean zHasValue2 = typedArrayD2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayD2.getColor(0, 0);
                float f11 = typedArrayD2.getFloat(1, 0.0f);
                typedArrayD2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f11));
            }
            f4 = f;
            f5 = f2;
        }
        sp5 sp5Var = arrayList2.size() > 0 ? new sp5(arrayList2, arrayList) : null;
        if (sp5Var == null) {
            sp5Var = z ? new sp5(color, color2, color3) : new sp5(color, color3);
        }
        if (i3 != 1) {
            if (i3 != 2) {
                int[] iArr = (int[]) sp5Var.R;
                float[] fArr = (float[]) sp5Var.S;
                if (i4 != 1) {
                    tileMode2 = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f3, f, f2, f6, iArr, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(f7, f8, (int[]) sp5Var.R, (float[]) sp5Var.S);
            }
        } else {
            if (f10 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr2 = (int[]) sp5Var.R;
            float[] fArr2 = (float[]) sp5Var.S;
            if (i4 != 1) {
                tileMode = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f7, f8, f10, iArr2, fArr2, tileMode);
        }
        return new ne1(radialGradient, (Object) null, 0, 3);
    }

    public static void m(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = xv1.g(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception unused) {
        }
    }

    public void A(qe1 qe1Var) throws IOException {
        f34 f34Var = (f34) this.U;
        Cursor cursorE = qe1Var.E("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = cursorE.moveToFirst() && cursorE.getInt(0) == 0;
            cursorE.close();
            f34.e(qe1Var);
            if (!z) {
                ka kaVarF = f34.f(qe1Var);
                if (!kaVarF.R) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + ((String) kaVarF.S));
                }
            }
            qe1Var.n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            qe1Var.n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) f34Var.S;
            List list = workDatabase_Impl.f;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((cb0) workDatabase_Impl.f.get(i)).getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(cursorE, th);
                throw th2;
            }
        }
    }

    public void B(qe1 qe1Var) throws IOException {
        Cursor cursorE = qe1Var.E("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = cursorE.moveToFirst() && cursorE.getInt(0) != 0;
            cursorE.close();
            if (z) {
                Cursor cursorZ = qe1Var.z(new ka6("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                try {
                    String string = cursorZ.moveToFirst() ? cursorZ.getString(0) : null;
                    cursorZ.close();
                    if (!"7d73d21f1bd82c9e5268b6dcf9fde2cb".equals(string) && !"3071c8717539de5d5353f4c8cd59a032".equals(string)) {
                        throw new IllegalStateException(t00.z("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 7d73d21f1bd82c9e5268b6dcf9fde2cb, found: ", string));
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        s66.a(cursorZ, th);
                        throw th2;
                    }
                }
            } else {
                ka kaVarF = f34.f(qe1Var);
                if (!kaVarF.R) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + ((String) kaVarF.S));
                }
                qe1Var.n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                qe1Var.n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
            }
            f34 f34Var = (f34) this.U;
            ((WorkDatabase_Impl) f34Var.S).a = qe1Var;
            qe1Var.n("PRAGMA foreign_keys = ON");
            fw1 fw1Var = ((WorkDatabase_Impl) f34Var.S).d;
            fw1Var.getClass();
            synchronized (fw1Var.k) {
                if (fw1Var.f) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                } else {
                    qe1Var.n("PRAGMA temp_store = MEMORY;");
                    qe1Var.n("PRAGMA recursive_triggers='ON';");
                    qe1Var.n("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                    fw1Var.c(qe1Var);
                    fw1Var.g = qe1Var.f("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
                    fw1Var.f = true;
                }
            }
            List list = ((WorkDatabase_Impl) f34Var.S).f;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    cb0 cb0Var = (cb0) ((WorkDatabase_Impl) f34Var.S).f.get(i);
                    cb0Var.getClass();
                    qe1Var.a();
                    try {
                        StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                        cb0Var.a.getClass();
                        sb.append(System.currentTimeMillis() - y55.a);
                        sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                        qe1Var.n(sb.toString());
                        qe1Var.G();
                        qe1Var.k();
                    } catch (Throwable th3) {
                        qe1Var.k();
                        throw th3;
                    }
                }
            }
            this.T = null;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                s66.a(cursorE, th4);
                throw th5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:? A[LOOP:3: B:12:0x0022->B:109:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    public void C(qe1 qe1Var, int i, int i2) throws IOException {
        Set set;
        Iterable iterable;
        TreeMap treeMap;
        Set setKeySet;
        Iterator it;
        boolean z;
        Integer num;
        int i3;
        int iIntValue;
        int iIntValue2;
        f34 f34Var = (f34) this.U;
        ln0 ln0Var = (ln0) this.T;
        if (ln0Var != null) {
            ze1 ze1Var = ln0Var.d;
            ze1Var.getClass();
            if (i == i2) {
                iterable = j21.R;
            } else {
                boolean z2 = i2 > i;
                ArrayList arrayList = new ArrayList();
                int iIntValue3 = i;
                while (true) {
                    if (z2) {
                        if (iIntValue3 < i2) {
                            treeMap = (TreeMap) ((LinkedHashMap) ze1Var.S).get(Integer.valueOf(iIntValue3));
                            if (treeMap != null) {
                                if (z2) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    num = (Integer) it.next();
                                    if (z2) {
                                        i3 = iIntValue3 + 1;
                                        xv1.e(num, "targetVersion");
                                        iIntValue = num.intValue();
                                        if (i3 <= iIntValue && iIntValue <= i2) {
                                            Object obj = treeMap.get(num);
                                            xv1.c(obj);
                                            arrayList.add(obj);
                                            iIntValue3 = num.intValue();
                                            z = true;
                                            break;
                                        }
                                    } else {
                                        xv1.e(num, "targetVersion");
                                        iIntValue2 = num.intValue();
                                        if (i2 <= iIntValue2 && iIntValue2 < iIntValue3) {
                                            Object obj2 = treeMap.get(num);
                                            xv1.c(obj2);
                                            arrayList.add(obj2);
                                            iIntValue3 = num.intValue();
                                            z = true;
                                            break;
                                            break;
                                        }
                                    }
                                }
                                if (!z) {
                                }
                            }
                            iterable = null;
                        } else {
                            iterable = arrayList;
                        }
                    } else if (iIntValue3 > i2) {
                        treeMap = (TreeMap) ((LinkedHashMap) ze1Var.S).get(Integer.valueOf(iIntValue3));
                        if (treeMap != null) {
                            if (z2) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z = false;
                                    break;
                                    break;
                                }
                                num = (Integer) it.next();
                                if (z2) {
                                    i3 = iIntValue3 + 1;
                                    xv1.e(num, "targetVersion");
                                    iIntValue = num.intValue();
                                    if (i3 <= iIntValue) {
                                        continue;
                                    }
                                } else {
                                    xv1.e(num, "targetVersion");
                                    iIntValue2 = num.intValue();
                                    if (i2 <= iIntValue2) {
                                        continue;
                                    }
                                }
                            }
                            if (!z) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                }
            }
            if (iterable != null) {
                a42 a42VarD = v66.d();
                Cursor cursorE = qe1Var.E("SELECT name FROM sqlite_master WHERE type = 'trigger'");
                while (cursorE.moveToNext()) {
                    try {
                        a42VarD.add(cursorE.getString(0));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(cursorE, th);
                            throw th2;
                        }
                    }
                }
                cursorE.close();
                ListIterator listIterator = v66.a(a42VarD).listIterator(0);
                while (true) {
                    y32 y32Var = (y32) listIterator;
                    if (!y32Var.hasNext()) {
                        break;
                    }
                    String str = (String) y32Var.next();
                    xv1.e(str, "triggerName");
                    if (k24.u(str, "room_fts_content_sync_", false)) {
                        qe1Var.n("DROP TRIGGER IF EXISTS ".concat(str));
                    }
                }
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((ll2) it2.next()).a(qe1Var);
                }
                ka kaVarF = f34.f(qe1Var);
                if (!kaVarF.R) {
                    throw new IllegalStateException("Migration didn't properly handle: " + ((String) kaVarF.S));
                }
                qe1Var.n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                qe1Var.n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
                return;
            }
        }
        ln0 ln0Var2 = (ln0) this.T;
        if (ln0Var2 != null) {
            if (!((i <= i2 || !ln0Var2.k) && ln0Var2.j && ((set = ln0Var2.l) == null || !set.contains(Integer.valueOf(i))))) {
                qe1Var.n("DROP TABLE IF EXISTS `Dependency`");
                qe1Var.n("DROP TABLE IF EXISTS `WorkSpec`");
                qe1Var.n("DROP TABLE IF EXISTS `WorkTag`");
                qe1Var.n("DROP TABLE IF EXISTS `SystemIdInfo`");
                qe1Var.n("DROP TABLE IF EXISTS `WorkName`");
                qe1Var.n("DROP TABLE IF EXISTS `WorkProgress`");
                qe1Var.n("DROP TABLE IF EXISTS `Preference`");
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) f34Var.S;
                List list = workDatabase_Impl.f;
                if (list != null) {
                    int size = list.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        ((cb0) workDatabase_Impl.f.get(i4)).getClass();
                    }
                }
                f34.e(qe1Var);
                return;
            }
        }
        throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    public ne1 D(Object obj, Object obj2) {
        int i = (this.S + 1) * 2;
        Object[] objArr = (Object[]) this.T;
        if (i > objArr.length) {
            this.T = Arrays.copyOf(objArr, lt1.d(objArr.length, i));
        }
        cu3.b(obj, obj2);
        Object[] objArr2 = (Object[]) this.T;
        int i2 = this.S;
        int i3 = i2 * 2;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.S = i2 + 1;
        return this;
    }

    public boolean E() {
        return lw4.a < 21 && wy.d.equals((UUID) this.T) && "L3".equals(((MediaDrm) this.U).getPropertyString("securityLevel"));
    }

    public List F(CharSequence charSequence) {
        charSequence.getClass();
        qd1 qd1Var = (qd1) this.U;
        qd1Var.getClass();
        xy3 xy3Var = new xy3(qd1Var, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (xy3Var.hasNext()) {
            arrayList.add((String) xy3Var.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void G(Object obj, Object obj2) {
        J(this.S + 1);
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(cd2.p("null value in entry: ", obj.toString(), "=null"));
        }
        Object[] objArr = (Object[]) this.T;
        int i = this.S;
        int i2 = i + i;
        objArr[i2] = obj;
        objArr[i2 + 1] = obj2;
        this.S = i + 1;
    }

    public void H(String str, g91 g91Var) {
        int i = this.S + 1;
        Object[] objArr = (Object[]) this.T;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.T = Arrays.copyOf(objArr, bv2.f(length, i2));
        }
        Object[] objArr2 = (Object[]) this.T;
        int i3 = this.S;
        int i4 = i3 + i3;
        objArr2[i4] = str;
        objArr2[i4 + 1] = g91Var;
        this.S = i3 + 1;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01a8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    public ci5 I() {
        boolean z;
        int i;
        char c;
        ?? r3;
        char c2;
        short[] sArr;
        boolean z2;
        int i2;
        ?? r16;
        boolean z3;
        ?? r4;
        ci5 ci5Var;
        boolean z4;
        yg5 yg5Var = (yg5) this.U;
        if (yg5Var != null) {
            throw yg5Var.a();
        }
        int i3 = this.S;
        Object[] objArrCopyOf = (Object[]) this.T;
        if (i3 == 0) {
            ci5Var = ci5.Y;
        } else {
            yg5 yg5Var2 = null;
            ?? r5 = 0;
            yg5 yg5Var3 = null;
            yg5 yg5Var4 = null;
            boolean z5 = false;
            int i4 = 1;
            if (i3 == 1) {
                objArrCopyOf[0].getClass();
                objArrCopyOf[1].getClass();
                ci5Var = new ci5(i4, 0, yg5Var2, objArrCopyOf);
            } else {
                rh5.d(i3, objArrCopyOf.length >> 1);
                int iK = fh5.k(i3);
                char c3 = 2;
                if (i3 == 1) {
                    objArrCopyOf[0].getClass();
                    objArrCopyOf[1].getClass();
                    z4 = false;
                    i = 1;
                } else {
                    int i5 = iK - 1;
                    if (iK <= 128) {
                        byte[] bArr = new byte[iK];
                        Arrays.fill(bArr, (byte) -1);
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < i3) {
                            int i8 = i7 + i7;
                            int i9 = i6 + i6;
                            Object obj = objArrCopyOf[i9];
                            obj.getClass();
                            Object obj2 = objArrCopyOf[i9 ^ i4];
                            obj2.getClass();
                            int iB = bi5.b(obj.hashCode());
                            while (true) {
                                int i10 = iB & i5;
                                z2 = z5;
                                i2 = i4;
                                int i11 = bArr[i10] & 255;
                                if (i11 == 255) {
                                    bArr[i10] = (byte) i8;
                                    if (i7 < i6) {
                                        objArrCopyOf[i8] = obj;
                                        objArrCopyOf[i8 ^ 1] = obj2;
                                    }
                                    i7++;
                                    break;
                                }
                                if (obj.equals(objArrCopyOf[i11 == true ? 1 : 0])) {
                                    int i12 = ~i11;
                                    Object obj3 = objArrCopyOf[i12 == true ? 1 : 0];
                                    obj3.getClass();
                                    yg5 yg5Var5 = new yg5(obj, obj2, obj3);
                                    objArrCopyOf[i12 == true ? 1 : 0] = obj2;
                                    yg5Var3 = yg5Var5;
                                    break;
                                }
                                iB = i10 + 1;
                                z5 = z2;
                                i4 = i2;
                            }
                            i6++;
                            z5 = z2;
                            i4 = i2;
                        }
                        z = z5;
                        i = i4;
                        if (i7 == i3) {
                            r5 = bArr;
                            z4 = z;
                        } else {
                            sArr = new Object[3];
                            sArr[z ? 1 : 0] = bArr;
                            sArr[i] = Integer.valueOf(i7);
                            sArr[2] = yg5Var3;
                            r5 = sArr;
                            z4 = z;
                        }
                    } else {
                        z = false;
                        i = 1;
                        if (iK <= 32768) {
                            sArr = new short[iK];
                            Arrays.fill(sArr, (short) -1);
                            int i13 = 0;
                            for (int i14 = 0; i14 < i3; i14++) {
                                int i15 = i13 + i13;
                                int i16 = i14 + i14;
                                Object obj4 = objArrCopyOf[i16];
                                obj4.getClass();
                                Object obj5 = objArrCopyOf[i16 ^ 1];
                                obj5.getClass();
                                int iB2 = bi5.b(obj4.hashCode());
                                while (true) {
                                    int i17 = iB2 & i5;
                                    char c4 = (char) sArr[i17];
                                    if (c4 == 65535) {
                                        sArr[i17] = (short) i15;
                                        if (i13 < i14) {
                                            objArrCopyOf[i15] = obj4;
                                            objArrCopyOf[i15 ^ 1] = obj5;
                                        }
                                        i13++;
                                        break;
                                    }
                                    if (obj4.equals(objArrCopyOf[c4])) {
                                        int i18 = c4 ^ 1;
                                        Object obj6 = objArrCopyOf[i18 == true ? 1 : 0];
                                        obj6.getClass();
                                        yg5 yg5Var6 = new yg5(obj4, obj5, obj6);
                                        objArrCopyOf[i18 == true ? 1 : 0] = obj5;
                                        yg5Var4 = yg5Var6;
                                        break;
                                    }
                                    iB2 = i17 + 1;
                                }
                            }
                            if (i13 == i3) {
                                r5 = sArr;
                                z4 = z;
                            } else {
                                r5 = new Object[]{sArr, Integer.valueOf(i13), yg5Var4};
                                z4 = z;
                            }
                        } else {
                            int[] iArr = new int[iK];
                            Arrays.fill(iArr, -1);
                            int i19 = 0;
                            int i20 = 0;
                            while (i19 < i3) {
                                int i21 = i20 + i20;
                                int i22 = i19 + i19;
                                Object obj7 = objArrCopyOf[i22];
                                obj7.getClass();
                                Object obj8 = objArrCopyOf[i22 ^ 1];
                                obj8.getClass();
                                int iB3 = bi5.b(obj7.hashCode());
                                while (true) {
                                    int i23 = iB3 & i5;
                                    int i24 = iArr[i23];
                                    if (i24 == -1) {
                                        iArr[i23] = i21;
                                        if (i20 < i19) {
                                            objArrCopyOf[i21] = obj7;
                                            objArrCopyOf[i21 ^ 1] = obj8;
                                        }
                                        i20++;
                                        c2 = c3;
                                        break;
                                    }
                                    c2 = c3;
                                    if (obj7.equals(objArrCopyOf[i24])) {
                                        int i25 = i24 ^ 1;
                                        Object obj9 = objArrCopyOf[i25];
                                        obj9.getClass();
                                        yg5 yg5Var7 = new yg5(obj7, obj8, obj9);
                                        objArrCopyOf[i25] = obj8;
                                        yg5Var2 = yg5Var7;
                                        break;
                                    }
                                    iB3 = i23 + 1;
                                    c3 = c2;
                                }
                                i19++;
                                c3 = c2;
                            }
                            c = c3;
                            if (i20 == i3) {
                                r3 = iArr;
                                r16 = z;
                            } else {
                                Object[] objArr = new Object[3];
                                objArr[0] = iArr;
                                objArr[1] = Integer.valueOf(i20);
                                objArr[c] = yg5Var2;
                                r3 = objArr;
                                r16 = z;
                            }
                        }
                    }
                    z3 = r3 instanceof Object[];
                    r4 = r3;
                    if (z3) {
                        Object[] objArr2 = (Object[]) r3;
                        this.U = (yg5) objArr2[c];
                        Object obj10 = objArr2[r16];
                        int iIntValue = ((Integer) objArr2[i]).intValue();
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                        r4 = obj10;
                        i3 = iIntValue;
                    }
                    ci5Var = new ci5(i3, 0, r4, objArrCopyOf);
                }
                c = 2;
                r3 = r5;
                r16 = z4;
                z3 = r3 instanceof Object[];
                r4 = r3;
                if (z3) {
                    Object[] objArr3 = (Object[]) r3;
                    this.U = (yg5) objArr3[c];
                    Object obj11 = objArr3[r16];
                    int iIntValue2 = ((Integer) objArr3[i]).intValue();
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 + iIntValue2);
                    r4 = obj11;
                    i3 = iIntValue2;
                }
                ci5Var = new ci5(i3, 0, r4, objArrCopyOf);
            }
        }
        yg5 yg5Var8 = (yg5) this.U;
        if (yg5Var8 == null) {
            return ci5Var;
        }
        throw yg5Var8.a();
    }

    public void J(int i) {
        Object[] objArr = (Object[]) this.T;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                int iHighestOneBit = Integer.highestOneBit(i2 - 1);
                i3 = iHighestOneBit + iHighestOneBit;
            }
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            this.T = Arrays.copyOf(objArr, i3);
        }
    }

    @Override // defpackage.bu
    public au a(v71 v71Var, long j) {
        long j2;
        long position = v71Var.getPosition();
        int iMin = (int) Math.min(112800, v71Var.getLength() - position);
        jx2 jx2Var = (jx2) this.U;
        jx2Var.D(iMin);
        v71Var.d(0, jx2Var.a, iMin);
        int i = jx2Var.c;
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (true) {
            if (jx2Var.a() < 188) {
                j2 = -9223372036854775807L;
                break;
            }
            byte[] bArr = jx2Var.a;
            int i2 = jx2Var.b;
            while (true) {
                if (i2 >= i) {
                    j2 = -9223372036854775807L;
                    break;
                }
                j2 = -9223372036854775807L;
                if (bArr[i2] == 71) {
                    break;
                }
                i2++;
            }
            int i3 = i2 + 188;
            if (i3 > i) {
                break;
            }
            long jC = v96.c(jx2Var, i2, this.S);
            if (jC != j2) {
                long jB = ((xb4) this.T).b(jC);
                if (jB > j) {
                    return j5 == j2 ? new au(-1, jB, position) : new au(0, -9223372036854775807L, position + j4);
                }
                if (100000 + jB > j) {
                    return new au(0, -9223372036854775807L, position + ((long) i2));
                }
                j5 = jB;
                j4 = i2;
            }
            jx2Var.G(i3);
            j3 = i3;
        }
        return j5 != j2 ? new au(-2, j5, position + j3) : au.d;
    }

    @Override // defpackage.p61
    public Map c(byte[] bArr) {
        return ((MediaDrm) this.U).queryKeyStatus(bArr);
    }

    @Override // defpackage.p61
    public o61 d() {
        MediaDrm.ProvisionRequest provisionRequest = ((MediaDrm) this.U).getProvisionRequest();
        return new o61(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // defpackage.bu
    public void e() {
        jx2 jx2Var = (jx2) this.U;
        byte[] bArr = lw4.f;
        jx2Var.getClass();
        jx2Var.E(bArr.length, bArr);
    }

    @Override // defpackage.p61
    public dl0 f(byte[] bArr) {
        E();
        UUID uuid = (UUID) this.T;
        if (lw4.a < 27 && wy.c.equals(uuid)) {
            uuid = wy.b;
        }
        return new ke1(uuid, bArr);
    }

    public void g() {
        ah0 ah0Var;
        ImageView imageView = (ImageView) this.T;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            vx0.a(drawable);
        }
        if (drawable == null || (ah0Var = (ah0) this.U) == null) {
            return;
        }
        ae.e(drawable, ah0Var, imageView.getDrawableState());
    }

    public ut1 h() {
        tt1 tt1Var = (tt1) this.U;
        if (tt1Var != null) {
            throw tt1Var.a();
        }
        ij3 ij3VarI = ij3.i(this.S, (Object[]) this.T, this);
        tt1 tt1Var2 = (tt1) this.U;
        if (tt1Var2 == null) {
            return ij3VarI;
        }
        throw tt1Var2.a();
    }

    @Override // defpackage.p61
    public byte[] i() {
        return ((MediaDrm) this.U).openSession();
    }

    @Override // defpackage.p61
    public void j(byte[] bArr, byte[] bArr2) {
        ((MediaDrm) this.U).restoreKeys(bArr, bArr2);
    }

    @Override // defpackage.p61
    public void l(byte[] bArr) {
        ((MediaDrm) this.U).closeSession(bArr);
    }

    @Override // defpackage.p61
    public byte[] n(byte[] bArr, byte[] bArr2) {
        if (wy.c.equals((UUID) this.T) && lw4.a < 27) {
            try {
                tw1 tw1Var = new tw1(lw4.m(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                rw1 rw1VarH = tw1Var.h("keys");
                for (int i = 0; i < rw1VarH.R.size(); i++) {
                    if (i != 0) {
                        sb.append(",");
                    }
                    tw1 tw1VarF = rw1VarH.f(i);
                    sb.append("{\"k\":\"");
                    sb.append(tw1VarF.k("k").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kid\":\"");
                    sb.append(tw1VarF.k("kid").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kty\":\"");
                    sb.append(tw1VarF.k("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = sb.toString().getBytes(v80.c);
            } catch (sw1 e) {
                qi5.e("ClearKeyUtil", "Failed to adjust response data: ".concat(lw4.m(bArr2)), e);
            }
        }
        return ((MediaDrm) this.U).provideKeyResponse(bArr, bArr2);
    }

    @Override // defpackage.p61
    public void o(final qk5 qk5Var) {
        ((MediaDrm) this.U).setOnEventListener(new MediaDrm.OnEventListener() { // from class: le1
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                ne1 ne1Var = this.a;
                qk5 qk5Var2 = qk5Var;
                ne1Var.getClass();
                sh shVar = ((fq0) qk5Var2.S).x;
                shVar.getClass();
                shVar.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    @Override // defpackage.eg1
    public void onSuccess(Object obj) {
        ih2 ih2Var = ((uh2) this.U).h;
        Handler handler = ih2Var.l;
        gg2 gg2Var = (gg2) this.T;
        lw4.U(handler, new mz0(ih2Var, gg2Var, new qh2(this, this.S, (List) obj, gg2Var)));
    }

    @Override // defpackage.p61
    public void p(byte[] bArr) throws DeniedByServerException {
        ((MediaDrm) this.U).provideProvisionResponse(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0210  */
    /* JADX WARN: Code duplicated, block: B:128:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:77:0x0199  */
    /* JADX WARN: Code duplicated, block: B:79:0x019f  */
    @Override // defpackage.p61
    public n61 q(byte[] bArr, List list, int i, HashMap map) throws NotProvisionedException {
        byte[] bArr2;
        String str;
        int i2;
        ky0 ky0Var;
        ne1 ne1VarE;
        int i3;
        int i4;
        byte[] bArrF;
        UUID uuid = (UUID) this.T;
        ky0 ky0Var2 = null;
        if (list != null) {
            if (!wy.d.equals(uuid)) {
                ky0Var = (ky0) list.get(0);
            } else if (lw4.a < 28 || list.size() <= 1) {
                i2 = 0;
                while (true) {
                    if (i2 < list.size()) {
                        ky0Var = (ky0) list.get(0);
                        break;
                    }
                    ky0 ky0Var3 = (ky0) list.get(i2);
                    byte[] bArr3 = ky0Var3.V;
                    bArr3.getClass();
                    ne1VarE = f46.e(bArr3);
                    if (ne1VarE == null) {
                        i3 = -1;
                    } else {
                        i3 = ne1VarE.S;
                    }
                    i4 = lw4.a;
                    if ((i4 >= 23 && i3 == 0) || (i4 >= 23 && i3 == 1)) {
                        ky0Var = ky0Var3;
                        break;
                    }
                }
            } else {
                ky0 ky0Var4 = (ky0) list.get(0);
                int i5 = 0;
                int length = 0;
                while (true) {
                    if (i5 < list.size()) {
                        ky0 ky0Var5 = (ky0) list.get(i5);
                        byte[] bArr4 = ky0Var5.V;
                        bArr4.getClass();
                        if (!lw4.a(ky0Var5.U, ky0Var4.U) || !lw4.a(ky0Var5.T, ky0Var4.T) || f46.e(bArr4) == null) {
                            i2 = 0;
                            while (true) {
                                if (i2 < list.size()) {
                                    ky0Var = (ky0) list.get(0);
                                    break;
                                }
                                ky0 ky0Var6 = (ky0) list.get(i2);
                                byte[] bArr5 = ky0Var6.V;
                                bArr5.getClass();
                                ne1VarE = f46.e(bArr5);
                                if (ne1VarE == null) {
                                    i3 = -1;
                                } else {
                                    i3 = ne1VarE.S;
                                }
                                i4 = lw4.a;
                                i2 = i4 >= 23 ? i2 + 1 : i2 + 1;
                                ky0Var = ky0Var6;
                                break;
                            }
                        }
                        length += bArr4.length;
                        i5++;
                    } else {
                        byte[] bArr6 = new byte[length];
                        int i6 = 0;
                        for (int i7 = 0; i7 < list.size(); i7++) {
                            byte[] bArr7 = ((ky0) list.get(i7)).V;
                            bArr7.getClass();
                            int length2 = bArr7.length;
                            System.arraycopy(bArr7, 0, bArr6, i6, length2);
                            i6 += length2;
                        }
                        ky0Var = new ky0(ky0Var4.S, ky0Var4.T, ky0Var4.U, bArr6);
                    }
                }
            }
            byte[] bArrD = ky0Var.V;
            bArrD.getClass();
            UUID uuid2 = wy.e;
            if (uuid2.equals(uuid)) {
                byte[] bArrF2 = f46.f(uuid, bArrD);
                if (bArrF2 != null) {
                    bArrD = bArrF2;
                }
                jx2 jx2Var = new jx2(bArrD);
                int i8 = jx2Var.i();
                short sK = jx2Var.k();
                short sK2 = jx2Var.k();
                if (sK == 1 && sK2 == 1) {
                    short sK3 = jx2Var.k();
                    Charset charset = v80.e;
                    String strS = jx2Var.s(sK3, charset);
                    if (!strS.contains("<LA_URL>")) {
                        int iIndexOf = strS.indexOf("</DATA>");
                        if (iIndexOf == -1) {
                            qi5.g("Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String str2 = strS.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strS.substring(iIndexOf);
                        int i9 = i8 + 52;
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i9);
                        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferAllocate.putInt(i9);
                        byteBufferAllocate.putShort(sK);
                        byteBufferAllocate.putShort(sK2);
                        byteBufferAllocate.putShort((short) (str2.length() * 2));
                        byteBufferAllocate.put(str2.getBytes(charset));
                        bArrD = byteBufferAllocate.array();
                    }
                } else {
                    qi5.f("Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArrD = f46.d(uuid2, null, bArrD);
            }
            int i10 = lw4.a;
            if (i10 < 23 && wy.d.equals(uuid)) {
                bArrF = f46.f(uuid, bArrD);
                if (bArrF != null) {
                    bArrD = bArrF;
                }
            } else if (uuid2.equals(uuid) && "Amazon".equals(lw4.c)) {
                String str3 = lw4.d;
                if ("AFTB".equals(str3) || "AFTS".equals(str3) || "AFTM".equals(str3) || "AFTT".equals(str3)) {
                    bArrF = f46.f(uuid, bArrD);
                    if (bArrF != null) {
                        bArrD = bArrF;
                    }
                }
            }
            String str4 = ky0Var.U;
            str = (i10 < 26 && wy.c.equals(uuid) && ("video/mp4".equals(str4) || "audio/mp4".equals(str4))) ? "cenc" : str4;
            bArr2 = bArrD;
            ky0Var2 = ky0Var;
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = ((MediaDrm) this.U).getKeyRequest(bArr, bArr2, str, i, map);
        byte[] data = keyRequest.getData();
        if (wy.c.equals(uuid) && lw4.a < 27) {
            data = lw4.m(data).replace('+', '-').replace('/', '_').getBytes(v80.c);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            defaultUrl = "";
        } else if (lw4.a >= 33 && "https://default.url".equals(defaultUrl)) {
            String propertyString = ((MediaDrm) this.U).getPropertyString("version");
            if (Objects.equals(propertyString, "1.2") || Objects.equals(propertyString, "aidl-1")) {
                defaultUrl = "";
            }
        }
        if (TextUtils.isEmpty(defaultUrl) && ky0Var2 != null) {
            String str5 = ky0Var2.T;
            if (!TextUtils.isEmpty(str5)) {
                defaultUrl = str5;
            }
        }
        if (lw4.a >= 23) {
            keyRequest.getRequestType();
        }
        return new n61(defaultUrl, data);
    }

    @Override // defpackage.p61
    public int r() {
        return 2;
    }

    @Override // defpackage.p61
    public synchronized void release() {
        int i = this.S - 1;
        this.S = i;
        if (i == 0) {
            ((MediaDrm) this.U).release();
        }
    }

    @Override // defpackage.p61
    public void s(byte[] bArr, c73 c73Var) {
        if (lw4.a >= 31) {
            try {
                me1.b((MediaDrm) this.U, bArr, c73Var);
            } catch (UnsupportedOperationException unused) {
                qi5.g("setLogSessionId failed.");
            }
        }
    }

    public Object t(int i) {
        SparseArray sparseArray = (SparseArray) this.T;
        if (this.S == -1) {
            this.S = 0;
        }
        while (true) {
            int i2 = this.S;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.S--;
        }
        while (this.S < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.S + 1)) {
            this.S++;
        }
        return sparseArray.valueAt(this.S);
    }

    public String toString() {
        switch (this.R) {
            case 7:
                return u();
            case 15:
                StringBuilder sb = new StringBuilder();
                if (((ed3) this.T) == ed3.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.S);
                sb.append(' ');
                sb.append((String) this.U);
                String string = sb.toString();
                xv1.e(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public String u() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.S + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.T)[i2];
            if (obj instanceof es3) {
                es3 es3Var = (es3) obj;
                if (!xv1.a(es3Var.getKind(), r24.c)) {
                    int i3 = ((int[]) this.U)[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(es3Var.f(i3));
                    }
                } else if (((int[]) this.U)[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.U)[i2]);
                    sb.append("]");
                }
            } else if (obj != v01.b0) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    @Override // defpackage.p61
    public boolean v(String str, byte[] bArr) throws Throwable {
        boolean zRequiresSecureDecoderComponent;
        if (lw4.a >= 31) {
            zRequiresSecureDecoderComponent = me1.a((MediaDrm) this.U, str);
        } else {
            MediaCrypto mediaCrypto = null;
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto((UUID) this.T, bArr);
                try {
                    zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    zRequiresSecureDecoderComponent = true;
                } catch (Throwable th) {
                    th = th;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (MediaCryptoException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return zRequiresSecureDecoderComponent && !E();
    }

    public boolean w() {
        ColorStateList colorStateList;
        return ((Shader) this.T) == null && (colorStateList = (ColorStateList) this.U) != null && colorStateList.isStateful();
    }

    public void x(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.T;
        Context context = imageView.getContext();
        int[] iArr = lf3.f;
        l65 l65VarE = l65.E(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) l65VarE.T;
        zz4.l(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) l65VarE.T, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = l26.h(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                vx0.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                dt1.c(imageView, l65VarE.l(2));
            }
            if (typedArray.hasValue(3)) {
                dt1.d(imageView, vx0.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            l65VarE.G();
        }
    }

    public int y() {
        int i;
        synchronized (this.T) {
            i = this.S;
            this.S = i + 1;
        }
        return i;
    }

    public /* synthetic */ ne1(int i, int i2) {
        this.R = i2;
        this.S = i;
    }

    public /* synthetic */ ne1(Object obj, int i, Serializable serializable, int i2) {
        this.R = i2;
        this.T = obj;
        this.S = i;
        this.U = serializable;
    }

    public /* synthetic */ ne1(Object obj, Object obj2, int i, int i2) {
        this.R = i2;
        this.T = obj;
        this.U = obj2;
        this.S = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ne1(ln0 ln0Var, f34 f34Var) {
        this(20, 11);
        this.R = 11;
        this.T = ln0Var;
        this.U = f34Var;
    }

    public ne1(ImageView imageView) {
        this.R = 1;
        this.S = 0;
        this.T = imageView;
    }

    public ne1(ki2 ki2Var) {
        this.R = 13;
        this.T = new SparseArray();
        this.U = ki2Var;
        this.S = -1;
    }

    public ne1(int i, xb4 xb4Var) {
        this.R = 16;
        this.S = i;
        this.T = xb4Var;
        this.U = new jx2();
    }

    public ne1(an0 an0Var) {
        this.R = 4;
        this.U = cy.a0;
        this.T = an0Var;
        this.S = 1;
    }

    @Override // defpackage.eg1
    public void b(Throwable th) {
    }

    public void z(qe1 qe1Var) {
    }

    public ne1(qd1 qd1Var) {
        this.R = 14;
        this.U = qd1Var;
        this.T = m80.R;
        this.S = Integer.MAX_VALUE;
    }

    public ne1(UUID uuid) {
        this.R = 0;
        uuid.getClass();
        UUID uuid2 = wy.b;
        r26.b("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.T = uuid;
        MediaDrm mediaDrm = new MediaDrm((lw4.a >= 27 || !wy.c.equals(uuid)) ? uuid : uuid2);
        this.U = mediaDrm;
        this.S = 1;
        if (wy.d.equals(uuid) && "ASUS_Z00AD".equals(lw4.d)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    public ne1(int i) {
        this.R = 6;
        this.T = new Object[i * 2];
        this.S = 0;
    }

    public ne1(fj0 fj0Var) {
        this.R = 5;
        this.U = uh5.b(150, new b11(this, 1));
        this.T = fj0Var;
    }

    public ne1(uh2 uh2Var, gg2 gg2Var, int i) {
        this.R = 9;
        this.U = uh2Var;
        this.T = gg2Var;
        this.S = i;
    }
}

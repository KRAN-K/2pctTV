package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n01 {
    public static Boolean c = null;
    public static String d = null;
    public static boolean e = false;
    public static int f = -1;
    public static Boolean g;
    public static r96 k;
    public static qb6 l;
    public final Context a;
    public static final ThreadLocal h = new ThreadLocal();
    public static final on0 i = new on0(4);
    public static final s14 j = new s14(12);
    public static final t14 b = new t14(12);

    public n01(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0181 A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x018a A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0192 A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x019a A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:135:0x0202  */
    /* JADX WARN: Code duplicated, block: B:140:0x0213 A[Catch: all -> 0x01bd, TryCatch #14 {all -> 0x01bd, blocks: (B:115:0x01b5, B:116:0x01bc, B:124:0x01cb, B:126:0x01d2, B:128:0x01e1, B:138:0x020b, B:139:0x0212, B:121:0x01c2, B:122:0x01c3, B:123:0x01ca, B:140:0x0213, B:141:0x0226, B:142:0x0227, B:143:0x0251), top: B:175:0x0045, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x005b A[Catch: all -> 0x0252, TRY_LEAVE, TryCatch #9 {all -> 0x0252, blocks: (B:7:0x0041, B:18:0x005b), top: B:167:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c A[Catch: all -> 0x01a4, TryCatch #2 {all -> 0x01a4, blocks: (B:24:0x0076, B:26:0x007c, B:27:0x007e), top: B:162:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0081 A[Catch: all -> 0x00ff, l01 -> 0x0104, RemoteException -> 0x0109, TRY_ENTER, TryCatch #13 {RemoteException -> 0x0109, l01 -> 0x0104, all -> 0x00ff, blocks: (B:23:0x0075, B:29:0x0081, B:32:0x0089, B:36:0x008f, B:38:0x0097, B:40:0x009b, B:41:0x00a9), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f A[Catch: all -> 0x00ff, l01 -> 0x0104, RemoteException -> 0x0109, TRY_ENTER, TryCatch #13 {RemoteException -> 0x0109, l01 -> 0x0104, all -> 0x00ff, blocks: (B:23:0x0075, B:29:0x0081, B:32:0x0089, B:36:0x008f, B:38:0x0097, B:40:0x009b, B:41:0x00a9), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0118 A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0129 A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0131 A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0144 A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x014c A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x015d A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0165  */
    /* JADX WARN: Code duplicated, block: B:96:0x0168 A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0172 A[Catch: all -> 0x00c9, l01 -> 0x00cc, RemoteException -> 0x00cf, TryCatch #14 {RemoteException -> 0x00cf, l01 -> 0x00cc, all -> 0x00c9, blocks: (B:49:0x00ba, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0, B:62:0x00f7, B:56:0x00d2, B:68:0x00fe, B:75:0x010e, B:76:0x0117, B:77:0x0118, B:78:0x0121, B:82:0x0126, B:85:0x0129, B:87:0x0131, B:89:0x0144, B:91:0x014c, B:98:0x017b, B:100:0x0181, B:101:0x018a, B:102:0x0191, B:92:0x015d, B:93:0x0164, B:96:0x0168, B:97:0x0172, B:103:0x0192, B:104:0x0199, B:105:0x019a, B:106:0x01a3, B:114:0x01b4), top: B:166:0x0075 }] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:63:0x00f8
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static defpackage.n01 b(android.content.Context r22, defpackage.t14 r23, java.lang.String r24) {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n01.b(android.content.Context, t14, java.lang.String):n01");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0155  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c0 A[Catch: all -> 0x00d5, TryCatch #10 {all -> 0x00d5, blocks: (B:3:0x0002, B:63:0x00ca, B:65:0x00d0, B:73:0x00df, B:105:0x0158, B:114:0x016a, B:130:0x01c0, B:131:0x01c3, B:125:0x01b8, B:71:0x00db, B:133:0x01c5, B:4:0x0003, B:7:0x000a, B:8:0x0026, B:61:0x00c7, B:21:0x004a, B:44:0x00a1, B:47:0x00a4, B:54:0x00bc, B:62:0x00c9, B:60:0x00c2), top: B:147:0x0002, inners: #6, #14 }] */
    /* JADX WARN: Code duplicated, block: B:164:? A[Catch: all -> 0x00d5, SYNTHETIC, TRY_LEAVE, TryCatch #10 {all -> 0x00d5, blocks: (B:3:0x0002, B:63:0x00ca, B:65:0x00d0, B:73:0x00df, B:105:0x0158, B:114:0x016a, B:130:0x01c0, B:131:0x01c3, B:125:0x01b8, B:71:0x00db, B:133:0x01c5, B:4:0x0003, B:7:0x000a, B:8:0x0026, B:61:0x00c7, B:21:0x004a, B:44:0x00a1, B:47:0x00a4, B:54:0x00bc, B:62:0x00c9, B:60:0x00c2), top: B:147:0x0002, inners: #6, #14 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0 A[Catch: all -> 0x0037, TryCatch #11 {all -> 0x0037, blocks: (B:9:0x0027, B:11:0x0033, B:51:0x00b9, B:16:0x003c, B:18:0x0043, B:20:0x0049, B:25:0x0050, B:27:0x0054, B:30:0x005d, B:32:0x0065, B:35:0x006c, B:42:0x0098, B:43:0x00a0, B:38:0x0073, B:40:0x0079, B:41:0x008a, B:46:0x00a3, B:49:0x00a6, B:50:0x00b0, B:17:0x003f), top: B:148:0x0027, inners: #4 }] */
    public static int c(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        int i2;
        Cursor cursor;
        try {
            synchronized (n01.class) {
                Boolean bool = c;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        e(classLoader);
                                    } catch (l01 unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!f(context)) {
                                        return 0;
                                    }
                                    if (e) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iD = d(str, context, z, true);
                                                String str2 = d;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderD = ig5.d();
                                                    if (classLoaderD == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            k01.c();
                                                            String str3 = d;
                                                            k26.h(str3);
                                                            classLoaderD = k01.b(ClassLoader.getSystemClassLoader(), str3);
                                                        } else {
                                                            String str4 = d;
                                                            k26.h(str4);
                                                            classLoaderD = new xi5(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    e(classLoaderD);
                                                    declaredField.set(null, classLoaderD);
                                                    c = bool2;
                                                    return iD;
                                                }
                                                return iD;
                                            } catch (l01 unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                c = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        e2.toString();
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return d(str, context, z, false);
                    } catch (l01 e3) {
                        e3.getMessage();
                        return 0;
                    }
                }
                r96 r96VarG = g(context);
                if (r96VarG == null) {
                    return 0;
                }
                try {
                    Parcel parcelZ0 = r96VarG.z0(6, r96VarG.A0());
                    int i3 = parcelZ0.readInt();
                    parcelZ0.recycle();
                    if (i3 >= 3) {
                        ThreadLocal threadLocal = h;
                        m36 m36Var = (m36) threadLocal.get();
                        if (m36Var != null && (cursor = m36Var.a) != null) {
                            return cursor.getInt(0);
                        }
                        Cursor cursor3 = (Cursor) ft2.C0(r96VarG.J0(new ft2(context), str, z, ((Long) i.get()).longValue()));
                        if (cursor3 != null) {
                            try {
                                if (cursor3.moveToFirst()) {
                                    i2 = cursor3.getInt(0);
                                    if (i2 > 0) {
                                        m36 m36Var2 = (m36) threadLocal.get();
                                        if (m36Var2 == null || m36Var2.a != null) {
                                            z2 = false;
                                        } else {
                                            m36Var2.a = cursor3;
                                        }
                                        cursor2 = z2 ? null : cursor3;
                                    }
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                }
                            } catch (RemoteException e4) {
                                remoteException = e4;
                                cursor2 = cursor3;
                                try {
                                    remoteException.getMessage();
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (cursor2 != null) {
                                        throw th;
                                    }
                                    cursor2.close();
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                cursor2 = cursor3;
                                if (cursor2 != null) {
                                    throw th;
                                }
                                cursor2.close();
                                throw th;
                            }
                        }
                        if (cursor3 == null) {
                            return 0;
                        }
                        cursor3.close();
                        return 0;
                    }
                    if (i3 == 2) {
                        ft2 ft2Var = new ft2(context);
                        Parcel parcelA0 = r96VarG.A0();
                        cj5.c(parcelA0, ft2Var);
                        parcelA0.writeString(str);
                        parcelA0.writeInt(z ? 1 : 0);
                        Parcel parcelZ1 = r96VarG.z0(5, parcelA0);
                        i2 = parcelZ1.readInt();
                        parcelZ1.recycle();
                    } else {
                        ft2 ft2Var2 = new ft2(context);
                        Parcel parcelA1 = r96VarG.A0();
                        cj5.c(parcelA1, ft2Var2);
                        parcelA1.writeString(str);
                        parcelA1.writeInt(z ? 1 : 0);
                        Parcel parcelZ2 = r96VarG.z0(3, parcelA1);
                        i2 = parcelZ2.readInt();
                        parcelZ2.recycle();
                    }
                    return i2;
                } catch (RemoteException e5) {
                    remoteException = e5;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        } catch (Throwable th6) {
            try {
                k26.h(context);
                throw th6;
            } catch (Exception e6) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e6);
                throw th6;
            }
        }
    }

    public static int d(String str, Context context, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception exc;
        boolean z3;
        Cursor cursor = null;
        try {
            try {
                boolean z4 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) i.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z5 = false;
                            int i2 = cursorQuery.getInt(0);
                            if (i2 > 0) {
                                synchronized (n01.class) {
                                    try {
                                        d = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z3 = cursorQuery.getInt(columnIndex2) != 0;
                                            e = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                m36 m36Var = (m36) h.get();
                                if (m36Var == null || m36Var.a != null) {
                                    z4 = false;
                                } else {
                                    m36Var.a = cursorQuery;
                                }
                                cursor = z4 ? null : cursorQuery;
                                z5 = z3;
                            } else {
                                cursor = cursorQuery;
                            }
                            if (z2 && z5) {
                                throw new l01("forcing fallback to container DynamiteLoader impl");
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            return i2;
                            if (exc instanceof l01) {
                                throw exc;
                            }
                            throw new l01("V2 version check failed: " + exc.getMessage(), exc);
                        }
                    } catch (Exception e2) {
                        exc = e2;
                    } catch (Throwable th3) {
                        cursor = cursorQuery;
                        th = th3;
                        if (cursor == null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                }
                throw new l01("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e3) {
                exc = e3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static void e(ClassLoader classLoader) throws l01 {
        try {
            qb6 qb6Var = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                qb6Var = iInterfaceQueryLocalInterface instanceof qb6 ? (qb6) iInterfaceQueryLocalInterface : new qb6(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 1);
            }
            l = qb6Var;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new l01("Failed to instantiate dynamite loader", e2);
        }
    }

    public static boolean f(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(g)) {
            return true;
        }
        boolean z = false;
        if (g == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (gi1.b.c(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            g = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                e = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    public static r96 g(Context context) {
        r96 r96Var;
        synchronized (n01.class) {
            r96 r96Var2 = k;
            if (r96Var2 != null) {
                return r96Var2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    r96Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    r96Var = iInterfaceQueryLocalInterface instanceof r96 ? (r96) iInterfaceQueryLocalInterface : new r96(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 1);
                }
                if (r96Var != null) {
                    k = r96Var;
                    return r96Var;
                }
            } catch (Exception e2) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e2.getMessage());
            }
            return null;
        }
    }

    public final IBinder a(String str) {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new l01("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}

package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.Objects;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c41 {
    public static volatile b41 b;
    public static volatile String c;
    public static final byte[] a = {67, 66, 69, 49};
    public static final Object d = new Object();
    public static final Type[] e = new Type[0];

    public static void a(Context context) {
        Object objA;
        try {
            context.getAssets().open("eng.bin").close();
            objA = pu4.a;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            return;
        }
        ni niVar = ni.a;
        ni.a();
    }

    public static Type b(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new a(b(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void c(Type type) {
        g16.b(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static b41 d() {
        SharedPreferences sharedPreferences;
        Context contextH = h();
        boolean z = true;
        if (contextH != null && (sharedPreferences = contextH.getSharedPreferences("clipbox_eng", 0)) != null) {
            z = sharedPreferences.getBoolean("enabled", true);
        }
        if (!z) {
            return null;
        }
        b41 b41Var = b;
        if (b41Var != null) {
            return b41Var;
        }
        if (xv1.a(Looper.myLooper(), Looper.getMainLooper())) {
            new Thread(new z8(4)).start();
            return null;
        }
        b41 b41VarL = l();
        if (b41VarL != null) {
            return b41VarL;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() + 4000;
        while (true) {
            ni niVar = ni.a;
            if (!ni.j || b != null || SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                break;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
        }
        b41 b41Var2 = b;
        return b41Var2 == null ? l() : b41Var2;
    }

    public static byte[] e(byte[] bArr, byte[] bArr2) {
        Object objA;
        try {
            if (bArr.length >= 32) {
                byte[] bArrS = yg.s(0, bArr, 4);
                byte[] bArr3 = a;
                if (Arrays.equals(bArrS, bArr3)) {
                    byte[] bArrS2 = yg.s(4, bArr, 16);
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(2, new SecretKeySpec(bArr2, "AES"), new GCMParameterSpec(128, bArrS2));
                    cipher.updateAAD(bArr3);
                    objA = cipher.doFinal(bArr, 16, bArr.length - 16);
                }
                return (byte[]) (objA instanceof dm3 ? null : objA);
            }
            return null;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
    }

    public static b41 f(Context context, byte[] bArr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        ClassLoader classLoaderK;
        ClassLoader classLoader = c41.class.getClassLoader();
        if (Build.VERSION.SDK_INT >= 26) {
            sr0.r();
            classLoaderK = sr0.k(ByteBuffer.wrap(bArr), classLoader);
        } else {
            File codeCacheDir = context.getCodeCacheDir();
            File file = new File(codeCacheDir, "e-in");
            file.mkdirs();
            String str = "e" + System.nanoTime() + ".dex";
            File file2 = new File(file, str);
            try {
                ka1.g(file2, bArr);
                file2.setReadOnly();
                DexClassLoader dexClassLoader = new DexClassLoader(file2.getAbsolutePath(), codeCacheDir.getAbsolutePath(), null, classLoader);
                dexClassLoader.loadClass("org.clipbox.player.engines.Entry");
                file2.delete();
                new File(codeCacheDir, str).delete();
                new File(codeCacheDir, c24.T(str, ".dex").concat(".odex")).delete();
                classLoaderK = dexClassLoader;
            } catch (Throwable th) {
                file2.delete();
                new File(codeCacheDir, str).delete();
                new File(codeCacheDir, c24.T(str, ".dex").concat(".odex")).delete();
                throw th;
            }
        }
        Object objNewInstance = classLoaderK.loadClass("org.clipbox.player.engines.Entry").getDeclaredConstructor(null).newInstance(null);
        xv1.d(objNewInstance, "null cannot be cast to non-null type org.clipbox.player.engineapi.EngineSet");
        return (b41) objNewInstance;
    }

    public static boolean g(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return g(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static Context h() {
        Object objA;
        try {
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            objA = r66.c();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        return (Context) objA;
    }

    public static Type i(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return i(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return i(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Class j(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            g16.b(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) j(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return j(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    public static int k(int i, int i2, int i3) throws IOException {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        throw new IOException(t00.k(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
    }

    public static b41 l() {
        Object objA;
        Object objA2;
        Object objA3;
        b41 b41Var = b;
        if (b41Var != null) {
            return b41Var;
        }
        Context contextH = h();
        Object obj = null;
        if (contextH != null) {
            SharedPreferences sharedPreferences = contextH.getSharedPreferences("clipbox_eng", 0);
            if (sharedPreferences != null ? sharedPreferences.getBoolean("enabled", true) : true) {
                synchronized (d) {
                    b41 b41Var2 = b;
                    if (b41Var2 != null) {
                        return b41Var2;
                    }
                    try {
                        Object objNewInstance = Class.forName("org.clipbox.player.engines.Entry", true, c41.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null);
                        xv1.d(objNewInstance, "null cannot be cast to non-null type org.clipbox.player.engineapi.EngineSet");
                        objA = (b41) objNewInstance;
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    b41 b41Var3 = (b41) objA;
                    if (b41Var3 != null) {
                        b = b41Var3;
                        return b41Var3;
                    }
                    try {
                        byte[] bArrP = p(contextH);
                        if (bArrP == null) {
                            a(contextH);
                            return null;
                        }
                        String strEncodeToString = Base64.encodeToString(bArrP, 2);
                        xv1.e(strEncodeToString, "encodeToString(...)");
                        String strM0 = c24.m0(8, strEncodeToString);
                        if (xv1.a(c, strM0)) {
                            a(contextH);
                            return null;
                        }
                        try {
                            InputStream inputStreamOpen = contextH.getAssets().open("eng.bin");
                            try {
                                xv1.c(inputStreamOpen);
                                objA2 = v46.b(inputStreamOpen);
                                inputStreamOpen.close();
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    s66.a(inputStreamOpen, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            objA2 = o56.a(th4);
                        }
                        if (objA2 instanceof dm3) {
                            objA2 = null;
                        }
                        byte[] bArr = (byte[]) objA2;
                        if (bArr == null) {
                            return null;
                        }
                        byte[] bArrE = e(bArr, bArrP);
                        if (bArrE == null) {
                            c = strM0;
                            a(contextH);
                            return null;
                        }
                        try {
                            objA3 = f(contextH, bArrE);
                        } catch (Throwable th5) {
                            objA3 = o56.a(th5);
                        }
                        Throwable thA = em3.a(objA3);
                        if (thA != null) {
                            thA.getMessage();
                        }
                        if (!(objA3 instanceof dm3)) {
                            obj = objA3;
                        }
                        b41 b41Var4 = (b41) obj;
                        Arrays.fill(bArrE, (byte) 0);
                        b = b41Var4;
                        return b41Var4;
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100  */
    /* JADX WARN: Code duplicated, block: B:68:0x0107  */
    /* JADX WARN: Code duplicated, block: B:70:0x0118  */
    /* JADX WARN: Code duplicated, block: B:76:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x0130  */
    /* JADX WARN: Code duplicated, block: B:92:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [c] */
    /* JADX WARN: Type inference failed for: r11v4, types: [c] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static Type m(Type type, Class cls, Type type2, HashMap map) {
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeM;
        Type[] upperBounds2;
        Type typeM2;
        Type[] lowerBounds2;
        Type typeM3;
        boolean z;
        Type[] actualTypeArguments;
        int length;
        Type bVar;
        Type typeM4;
        Type genericComponentType;
        Type typeM5;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            int i = 0;
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1) {
                                    break;
                                }
                                if (typeM instanceof WildcardType) {
                                    upperBounds2 = ((WildcardType) typeM).getUpperBounds();
                                } else {
                                    upperBounds2 = new Type[]{typeM};
                                }
                                type2 = new c(upperBounds2, e);
                                break;
                            }
                            typeM2 = m(type, cls, lowerBounds[0], map);
                            if (typeM2 != lowerBounds[0]) {
                                break;
                            }
                            if (typeM2 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeM2).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeM2};
                            }
                            type2 = new c(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        typeM3 = m(type, cls, ownerType, map);
                        z = !Objects.equals(typeM3, ownerType);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        while (i < length) {
                            typeM4 = m(type, cls, actualTypeArguments[i], map);
                            if (Objects.equals(typeM4, actualTypeArguments[i])) {
                                if (!z) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z = true;
                                }
                                actualTypeArguments[i] = typeM4;
                            }
                            i++;
                        }
                        if (z) {
                            break;
                        }
                        bVar = new b(typeM3, type2.getRawType(), actualTypeArguments);
                        type2 = bVar;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM5 = m(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeM5)) {
                        bVar = new a(typeM5);
                        type2 = bVar;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1 && (typeM = m(type, cls, upperBounds[0], map)) != upperBounds[0]) {
                                    if (typeM instanceof WildcardType) {
                                        upperBounds2 = ((WildcardType) typeM).getUpperBounds();
                                    } else {
                                        upperBounds2 = new Type[]{typeM};
                                    }
                                    type2 = new c(upperBounds2, e);
                                    break;
                                }
                                break;
                                break;
                            }
                            typeM2 = m(type, cls, lowerBounds[0], map);
                            if (typeM2 != lowerBounds[0]) {
                                break;
                            }
                            if (typeM2 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeM2).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeM2};
                            }
                            type2 = new c(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        typeM3 = m(type, cls, ownerType2, map);
                        z = !Objects.equals(typeM3, ownerType2);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        while (i < length) {
                            typeM4 = m(type, cls, actualTypeArguments[i], map);
                            if (Objects.equals(typeM4, actualTypeArguments[i])) {
                                if (!z) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z = true;
                                }
                                actualTypeArguments[i] = typeM4;
                            }
                            i++;
                        }
                        if (z) {
                            break;
                        }
                        bVar = new b(typeM3, type2.getRawType(), actualTypeArguments);
                        type2 = bVar;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM5 = m(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeM5)) {
                        break;
                    }
                    bVar = new a(typeM5);
                    type2 = bVar;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeM6 = m(type, cls, componentType, map);
                if (!Objects.equals(componentType, typeM6)) {
                    bVar = new a(typeM6);
                    type2 = bVar;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = (Type) map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type3 != null) {
                return type3 == cls3 ? type2 : type3;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls4 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls4 == null) {
                type2 = typeVariable;
            } else {
                Type typeI = i(type, cls, cls4);
                if (typeI instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls4.getTypeParameters();
                    int length2 = typeParameters.length;
                    while (true) {
                        if (i >= length2) {
                            throw new NoSuchElementException();
                        }
                        if (typeVariable.equals(typeParameters[i])) {
                            type2 = ((ParameterizedType) typeI).getActualTypeArguments()[i];
                            break;
                        }
                        i++;
                    }
                } else {
                    type2 = typeVariable;
                }
            }
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }

    public static void n(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            u45.a(window, z);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static void o(Context context, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        SharedPreferences.Editor editorPutInt = context.getSharedPreferences("clipbox_eng", 0).edit().putInt("v", 1632);
        SecretKey secretKeyR = r();
        if (secretKeyR != null) {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKeyR);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] iv = cipher.getIV();
            xv1.e(iv, "getIV(...)");
            xv1.c(bArrDoFinal);
            editorPutInt.putString("w", Base64.encodeToString(yg.y(iv, bArrDoFinal), 2)).remove("k");
        } else {
            editorPutInt.putString("k", Base64.encodeToString(bArr, 2)).remove("w");
        }
        editorPutInt.apply();
    }

    public static byte[] p(Context context) {
        Object objA;
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("clipbox_eng", 0);
            if (sharedPreferences.getInt("v", 0) == 1632) {
                String string = sharedPreferences.getString("k", null);
                if (string != null) {
                    return Base64.decode(string, 0);
                }
                String string2 = sharedPreferences.getString("w", null);
                if (string2 != null) {
                    byte[] bArrDecode = Base64.decode(string2, 0);
                    SecretKey secretKeyR = r();
                    if (secretKeyR != null) {
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        xv1.c(bArrDecode);
                        cipher.init(2, secretKeyR, new GCMParameterSpec(128, yg.s(0, bArrDecode, 12)));
                        objA = cipher.doFinal(bArrDecode, 12, bArrDecode.length - 12);
                        return (byte[]) (objA instanceof dm3 ? null : objA);
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
    }

    public static String q(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static SecretKey r() {
        Object objA;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            Key key = keyStore.getKey("cb_eng_wrap", null);
            objA = key instanceof SecretKey ? (SecretKey) key : null;
            if (objA == null) {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                keyGenerator.init(new KeyGenParameterSpec.Builder("cb_eng_wrap", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
                objA = keyGenerator.generateKey();
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return (SecretKey) (objA instanceof dm3 ? null : objA);
    }
}

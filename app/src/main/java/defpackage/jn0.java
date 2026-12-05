package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jn0 implements qm0 {
    public final /* synthetic */ int R;
    public final Comparable S;
    public final Object T;
    public Object U;

    public /* synthetic */ jn0(int i, Comparable comparable, Object obj) {
        this.R = i;
        this.S = comparable;
        this.T = obj;
    }

    @Override // defpackage.qm0
    public final Class a() {
        switch (this.R) {
            case 0:
                ((gl0) this.T).getClass();
                return InputStream.class;
            case 1:
                return ((z91) this.T).a();
            default:
                return InputStream.class;
        }
    }

    @Override // defpackage.qm0
    public final void c() {
        switch (this.R) {
            case 0:
                try {
                    ((ByteArrayInputStream) this.U).close();
                } catch (IOException unused) {
                    return;
                }
                break;
            case 1:
                Object obj = this.U;
                if (obj != null) {
                    try {
                        ((z91) this.T).w(obj);
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
            default:
                InputStream inputStream = (InputStream) this.U;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // defpackage.qm0
    public final void cancel() {
        int i = this.R;
    }

    @Override // defpackage.qm0
    public final void d(sa3 sa3Var, pm0 pm0Var) throws Throwable {
        switch (this.R) {
            case 0:
                try {
                    ByteArrayInputStream byteArrayInputStreamS = gl0.s((String) this.S);
                    this.U = byteArrayInputStreamS;
                    pm0Var.g(byteArrayInputStreamS);
                } catch (IllegalArgumentException e) {
                    pm0Var.f(e);
                }
                break;
            case 1:
                try {
                    Object objH = ((z91) this.T).h((File) this.S);
                    this.U = objH;
                    pm0Var.g(objH);
                } catch (FileNotFoundException e2) {
                    Log.isLoggable("FileLoader", 3);
                    pm0Var.f(e2);
                    return;
                }
                break;
            default:
                try {
                    InputStream inputStreamH = h();
                    this.U = inputStreamH;
                    pm0Var.g(inputStreamH);
                } catch (FileNotFoundException e3) {
                    Log.isLoggable("MediaStoreThumbFetcher", 3);
                    pm0Var.f(e3);
                    return;
                }
                break;
        }
    }

    @Override // defpackage.qm0
    public final int e() {
        switch (this.R) {
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public InputStream h() throws Throwable {
        Cursor cursorA;
        String string;
        File file;
        InputStream inputStreamOpenInputStream;
        int iB;
        r74 r74Var = (r74) this.T;
        ContentResolver contentResolver = (ContentResolver) r74Var.U;
        Uri uri = (Uri) this.S;
        Cursor cursor = null;
        inputStreamOpenInputStream = null;
        inputStreamOpenInputStream = null;
        InputStream inputStreamOpenInputStream2 = null;
        try {
            try {
                cursorA = ((gb4) r74Var.S).a(uri);
                if (cursorA != null) {
                    try {
                        try {
                            if (cursorA.moveToFirst()) {
                                string = cursorA.getString(0);
                                cursorA.close();
                            }
                        } catch (SecurityException unused) {
                            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                Objects.toString(uri);
                            }
                            if (cursorA != null) {
                            }
                            string = null;
                            if (TextUtils.isEmpty(string)) {
                                inputStreamOpenInputStream = null;
                            } else {
                                file = new File(string);
                                if (file.exists()) {
                                    inputStreamOpenInputStream = null;
                                } else {
                                    inputStreamOpenInputStream = null;
                                }
                            }
                            if (inputStreamOpenInputStream != null) {
                                try {
                                    inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                    iB = wv1.b((ArrayList) r74Var.V, inputStreamOpenInputStream2, (b96) r74Var.T);
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                } catch (IOException | NullPointerException unused3) {
                                    if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                        Objects.toString(uri);
                                    }
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    iB = -1;
                                }
                            } else {
                                iB = -1;
                            }
                            if (iB != -1) {
                                return new m61(inputStreamOpenInputStream, iB);
                            }
                            return inputStreamOpenInputStream;
                        }
                        if (TextUtils.isEmpty(string)) {
                            inputStreamOpenInputStream = null;
                        } else {
                            file = new File(string);
                            if (file.exists() || 0 >= file.length()) {
                                inputStreamOpenInputStream = null;
                            } else {
                                Uri uriFromFile = Uri.fromFile(file);
                                try {
                                    inputStreamOpenInputStream = contentResolver.openInputStream(uriFromFile);
                                } catch (NullPointerException e) {
                                    throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e));
                                }
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                            iB = wv1.b((ArrayList) r74Var.V, inputStreamOpenInputStream2, (b96) r74Var.T);
                            if (inputStreamOpenInputStream2 != null) {
                                inputStreamOpenInputStream2.close();
                            }
                        } else {
                            iB = -1;
                        }
                        if (iB != -1) {
                            return new m61(inputStreamOpenInputStream, iB);
                        }
                        return inputStreamOpenInputStream;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorA;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorA != null) {
                    cursorA.close();
                }
            } catch (SecurityException unused5) {
                cursorA = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                iB = wv1.b((ArrayList) r74Var.V, inputStreamOpenInputStream2, (b96) r74Var.T);
                if (inputStreamOpenInputStream2 != null) {
                    inputStreamOpenInputStream2.close();
                }
            } else {
                iB = -1;
            }
            if (iB != -1) {
                return new m61(inputStreamOpenInputStream, iB);
            }
            return inputStreamOpenInputStream;
        } catch (Throwable th3) {
            if (inputStreamOpenInputStream2 != null) {
                try {
                    inputStreamOpenInputStream2.close();
                } catch (IOException unused6) {
                }
            }
            throw th3;
        }
        string = null;
        if (TextUtils.isEmpty(string)) {
            inputStreamOpenInputStream = null;
        } else {
            file = new File(string);
            if (file.exists()) {
                inputStreamOpenInputStream = null;
            } else {
                inputStreamOpenInputStream = null;
            }
        }
    }

    private final void b() {
    }

    private final void f() {
    }

    private final void g() {
    }
}

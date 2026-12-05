package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qz implements wz1, Serializable {
    public static final Object NO_RECEIVER = pz.R;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient wz1 reflected;
    private final String signature;

    public qz(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.wz1
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.wz1
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public wz1 compute() {
        wz1 wz1Var = this.reflected;
        if (wz1Var != null) {
            return wz1Var;
        }
        wz1 wz1VarComputeReflected = computeReflected();
        this.reflected = wz1VarComputeReflected;
        return wz1VarComputeReflected;
    }

    public abstract wz1 computeReflected();

    @Override // defpackage.vz1
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public yz1 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return bi3.a(cls);
        }
        bi3.a.getClass();
        return new iw2(cls);
    }

    @Override // defpackage.wz1
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract wz1 getReflected();

    @Override // defpackage.wz1
    public f02 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.wz1
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.wz1
    public g02 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.wz1
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.wz1
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.wz1
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}

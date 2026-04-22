package libcore.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class TypeVariableImpl<D extends GenericDeclaration> implements TypeVariable<D> {
    private ListOfTypes bounds;
    private final GenericDeclaration declOfVarUser;
    private TypeVariableImpl<D> formalVar;
    private D genericDeclaration;
    private final String name;

    public boolean equals(Object o) {
        if (!(o instanceof TypeVariable)) {
            return false;
        }
        TypeVariable<?> that = (TypeVariable) o;
        return getName().equals(that.getName()) && getGenericDeclaration().equals(that.getGenericDeclaration());
    }

    public int hashCode() {
        return (getName().hashCode() * 31) + getGenericDeclaration().hashCode();
    }

    TypeVariableImpl(D genericDecl, String name, ListOfTypes bounds) {
        this.genericDeclaration = genericDecl;
        this.name = name;
        this.bounds = bounds;
        this.formalVar = this;
        this.declOfVarUser = null;
    }

    TypeVariableImpl(D genericDecl, String name) {
        this.name = name;
        this.declOfVarUser = genericDecl;
    }

    static TypeVariable findFormalVar(GenericDeclaration layer, String name) {
        for (TypeVariable<?> typeVariable : layer.getTypeParameters()) {
            if (name.equals(typeVariable.getName())) {
                return typeVariable;
            }
        }
        return null;
    }

    private static GenericDeclaration nextLayer(GenericDeclaration decl) {
        if (decl instanceof Class) {
            Class cl = (Class) decl;
            GenericDeclaration m = cl.getEnclosingMethod();
            GenericDeclaration decl2 = m != null ? m : cl.getEnclosingConstructor();
            if (decl2 != null) {
                return decl2;
            }
            return cl.getEnclosingClass();
        }
        if (decl instanceof Method) {
            return ((Method) decl).getDeclaringClass();
        }
        if (decl instanceof Constructor) {
            return ((Constructor) decl).getDeclaringClass();
        }
        throw new AssertionError();
    }

    void resolve() {
        if (this.formalVar != null) {
            return;
        }
        GenericDeclaration curLayer = this.declOfVarUser;
        do {
            TypeVariable var = findFormalVar(curLayer, this.name);
            if (var == null) {
                curLayer = nextLayer(curLayer);
            } else {
                TypeVariableImpl<D> typeVariableImpl = (TypeVariableImpl) var;
                this.formalVar = typeVariableImpl;
                this.genericDeclaration = typeVariableImpl.genericDeclaration;
                this.bounds = typeVariableImpl.bounds;
                return;
            }
        } while (curLayer != null);
        throw new AssertionError("illegal type variable reference");
    }

    @Override // java.lang.reflect.TypeVariable
    public Type[] getBounds() {
        resolve();
        return (Type[]) this.bounds.getResolvedTypes().clone();
    }

    @Override // java.lang.reflect.TypeVariable
    public D getGenericDeclaration() {
        resolve();
        return this.genericDeclaration;
    }

    @Override // java.lang.reflect.TypeVariable
    public String getName() {
        return this.name;
    }

    public String toString() {
        return this.name;
    }
}

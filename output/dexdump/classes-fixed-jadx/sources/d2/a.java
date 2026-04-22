package d2;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashSet;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Type[] f2903a = new Type[0];

    /* JADX INFO: renamed from: d2.a$a, reason: collision with other inner class name */
    public static final class C0033a implements GenericArrayType, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f2904a;

        public C0033a(Type type) {
            this.f2904a = a.a(type);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && a.c(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public final Type getGenericComponentType() {
            return this.f2904a;
        }

        public final int hashCode() {
            return this.f2904a.hashCode();
        }

        public final String toString() {
            return a.h(this.f2904a) + "[]";
        }
    }

    public static final class b implements ParameterizedType, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f2905a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Type f2906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Type[] f2907d;

        public final boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && a.c(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type[] getActualTypeArguments() {
            return (Type[]) this.f2907d.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getOwnerType() {
            return this.f2905a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getRawType() {
            return this.f2906c;
        }

        public final String toString() {
            Type[] typeArr = this.f2907d;
            int length = typeArr.length;
            Type type = this.f2906c;
            if (length == 0) {
                return a.h(type);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(a.h(type));
            sb.append("<");
            sb.append(a.h(typeArr[0]));
            for (int i5 = 1; i5 < length; i5++) {
                sb.append(", ");
                sb.append(a.h(typeArr[i5]));
            }
            sb.append(">");
            return sb.toString();
        }

        public final int hashCode() {
            int iHashCode = Arrays.hashCode(this.f2907d) ^ this.f2906c.hashCode();
            Type type = this.f2905a;
            return iHashCode ^ (type != null ? type.hashCode() : 0);
        }

        public b(Type type, Type type2, Type... typeArr) {
            Type typeA;
            boolean z5;
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z6 = true;
                if (!Modifier.isStatic(cls.getModifiers()) && cls.getEnclosingClass() != null) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (type == null && !z5) {
                    z6 = false;
                }
                c.a.p(z6);
            }
            if (type == null) {
                typeA = null;
            } else {
                typeA = a.a(type);
            }
            this.f2905a = typeA;
            this.f2906c = a.a(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f2907d = typeArr2;
            int length = typeArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                this.f2907d[i5].getClass();
                a.b(this.f2907d[i5]);
                Type[] typeArr3 = this.f2907d;
                typeArr3[i5] = a.a(typeArr3[i5]);
            }
        }
    }

    public static Type a(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new C0033a(a(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new C0033a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void b(Type type) {
        c.a.p(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static boolean c(Type type, Type type2) {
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
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return c(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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

    public static Type d(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i5 = 0; i5 < length; i5++) {
                Class<?> cls3 = interfaces[i5];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i5];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return d(cls.getGenericInterfaces()[i5], interfaces[i5], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return d(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Class<?> e(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            c.a.p(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(e(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return e(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    public static String h(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static final class c implements WildcardType, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f2908a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Type f2909c;

        public final boolean equals(Object obj) {
            return (obj instanceof WildcardType) && a.c(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getLowerBounds() {
            Type type = this.f2909c;
            return type != null ? new Type[]{type} : a.f2903a;
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getUpperBounds() {
            return new Type[]{this.f2908a};
        }

        public final int hashCode() {
            Type type = this.f2909c;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f2908a.hashCode() + 31);
        }

        public final String toString() {
            Type type = this.f2909c;
            if (type != null) {
                return "? super " + a.h(type);
            }
            Type type2 = this.f2908a;
            if (type2 == Object.class) {
                return "?";
            }
            return "? extends " + a.h(type2);
        }

        public c(Type[] typeArr, Type[] typeArr2) {
            boolean z5;
            boolean z6;
            if (typeArr2.length <= 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            c.a.p(z5);
            if (typeArr.length == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            c.a.p(z6);
            if (typeArr2.length == 1) {
                typeArr2[0].getClass();
                a.b(typeArr2[0]);
                c.a.p(typeArr[0] == Object.class);
                this.f2909c = a.a(typeArr2[0]);
                this.f2908a = Object.class;
                return;
            }
            typeArr[0].getClass();
            a.b(typeArr[0]);
            this.f2909c = null;
            this.f2908a = a.a(typeArr[0]);
        }
    }

    public static Type f(Type type, Class<?> cls, Class<?> cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        c.a.p(cls2.isAssignableFrom(cls));
        return g(type, cls, d(type, cls, cls2), new HashSet());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Type g(Type type, Class cls, Type type2, HashSet hashSet) {
        TypeVariable typeVariable;
        do {
            int i5 = 0;
            if (!(type2 instanceof TypeVariable)) {
                if (type2 instanceof Class) {
                    Class cls2 = (Class) type2;
                    if (cls2.isArray()) {
                        Class<?> componentType = cls2.getComponentType();
                        Type typeG = g(type, cls, componentType, hashSet);
                        return componentType == typeG ? cls2 : new C0033a(typeG);
                    }
                }
                if (type2 instanceof GenericArrayType) {
                    GenericArrayType genericArrayType = (GenericArrayType) type2;
                    Type genericComponentType = genericArrayType.getGenericComponentType();
                    Type typeG2 = g(type, cls, genericComponentType, hashSet);
                    return genericComponentType == typeG2 ? genericArrayType : new C0033a(typeG2);
                }
                if (type2 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type2;
                    Type ownerType = parameterizedType.getOwnerType();
                    Type typeG3 = g(type, cls, ownerType, hashSet);
                    boolean z5 = typeG3 != ownerType;
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    int length = actualTypeArguments.length;
                    while (i5 < length) {
                        Type typeG4 = g(type, cls, actualTypeArguments[i5], hashSet);
                        if (typeG4 != actualTypeArguments[i5]) {
                            if (!z5) {
                                actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                z5 = true;
                            }
                            actualTypeArguments[i5] = typeG4;
                        }
                        i5++;
                    }
                    return z5 ? new b(typeG3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
                }
                boolean z6 = type2 instanceof WildcardType;
                Type type3 = type2;
                if (z6) {
                    WildcardType wildcardType = (WildcardType) type2;
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    if (lowerBounds.length == 1) {
                        Type typeG5 = g(type, cls, lowerBounds[0], hashSet);
                        type3 = wildcardType;
                        if (typeG5 != lowerBounds[0]) {
                            return new c(new Type[]{Object.class}, typeG5 instanceof WildcardType ? ((WildcardType) typeG5).getLowerBounds() : new Type[]{typeG5});
                        }
                    } else {
                        type3 = wildcardType;
                        if (upperBounds.length == 1) {
                            Type typeG6 = g(type, cls, upperBounds[0], hashSet);
                            type3 = wildcardType;
                            if (typeG6 != upperBounds[0]) {
                                return new c(typeG6 instanceof WildcardType ? ((WildcardType) typeG6).getUpperBounds() : new Type[]{typeG6}, f2903a);
                            }
                        }
                    }
                }
                return type3;
            }
            typeVariable = (TypeVariable) type2;
            if (hashSet.contains(typeVariable)) {
                return type2;
            }
            hashSet.add(typeVariable);
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls3 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls3 == null) {
                type2 = typeVariable;
            } else {
                Type typeD = d(type, cls, cls3);
                if (typeD instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls3.getTypeParameters();
                    int length2 = typeParameters.length;
                    while (i5 < length2) {
                        if (typeVariable.equals(typeParameters[i5])) {
                            type2 = ((ParameterizedType) typeD).getActualTypeArguments()[i5];
                        } else {
                            i5++;
                        }
                    }
                    throw new NoSuchElementException();
                }
            }
        } while (type2 != typeVariable);
        return type2;
    }
}

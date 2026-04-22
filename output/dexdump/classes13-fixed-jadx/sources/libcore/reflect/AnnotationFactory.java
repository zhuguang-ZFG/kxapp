package libcore.reflect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.annotation.IncompleteAnnotationException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class AnnotationFactory implements InvocationHandler, Serializable {
    private static final transient Map<Class<? extends Annotation>, AnnotationMember[]> cache = new WeakHashMap();
    private AnnotationMember[] elements;
    private final Class<? extends Annotation> klazz;

    public static AnnotationMember[] getElementsDescription(Class<? extends Annotation> annotationType) {
        Map<Class<? extends Annotation>, AnnotationMember[]> map = cache;
        synchronized (map) {
            AnnotationMember[] desc = map.get(annotationType);
            if (desc != null) {
                return desc;
            }
            if (!annotationType.isAnnotation()) {
                throw new IllegalArgumentException("Type is not annotation: " + annotationType.getName());
            }
            Method[] declaredMethods = annotationType.getDeclaredMethods();
            AnnotationMember[] desc2 = new AnnotationMember[declaredMethods.length];
            for (int i = 0; i < declaredMethods.length; i++) {
                Method element = declaredMethods[i];
                String name = element.getName();
                Class<?> type = element.getReturnType();
                try {
                    desc2[i] = new AnnotationMember(name, element.getDefaultValue(), type, element);
                } catch (Throwable t) {
                    desc2[i] = new AnnotationMember(name, t, type, element);
                }
            }
            Map<Class<? extends Annotation>, AnnotationMember[]> map2 = cache;
            synchronized (map2) {
                map2.put(annotationType, desc2);
            }
            return desc2;
        }
    }

    public static <A extends Annotation> A createAnnotation(Class<? extends Annotation> annotationType, AnnotationMember[] elements) {
        AnnotationFactory factory = new AnnotationFactory(annotationType, elements);
        return (A) Proxy.newProxyInstance(annotationType.getClassLoader(), new Class[]{annotationType}, factory);
    }

    private AnnotationFactory(Class<? extends Annotation> klzz, AnnotationMember[] values) {
        this.klazz = klzz;
        AnnotationMember[] defs = getElementsDescription(klzz);
        if (values == null) {
            this.elements = defs;
            return;
        }
        AnnotationMember[] annotationMemberArr = new AnnotationMember[defs.length];
        this.elements = annotationMemberArr;
        for (int i = annotationMemberArr.length - 1; i >= 0; i--) {
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    AnnotationMember val = values[i2];
                    if (!val.name.equals(defs[i].name)) {
                        i2++;
                    } else {
                        this.elements[i] = val.setDefinition(defs[i]);
                        break;
                    }
                } else {
                    this.elements[i] = defs[i];
                    break;
                }
            }
        }
    }

    private void readObject(ObjectInputStream os) throws ClassNotFoundException, IOException {
        os.defaultReadObject();
        AnnotationMember[] defs = getElementsDescription(this.klazz);
        AnnotationMember[] old = this.elements;
        List<AnnotationMember> merged = new ArrayList<>(defs.length + old.length);
        for (AnnotationMember el1 : old) {
            int length = defs.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    AnnotationMember el2 = defs[i];
                    if (el2.name.equals(el1.name)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    merged.add(el1);
                    break;
                }
            }
        }
        for (AnnotationMember def : defs) {
            int length2 = old.length;
            int i2 = 0;
            while (true) {
                if (i2 < length2) {
                    AnnotationMember val = old[i2];
                    if (!val.name.equals(def.name)) {
                        i2++;
                    } else {
                        merged.add(val.setDefinition(def));
                        break;
                    }
                } else {
                    merged.add(def);
                    break;
                }
            }
        }
        this.elements = (AnnotationMember[]) merged.toArray(new AnnotationMember[merged.size()]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        r6 = r6 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r14) {
        /*
            r13 = this;
            r0 = 1
            if (r14 != r13) goto L4
            return r0
        L4:
            java.lang.Class<? extends java.lang.annotation.Annotation> r1 = r13.klazz
            boolean r1 = r1.isInstance(r14)
            r2 = 0
            if (r1 != 0) goto Le
            return r2
        Le:
            r1 = 0
            java.lang.Class r3 = r14.getClass()
            boolean r3 = java.lang.reflect.Proxy.isProxyClass(r3)
            if (r3 == 0) goto L4b
            java.lang.reflect.InvocationHandler r3 = java.lang.reflect.Proxy.getInvocationHandler(r14)
            r1 = r3
            boolean r3 = r3 instanceof libcore.reflect.AnnotationFactory
            if (r3 == 0) goto L4b
            r3 = r1
            libcore.reflect.AnnotationFactory r3 = (libcore.reflect.AnnotationFactory) r3
            libcore.reflect.AnnotationMember[] r4 = r13.elements
            int r5 = r4.length
            libcore.reflect.AnnotationMember[] r6 = r3.elements
            int r6 = r6.length
            if (r5 == r6) goto L2e
            return r2
        L2e:
            int r5 = r4.length
            r6 = r2
        L30:
            if (r6 >= r5) goto L4a
            r7 = r4[r6]
            libcore.reflect.AnnotationMember[] r8 = r3.elements
            int r9 = r8.length
            r10 = r2
        L38:
            if (r10 >= r9) goto L49
            r11 = r8[r10]
            boolean r12 = r7.equals(r11)
            if (r12 == 0) goto L46
        L43:
            int r6 = r6 + 1
            goto L30
        L46:
            int r10 = r10 + 1
            goto L38
        L49:
            return r2
        L4a:
            return r0
        L4b:
            libcore.reflect.AnnotationMember[] r3 = r13.elements
            int r4 = r3.length
            r5 = r2
        L4f:
            if (r5 >= r4) goto L94
            r6 = r3[r5]
            char r7 = r6.tag
            r8 = 33
            if (r7 != r8) goto L5a
            return r2
        L5a:
            java.lang.reflect.Method r7 = r6.definingMethod     // Catch: java.lang.Throwable -> L92
            boolean r7 = r7.isAccessible()     // Catch: java.lang.Throwable -> L92
            if (r7 != 0) goto L67
            java.lang.reflect.Method r7 = r6.definingMethod     // Catch: java.lang.Throwable -> L92
            r7.setAccessible(r0)     // Catch: java.lang.Throwable -> L92
        L67:
            java.lang.reflect.Method r7 = r6.definingMethod     // Catch: java.lang.Throwable -> L92
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L92
            java.lang.Object r7 = r7.invoke(r14, r8)     // Catch: java.lang.Throwable -> L92
            if (r7 == 0) goto L87
            char r8 = r6.tag     // Catch: java.lang.Throwable -> L92
            r9 = 91
            if (r8 != r9) goto L7e
            boolean r8 = r6.equalArrayValue(r7)     // Catch: java.lang.Throwable -> L92
            if (r8 != 0) goto L8e
            return r2
        L7e:
            java.lang.Object r8 = r6.value     // Catch: java.lang.Throwable -> L92
            boolean r8 = r8.equals(r7)     // Catch: java.lang.Throwable -> L92
            if (r8 != 0) goto L8e
            return r2
        L87:
            java.lang.Object r8 = r6.value     // Catch: java.lang.Throwable -> L92
            java.lang.Object r9 = libcore.reflect.AnnotationMember.NO_VALUE     // Catch: java.lang.Throwable -> L92
            if (r8 == r9) goto L8e
            return r2
        L8e:
            int r5 = r5 + 1
            goto L4f
        L92:
            r0 = move-exception
            return r2
        L94:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: libcore.reflect.AnnotationFactory.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int hash = 0;
        for (AnnotationMember element : this.elements) {
            hash += element.hashCode();
        }
        return hash;
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append('@');
        result.append(this.klazz.getName());
        result.append('(');
        for (int i = 0; i < this.elements.length; i++) {
            if (i != 0) {
                result.append(", ");
            }
            result.append(this.elements[i]);
        }
        result.append(')');
        return result.toString();
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        String name = method.getName();
        Class<?>[] parameterTypes = method.getParameterTypes();
        int i = 0;
        if (parameterTypes.length == 0) {
            if ("annotationType".equals(name)) {
                return this.klazz;
            }
            if ("toString".equals(name)) {
                return toString();
            }
            if ("hashCode".equals(name)) {
                return Integer.valueOf(hashCode());
            }
            AnnotationMember element = null;
            AnnotationMember[] annotationMemberArr = this.elements;
            int length = annotationMemberArr.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                AnnotationMember el = annotationMemberArr[i];
                if (!name.equals(el.name)) {
                    i++;
                } else {
                    element = el;
                    break;
                }
            }
            if (element == null || !method.equals(element.definingMethod)) {
                throw new IllegalArgumentException(method.toString());
            }
            Object value = element.validateValue();
            if (value == null) {
                throw new IncompleteAnnotationException(this.klazz, name);
            }
            return value;
        }
        if (parameterTypes.length == 1 && parameterTypes[0] == Object.class && "equals".equals(name)) {
            return Boolean.valueOf(equals(args[0]));
        }
        throw new IllegalArgumentException("Invalid method for annotation type: " + method);
    }
}

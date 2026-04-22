package libcore.reflect;

import dalvik.bytecode.Opcodes;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.annotation.AnnotationTypeMismatchException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.w3c.dom.traversal.NodeFilter;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class AnnotationMember implements Serializable {
    protected static final char ARRAY = '[';
    protected static final char ERROR = '!';
    protected static final Object NO_VALUE = DefaultValues.NO_VALUE;
    protected static final char OTHER = '*';
    protected transient Method definingMethod;
    protected transient Class<?> elementType;
    protected final String name;
    protected final char tag;
    protected final Object value;

    private enum DefaultValues {
        NO_VALUE
    }

    public AnnotationMember(String name, Object val) {
        this.name = name;
        Object obj = val == null ? NO_VALUE : val;
        this.value = obj;
        if (obj instanceof Throwable) {
            this.tag = ERROR;
        } else if (obj.getClass().isArray()) {
            this.tag = ARRAY;
        } else {
            this.tag = OTHER;
        }
    }

    public AnnotationMember(String name, Object val, Class type, Method m) {
        this(name, val);
        this.definingMethod = m;
        if (type == Integer.TYPE) {
            this.elementType = Integer.class;
            return;
        }
        if (type == Boolean.TYPE) {
            this.elementType = Boolean.class;
            return;
        }
        if (type == Character.TYPE) {
            this.elementType = Character.class;
            return;
        }
        if (type == Float.TYPE) {
            this.elementType = Float.class;
            return;
        }
        if (type == Double.TYPE) {
            this.elementType = Double.class;
            return;
        }
        if (type == Long.TYPE) {
            this.elementType = Long.class;
            return;
        }
        if (type == Short.TYPE) {
            this.elementType = Short.class;
        } else if (type == Byte.TYPE) {
            this.elementType = Byte.class;
        } else {
            this.elementType = type;
        }
    }

    protected AnnotationMember setDefinition(AnnotationMember copy) {
        this.definingMethod = copy.definingMethod;
        this.elementType = copy.elementType;
        return this;
    }

    public String toString() {
        if (this.tag == '[') {
            StringBuilder sb = new StringBuilder(80);
            sb.append(this.name).append("=[");
            int len = Array.getLength(this.value);
            for (int i = 0; i < len; i++) {
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(Array.get(this.value, i));
            }
            return sb.append("]").toString();
        }
        return this.name + "=" + this.value;
    }

    public boolean equals(Object obj) {
        char c;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AnnotationMember) {
            AnnotationMember that = (AnnotationMember) obj;
            if (this.name.equals(that.name) && (c = this.tag) == that.tag) {
                if (c == '[') {
                    return equalArrayValue(that.value);
                }
                if (c == '!') {
                    return false;
                }
                return this.value.equals(that.value);
            }
        }
        return false;
    }

    public boolean equalArrayValue(Object otherValue) {
        Object obj = this.value;
        if ((obj instanceof Object[]) && (otherValue instanceof Object[])) {
            return Arrays.equals((Object[]) obj, (Object[]) otherValue);
        }
        Class<?> cls = obj.getClass();
        if (cls != otherValue.getClass()) {
            return false;
        }
        if (cls == int[].class) {
            return Arrays.equals((int[]) this.value, (int[]) otherValue);
        }
        if (cls == byte[].class) {
            return Arrays.equals((byte[]) this.value, (byte[]) otherValue);
        }
        if (cls == short[].class) {
            return Arrays.equals((short[]) this.value, (short[]) otherValue);
        }
        if (cls == long[].class) {
            return Arrays.equals((long[]) this.value, (long[]) otherValue);
        }
        if (cls == char[].class) {
            return Arrays.equals((char[]) this.value, (char[]) otherValue);
        }
        if (cls == boolean[].class) {
            return Arrays.equals((boolean[]) this.value, (boolean[]) otherValue);
        }
        if (cls == float[].class) {
            return Arrays.equals((float[]) this.value, (float[]) otherValue);
        }
        if (cls == double[].class) {
            return Arrays.equals((double[]) this.value, (double[]) otherValue);
        }
        return false;
    }

    public int hashCode() {
        int hash = this.name.hashCode() * Opcodes.OP_NEG_FLOAT;
        if (this.tag == '[') {
            Class<?> cls = this.value.getClass();
            if (cls == int[].class) {
                return Arrays.hashCode((int[]) this.value) ^ hash;
            }
            if (cls == byte[].class) {
                return Arrays.hashCode((byte[]) this.value) ^ hash;
            }
            if (cls == short[].class) {
                return Arrays.hashCode((short[]) this.value) ^ hash;
            }
            if (cls == long[].class) {
                return Arrays.hashCode((long[]) this.value) ^ hash;
            }
            if (cls == char[].class) {
                return Arrays.hashCode((char[]) this.value) ^ hash;
            }
            if (cls == boolean[].class) {
                return Arrays.hashCode((boolean[]) this.value) ^ hash;
            }
            if (cls == float[].class) {
                return Arrays.hashCode((float[]) this.value) ^ hash;
            }
            if (cls == double[].class) {
                return Arrays.hashCode((double[]) this.value) ^ hash;
            }
            return Arrays.hashCode((Object[]) this.value) ^ hash;
        }
        return this.value.hashCode() ^ hash;
    }

    public void rethrowError() throws Throwable {
        if (this.tag == '!') {
            Object obj = this.value;
            if (obj instanceof TypeNotPresentException) {
                TypeNotPresentException tnpe = (TypeNotPresentException) obj;
                throw new TypeNotPresentException(tnpe.typeName(), tnpe.getCause());
            }
            if (obj instanceof EnumConstantNotPresentException) {
                EnumConstantNotPresentException ecnpe = (EnumConstantNotPresentException) obj;
                throw new EnumConstantNotPresentException(ecnpe.enumType(), ecnpe.constantName());
            }
            if (obj instanceof ArrayStoreException) {
                ArrayStoreException ase = (ArrayStoreException) obj;
                throw new ArrayStoreException(ase.getMessage());
            }
            Throwable error = (Throwable) obj;
            StackTraceElement[] ste = error.getStackTrace();
            ByteArrayOutputStream bos = new ByteArrayOutputStream(ste == null ? NodeFilter.SHOW_DOCUMENT_TYPE : (ste.length + 1) * 80);
            ObjectOutputStream oos = new ObjectOutputStream(bos);
            oos.writeObject(error);
            oos.flush();
            oos.close();
            ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
            ObjectInputStream ois = new ObjectInputStream(bis);
            Throwable error2 = (Throwable) ois.readObject();
            ois.close();
            throw error2;
        }
    }

    public Object validateValue() throws Throwable {
        if (this.tag == '!') {
            rethrowError();
        }
        Object obj = this.value;
        if (obj == NO_VALUE) {
            return null;
        }
        if (this.elementType == obj.getClass() || this.elementType.isInstance(this.value)) {
            return copyValue();
        }
        throw new AnnotationTypeMismatchException(this.definingMethod, this.value.getClass().getName());
    }

    public Object copyValue() throws Throwable {
        if (this.tag != '[' || Array.getLength(this.value) == 0) {
            return this.value;
        }
        Class<?> cls = this.value.getClass();
        if (cls == int[].class) {
            return ((int[]) this.value).clone();
        }
        if (cls == byte[].class) {
            return ((byte[]) this.value).clone();
        }
        if (cls == short[].class) {
            return ((short[]) this.value).clone();
        }
        if (cls == long[].class) {
            return ((long[]) this.value).clone();
        }
        if (cls == char[].class) {
            return ((char[]) this.value).clone();
        }
        if (cls == boolean[].class) {
            return ((boolean[]) this.value).clone();
        }
        if (cls == float[].class) {
            return ((float[]) this.value).clone();
        }
        if (cls == double[].class) {
            return ((double[]) this.value).clone();
        }
        return ((Object[]) this.value).clone();
    }
}

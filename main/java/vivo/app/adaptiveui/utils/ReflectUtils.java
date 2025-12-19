package vivo.app.adaptiveui.utils;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import vivo.app.adaptiveui.config.DebugConfig;

/* loaded from: classes5.dex */
public class ReflectUtils {
    private Object[] mArgs;
    private final Class<?> mClass;
    private Field mField;
    private Method mMethod;
    private final Object mObject;

    private ReflectUtils(Class<?> cls) {
        this(cls, null);
    }

    private ReflectUtils(Class<?> cls, Object object) {
        this.mClass = cls;
        this.mObject = object;
    }

    public static ReflectUtils setClass(Class<?> cls) {
        if (cls != null) {
            return new ReflectUtils(cls);
        }
        throw new IllegalArgumentException("class name must not be null !");
    }

    public static ReflectUtils setClass(Object object) {
        if (object != null) {
            return new ReflectUtils(object.getClass(), object);
        }
        throw new IllegalArgumentException("object must not be null !");
    }

    public static ReflectUtils setClass(String className) {
        Class<?> cls = getClassForName(className, null);
        return setClass(cls);
    }

    public static ReflectUtils setClass(String className, ClassLoader loader) {
        Class<?> cls = getClassForName(className, loader);
        return setClass(cls);
    }

    public ReflectUtils setMethod(String methodName, Class<?>... methodArg) {
        this.mMethod = getMethodByName(this.mClass, methodName, methodArg);
        return this;
    }

    public ReflectUtils setArgs(Object... args) {
        this.mArgs = args;
        return this;
    }

    public ReflectUtils setField(String fieldName) {
        this.mField = getFieldByName(this.mClass, fieldName);
        return this;
    }

    public <T> T invokeMethod() throws SecurityException {
        setAccessible(this.mMethod);
        try {
            if (this.mMethod != null) {
                return (T) this.mMethod.invoke(this.mObject, this.mArgs);
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException e) {
            DebugConfig.debugUtilsTrace("invokeMethod: " + e.toString());
            return null;
        }
    }

    public <T> T get() {
        try {
            if (this.mField != null) {
                return (T) this.mField.get(this.mObject);
            }
            return null;
        } catch (IllegalAccessException e) {
            DebugConfig.debugUtilsTrace("getField: " + e.toString());
            return null;
        }
    }

    public ReflectUtils set(Object object) throws IllegalAccessException, IllegalArgumentException {
        try {
            if (this.mField != null) {
                this.mField.set(this.mObject, object);
            }
        } catch (IllegalAccessException exception) {
            DebugConfig.debugUtilsTrace("setField: " + exception.toString());
        }
        return this;
    }

    public static int getInt(Object object, String fieldName) {
        try {
            return ((Integer) setClass(object).setField(fieldName).get()).intValue();
        } catch (Exception exception) {
            DebugConfig.debugUtilsTrace("getInt: " + exception.getMessage());
            return -1;
        }
    }

    private static <T extends AccessibleObject> T setAccessible(T object) throws SecurityException {
        if (object == null) {
            return null;
        }
        if (object instanceof Member) {
            Member member = (Member) object;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return object;
            }
        }
        if (!object.isAccessible()) {
            object.setAccessible(true);
        }
        return object;
    }

    private static Class<?> getClassForName(String className, ClassLoader loader) {
        if (loader != null) {
            try {
                return loader.loadClass(className);
            } catch (ClassNotFoundException exception) {
                DebugConfig.debugUtilsTrace(exception.toString());
            }
        }
        try {
            return Class.forName(className);
        } catch (ClassNotFoundException exception2) {
            DebugConfig.debugUtilsTrace(exception2.toString());
            return null;
        }
    }

    private static Field getFieldByName(Class<?> cls, String fieldName) {
        try {
            return (Field) setAccessible(cls.getField(fieldName));
        } catch (NoSuchFieldException e) {
            for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                try {
                    return (Field) setAccessible(superclass.getDeclaredField(fieldName));
                } catch (NoSuchFieldException e2) {
                }
            }
            DebugConfig.debugUtilsTrace("no field named " + fieldName);
            return null;
        }
    }

    private static Method getMethodByName(Class<?> cls, String methodName, Class<?>... methodArg) {
        try {
            return cls.getMethod(methodName, methodArg);
        } catch (NoSuchMethodException e) {
            for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                try {
                    return superclass.getDeclaredMethod(methodName, methodArg);
                } catch (NoSuchMethodException e2) {
                }
            }
            DebugConfig.debugUtilsTrace("no method named " + methodName);
            return null;
        }
    }
}

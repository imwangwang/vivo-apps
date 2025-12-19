package android.hardware.camera2.vivo_ext;

import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class ReflectUtil {
    private ReflectUtil() {
    }

    public static Object invoke(String className, Object instance, String methodName, Object... params) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        if (className == null || className.equals("")) {
            throw new IllegalArgumentException("className null");
        }
        if (methodName == null || methodName.equals("")) {
            throw new IllegalArgumentException("methodName null");
        }
        try {
            Class<?> c = Class.forName(className);
            if (params != null) {
                int plength = params.length;
                Class[] paramsTypes = new Class[plength];
                for (int i = 0; i < plength; i++) {
                    paramsTypes[i] = params[i].getClass();
                }
                Method method = c.getDeclaredMethod(methodName, paramsTypes);
                method.setAccessible(true);
                return method.invoke(instance, params);
            }
            Method method2 = c.getDeclaredMethod(methodName, new Class[0]);
            method2.setAccessible(true);
            return method2.invoke(instance, new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Object invokeMethod(Object instance, Method m, Object... params) {
        if (m == null) {
            throw new IllegalArgumentException("method null");
        }
        m.setAccessible(true);
        try {
            return m.invoke(instance, params);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Method getMethod(String className, String methodName, Class... paramsType) throws ClassNotFoundException {
        if (className == null || className.equals("")) {
            throw new IllegalArgumentException("className null");
        }
        if (methodName == null || methodName.equals("")) {
            throw new IllegalArgumentException("methodName null");
        }
        try {
            Class<?> c = Class.forName(className);
            return c.getDeclaredMethod(methodName, paramsType);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Method getMethod(Class<?> clazz, String methodName, Class... parameterTypes) throws NoSuchMethodException, SecurityException {
        try {
            Method e = clazz.getDeclaredMethod(methodName, parameterTypes);
            e.setAccessible(true);
            return e;
        } catch (NoSuchMethodException e2) {
            return null;
        }
    }
}

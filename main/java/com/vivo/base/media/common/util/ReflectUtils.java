package com.vivo.base.media.common.util;

import android.content.Context;
import android.media.MediaMetrics;
import android.util.AndroidRuntimeException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes5.dex */
public class ReflectUtils {
    public static Class getClass(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            Logger.e("ReflectUtils", str + "is not found!");
            return null;
        }
    }

    public static Class<?> getClassListByPackage(String str) {
        return Package.getPackage(str).getClass();
    }

    public static Method getDeclaredMethodAll(Object obj, String str, Class<?>... clsArr) {
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                return superclass.getDeclaredMethod(str, clsArr);
            } catch (Exception e) {
                Logger.i("ReflectUtils", e.toString());
            }
        }
        return null;
    }

    public static Field getField(Object obj, String str) {
        try {
            return obj.getClass().getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Logger.e("ReflectUtils", "Error=" + e);
            return null;
        }
    }

    public static Field getFieldAll(Object obj, String str) {
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                return superclass.getDeclaredField(str);
            } catch (Exception e) {
            }
        }
        return null;
    }

    public static Object getFieldValue(Object obj, String str) throws Exception {
        return obj.getClass().getField(str).get(obj);
    }

    public static Object getFieldValueAll(Object obj, String str) throws Exception {
        Field fieldAll = getFieldAll(obj, str);
        if (fieldAll == null) {
            return null;
        }
        fieldAll.setAccessible(true);
        return fieldAll.get(obj);
    }

    public static Object getItemInArray(Object obj, int i) {
        return Array.get(obj, i);
    }

    public static Method getMethod(String str, String str2) throws SecurityException {
        Class cls = getClass(str);
        if (cls != null) {
            try {
                for (Method method : cls.getDeclaredMethods()) {
                    if (str2 != null && str2.equals(method.getName())) {
                        return method;
                    }
                }
            } catch (Exception e) {
                Logger.e("ReflectUtils", "Error: " + e);
            }
        }
        return null;
    }

    public static Object getStaticField(String str, String str2) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(str);
            return cls.getField(str2).get(cls);
        } catch (Exception e) {
            Logger.e("ReflectUtils", "Ref exception" + e.toString());
            return null;
        }
    }

    public static int getVivoDimenValue(Context context, String str) {
        return context.getResources().getIdentifier(str, "dimen", MediaMetrics.VivoAnchorName.VIVO);
    }

    public static int getVivoDrawableValue(Context context, String str) {
        return context.getResources().getIdentifier(str, "drawable", MediaMetrics.VivoAnchorName.VIVO);
    }

    public static int getVivoStyleableFieldId(String str) {
        try {
            for (Class<?> cls : Class.forName("com.vivo.internal.R").getClasses()) {
                if (cls.getSimpleName().equals("styleable")) {
                    for (Field field : cls.getFields()) {
                        if (field.getName().equals(str)) {
                            return ((Integer) field.get(null)).intValue();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e("ReflectUtils", "Error=" + th);
        }
        return 0;
    }

    public static int[] getVivoStyleableIntArray(String str) {
        try {
            for (Field field : Class.forName("com.vivo.internal.R$styleable").getFields()) {
                if (field.getName().equals(str)) {
                    return (int[]) field.get(null);
                }
            }
        } catch (Throwable th) {
            Logger.e("ReflectUtils", "Error=" + th);
        }
        return null;
    }

    public static Object invokeMethod(Object obj, String str, Object... objArr) throws NoSuchMethodException, SecurityException {
        try {
            Class<?> cls = obj.getClass();
            Class<?>[] clsArr = new Class[objArr.length];
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                if (objArr[i].getClass() == Integer.class) {
                    clsArr[i] = Integer.TYPE;
                } else if (objArr[i].getClass() == Float.class) {
                    clsArr[i] = Float.TYPE;
                } else if (objArr[i].getClass() == Double.class) {
                    clsArr[i] = Double.TYPE;
                } else {
                    clsArr[i] = objArr[i].getClass();
                }
            }
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(obj, objArr);
        } catch (Exception e) {
            Logger.e("ReflectUtils", "invokeMethod" + e.toString());
            return null;
        }
    }

    public static Object invokeMethodAll(Object obj, String str, Object... objArr) throws Exception {
        Class<?>[] clsArr = new Class[objArr.length];
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (objArr[i].getClass() == Integer.class) {
                clsArr[i] = Integer.TYPE;
            } else if (objArr[i].getClass() == Float.class) {
                clsArr[i] = Float.TYPE;
            } else if (objArr[i].getClass() == Double.class) {
                clsArr[i] = Double.TYPE;
            } else {
                clsArr[i] = objArr[i].getClass();
            }
        }
        Method declaredMethod = null;
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                declaredMethod = superclass.getDeclaredMethod(str, clsArr);
            } catch (Exception e) {
                Logger.e("ReflectUtils", "Error=" + e);
            }
            if (declaredMethod != null) {
                break;
            }
        }
        if (declaredMethod == null) {
            throw new AndroidRuntimeException("can not find method: " + str);
        }
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(obj, objArr);
    }

    public static Object invokeStaticMethod(String str, String str2, Object... objArr) throws Exception {
        Class<?> cls = Class.forName(str);
        Class<?>[] clsArr = new Class[objArr.length];
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            clsArr[i] = objArr[i].getClass();
        }
        Method method = cls.getMethod(str2, clsArr);
        method.setAccessible(true);
        return method.invoke(null, objArr);
    }

    public static boolean isInstance(Object obj, Class<?> cls) {
        return cls.isInstance(obj);
    }

    public static Object newInstance(String str, Object[] objArr) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        return newInstance(str, objArr, null);
    }

    public static void setFieldValue(Object obj, String str, Object obj2) throws Exception {
        Field declaredField = obj.getClass().getDeclaredField(str);
        declaredField.setAccessible(true);
        declaredField.set(obj, obj2);
    }

    public static void setFieldValueAll(Object obj, String str, Object obj2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Field fieldAll = getFieldAll(obj, str);
        if (fieldAll != null) {
            fieldAll.setAccessible(true);
            try {
                fieldAll.set(obj, obj2);
            } catch (IllegalAccessException | IllegalArgumentException e) {
                Logger.e("ReflectUtils", "Error=" + e);
            }
        }
    }

    public static void setStaticField(Class cls, String str, Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            cls.getField(str).set(null, obj);
        } catch (Exception e) {
            Logger.e("ReflectUtils", "Ref exception" + e.toString());
            Logger.e("ReflectUtils", "getStaticField", e);
        }
    }

    public static Object newInstance(String str, Object[] objArr, Class<?>[] clsArr) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Constructor<?> constructor;
        Class<?> cls = Class.forName(str);
        if (objArr == null) {
            return cls.newInstance();
        }
        if (clsArr == null) {
            Class<?>[] clsArr2 = new Class[objArr.length];
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                clsArr2[i] = objArr[i].getClass();
            }
            constructor = cls.getConstructor(clsArr2);
        } else {
            constructor = cls.getConstructor(clsArr);
        }
        return constructor.newInstance(objArr);
    }

    public static Object getStaticField(Class cls, String str) {
        try {
            return cls.getField(str).get(cls);
        } catch (Exception e) {
            Logger.e("ReflectUtils", "Ref exception" + e.toString());
            Logger.e("ReflectUtils", "getStaticField", e);
            return null;
        }
    }

    public static Object invokeMethod(String str, Object obj, String str2, Object... objArr) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        if (str != null && !str.equals("")) {
            if (str2 != null && !str2.equals("")) {
                try {
                    Class<?> cls = Class.forName(str);
                    if (objArr != null) {
                        int length = objArr.length;
                        Class<?>[] clsArr = new Class[length];
                        for (int i = 0; i < length; i++) {
                            clsArr[i] = objArr[i].getClass();
                        }
                        Method declaredMethod = cls.getDeclaredMethod(str2, clsArr);
                        declaredMethod.setAccessible(true);
                        return declaredMethod.invoke(obj, objArr);
                    }
                    Method declaredMethod2 = cls.getDeclaredMethod(str2, null);
                    declaredMethod2.setAccessible(true);
                    return declaredMethod2.invoke(obj, null);
                } catch (Exception e) {
                    Logger.e("ReflectUtils", "invokeMethod " + e);
                    return null;
                }
            }
            throw new IllegalArgumentException("methodName不能为空");
        }
        throw new IllegalArgumentException("className 不能为空");
    }

    public static Object invokeMethodAll(Object obj, String str, Class<?>[] clsArr, Object[] objArr) throws Exception {
        Method declaredMethod = null;
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                declaredMethod = superclass.getDeclaredMethod(str, clsArr);
            } catch (Exception e) {
                Logger.e("ReflectUtils", "Error=" + e);
            }
            if (declaredMethod != null) {
                break;
            }
        }
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(obj, objArr);
        }
        throw new AndroidRuntimeException("can not find method: " + str);
    }

    public static Object invokeMethod(String str, String str2, Object... objArr) throws SecurityException {
        Class cls = getClass(str);
        Method method = getMethod(str, str2);
        if (method == null) {
            return null;
        }
        try {
            return method.invoke(cls, objArr);
        } catch (Exception e) {
            Logger.e("ReflectUtils", "invokeMethod " + e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object invokeMethod(java.lang.Object r5, java.lang.String r6) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            java.lang.String r0 = "ReflectUtils"
            java.lang.Class r1 = r5.getClass()
            r2 = 0
            java.lang.reflect.Method r6 = r1.getDeclaredMethod(r6, r2)     // Catch: java.lang.Exception -> L12
            r1 = 1
            r6.setAccessible(r1)     // Catch: java.lang.Exception -> L10
            goto L26
        L10:
            r1 = move-exception
            goto L14
        L12:
            r1 = move-exception
            r6 = r2
        L14:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Error="
            r3.<init>(r4)
            java.lang.StringBuilder r1 = r3.append(r1)
            java.lang.String r1 = r1.toString()
            com.vivo.base.media.common.util.Logger.e(r0, r1)
        L26:
            if (r6 == 0) goto L41
            java.lang.Object r2 = r6.invoke(r5, r2)     // Catch: java.lang.Exception -> L2d
            goto L42
        L2d:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "invokeMethod "
            r6.<init>(r1)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r5 = r5.toString()
            com.vivo.base.media.common.util.Logger.e(r0, r5)
            return r2
        L41:
        L42:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.base.media.common.util.ReflectUtils.invokeMethod(java.lang.Object, java.lang.String):java.lang.Object");
    }

    public static Object invokeMethod(Object obj, String str, Class<?>[] clsArr, Object[] objArr) throws Exception {
        Method declaredMethodAll = getDeclaredMethodAll(obj, str, clsArr);
        if (declaredMethodAll != null) {
            declaredMethodAll.setAccessible(true);
            try {
                return declaredMethodAll.invoke(obj, objArr);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                Logger.i("ReflectUtils", e.toString());
                return null;
            }
        }
        throw new AndroidRuntimeException("method: " + str + " is not exist!");
    }

    public static Object invokeMethod(Method method, Object obj, Object... objArr) {
        if (method != null && obj != null) {
            try {
                return method.invoke(obj, objArr);
            } catch (IllegalAccessException | InvocationTargetException e) {
                Logger.i("ReflectUtils", e.toString());
            }
        }
        return null;
    }
}

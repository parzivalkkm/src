// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Util.java

package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.SerializerFactory;
import com.esotericsoftware.kryo.serializers.ClosureSerializer;
import com.esotericsoftware.kryo.serializers.FieldSerializer;
import com.esotericsoftware.minlog.Log;
import java.lang.reflect.*;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package com.esotericsoftware.kryo.util:
//            Generics

public class Util
{

    public Util()
    {
    }

    public static boolean isClassAvailable(String className)
    {
        try
        {
            Class.forName(className);
            return true;
        }
        catch(Exception ex)
        {
            Log.debug("kryo", (new StringBuilder()).append("Class not available: ").append(className).toString());
        }
        return false;
    }

    public static Class getWrapperClass(Class type)
    {
        if(type == Integer.TYPE)
            return java/lang/Integer;
        if(type == Float.TYPE)
            return java/lang/Float;
        if(type == Boolean.TYPE)
            return java/lang/Boolean;
        if(type == Byte.TYPE)
            return java/lang/Byte;
        if(type == Long.TYPE)
            return java/lang/Long;
        if(type == Character.TYPE)
            return java/lang/Character;
        if(type == Double.TYPE)
            return java/lang/Double;
        if(type == Short.TYPE)
            return java/lang/Short;
        else
            return type;
    }

    public static Class getPrimitiveClass(Class type)
    {
        if(type == java/lang/Integer)
            return Integer.TYPE;
        if(type == java/lang/Float)
            return Float.TYPE;
        if(type == java/lang/Boolean)
            return Boolean.TYPE;
        if(type == java/lang/Byte)
            return Byte.TYPE;
        if(type == java/lang/Long)
            return Long.TYPE;
        if(type == java/lang/Character)
            return Character.TYPE;
        if(type == java/lang/Double)
            return Double.TYPE;
        if(type == java/lang/Short)
            return Short.TYPE;
        if(type == java/lang/Void)
            return Void.TYPE;
        else
            return type;
    }

    public static boolean isWrapperClass(Class type)
    {
        return type == java/lang/Integer || type == java/lang/Float || type == java/lang/Boolean || type == java/lang/Byte || type == java/lang/Long || type == java/lang/Character || type == java/lang/Double || type == java/lang/Short;
    }

    public static boolean isEnum(Class type)
    {
        return java/lang/Enum.isAssignableFrom(type) && type != java/lang/Enum;
    }

    public static void log(String message, Object object, int position)
    {
        if(object == null)
        {
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append(message).append(": null").append(pos(position)).toString());
            return;
        }
        Class type = object.getClass();
        if(type.isPrimitive() || isWrapperClass(type) || type == java/lang/String)
        {
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append(message).append(": ").append(string(object)).append(pos(position)).toString());
        } else
        {
            Log.debug("kryo", (new StringBuilder()).append(message).append(": ").append(string(object)).append(pos(position)).toString());
        }
    }

    public static String pos(int position)
    {
        return position != -1 ? (new StringBuilder()).append(" [").append(position).append("]").toString() : "";
    }

    public static String string(Object object)
    {
        if(object == null)
            return "null";
        Class type = object.getClass();
        if(type.isArray())
            return className(type);
        String className = Log.TRACE ? className(type) : type.getSimpleName();
        try
        {
            if(type.getMethod("toString", new Class[0]).getDeclaringClass() == java/lang/Object)
                return className;
        }
        catch(Exception exception) { }
        try
        {
            String value = (new StringBuilder()).append(String.valueOf(object)).append(" (").append(className).append(")").toString();
            return value.length() <= 97 ? value : (new StringBuilder()).append(value.substring(0, 97)).append("...").toString();
        }
        catch(Throwable ex)
        {
            return (new StringBuilder()).append(className).append(" (toString exception: ").append(ex).append(")").toString();
        }
    }

    public static String className(Class type)
    {
        if(type == null)
            return "null";
        if(type.isArray())
        {
            Class elementClass = getElementClass(type);
            StringBuilder buffer = new StringBuilder(16);
            int i = 0;
            for(int n = getDimensionCount(type); i < n; i++)
                buffer.append("[]");

            return (new StringBuilder()).append(className(elementClass)).append(buffer).toString();
        }
        if(type.isPrimitive() || type == java/lang/Object || type == java/lang/Boolean || type == java/lang/Byte || type == java/lang/Character || type == java/lang/Short || type == java/lang/Integer || type == java/lang/Long || type == java/lang/Float || type == java/lang/Double || type == java/lang/String)
            return type.getSimpleName();
        else
            return type.getName();
    }

    public static String classNames(Class types[])
    {
        StringBuilder buffer = new StringBuilder(32);
        int i = 0;
        for(int n = types.length; i < n; i++)
        {
            if(i > 0)
                buffer.append(", ");
            buffer.append(className(types[i]));
        }

        return buffer.toString();
    }

    public static String canonicalName(Class type)
    {
        if(type == null)
        {
            return "null";
        } else
        {
            String canonicalName = type.getCanonicalName();
            return canonicalName == null ? className(type) : canonicalName;
        }
    }

    public static String simpleName(Type type)
    {
        if(type instanceof Class)
            return ((Class)type).getSimpleName();
        else
            return type.toString();
    }

    public static String simpleName(Class type, Generics.GenericType genericType)
    {
        StringBuilder buffer = new StringBuilder(32);
        buffer.append((type.isArray() ? getElementClass(type) : type).getSimpleName());
        if(genericType.arguments != null)
        {
            buffer.append('<');
            int i = 0;
            for(int n = genericType.arguments.length; i < n; i++)
            {
                if(i > 0)
                    buffer.append(", ");
                buffer.append(genericType.arguments[i].toString());
            }

            buffer.append('>');
        }
        if(type.isArray())
        {
            int i = 0;
            for(int n = getDimensionCount(type); i < n; i++)
                buffer.append("[]");

        }
        return buffer.toString();
    }

    public static int getDimensionCount(Class arrayClass)
    {
        int depth = 0;
        for(Class nextClass = arrayClass.getComponentType(); nextClass != null; nextClass = nextClass.getComponentType())
            depth++;

        return depth;
    }

    public static Class getElementClass(Class arrayClass)
    {
        Class elementClass;
        for(elementClass = arrayClass; elementClass.getComponentType() != null; elementClass = elementClass.getComponentType());
        return elementClass;
    }

    public static boolean isAssignableTo(Class from, Class to)
    {
        if(to == java/lang/Object)
            return true;
        if(to.isAssignableFrom(from))
            return true;
        if(from.isPrimitive())
            return isPrimitiveWrapperOf(to, from) || to.isAssignableFrom(getPrimitiveWrapper(from));
        if(to.isPrimitive())
            return isPrimitiveWrapperOf(from, to);
        if(from == com/esotericsoftware/kryo/serializers/ClosureSerializer$Closure)
            return to.isInterface();
        else
            return false;
    }

    private static boolean isPrimitiveWrapperOf(Class targetClass, Class primitive)
    {
        return getPrimitiveWrapper(primitive) == targetClass;
    }

    private static Class getPrimitiveWrapper(Class primitive)
    {
        if(!primitive.isPrimitive())
            throw new IllegalArgumentException("Argument has to be primitive type");
        else
            return (Class)primitiveWrappers.get(primitive);
    }

    public static boolean isAscii(String value)
    {
        int i = 0;
        for(int n = value.length(); i < n; i++)
            if(value.charAt(i) > '\177')
                return false;

        return true;
    }

    public static SerializerFactory newFactory(Class factoryClass, Class serializerClass)
    {
        if(serializerClass != null)
            try
            {
                return (SerializerFactory)factoryClass.getConstructor(new Class[] {
                    java/lang/Class
                }).newInstance(new Object[] {
                    serializerClass
                });
            }
            catch(NoSuchMethodException nosuchmethodexception) { }
        return (SerializerFactory)factoryClass.newInstance();
        Exception ex;
        ex;
        if(serializerClass == null)
            throw new IllegalArgumentException((new StringBuilder()).append("Unable to create serializer factory: ").append(factoryClass.getName()).toString(), ex);
        else
            throw new IllegalArgumentException((new StringBuilder()).append("Unable to create serializer factory \"").append(factoryClass.getName()).append("\" for serializer class: ").append(className(serializerClass)).toString(), ex);
    }

    public static final boolean isAndroid = "Dalvik".equals(System.getProperty("java.vm.name"));
    public static final boolean unsafe;
    public static final int maxArraySize = 0x7ffffff7;
    private static final Map primitiveWrappers;

    static 
    {
        boolean found = false;
        if("false".equals(System.getProperty("kryo.unsafe")))
        {
            if(Log.TRACE)
                Log.trace("kryo", "Unsafe is disabled.");
        } else
        {
            try
            {
                found = Class.forName("com.esotericsoftware.kryo.unsafe.UnsafeUtil", true, com/esotericsoftware/kryo/serializers/FieldSerializer.getClassLoader()).getField("unsafe").get(null) != null;
            }
            catch(Throwable ex)
            {
                if(Log.TRACE)
                    Log.trace("kryo", "Unsafe is unavailable.", ex);
            }
        }
        unsafe = found;
        primitiveWrappers = new HashMap();
        primitiveWrappers.put(Boolean.TYPE, java/lang/Boolean);
        primitiveWrappers.put(Byte.TYPE, java/lang/Byte);
        primitiveWrappers.put(Character.TYPE, java/lang/Character);
        primitiveWrappers.put(Double.TYPE, java/lang/Double);
        primitiveWrappers.put(Float.TYPE, java/lang/Float);
        primitiveWrappers.put(Integer.TYPE, java/lang/Integer);
        primitiveWrappers.put(Long.TYPE, java/lang/Long);
        primitiveWrappers.put(Short.TYPE, java/lang/Short);
    }
}

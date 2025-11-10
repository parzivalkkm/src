// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Method.java

package org.objectweb.asm.commons;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import org.objectweb.asm.Type;

public class Method
{

    public Method(String name, String descriptor)
    {
        this.name = name;
        this.descriptor = descriptor;
    }

    public Method(String name, Type returnType, Type argumentTypes[])
    {
        this(name, Type.getMethodDescriptor(returnType, argumentTypes));
    }

    public static Method getMethod(java.lang.reflect.Method method)
    {
        return new Method(method.getName(), Type.getMethodDescriptor(method));
    }

    public static Method getMethod(Constructor constructor)
    {
        return new Method("<init>", Type.getConstructorDescriptor(constructor));
    }

    public static Method getMethod(String method)
    {
        return getMethod(method, false);
    }

    public static Method getMethod(String method, boolean defaultPackage)
    {
        int spaceIndex = method.indexOf(' ');
        int currentArgumentStartIndex = method.indexOf('(', spaceIndex) + 1;
        int endIndex = method.indexOf(')', currentArgumentStartIndex);
        if(spaceIndex == -1 || currentArgumentStartIndex == 0 || endIndex == -1)
            throw new IllegalArgumentException();
        String returnType = method.substring(0, spaceIndex);
        String methodName = method.substring(spaceIndex + 1, currentArgumentStartIndex - 1).trim();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('(');
        int currentArgumentEndIndex;
        do
        {
            currentArgumentEndIndex = method.indexOf(',', currentArgumentStartIndex);
            String argumentDescriptor;
            if(currentArgumentEndIndex == -1)
            {
                argumentDescriptor = getDescriptorInternal(method.substring(currentArgumentStartIndex, endIndex).trim(), defaultPackage);
            } else
            {
                argumentDescriptor = getDescriptorInternal(method.substring(currentArgumentStartIndex, currentArgumentEndIndex).trim(), defaultPackage);
                currentArgumentStartIndex = currentArgumentEndIndex + 1;
            }
            stringBuilder.append(argumentDescriptor);
        } while(currentArgumentEndIndex != -1);
        stringBuilder.append(')').append(getDescriptorInternal(returnType, defaultPackage));
        return new Method(methodName, stringBuilder.toString());
    }

    private static String getDescriptorInternal(String type, boolean defaultPackage)
    {
        if("".equals(type))
            return type;
        StringBuilder stringBuilder = new StringBuilder();
        for(int arrayBracketsIndex = 0; (arrayBracketsIndex = type.indexOf("[]", arrayBracketsIndex) + 1) > 0;)
            stringBuilder.append('[');

        String elementType = type.substring(0, type.length() - stringBuilder.length() * 2);
        String descriptor = (String)PRIMITIVE_TYPE_DESCRIPTORS.get(elementType);
        if(descriptor != null)
        {
            stringBuilder.append(descriptor);
        } else
        {
            stringBuilder.append('L');
            if(elementType.indexOf('.') < 0)
            {
                if(!defaultPackage)
                    stringBuilder.append("java/lang/");
                stringBuilder.append(elementType);
            } else
            {
                stringBuilder.append(elementType.replace('.', '/'));
            }
            stringBuilder.append(';');
        }
        return stringBuilder.toString();
    }

    public String getName()
    {
        return name;
    }

    public String getDescriptor()
    {
        return descriptor;
    }

    public Type getReturnType()
    {
        return Type.getReturnType(descriptor);
    }

    public Type[] getArgumentTypes()
    {
        return Type.getArgumentTypes(descriptor);
    }

    public String toString()
    {
        return (new StringBuilder()).append(name).append(descriptor).toString();
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof Method))
        {
            return false;
        } else
        {
            Method otherMethod = (Method)other;
            return name.equals(otherMethod.name) && descriptor.equals(otherMethod.descriptor);
        }
    }

    public int hashCode()
    {
        return name.hashCode() ^ descriptor.hashCode();
    }

    private final String name;
    private final String descriptor;
    private static final Map PRIMITIVE_TYPE_DESCRIPTORS;

    static 
    {
        HashMap descriptors = new HashMap();
        descriptors.put("void", "V");
        descriptors.put("byte", "B");
        descriptors.put("char", "C");
        descriptors.put("double", "D");
        descriptors.put("float", "F");
        descriptors.put("int", "I");
        descriptors.put("long", "J");
        descriptors.put("short", "S");
        descriptors.put("boolean", "Z");
        PRIMITIVE_TYPE_DESCRIPTORS = descriptors;
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectionUtils.java

package org.jf.dexlib2.analysis.reflection.util;

import com.google.common.collect.ImmutableBiMap;

public class ReflectionUtils
{

    public ReflectionUtils()
    {
    }

    public static String javaToDexName(String javaName)
    {
        if(javaName.charAt(0) == '[')
            return javaName.replace('.', '/');
        if(primitiveMap.containsKey(javaName))
            return (String)primitiveMap.get(javaName);
        else
            return (new StringBuilder()).append('L').append(javaName.replace('.', '/')).append(';').toString();
    }

    public static String dexToJavaName(String dexName)
    {
        if(dexName.charAt(0) == '[')
            return dexName.replace('/', '.');
        if(primitiveMap.inverse().containsKey(dexName))
            return (String)primitiveMap.inverse().get(dexName);
        else
            return dexName.replace('/', '.').substring(1, dexName.length() - 2);
    }

    private static ImmutableBiMap primitiveMap = ImmutableBiMap.builder().put("boolean", "Z").put("int", "I").put("long", "J").put("double", "D").put("void", "V").put("float", "F").put("char", "C").put("short", "S").put("byte", "B").build();

}

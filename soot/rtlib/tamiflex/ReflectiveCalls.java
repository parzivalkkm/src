// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectiveCalls.java

package soot.rtlib.tamiflex;

import java.lang.reflect.*;
import java.util.HashSet;
import java.util.Set;

// Referenced classes of package soot.rtlib.tamiflex:
//            UnexpectedReflectiveCall, SootSig

public class ReflectiveCalls
{

    public ReflectiveCalls()
    {
    }

    public static void knownClassForName(int contextId, String className)
    {
        if(!classForName.contains((new StringBuilder()).append(contextId).append(className).toString()))
            UnexpectedReflectiveCall.classForName(className);
    }

    public static void knownClassNewInstance(int contextId, Class c)
    {
        if(!classNewInstance.contains((new StringBuilder()).append(contextId).append(c.getName()).toString()))
            UnexpectedReflectiveCall.classNewInstance(c);
    }

    public static void knownConstructorNewInstance(int contextId, Constructor c)
    {
        if(!constructorNewInstance.contains((new StringBuilder()).append(contextId).append(SootSig.sootSignature(c)).toString()))
            UnexpectedReflectiveCall.constructorNewInstance(c);
    }

    public static void knownMethodInvoke(int contextId, Object o, Method m)
    {
        if(!methodInvoke.contains((new StringBuilder()).append(contextId).append(SootSig.sootSignature(o, m)).toString()))
            UnexpectedReflectiveCall.methodInvoke(o, m);
    }

    public static void knownFieldSet(int contextId, Object o, Field f)
    {
        if(!fieldSet.contains((new StringBuilder()).append(contextId).append(SootSig.sootSignature(f)).toString()))
            UnexpectedReflectiveCall.fieldSet(o, f);
    }

    public static void knownFieldGet(int contextId, Object o, Field f)
    {
        if(!fieldGet.contains((new StringBuilder()).append(contextId).append(SootSig.sootSignature(f)).toString()))
            UnexpectedReflectiveCall.fieldGet(o, f);
    }

    private static final Set classForName = new HashSet();
    private static final Set classNewInstance = new HashSet();
    private static final Set constructorNewInstance = new HashSet();
    private static final Set methodInvoke = new HashSet();
    private static final Set fieldSet = new HashSet();
    private static final Set fieldGet = new HashSet();

}

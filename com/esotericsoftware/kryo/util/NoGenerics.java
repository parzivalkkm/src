// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoGenerics.java

package com.esotericsoftware.kryo.util;

import java.lang.reflect.TypeVariable;

// Referenced classes of package com.esotericsoftware.kryo.util:
//            Generics

public final class NoGenerics
    implements Generics
{

    private NoGenerics()
    {
    }

    public void pushGenericType(Generics.GenericType generictype)
    {
    }

    public void popGenericType()
    {
    }

    public Generics.GenericType[] nextGenericTypes()
    {
        return null;
    }

    public Class nextGenericClass()
    {
        return null;
    }

    public int pushTypeVariables(Generics.GenericsHierarchy hierarchy, Generics.GenericType args[])
    {
        return 0;
    }

    public void popTypeVariables(int i)
    {
    }

    public Class resolveTypeVariable(TypeVariable typeVariable)
    {
        return null;
    }

    public int getGenericTypesSize()
    {
        return 0;
    }

    public static final Generics INSTANCE = new NoGenerics();

}

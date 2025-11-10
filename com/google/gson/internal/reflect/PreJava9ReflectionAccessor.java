// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PreJava9ReflectionAccessor.java

package com.google.gson.internal.reflect;

import java.lang.reflect.AccessibleObject;

// Referenced classes of package com.google.gson.internal.reflect:
//            ReflectionAccessor

final class PreJava9ReflectionAccessor extends ReflectionAccessor
{

    PreJava9ReflectionAccessor()
    {
    }

    public void makeAccessible(AccessibleObject ao)
    {
        ao.setAccessible(true);
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectionAccessor.java

package com.google.gson.internal.reflect;

import com.google.gson.internal.JavaVersion;
import java.lang.reflect.AccessibleObject;

// Referenced classes of package com.google.gson.internal.reflect:
//            PreJava9ReflectionAccessor, UnsafeReflectionAccessor

public abstract class ReflectionAccessor
{

    public ReflectionAccessor()
    {
    }

    public abstract void makeAccessible(AccessibleObject accessibleobject);

    public static ReflectionAccessor getInstance()
    {
        return instance;
    }

    private static final ReflectionAccessor instance = JavaVersion.getMajorJavaVersion() >= 9 ? new UnsafeReflectionAccessor() : new PreJava9ReflectionAccessor();

}

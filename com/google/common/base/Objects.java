// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Objects.java

package com.google.common.base;

import java.util.Arrays;

// Referenced classes of package com.google.common.base:
//            ExtraObjectsMethodsForWeb

public final class Objects extends ExtraObjectsMethodsForWeb
{

    private Objects()
    {
    }

    public static boolean equal(Object a, Object b)
    {
        return a == b || a != null && a.equals(b);
    }

    public static transient int hashCode(Object objects[])
    {
        return Arrays.hashCode(objects);
    }
}

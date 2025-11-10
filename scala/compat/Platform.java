// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Platform.scala

package scala.compat;


// Referenced classes of package scala.compat:
//            Platform$

public final class Platform
{

    public static String defaultCharsetName()
    {
        return Platform$.MODULE$.defaultCharsetName();
    }

    public static void collectGarbage()
    {
        Platform$.MODULE$.collectGarbage();
    }

    public static long currentTime()
    {
        return Platform$.MODULE$.currentTime();
    }

    public static String EOL()
    {
        return Platform$.MODULE$.EOL();
    }

    public static Class getClassForName(String s)
    {
        return Platform$.MODULE$.getClassForName(s);
    }

    public static void arrayclear(int ai[])
    {
        Platform$.MODULE$.arrayclear(ai);
    }

    public static Object createArray(Class class1, int i)
    {
        return Platform$.MODULE$.createArray(class1, i);
    }

    public static void arraycopy(Object obj, int i, Object obj1, int j, int k)
    {
        Platform$.MODULE$.arraycopy(obj, i, obj1, j, k);
    }
}

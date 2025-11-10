// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Platform.scala

package scala.compat;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import scala.util.Properties$;

public final class Platform$
{

    public void arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
    {
        System.arraycopy(src, srcPos, dest, destPos, length);
    }

    public Object createArray(Class elemClass, int length)
    {
        return Array.newInstance(elemClass, length);
    }

    public void arrayclear(int arr[])
    {
        Arrays.fill(arr, 0);
    }

    public Class getClassForName(String name)
    {
        return Class.forName(name);
    }

    public String EOL()
    {
        return EOL;
    }

    public long currentTime()
    {
        return System.currentTimeMillis();
    }

    public void collectGarbage()
    {
        System.gc();
    }

    public String defaultCharsetName()
    {
        return Charset.defaultCharset().name();
    }

    private Platform$()
    {
        EOL = Properties$.MODULE$.lineSeparator();
    }

    public static final Platform$ MODULE$ = this;
    private final String EOL;

    static 
    {
        new Platform$();
    }
}

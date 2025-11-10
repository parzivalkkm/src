// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoAutoStartUtil.java

package ch.qos.logback.core.joran.spi;


// Referenced classes of package ch.qos.logback.core.joran.spi:
//            NoAutoStart

public class NoAutoStartUtil
{

    public NoAutoStartUtil()
    {
    }

    public static boolean notMarkedWithNoAutoStart(Object o)
    {
        if(o == null)
        {
            return false;
        } else
        {
            Class clazz = o.getClass();
            NoAutoStart a = (NoAutoStart)clazz.getAnnotation(ch/qos/logback/core/joran/spi/NoAutoStart);
            return a == null;
        }
    }
}

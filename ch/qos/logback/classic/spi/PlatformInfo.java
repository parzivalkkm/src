// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlatformInfo.java

package ch.qos.logback.classic.spi;


public class PlatformInfo
{

    public PlatformInfo()
    {
    }

    public static boolean hasJMXObjectName()
    {
        if(hasJMXObjectName == -1)
            try
            {
                Class.forName("javax.management.ObjectName");
                hasJMXObjectName = 1;
            }
            catch(Throwable e)
            {
                hasJMXObjectName = 0;
            }
        return hasJMXObjectName == 1;
    }

    private static final int UNINITIALIZED = -1;
    private static int hasJMXObjectName = -1;

}

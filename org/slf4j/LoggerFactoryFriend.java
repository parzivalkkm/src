// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoggerFactoryFriend.java

package org.slf4j;


// Referenced classes of package org.slf4j:
//            LoggerFactory

public class LoggerFactoryFriend
{

    public LoggerFactoryFriend()
    {
    }

    public static void reset()
    {
        LoggerFactory.reset();
    }

    public static void setDetectLoggerNameMismatch(boolean enabled)
    {
        LoggerFactory.DETECT_LOGGER_NAME_MISMATCH = enabled;
    }
}

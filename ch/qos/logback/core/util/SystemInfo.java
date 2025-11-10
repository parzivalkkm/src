// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SystemInfo.java

package ch.qos.logback.core.util;


// Referenced classes of package ch.qos.logback.core.util:
//            OptionHelper

public class SystemInfo
{

    public SystemInfo()
    {
    }

    public static String getJavaVendor()
    {
        return OptionHelper.getSystemProperty("java.vendor", null);
    }
}

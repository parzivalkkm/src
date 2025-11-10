// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoStatus.java

package ch.qos.logback.core.status;


// Referenced classes of package ch.qos.logback.core.status:
//            StatusBase, Status

public class InfoStatus extends StatusBase
{

    public InfoStatus(String msg, Object origin)
    {
        super(0, msg, origin);
    }

    public InfoStatus(String msg, Object origin, Throwable t)
    {
        super(0, msg, origin, t);
    }
}

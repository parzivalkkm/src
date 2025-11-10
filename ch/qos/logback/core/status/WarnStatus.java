// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WarnStatus.java

package ch.qos.logback.core.status;


// Referenced classes of package ch.qos.logback.core.status:
//            StatusBase, Status

public class WarnStatus extends StatusBase
{

    public WarnStatus(String msg, Object origin)
    {
        super(1, msg, origin);
    }

    public WarnStatus(String msg, Object origin, Throwable t)
    {
        super(1, msg, origin, t);
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ErrorStatus.java

package ch.qos.logback.core.status;


// Referenced classes of package ch.qos.logback.core.status:
//            StatusBase, Status

public class ErrorStatus extends StatusBase
{

    public ErrorStatus(String msg, Object origin)
    {
        super(2, msg, origin);
    }

    public ErrorStatus(String msg, Object origin, Throwable t)
    {
        super(2, msg, origin, t);
    }
}

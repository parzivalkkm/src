// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OnErrorConsoleStatusListener.java

package ch.qos.logback.core.status;

import java.io.PrintStream;

// Referenced classes of package ch.qos.logback.core.status:
//            OnPrintStreamStatusListenerBase

public class OnErrorConsoleStatusListener extends OnPrintStreamStatusListenerBase
{

    public OnErrorConsoleStatusListener()
    {
    }

    protected PrintStream getPrintStream()
    {
        return System.err;
    }
}

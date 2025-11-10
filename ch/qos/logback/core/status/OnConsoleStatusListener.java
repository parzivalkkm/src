// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OnConsoleStatusListener.java

package ch.qos.logback.core.status;

import java.io.PrintStream;

// Referenced classes of package ch.qos.logback.core.status:
//            OnPrintStreamStatusListenerBase

public class OnConsoleStatusListener extends OnPrintStreamStatusListenerBase
{

    public OnConsoleStatusListener()
    {
    }

    protected PrintStream getPrintStream()
    {
        return System.out;
    }
}

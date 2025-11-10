// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrintStreamLogTarget.java

package org.jfree.util;

import java.io.PrintStream;
import java.io.Serializable;

// Referenced classes of package org.jfree.util:
//            LogTarget

public class PrintStreamLogTarget
    implements LogTarget, Serializable
{

    public PrintStreamLogTarget()
    {
        this(System.out);
    }

    public PrintStreamLogTarget(PrintStream printStream)
    {
        if(printStream == null)
        {
            throw new NullPointerException();
        } else
        {
            this.printStream = printStream;
            return;
        }
    }

    public void log(int level, Object message)
    {
        if(level > 3)
            level = 3;
        printStream.print(LEVELS[level]);
        printStream.println(message);
        if(level < 3)
            System.out.flush();
    }

    public void log(int level, Object message, Exception e)
    {
        if(level > 3)
            level = 3;
        printStream.print(LEVELS[level]);
        printStream.println(message);
        e.printStackTrace(printStream);
        if(level < 3)
            System.out.flush();
    }

    private static final long serialVersionUID = 0x5a5a2bd48fe24370L;
    private PrintStream printStream;
}

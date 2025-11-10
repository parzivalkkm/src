// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FPSLogger.scala

package org.graphstream.ui.util;

import java.io.PrintStream;
import scala.LowPriorityImplicits;
import scala.Predef$;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.compat.Platform$;
import scala.runtime.BoxesRunTime;

public class FPSLogger
{

    public String fileName()
    {
        return fileName;
    }

    public long T1()
    {
        return T1;
    }

    public void T1_$eq(long x$1)
    {
        T1 = x$1;
    }

    public long T2()
    {
        return T2;
    }

    public void T2_$eq(long x$1)
    {
        T2 = x$1;
    }

    public PrintStream out()
    {
        return out;
    }

    public void out_$eq(PrintStream x$1)
    {
        out = x$1;
    }

    public void beginFrame()
    {
        T1_$eq(Platform$.MODULE$.currentTime());
    }

    public void endFrame()
    {
        T2_$eq(Platform$.MODULE$.currentTime());
        if(out() == null)
        {
            out_$eq(new PrintStream(fileName()));
            out().println("# Each line is a frame.");
            out().println("# 1 FPS instantaneous frame per second");
            out().println("# 2 Time in milliseconds of the frame");
        }
        long time = T2() - T1();
        double fps = 1000D / (double)time;
        out().println((new StringOps(Predef$.MODULE$.augmentString("%.2f   %d"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToDouble(fps), BoxesRunTime.boxToLong(time)
        })))));
    }

    public void close()
    {
        if(out() != null)
        {
            out().flush();
            out().close();
            Object _tmp = null;
            out_$eq(null);
        }
    }

    public FPSLogger(String fileName)
    {
        this.fileName = fileName;
        super();
        T1 = 0L;
        T2 = 0L;
        Object _tmp = null;
        out = null;
    }

    private final String fileName;
    private long T1;
    private long T2;
    private PrintStream out;
}

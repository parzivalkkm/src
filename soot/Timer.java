// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Timer.java

package soot;

import java.util.Iterator;
import java.util.List;
import soot.options.Options;

// Referenced classes of package soot:
//            G

public class Timer
{

    public Timer(String name)
    {
        this.name = name;
        duration = 0L;
    }

    public Timer()
    {
        this("unnamed");
    }

    static void doGarbageCollecting()
    {
        G g = G.v();
        if(g.Timer_isGarbageCollecting || !Options.v().subtract_gc() || g.Timer_count++ % 4 != 0)
            return;
        g.Timer_isGarbageCollecting = true;
        g.Timer_forcedGarbageCollectionTimer.start();
        Timer t;
        for(Iterator iterator = g.Timer_outstandingTimers.iterator(); iterator.hasNext(); t.end())
            t = (Timer)iterator.next();

        System.gc();
        Timer t;
        for(Iterator iterator1 = g.Timer_outstandingTimers.iterator(); iterator1.hasNext(); t.start())
            t = (Timer)iterator1.next();

        g.Timer_forcedGarbageCollectionTimer.end();
        g.Timer_isGarbageCollecting = false;
    }

    public void start()
    {
        doGarbageCollecting();
        startTime = System.nanoTime();
        if(hasStarted)
            throw new RuntimeException((new StringBuilder()).append("timer ").append(name).append(" has already been started!").toString());
        hasStarted = true;
        if(!G.v().Timer_isGarbageCollecting)
            synchronized(G.v().Timer_outstandingTimers)
            {
                G.v().Timer_outstandingTimers.add(this);
            }
    }

    public String toString()
    {
        return name;
    }

    public void end()
    {
        if(!hasStarted)
            throw new RuntimeException((new StringBuilder()).append("timer ").append(name).append(" has not been started!").toString());
        hasStarted = false;
        duration += System.nanoTime() - startTime;
        if(!G.v().Timer_isGarbageCollecting)
            synchronized(G.v().Timer_outstandingTimers)
            {
                G.v().Timer_outstandingTimers.remove(this);
            }
    }

    public long getTime()
    {
        return duration / 0xf4240L;
    }

    private long duration;
    private long startTime;
    private boolean hasStarted;
    private String name;
}

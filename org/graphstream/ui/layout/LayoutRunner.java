// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LayoutRunner.java

package org.graphstream.ui.layout;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.graphstream.graph.Graph;
import org.graphstream.stream.ProxyPipe;
import org.graphstream.stream.Source;
import org.graphstream.stream.thread.ThreadProxyPipe;

// Referenced classes of package org.graphstream.ui.layout:
//            Layout

public class LayoutRunner extends Thread
{

    public LayoutRunner(Source source, Layout layout)
    {
        this(source, layout, true);
    }

    public LayoutRunner(Source source, Layout layout, boolean start)
    {
        this.layout = null;
        pumpPipe = null;
        loop = true;
        longNap = 80L;
        shortNap = 10L;
        this.layout = layout;
        pumpPipe = new ThreadProxyPipe();
        pumpPipe.addSink(layout);
        if(start)
            start();
        pumpPipe.init(source);
    }

    public LayoutRunner(Graph graph, Layout layout, boolean start, boolean replay)
    {
        this.layout = null;
        pumpPipe = null;
        loop = true;
        longNap = 80L;
        shortNap = 10L;
        this.layout = layout;
        pumpPipe = new ThreadProxyPipe();
        pumpPipe.addSink(layout);
        if(start)
            start();
        pumpPipe.init(graph, replay);
    }

    public ProxyPipe newLayoutPipe()
    {
        ThreadProxyPipe tpp = new ThreadProxyPipe();
        tpp.init(layout);
        return tpp;
    }

    public void run()
    {
        String layoutName = layout.getLayoutAlgorithmName();
        while(loop) 
        {
            double limit = layout.getStabilizationLimit();
            pumpPipe.pump();
            if(limit > 0.0D)
            {
                if(layout.getStabilization() > limit)
                {
                    nap(longNap);
                } else
                {
                    layout.compute();
                    nap(shortNap);
                }
            } else
            {
                layout.compute();
                nap(shortNap);
            }
        }
        logger.info(String.format("Layout '%s' process stopped.", new Object[] {
            layoutName
        }));
    }

    public void release()
    {
        pumpPipe.unregisterFromSource();
        pumpPipe.removeSink(layout);
        pumpPipe = null;
        loop = false;
        if(Thread.currentThread() != this)
            try
            {
                join();
            }
            catch(Exception e)
            {
                logger.log(Level.WARNING, "Unable to stop/release layout.", e);
            }
        layout = null;
    }

    protected void nap(long ms)
    {
        try
        {
            Thread.sleep(ms);
        }
        catch(Exception e) { }
    }

    public void setNaps(long longNap, long shortNap)
    {
        this.longNap = longNap;
        this.shortNap = shortNap;
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/ui/layout/LayoutRunner.getSimpleName());
    protected Layout layout;
    protected ThreadProxyPipe pumpPipe;
    protected boolean loop;
    protected long longNap;
    protected long shortNap;

}

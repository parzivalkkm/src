// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedRegionFlowPair.java

package soot.jimple.toolkits.thread.synchronization;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            CriticalSection

class SynchronizedRegionFlowPair
{

    SynchronizedRegionFlowPair(CriticalSection tn, boolean inside)
    {
        this.tn = tn;
        this.inside = inside;
    }

    SynchronizedRegionFlowPair(SynchronizedRegionFlowPair tfp)
    {
        tn = tfp.tn;
        inside = tfp.inside;
    }

    public void copy(SynchronizedRegionFlowPair tfp)
    {
        tfp.tn = tn;
        tfp.inside = inside;
    }

    public SynchronizedRegionFlowPair clone()
    {
        return new SynchronizedRegionFlowPair(tn, inside);
    }

    public boolean equals(Object other)
    {
        if(other instanceof SynchronizedRegionFlowPair)
        {
            SynchronizedRegionFlowPair tfp = (SynchronizedRegionFlowPair)other;
            if(tn.IDNum == tfp.tn.IDNum)
                return true;
        }
        return false;
    }

    public String toString()
    {
        return (new StringBuilder()).append("[").append(inside ? "in," : "out,").append(tn.toString()).append("]").toString();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/thread/synchronization/SynchronizedRegionFlowPair);
    public CriticalSection tn;
    public boolean inside;

}

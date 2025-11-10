// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeadlockAvoidanceEdge.java

package soot.jimple.toolkits.thread.synchronization;

import soot.SootClass;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            NewStaticLock

public class DeadlockAvoidanceEdge extends NewStaticLock
{

    public DeadlockAvoidanceEdge(SootClass sc)
    {
        super(sc);
    }

    public Object clone()
    {
        return new DeadlockAvoidanceEdge(sc);
    }

    public boolean equals(Object c)
    {
        if(c instanceof DeadlockAvoidanceEdge)
            return ((DeadlockAvoidanceEdge)c).idnum == idnum;
        else
            return false;
    }

    public String toString()
    {
        return (new StringBuilder()).append("dae<").append(sc.toString()).append(">").toString();
    }
}

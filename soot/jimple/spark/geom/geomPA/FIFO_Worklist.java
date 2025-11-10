// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FIFO_Worklist.java

package soot.jimple.spark.geom.geomPA;

import java.util.Deque;
import java.util.LinkedList;

// Referenced classes of package soot.jimple.spark.geom.geomPA:
//            IVarAbstraction, IWorklist

public class FIFO_Worklist
    implements IWorklist
{

    public FIFO_Worklist()
    {
        Q = null;
    }

    public void initialize(int size)
    {
        Q = new LinkedList();
    }

    public boolean has_job()
    {
        return Q.size() != 0;
    }

    public IVarAbstraction next()
    {
        IVarAbstraction t = (IVarAbstraction)Q.getFirst();
        Q.removeFirst();
        t.Qpos = 0;
        return t;
    }

    public void push(IVarAbstraction pv)
    {
        if(pv.Qpos == 0)
        {
            Q.addLast(pv);
            pv.Qpos = 1;
        }
    }

    public int size()
    {
        return Q.size();
    }

    public void clear()
    {
        Q = null;
    }

    Deque Q;
}

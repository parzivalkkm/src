// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PostDominatorAnalysis.java

package soot.toolkits.graph;

import java.util.Iterator;
import java.util.List;
import soot.Unit;
import soot.jimple.Stmt;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.toolkits.graph:
//            UnitGraph

/**
 * @deprecated Class PostDominatorAnalysis is deprecated
 */

public class PostDominatorAnalysis extends BackwardFlowAnalysis
{

    public PostDominatorAnalysis(UnitGraph g)
    {
        super(g);
        this.g = g;
        initAllNodes();
        doAnalysis();
    }

    private void initAllNodes()
    {
        allNodes = new ArraySparseSet();
        for(Iterator it = g.iterator(); it.hasNext(); allNodes.add(it.next()));
    }

    protected void merge(FlowSet in1, FlowSet in2, FlowSet out)
    {
        in1.intersection(in2, out);
    }

    protected void copy(FlowSet source, FlowSet dest)
    {
        source.copy(dest);
    }

    protected void flowThrough(FlowSet in, Unit s, FlowSet out)
    {
        if(isUnitEndNode(s))
        {
            out.clear();
            out.add(s);
        } else
        {
            FlowSet next;
            for(Iterator succsIt = g.getSuccsOf(s).iterator(); succsIt.hasNext(); in.intersection(next, in))
            {
                Unit succ = (Unit)succsIt.next();
                next = (FlowSet)getFlowBefore(succ);
            }

            out.intersection(in, out);
            out.add(s);
        }
    }

    private boolean isUnitEndNode(Unit s)
    {
        return g.getTails().contains(s);
    }

    protected FlowSet entryInitialFlow()
    {
        FlowSet fs = new ArraySparseSet();
        List tails = g.getTails();
        fs.add(tails.get(0));
        return fs;
    }

    protected FlowSet newInitialFlow()
    {
        return allNodes.clone();
    }

    public boolean postDominates(Stmt s, Stmt t)
    {
        return ((FlowSet)getFlowBefore(t)).contains(s);
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((FlowSet)obj, (Unit)obj1, (FlowSet)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((FlowSet)obj, (FlowSet)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((FlowSet)obj, (FlowSet)obj1, (FlowSet)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    private UnitGraph g;
    private FlowSet allNodes;
}

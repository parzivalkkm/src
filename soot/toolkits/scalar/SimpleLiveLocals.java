// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleLiveLocals.java

package soot.toolkits.scalar;

import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.graph.DirectedBodyGraph;

// Referenced classes of package soot.toolkits.scalar:
//            FlowSet, LiveLocals, FlowAnalysis, BackwardFlowAnalysis, 
//            ArraySparseSet

public class SimpleLiveLocals
    implements LiveLocals
{
    private static class Analysis extends BackwardFlowAnalysis
    {

        protected FlowSet newInitialFlow()
        {
            return new ArraySparseSet();
        }

        protected void flowThrough(FlowSet in, Unit unit, FlowSet out)
        {
            in.copy(out);
            Iterator iterator = unit.getDefBoxes().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                ValueBox box = (ValueBox)iterator.next();
                soot.Value v = box.getValue();
                if(v instanceof Local)
                    out.remove((Local)v);
            } while(true);
            iterator = unit.getUseBoxes().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                ValueBox box = (ValueBox)iterator.next();
                soot.Value v = box.getValue();
                if(v instanceof Local)
                    out.add((Local)v);
            } while(true);
        }

        protected void mergeInto(Unit succNode, FlowSet inout, FlowSet in)
        {
            inout.union(in);
        }

        protected void merge(FlowSet in1, FlowSet in2, FlowSet out)
        {
            in1.union(in2, out);
        }

        protected void copy(FlowSet source, FlowSet dest)
        {
            source.copy(dest);
        }

        protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
        {
            flowThrough((FlowSet)obj, (Unit)obj1, (FlowSet)obj2);
        }

        protected volatile void mergeInto(Object obj, Object obj1, Object obj2)
        {
            mergeInto((Unit)obj, (FlowSet)obj1, (FlowSet)obj2);
        }

        protected volatile void copy(Object obj, Object obj1)
        {
            copy((FlowSet)obj, (FlowSet)obj1);
        }

        protected volatile void merge(Object obj, Object obj1, Object obj2)
        {
            merge((FlowSet)obj, (FlowSet)obj1, (FlowSet)obj2);
        }

        protected volatile Object newInitialFlow()
        {
            return newInitialFlow();
        }

        Analysis(DirectedBodyGraph g)
        {
            super(g);
        }
    }


    public SimpleLiveLocals(DirectedBodyGraph graph)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(graph.getBody().getMethod().getName()).append("]     Constructing SimpleLiveLocals...").toString());
        if(Options.v().time())
            Timers.v().liveTimer.start();
        analysis = new Analysis(graph);
        if(Options.v().time())
            Timers.v().liveAnalysisTimer.start();
        analysis.doAnalysis();
        if(Options.v().time())
        {
            Timers.v().liveAnalysisTimer.end();
            Timers.v().liveTimer.end();
        }
    }

    public List getLiveLocalsAfter(Unit s)
    {
        return ((FlowSet)analysis.getFlowAfter(s)).toList();
    }

    public List getLiveLocalsBefore(Unit s)
    {
        return ((FlowSet)analysis.getFlowBefore(s)).toList();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/scalar/SimpleLiveLocals);
    private final FlowAnalysis analysis;

}

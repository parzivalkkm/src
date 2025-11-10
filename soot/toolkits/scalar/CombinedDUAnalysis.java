// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CombinedDUAnalysis.java

package soot.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.graph.UnitGraph;
import soot.util.*;

// Referenced classes of package soot.toolkits.scalar:
//            BackwardFlowAnalysis, FlowSet, UnitValueBoxPair, ArraySparseSet, 
//            CombinedAnalysis

public class CombinedDUAnalysis extends BackwardFlowAnalysis
    implements CombinedAnalysis
{

    public List getDefsOfAt(Local l, Unit s)
    {
        Cons cons = new Cons(l, s);
        List ret = (List)defsOfAt.get(cons);
        if(ret == null)
            defsOfAt.put(cons, ret = new ArrayList());
        return ret;
    }

    public List getDefsOf(Local l)
    {
        throw new RuntimeException("Not implemented");
    }

    public List getUsesOf(Unit u)
    {
        List ret = (List)usesOf.get(u);
        if(ret == null)
        {
            Local def = (Local)unitToLocalDefed.get(u);
            if(def == null)
            {
                usesOf.put(u, ret = Collections.emptyList());
            } else
            {
                usesOf.put(u, ret = new ArrayList());
                Iterator iterator = ((FlowSet)getFlowAfter(u)).iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    ValueBox vb = (ValueBox)iterator.next();
                    if(vb.getValue() == def)
                        ret.add(new UnitValueBoxPair((Unit)useBoxToUnit.get(vb), vb));
                } while(true);
            }
        }
        return ret;
    }

    public List getLiveLocalsBefore(Unit u)
    {
        List ret = (List)liveLocalsBefore.get(u);
        if(ret == null)
        {
            HashSet hs = new HashSet();
            ValueBox vb;
            for(Iterator iterator = ((FlowSet)getFlowBefore(u)).iterator(); iterator.hasNext(); hs.add((Local)vb.getValue()))
                vb = (ValueBox)iterator.next();

            liveLocalsBefore.put(u, ret = new ArrayList(hs));
        }
        return ret;
    }

    public List getLiveLocalsAfter(Unit u)
    {
        List ret = (List)liveLocalsAfter.get(u);
        if(ret == null)
        {
            HashSet hs = new HashSet();
            ValueBox vb;
            for(Iterator iterator = ((FlowSet)getFlowAfter(u)).iterator(); iterator.hasNext(); hs.add((Local)vb.getValue()))
                vb = (ValueBox)iterator.next();

            liveLocalsAfter.put(u, ret = new ArrayList(hs));
        }
        return ret;
    }

    public CombinedDUAnalysis(UnitGraph graph)
    {
        super(graph);
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(graph.getBody().getMethod().getName()).append("]     Constructing CombinedDUAnalysis...").toString());
        Unit u;
        ArraySparseSet localUseBoxes;
label0:
        for(Iterator iterator = graph.iterator(); iterator.hasNext(); unitToLocalUseBoxes.put(u, localUseBoxes))
        {
            u = (Unit)iterator.next();
            List defs = localsInBoxes(u.getDefBoxes());
            switch(defs.size())
            {
            default:
                throw new RuntimeException((new StringBuilder()).append("Locals defed in ").append(u).append(": ").append(defs.size()).toString());

            case 1: // '\001'
                unitToLocalDefed.put(u, (Local)defs.get(0));
                // fall through

            case 0: // '\0'
                localUseBoxes = new ArraySparseSet();
                break;
            }
            Iterator iterator3 = u.getUseBoxes().iterator();
            do
            {
                if(!iterator3.hasNext())
                    continue label0;
                ValueBox vb = (ValueBox)iterator3.next();
                Value v = vb.getValue();
                if(v instanceof Local)
                {
                    localUseBoxes.add(vb);
                    if(useBoxToUnit.containsKey(vb))
                        throw new RuntimeException((new StringBuilder()).append("Aliased ValueBox ").append(vb).append(" in Unit ").append(u).toString());
                    useBoxToUnit.put(vb, u);
                    localToUseBoxes.put(v, vb);
                }
            } while(true);
        }

        doAnalysis();
        for(Iterator iterator1 = graph.iterator(); iterator1.hasNext();)
        {
            Unit defUnit = (Unit)iterator1.next();
            Local localDefed = (Local)unitToLocalDefed.get(defUnit);
            if(localDefed != null)
            {
                Iterator iterator2 = ((FlowSet)getFlowAfter(defUnit)).iterator();
                while(iterator2.hasNext()) 
                {
                    ValueBox vb = (ValueBox)iterator2.next();
                    if(vb.getValue() == localDefed)
                    {
                        Unit useUnit = (Unit)useBoxToUnit.get(vb);
                        getDefsOfAt(localDefed, useUnit).add(defUnit);
                    }
                }
            }
        }

        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(graph.getBody().getMethod().getName()).append("]     Finished CombinedDUAnalysis...").toString());
    }

    private List localsInBoxes(List boxes)
    {
        List ret = new ArrayList();
        Iterator iterator = boxes.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ValueBox vb = (ValueBox)iterator.next();
            Value v = vb.getValue();
            if(v instanceof Local)
                ret.add(v);
        } while(true);
        return ret;
    }

    protected void merge(FlowSet inout, FlowSet in)
    {
        inout.union(in);
    }

    protected void merge(FlowSet in1, FlowSet in2, FlowSet out)
    {
        in1.union(in2, out);
    }

    protected void flowThrough(FlowSet out, Unit u, FlowSet in)
    {
        Local def = (Local)unitToLocalDefed.get(u);
        out.copy(in);
        if(def != null)
        {
            Collection boxesDefed = localToUseBoxes.get(def);
            Iterator iterator = in.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                ValueBox vb = (ValueBox)iterator.next();
                if(boxesDefed.contains(vb))
                    in.remove(vb);
            } while(true);
        }
        in.union((FlowSet)unitToLocalUseBoxes.get(u));
    }

    protected FlowSet entryInitialFlow()
    {
        return new ArraySparseSet();
    }

    protected FlowSet newInitialFlow()
    {
        return new ArraySparseSet();
    }

    protected void copy(FlowSet source, FlowSet dest)
    {
        source.copy(dest);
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

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/scalar/CombinedDUAnalysis);
    private final Map defsOfAt = new HashMap();
    private final Map usesOf = new HashMap();
    private final Map liveLocalsBefore = new HashMap();
    private final Map liveLocalsAfter = new HashMap();
    private final Map useBoxToUnit = new HashMap();
    private final Map unitToLocalDefed = new HashMap();
    private final Map unitToLocalUseBoxes = new HashMap();
    private final MultiMap localToUseBoxes = new HashMultiMap();

}

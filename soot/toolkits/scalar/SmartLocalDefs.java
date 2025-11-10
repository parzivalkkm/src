// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmartLocalDefs.java

package soot.toolkits.scalar;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.graph.ExceptionalUnitGraph;
import soot.toolkits.graph.UnitGraph;
import soot.util.Cons;
import soot.util.LocalBitSetPacker;

// Referenced classes of package soot.toolkits.scalar:
//            LocalDefs, LiveLocals, ForwardFlowAnalysisExtended

public class SmartLocalDefs
    implements LocalDefs
{
    class LocalDefsAnalysis extends ForwardFlowAnalysisExtended
    {

        protected void mergeInto(Unit succNode, Set inout, Set in)
        {
            inout.addAll(in);
        }

        protected void merge(Set in1, Set in2, Set out)
        {
            throw new RuntimeException("should never be called");
        }

        protected void flowThrough(Set in, Unit u, Unit succ, Set out)
        {
            out.clear();
            BitSet liveLocals = (BitSet)liveLocalsAfter.get(u);
            Local l = localDef(u);
            if(l == null)
            {
                Iterator iterator = in.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Unit inU = (Unit)iterator.next();
                    if(liveLocals.get(localDef(inU).getNumber()))
                        out.add(inU);
                } while(true);
            } else
            {
                Set allDefUnits = defsOf(l);
                boolean isExceptionalTarget = false;
                if(graph instanceof ExceptionalUnitGraph)
                {
                    Iterator iterator1 = ((ExceptionalUnitGraph)graph).getExceptionDests(u).iterator();
                    do
                    {
                        if(!iterator1.hasNext())
                            break;
                        soot.toolkits.graph.ExceptionalUnitGraph.ExceptionDest ed = (soot.toolkits.graph.ExceptionalUnitGraph.ExceptionDest)iterator1.next();
                        if(ed.getTrap() != null && ed.getTrap().getHandlerUnit() == succ)
                            isExceptionalTarget = true;
                    } while(true);
                }
                Iterator iterator2 = in.iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    Unit inU = (Unit)iterator2.next();
                    if(liveLocals.get(localDef(inU).getNumber()) && (isExceptionalTarget || !allDefUnits.contains(inU)))
                        out.add(inU);
                } while(true);
                if(!$assertionsDisabled && !isExceptionalTarget && out.removeAll(allDefUnits))
                    throw new AssertionError();
                if(liveLocals.get(l.getNumber()) && !isExceptionalTarget)
                    out.add(u);
            }
        }

        protected void copy(Set sourceSet, Set destSet)
        {
            destSet.clear();
            destSet.addAll(sourceSet);
        }

        protected Set newInitialFlow()
        {
            return new HashSet();
        }

        protected Set entryInitialFlow()
        {
            return new HashSet();
        }

        protected volatile void flowThrough(Object obj, Object obj1, Object obj2, Object obj3)
        {
            flowThrough((Set)obj, (Unit)obj1, (Unit)obj2, (Set)obj3);
        }

        protected volatile void mergeInto(Object obj, Object obj1, Object obj2)
        {
            mergeInto((Unit)obj, (Set)obj1, (Set)obj2);
        }

        protected volatile void merge(Object obj, Object obj1, Object obj2)
        {
            merge((Set)obj, (Set)obj1, (Set)obj2);
        }

        protected volatile void copy(Object obj, Object obj1)
        {
            copy((Set)obj, (Set)obj1);
        }

        protected volatile Object entryInitialFlow()
        {
            return entryInitialFlow();
        }

        protected volatile Object newInitialFlow()
        {
            return newInitialFlow();
        }

        static final boolean $assertionsDisabled = !soot/toolkits/scalar/SmartLocalDefs.desiredAssertionStatus();
        final SmartLocalDefs this$0;


        LocalDefsAnalysis(UnitGraph g)
        {
            this.this$0 = SmartLocalDefs.this;
            super(g);
            doAnalysis();
        }
    }


    public SmartLocalDefs(UnitGraph g, LiveLocals live)
    {
        graph = g;
        localToDefs = new HashMap(2 * g.getBody().getLocalCount() + 1);
        liveLocalsAfter = new HashMap(2 * g.getBody().getUnits().size() + 1);
        Options op = Options.v();
        if(op.verbose())
            logger.debug((new StringBuilder()).append("[").append(g.getBody().getMethod().getName()).append("]     Constructing SmartLocalDefs...").toString());
        if(op.time())
            Timers.v().defsTimer.start();
        LocalBitSetPacker localPacker = new LocalBitSetPacker(g.getBody());
        localPacker.pack();
        LocalDefsAnalysis analysis = g.iterator();
        do
        {
            if(!analysis.hasNext())
                break;
            Unit u = (Unit)analysis.next();
            BitSet set = new BitSet(localPacker.getLocalCount());
            Local l;
            for(Iterator iterator1 = live.getLiveLocalsAfter(u).iterator(); iterator1.hasNext(); set.set(l.getNumber()))
                l = (Local)iterator1.next();

            liveLocalsAfter.put(u, set);
            Local l = localDef(u);
            if(l != null)
                addDefOf(l, u);
        } while(true);
        if(op.verbose())
            logger.debug((new StringBuilder()).append("[").append(g.getBody().getMethod().getName()).append("]        done localToDefs map...").toString());
        analysis = new LocalDefsAnalysis(g);
        liveLocalsAfter = null;
        for(Iterator iterator = g.iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Set s1 = (Set)analysis.getFlowBefore(u);
            if(s1 != null && !s1.isEmpty())
            {
                Iterator iterator2 = u.getUseBoxes().iterator();
                while(iterator2.hasNext()) 
                {
                    ValueBox vb = (ValueBox)iterator2.next();
                    Value v = vb.getValue();
                    if(v instanceof Local)
                    {
                        Local l = (Local)v;
                        Set s2 = defsOf(l);
                        if(s2 != null && !s2.isEmpty())
                        {
                            List lst = intersectionAsList(s1, s2);
                            if(!lst.isEmpty())
                                answer.putIfAbsent(new Cons(u, l), lst);
                        }
                    }
                }
            }
        }

        localToDefs = null;
        localPacker.unpack();
        if(op.time())
            Timers.v().defsTimer.end();
        if(op.verbose())
            logger.debug((new StringBuilder()).append("[").append(g.getBody().getMethod().getName()).append("]     SmartLocalDefs finished.").toString());
    }

    private static List intersectionAsList(Set a, Set b)
    {
        if(a == null || b == null || a.isEmpty() || b.isEmpty())
            return Collections.emptyList();
        if(a.size() < b.size())
        {
            List c = new ArrayList(a);
            c.retainAll(b);
            return c;
        } else
        {
            List c = new ArrayList(b);
            c.retainAll(a);
            return c;
        }
    }

    public void printAnswer()
    {
        System.out.println(answer.toString());
    }

    private Local localDef(Unit u)
    {
        List defBoxes = u.getDefBoxes();
        switch(defBoxes.size())
        {
        case 0: // '\0'
            return null;

        case 1: // '\001'
            Value v = ((ValueBox)defBoxes.get(0)).getValue();
            return (v instanceof Local) ? (Local)v : null;
        }
        throw new RuntimeException();
    }

    private Set defsOf(Local l)
    {
        Set s = (Set)localToDefs.get(l);
        return s != null ? s : Collections.emptySet();
    }

    private void addDefOf(Local l, Unit u)
    {
        Set s = (Set)localToDefs.get(l);
        if(s == null)
            localToDefs.put(l, s = new HashSet());
        s.add(u);
    }

    public List getDefsOfAt(Local l, Unit s)
    {
        List lst = (List)answer.get(new Cons(s, l));
        return lst == null ? Collections.emptyList() : lst;
    }

    public List getDefsOf(Local l)
    {
        List result = new ArrayList();
        Iterator iterator = answer.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Cons cons = (Cons)iterator.next();
            if(cons.cdr() == l)
                result.addAll((Collection)answer.get(cons));
        } while(true);
        return result;
    }

    public UnitGraph getGraph()
    {
        return graph;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/scalar/SmartLocalDefs);
    private final UnitGraph graph;
    private Map localToDefs;
    private Map liveLocalsAfter;
    private final Map answer = new HashMap();




}

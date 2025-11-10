// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleLocalDefs.java

package soot.toolkits.scalar;

import java.util.*;
import soot.*;
import soot.options.Options;
import soot.toolkits.graph.*;

// Referenced classes of package soot.toolkits.scalar:
//            LocalDefs, ForwardFlowAnalysis, FlowAnalysis

public class SimpleLocalDefs
    implements LocalDefs
{
    public static final class FlowAnalysisMode extends Enum
    {

        public static FlowAnalysisMode[] values()
        {
            return (FlowAnalysisMode[])$VALUES.clone();
        }

        public static FlowAnalysisMode valueOf(String name)
        {
            return (FlowAnalysisMode)Enum.valueOf(soot/toolkits/scalar/SimpleLocalDefs$FlowAnalysisMode, name);
        }

        public static final FlowAnalysisMode Automatic;
        public static final FlowAnalysisMode OmitSSA;
        public static final FlowAnalysisMode FlowInsensitive;
        private static final FlowAnalysisMode $VALUES[];

        static 
        {
            Automatic = new FlowAnalysisMode("Automatic", 0);
            OmitSSA = new FlowAnalysisMode("OmitSSA", 1);
            FlowInsensitive = new FlowAnalysisMode("FlowInsensitive", 2);
            $VALUES = (new FlowAnalysisMode[] {
                Automatic, OmitSSA, FlowInsensitive
            });
        }

        private FlowAnalysisMode(String s, int i)
        {
            super(s, i);
        }
    }

    public class FlowAssignment extends ForwardFlowAnalysis
        implements LocalDefs
    {
        class FlowBitSet extends BitSet
        {

            List asList(int fromIndex, int toIndex)
            {
                if(fromIndex < 0 || toIndex < fromIndex || universe.length < toIndex)
                    throw new IndexOutOfBoundsException();
                if(fromIndex == toIndex)
                    return Collections.emptyList();
                if(fromIndex == toIndex - 1)
                    if(get(fromIndex))
                        return Collections.singletonList(universe[fromIndex]);
                    else
                        return Collections.emptyList();
                int i = nextSetBit(fromIndex);
                if(i < 0 || i >= toIndex)
                    return Collections.emptyList();
                if(i == toIndex - 1)
                    return Collections.singletonList(universe[i]);
                List elements = new ArrayList(toIndex - i);
                do
                {
                    int endOfRun = Math.min(toIndex, nextClearBit(i + 1));
                    do
                        elements.add(universe[i++]);
                    while(i < endOfRun);
                    if(i >= toIndex)
                        break;
                    i = nextSetBit(i + 1);
                } while(i >= 0 && i < toIndex);
                return elements;
            }

            private static final long serialVersionUID = 0x8c237926ad6db8c7L;
            final FlowAssignment this$1;

            FlowBitSet()
            {
                this.this$1 = FlowAssignment.this;
                super(universe.length);
            }
        }


        protected boolean omissible(Unit u)
        {
label0:
            {
                List defs = u.getDefBoxes();
                if(defs.isEmpty())
                    break label0;
                Iterator iterator = defs.iterator();
                Value v;
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    ValueBox vb = (ValueBox)iterator.next();
                    v = vb.getValue();
                } while(!(v instanceof Local));
                Local l = (Local)v;
                int lno = getLocalNumber(l);
                return localRange[lno] == localRange[lno + 1];
            }
            return true;
        }

        protected FlowAnalysis.Flow getFlow(Unit from, Unit to)
        {
label0:
            {
                if(!(to instanceof IdentityUnit) || !(graph instanceof ExceptionalGraph))
                    break label0;
                ExceptionalGraph g = (ExceptionalGraph)graph;
                if(g.getExceptionalPredsOf(to).isEmpty())
                    break label0;
                Iterator iterator = g.getExceptionDests(from).iterator();
                Trap trap;
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    soot.toolkits.graph.ExceptionalGraph.ExceptionDest exd = (soot.toolkits.graph.ExceptionalGraph.ExceptionDest)iterator.next();
                    trap = exd.getTrap();
                } while(trap == null || trap.getHandlerUnit() != to);
                return FlowAnalysis.Flow.IN;
            }
            return FlowAnalysis.Flow.OUT;
        }

        protected void flowThrough(FlowBitSet in, Unit unit, FlowBitSet out)
        {
            copy(in, out);
            Iterator iterator = unit.getDefBoxes().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                ValueBox vb = (ValueBox)iterator.next();
                Value v = vb.getValue();
                if(v instanceof Local)
                {
                    Local l = (Local)v;
                    int lno = getLocalNumber(l);
                    int from = localRange[lno];
                    int to = localRange[1 + lno];
                    if(from != to)
                    {
                        if(!$assertionsDisabled && from > to)
                            throw new AssertionError();
                        if(to - from == 1)
                        {
                            out.set(from);
                        } else
                        {
                            out.clear(from, to);
                            out.set(((Integer)indexOfUnit.get(unit)).intValue());
                        }
                    }
                }
            } while(true);
        }

        protected void copy(FlowBitSet source, FlowBitSet dest)
        {
            if(dest != source)
            {
                dest.clear();
                dest.or(source);
            }
        }

        protected FlowBitSet newInitialFlow()
        {
            return new FlowBitSet();
        }

        protected void mergeInto(Unit succNode, FlowBitSet inout, FlowBitSet in)
        {
            inout.or(in);
        }

        protected void merge(FlowBitSet in1, FlowBitSet in2, FlowBitSet out)
        {
            throw new UnsupportedOperationException("should never be called");
        }

        public List getDefsOfAt(Local l, Unit s)
        {
            Integer lno = (Integer)locals.get(l);
            if(lno == null)
                return Collections.emptyList();
            int from = localRange[lno.intValue()];
            int to = localRange[lno.intValue() + 1];
            if(!$assertionsDisabled && from > to)
                throw new AssertionError();
            if(from == to)
            {
                if(!$assertionsDisabled && unitList[lno.intValue()].size() != 1)
                    throw new AssertionError();
                else
                    return unitList[lno.intValue()];
            } else
            {
                return ((FlowBitSet)getFlowBefore(s)).asList(from, to);
            }
        }

        public List getDefsOf(Local l)
        {
            List defs = new ArrayList();
            Iterator iterator = graph.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Unit u = (Unit)iterator.next();
                List defsOf = getDefsOfAt(l, u);
                if(defsOf != null)
                    defs.addAll(defsOf);
            } while(true);
            return defs;
        }

        protected volatile FlowAnalysis.Flow getFlow(Object obj, Object obj1)
        {
            return getFlow((Unit)obj, (Unit)obj1);
        }

        protected volatile boolean omissible(Object obj)
        {
            return omissible((Unit)obj);
        }

        protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
        {
            flowThrough((FlowBitSet)obj, (Unit)obj1, (FlowBitSet)obj2);
        }

        protected volatile void mergeInto(Object obj, Object obj1, Object obj2)
        {
            mergeInto((Unit)obj, (FlowBitSet)obj1, (FlowBitSet)obj2);
        }

        protected volatile void copy(Object obj, Object obj1)
        {
            copy((FlowBitSet)obj, (FlowBitSet)obj1);
        }

        protected volatile void merge(Object obj, Object obj1, Object obj2)
        {
            merge((FlowBitSet)obj, (FlowBitSet)obj1, (FlowBitSet)obj2);
        }

        protected volatile Object newInitialFlow()
        {
            return newInitialFlow();
        }

        final Map locals;
        final List unitList[];
        final int localRange[];
        final Unit universe[];
        private Map indexOfUnit;
        static final boolean $assertionsDisabled = !soot/toolkits/scalar/SimpleLocalDefs.desiredAssertionStatus();
        final SimpleLocalDefs this$0;


        public FlowAssignment(DirectedGraph graph, Local locals[], List unitList[], int units, boolean omitSSA)
        {
            this.this$0 = SimpleLocalDefs.this;
            super(graph);
            this.unitList = unitList;
            universe = new Unit[units];
            indexOfUnit = new HashMap(units);
            int N = locals.length;
            this.locals = new HashMap((N * 3) / 2 + 7);
            localRange = new int[N + 1];
            int j = 0;
            for(int i = 0; i < N; localRange[++i] = j)
            {
                List currUnitList = unitList[i];
                if(currUnitList == null || currUnitList.isEmpty())
                    continue;
                localRange[i + 1] = j;
                this.locals.put(locals[i], Integer.valueOf(i));
                if(currUnitList.size() >= 2)
                {
                    for(Iterator iterator = currUnitList.iterator(); iterator.hasNext();)
                    {
                        Unit u = (Unit)iterator.next();
                        indexOfUnit.put(u, Integer.valueOf(j));
                        universe[j++] = u;
                    }

                    continue;
                }
                if(omitSSA)
                    universe[j++] = (Unit)currUnitList.get(0);
            }

            if(!$assertionsDisabled && localRange[N] != units)
            {
                throw new AssertionError();
            } else
            {
                doAnalysis();
                indexOfUnit = null;
                return;
            }
        }
    }

    public static class StaticSingleAssignment
        implements LocalDefs
    {

        public List getDefsOfAt(Local l, Unit s)
        {
            List lst = (List)result.get(l);
            return lst == null ? Collections.emptyList() : lst;
        }

        public List getDefsOf(Local l)
        {
            return getDefsOfAt(l, null);
        }

        final Map result;
        static final boolean $assertionsDisabled = !soot/toolkits/scalar/SimpleLocalDefs.desiredAssertionStatus();


        public StaticSingleAssignment(Local locals[], List unitList[])
        {
            int N = locals.length;
            if(!$assertionsDisabled && N != unitList.length)
                throw new AssertionError();
            result = new HashMap((N * 3) / 2 + 7);
            for(int i = 0; i < N; i++)
            {
                List curr = unitList[i];
                if(curr.isEmpty())
                    continue;
                if(!$assertionsDisabled && curr.size() != 1)
                    throw new AssertionError();
                result.put(locals[i], curr);
            }

        }
    }


    public SimpleLocalDefs(UnitGraph graph)
    {
        this(graph, FlowAnalysisMode.Automatic);
    }

    public SimpleLocalDefs(UnitGraph graph, FlowAnalysisMode mode)
    {
        this(((DirectedGraph) (graph)), ((Collection) (graph.getBody().getLocals())), mode);
    }

    SimpleLocalDefs(DirectedGraph graph, Collection locals, FlowAnalysisMode mode)
    {
        this(graph, (Local[])locals.toArray(new Local[locals.size()]), mode);
    }

    SimpleLocalDefs(DirectedGraph graph, Local locals[], boolean omitSSA)
    {
        this(graph, locals, omitSSA ? FlowAnalysisMode.OmitSSA : FlowAnalysisMode.Automatic);
    }

    SimpleLocalDefs(DirectedGraph graph, Local locals[], FlowAnalysisMode mode)
    {
        boolean time = Options.v().time();
        if(time)
            Timers.v().defsTimer.start();
        int oldNumbers[] = assignNumbers(locals);
        def = init(graph, locals, mode);
        restoreNumbers(locals, oldNumbers);
        if(time)
            Timers.v().defsTimer.end();
    }

    protected void restoreNumbers(Local locals[], int oldNumbers[])
    {
        for(int i = 0; i < oldNumbers.length; i++)
            locals[i].setNumber(oldNumbers[i]);

    }

    protected int[] assignNumbers(Local locals[])
    {
        int N = locals.length;
        int oldNumbers[] = new int[N];
        for(int i = 0; i < N; i++)
        {
            oldNumbers[i] = locals[i].getNumber();
            locals[i].setNumber(i);
        }

        return oldNumbers;
    }

    protected LocalDefs init(DirectedGraph graph, Local locals[], FlowAnalysisMode mode)
    {
        List unitList[];
        boolean omitSSA;
        boolean doFlowAnalsis;
        int units;
        Iterator iterator;
        unitList = new List[locals.length];
        Arrays.fill(unitList, Collections.emptyList());
        omitSSA = mode == FlowAnalysisMode.OmitSSA;
        doFlowAnalsis = omitSSA;
        units = 0;
        iterator = graph.iterator();
_L2:
        if(iterator.hasNext())
        {
            Unit unit = (Unit)iterator.next();
            Iterator iterator1 = unit.getDefBoxes().iterator();
            do
            {
                Value v;
                do
                {
                    if(!iterator1.hasNext())
                        continue; /* Loop/switch isn't completed */
                    ValueBox box = (ValueBox)iterator1.next();
                    v = box.getValue();
                } while(!(v instanceof Local));
                Local l = (Local)v;
                int lno = getLocalNumber(l);
                switch(unitList[lno].size())
                {
                case 0: // '\0'
                    unitList[lno] = Collections.singletonList(unit);
                    if(omitSSA)
                        units++;
                    break;

                case 1: // '\001'
                    if(!omitSSA)
                        units++;
                    unitList[lno] = new ArrayList(unitList[lno]);
                    doFlowAnalsis = true;
                    // fall through

                default:
                    unitList[lno].add(unit);
                    units++;
                    break;
                }
            } while(true);
        } else
        if(doFlowAnalsis && mode != FlowAnalysisMode.FlowInsensitive)
            return new FlowAssignment(graph, locals, unitList, units, omitSSA);
        else
            return new StaticSingleAssignment(locals, unitList);
        if(true) goto _L2; else goto _L1
_L1:
    }

    protected int getLocalNumber(Local l)
    {
        return l.getNumber();
    }

    public List getDefsOfAt(Local l, Unit s)
    {
        return def.getDefsOfAt(l, s);
    }

    public List getDefsOf(Local l)
    {
        return def.getDefsOf(l);
    }

    private final LocalDefs def;
}

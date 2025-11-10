// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowAnalysis.java

package soot.toolkits.scalar;

import java.util.*;
import soot.baf.GotoInst;
import soot.jimple.GotoStmt;
import soot.options.Options;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.interaction.FlowInfo;
import soot.toolkits.graph.interaction.InteractionHandler;
import soot.util.Numberable;
import soot.util.PriorityQueue;

// Referenced classes of package soot.toolkits.scalar:
//            AbstractFlowAnalysis, FlowSet

public abstract class FlowAnalysis extends AbstractFlowAnalysis
{
    static abstract class GraphView extends Enum
    {

        public static GraphView[] values()
        {
            return (GraphView[])$VALUES.clone();
        }

        public static GraphView valueOf(String name)
        {
            return (GraphView)Enum.valueOf(soot/toolkits/scalar/FlowAnalysis$GraphView, name);
        }

        abstract List getEntries(DirectedGraph directedgraph);

        abstract List getOut(DirectedGraph directedgraph, Object obj);

        public static final GraphView BACKWARD;
        public static final GraphView FORWARD;
        private static final GraphView $VALUES[];

        static 
        {
            BACKWARD = new GraphView("BACKWARD", 0) {

                List getEntries(DirectedGraph g)
                {
                    return g.getTails();
                }

                List getOut(DirectedGraph g, Object s)
                {
                    return g.getPredsOf(s);
                }

            }
;
            FORWARD = new GraphView("FORWARD", 1) {

                List getEntries(DirectedGraph g)
                {
                    return g.getHeads();
                }

                List getOut(DirectedGraph g, Object s)
                {
                    return g.getSuccsOf(s);
                }

            }
;
            $VALUES = (new GraphView[] {
                BACKWARD, FORWARD
            });
        }

        private GraphView(String s, int i)
        {
            super(s, i);
        }

    }

    static class InteractionFlowHandler extends Enum
    {

        public static InteractionFlowHandler[] values()
        {
            return (InteractionFlowHandler[])$VALUES.clone();
        }

        public static InteractionFlowHandler valueOf(String name)
        {
            return (InteractionFlowHandler)Enum.valueOf(soot/toolkits/scalar/FlowAnalysis$InteractionFlowHandler, name);
        }

        void beforeEvent(InteractionHandler i, FlowAnalysis a, Object s)
        {
            Object savedFlow = a.filterUnitToBeforeFlow.get(s);
            if(savedFlow == null)
                savedFlow = a.newInitialFlow();
            a.copy(a.unitToBeforeFlow.get(s), savedFlow);
            i.handleBeforeAnalysisEvent(new FlowInfo(savedFlow, s, true));
        }

        void afterEvent(InteractionHandler i, FlowAnalysis a, Object s)
        {
            Object savedFlow = a.filterUnitToAfterFlow.get(s);
            if(savedFlow == null)
                savedFlow = a.newInitialFlow();
            a.copy(a.unitToAfterFlow.get(s), savedFlow);
            i.handleAfterAnalysisEvent(new FlowInfo(savedFlow, s, false));
        }

        InteractionHandler stop(Object s)
        {
            InteractionHandler h = InteractionHandler.v();
            List stopList = h.getStopUnitList();
            if(stopList != null && stopList.contains(s))
                h.handleStopAtNodeEvent(s);
            return h;
        }

        public void handleFlowIn(FlowAnalysis flowanalysis, Object obj)
        {
        }

        public void handleFlowOut(FlowAnalysis flowanalysis, Object obj)
        {
        }

        public static final InteractionFlowHandler NONE;
        public static final InteractionFlowHandler FORWARD;
        public static final InteractionFlowHandler BACKWARD;
        private static final InteractionFlowHandler $VALUES[];

        static 
        {
            NONE = new InteractionFlowHandler("NONE", 0);
            FORWARD = new InteractionFlowHandler("FORWARD", 1) {

                public void handleFlowIn(FlowAnalysis a, Object s)
                {
                    beforeEvent(stop(s), a, s);
                }

                public void handleFlowOut(FlowAnalysis a, Object s)
                {
                    afterEvent(InteractionHandler.v(), a, s);
                }

            }
;
            BACKWARD = new InteractionFlowHandler("BACKWARD", 2) {

                public void handleFlowIn(FlowAnalysis a, Object s)
                {
                    afterEvent(stop(s), a, s);
                }

                public void handleFlowOut(FlowAnalysis a, Object s)
                {
                    beforeEvent(InteractionHandler.v(), a, s);
                }

            }
;
            $VALUES = (new InteractionFlowHandler[] {
                NONE, FORWARD, BACKWARD
            });
        }

        private InteractionFlowHandler(String s, int i)
        {
            super(s, i);
        }

    }

    static final class Orderer extends Enum
    {

        public static Orderer[] values()
        {
            return (Orderer[])$VALUES.clone();
        }

        public static Orderer valueOf(String name)
        {
            return (Orderer)Enum.valueOf(soot/toolkits/scalar/FlowAnalysis$Orderer, name);
        }

        List newUniverse(DirectedGraph g, GraphView gv, Object entryFlow, boolean isForward)
        {
            int n = g.size();
            Deque s = new ArrayDeque(n);
            List universe = new ArrayList(n);
            Map visited = new HashMap(((n + 1) * 4) / 3);
            Entry superEntry = new Entry(null, null);
            List entries = null;
            List actualEntries = gv.getEntries(g);
            if(!actualEntries.isEmpty())
            {
                entries = actualEntries;
            } else
            {
                if(isForward)
                    throw new RuntimeException("error: no entry point for method in forward analysis");
                entries = new ArrayList();
                if(!$assertionsDisabled && g.getHeads().size() != 1)
                    throw new AssertionError();
                Object head = g.getHeads().get(0);
                Set visitedNodes = new HashSet();
                List workList = new ArrayList();
                workList.add(head);
                while(!workList.isEmpty()) 
                {
                    Object current = workList.remove(0);
                    visitedNodes.add(current);
                    if((current instanceof GotoInst) || (current instanceof GotoStmt))
                        entries.add(current);
                    Iterator iterator = g.getSuccsOf(current).iterator();
                    while(iterator.hasNext()) 
                    {
                        Object next = iterator.next();
                        if(!visitedNodes.contains(next))
                            workList.add(next);
                    }
                }
                if(entries.isEmpty())
                    throw new RuntimeException("error: backward analysis on an empty entry set.");
            }
            visitEntry(visited, superEntry, entries);
            superEntry.inFlow = entryFlow;
            superEntry.outFlow = entryFlow;
            Entry sv[] = new Entry[g.size()];
            int si[] = new int[g.size()];
            int index = 0;
            int i = 0;
            Entry v = superEntry;
            do
                if(i < v.out.length)
                {
                    Entry w = v.out[i++];
                    if(w.number == 0x80000000)
                    {
                        w.number = s.size();
                        s.add(w);
                        visitEntry(visited, w, gv.getOut(g, w.data));
                        si[index] = i;
                        sv[index] = v;
                        index++;
                        i = 0;
                        v = w;
                    }
                } else
                {
                    if(index == 0)
                        if(!$assertionsDisabled && universe.size() > g.size())
                        {
                            throw new AssertionError();
                        } else
                        {
                            Collections.reverse(universe);
                            return universe;
                        }
                    universe.add(v);
                    sccPop(s, v);
                    index--;
                    v = sv[index];
                    i = si[index];
                }
            while(true);
        }

        private Entry[] visitEntry(Map visited, Entry v, List out)
        {
            int n = out.size();
            Entry a[] = new Entry[n];
            if(!$assertionsDisabled && !(out instanceof RandomAccess))
                throw new AssertionError();
            for(int i = 0; i < n; i++)
                a[i] = getEntryOf(visited, out.get(i), v);

            return v.out = a;
        }

        private Entry getEntryOf(Map visited, Object d, Entry v)
        {
            Entry newEntry = new Entry(d, v);
            Entry oldEntry = (Entry)visited.putIfAbsent(d, newEntry);
            if(oldEntry == null)
                return newEntry;
            if(oldEntry == v)
                oldEntry.isRealStronglyConnected = true;
            int l = oldEntry.in.length;
            oldEntry.in = (Entry[])Arrays.copyOf(oldEntry.in, l + 1);
            oldEntry.in[l] = v;
            return oldEntry;
        }

        private void sccPop(Deque s, Entry v)
        {
            int min = v.number;
            Entry aentry[] = v.out;
            int i = aentry.length;
            for(int j = 0; j < i; j++)
            {
                Entry e = aentry[j];
                if(!$assertionsDisabled && e.number <= 0x80000000)
                    throw new AssertionError();
                min = Math.min(min, e.number);
            }

            if(min != v.number)
            {
                v.number = min;
                return;
            }
            Entry w = (Entry)s.removeLast();
            w.number = 0x7fffffff;
            if(w == v)
                return;
            w.isRealStronglyConnected = true;
            do
            {
                w = (Entry)s.removeLast();
                if(!$assertionsDisabled && w.number < v.number)
                    throw new AssertionError();
                w.isRealStronglyConnected = true;
                w.number = 0x7fffffff;
            } while(w != v);
            if(!$assertionsDisabled && w.in.length < 2)
                throw new AssertionError();
            else
                return;
        }

        public static final Orderer INSTANCE;
        private static final Orderer $VALUES[];
        static final boolean $assertionsDisabled = !soot/toolkits/scalar/FlowAnalysis.desiredAssertionStatus();

        static 
        {
            INSTANCE = new Orderer("INSTANCE", 0);
            $VALUES = (new Orderer[] {
                INSTANCE
            });
        }

        private Orderer(String s, int i)
        {
            super(s, i);
        }
    }

    static class Entry
        implements Numberable
    {

        public String toString()
        {
            return data != null ? data.toString() : "";
        }

        public void setNumber(int n)
        {
            number = n;
        }

        public int getNumber()
        {
            return number;
        }

        final Object data;
        int number;
        boolean isRealStronglyConnected;
        Entry in[];
        Entry out[];
        Object inFlow;
        Object outFlow;

        Entry(Object u, Entry pred)
        {
            in = (new Entry[] {
                pred
            });
            data = u;
            number = 0x80000000;
            isRealStronglyConnected = false;
        }
    }

    public static abstract class Flow extends Enum
    {

        public static Flow[] values()
        {
            return (Flow[])$VALUES.clone();
        }

        public static Flow valueOf(String name)
        {
            return (Flow)Enum.valueOf(soot/toolkits/scalar/FlowAnalysis$Flow, name);
        }

        abstract Object getFlow(Entry entry);

        public static final Flow IN;
        public static final Flow OUT;
        private static final Flow $VALUES[];

        static 
        {
            IN = new Flow("IN", 0) {

                Object getFlow(Entry e)
                {
                    return e.inFlow;
                }

            }
;
            OUT = new Flow("OUT", 1) {

                Object getFlow(Entry e)
                {
                    return e.outFlow;
                }

            }
;
            $VALUES = (new Flow[] {
                IN, OUT
            });
        }

        private Flow(String s, int i)
        {
            super(s, i);
        }

    }


    public FlowAnalysis(DirectedGraph graph)
    {
        super(graph);
        unitToAfterFlow = new IdentityHashMap(graph.size() * 2 + 1);
        filterUnitToAfterFlow = Collections.emptyMap();
    }

    protected abstract void flowThrough(Object obj, Object obj1, Object obj2);

    public Object getFlowAfter(Object s)
    {
        Object a = unitToAfterFlow.get(s);
        return a != null ? a : newInitialFlow();
    }

    public Object getFlowBefore(Object s)
    {
        Object a = unitToBeforeFlow.get(s);
        return a != null ? a : newInitialFlow();
    }

    private void initFlow(Iterable universe, Map in, Map out)
    {
        if(!$assertionsDisabled && universe == null)
            throw new AssertionError();
        if(!$assertionsDisabled && in == null)
            throw new AssertionError();
        if(!$assertionsDisabled && out == null)
            throw new AssertionError();
        Entry n;
        for(Iterator iterator = universe.iterator(); iterator.hasNext(); out.put(n.data, n.outFlow))
        {
            n = (Entry)iterator.next();
            boolean omit = true;
            if(n.in.length > 1)
            {
                n.inFlow = newInitialFlow();
                omit = !n.isRealStronglyConnected;
            } else
            {
                if(!$assertionsDisabled && n.in.length != 1)
                    throw new AssertionError("missing superhead");
                n.inFlow = getFlow(n.in[0], n);
                if(!$assertionsDisabled && n.inFlow == null)
                    throw new AssertionError("topological order is broken");
            }
            if(omit && omissible(n.data))
                n.outFlow = n.inFlow;
            else
                n.outFlow = newInitialFlow();
            in.put(n.data, n.inFlow);
        }

    }

    protected boolean omissible(Object n)
    {
        return false;
    }

    protected Flow getFlow(Object from, Object mergeNode)
    {
        return Flow.OUT;
    }

    private Object getFlow(Entry o, Entry e)
    {
        return o.inFlow != o.outFlow ? getFlow(o.data, e.data).getFlow(o) : o.outFlow;
    }

    private void meetFlows(Entry e)
    {
        if(!$assertionsDisabled && e.in.length < 1)
            throw new AssertionError();
        if(e.in.length > 1)
        {
            boolean copy = true;
            Entry aentry[] = e.in;
            int i = aentry.length;
            for(int j = 0; j < i; j++)
            {
                Entry o = aentry[j];
                Object flow = getFlow(o, e);
                if(copy)
                {
                    copy = false;
                    copy(flow, e.inFlow);
                } else
                {
                    mergeInto(e.data, e.inFlow, flow);
                }
            }

        }
    }

    final int doAnalysis(GraphView gv, InteractionFlowHandler ifh, Map inFlow, Map outFlow)
    {
        if(!$assertionsDisabled && gv == null)
            throw new AssertionError();
        if(!$assertionsDisabled && ifh == null)
            throw new AssertionError();
        ifh = Options.v().interactive_mode() ? ifh : InteractionFlowHandler.NONE;
        List universe = Orderer.INSTANCE.newUniverse(graph, gv, entryInitialFlow(), isForward());
        initFlow(universe, inFlow, outFlow);
        Queue q = PriorityQueue.of(universe, true);
        int numComputations = 0;
        do
        {
            Entry e = (Entry)q.poll();
            if(e == null)
                return numComputations;
            meetFlows(e);
            ifh.handleFlowIn(this, e.data);
            boolean hasChanged = flowThrough(e);
            ifh.handleFlowOut(this, e.data);
            if(hasChanged)
                q.addAll(Arrays.asList(e.out));
            numComputations++;
        } while(true);
    }

    private boolean flowThrough(Entry d)
    {
        if(d.inFlow == d.outFlow)
            if(!$assertionsDisabled && d.isRealStronglyConnected && d.in.length != 1)
                throw new AssertionError();
            else
                return true;
        if(d.isRealStronglyConnected)
        {
            Object out = newInitialFlow();
            flowThrough(d.inFlow, d.data, out);
            if(out.equals(d.outFlow))
            {
                return false;
            } else
            {
                copyFreshToExisting(out, d.outFlow);
                return true;
            }
        } else
        {
            flowThrough(d.inFlow, d.data, d.outFlow);
            return true;
        }
    }

    protected void copyFreshToExisting(Object in, Object dest)
    {
        if((in instanceof FlowSet) && (dest instanceof FlowSet))
        {
            FlowSet fin = (FlowSet)in;
            FlowSet fdest = (FlowSet)dest;
            fin.copyFreshToExisting(fdest);
        } else
        {
            copy(in, dest);
        }
    }

    protected final Map unitToAfterFlow;
    protected Map filterUnitToAfterFlow;
    static final boolean $assertionsDisabled = !soot/toolkits/scalar/FlowAnalysis.desiredAssertionStatus();

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReachChecker.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.main.Report;
import polyglot.types.SemanticException;
import polyglot.types.TypeSystem;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.visit:
//            DataFlow, FlowGraph

public class ReachChecker extends DataFlow
{
    protected static class DataFlowItem extends DataFlow.Item
    {

        public String toString()
        {
            return (reachable ? "" : "not ") + "reachable" + (normalReachable ? "" : " by exceptions only");
        }

        public boolean equals(Object o)
        {
            if(o instanceof DataFlowItem)
                return reachable == ((DataFlowItem)o).reachable && normalReachable == ((DataFlowItem)o).normalReachable;
            else
                return false;
        }

        public int hashCode()
        {
            return (reachable ? 5423 : '\u1679') + (normalReachable ? 31 : -2);
        }

        final boolean reachable;
        final boolean normalReachable;
        public static final DataFlowItem REACHABLE = new DataFlowItem(true, true);
        public static final DataFlowItem REACHABLE_EX_ONLY = new DataFlowItem(true, false);
        public static final DataFlowItem NOT_REACHABLE = new DataFlowItem(false, false);


        protected DataFlowItem(boolean reachable, boolean normalReachable)
        {
            this.reachable = reachable;
            this.normalReachable = normalReachable;
        }
    }


    public ReachChecker(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf, true, true);
    }

    public DataFlow.Item createInitialItem(FlowGraph graph, Term node)
    {
        if(node == graph.entryNode())
            return DataFlowItem.REACHABLE;
        else
            return DataFlowItem.NOT_REACHABLE;
    }

    public Map flow(DataFlow.Item in, FlowGraph graph, Term n, Set succEdgeKeys)
    {
        if(in == DataFlowItem.NOT_REACHABLE)
            return itemToMap(in, succEdgeKeys);
        Map m = itemToMap(DataFlowItem.REACHABLE_EX_ONLY, succEdgeKeys);
        if(succEdgeKeys.contains(FlowGraph.EDGE_KEY_OTHER))
            m.put(FlowGraph.EDGE_KEY_OTHER, DataFlowItem.REACHABLE);
        if(succEdgeKeys.contains(FlowGraph.EDGE_KEY_TRUE))
            m.put(FlowGraph.EDGE_KEY_TRUE, DataFlowItem.REACHABLE);
        if(succEdgeKeys.contains(FlowGraph.EDGE_KEY_FALSE))
            m.put(FlowGraph.EDGE_KEY_FALSE, DataFlowItem.REACHABLE);
        return m;
    }

    public DataFlow.Item confluence(List inItems, Term node, FlowGraph graph)
    {
        throw new InternalCompilerError("Should never be called.");
    }

    public DataFlow.Item confluence(List inItems, List itemKeys, Term node, FlowGraph graph)
    {
        List l = filterItemsNonException(inItems, itemKeys);
        for(Iterator i = l.iterator(); i.hasNext();)
            if(i.next() == DataFlowItem.REACHABLE)
                return DataFlowItem.REACHABLE;

        for(Iterator i = inItems.iterator(); i.hasNext();)
            if(((DataFlowItem)i.next()).reachable)
                return DataFlowItem.REACHABLE_EX_ONLY;

        return DataFlowItem.NOT_REACHABLE;
    }

    public Node leaveCall(Node n)
        throws SemanticException
    {
        if(n instanceof Term)
            n = checkReachability((Term)n);
        return super.leaveCall(n);
    }

    protected Node checkReachability(Term n)
        throws SemanticException
    {
label0:
        {
label1:
            {
                FlowGraph g = currentFlowGraph();
                if(g == null)
                    break label0;
                Collection peers = g.peers(n);
                if(peers == null || peers.isEmpty())
                    break label0;
                boolean isInitializer = n instanceof Initializer;
                Iterator iter = peers.iterator();
label2:
                do
                {
                    if(iter.hasNext())
                    {
                        FlowGraph.Peer p = (FlowGraph.Peer)iter.next();
                        if(p.inItem() != null)
                        {
                            DataFlowItem dfi = (DataFlowItem)p.inItem();
                            if(isInitializer && !dfi.normalReachable)
                                throw new SemanticException("Initializers must be able to complete normally.", n.position());
                            if(dfi.reachable)
                                return n.reachable(true);
                        }
                        if(p.outItems == null)
                            continue;
                        Iterator k = p.outItems.values().iterator();
                        DataFlowItem item;
                        do
                        {
                            if(!k.hasNext())
                                continue label2;
                            item = (DataFlowItem)k.next();
                        } while(item == null || !item.reachable);
                        break;
                    }
                    break label1;
                } while(true);
                return n.reachable(true);
            }
            n = n.reachable(false);
            if((n instanceof Block) && ((Block)n).statements().isEmpty() || (n instanceof Stmt) && !(n instanceof CompoundStmt))
                throw new SemanticException("Unreachable statement.", n.position());
        }
        return n;
    }

    public void post(FlowGraph graph, Term root)
        throws SemanticException
    {
        if(Report.should_report("cfg", 2))
            dumpFlowGraph(graph, root);
    }

    public void check(FlowGraph graph, Term n, DataFlow.Item inItem, Map outItems)
        throws SemanticException
    {
        throw new InternalCompilerError("ReachChecker.check should never be called.");
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExitChecker.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.types.*;

// Referenced classes of package polyglot.visit:
//            DataFlow, FlowGraph

public class ExitChecker extends DataFlow
{
    protected static class DataFlowItem extends DataFlow.Item
    {

        public String toString()
        {
            return "exits=" + exits;
        }

        public boolean equals(Object o)
        {
            if(o instanceof DataFlowItem)
                return exits == ((DataFlowItem)o).exits;
            else
                return false;
        }

        public int hashCode()
        {
            return exits ? 5235 : '\u21E1';
        }

        final boolean exits;
        public static final DataFlowItem EXITS = new DataFlowItem(true);
        public static final DataFlowItem DOES_NOT_EXIT = new DataFlowItem(false);


        protected DataFlowItem(boolean exits)
        {
            this.exits = exits;
        }
    }


    public ExitChecker(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf, false);
    }

    protected FlowGraph initGraph(CodeDecl code, Term root)
    {
        this.code = code;
        if(code instanceof MethodDecl)
        {
            MethodDecl d = (MethodDecl)code;
            if(!d.methodInstance().returnType().isVoid())
                return super.initGraph(code, root);
        }
        return null;
    }

    public DataFlow.Item createInitialItem(FlowGraph graph, Term node)
    {
        return DataFlowItem.EXITS;
    }

    public Map flow(DataFlow.Item in, FlowGraph graph, Term n, Set succEdgeKeys)
    {
        if(n instanceof Return)
            return itemToMap(DataFlowItem.EXITS, succEdgeKeys);
        if(n == graph.exitNode())
        {
            Map m = itemToMap(DataFlowItem.EXITS, succEdgeKeys);
            if(succEdgeKeys.contains(FlowGraph.EDGE_KEY_OTHER))
                m.put(FlowGraph.EDGE_KEY_OTHER, DataFlowItem.DOES_NOT_EXIT);
            if(succEdgeKeys.contains(FlowGraph.EDGE_KEY_TRUE))
                m.put(FlowGraph.EDGE_KEY_TRUE, DataFlowItem.DOES_NOT_EXIT);
            if(succEdgeKeys.contains(FlowGraph.EDGE_KEY_FALSE))
                m.put(FlowGraph.EDGE_KEY_FALSE, DataFlowItem.DOES_NOT_EXIT);
            return m;
        } else
        {
            return itemToMap(in, succEdgeKeys);
        }
    }

    public DataFlow.Item confluence(List inItems, Term node, FlowGraph graph)
    {
        for(Iterator i = inItems.iterator(); i.hasNext();)
            if(!((DataFlowItem)i.next()).exits)
                return DataFlowItem.DOES_NOT_EXIT;

        return DataFlowItem.EXITS;
    }

    public void check(FlowGraph graph, Term n, DataFlow.Item inItem, Map outItems)
        throws SemanticException
    {
        if(n == graph.entryNode() && outItems != null && !outItems.isEmpty())
        {
            DataFlowItem outItem = (DataFlowItem)outItems.values().iterator().next();
            if(outItem != null && !outItem.exits)
                throw new SemanticException("Missing return statement.", code.position());
        }
    }

    protected CodeDecl code;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DataFlow.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.*;

// Referenced classes of package polyglot.visit:
//            ErrorHandlingVisitor, CFGBuildError, FlowGraph, CFGBuilder, 
//            NodeVisitor

public abstract class DataFlow extends ErrorHandlingVisitor
{
    /**
     * @deprecated Class ConditionNavigator is deprecated
     */

    protected static abstract class ConditionNavigator
    {

        public BoolItem navigate(Expr expr, Item startingItem)
        {
            if(expr.type().isBoolean())
                if(expr instanceof Binary)
                {
                    Binary b = (Binary)expr;
                    if(Binary.COND_AND.equals(b.operator()) || Binary.BIT_AND.equals(b.operator()))
                    {
                        BoolItem leftRes = navigate(b.left(), startingItem);
                        Item rightResStart = startingItem;
                        if(Binary.COND_AND.equals(b.operator()))
                            rightResStart = leftRes.trueItem;
                        BoolItem rightRes = navigate(b.right(), rightResStart);
                        return andResults(leftRes, rightRes, startingItem);
                    }
                    if(Binary.COND_OR.equals(b.operator()) || Binary.BIT_OR.equals(b.operator()))
                    {
                        BoolItem leftRes = navigate(b.left(), startingItem);
                        Item rightResStart = startingItem;
                        if(Binary.COND_OR.equals(b.operator()))
                            rightResStart = leftRes.falseItem;
                        BoolItem rightRes = navigate(b.right(), rightResStart);
                        return orResults(leftRes, rightRes, startingItem);
                    }
                } else
                if(expr instanceof Unary)
                {
                    Unary u = (Unary)expr;
                    if(Unary.NOT.equals(u.operator()))
                    {
                        BoolItem res = navigate(u.expr(), startingItem);
                        return notResult(res);
                    }
                }
            return handleExpression(expr, startingItem);
        }

        public BoolItem andResults(BoolItem left, BoolItem right, Item startingItem)
        {
            return new BoolItem(combine(left.trueItem, right.trueItem), startingItem);
        }

        public BoolItem orResults(BoolItem left, BoolItem right, Item startingItem)
        {
            return new BoolItem(startingItem, combine(left.falseItem, right.falseItem));
        }

        public BoolItem notResult(BoolItem results)
        {
            return new BoolItem(results.falseItem, results.trueItem);
        }

        public abstract Item combine(Item item, Item item1);

        public abstract BoolItem handleExpression(Expr expr, Item item);

        protected ConditionNavigator()
        {
        }
    }

    protected static class BoolItem
    {

        public Item trueItem()
        {
            return trueItem;
        }

        public Item falseItem()
        {
            return falseItem;
        }

        public String toString()
        {
            return "[ true: " + trueItem + "; false: " + falseItem + " ]";
        }

        Item trueItem;
        Item falseItem;

        public BoolItem(Item trueItem, Item falseItem)
        {
            this.trueItem = trueItem;
            this.falseItem = falseItem;
        }
    }

    private static class Frame
    {

        FlowGraph.Peer peer;
        Iterator edges;

        Frame(FlowGraph.Peer p, boolean forward)
        {
            peer = p;
            if(forward)
                edges = p.succs().iterator();
            else
                edges = p.preds().iterator();
        }
    }

    public static abstract class Item
    {

        public abstract boolean equals(Object obj);

        public abstract int hashCode();

        public Item()
        {
        }
    }

    protected static class FlowGraphSource
    {

        public FlowGraph flowGraph()
        {
            return flowgraph;
        }

        public CodeDecl source()
        {
            return source;
        }

        FlowGraph flowgraph;
        CodeDecl source;

        FlowGraphSource(FlowGraph g, CodeDecl s)
        {
            flowgraph = g;
            source = s;
        }
    }


    public DataFlow(Job job, TypeSystem ts, NodeFactory nf, boolean forward)
    {
        this(job, ts, nf, forward, false);
    }

    public DataFlow(Job job, TypeSystem ts, NodeFactory nf, boolean forward, boolean dataflowOnEntry)
    {
        super(job, ts, nf);
        this.forward = forward;
        this.dataflowOnEntry = dataflowOnEntry;
        if(dataflowOnEntry)
            flowgraphStack = new LinkedList();
        else
            flowgraphStack = null;
    }

    protected abstract Item createInitialItem(FlowGraph flowgraph, Term term);

    protected Map flow(Item in, FlowGraph graph, Term n, Set edgeKeys)
    {
        throw new InternalCompilerError("Unimplemented: should be implemented by subclasses if needed");
    }

    protected Map flow(List inItems, List inItemKeys, FlowGraph graph, Term n, Set edgeKeys)
    {
        Item inItem = safeConfluence(inItems, inItemKeys, n, graph);
        return flow(inItem, graph, n, edgeKeys);
    }

    protected final Map flowToBooleanFlow(List inItems, List inItemKeys, FlowGraph graph, Term n, Set edgeKeys)
    {
        List trueItems = new ArrayList();
        List trueItemKeys = new ArrayList();
        List falseItems = new ArrayList();
        List falseItemKeys = new ArrayList();
        List otherItems = new ArrayList();
        List otherItemKeys = new ArrayList();
        Iterator i = inItems.iterator();
        for(Iterator j = inItemKeys.iterator(); i.hasNext() || j.hasNext();)
        {
            Item item = (Item)i.next();
            FlowGraph.EdgeKey key = (FlowGraph.EdgeKey)j.next();
            if(FlowGraph.EDGE_KEY_TRUE.equals(key))
            {
                trueItems.add(item);
                trueItemKeys.add(key);
            } else
            if(FlowGraph.EDGE_KEY_FALSE.equals(key))
            {
                falseItems.add(item);
                falseItemKeys.add(key);
            } else
            {
                otherItems.add(item);
                otherItemKeys.add(key);
            }
        }

        Item trueItem = trueItems.isEmpty() ? null : safeConfluence(trueItems, trueItemKeys, n, graph);
        Item falseItem = falseItems.isEmpty() ? null : safeConfluence(falseItems, falseItemKeys, n, graph);
        Item otherItem = otherItems.isEmpty() ? null : safeConfluence(otherItems, otherItemKeys, n, graph);
        return flow(trueItem, falseItem, otherItem, graph, n, edgeKeys);
    }

    protected Map flow(Item trueItem, Item falseItem, Item otherItem, FlowGraph graph, Term n, Set edgeKeys)
    {
        throw new InternalCompilerError("Unimplemented: should be implemented by subclasses if needed");
    }

    protected Map flowBooleanConditions(Item trueItem, Item falseItem, Item otherItem, FlowGraph graph, Expr n, Set edgeKeys)
    {
        if(!n.type().isBoolean() || !(n instanceof Binary) && !(n instanceof Unary))
            throw new InternalCompilerError("This method only takes binary or unary operators of boolean type");
        if(trueItem == null || falseItem == null)
            throw new IllegalArgumentException("The trueItem and falseItem for flowBooleanConditions must be non-null.");
        if(n instanceof Unary)
        {
            Unary u = (Unary)n;
            if(u.operator() == Unary.NOT)
                return itemsToMap(falseItem, trueItem, otherItem, edgeKeys);
        } else
        {
            Binary b = (Binary)n;
            if(b.operator() == Binary.COND_AND)
                return itemsToMap(trueItem, falseItem, otherItem, edgeKeys);
            if(b.operator() == Binary.COND_OR)
                return itemsToMap(trueItem, falseItem, otherItem, edgeKeys);
            if(b.operator() == Binary.BIT_AND)
            {
                Item bitANDFalse = safeConfluence(trueItem, FlowGraph.EDGE_KEY_TRUE, falseItem, FlowGraph.EDGE_KEY_FALSE, n, graph);
                return itemsToMap(trueItem, bitANDFalse, otherItem, edgeKeys);
            }
            if(b.operator() == Binary.BIT_OR)
            {
                Item bitORTrue = safeConfluence(trueItem, FlowGraph.EDGE_KEY_TRUE, falseItem, FlowGraph.EDGE_KEY_FALSE, n, graph);
                return itemsToMap(bitORTrue, falseItem, otherItem, edgeKeys);
            }
        }
        return null;
    }

    protected abstract Item confluence(List list, Term term, FlowGraph flowgraph);

    protected Item confluence(List items, List itemKeys, Term node, FlowGraph graph)
    {
        return confluence(items, node, graph);
    }

    protected Item safeConfluence(List items, List itemKeys, Term node, FlowGraph graph)
    {
        if(items.isEmpty())
            return createInitialItem(graph, node);
        if(items.size() == 1)
            return (Item)items.get(0);
        else
            return confluence(items, itemKeys, node, graph);
    }

    protected Item safeConfluence(Item item1, FlowGraph.EdgeKey key1, Item item2, FlowGraph.EdgeKey key2, Term node, FlowGraph graph)
    {
        return safeConfluence(item1, key1, item2, key2, null, null, node, graph);
    }

    protected Item safeConfluence(Item item1, FlowGraph.EdgeKey key1, Item item2, FlowGraph.EdgeKey key2, Item item3, FlowGraph.EdgeKey key3, Term node, 
            FlowGraph graph)
    {
        List items = new ArrayList(3);
        List itemKeys = new ArrayList(3);
        if(item1 != null)
        {
            items.add(item1);
            itemKeys.add(key1);
        }
        if(item2 != null)
        {
            items.add(item2);
            itemKeys.add(key2);
        }
        if(item3 != null)
        {
            items.add(item3);
            itemKeys.add(key3);
        }
        return safeConfluence(items, itemKeys, node, graph);
    }

    protected abstract void check(FlowGraph flowgraph, Term term, Item item, Map map)
        throws SemanticException;

    protected void dataflow(CodeDecl cd)
        throws SemanticException
    {
        if(cd.body() != null)
        {
            FlowGraph g = initGraph(cd, cd);
            if(g != null)
            {
                CFGBuilder v = createCFGBuilder(ts, g);
                try
                {
                    v.visitGraph();
                }
                catch(CFGBuildError e)
                {
                    throw new SemanticException(e.message(), e.position());
                }
                dataflow(g);
                post(g, cd);
                if(dataflowOnEntry)
                    flowgraphStack.addFirst(new FlowGraphSource(g, cd));
            }
        }
    }

    protected LinkedList findSCCs(FlowGraph graph)
    {
        Collection peers = graph.peers();
        FlowGraph.Peer sorted[] = new FlowGraph.Peer[peers.size()];
        Collection start = graph.peers(graph.startNode());
        int n = 0;
        LinkedList stack = new LinkedList();
        Set reachable = new HashSet();
        for(Iterator i = start.iterator(); i.hasNext();)
        {
            FlowGraph.Peer peer = (FlowGraph.Peer)i.next();
            if(!reachable.contains(peer))
            {
                reachable.add(peer);
                stack.addFirst(new Frame(peer, true));
                while(stack.size() != 0) 
                {
                    Frame top = (Frame)stack.getFirst();
                    if(top.edges.hasNext())
                    {
                        FlowGraph.Edge e = (FlowGraph.Edge)top.edges.next();
                        FlowGraph.Peer q = e.getTarget();
                        if(!reachable.contains(q))
                        {
                            reachable.add(q);
                            stack.addFirst(new Frame(q, true));
                        }
                    } else
                    {
                        stack.removeFirst();
                        sorted[n++] = top.peer;
                    }
                }
            }
        }

        FlowGraph.Peer by_scc[] = new FlowGraph.Peer[n];
        int scc_head[] = new int[n];
        Set visited = new HashSet();
        int head = 0;
        for(int i = n - 1; i >= 0; i--)
        {
            if(visited.contains(sorted[i]))
                continue;
            Set SCC = new HashSet();
            visited.add(sorted[i]);
            stack.add(new Frame(sorted[i], false));
            do
            {
                if(stack.size() == 0)
                    break;
                Frame top = (Frame)stack.getFirst();
                if(top.edges.hasNext())
                {
                    FlowGraph.Edge e = (FlowGraph.Edge)top.edges.next();
                    FlowGraph.Peer q = e.getTarget();
                    if(reachable.contains(q) && !visited.contains(q))
                    {
                        visited.add(q);
                        Frame f = new Frame(q, false);
                        stack.addFirst(f);
                    }
                } else
                {
                    stack.removeFirst();
                    SCC.add(top.peer);
                }
            } while(true);
            stack.add(new Frame(sorted[i], true));
            Set revisited = new HashSet();
            revisited.add(sorted[i]);
            int scc_size = SCC.size();
            int nsorted = 0;
            do
            {
                if(stack.size() == 0)
                    break;
                Frame top = (Frame)stack.getFirst();
                if(top.edges.hasNext())
                {
                    FlowGraph.Edge e = (FlowGraph.Edge)top.edges.next();
                    FlowGraph.Peer q = e.getTarget();
                    if(SCC.contains(q) && !revisited.contains(q))
                    {
                        revisited.add(q);
                        Frame f = new Frame(q, true);
                        stack.addFirst(f);
                    }
                } else
                {
                    stack.removeFirst();
                    int n3 = (head + scc_size) - nsorted - 1;
                    scc_head[n3] = -2;
                    by_scc[n3] = top.peer;
                    nsorted++;
                }
            } while(true);
            scc_head[(head + scc_size) - 1] = head;
            scc_head[head] = -1;
            head += scc_size;
        }

        if(Report.should_report("dataflow", 2))
        {
            for(int j = 0; j < n; j++)
            {
                switch(scc_head[j])
                {
                case -1: 
                    Report.report(2, j + "[HEAD] : " + by_scc[j]);
                    break;

                case -2: 
                    Report.report(2, j + "       : " + by_scc[j]);
                    break;

                default:
                    Report.report(2, j + " ->" + scc_head[j] + " : " + by_scc[j]);
                    break;
                }
                for(Iterator i = by_scc[j].succs().iterator(); i.hasNext(); Report.report(3, "     successor: " + ((FlowGraph.Edge)i.next()).getTarget()));
            }

        }
        LinkedList ret = new LinkedList();
        ret.addFirst(scc_head);
        ret.addFirst(by_scc);
        return ret;
    }

    protected void dataflow(FlowGraph graph)
    {
        if(Report.should_report("dataflow", 1))
            Report.report(1, "Finding strongly connected components");
        LinkedList pair = findSCCs(graph);
        FlowGraph.Peer by_scc[] = (FlowGraph.Peer[])pair.getFirst();
        int scc_head[] = (int[])pair.getLast();
        int npeers = by_scc.length;
        if(Report.should_report("dataflow", 1))
            Report.report(1, "Iterating dataflow equations");
        int current = 0;
        boolean change = false;
        while(current < npeers) 
        {
            FlowGraph.Peer p = by_scc[current];
            if(scc_head[current] == -1)
                change = false;
            List inItems = new ArrayList(p.preds.size());
            List inItemKeys = new ArrayList(p.preds.size());
            Iterator i = p.preds.iterator();
            do
            {
                if(!i.hasNext())
                    break;
                FlowGraph.Edge e = (FlowGraph.Edge)i.next();
                FlowGraph.Peer o = e.getTarget();
                if(o.outItems != null)
                {
                    if(!o.outItems.keySet().contains(e.getKey()))
                        throw new InternalCompilerError("There should have an out Item with edge key " + e.getKey() + "; instead there were only " + o.outItems.keySet());
                    Item it = (Item)o.outItems.get(e.getKey());
                    if(it != null)
                    {
                        inItems.add(it);
                        inItemKeys.add(e.getKey());
                    }
                }
            } while(true);
            Map oldOutItems = p.outItems;
            p.inItem = safeConfluence(inItems, inItemKeys, p.node, graph);
            p.outItems = flow(inItems, inItemKeys, graph, p.node, p.succEdgeKeys());
            if(!p.succEdgeKeys().equals(p.outItems.keySet()))
                throw new InternalCompilerError("The flow only defined outputs for " + p.outItems.keySet() + "; needs to " + "define outputs for all of: " + p.succEdgeKeys());
            if(oldOutItems != p.outItems && (oldOutItems == null || !oldOutItems.equals(p.outItems)))
                change = true;
            if(change && scc_head[current] >= 0)
                current = scc_head[current];
            else
                current++;
        }
        if(Report.should_report("dataflow", 1))
            Report.report(1, "Done.");
    }

    protected FlowGraph initGraph(CodeDecl code, Term root)
    {
        return new FlowGraph(root, forward);
    }

    protected CFGBuilder createCFGBuilder(TypeSystem ts, FlowGraph g)
    {
        return new CFGBuilder(ts, g, this);
    }

    protected NodeVisitor enterCall(Node n)
        throws SemanticException
    {
        if(dataflowOnEntry && (n instanceof CodeDecl))
            dataflow((CodeDecl)n);
        return this;
    }

    public Node leave(Node parent, Node old, Node n, NodeVisitor v)
    {
        if(old != n && dataflowOnEntry && currentFlowGraph() != null)
        {
            Object o = currentFlowGraph().peerMap.get(new IdentityKey(old));
            if(o != null)
                currentFlowGraph().peerMap.put(new IdentityKey(n), o);
        }
        return super.leave(parent, old, n, v);
    }

    protected Node leaveCall(Node n)
        throws SemanticException
    {
        if(n instanceof CodeDecl)
            if(!dataflowOnEntry)
                dataflow((CodeDecl)n);
            else
            if(dataflowOnEntry && !flowgraphStack.isEmpty())
            {
                FlowGraphSource fgs = (FlowGraphSource)flowgraphStack.getFirst();
                if(fgs.source.equals(n))
                    flowgraphStack.removeFirst();
            }
        return n;
    }

    protected void post(FlowGraph graph, Term root)
        throws SemanticException
    {
        if(Report.should_report("cfg", 2))
            dumpFlowGraph(graph, root);
        Set uncheckedPeers = new HashSet(graph.peers());
        LinkedList peersToCheck = new LinkedList(graph.peers(graph.startNode()));
        do
        {
            if(peersToCheck.isEmpty())
                break;
            FlowGraph.Peer p = (FlowGraph.Peer)peersToCheck.removeFirst();
            uncheckedPeers.remove(p);
            check(graph, p.node, p.inItem, p.outItems);
            Iterator iter = p.succs.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                FlowGraph.Peer q = ((FlowGraph.Edge)iter.next()).getTarget();
                if(uncheckedPeers.contains(q) && !peersToCheck.contains(q))
                    peersToCheck.addLast(q);
            } while(true);
            if(peersToCheck.isEmpty() && !uncheckedPeers.isEmpty())
            {
                Iterator i = uncheckedPeers.iterator();
                peersToCheck.add(i.next());
                i.remove();
            }
        } while(true);
    }

    protected FlowGraph currentFlowGraph()
    {
        if(!dataflowOnEntry)
            throw new InternalCompilerError("currentFlowGraph() cannot be called when dataflow is not performed on entry");
        if(flowgraphStack.isEmpty())
            return null;
        else
            return ((FlowGraphSource)flowgraphStack.getFirst()).flowgraph;
    }

    protected static final Map itemToMap(Item i, Set edgeKeys)
    {
        Map m = new HashMap();
        Object o;
        for(Iterator iter = edgeKeys.iterator(); iter.hasNext(); m.put(o, i))
            o = iter.next();

        return m;
    }

    protected static final Map itemsToMap(Item trueItem, Item falseItem, Item remainingItem, Set edgeKeys)
    {
        Map m = new HashMap();
        for(Iterator iter = edgeKeys.iterator(); iter.hasNext();)
        {
            FlowGraph.EdgeKey k = (FlowGraph.EdgeKey)iter.next();
            if(FlowGraph.EDGE_KEY_TRUE.equals(k))
                m.put(k, trueItem);
            else
            if(FlowGraph.EDGE_KEY_FALSE.equals(k))
                m.put(k, falseItem);
            else
                m.put(k, remainingItem);
        }

        return m;
    }

    protected final List filterItemsNonError(List items, List itemKeys)
    {
        List filtered = new ArrayList(items.size());
        Iterator i = items.iterator();
        Iterator j = itemKeys.iterator();
        do
        {
            if(!i.hasNext() || !j.hasNext())
                break;
            Item item = (Item)i.next();
            FlowGraph.EdgeKey key = (FlowGraph.EdgeKey)j.next();
            if(!(key instanceof FlowGraph.ExceptionEdgeKey) || !((FlowGraph.ExceptionEdgeKey)key).type().isSubtype(ts.Error()))
                filtered.add(item);
        } while(true);
        if(i.hasNext() || j.hasNext())
            throw new InternalCompilerError("item and item key lists have different sizes.");
        else
            return filtered;
    }

    protected final List filterItemsNonException(List items, List itemKeys)
    {
        List filtered = new ArrayList(items.size());
        Iterator i = items.iterator();
        Iterator j = itemKeys.iterator();
        do
        {
            if(!i.hasNext() || !j.hasNext())
                break;
            Item item = (Item)i.next();
            FlowGraph.EdgeKey key = (FlowGraph.EdgeKey)j.next();
            if(!(key instanceof FlowGraph.ExceptionEdgeKey))
                filtered.add(item);
        } while(true);
        if(i.hasNext() || j.hasNext())
            throw new InternalCompilerError("item and item key lists have different sizes.");
        else
            return filtered;
    }

    protected final List filterItemsExceptionSubclass(List items, List itemKeys, Type excType)
    {
        List filtered = new ArrayList(items.size());
        Iterator i = items.iterator();
        Iterator j = itemKeys.iterator();
        do
        {
            if(!i.hasNext() || !j.hasNext())
                break;
            Item item = (Item)i.next();
            FlowGraph.EdgeKey key = (FlowGraph.EdgeKey)j.next();
            if(key instanceof FlowGraph.ExceptionEdgeKey)
            {
                FlowGraph.ExceptionEdgeKey eek = (FlowGraph.ExceptionEdgeKey)key;
                if(eek.type().isImplicitCastValid(excType))
                    filtered.add(item);
            }
        } while(true);
        if(i.hasNext() || j.hasNext())
            throw new InternalCompilerError("item and item key lists have different sizes.");
        else
            return filtered;
    }

    protected final List filterItems(List items, List itemKeys, FlowGraph.EdgeKey filterEdgeKey)
    {
        List filtered = new ArrayList(items.size());
        Iterator i = items.iterator();
        Iterator j = itemKeys.iterator();
        do
        {
            if(!i.hasNext() || !j.hasNext())
                break;
            Item item = (Item)i.next();
            FlowGraph.EdgeKey key = (FlowGraph.EdgeKey)j.next();
            if(filterEdgeKey.equals(key))
                filtered.add(item);
        } while(true);
        if(i.hasNext() || j.hasNext())
            throw new InternalCompilerError("item and item key lists have different sizes.");
        else
            return filtered;
    }

    protected static final boolean hasTrueFalseBranches(Set edgeKeys)
    {
        return edgeKeys.contains(FlowGraph.EDGE_KEY_FALSE) && edgeKeys.contains(FlowGraph.EDGE_KEY_TRUE);
    }

    protected static Map constructItemsFromCondition(Expr booleanCond, Item startingItem, Set succEdgeKeys, ConditionNavigator navigator)
    {
        if(!booleanCond.type().isBoolean())
            throw new IllegalArgumentException("booleanCond must be a boolean expression");
        if(!hasTrueFalseBranches(succEdgeKeys))
            throw new IllegalArgumentException("succEdgeKeys does not have true and false branches.");
        BoolItem results = navigator.navigate(booleanCond, startingItem);
        Map m = new HashMap();
        m.put(FlowGraph.EDGE_KEY_TRUE, results.trueItem);
        m.put(FlowGraph.EDGE_KEY_FALSE, results.falseItem);
        Iterator iter = succEdgeKeys.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            FlowGraph.EdgeKey e = (FlowGraph.EdgeKey)iter.next();
            if(!FlowGraph.EDGE_KEY_TRUE.equals(e) && !FlowGraph.EDGE_KEY_FALSE.equals(e))
                m.put(e, startingItem);
        } while(true);
        return m;
    }

    protected void dumpFlowGraph(FlowGraph graph, Term root)
    {
        String name = StringUtil.getShortNameComponent(getClass().getName());
        name = name + flowCounter++;
        String rootName = "";
        if(graph.root() instanceof CodeDecl)
        {
            CodeDecl cd = (CodeDecl)graph.root();
            rootName = cd.codeInstance().toString() + " in " + cd.codeInstance().container().toString();
        }
        Report.report(2, "digraph DataFlow" + name + " {");
        Report.report(2, "  label=\"Dataflow: " + name + "\\n" + rootName + "\"; fontsize=20; center=true; ratio=auto; size = \"8.5,11\";");
        for(Iterator iter = graph.peers().iterator(); iter.hasNext();)
        {
            FlowGraph.Peer p = (FlowGraph.Peer)iter.next();
            Report.report(2, p.hashCode() + " [ label = \"" + StringUtil.escape(p.node.toString()) + "\\n(" + StringUtil.escape(StringUtil.getShortNameComponent(p.node.getClass().getName())) + ")\" ];");
            Iterator iter2 = p.succs.iterator();
            while(iter2.hasNext()) 
            {
                FlowGraph.Edge q = (FlowGraph.Edge)iter2.next();
                Report.report(2, q.getTarget().hashCode() + " [ label = \"" + StringUtil.escape(q.getTarget().node.toString()) + " (" + StringUtil.escape(StringUtil.getShortNameComponent(q.getTarget().node.getClass().getName())) + ")\" ];");
                String label = q.getKey().toString();
                if(p.outItems != null)
                    label = label + "\\n" + p.outItems.get(q.getKey());
                else
                    label = label + "\\n[no dataflow available]";
                Report.report(2, p.hashCode() + " -> " + q.getTarget().hashCode() + " [label=\"" + label + "\"];");
            }
        }

        Report.report(2, "}");
    }

    protected final boolean forward;
    protected final boolean dataflowOnEntry;
    protected LinkedList flowgraphStack;
    protected static int flowCounter = 0;

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CopyPropagator.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.visit:
//            DataFlow, FlowGraph, NodeVisitor

public class CopyPropagator extends DataFlow
{
    protected static class DataFlowItem extends DataFlow.Item
    {
        protected static class CopyInfo
        {

            protected void setRoot(CopyInfo root)
            {
                List worklist = new ArrayList();
                worklist.add(this);
                while(worklist.size() > 0) 
                {
                    CopyInfo ci = (CopyInfo)worklist.remove(worklist.size() - 1);
                    worklist.addAll(ci.to);
                    ci.root = root;
                }
            }

            public boolean equals(Object o)
            {
                if(!(o instanceof CopyInfo))
                {
                    return false;
                } else
                {
                    CopyInfo ci = (CopyInfo)o;
                    return li == ci.li && (from != null ? ci.from != null && from.li == ci.from.li : ci.from == null) && root.li == ci.root.li;
                }
            }

            public int hashCode()
            {
                return li.hashCode() + 31 * (from != null ? from.li.hashCode() + 31 * root.li.hashCode() : 0);
            }

            final LocalInstance li;
            CopyInfo from;
            Set to;
            CopyInfo root;

            protected CopyInfo(LocalInstance li)
            {
                if(li == null)
                {
                    throw new InternalCompilerError("Null local instance encountered during copy propagation.");
                } else
                {
                    this.li = li;
                    from = null;
                    to = new HashSet();
                    root = this;
                    return;
                }
            }
        }


        protected void add(LocalInstance from, LocalInstance to)
        {
            boolean newTo = !map.containsKey(to);
            CopyInfo ciTo;
            if(newTo)
            {
                ciTo = new CopyInfo(to);
                map.put(to, ciTo);
            } else
            {
                ciTo = (CopyInfo)map.get(to);
            }
            CopyInfo ciFrom;
            if(map.containsKey(from))
            {
                ciFrom = (CopyInfo)map.get(from);
            } else
            {
                ciFrom = new CopyInfo(from);
                map.put(from, ciFrom);
                ciFrom.root = ciFrom;
            }
            if(ciTo.from != null)
                throw new InternalCompilerError("Error while copying dataflow item during copy propagation.");
            ciFrom.to.add(ciTo);
            ciTo.from = ciFrom;
            if(newTo)
                ciTo.root = ciFrom.root;
            else
                ciTo.setRoot(ciFrom.root);
        }

        protected void intersect(DataFlowItem dfi)
        {
            boolean modified = false;
            Iterator it = map.entrySet().iterator();
            do
            {
                if(!it.hasNext())
                    break;
                java.util.Map.Entry e = (java.util.Map.Entry)it.next();
                LocalInstance li = (LocalInstance)e.getKey();
                CopyInfo ci = (CopyInfo)e.getValue();
                if(!dfi.map.containsKey(li))
                {
                    modified = true;
                    it.remove();
                    if(ci.from != null)
                        ci.from.to.remove(ci);
                    Iterator i = ci.to.iterator();
                    while(i.hasNext()) 
                    {
                        CopyInfo toCI = (CopyInfo)i.next();
                        toCI.from = null;
                    }
                } else
                if(ci.from != null)
                {
                    CopyInfo otherCI = (CopyInfo)dfi.map.get(li);
                    CopyInfo otherCIfrom = (CopyInfo)dfi.map.get(ci.from.li);
                    if(otherCIfrom == null || otherCI.root != otherCIfrom.root)
                    {
                        modified = true;
                        ci.from.to.remove(ci);
                        ci.from = null;
                    }
                }
            } while(true);
            if(!modified)
                return;
            it = map.entrySet().iterator();
            do
            {
                if(!it.hasNext())
                    break;
                java.util.Map.Entry e = (java.util.Map.Entry)it.next();
                CopyInfo ci = (CopyInfo)e.getValue();
                if(ci.from == null)
                    if(ci.to.isEmpty())
                        it.remove();
                    else
                        ci.setRoot(ci);
            } while(true);
        }

        public void kill(LocalInstance var)
        {
            if(!map.containsKey(var))
                return;
            CopyInfo ci = (CopyInfo)map.get(var);
            map.remove(var);
            if(ci.from != null)
                ci.from.to.remove(ci);
            for(Iterator it = ci.to.iterator(); it.hasNext();)
            {
                CopyInfo toCI = (CopyInfo)it.next();
                toCI.from = ci.from;
                if(ci.from == null)
                    toCI.setRoot(toCI);
                else
                    ci.from.to.add(toCI);
            }

        }

        public LocalInstance getRoot(LocalInstance var)
        {
            if(!map.containsKey(var))
                return null;
            else
                return ((CopyInfo)map.get(var)).root.li;
        }

        private void die()
        {
            throw new InternalCompilerError("Copy propagation dataflow item consistency error.");
        }

        private void consistencyCheck()
        {
            for(Iterator it = map.entrySet().iterator(); it.hasNext();)
            {
                java.util.Map.Entry e = (java.util.Map.Entry)it.next();
                LocalInstance li = (LocalInstance)e.getKey();
                CopyInfo ci = (CopyInfo)e.getValue();
                if(li != ci.li)
                    die();
                if(!map.containsKey(ci.root.li))
                    die();
                if(map.get(ci.root.li) != ci.root)
                    die();
                if(ci.from == null)
                {
                    if(ci.root != ci)
                        die();
                } else
                {
                    if(!map.containsKey(ci.from.li))
                        die();
                    if(map.get(ci.from.li) != ci.from)
                        die();
                    if(ci.from.root != ci.root)
                        die();
                    if(!ci.from.to.contains(ci))
                        die();
                }
                Iterator i = ci.to.iterator();
                while(i.hasNext()) 
                {
                    CopyInfo toCI = (CopyInfo)i.next();
                    if(!map.containsKey(toCI.li))
                        die();
                    if(map.get(toCI.li) != toCI)
                        die();
                    if(toCI.root != ci.root)
                        die();
                    if(toCI.from != ci)
                        die();
                }
            }

        }

        public int hashCode()
        {
            int result = 0;
            for(Iterator it = map.entrySet().iterator(); it.hasNext();)
            {
                java.util.Map.Entry e = (java.util.Map.Entry)it.next();
                result = 31 * result + e.getKey().hashCode();
                result = 31 * result + e.getValue().hashCode();
            }

            return result;
        }

        public boolean equals(Object o)
        {
            if(!(o instanceof DataFlowItem))
            {
                return false;
            } else
            {
                DataFlowItem dfi = (DataFlowItem)o;
                return map.equals(dfi.map);
            }
        }

        public String toString()
        {
            String result = "";
            boolean first = true;
            Iterator it = map.values().iterator();
            do
            {
                if(!it.hasNext())
                    break;
                CopyInfo ci = (CopyInfo)it.next();
                if(ci.from != null)
                {
                    if(!first)
                        result = result + ", ";
                    if(ci.root != ci.from)
                        result = result + ci.root.li + " ->* ";
                    result = result + ci.from.li + " -> " + ci.li;
                    first = false;
                }
            } while(true);
            return "[" + result + "]";
        }

        private Map map;

        protected DataFlowItem()
        {
            map = new HashMap();
        }

        protected DataFlowItem(DataFlowItem dfi)
        {
            map = new HashMap(dfi.map.size());
            Iterator it = dfi.map.entrySet().iterator();
            do
            {
                if(!it.hasNext())
                    break;
                java.util.Map.Entry e = (java.util.Map.Entry)it.next();
                LocalInstance li = (LocalInstance)e.getKey();
                CopyInfo ci = (CopyInfo)e.getValue();
                if(ci.from != null)
                    add(ci.from.li, li);
            } while(true);
        }
    }


    public CopyPropagator(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf, true, true);
    }

    public DataFlow.Item createInitialItem(FlowGraph graph, Term node)
    {
        return new DataFlowItem();
    }

    public DataFlow.Item confluence(List inItems, Term node, FlowGraph graph)
    {
        DataFlowItem result = null;
        for(Iterator it = inItems.iterator(); it.hasNext();)
        {
            DataFlowItem inItem = (DataFlowItem)it.next();
            if(result == null)
                result = new DataFlowItem(inItem);
            else
                result.intersect(inItem);
        }

        return result;
    }

    private void killDecl(DataFlowItem dfi, Stmt stmt)
    {
        if(stmt instanceof LocalDecl)
            dfi.kill(((LocalDecl)stmt).localInstance());
    }

    protected DataFlowItem flow(DataFlow.Item in, FlowGraph graph, Term t)
    {
        DataFlowItem result = new DataFlowItem((DataFlowItem)in);
        if(t instanceof Assign)
        {
            Assign n = (Assign)t;
            polyglot.ast.Assign.Operator op = n.operator();
            polyglot.ast.Expr left = n.left();
            polyglot.ast.Expr right = n.right();
            if(left instanceof Local)
            {
                LocalInstance to = ((Local)left).localInstance();
                result.kill(to);
                if((right instanceof Local) && op == Assign.ASSIGN)
                {
                    LocalInstance from = ((Local)right).localInstance();
                    result.add(from, to);
                }
            }
        } else
        if(t instanceof Unary)
        {
            Unary n = (Unary)t;
            polyglot.ast.Unary.Operator op = n.operator();
            polyglot.ast.Expr expr = n.expr();
            if((expr instanceof Local) && (op == Unary.POST_INC || op == Unary.POST_DEC || op == Unary.PRE_INC || op == Unary.PRE_DEC))
                result.kill(((Local)expr).localInstance());
        } else
        if(t instanceof LocalDecl)
        {
            LocalDecl n = (LocalDecl)t;
            LocalInstance to = n.localInstance();
            result.kill(to);
            if(!n.flags().isFinal() && (n.init() instanceof Local))
            {
                LocalInstance from = ((Local)n.init()).localInstance();
                result.add(from, to);
            }
        } else
        if(t instanceof Block)
        {
            Block n = (Block)t;
            for(Iterator it = n.statements().iterator(); it.hasNext(); killDecl(result, (Stmt)it.next()));
        } else
        if(t instanceof Loop)
        {
            if(t instanceof For)
            {
                For n = (For)t;
                for(Iterator it = n.inits().iterator(); it.hasNext(); killDecl(result, (Stmt)it.next()));
            }
            killDecl(result, ((Loop)t).body());
        } else
        if(t instanceof Catch)
            result.kill(((Catch)t).formal().localInstance());
        else
        if(t instanceof If)
        {
            If n = (If)t;
            killDecl(result, n.consequent());
            killDecl(result, n.alternative());
        }
        return result;
    }

    public Map flow(DataFlow.Item in, FlowGraph graph, Term t, Set succEdgeKeys)
    {
        return itemToMap(flow(in, graph, t), succEdgeKeys);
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
        throw new InternalCompilerError("CopyPropagator.check should never be called.");
    }

    public Node leaveCall(Node old, Node n, NodeVisitor v)
        throws SemanticException
    {
        if(n instanceof Local)
        {
            FlowGraph g = currentFlowGraph();
            if(g == null)
                return n;
            Local l = (Local)n;
            Collection peers = g.peers(l);
            if(peers == null || peers.isEmpty())
                return n;
            List items = new ArrayList();
            Iterator it = peers.iterator();
            do
            {
                if(!it.hasNext())
                    break;
                FlowGraph.Peer p = (FlowGraph.Peer)it.next();
                if(p.inItem() != null)
                    items.add(p.inItem());
            } while(true);
            DataFlowItem in = (DataFlowItem)confluence(items, l, g);
            if(in == null)
                return n;
            LocalInstance root = in.getRoot(l.localInstance());
            if(root == null)
                return n;
            else
                return l.name(root.name()).localInstance(root);
        }
        if(n instanceof Unary)
            return old;
        if(n instanceof Assign)
        {
            Assign oldAssign = (Assign)old;
            Assign newAssign = (Assign)n;
            return newAssign.left(oldAssign.left());
        } else
        {
            return n;
        }
    }
}

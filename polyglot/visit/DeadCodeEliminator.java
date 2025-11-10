// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeadCodeEliminator.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.InternalCompilerError;
import polyglot.util.Position;

// Referenced classes of package polyglot.visit:
//            DataFlow, FlowGraph, NodeVisitor, HaltingVisitor

public class DeadCodeEliminator extends DataFlow
{
    protected static class DefUseFinder extends HaltingVisitor
    {

        public NodeVisitor enter(Node n)
        {
            if(n instanceof LocalAssign)
                return bypass(((Assign)n).left());
            else
                return super.enter(n);
        }

        public Node leave(Node old, Node n, NodeVisitor v)
        {
            if(n instanceof Local)
                use.add(((Local)n).localInstance());
            else
            if(n instanceof Assign)
            {
                Expr left = ((Assign)n).left();
                if(left instanceof Local)
                    def.add(((Local)left).localInstance());
            }
            return n;
        }

        protected Set def;
        protected Set use;

        public DefUseFinder(Set def, Set use)
        {
            this.def = def;
            this.use = use;
        }
    }

    protected static class DataFlowItem extends DataFlow.Item
    {

        public void add(LocalInstance li)
        {
            liveVars.add(li);
            liveDecls.add(li);
        }

        public void addAll(Set lis)
        {
            liveVars.addAll(lis);
            liveDecls.addAll(lis);
        }

        public void remove(LocalInstance li)
        {
            liveVars.remove(li);
        }

        public void removeAll(Set lis)
        {
            liveVars.removeAll(lis);
        }

        public void removeDecl(LocalInstance li)
        {
            liveVars.remove(li);
            liveDecls.remove(li);
        }

        public void union(DataFlowItem dfi)
        {
            liveVars.addAll(dfi.liveVars);
            liveDecls.addAll(dfi.liveDecls);
        }

        protected boolean needDecl(LocalInstance li)
        {
            return liveDecls.contains(li);
        }

        protected boolean needDef(LocalInstance li)
        {
            return liveVars.contains(li);
        }

        public int hashCode()
        {
            int result = 0;
            for(Iterator it = liveVars.iterator(); it.hasNext();)
                result = 31 * result + it.next().hashCode();

            for(Iterator it = liveDecls.iterator(); it.hasNext();)
                result = 31 * result + it.next().hashCode();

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
                return liveVars.equals(dfi.liveVars) && liveDecls.equals(dfi.liveDecls);
            }
        }

        public String toString()
        {
            return "<vars=" + liveVars + " ; decls=" + liveDecls + ">";
        }

        private Set liveVars;
        private Set liveDecls;

        protected DataFlowItem()
        {
            liveVars = new HashSet();
            liveDecls = new HashSet();
        }

        protected DataFlowItem(DataFlowItem dfi)
        {
            liveVars = new HashSet(dfi.liveVars);
            liveDecls = new HashSet(dfi.liveDecls);
        }
    }


    public DeadCodeEliminator(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf, false, true);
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
                result.union(inItem);
        }

        return result;
    }

    public Map flow(DataFlow.Item in, FlowGraph graph, Term t, Set succEdgeKeys)
    {
        return itemToMap(flow(in, graph, t), succEdgeKeys);
    }

    protected DataFlowItem flow(DataFlow.Item in, FlowGraph graph, Term t)
    {
        DataFlowItem result = new DataFlowItem((DataFlowItem)in);
        Set du[] = null;
        if(t instanceof LocalDecl)
        {
            LocalDecl n = (LocalDecl)t;
            LocalInstance to = n.localInstance();
            result.removeDecl(to);
            du = getDefUse(n.init());
        } else
        if((t instanceof Stmt) && !(t instanceof CompoundStmt))
            du = getDefUse((Stmt)t);
        else
        if(t instanceof CompoundStmt)
            if(t instanceof If)
                du = getDefUse(((If)t).cond());
            else
            if(t instanceof Switch)
                du = getDefUse(((Switch)t).expr());
            else
            if(t instanceof Do)
                du = getDefUse(((Do)t).cond());
            else
            if(t instanceof For)
                du = getDefUse(((For)t).cond());
            else
            if(t instanceof While)
                du = getDefUse(((While)t).cond());
        if(du != null)
        {
            result.removeAll(du[0]);
            result.addAll(du[1]);
        }
        return result;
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
        throw new InternalCompilerError("DeadCodeEliminator.check should never be called.");
    }

    private DataFlowItem getItem(Term n)
    {
        FlowGraph g = currentFlowGraph();
        if(g == null)
            return null;
        Collection peers = g.peers(n);
        if(peers == null || peers.isEmpty())
            return null;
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
        return (DataFlowItem)confluence(items, n, g);
    }

    public Node leaveCall(Node old, Node n, NodeVisitor v)
        throws SemanticException
    {
        if(n instanceof LocalDecl)
        {
            LocalDecl ld = (LocalDecl)n;
            DataFlowItem in = getItem(ld);
            if(in == null || in.needDecl(ld.localInstance()))
                return n;
            else
                return getEffects(ld.init());
        }
        if(n instanceof Eval)
        {
            Eval eval = (Eval)n;
            Expr expr = eval.expr();
            Expr right = null;
            Local local;
            if(expr instanceof Assign)
            {
                Assign assign = (Assign)expr;
                Expr left = assign.left();
                right = assign.right();
                if(!(left instanceof Local))
                    return n;
                local = (Local)left;
            } else
            if(expr instanceof Unary)
            {
                Unary unary = (Unary)expr;
                expr = unary.expr();
                if(!(expr instanceof Local))
                    return n;
                local = (Local)expr;
            } else
            {
                return n;
            }
            DataFlowItem in = getItem(eval);
            if(in == null || in.needDef(local.localInstance()))
                return n;
            if(right != null)
                return getEffects(right);
            else
                return nf.Empty(Position.COMPILER_GENERATED);
        }
        if(n instanceof Block)
        {
            Block b = (Block)n;
            List stmts = new ArrayList(b.statements());
            Iterator it = stmts.iterator();
            do
            {
                if(!it.hasNext())
                    break;
                if(it.next() instanceof Empty)
                    it.remove();
            } while(true);
            return b.statements(stmts);
        } else
        {
            return n;
        }
    }

    protected Set[] getDefUse(Node n)
    {
        Set def = new HashSet();
        Set use = new HashSet();
        if(n != null)
            n.visit(createDefUseFinder(def, use));
        return (new Set[] {
            def, use
        });
    }

    protected NodeVisitor createDefUseFinder(Set def, Set use)
    {
        return new DefUseFinder(def, use);
    }

    protected Stmt getEffects(Expr expr)
    {
        Stmt empty = nf.Empty(Position.COMPILER_GENERATED);
        if(expr == null)
            return empty;
        final List result = new LinkedList();
        final Position pos = Position.COMPILER_GENERATED;
        NodeVisitor v = new HaltingVisitor() {

            public NodeVisitor enter(Node n)
            {
                if((n instanceof Assign) || (n instanceof ProcedureCall))
                    return bypassChildren(n);
                if(n instanceof Unary)
                {
                    polyglot.ast.Unary.Operator op = ((Unary)n).operator();
                    if(op == Unary.POST_INC || op == Unary.POST_DEC || op == Unary.PRE_INC || op == Unary.PRE_INC)
                        return bypassChildren(n);
                }
                return this;
            }

            public Node leave(Node old, Node n, NodeVisitor v)
            {
                if((n instanceof Assign) || (n instanceof ProcedureCall))
                    result.add(nf.Eval(pos, (Expr)n));
                else
                if(n instanceof Unary)
                {
                    polyglot.ast.Unary.Operator op = ((Unary)n).operator();
                    if(op == Unary.POST_INC || op == Unary.POST_DEC || op == Unary.PRE_INC || op == Unary.PRE_INC)
                        result.add(nf.Eval(pos, (Expr)n));
                }
                return n;
            }

        }
;
        expr.visit(v);
        if(result.isEmpty())
            return empty;
        if(result.size() == 1)
            return (Stmt)result.get(0);
        else
            return nf.Block(Position.COMPILER_GENERATED, result);
    }
}

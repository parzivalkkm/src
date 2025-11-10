// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CFGBuilder.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.*;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.*;

// Referenced classes of package polyglot.visit:
//            CFGBuildError, FlowGraph, DataFlow

public class CFGBuilder
    implements Copy
{
    protected static class EdgeKeyTermPair
    {

        public String toString()
        {
            return "{edgeKey=" + edgeKey + ",term=" + term + "}";
        }

        FlowGraph.EdgeKey edgeKey;
        Term term;

        public EdgeKeyTermPair(FlowGraph.EdgeKey edgeKey, Term term)
        {
            this.edgeKey = edgeKey;
            this.term = term;
        }
    }


    public CFGBuilder(TypeSystem ts, FlowGraph graph, DataFlow df)
    {
        this.ts = ts;
        this.graph = graph;
        this.df = df;
        path_to_finally = Collections.EMPTY_LIST;
        outer = null;
        innermostTarget = null;
        skipInnermostCatches = false;
        errorEdgesToExitNode = false;
    }

    public TypeSystem typeSystem()
    {
        return ts;
    }

    public Object copy()
    {
        return (CFGBuilder)super.clone();
        CloneNotSupportedException e;
        e;
        throw new InternalCompilerError("Java clone() weirdness.");
    }

    public CFGBuilder push(Stmt n)
    {
        return push(n, false);
    }

    public CFGBuilder push(Stmt n, boolean skipInnermostCatches)
    {
        CFGBuilder v = (CFGBuilder)copy();
        v.outer = this;
        v.innermostTarget = n;
        v.skipInnermostCatches = skipInnermostCatches;
        return v;
    }

    public void visitBranchTarget(Branch b)
    {
        Term last = b;
        CFGBuilder last_visitor = this;
        for(CFGBuilder v = this; v != null; v = v.outer)
        {
            Term c = v.innermostTarget;
            if(c instanceof Try)
            {
                Try tr = (Try)c;
                if(tr.finallyBlock() != null)
                {
                    last_visitor = tryFinally(v, last, last_visitor, tr.finallyBlock());
                    last = tr.finallyBlock();
                }
            }
            if(b.label() != null)
            {
                if(!(c instanceof Labeled))
                    continue;
                Labeled l = (Labeled)c;
                if(!l.label().equals(b.label()))
                    continue;
                if(b.kind() == Branch.BREAK)
                {
                    edge(last_visitor, last, l, FlowGraph.EDGE_KEY_OTHER);
                } else
                {
                    Stmt s = l.statement();
                    if(s instanceof Loop)
                    {
                        Loop loop = (Loop)s;
                        edge(last_visitor, last, loop.continueTarget(), FlowGraph.EDGE_KEY_OTHER);
                    } else
                    {
                        throw new CFGBuildError("Target of continue statement must be a loop.", l.position());
                    }
                }
                return;
            }
            if(c instanceof Loop)
            {
                Loop l = (Loop)c;
                if(b.kind() == Branch.CONTINUE)
                    edge(last_visitor, last, l.continueTarget(), FlowGraph.EDGE_KEY_OTHER);
                else
                    edge(last_visitor, last, l, FlowGraph.EDGE_KEY_OTHER);
                return;
            }
            if((c instanceof Switch) && b.kind() == Branch.BREAK)
            {
                edge(last_visitor, last, c, FlowGraph.EDGE_KEY_OTHER);
                return;
            }
        }

        throw new CFGBuildError("Target of branch statement not found.", b.position());
    }

    public void visitReturn(Return r)
    {
        Term last = r;
        CFGBuilder last_visitor = this;
        for(CFGBuilder v = this; v != null; v = v.outer)
        {
            Term c = v.innermostTarget;
            if(!(c instanceof Try))
                continue;
            Try tr = (Try)c;
            if(tr.finallyBlock() != null)
            {
                last_visitor = tryFinally(v, last, last_visitor, tr.finallyBlock());
                last = tr.finallyBlock();
            }
        }

        edge(last_visitor, last, graph.exitNode(), FlowGraph.EDGE_KEY_OTHER);
    }

    public void visitGraph()
    {
        String name = StringUtil.getShortNameComponent(df.getClass().getName());
        name = name + counter++;
        if(Report.should_report("cfg", 2))
        {
            String rootName = "";
            if(graph.root() instanceof CodeDecl)
            {
                CodeDecl cd = (CodeDecl)graph.root();
                rootName = cd.codeInstance().toString() + " in " + cd.codeInstance().container().toString();
            }
            Report.report(2, "digraph CFGBuild" + name + " {");
            Report.report(2, "  label=\"CFGBuilder: " + name + "\\n" + rootName + "\"; fontsize=20; center=true; ratio=auto; size = \"8.5,11\";");
        }
        graph.peer(graph.entryNode(), Collections.EMPTY_LIST, df);
        graph.peer(graph.exitNode(), Collections.EMPTY_LIST, df);
        visitCFG(graph.root(), Collections.EMPTY_LIST);
        if(Report.should_report("cfg", 2))
            Report.report(2, "}");
    }

    public void visitCFGList(List elements, Term after)
    {
        Term prev = null;
        for(Iterator i = elements.iterator(); i.hasNext();)
        {
            Term c = (Term)i.next();
            if(prev != null)
                visitCFG(prev, c.entry());
            prev = c;
        }

        if(prev != null)
            visitCFG(prev, after);
    }

    public void visitCFG(Term a, Term succ)
    {
        visitCFG(a, FlowGraph.EDGE_KEY_OTHER, succ);
    }

    public void visitCFG(Term a, FlowGraph.EdgeKey edgeKey, Term succ)
    {
        visitCFG(a, CollectionUtil.list(new EdgeKeyTermPair(edgeKey, succ)));
    }

    public void visitCFG(Term a, FlowGraph.EdgeKey edgeKey1, Term succ1, FlowGraph.EdgeKey edgeKey2, Term succ2)
    {
        visitCFG(a, CollectionUtil.list(new EdgeKeyTermPair(edgeKey1, succ1), new EdgeKeyTermPair(edgeKey2, succ2)));
    }

    public void visitCFG(Term a, FlowGraph.EdgeKey edgeKey, List succ)
    {
        List l = new ArrayList(2 * succ.size());
        for(Iterator iter = succ.iterator(); iter.hasNext(); l.add(new EdgeKeyTermPair(edgeKey, (Term)iter.next())));
        visitCFG(a, l);
    }

    protected void visitCFG(Term a, List succs)
    {
        if(Report.should_report("cfg", 2))
            Report.report(2, "// node " + a + " -> " + succs);
        succs = a.acceptCFG(this, succs);
        EdgeKeyTermPair pair;
        for(Iterator i = succs.iterator(); i.hasNext(); edge(a, pair.term, pair.edgeKey))
            pair = (EdgeKeyTermPair)i.next();

        visitThrow(a);
    }

    public void visitThrow(Term a)
    {
        Type type;
        for(Iterator i = a.del().throwTypes(ts).iterator(); i.hasNext(); visitThrow(a, type))
            type = (Type)i.next();

        if((a instanceof Stmt) && !(a instanceof CompoundStmt) || (a instanceof Block) && ((Block)a).statements().isEmpty())
            visitThrow(a, ((Type) (ts.Error())));
    }

    public void visitThrow(Term t, Type type)
    {
        Term last = t;
        CFGBuilder last_visitor = this;
        for(CFGBuilder v = this; v != null; v = v.outer)
        {
            Term c = v.innermostTarget;
            if(!(c instanceof Try))
                continue;
            Try tr = (Try)c;
            if(!v.skipInnermostCatches)
            {
                boolean definiteCatch = false;
                Iterator i = tr.catchBlocks().iterator();
                do
                {
                    if(!i.hasNext())
                        break;
                    Catch cb = (Catch)i.next();
                    if(type.isImplicitCastValid(cb.catchType()))
                    {
                        edge(last_visitor, last, cb.entry(), new FlowGraph.ExceptionEdgeKey(type));
                        definiteCatch = true;
                    } else
                    if(cb.catchType().isImplicitCastValid(type))
                        edge(last_visitor, last, cb.entry(), new FlowGraph.ExceptionEdgeKey(cb.catchType()));
                } while(true);
                if(definiteCatch)
                    return;
            }
            if(tr.finallyBlock() != null)
            {
                last_visitor = tryFinally(v, last, last_visitor, tr.finallyBlock());
                last = tr.finallyBlock();
            }
        }

        if(errorEdgesToExitNode || !type.isSubtype(ts.Error()))
            edge(last_visitor, last, graph.exitNode(), new FlowGraph.ExceptionEdgeKey(type));
    }

    protected static CFGBuilder tryFinally(CFGBuilder v, Term last, CFGBuilder last_visitor, Block finallyBlock)
    {
        CFGBuilder v_ = v.outer.enterFinally(last);
        v_.edge(last_visitor, last, finallyBlock.entry(), FlowGraph.EDGE_KEY_OTHER);
        v_.visitCFG(finallyBlock, Collections.EMPTY_LIST);
        return v_;
    }

    protected CFGBuilder enterFinally(Term from)
    {
        CFGBuilder v = (CFGBuilder)copy();
        v.path_to_finally = new ArrayList(path_to_finally.size() + 1);
        v.path_to_finally.addAll(path_to_finally);
        v.path_to_finally.add(from);
        return v;
    }

    public void edge(Term p, Term q)
    {
        edge(this, p, q, FlowGraph.EDGE_KEY_OTHER);
    }

    public void edge(Term p, Term q, FlowGraph.EdgeKey edgeKey)
    {
        edge(this, p, q, edgeKey);
    }

    public void edge(CFGBuilder p_visitor, Term p, Term q, FlowGraph.EdgeKey edgeKey)
    {
        if(Report.should_report("cfg", 2))
            Report.report(2, "//     edge " + p + " -> " + q);
        FlowGraph.Peer pp = graph.peer(p, p_visitor.path_to_finally, df);
        FlowGraph.Peer pq = graph.peer(q, path_to_finally, df);
        if(Report.should_report("cfg", 3))
        {
            Report.report(2, pp.hashCode() + " [ label = \"" + StringUtil.escape(pp.toString()) + "\" ];");
            Report.report(2, pq.hashCode() + " [ label = \"" + StringUtil.escape(pq.toString()) + "\" ];");
        } else
        if(Report.should_report("cfg", 2))
        {
            Report.report(2, pp.hashCode() + " [ label = \"" + StringUtil.escape(pp.node.toString()) + "\" ];");
            Report.report(2, pq.hashCode() + " [ label = \"" + StringUtil.escape(pq.node.toString()) + "\" ];");
        }
        if(graph.forward())
        {
            if(Report.should_report("cfg", 2))
                Report.report(2, pp.hashCode() + " -> " + pq.hashCode() + " [label=\"" + edgeKey + "\"];");
            pp.succs.add(new FlowGraph.Edge(edgeKey, pq));
            pq.preds.add(new FlowGraph.Edge(edgeKey, pp));
        } else
        {
            if(Report.should_report("cfg", 2))
                Report.report(2, pq.hashCode() + " -> " + pp.hashCode() + " [label=\"" + edgeKey + "\"];");
            pq.succs.add(new FlowGraph.Edge(edgeKey, pp));
            pp.preds.add(new FlowGraph.Edge(edgeKey, pq));
        }
    }

    protected FlowGraph graph;
    protected TypeSystem ts;
    protected CFGBuilder outer;
    protected Stmt innermostTarget;
    protected List path_to_finally;
    protected DataFlow df;
    protected boolean skipInnermostCatches;
    protected boolean errorEdgesToExitNode;
    static int counter = 0;

}

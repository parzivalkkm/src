// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextVisitor.java

package polyglot.visit;

import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.main.Report;
import polyglot.types.Context;
import polyglot.types.TypeSystem;

// Referenced classes of package polyglot.visit:
//            ErrorHandlingVisitor, NodeVisitor

public class ContextVisitor extends ErrorHandlingVisitor
{

    public ContextVisitor(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf);
        outer = null;
        context = null;
    }

    public NodeVisitor begin()
    {
        context = job.context();
        if(context == null)
            context = ts.createContext();
        outer = null;
        return super.begin();
    }

    public Context context()
    {
        return context;
    }

    public ContextVisitor context(Context c)
    {
        ContextVisitor v = (ContextVisitor)copy();
        v.context = c;
        return v;
    }

    protected Context enterScope(Node parent, Node n)
    {
        if(parent != null)
            return parent.del().enterScope(n, context);
        else
            return n.del().enterScope(context);
    }

    protected void addDecls(Node n)
    {
        n.addDecls(context);
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(Report.should_report("visit", 5))
            Report.report(5, "enter(" + n + ")");
        ContextVisitor v = this;
        Context c = enterScope(parent, n);
        if(c != context)
        {
            v = (ContextVisitor)copy();
            v.context = c;
            v.outer = this;
            v.error = false;
        }
        return v.superEnter(parent, n);
    }

    public NodeVisitor superEnter(Node parent, Node n)
    {
        return super.enter(parent, n);
    }

    public Node leave(Node parent, Node old, Node n, NodeVisitor v)
    {
        Node m = super.leave(parent, old, n, v);
        addDecls(m);
        return m;
    }

    protected ContextVisitor outer;
    protected Context context;
}

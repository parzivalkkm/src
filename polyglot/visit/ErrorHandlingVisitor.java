// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ErrorHandlingVisitor.java

package polyglot.visit;

import polyglot.ast.*;
import polyglot.frontend.Compiler;
import polyglot.frontend.Job;
import polyglot.main.Report;
import polyglot.types.SemanticException;
import polyglot.types.TypeSystem;
import polyglot.util.ErrorQueue;

// Referenced classes of package polyglot.visit:
//            HaltingVisitor, NodeVisitor

public class ErrorHandlingVisitor extends HaltingVisitor
{

    public ErrorHandlingVisitor(Job job, TypeSystem ts, NodeFactory nf)
    {
        this.job = job;
        this.ts = ts;
        this.nf = nf;
    }

    public Job job()
    {
        return job;
    }

    public NodeVisitor begin()
    {
        error = false;
        return super.begin();
    }

    public ErrorQueue errorQueue()
    {
        return job.compiler().errorQueue();
    }

    public NodeFactory nodeFactory()
    {
        return nf;
    }

    public TypeSystem typeSystem()
    {
        return ts;
    }

    protected NodeVisitor enterCall(Node parent, Node n)
        throws SemanticException
    {
        if(Report.should_report("visit", 3))
            Report.report(3, "enter: " + parent + " -> " + n);
        return enterCall(n);
    }

    protected NodeVisitor enterCall(Node n)
        throws SemanticException
    {
        return this;
    }

    protected NodeVisitor enterError(Node n)
    {
        return this;
    }

    protected Node leaveCall(Node old, Node n, NodeVisitor v)
        throws SemanticException
    {
        return leaveCall(n);
    }

    protected Node leaveCall(Node n)
        throws SemanticException
    {
        return n;
    }

    protected boolean catchErrors(Node n)
    {
        return (n instanceof Stmt) || (n instanceof ClassMember) || (n instanceof ClassDecl) || (n instanceof Import) || (n instanceof SourceFile);
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(Report.should_report("visit", 5))
            Report.report(5, "enter(" + n + ")");
        if(catchErrors(n))
            error = false;
        return (ErrorHandlingVisitor)enterCall(parent, n);
        SemanticException e;
        e;
        if(e.getMessage() != null)
        {
            polyglot.util.Position position = e.position();
            if(position == null)
                position = n.position();
            errorQueue().enqueue(5, e.getMessage(), position);
        }
        if(!catchErrors(n))
            error = true;
        return enterError(n);
    }

    public Node leave(Node parent, Node old, Node n, NodeVisitor v)
    {
        if(!(v instanceof ErrorHandlingVisitor) || !((ErrorHandlingVisitor)v).error)
            break MISSING_BLOCK_LABEL_88;
        if(Report.should_report("visit", 5))
            Report.report(5, "leave(" + n + "): error below");
        if(catchErrors(n))
        {
            error = false;
            ((ErrorHandlingVisitor)v).error = false;
        } else
        {
            error = true;
        }
        return n;
        if(Report.should_report("visit", 5))
            Report.report(5, "leave(" + n + "): calling leaveCall");
        return leaveCall(old, n, v);
        SemanticException e;
        e;
        if(e.getMessage() != null)
        {
            polyglot.util.Position position = e.position();
            if(position == null)
                position = n.position();
            errorQueue().enqueue(5, e.getMessage(), position);
        }
        if(catchErrors(n))
        {
            error = false;
            ((ErrorHandlingVisitor)v).error = false;
        } else
        {
            error = true;
            ((ErrorHandlingVisitor)v).error = true;
        }
        return n;
    }

    protected boolean error;
    protected Job job;
    protected TypeSystem ts;
    protected NodeFactory nf;
}

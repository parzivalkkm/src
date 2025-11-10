// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VisitorPass.java

package polyglot.frontend;

import polyglot.ast.Node;
import polyglot.main.Report;
import polyglot.util.ErrorQueue;
import polyglot.util.InternalCompilerError;
import polyglot.visit.NodeVisitor;

// Referenced classes of package polyglot.frontend:
//            AbstractPass, Job, Compiler, Pass

public class VisitorPass extends AbstractPass
{

    public VisitorPass(Pass.ID id, Job job)
    {
        this(id, job, null);
    }

    public VisitorPass(Pass.ID id, Job job, NodeVisitor v)
    {
        super(id);
        this.job = job;
        this.v = v;
    }

    public void visitor(NodeVisitor v)
    {
        this.v = v;
    }

    public NodeVisitor visitor()
    {
        return v;
    }

    public boolean run()
    {
        Node ast = job.ast();
        if(ast == null)
            throw new InternalCompilerError("Null AST: did the parser run?");
        NodeVisitor v_ = v.begin();
        if(v_ != null)
        {
            ErrorQueue q = job.compiler().errorQueue();
            int nErrsBefore = q.errorCount();
            if(Report.should_report("frontend", 3))
                Report.report(3, "Running " + v_ + " on " + ast);
            ast = ast.visit(v_);
            v_.finish(ast);
            int nErrsAfter = q.errorCount();
            job.ast(ast);
            return nErrsBefore == nErrsAfter;
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return id.toString();
    }

    Job job;
    NodeVisitor v;
}

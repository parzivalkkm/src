// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AddMemberVisitor.java

package polyglot.visit;

import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.main.Report;
import polyglot.types.SemanticException;
import polyglot.types.TypeSystem;

// Referenced classes of package polyglot.visit:
//            ContextVisitor, NodeVisitor

public class AddMemberVisitor extends ContextVisitor
{

    public AddMemberVisitor(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf);
    }

    protected NodeVisitor enterCall(Node n)
        throws SemanticException
    {
        if(Report.should_report("visit", 4))
            Report.report(4, ">> AddMemberVisitor::enter " + n);
        return n.del().addMembersEnter(this);
    }

    protected Node leaveCall(Node old, Node n, NodeVisitor v)
        throws SemanticException
    {
        if(Report.should_report("visit", 4))
            Report.report(4, "<< AddMemberVisitor::leave " + n);
        return n.del().addMembers((AddMemberVisitor)v);
    }
}

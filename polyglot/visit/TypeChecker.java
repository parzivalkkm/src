// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeChecker.java

package polyglot.visit;

import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.types.SemanticException;
import polyglot.types.TypeSystem;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.visit:
//            ContextVisitor, NodeVisitor

public class TypeChecker extends ContextVisitor
{

    public TypeChecker(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf);
    }

    protected NodeVisitor enterCall(Node parent, Node n)
        throws SemanticException
    {
        return n.del().typeCheckEnter(this);
    }

    protected Node leaveCall(Node old, Node n, NodeVisitor v)
        throws SemanticException
    {
        Node m = n.del().typeCheck((TypeChecker)v);
        if((m instanceof Expr) && ((Expr)m).type() == null)
            throw new InternalCompilerError("Null type for " + m, m.position());
        else
            return m;
    }
}

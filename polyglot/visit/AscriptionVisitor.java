// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AscriptionVisitor.java

package polyglot.visit;

import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.types.*;

// Referenced classes of package polyglot.visit:
//            ContextVisitor, NodeVisitor

public class AscriptionVisitor extends ContextVisitor
{

    public AscriptionVisitor(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf);
        type = null;
        outer = null;
    }

    public AscriptionVisitor pop()
    {
        return outer;
    }

    public Type toType()
    {
        return type;
    }

    public NodeVisitor enterCall(Node parent, Node n)
        throws SemanticException
    {
        Type t = null;
        if(parent != null && (n instanceof Expr))
            t = parent.childExpectedType((Expr)n, this);
        AscriptionVisitor v = (AscriptionVisitor)copy();
        v.outer = this;
        v.type = t;
        return v;
    }

    public Expr ascribe(Expr e, Type toType)
        throws SemanticException
    {
        return e;
    }

    public Node leaveCall(Node old, Node n, NodeVisitor v)
        throws SemanticException
    {
        if(n instanceof Expr)
        {
            Expr e = (Expr)n;
            Type type = ((AscriptionVisitor)v).type;
            return ascribe(e, type);
        } else
        {
            return n;
        }
    }

    Type type;
    AscriptionVisitor outer;
}

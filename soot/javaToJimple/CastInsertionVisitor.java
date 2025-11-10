// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CastInsertionVisitor.java

package soot.javaToJimple;

import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.types.*;
import polyglot.util.Position;
import polyglot.visit.AscriptionVisitor;
import polyglot.visit.NodeVisitor;

public class CastInsertionVisitor extends AscriptionVisitor
{

    public CastInsertionVisitor(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf);
    }

    public Expr ascribe(Expr e, Type toType)
    {
        Type fromType = e.type();
        if(toType == null || toType.isVoid())
            return e;
        Position p = e.position();
        if(toType.equals(fromType))
            return e;
        if(toType.isPrimitive() && fromType.isPrimitive())
        {
            Expr newExpr;
            if(fromType.isFloat() || fromType.isLong() || fromType.isDouble())
            {
                if(toType.isFloat() || toType.isLong() || toType.isDouble() || toType.isInt())
                    newExpr = nf.Cast(p, nf.CanonicalTypeNode(p, toType), e).type(toType);
                else
                    newExpr = nf.Cast(p, nf.CanonicalTypeNode(p, toType), nf.Cast(p, nf.CanonicalTypeNode(p, ts.Int()), e).type(ts.Int())).type(toType);
            } else
            {
                newExpr = nf.Cast(p, nf.CanonicalTypeNode(p, toType), e).type(toType);
            }
            return newExpr;
        } else
        {
            return e;
        }
    }

    public Node leaveCall(Node old, Node n, NodeVisitor v)
        throws SemanticException
    {
        n = super.leaveCall(old, n, v);
        return n;
    }
}

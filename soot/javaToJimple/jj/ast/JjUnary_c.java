// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JjUnary_c.java

package soot.javaToJimple.jj.ast;

import polyglot.ast.Expr;
import polyglot.ast.Unary;
import polyglot.ext.jl.ast.Unary_c;
import polyglot.types.Type;
import polyglot.types.TypeSystem;
import polyglot.util.Position;
import polyglot.visit.AscriptionVisitor;

public class JjUnary_c extends Unary_c
{

    public JjUnary_c(Position pos, polyglot.ast.Unary.Operator op, Expr expr)
    {
        super(pos, op, expr);
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == expr)
        {
            if(op == POST_INC || op == POST_DEC || op == PRE_INC || op == PRE_DEC)
                return child.type();
            if(op == NEG || op == POS)
                return child.type();
            if(op == BIT_NOT)
                return child.type();
            if(op == NOT)
                return ts.Boolean();
        }
        return child.type();
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JjCast_c.java

package soot.javaToJimple.jj.ast;

import polyglot.ast.Expr;
import polyglot.ast.TypeNode;
import polyglot.ext.jl.ast.Cast_c;
import polyglot.types.Type;
import polyglot.types.TypeSystem;
import polyglot.util.Position;
import polyglot.visit.AscriptionVisitor;

public class JjCast_c extends Cast_c
{

    public JjCast_c(Position pos, TypeNode castType, Expr expr)
    {
        super(pos, castType, expr);
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == expr)
        {
            if(castType.type().isReference())
                return ts.Object();
            if(castType.type().isNumeric())
                return castType.type();
            if(castType.type().isBoolean())
                return ts.Boolean();
        }
        return child.type();
    }
}

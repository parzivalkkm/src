// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JjReturn_c.java

package soot.javaToJimple.jj.ast;

import polyglot.ast.Expr;
import polyglot.ext.jl.ast.Return_c;
import polyglot.types.*;
import polyglot.util.Position;
import polyglot.visit.AscriptionVisitor;

public class JjReturn_c extends Return_c
{

    public JjReturn_c(Position pos, Expr expr)
    {
        super(pos, expr);
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        if(child == expr)
        {
            Context c = av.context();
            polyglot.types.CodeInstance ci = c.currentCode();
            if(ci instanceof MethodInstance)
            {
                MethodInstance mi = (MethodInstance)ci;
                return mi.returnType();
            }
        }
        return child.type();
    }
}

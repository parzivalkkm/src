// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JjFieldAssign_c.java

package soot.javaToJimple.jj.ast;

import polyglot.ast.*;
import polyglot.ext.jl.ast.FieldAssign_c;
import polyglot.types.Type;
import polyglot.util.Position;
import polyglot.visit.AscriptionVisitor;

public class JjFieldAssign_c extends FieldAssign_c
{

    public JjFieldAssign_c(Position pos, Field left, polyglot.ast.Assign.Operator op, Expr right)
    {
        super(pos, left, op, right);
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        if(op == SHL_ASSIGN || op == SHR_ASSIGN || op == USHR_ASSIGN)
            return child.type();
        if(child == right)
            return left.type();
        else
            return child.type();
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JjFieldDecl_c.java

package soot.javaToJimple.jj.ast;

import polyglot.ast.Expr;
import polyglot.ast.TypeNode;
import polyglot.ext.jl.ast.FieldDecl_c;
import polyglot.types.Flags;
import polyglot.types.Type;
import polyglot.util.Position;
import polyglot.visit.AscriptionVisitor;

public class JjFieldDecl_c extends FieldDecl_c
{

    public JjFieldDecl_c(Position pos, Flags flags, TypeNode type, String name, Expr init)
    {
        super(pos, flags, type, name, init);
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        return type().type();
    }
}

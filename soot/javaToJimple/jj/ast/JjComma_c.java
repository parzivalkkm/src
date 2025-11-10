// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JjComma_c.java

package soot.javaToJimple.jj.ast;

import java.util.List;
import polyglot.ast.Expr;
import polyglot.ast.Term;
import polyglot.ext.jl.ast.Expr_c;
import polyglot.util.Position;
import polyglot.visit.CFGBuilder;

public class JjComma_c extends Expr_c
    implements Expr
{

    public JjComma_c(Position pos, Expr first, Expr second)
    {
        super(pos);
        this.first = first;
        this.second = second;
    }

    public Expr first()
    {
        return first;
    }

    public Expr second()
    {
        return second;
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        return succs;
    }

    public Term entry()
    {
        return first.entry();
    }

    private Expr first;
    private Expr second;
}

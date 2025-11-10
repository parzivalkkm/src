// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JjAccessField_c.java

package soot.javaToJimple.jj.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.ext.jl.ast.Expr_c;
import polyglot.util.Position;
import polyglot.visit.CFGBuilder;
import polyglot.visit.NodeVisitor;

public class JjAccessField_c extends Expr_c
    implements Expr
{

    public JjAccessField_c(Position pos, Call getMeth, Call setMeth, Field field)
    {
        super(pos);
        this.getMeth = getMeth;
        this.setMeth = setMeth;
        this.field = field;
    }

    public Call getMeth()
    {
        return getMeth;
    }

    public Call setMeth()
    {
        return setMeth;
    }

    public Field field()
    {
        return field;
    }

    public String toString()
    {
        return (new StringBuilder()).append(field).append(" ").append(getMeth).append(" ").append(setMeth).toString();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        return succs;
    }

    public Term entry()
    {
        return field.entry();
    }

    public Node visitChildren(NodeVisitor v)
    {
        visitChild(field, v);
        visitChild(getMeth, v);
        visitChild(setMeth, v);
        return this;
    }

    private Call getMeth;
    private Call setMeth;
    private Field field;
}

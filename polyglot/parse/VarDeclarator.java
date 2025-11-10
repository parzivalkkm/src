// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VarDeclarator.java

package polyglot.parse;

import polyglot.ast.Expr;
import polyglot.util.Position;

public class VarDeclarator
{

    public VarDeclarator(Position pos, String name)
    {
        this.pos = pos;
        this.name = name;
        dims = 0;
        init = null;
    }

    public Position position()
    {
        return pos;
    }

    public Position pos;
    public String name;
    public int dims;
    public Expr init;
}

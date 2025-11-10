// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IUseVisitor.java

package soot.jimple.toolkits.typing.fast;

import soot.Type;
import soot.Value;
import soot.jimple.Stmt;

public interface IUseVisitor
{

    public abstract Value visit(Value value, Type type, Stmt stmt, boolean flag);

    public Value visit(Value op, Type useType, Stmt stmt)
    {
        return visit(op, useType, stmt, false);
    }

    public abstract boolean finish();
}

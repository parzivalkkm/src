// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JjNodeFactory.java

package soot.javaToJimple.jj.ast;

import polyglot.ast.Expr;
import polyglot.ast.NodeFactory;
import polyglot.util.Position;

// Referenced classes of package soot.javaToJimple.jj.ast:
//            JjComma_c

public interface JjNodeFactory
    extends NodeFactory
{

    public abstract JjComma_c JjComma(Position position, Expr expr, Expr expr1);
}

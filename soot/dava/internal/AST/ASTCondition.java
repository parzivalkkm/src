// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTCondition.java

package soot.dava.internal.AST;

import soot.UnitPrinter;
import soot.dava.toolkits.base.AST.analysis.Analysis;

public abstract class ASTCondition
{

    public ASTCondition()
    {
    }

    public abstract void apply(Analysis analysis);

    public abstract void toString(UnitPrinter unitprinter);

    public abstract void flip();

    public abstract boolean isNotted();
}

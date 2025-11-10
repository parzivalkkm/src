// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   P2SetVisitor.java

package soot.jimple.spark.sets;

import soot.jimple.spark.pag.Node;

public abstract class P2SetVisitor
{

    public P2SetVisitor()
    {
        returnValue = false;
    }

    public abstract void visit(Node node);

    public boolean getReturnValue()
    {
        return returnValue;
    }

    protected boolean returnValue;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextVar.java

package soot.jimple.spark.geom.dataRep;

import soot.jimple.spark.pag.Node;
import soot.util.Numberable;

public abstract class ContextVar
    implements Numberable
{

    protected ContextVar()
    {
        var = null;
        id = -1;
    }

    public void setNumber(int number)
    {
        id = number;
    }

    public int getNumber()
    {
        return id;
    }

    public abstract boolean contains(ContextVar contextvar);

    public abstract boolean merge(ContextVar contextvar);

    public abstract boolean intersect(ContextVar contextvar);

    public Node var;
    public int id;
}

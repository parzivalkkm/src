// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlainConstraint.java

package soot.jimple.spark.geom.dataRep;

import java.util.Set;
import soot.jimple.spark.geom.geomPA.IVarAbstraction;
import soot.jimple.spark.pag.SparkField;
import soot.toolkits.scalar.Pair;
import soot.util.Numberable;

public class PlainConstraint
    implements Numberable
{

    public PlainConstraint()
    {
        expr = new Pair();
        otherSide = null;
        f = null;
        interCallEdges = null;
        isActive = true;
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

    public IVarAbstraction getLHS()
    {
        return (IVarAbstraction)expr.getO1();
    }

    public void setLHS(IVarAbstraction newLHS)
    {
        expr.setO1(newLHS);
    }

    public IVarAbstraction getRHS()
    {
        return (IVarAbstraction)expr.getO2();
    }

    public void setRHS(IVarAbstraction newRHS)
    {
        expr.setO2(newRHS);
    }

    public int type;
    public Pair expr;
    public IVarAbstraction otherSide;
    public int code;
    public SparkField f;
    public Set interCallEdges;
    public boolean isActive;
    private int id;
}

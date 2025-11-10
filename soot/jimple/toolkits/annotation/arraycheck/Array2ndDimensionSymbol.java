// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Array2ndDimensionSymbol.java

package soot.jimple.toolkits.annotation.arraycheck;

import java.util.HashMap;
import soot.G;

public class Array2ndDimensionSymbol
{

    public static Array2ndDimensionSymbol v(Object which)
    {
        Array2ndDimensionSymbol tdal = (Array2ndDimensionSymbol)G.v().Array2ndDimensionSymbol_pool.get(which);
        if(tdal == null)
        {
            tdal = new Array2ndDimensionSymbol(which);
            G.v().Array2ndDimensionSymbol_pool.put(which, tdal);
        }
        return tdal;
    }

    private Array2ndDimensionSymbol(Object which)
    {
        var = which;
    }

    public Object getVar()
    {
        return var;
    }

    public int hashCode()
    {
        return var.hashCode() + 1;
    }

    public boolean equals(Object other)
    {
        if(other instanceof Array2ndDimensionSymbol)
        {
            Array2ndDimensionSymbol another = (Array2ndDimensionSymbol)other;
            return var == another.var;
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append(var).append("[").toString();
    }

    private Object var;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parm.java

package soot.jimple.spark.pag;

import java.util.Map;
import soot.*;
import soot.toolkits.scalar.Pair;
import soot.util.Numberer;

// Referenced classes of package soot.jimple.spark.pag:
//            SparkField

public class Parm
    implements SparkField
{

    private Parm(SootMethod m, int i)
    {
        number = 0;
        index = i;
        method = m;
        Scene.v().getFieldNumberer().add(this);
    }

    public static Parm v(SootMethod m, int index)
    {
        Pair p = new Pair(m, new Integer(index));
        Parm ret = (Parm)G.v().Parm_pairToElement.get(p);
        if(ret == null)
            G.v().Parm_pairToElement.put(p, ret = new Parm(m, index));
        return ret;
    }

    public static final void delete()
    {
        G.v().Parm_pairToElement = null;
    }

    public String toString()
    {
        return (new StringBuilder()).append("Parm ").append(index).append(" to ").append(method).toString();
    }

    public final int getNumber()
    {
        return number;
    }

    public final void setNumber(int number)
    {
        this.number = number;
    }

    public int getIndex()
    {
        return index;
    }

    public Type getType()
    {
        if(index == -2)
            return method.getReturnType();
        else
            return method.getParameterType(index);
    }

    private final int index;
    private final SootMethod method;
    private int number;
}

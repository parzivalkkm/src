// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayElement.java

package soot.jimple.spark.pag;

import soot.*;
import soot.util.Numberer;

// Referenced classes of package soot.jimple.spark.pag:
//            SparkField

public class ArrayElement
    implements SparkField
{

    public ArrayElement(soot.Singletons.Global g)
    {
        number = 0;
    }

    public static ArrayElement v()
    {
        return G.v().soot_jimple_spark_pag_ArrayElement();
    }

    public ArrayElement()
    {
        number = 0;
        Scene.v().getFieldNumberer().add(this);
    }

    public final int getNumber()
    {
        return number;
    }

    public final void setNumber(int number)
    {
        this.number = number;
    }

    public Type getType()
    {
        return Scene.v().getObjectType();
    }

    private int number;
}

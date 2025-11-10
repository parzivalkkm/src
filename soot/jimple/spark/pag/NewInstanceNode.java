// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewInstanceNode.java

package soot.jimple.spark.pag;

import soot.Type;
import soot.Value;

// Referenced classes of package soot.jimple.spark.pag:
//            Node, PAG

public class NewInstanceNode extends Node
{

    NewInstanceNode(PAG pag, Value value, Type type)
    {
        super(pag, type);
        this.value = value;
    }

    public Value getValue()
    {
        return value;
    }

    private final Value value;
}

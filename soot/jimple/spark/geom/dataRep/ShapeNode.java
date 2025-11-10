// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeNode.java

package soot.jimple.spark.geom.dataRep;

import java.io.PrintStream;

public abstract class ShapeNode
{

    public ShapeNode()
    {
        is_new = true;
        next = null;
    }

    public abstract ShapeNode makeDuplicate();

    public abstract boolean inclusionTest(ShapeNode shapenode);

    public abstract boolean coverThisXValue(long l);

    public abstract void printSelf(PrintStream printstream);

    public abstract void copy(ShapeNode shapenode);

    public long I1;
    public long I2;
    public long E1;
    public boolean is_new;
    public ShapeNode next;
}

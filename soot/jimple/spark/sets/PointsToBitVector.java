// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PointsToBitVector.java

package soot.jimple.spark.sets;

import soot.jimple.spark.pag.Node;
import soot.util.BitVector;

public class PointsToBitVector extends BitVector
{

    public PointsToBitVector(int size)
    {
        super(size);
        refCount = 0;
    }

    public boolean add(Node n)
    {
        int num = n.getNumber();
        if(!get(num))
        {
            set(num);
            return true;
        } else
        {
            return false;
        }
    }

    public boolean contains(Node n)
    {
        return get(n.getNumber());
    }

    public boolean isSubsetOf(PointsToBitVector other)
    {
        BitVector andResult = BitVector.and(this, other);
        return andResult.equals(this);
    }

    public PointsToBitVector(PointsToBitVector other)
    {
        super(other);
        refCount = 0;
    }

    public void incRefCount()
    {
        refCount++;
    }

    public void decRefCount()
    {
        refCount--;
    }

    public boolean unused()
    {
        return refCount == 0;
    }

    private int refCount;
}

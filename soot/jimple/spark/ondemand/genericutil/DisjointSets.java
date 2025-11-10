// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DisjointSets.java

package soot.jimple.spark.ondemand.genericutil;

import java.util.Arrays;

public final class DisjointSets
{

    public DisjointSets(int numElements)
    {
        array = new int[numElements];
        Arrays.fill(array, -1);
    }

    public void union(int root1, int root2)
    {
        if(!$assertionsDisabled && array[root1] >= 0)
            throw new AssertionError();
        if(!$assertionsDisabled && array[root2] >= 0)
            throw new AssertionError();
        if(!$assertionsDisabled && root1 == root2)
            throw new AssertionError();
        if(array[root2] < array[root1])
        {
            array[root2] += array[root1];
            array[root1] = root2;
        } else
        {
            array[root1] += array[root2];
            array[root2] = root1;
        }
    }

    public int find(int x)
    {
        if(array[x] < 0)
        {
            return x;
        } else
        {
            array[x] = find(array[x]);
            return array[x];
        }
    }

    private int array[];
    static final boolean $assertionsDisabled = !soot/jimple/spark/ondemand/genericutil/DisjointSets.desiredAssertionStatus();

}

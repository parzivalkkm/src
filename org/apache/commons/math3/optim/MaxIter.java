// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MaxIter.java

package org.apache.commons.math3.optim;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;

// Referenced classes of package org.apache.commons.math3.optim:
//            OptimizationData

public class MaxIter
    implements OptimizationData
{

    public MaxIter(int max)
    {
        if(max <= 0)
        {
            throw new NotStrictlyPositiveException(Integer.valueOf(max));
        } else
        {
            maxIter = max;
            return;
        }
    }

    public int getMaxIter()
    {
        return maxIter;
    }

    public static MaxIter unlimited()
    {
        return new MaxIter(0x7fffffff);
    }

    private final int maxIter;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MaxEval.java

package org.apache.commons.math3.optim;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;

// Referenced classes of package org.apache.commons.math3.optim:
//            OptimizationData

public class MaxEval
    implements OptimizationData
{

    public MaxEval(int max)
    {
        if(max <= 0)
        {
            throw new NotStrictlyPositiveException(Integer.valueOf(max));
        } else
        {
            maxEval = max;
            return;
        }
    }

    public int getMaxEval()
    {
        return maxEval;
    }

    public static MaxEval unlimited()
    {
        return new MaxEval(0x7fffffff);
    }

    private final int maxEval;
}

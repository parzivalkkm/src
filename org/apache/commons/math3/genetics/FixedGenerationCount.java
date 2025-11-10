// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedGenerationCount.java

package org.apache.commons.math3.genetics;

import org.apache.commons.math3.exception.NumberIsTooSmallException;

// Referenced classes of package org.apache.commons.math3.genetics:
//            StoppingCondition, Population

public class FixedGenerationCount
    implements StoppingCondition
{

    public FixedGenerationCount(int maxGenerations)
        throws NumberIsTooSmallException
    {
        numGenerations = 0;
        if(maxGenerations <= 0)
        {
            throw new NumberIsTooSmallException(Integer.valueOf(maxGenerations), Integer.valueOf(1), true);
        } else
        {
            this.maxGenerations = maxGenerations;
            return;
        }
    }

    public boolean isSatisfied(Population population)
    {
        if(numGenerations < maxGenerations)
        {
            numGenerations++;
            return false;
        } else
        {
            return true;
        }
    }

    public int getNumGenerations()
    {
        return numGenerations;
    }

    private int numGenerations;
    private final int maxGenerations;
}

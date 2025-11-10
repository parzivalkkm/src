// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedGenerationCount.java

package org.apache.commons.math.genetics;


// Referenced classes of package org.apache.commons.math.genetics:
//            StoppingCondition, Population

public class FixedGenerationCount
    implements StoppingCondition
{

    public FixedGenerationCount(int maxGenerations)
    {
        numGenerations = 0;
        if(maxGenerations <= 0)
        {
            throw new IllegalArgumentException("The number of generations has to be >= 0");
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

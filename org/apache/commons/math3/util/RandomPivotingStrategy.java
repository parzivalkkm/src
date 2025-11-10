// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomPivotingStrategy.java

package org.apache.commons.math3.util;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.util:
//            PivotingStrategyInterface, MathArrays

public class RandomPivotingStrategy
    implements PivotingStrategyInterface, Serializable
{

    public RandomPivotingStrategy(RandomGenerator random)
    {
        this.random = random;
    }

    public int pivotIndex(double work[], int begin, int end)
        throws MathIllegalArgumentException
    {
        MathArrays.verifyValues(work, begin, end - begin);
        return begin + random.nextInt(end - begin - 1);
    }

    private static final long serialVersionUID = 0x13352a9L;
    private final RandomGenerator random;
}

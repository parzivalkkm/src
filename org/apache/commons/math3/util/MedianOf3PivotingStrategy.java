// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MedianOf3PivotingStrategy.java

package org.apache.commons.math3.util;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;

// Referenced classes of package org.apache.commons.math3.util:
//            PivotingStrategyInterface, MathArrays

public class MedianOf3PivotingStrategy
    implements PivotingStrategyInterface, Serializable
{

    public MedianOf3PivotingStrategy()
    {
    }

    public int pivotIndex(double work[], int begin, int end)
        throws MathIllegalArgumentException
    {
        MathArrays.verifyValues(work, begin, end - begin);
        int inclusiveEnd = end - 1;
        int middle = begin + (inclusiveEnd - begin) / 2;
        double wBegin = work[begin];
        double wMiddle = work[middle];
        double wEnd = work[inclusiveEnd];
        if(wBegin < wMiddle)
            if(wMiddle < wEnd)
                return middle;
            else
                return wBegin >= wEnd ? begin : inclusiveEnd;
        if(wBegin < wEnd)
            return begin;
        else
            return wMiddle >= wEnd ? middle : inclusiveEnd;
    }

    private static final long serialVersionUID = 0x13352a9L;
}

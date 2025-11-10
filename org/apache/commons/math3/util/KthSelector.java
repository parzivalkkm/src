// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KthSelector.java

package org.apache.commons.math3.util;

import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.math3.exception.NullArgumentException;

// Referenced classes of package org.apache.commons.math3.util:
//            MedianOf3PivotingStrategy, MathUtils, PivotingStrategyInterface, FastMath

public class KthSelector
    implements Serializable
{

    public KthSelector()
    {
        pivotingStrategy = new MedianOf3PivotingStrategy();
    }

    public KthSelector(PivotingStrategyInterface pivotingStrategy)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(pivotingStrategy);
        this.pivotingStrategy = pivotingStrategy;
    }

    public PivotingStrategyInterface getPivotingStrategy()
    {
        return pivotingStrategy;
    }

    public double select(double work[], int pivotsHeap[], int k)
    {
        int begin = 0;
        int end = work.length;
        int node = 0;
        boolean usePivotsHeap = pivotsHeap != null;
        while(end - begin > 15) 
        {
            int pivot;
            if(usePivotsHeap && node < pivotsHeap.length && pivotsHeap[node] >= 0)
            {
                pivot = pivotsHeap[node];
            } else
            {
                pivot = partition(work, begin, end, pivotingStrategy.pivotIndex(work, begin, end));
                if(usePivotsHeap && node < pivotsHeap.length)
                    pivotsHeap[node] = pivot;
            }
            if(k == pivot)
                return work[k];
            if(k < pivot)
            {
                end = pivot;
                node = FastMath.min(2 * node + 1, usePivotsHeap ? pivotsHeap.length : end);
            } else
            {
                begin = pivot + 1;
                node = FastMath.min(2 * node + 2, usePivotsHeap ? pivotsHeap.length : end);
            }
        }
        Arrays.sort(work, begin, end);
        return work[k];
    }

    private int partition(double work[], int begin, int end, int pivot)
    {
        double value = work[pivot];
        work[pivot] = work[begin];
        int i = begin + 1;
        int j = end - 1;
        do
        {
            if(i >= j)
                break;
            for(; i < j && work[j] > value; j--);
            for(; i < j && work[i] < value; i++);
            if(i < j)
            {
                double tmp = work[i];
                work[i++] = work[j];
                work[j--] = tmp;
            }
        } while(true);
        if(i >= end || work[i] > value)
            i--;
        work[begin] = work[i];
        work[i] = value;
        return i;
    }

    private static final long serialVersionUID = 0x13352a9L;
    private static final int MIN_SELECT_SIZE = 15;
    private final PivotingStrategyInterface pivotingStrategy;
}

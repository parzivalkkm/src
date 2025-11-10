// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TopKSelector.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.math.RoundingMode;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Ordering

final class TopKSelector
{

    public static TopKSelector least(int k)
    {
        return least(k, ((Comparator) (Ordering.natural())));
    }

    public static TopKSelector least(int k, Comparator comparator)
    {
        return new TopKSelector(comparator, k);
    }

    public static TopKSelector greatest(int k)
    {
        return greatest(k, ((Comparator) (Ordering.natural())));
    }

    public static TopKSelector greatest(int k, Comparator comparator)
    {
        return new TopKSelector(Ordering.from(comparator).reverse(), k);
    }

    private TopKSelector(Comparator comparator, int k)
    {
        this.comparator = (Comparator)Preconditions.checkNotNull(comparator, "comparator");
        this.k = k;
        Preconditions.checkArgument(k >= 0, "k must be nonnegative, was %s", k);
        buffer = (Object[])new Object[k * 2];
        bufferSize = 0;
        threshold = null;
    }

    public void offer(Object elem)
    {
        if(k == 0)
            return;
        if(bufferSize == 0)
        {
            buffer[0] = elem;
            threshold = elem;
            bufferSize = 1;
        } else
        if(bufferSize < k)
        {
            buffer[bufferSize++] = elem;
            if(comparator.compare(elem, threshold) > 0)
                threshold = elem;
        } else
        if(comparator.compare(elem, threshold) < 0)
        {
            buffer[bufferSize++] = elem;
            if(bufferSize == 2 * k)
                trim();
        }
    }

    private void trim()
    {
        int minThresholdPosition;
label0:
        {
            int left = 0;
            int right = 2 * k - 1;
            minThresholdPosition = 0;
            int iterations = 0;
            int maxIterations = IntMath.log2(right - left, RoundingMode.CEILING) * 3;
            do
            {
                if(left >= right)
                    break label0;
                int pivotIndex = left + right + 1 >>> 1;
                int pivotNewIndex = partition(left, right, pivotIndex);
                if(pivotNewIndex > k)
                {
                    right = pivotNewIndex - 1;
                    continue;
                }
                if(pivotNewIndex >= k)
                    break label0;
                left = Math.max(pivotNewIndex, left + 1);
                minThresholdPosition = pivotNewIndex;
            } while(++iterations < maxIterations);
            Arrays.sort(buffer, left, right, comparator);
        }
        bufferSize = k;
        threshold = buffer[minThresholdPosition];
        for(int i = minThresholdPosition + 1; i < k; i++)
            if(comparator.compare(buffer[i], threshold) > 0)
                threshold = buffer[i];

    }

    private int partition(int left, int right, int pivotIndex)
    {
        Object pivotValue = buffer[pivotIndex];
        buffer[pivotIndex] = buffer[right];
        int pivotNewIndex = left;
        for(int i = left; i < right; i++)
            if(comparator.compare(buffer[i], pivotValue) < 0)
            {
                swap(pivotNewIndex, i);
                pivotNewIndex++;
            }

        buffer[right] = buffer[pivotNewIndex];
        buffer[pivotNewIndex] = pivotValue;
        return pivotNewIndex;
    }

    private void swap(int i, int j)
    {
        Object tmp = buffer[i];
        buffer[i] = buffer[j];
        buffer[j] = tmp;
    }

    public void offerAll(Iterable elements)
    {
        offerAll(elements.iterator());
    }

    public void offerAll(Iterator elements)
    {
        for(; elements.hasNext(); offer(elements.next()));
    }

    public List topK()
    {
        Arrays.sort(buffer, 0, bufferSize, comparator);
        if(bufferSize > k)
        {
            Arrays.fill(buffer, k, buffer.length, null);
            bufferSize = k;
            threshold = buffer[k - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(buffer, bufferSize)));
    }

    private final int k;
    private final Comparator comparator;
    private final Object buffer[];
    private int bufferSize;
    private Object threshold;
}

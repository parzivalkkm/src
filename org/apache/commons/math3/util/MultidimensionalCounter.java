// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultidimensionalCounter.java

package org.apache.commons.math3.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.util:
//            MathArrays

public class MultidimensionalCounter
    implements Iterable
{
    public class Iterator
        implements java.util.Iterator
    {

        public boolean hasNext()
        {
            return count < maxCount;
        }

        public Integer next()
        {
            if(!hasNext())
                throw new NoSuchElementException();
            int i = last;
            do
            {
                if(i < 0)
                    break;
                if(counter[i] == size[i] - 1)
                {
                    counter[i] = 0;
                } else
                {
                    counter[i]++;
                    break;
                }
                i--;
            } while(true);
            return Integer.valueOf(++count);
        }

        public int getCount()
        {
            return count;
        }

        public int[] getCounts()
        {
            return MathArrays.copyOf(counter);
        }

        public int getCount(int dim)
        {
            return counter[dim];
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        private final int counter[];
        private int count;
        private final int maxCount;
        final MultidimensionalCounter this$0;

        Iterator()
        {
            this$0 = MultidimensionalCounter.this;
            super();
            counter = new int[dimension];
            count = -1;
            maxCount = totalSize - 1;
            counter[last] = -1;
        }
    }


    public transient MultidimensionalCounter(int size[])
        throws NotStrictlyPositiveException
    {
        dimension = size.length;
        this.size = MathArrays.copyOf(size);
        uniCounterOffset = new int[dimension];
        last = dimension - 1;
        int tS = size[last];
        for(int i = 0; i < last; i++)
        {
            int count = 1;
            for(int j = i + 1; j < dimension; j++)
                count *= size[j];

            uniCounterOffset[i] = count;
            tS *= size[i];
        }

        uniCounterOffset[last] = 0;
        if(tS <= 0)
        {
            throw new NotStrictlyPositiveException(Integer.valueOf(tS));
        } else
        {
            totalSize = tS;
            return;
        }
    }

    public Iterator iterator()
    {
        return new Iterator();
    }

    public int getDimension()
    {
        return dimension;
    }

    public int[] getCounts(int index)
        throws OutOfRangeException
    {
        if(index < 0 || index >= totalSize)
            throw new OutOfRangeException(Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(totalSize));
        int indices[] = new int[dimension];
        int count = 0;
        for(int i = 0; i < last; i++)
        {
            int idx = 0;
            int offset = uniCounterOffset[i];
            while(count <= index) 
            {
                count += offset;
                idx++;
            }
            idx--;
            count -= offset;
            indices[i] = idx;
        }

        indices[last] = index - count;
        return indices;
    }

    public transient int getCount(int c[])
        throws OutOfRangeException, DimensionMismatchException
    {
        if(c.length != dimension)
            throw new DimensionMismatchException(c.length, dimension);
        int count = 0;
        for(int i = 0; i < dimension; i++)
        {
            int index = c[i];
            if(index < 0 || index >= size[i])
                throw new OutOfRangeException(Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(size[i] - 1));
            count += uniCounterOffset[i] * c[i];
        }

        return count + c[last];
    }

    public int getSize()
    {
        return totalSize;
    }

    public int[] getSizes()
    {
        return MathArrays.copyOf(size);
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < dimension; i++)
            sb.append("[").append(getCount(new int[] {
                i
            })).append("]");

        return sb.toString();
    }

    public volatile java.util.Iterator iterator()
    {
        return iterator();
    }

    private final int dimension;
    private final int uniCounterOffset[];
    private final int size[];
    private final int totalSize;
    private final int last;




}

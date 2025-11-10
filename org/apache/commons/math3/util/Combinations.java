// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Combinations.java

package org.apache.commons.math3.util;

import java.io.Serializable;
import java.util.*;
import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.util:
//            CombinatoricsUtils, MathArrays, ArithmeticUtils

public class Combinations
    implements Iterable
{
    private static class LexicographicComparator
        implements Comparator, Serializable
    {

        public int compare(int c1[], int c2[])
        {
            if(c1.length != k)
                throw new DimensionMismatchException(c1.length, k);
            if(c2.length != k)
                throw new DimensionMismatchException(c2.length, k);
            int c1s[] = MathArrays.copyOf(c1);
            Arrays.sort(c1s);
            int c2s[] = MathArrays.copyOf(c2);
            Arrays.sort(c2s);
            long v1 = lexNorm(c1s);
            long v2 = lexNorm(c2s);
            if(v1 < v2)
                return -1;
            return v1 <= v2 ? 0 : 1;
        }

        private long lexNorm(int c[])
        {
            long ret = 0L;
            for(int i = 0; i < c.length; i++)
            {
                int digit = c[i];
                if(digit < 0 || digit >= n)
                    throw new OutOfRangeException(Integer.valueOf(digit), Integer.valueOf(0), Integer.valueOf(n - 1));
                ret += c[i] * ArithmeticUtils.pow(n, i);
            }

            return ret;
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((int[])x0, (int[])x1);
        }

        private static final long serialVersionUID = 0x1332c5aL;
        private final int n;
        private final int k;

        public LexicographicComparator(int n, int k)
        {
            this.n = n;
            this.k = k;
        }
    }

    private static class SingletonIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return more;
        }

        public int[] next()
        {
            if(more)
            {
                more = false;
                return singleton;
            } else
            {
                throw new NoSuchElementException();
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        private final int singleton[];
        private boolean more;

        public SingletonIterator(int singleton[])
        {
            more = true;
            this.singleton = singleton;
        }
    }

    private static class LexicographicIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return more;
        }

        public int[] next()
        {
            if(!more)
                throw new NoSuchElementException();
            int ret[] = new int[k];
            System.arraycopy(c, 1, ret, 0, k);
            int x = 0;
            if(j > 0)
            {
                x = j;
                c[j] = x;
                j--;
                return ret;
            }
            if(c[1] + 1 < c[2])
            {
                c[1]++;
                return ret;
            }
            j = 2;
            boolean stepDone = false;
            while(!stepDone) 
            {
                c[j - 1] = j - 2;
                x = c[j] + 1;
                if(x == c[j + 1])
                    j++;
                else
                    stepDone = true;
            }
            if(j > k)
            {
                more = false;
                return ret;
            } else
            {
                c[j] = x;
                j--;
                return ret;
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        private final int k;
        private final int c[];
        private boolean more;
        private int j;

        public LexicographicIterator(int n, int k)
        {
            more = true;
            this.k = k;
            c = new int[k + 3];
            if(k == 0 || k >= n)
            {
                more = false;
                return;
            }
            for(int i = 1; i <= k; i++)
                c[i] = i - 1;

            c[k + 1] = n;
            c[k + 2] = 0;
            j = k;
        }
    }

    private static final class IterationOrder extends Enum
    {

        public static IterationOrder[] values()
        {
            return (IterationOrder[])$VALUES.clone();
        }

        public static IterationOrder valueOf(String name)
        {
            return (IterationOrder)Enum.valueOf(org/apache/commons/math3/util/Combinations$IterationOrder, name);
        }

        public static final IterationOrder LEXICOGRAPHIC;
        private static final IterationOrder $VALUES[];

        static 
        {
            LEXICOGRAPHIC = new IterationOrder("LEXICOGRAPHIC", 0);
            $VALUES = (new IterationOrder[] {
                LEXICOGRAPHIC
            });
        }

        private IterationOrder(String s, int i)
        {
            super(s, i);
        }
    }


    public Combinations(int n, int k)
    {
        this(n, k, IterationOrder.LEXICOGRAPHIC);
    }

    private Combinations(int n, int k, IterationOrder iterationOrder)
    {
        CombinatoricsUtils.checkBinomial(n, k);
        this.n = n;
        this.k = k;
        this.iterationOrder = iterationOrder;
    }

    public int getN()
    {
        return n;
    }

    public int getK()
    {
        return k;
    }

    public Iterator iterator()
    {
        if(k == 0 || k == n)
            return new SingletonIterator(MathArrays.natural(k));
        static class _cls1
        {

            static final int $SwitchMap$org$apache$commons$math3$util$Combinations$IterationOrder[];

            static 
            {
                $SwitchMap$org$apache$commons$math3$util$Combinations$IterationOrder = new int[IterationOrder.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$util$Combinations$IterationOrder[IterationOrder.LEXICOGRAPHIC.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.apache.commons.math3.util.Combinations.IterationOrder[iterationOrder.ordinal()])
        {
        case 1: // '\001'
            return new LexicographicIterator(n, k);
        }
        throw new MathInternalError();
    }

    public Comparator comparator()
    {
        return new LexicographicComparator(n, k);
    }

    private final int n;
    private final int k;
    private final IterationOrder iterationOrder;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComparisonChain.java

package com.google.common.collect;

import com.google.common.primitives.*;
import java.util.Comparator;

public abstract class ComparisonChain
{
    private static final class InactiveComparisonChain extends ComparisonChain
    {

        public ComparisonChain compare(Comparable left, Comparable right)
        {
            return this;
        }

        public ComparisonChain compare(Object left, Object right, Comparator comparator)
        {
            return this;
        }

        public ComparisonChain compare(int left, int right)
        {
            return this;
        }

        public ComparisonChain compare(long left, long right)
        {
            return this;
        }

        public ComparisonChain compare(float left, float right)
        {
            return this;
        }

        public ComparisonChain compare(double left, double right)
        {
            return this;
        }

        public ComparisonChain compareTrueFirst(boolean left, boolean right)
        {
            return this;
        }

        public ComparisonChain compareFalseFirst(boolean left, boolean right)
        {
            return this;
        }

        public int result()
        {
            return result;
        }

        final int result;

        InactiveComparisonChain(int result)
        {
            this.result = result;
        }
    }


    private ComparisonChain()
    {
    }

    public static ComparisonChain start()
    {
        return ACTIVE;
    }

    public abstract ComparisonChain compare(Comparable comparable, Comparable comparable1);

    public abstract ComparisonChain compare(Object obj, Object obj1, Comparator comparator);

    public abstract ComparisonChain compare(int i, int j);

    public abstract ComparisonChain compare(long l, long l1);

    public abstract ComparisonChain compare(float f, float f1);

    public abstract ComparisonChain compare(double d, double d1);

    /**
     * @deprecated Method compare is deprecated
     */

    public final ComparisonChain compare(Boolean left, Boolean right)
    {
        return compareFalseFirst(left.booleanValue(), right.booleanValue());
    }

    public abstract ComparisonChain compareTrueFirst(boolean flag, boolean flag1);

    public abstract ComparisonChain compareFalseFirst(boolean flag, boolean flag1);

    public abstract int result();


    private static final ComparisonChain ACTIVE = new ComparisonChain() {

        public ComparisonChain compare(Comparable left, Comparable right)
        {
            return classify(left.compareTo(right));
        }

        public ComparisonChain compare(Object left, Object right, Comparator comparator)
        {
            return classify(comparator.compare(left, right));
        }

        public ComparisonChain compare(int left, int right)
        {
            return classify(Ints.compare(left, right));
        }

        public ComparisonChain compare(long left, long right)
        {
            return classify(Longs.compare(left, right));
        }

        public ComparisonChain compare(float left, float right)
        {
            return classify(Float.compare(left, right));
        }

        public ComparisonChain compare(double left, double right)
        {
            return classify(Double.compare(left, right));
        }

        public ComparisonChain compareTrueFirst(boolean left, boolean right)
        {
            return classify(Booleans.compare(right, left));
        }

        public ComparisonChain compareFalseFirst(boolean left, boolean right)
        {
            return classify(Booleans.compare(left, right));
        }

        ComparisonChain classify(int result)
        {
            return result >= 0 ? result <= 0 ? ComparisonChain.ACTIVE : ComparisonChain.GREATER : ComparisonChain.LESS;
        }

        public int result()
        {
            return 0;
        }

    }
;
    private static final ComparisonChain LESS = new InactiveComparisonChain(-1);
    private static final ComparisonChain GREATER = new InactiveComparisonChain(1);




}

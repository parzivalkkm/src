// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Cut.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Booleans;
import java.io.Serializable;
import java.util.NoSuchElementException;

// Referenced classes of package com.google.common.collect:
//            Range, BoundType, DiscreteDomain

abstract class Cut
    implements Comparable, Serializable
{
    private static final class AboveValue extends Cut
    {

        boolean isLessThan(Comparable value)
        {
            return Range.compareOrThrow(endpoint, value) < 0;
        }

        BoundType typeAsLowerBound()
        {
            return BoundType.OPEN;
        }

        BoundType typeAsUpperBound()
        {
            return BoundType.CLOSED;
        }

        Cut withLowerBoundType(BoundType boundType, DiscreteDomain domain)
        {
            static class _cls1
            {

                static final int $SwitchMap$com$google$common$collect$BoundType[];

                static 
                {
                    $SwitchMap$com$google$common$collect$BoundType = new int[BoundType.values().length];
                    try
                    {
                        $SwitchMap$com$google$common$collect$BoundType[BoundType.CLOSED.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$google$common$collect$BoundType[BoundType.OPEN.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                }
            }

            switch(_cls1..SwitchMap.com.google.common.collect.BoundType[boundType.ordinal()])
            {
            case 2: // '\002'
                return this;

            case 1: // '\001'
                Comparable next = domain.next(endpoint);
                return next != null ? belowValue(next) : Cut.belowAll();
            }
            throw new AssertionError();
        }

        Cut withUpperBoundType(BoundType boundType, DiscreteDomain domain)
        {
            switch(_cls1..SwitchMap.com.google.common.collect.BoundType[boundType.ordinal()])
            {
            case 2: // '\002'
                Comparable next = domain.next(endpoint);
                return next != null ? belowValue(next) : Cut.aboveAll();

            case 1: // '\001'
                return this;
            }
            throw new AssertionError();
        }

        void describeAsLowerBound(StringBuilder sb)
        {
            sb.append('(').append(endpoint);
        }

        void describeAsUpperBound(StringBuilder sb)
        {
            sb.append(endpoint).append(']');
        }

        Comparable leastValueAbove(DiscreteDomain domain)
        {
            return domain.next(endpoint);
        }

        Comparable greatestValueBelow(DiscreteDomain domain)
        {
            return endpoint;
        }

        Cut canonical(DiscreteDomain domain)
        {
            Comparable next = leastValueAbove(domain);
            return next == null ? Cut.aboveAll() : belowValue(next);
        }

        public int hashCode()
        {
            return ~endpoint.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append("/").append(endpoint).append("\\").toString();
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((Cut)obj);
        }

        private static final long serialVersionUID = 0L;

        AboveValue(Comparable endpoint)
        {
            super((Comparable)Preconditions.checkNotNull(endpoint));
        }
    }

    private static final class BelowValue extends Cut
    {

        boolean isLessThan(Comparable value)
        {
            return Range.compareOrThrow(endpoint, value) <= 0;
        }

        BoundType typeAsLowerBound()
        {
            return BoundType.CLOSED;
        }

        BoundType typeAsUpperBound()
        {
            return BoundType.OPEN;
        }

        Cut withLowerBoundType(BoundType boundType, DiscreteDomain domain)
        {
            switch(_cls1..SwitchMap.com.google.common.collect.BoundType[boundType.ordinal()])
            {
            case 1: // '\001'
                return this;

            case 2: // '\002'
                Comparable previous = domain.previous(endpoint);
                return ((Cut) (previous != null ? new AboveValue(previous) : Cut.belowAll()));
            }
            throw new AssertionError();
        }

        Cut withUpperBoundType(BoundType boundType, DiscreteDomain domain)
        {
            switch(_cls1..SwitchMap.com.google.common.collect.BoundType[boundType.ordinal()])
            {
            case 1: // '\001'
                Comparable previous = domain.previous(endpoint);
                return ((Cut) (previous != null ? new AboveValue(previous) : Cut.aboveAll()));

            case 2: // '\002'
                return this;
            }
            throw new AssertionError();
        }

        void describeAsLowerBound(StringBuilder sb)
        {
            sb.append('[').append(endpoint);
        }

        void describeAsUpperBound(StringBuilder sb)
        {
            sb.append(endpoint).append(')');
        }

        Comparable leastValueAbove(DiscreteDomain domain)
        {
            return endpoint;
        }

        Comparable greatestValueBelow(DiscreteDomain domain)
        {
            return domain.previous(endpoint);
        }

        public int hashCode()
        {
            return endpoint.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append("\\").append(endpoint).append("/").toString();
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((Cut)obj);
        }

        private static final long serialVersionUID = 0L;

        BelowValue(Comparable endpoint)
        {
            super((Comparable)Preconditions.checkNotNull(endpoint));
        }
    }

    private static final class AboveAll extends Cut
    {

        Comparable endpoint()
        {
            throw new IllegalStateException("range unbounded on this side");
        }

        boolean isLessThan(Comparable value)
        {
            return false;
        }

        BoundType typeAsLowerBound()
        {
            throw new AssertionError("this statement should be unreachable");
        }

        BoundType typeAsUpperBound()
        {
            throw new IllegalStateException();
        }

        Cut withLowerBoundType(BoundType boundType, DiscreteDomain domain)
        {
            throw new AssertionError("this statement should be unreachable");
        }

        Cut withUpperBoundType(BoundType boundType, DiscreteDomain domain)
        {
            throw new IllegalStateException();
        }

        void describeAsLowerBound(StringBuilder sb)
        {
            throw new AssertionError();
        }

        void describeAsUpperBound(StringBuilder sb)
        {
            sb.append("+\u221E)");
        }

        Comparable leastValueAbove(DiscreteDomain domain)
        {
            throw new AssertionError();
        }

        Comparable greatestValueBelow(DiscreteDomain domain)
        {
            return domain.maxValue();
        }

        public int compareTo(Cut o)
        {
            return o != this ? 1 : 0;
        }

        public int hashCode()
        {
            return System.identityHashCode(this);
        }

        public String toString()
        {
            return "+\u221E";
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((Cut)obj);
        }

        private static final AboveAll INSTANCE = new AboveAll();
        private static final long serialVersionUID = 0L;



        private AboveAll()
        {
            super(null);
        }
    }

    private static final class BelowAll extends Cut
    {

        Comparable endpoint()
        {
            throw new IllegalStateException("range unbounded on this side");
        }

        boolean isLessThan(Comparable value)
        {
            return true;
        }

        BoundType typeAsLowerBound()
        {
            throw new IllegalStateException();
        }

        BoundType typeAsUpperBound()
        {
            throw new AssertionError("this statement should be unreachable");
        }

        Cut withLowerBoundType(BoundType boundType, DiscreteDomain domain)
        {
            throw new IllegalStateException();
        }

        Cut withUpperBoundType(BoundType boundType, DiscreteDomain domain)
        {
            throw new AssertionError("this statement should be unreachable");
        }

        void describeAsLowerBound(StringBuilder sb)
        {
            sb.append("(-\u221E");
        }

        void describeAsUpperBound(StringBuilder sb)
        {
            throw new AssertionError();
        }

        Comparable leastValueAbove(DiscreteDomain domain)
        {
            return domain.minValue();
        }

        Comparable greatestValueBelow(DiscreteDomain domain)
        {
            throw new AssertionError();
        }

        Cut canonical(DiscreteDomain domain)
        {
            try
            {
                return Cut.belowValue(domain.minValue());
            }
            catch(NoSuchElementException e)
            {
                return this;
            }
        }

        public int compareTo(Cut o)
        {
            return o != this ? -1 : 0;
        }

        public int hashCode()
        {
            return System.identityHashCode(this);
        }

        public String toString()
        {
            return "-\u221E";
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((Cut)obj);
        }

        private static final BelowAll INSTANCE = new BelowAll();
        private static final long serialVersionUID = 0L;



        private BelowAll()
        {
            super(null);
        }
    }


    Cut(Comparable endpoint)
    {
        this.endpoint = endpoint;
    }

    abstract boolean isLessThan(Comparable comparable);

    abstract BoundType typeAsLowerBound();

    abstract BoundType typeAsUpperBound();

    abstract Cut withLowerBoundType(BoundType boundtype, DiscreteDomain discretedomain);

    abstract Cut withUpperBoundType(BoundType boundtype, DiscreteDomain discretedomain);

    abstract void describeAsLowerBound(StringBuilder stringbuilder);

    abstract void describeAsUpperBound(StringBuilder stringbuilder);

    abstract Comparable leastValueAbove(DiscreteDomain discretedomain);

    abstract Comparable greatestValueBelow(DiscreteDomain discretedomain);

    Cut canonical(DiscreteDomain domain)
    {
        return this;
    }

    public int compareTo(Cut that)
    {
        if(that == belowAll())
            return 1;
        if(that == aboveAll())
            return -1;
        int result = Range.compareOrThrow(endpoint, that.endpoint);
        if(result != 0)
            return result;
        else
            return Booleans.compare(this instanceof AboveValue, that instanceof AboveValue);
    }

    Comparable endpoint()
    {
        return endpoint;
    }

    public boolean equals(Object obj)
    {
        if(obj instanceof Cut)
        {
            Cut that = (Cut)obj;
            try
            {
                int compareResult = compareTo(that);
                return compareResult == 0;
            }
            catch(ClassCastException classcastexception) { }
        }
        return false;
    }

    public abstract int hashCode();

    static Cut belowAll()
    {
        return BelowAll.INSTANCE;
    }

    static Cut aboveAll()
    {
        return AboveAll.INSTANCE;
    }

    static Cut belowValue(Comparable endpoint)
    {
        return new BelowValue(endpoint);
    }

    static Cut aboveValue(Comparable endpoint)
    {
        return new AboveValue(endpoint);
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((Cut)obj);
    }

    final Comparable endpoint;
    private static final long serialVersionUID = 0L;
}

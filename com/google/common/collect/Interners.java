// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Interners.java

package com.google.common.collect;

import com.google.common.base.*;

// Referenced classes of package com.google.common.collect:
//            Interner, MapMaker, MapMakerInternalMap

public final class Interners
{
    private static class InternerFunction
        implements Function
    {

        public Object apply(Object input)
        {
            return interner.intern(input);
        }

        public int hashCode()
        {
            return interner.hashCode();
        }

        public boolean equals(Object other)
        {
            if(other instanceof InternerFunction)
            {
                InternerFunction that = (InternerFunction)other;
                return interner.equals(that.interner);
            } else
            {
                return false;
            }
        }

        private final Interner interner;

        public InternerFunction(Interner interner)
        {
            this.interner = interner;
        }
    }

    static final class InternerImpl
        implements Interner
    {

        public Object intern(Object sample)
        {
            MapMaker.Dummy sneaky;
            do
            {
                MapMakerInternalMap.InternalEntry entry = map.getEntry(sample);
                if(entry != null)
                {
                    Object canonical = entry.getKey();
                    if(canonical != null)
                        return canonical;
                }
                sneaky = (MapMaker.Dummy)map.putIfAbsent(sample, MapMaker.Dummy.VALUE);
            } while(sneaky != null);
            return sample;
        }

        final MapMakerInternalMap map;

        private InternerImpl(MapMaker mapMaker)
        {
            map = MapMakerInternalMap.createWithDummyValues(mapMaker.keyEquivalence(Equivalence.equals()));
        }

    }

    public static class InternerBuilder
    {

        public InternerBuilder strong()
        {
            strong = true;
            return this;
        }

        public InternerBuilder weak()
        {
            strong = false;
            return this;
        }

        public InternerBuilder concurrencyLevel(int concurrencyLevel)
        {
            mapMaker.concurrencyLevel(concurrencyLevel);
            return this;
        }

        public Interner build()
        {
            if(!strong)
                mapMaker.weakKeys();
            return new InternerImpl(mapMaker);
        }

        private final MapMaker mapMaker;
        private boolean strong;

        private InternerBuilder()
        {
            mapMaker = new MapMaker();
            strong = true;
        }

    }


    private Interners()
    {
    }

    public static InternerBuilder newBuilder()
    {
        return new InternerBuilder();
    }

    public static Interner newStrongInterner()
    {
        return newBuilder().strong().build();
    }

    public static Interner newWeakInterner()
    {
        return newBuilder().weak().build();
    }

    public static Function asFunction(Interner interner)
    {
        return new InternerFunction((Interner)Preconditions.checkNotNull(interner));
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapMaker.java

package com.google.common.collect;

import com.google.common.base.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

// Referenced classes of package com.google.common.collect:
//            MapMakerInternalMap

public final class MapMaker
{
    static final class Dummy extends Enum
    {

        public static Dummy[] values()
        {
            return (Dummy[])$VALUES.clone();
        }

        public static Dummy valueOf(String name)
        {
            return (Dummy)Enum.valueOf(com/google/common/collect/MapMaker$Dummy, name);
        }

        public static final Dummy VALUE;
        private static final Dummy $VALUES[];

        static 
        {
            VALUE = new Dummy("VALUE", 0);
            $VALUES = (new Dummy[] {
                VALUE
            });
        }

        private Dummy(String s, int i)
        {
            super(s, i);
        }
    }


    public MapMaker()
    {
        initialCapacity = -1;
        concurrencyLevel = -1;
    }

    MapMaker keyEquivalence(Equivalence equivalence)
    {
        Preconditions.checkState(keyEquivalence == null, "key equivalence was already set to %s", keyEquivalence);
        keyEquivalence = (Equivalence)Preconditions.checkNotNull(equivalence);
        useCustomMap = true;
        return this;
    }

    Equivalence getKeyEquivalence()
    {
        return (Equivalence)MoreObjects.firstNonNull(keyEquivalence, getKeyStrength().defaultEquivalence());
    }

    public MapMaker initialCapacity(int initialCapacity)
    {
        Preconditions.checkState(this.initialCapacity == -1, "initial capacity was already set to %s", this.initialCapacity);
        Preconditions.checkArgument(initialCapacity >= 0);
        this.initialCapacity = initialCapacity;
        return this;
    }

    int getInitialCapacity()
    {
        return initialCapacity != -1 ? initialCapacity : 16;
    }

    public MapMaker concurrencyLevel(int concurrencyLevel)
    {
        Preconditions.checkState(this.concurrencyLevel == -1, "concurrency level was already set to %s", this.concurrencyLevel);
        Preconditions.checkArgument(concurrencyLevel > 0);
        this.concurrencyLevel = concurrencyLevel;
        return this;
    }

    int getConcurrencyLevel()
    {
        return concurrencyLevel != -1 ? concurrencyLevel : 4;
    }

    public MapMaker weakKeys()
    {
        return setKeyStrength(MapMakerInternalMap.Strength.WEAK);
    }

    MapMaker setKeyStrength(MapMakerInternalMap.Strength strength)
    {
        Preconditions.checkState(keyStrength == null, "Key strength was already set to %s", keyStrength);
        keyStrength = (MapMakerInternalMap.Strength)Preconditions.checkNotNull(strength);
        if(strength != MapMakerInternalMap.Strength.STRONG)
            useCustomMap = true;
        return this;
    }

    MapMakerInternalMap.Strength getKeyStrength()
    {
        return (MapMakerInternalMap.Strength)MoreObjects.firstNonNull(keyStrength, MapMakerInternalMap.Strength.STRONG);
    }

    public MapMaker weakValues()
    {
        return setValueStrength(MapMakerInternalMap.Strength.WEAK);
    }

    MapMaker setValueStrength(MapMakerInternalMap.Strength strength)
    {
        Preconditions.checkState(valueStrength == null, "Value strength was already set to %s", valueStrength);
        valueStrength = (MapMakerInternalMap.Strength)Preconditions.checkNotNull(strength);
        if(strength != MapMakerInternalMap.Strength.STRONG)
            useCustomMap = true;
        return this;
    }

    MapMakerInternalMap.Strength getValueStrength()
    {
        return (MapMakerInternalMap.Strength)MoreObjects.firstNonNull(valueStrength, MapMakerInternalMap.Strength.STRONG);
    }

    public ConcurrentMap makeMap()
    {
        if(!useCustomMap)
            return new ConcurrentHashMap(getInitialCapacity(), 0.75F, getConcurrencyLevel());
        else
            return MapMakerInternalMap.create(this);
    }

    public String toString()
    {
        com.google.common.base.MoreObjects.ToStringHelper s = MoreObjects.toStringHelper(this);
        if(initialCapacity != -1)
            s.add("initialCapacity", initialCapacity);
        if(concurrencyLevel != -1)
            s.add("concurrencyLevel", concurrencyLevel);
        if(keyStrength != null)
            s.add("keyStrength", Ascii.toLowerCase(keyStrength.toString()));
        if(valueStrength != null)
            s.add("valueStrength", Ascii.toLowerCase(valueStrength.toString()));
        if(keyEquivalence != null)
            s.addValue("keyEquivalence");
        return s.toString();
    }

    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private static final int DEFAULT_CONCURRENCY_LEVEL = 4;
    static final int UNSET_INT = -1;
    boolean useCustomMap;
    int initialCapacity;
    int concurrencyLevel;
    MapMakerInternalMap.Strength keyStrength;
    MapMakerInternalMap.Strength valueStrength;
    Equivalence keyEquivalence;
}

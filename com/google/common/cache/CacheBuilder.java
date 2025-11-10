// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CacheBuilder.java

package com.google.common.cache;

import com.google.common.base.*;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.cache:
//            Weigher, RemovalListener, CacheStats, CacheBuilderSpec, 
//            LocalCache, AbstractCache, CacheLoader, LoadingCache, 
//            Cache, RemovalNotification

public final class CacheBuilder
{
    static final class OneWeigher extends Enum
        implements Weigher
    {

        public static OneWeigher[] values()
        {
            return (OneWeigher[])$VALUES.clone();
        }

        public static OneWeigher valueOf(String name)
        {
            return (OneWeigher)Enum.valueOf(com/google/common/cache/CacheBuilder$OneWeigher, name);
        }

        public int weigh(Object key, Object value)
        {
            return 1;
        }

        public static final OneWeigher INSTANCE;
        private static final OneWeigher $VALUES[];

        static 
        {
            INSTANCE = new OneWeigher("INSTANCE", 0);
            $VALUES = (new OneWeigher[] {
                INSTANCE
            });
        }

        private OneWeigher(String s, int i)
        {
            super(s, i);
        }
    }

    static final class NullListener extends Enum
        implements RemovalListener
    {

        public static NullListener[] values()
        {
            return (NullListener[])$VALUES.clone();
        }

        public static NullListener valueOf(String name)
        {
            return (NullListener)Enum.valueOf(com/google/common/cache/CacheBuilder$NullListener, name);
        }

        public void onRemoval(RemovalNotification removalnotification)
        {
        }

        public static final NullListener INSTANCE;
        private static final NullListener $VALUES[];

        static 
        {
            INSTANCE = new NullListener("INSTANCE", 0);
            $VALUES = (new NullListener[] {
                INSTANCE
            });
        }

        private NullListener(String s, int i)
        {
            super(s, i);
        }
    }


    private CacheBuilder()
    {
        strictParsing = true;
        initialCapacity = -1;
        concurrencyLevel = -1;
        maximumSize = -1L;
        maximumWeight = -1L;
        expireAfterWriteNanos = -1L;
        expireAfterAccessNanos = -1L;
        refreshNanos = -1L;
        statsCounterSupplier = NULL_STATS_COUNTER;
    }

    public static CacheBuilder newBuilder()
    {
        return new CacheBuilder();
    }

    public static CacheBuilder from(CacheBuilderSpec spec)
    {
        return spec.toCacheBuilder().lenientParsing();
    }

    public static CacheBuilder from(String spec)
    {
        return from(CacheBuilderSpec.parse(spec));
    }

    CacheBuilder lenientParsing()
    {
        strictParsing = false;
        return this;
    }

    CacheBuilder keyEquivalence(Equivalence equivalence)
    {
        Preconditions.checkState(keyEquivalence == null, "key equivalence was already set to %s", keyEquivalence);
        keyEquivalence = (Equivalence)Preconditions.checkNotNull(equivalence);
        return this;
    }

    Equivalence getKeyEquivalence()
    {
        return (Equivalence)MoreObjects.firstNonNull(keyEquivalence, getKeyStrength().defaultEquivalence());
    }

    CacheBuilder valueEquivalence(Equivalence equivalence)
    {
        Preconditions.checkState(valueEquivalence == null, "value equivalence was already set to %s", valueEquivalence);
        valueEquivalence = (Equivalence)Preconditions.checkNotNull(equivalence);
        return this;
    }

    Equivalence getValueEquivalence()
    {
        return (Equivalence)MoreObjects.firstNonNull(valueEquivalence, getValueStrength().defaultEquivalence());
    }

    public CacheBuilder initialCapacity(int initialCapacity)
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

    public CacheBuilder concurrencyLevel(int concurrencyLevel)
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

    public CacheBuilder maximumSize(long maximumSize)
    {
        Preconditions.checkState(this.maximumSize == -1L, "maximum size was already set to %s", this.maximumSize);
        Preconditions.checkState(maximumWeight == -1L, "maximum weight was already set to %s", maximumWeight);
        Preconditions.checkState(weigher == null, "maximum size can not be combined with weigher");
        Preconditions.checkArgument(maximumSize >= 0L, "maximum size must not be negative");
        this.maximumSize = maximumSize;
        return this;
    }

    public CacheBuilder maximumWeight(long maximumWeight)
    {
        Preconditions.checkState(this.maximumWeight == -1L, "maximum weight was already set to %s", this.maximumWeight);
        Preconditions.checkState(maximumSize == -1L, "maximum size was already set to %s", maximumSize);
        this.maximumWeight = maximumWeight;
        Preconditions.checkArgument(maximumWeight >= 0L, "maximum weight must not be negative");
        return this;
    }

    public CacheBuilder weigher(Weigher weigher)
    {
        Preconditions.checkState(this.weigher == null);
        if(strictParsing)
            Preconditions.checkState(maximumSize == -1L, "weigher can not be combined with maximum size", maximumSize);
        CacheBuilder me = this;
        me.weigher = (Weigher)Preconditions.checkNotNull(weigher);
        return me;
    }

    long getMaximumWeight()
    {
        if(expireAfterWriteNanos == 0L || expireAfterAccessNanos == 0L)
            return 0L;
        else
            return weigher != null ? maximumWeight : maximumSize;
    }

    Weigher getWeigher()
    {
        return (Weigher)MoreObjects.firstNonNull(weigher, OneWeigher.INSTANCE);
    }

    public CacheBuilder weakKeys()
    {
        return setKeyStrength(LocalCache.Strength.WEAK);
    }

    CacheBuilder setKeyStrength(LocalCache.Strength strength)
    {
        Preconditions.checkState(keyStrength == null, "Key strength was already set to %s", keyStrength);
        keyStrength = (LocalCache.Strength)Preconditions.checkNotNull(strength);
        return this;
    }

    LocalCache.Strength getKeyStrength()
    {
        return (LocalCache.Strength)MoreObjects.firstNonNull(keyStrength, LocalCache.Strength.STRONG);
    }

    public CacheBuilder weakValues()
    {
        return setValueStrength(LocalCache.Strength.WEAK);
    }

    public CacheBuilder softValues()
    {
        return setValueStrength(LocalCache.Strength.SOFT);
    }

    CacheBuilder setValueStrength(LocalCache.Strength strength)
    {
        Preconditions.checkState(valueStrength == null, "Value strength was already set to %s", valueStrength);
        valueStrength = (LocalCache.Strength)Preconditions.checkNotNull(strength);
        return this;
    }

    LocalCache.Strength getValueStrength()
    {
        return (LocalCache.Strength)MoreObjects.firstNonNull(valueStrength, LocalCache.Strength.STRONG);
    }

    public CacheBuilder expireAfterWrite(long duration, TimeUnit unit)
    {
        Preconditions.checkState(expireAfterWriteNanos == -1L, "expireAfterWrite was already set to %s ns", expireAfterWriteNanos);
        Preconditions.checkArgument(duration >= 0L, "duration cannot be negative: %s %s", duration, unit);
        expireAfterWriteNanos = unit.toNanos(duration);
        return this;
    }

    long getExpireAfterWriteNanos()
    {
        return expireAfterWriteNanos != -1L ? expireAfterWriteNanos : 0L;
    }

    public CacheBuilder expireAfterAccess(long duration, TimeUnit unit)
    {
        Preconditions.checkState(expireAfterAccessNanos == -1L, "expireAfterAccess was already set to %s ns", expireAfterAccessNanos);
        Preconditions.checkArgument(duration >= 0L, "duration cannot be negative: %s %s", duration, unit);
        expireAfterAccessNanos = unit.toNanos(duration);
        return this;
    }

    long getExpireAfterAccessNanos()
    {
        return expireAfterAccessNanos != -1L ? expireAfterAccessNanos : 0L;
    }

    public CacheBuilder refreshAfterWrite(long duration, TimeUnit unit)
    {
        Preconditions.checkNotNull(unit);
        Preconditions.checkState(refreshNanos == -1L, "refresh was already set to %s ns", refreshNanos);
        Preconditions.checkArgument(duration > 0L, "duration must be positive: %s %s", duration, unit);
        refreshNanos = unit.toNanos(duration);
        return this;
    }

    long getRefreshNanos()
    {
        return refreshNanos != -1L ? refreshNanos : 0L;
    }

    public CacheBuilder ticker(Ticker ticker)
    {
        Preconditions.checkState(this.ticker == null);
        this.ticker = (Ticker)Preconditions.checkNotNull(ticker);
        return this;
    }

    Ticker getTicker(boolean recordsTime)
    {
        if(ticker != null)
            return ticker;
        else
            return recordsTime ? Ticker.systemTicker() : NULL_TICKER;
    }

    public CacheBuilder removalListener(RemovalListener listener)
    {
        Preconditions.checkState(removalListener == null);
        CacheBuilder me = this;
        me.removalListener = (RemovalListener)Preconditions.checkNotNull(listener);
        return me;
    }

    RemovalListener getRemovalListener()
    {
        return (RemovalListener)MoreObjects.firstNonNull(removalListener, NullListener.INSTANCE);
    }

    public CacheBuilder recordStats()
    {
        statsCounterSupplier = CACHE_STATS_COUNTER;
        return this;
    }

    boolean isRecordingStats()
    {
        return statsCounterSupplier == CACHE_STATS_COUNTER;
    }

    Supplier getStatsCounterSupplier()
    {
        return statsCounterSupplier;
    }

    public LoadingCache build(CacheLoader loader)
    {
        checkWeightWithWeigher();
        return new LocalCache.LocalLoadingCache(this, loader);
    }

    public Cache build()
    {
        checkWeightWithWeigher();
        checkNonLoadingCache();
        return new LocalCache.LocalManualCache(this);
    }

    private void checkNonLoadingCache()
    {
        Preconditions.checkState(refreshNanos == -1L, "refreshAfterWrite requires a LoadingCache");
    }

    private void checkWeightWithWeigher()
    {
        if(weigher == null)
            Preconditions.checkState(maximumWeight == -1L, "maximumWeight requires weigher");
        else
        if(strictParsing)
            Preconditions.checkState(maximumWeight != -1L, "weigher requires maximumWeight");
        else
        if(maximumWeight == -1L)
            logger.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
    }

    public String toString()
    {
        com.google.common.base.MoreObjects.ToStringHelper s = MoreObjects.toStringHelper(this);
        if(initialCapacity != -1)
            s.add("initialCapacity", initialCapacity);
        if(concurrencyLevel != -1)
            s.add("concurrencyLevel", concurrencyLevel);
        if(maximumSize != -1L)
            s.add("maximumSize", maximumSize);
        if(maximumWeight != -1L)
            s.add("maximumWeight", maximumWeight);
        if(expireAfterWriteNanos != -1L)
            s.add("expireAfterWrite", (new StringBuilder()).append(expireAfterWriteNanos).append("ns").toString());
        if(expireAfterAccessNanos != -1L)
            s.add("expireAfterAccess", (new StringBuilder()).append(expireAfterAccessNanos).append("ns").toString());
        if(keyStrength != null)
            s.add("keyStrength", Ascii.toLowerCase(keyStrength.toString()));
        if(valueStrength != null)
            s.add("valueStrength", Ascii.toLowerCase(valueStrength.toString()));
        if(keyEquivalence != null)
            s.addValue("keyEquivalence");
        if(valueEquivalence != null)
            s.addValue("valueEquivalence");
        if(removalListener != null)
            s.addValue("removalListener");
        return s.toString();
    }

    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private static final int DEFAULT_CONCURRENCY_LEVEL = 4;
    private static final int DEFAULT_EXPIRATION_NANOS = 0;
    private static final int DEFAULT_REFRESH_NANOS = 0;
    static final Supplier NULL_STATS_COUNTER = Suppliers.ofInstance(new AbstractCache.StatsCounter() {

        public void recordHits(int i)
        {
        }

        public void recordMisses(int i)
        {
        }

        public void recordLoadSuccess(long l)
        {
        }

        public void recordLoadException(long l)
        {
        }

        public void recordEviction()
        {
        }

        public CacheStats snapshot()
        {
            return CacheBuilder.EMPTY_STATS;
        }

    }
);
    static final CacheStats EMPTY_STATS = new CacheStats(0L, 0L, 0L, 0L, 0L, 0L);
    static final Supplier CACHE_STATS_COUNTER = new Supplier() {

        public AbstractCache.StatsCounter get()
        {
            return new AbstractCache.SimpleStatsCounter();
        }

        public volatile Object get()
        {
            return get();
        }

    }
;
    static final Ticker NULL_TICKER = new Ticker() {

        public long read()
        {
            return 0L;
        }

    }
;
    private static final Logger logger = Logger.getLogger(com/google/common/cache/CacheBuilder.getName());
    static final int UNSET_INT = -1;
    boolean strictParsing;
    int initialCapacity;
    int concurrencyLevel;
    long maximumSize;
    long maximumWeight;
    Weigher weigher;
    LocalCache.Strength keyStrength;
    LocalCache.Strength valueStrength;
    long expireAfterWriteNanos;
    long expireAfterAccessNanos;
    long refreshNanos;
    Equivalence keyEquivalence;
    Equivalence valueEquivalence;
    RemovalListener removalListener;
    Ticker ticker;
    Supplier statsCounterSupplier;

}

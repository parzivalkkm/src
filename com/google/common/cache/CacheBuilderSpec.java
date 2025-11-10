// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CacheBuilderSpec.java

package com.google.common.cache;

import com.google.common.base.*;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.*;
import java.util.concurrent.TimeUnit;

// Referenced classes of package com.google.common.cache:
//            CacheBuilder, LocalCache

public final class CacheBuilderSpec
{
    static class RefreshDurationParser extends DurationParser
    {

        protected void parseDuration(CacheBuilderSpec spec, long duration, TimeUnit unit)
        {
            Preconditions.checkArgument(spec.refreshTimeUnit == null, "refreshAfterWrite already set");
            spec.refreshDuration = duration;
            spec.refreshTimeUnit = unit;
        }

        RefreshDurationParser()
        {
        }
    }

    static class WriteDurationParser extends DurationParser
    {

        protected void parseDuration(CacheBuilderSpec spec, long duration, TimeUnit unit)
        {
            Preconditions.checkArgument(spec.writeExpirationTimeUnit == null, "expireAfterWrite already set");
            spec.writeExpirationDuration = duration;
            spec.writeExpirationTimeUnit = unit;
        }

        WriteDurationParser()
        {
        }
    }

    static class AccessDurationParser extends DurationParser
    {

        protected void parseDuration(CacheBuilderSpec spec, long duration, TimeUnit unit)
        {
            Preconditions.checkArgument(spec.accessExpirationTimeUnit == null, "expireAfterAccess already set");
            spec.accessExpirationDuration = duration;
            spec.accessExpirationTimeUnit = unit;
        }

        AccessDurationParser()
        {
        }
    }

    static abstract class DurationParser
        implements ValueParser
    {

        protected abstract void parseDuration(CacheBuilderSpec cachebuilderspec, long l, TimeUnit timeunit);

        public void parse(CacheBuilderSpec spec, String key, String value)
        {
            Preconditions.checkArgument(value != null && !value.isEmpty(), "value of key %s omitted", key);
            try
            {
                char lastChar = value.charAt(value.length() - 1);
                TimeUnit timeUnit;
                switch(lastChar)
                {
                case 100: // 'd'
                    timeUnit = TimeUnit.DAYS;
                    break;

                case 104: // 'h'
                    timeUnit = TimeUnit.HOURS;
                    break;

                case 109: // 'm'
                    timeUnit = TimeUnit.MINUTES;
                    break;

                case 115: // 's'
                    timeUnit = TimeUnit.SECONDS;
                    break;

                default:
                    throw new IllegalArgumentException(CacheBuilderSpec.format("key %s invalid format.  was %s, must end with one of [dDhHmMsS]", new Object[] {
                        key, value
                    }));
                }
                long duration = Long.parseLong(value.substring(0, value.length() - 1));
                parseDuration(spec, duration, timeUnit);
            }
            catch(NumberFormatException e)
            {
                throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", new Object[] {
                    key, value
                }));
            }
        }

        DurationParser()
        {
        }
    }

    static class RecordStatsParser
        implements ValueParser
    {

        public void parse(CacheBuilderSpec spec, String key, String value)
        {
            Preconditions.checkArgument(value == null, "recordStats does not take values");
            Preconditions.checkArgument(spec.recordStats == null, "recordStats already set");
            spec.recordStats = Boolean.valueOf(true);
        }

        RecordStatsParser()
        {
        }
    }

    static class ValueStrengthParser
        implements ValueParser
    {

        public void parse(CacheBuilderSpec spec, String key, String value)
        {
            Preconditions.checkArgument(value == null, "key %s does not take values", key);
            Preconditions.checkArgument(spec.valueStrength == null, "%s was already set to %s", key, spec.valueStrength);
            spec.valueStrength = strength;
        }

        private final LocalCache.Strength strength;

        public ValueStrengthParser(LocalCache.Strength strength)
        {
            this.strength = strength;
        }
    }

    static class KeyStrengthParser
        implements ValueParser
    {

        public void parse(CacheBuilderSpec spec, String key, String value)
        {
            Preconditions.checkArgument(value == null, "key %s does not take values", key);
            Preconditions.checkArgument(spec.keyStrength == null, "%s was already set to %s", key, spec.keyStrength);
            spec.keyStrength = strength;
        }

        private final LocalCache.Strength strength;

        public KeyStrengthParser(LocalCache.Strength strength)
        {
            this.strength = strength;
        }
    }

    static class ConcurrencyLevelParser extends IntegerParser
    {

        protected void parseInteger(CacheBuilderSpec spec, int value)
        {
            Preconditions.checkArgument(spec.concurrencyLevel == null, "concurrency level was already set to ", spec.concurrencyLevel);
            spec.concurrencyLevel = Integer.valueOf(value);
        }

        ConcurrencyLevelParser()
        {
        }
    }

    static class MaximumWeightParser extends LongParser
    {

        protected void parseLong(CacheBuilderSpec spec, long value)
        {
            Preconditions.checkArgument(spec.maximumWeight == null, "maximum weight was already set to ", spec.maximumWeight);
            Preconditions.checkArgument(spec.maximumSize == null, "maximum size was already set to ", spec.maximumSize);
            spec.maximumWeight = Long.valueOf(value);
        }

        MaximumWeightParser()
        {
        }
    }

    static class MaximumSizeParser extends LongParser
    {

        protected void parseLong(CacheBuilderSpec spec, long value)
        {
            Preconditions.checkArgument(spec.maximumSize == null, "maximum size was already set to ", spec.maximumSize);
            Preconditions.checkArgument(spec.maximumWeight == null, "maximum weight was already set to ", spec.maximumWeight);
            spec.maximumSize = Long.valueOf(value);
        }

        MaximumSizeParser()
        {
        }
    }

    static class InitialCapacityParser extends IntegerParser
    {

        protected void parseInteger(CacheBuilderSpec spec, int value)
        {
            Preconditions.checkArgument(spec.initialCapacity == null, "initial capacity was already set to ", spec.initialCapacity);
            spec.initialCapacity = Integer.valueOf(value);
        }

        InitialCapacityParser()
        {
        }
    }

    static abstract class LongParser
        implements ValueParser
    {

        protected abstract void parseLong(CacheBuilderSpec cachebuilderspec, long l);

        public void parse(CacheBuilderSpec spec, String key, String value)
        {
            Preconditions.checkArgument(value != null && !value.isEmpty(), "value of key %s omitted", key);
            try
            {
                parseLong(spec, Long.parseLong(value));
            }
            catch(NumberFormatException e)
            {
                throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", new Object[] {
                    key, value
                }), e);
            }
        }

        LongParser()
        {
        }
    }

    static abstract class IntegerParser
        implements ValueParser
    {

        protected abstract void parseInteger(CacheBuilderSpec cachebuilderspec, int i);

        public void parse(CacheBuilderSpec spec, String key, String value)
        {
            Preconditions.checkArgument(value != null && !value.isEmpty(), "value of key %s omitted", key);
            try
            {
                parseInteger(spec, Integer.parseInt(value));
            }
            catch(NumberFormatException e)
            {
                throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", new Object[] {
                    key, value
                }), e);
            }
        }

        IntegerParser()
        {
        }
    }

    private static interface ValueParser
    {

        public abstract void parse(CacheBuilderSpec cachebuilderspec, String s, String s1);
    }


    private CacheBuilderSpec(String specification)
    {
        this.specification = specification;
    }

    public static CacheBuilderSpec parse(String cacheBuilderSpecification)
    {
        CacheBuilderSpec spec = new CacheBuilderSpec(cacheBuilderSpecification);
        if(!cacheBuilderSpecification.isEmpty())
        {
            String key;
            ValueParser valueParser;
            String value;
            for(Iterator iterator = KEYS_SPLITTER.split(cacheBuilderSpecification).iterator(); iterator.hasNext(); valueParser.parse(spec, key, value))
            {
                String keyValuePair = (String)iterator.next();
                List keyAndValue = ImmutableList.copyOf(KEY_VALUE_SPLITTER.split(keyValuePair));
                Preconditions.checkArgument(!keyAndValue.isEmpty(), "blank key-value pair");
                Preconditions.checkArgument(keyAndValue.size() <= 2, "key-value pair %s with more than one equals sign", keyValuePair);
                key = (String)keyAndValue.get(0);
                valueParser = (ValueParser)VALUE_PARSERS.get(key);
                Preconditions.checkArgument(valueParser != null, "unknown key %s", key);
                value = keyAndValue.size() != 1 ? (String)keyAndValue.get(1) : null;
            }

        }
        return spec;
    }

    public static CacheBuilderSpec disableCaching()
    {
        return parse("maximumSize=0");
    }

    CacheBuilder toCacheBuilder()
    {
        CacheBuilder builder = CacheBuilder.newBuilder();
        if(initialCapacity != null)
            builder.initialCapacity(initialCapacity.intValue());
        if(maximumSize != null)
            builder.maximumSize(maximumSize.longValue());
        if(maximumWeight != null)
            builder.maximumWeight(maximumWeight.longValue());
        if(concurrencyLevel != null)
            builder.concurrencyLevel(concurrencyLevel.intValue());
        static class _cls1
        {

            static final int $SwitchMap$com$google$common$cache$LocalCache$Strength[];

            static 
            {
                $SwitchMap$com$google$common$cache$LocalCache$Strength = new int[LocalCache.Strength.values().length];
                try
                {
                    $SwitchMap$com$google$common$cache$LocalCache$Strength[LocalCache.Strength.WEAK.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$common$cache$LocalCache$Strength[LocalCache.Strength.SOFT.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
            }
        }

        if(keyStrength != null)
            switch(_cls1..SwitchMap.com.google.common.cache.LocalCache.Strength[keyStrength.ordinal()])
            {
            case 1: // '\001'
                builder.weakKeys();
                break;

            default:
                throw new AssertionError();
            }
        if(valueStrength != null)
            switch(_cls1..SwitchMap.com.google.common.cache.LocalCache.Strength[valueStrength.ordinal()])
            {
            case 2: // '\002'
                builder.softValues();
                break;

            case 1: // '\001'
                builder.weakValues();
                break;

            default:
                throw new AssertionError();
            }
        if(recordStats != null && recordStats.booleanValue())
            builder.recordStats();
        if(writeExpirationTimeUnit != null)
            builder.expireAfterWrite(writeExpirationDuration, writeExpirationTimeUnit);
        if(accessExpirationTimeUnit != null)
            builder.expireAfterAccess(accessExpirationDuration, accessExpirationTimeUnit);
        if(refreshTimeUnit != null)
            builder.refreshAfterWrite(refreshDuration, refreshTimeUnit);
        return builder;
    }

    public String toParsableString()
    {
        return specification;
    }

    public String toString()
    {
        return MoreObjects.toStringHelper(this).addValue(toParsableString()).toString();
    }

    public int hashCode()
    {
        return Objects.hashCode(new Object[] {
            initialCapacity, maximumSize, maximumWeight, concurrencyLevel, keyStrength, valueStrength, recordStats, durationInNanos(writeExpirationDuration, writeExpirationTimeUnit), durationInNanos(accessExpirationDuration, accessExpirationTimeUnit), durationInNanos(refreshDuration, refreshTimeUnit)
        });
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof CacheBuilderSpec))
        {
            return false;
        } else
        {
            CacheBuilderSpec that = (CacheBuilderSpec)obj;
            return Objects.equal(initialCapacity, that.initialCapacity) && Objects.equal(maximumSize, that.maximumSize) && Objects.equal(maximumWeight, that.maximumWeight) && Objects.equal(concurrencyLevel, that.concurrencyLevel) && Objects.equal(keyStrength, that.keyStrength) && Objects.equal(valueStrength, that.valueStrength) && Objects.equal(recordStats, that.recordStats) && Objects.equal(durationInNanos(writeExpirationDuration, writeExpirationTimeUnit), durationInNanos(that.writeExpirationDuration, that.writeExpirationTimeUnit)) && Objects.equal(durationInNanos(accessExpirationDuration, accessExpirationTimeUnit), durationInNanos(that.accessExpirationDuration, that.accessExpirationTimeUnit)) && Objects.equal(durationInNanos(refreshDuration, refreshTimeUnit), durationInNanos(that.refreshDuration, that.refreshTimeUnit));
        }
    }

    private static Long durationInNanos(long duration, TimeUnit unit)
    {
        return unit != null ? Long.valueOf(unit.toNanos(duration)) : null;
    }

    private static transient String format(String format, Object args[])
    {
        return String.format(Locale.ROOT, format, args);
    }

    private static final Splitter KEYS_SPLITTER = Splitter.on(',').trimResults();
    private static final Splitter KEY_VALUE_SPLITTER = Splitter.on('=').trimResults();
    private static final ImmutableMap VALUE_PARSERS;
    Integer initialCapacity;
    Long maximumSize;
    Long maximumWeight;
    Integer concurrencyLevel;
    LocalCache.Strength keyStrength;
    LocalCache.Strength valueStrength;
    Boolean recordStats;
    long writeExpirationDuration;
    TimeUnit writeExpirationTimeUnit;
    long accessExpirationDuration;
    TimeUnit accessExpirationTimeUnit;
    long refreshDuration;
    TimeUnit refreshTimeUnit;
    private final String specification;

    static 
    {
        VALUE_PARSERS = ImmutableMap.builder().put("initialCapacity", new InitialCapacityParser()).put("maximumSize", new MaximumSizeParser()).put("maximumWeight", new MaximumWeightParser()).put("concurrencyLevel", new ConcurrencyLevelParser()).put("weakKeys", new KeyStrengthParser(LocalCache.Strength.WEAK)).put("softValues", new ValueStrengthParser(LocalCache.Strength.SOFT)).put("weakValues", new ValueStrengthParser(LocalCache.Strength.WEAK)).put("recordStats", new RecordStatsParser()).put("expireAfterAccess", new AccessDurationParser()).put("expireAfterWrite", new WriteDurationParser()).put("refreshAfterWrite", new RefreshDurationParser()).put("refreshInterval", new RefreshDurationParser()).build();
    }

}

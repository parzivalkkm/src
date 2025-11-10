// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Durations.java

package com.google.protobuf.util;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.common.math.LongMath;
import com.google.protobuf.Duration;
import java.io.Serializable;
import java.text.ParseException;
import java.util.Comparator;

// Referenced classes of package com.google.protobuf.util:
//            Timestamps

public final class Durations
{
    private static final class DurationComparator extends Enum
        implements Comparator, Serializable
    {

        public static DurationComparator[] values()
        {
            return (DurationComparator[])$VALUES.clone();
        }

        public static DurationComparator valueOf(String name)
        {
            return (DurationComparator)Enum.valueOf(com/google/protobuf/util/Durations$DurationComparator, name);
        }

        public int compare(Duration d1, Duration d2)
        {
            Durations.checkValid(d1);
            Durations.checkValid(d2);
            int secDiff = Long.compare(d1.getSeconds(), d2.getSeconds());
            return secDiff == 0 ? Integer.compare(d1.getNanos(), d2.getNanos()) : secDiff;
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((Duration)obj, (Duration)obj1);
        }

        public static final DurationComparator INSTANCE;
        private static final DurationComparator $VALUES[];

        static 
        {
            INSTANCE = new DurationComparator("INSTANCE", 0);
            $VALUES = (new DurationComparator[] {
                INSTANCE
            });
        }

        private DurationComparator(String s, int i)
        {
            super(s, i);
        }
    }


    private Durations()
    {
    }

    public static Comparator comparator()
    {
        return DurationComparator.INSTANCE;
    }

    public static int compare(Duration x, Duration y)
    {
        return DurationComparator.INSTANCE.compare(x, y);
    }

    public static boolean isValid(Duration duration)
    {
        return isValid(duration.getSeconds(), duration.getNanos());
    }

    public static boolean isValid(long seconds, int nanos)
    {
        if(seconds < 0xffffffb686346200L || seconds > 0x4979cb9e00L)
            return false;
        if((long)nanos < 0xffffffffc4653601L || nanos >= 0x3b9aca00)
            return false;
        return seconds >= 0L && nanos >= 0 || seconds <= 0L && nanos <= 0;
    }

    public static boolean isNegative(Duration duration)
    {
        checkValid(duration);
        return duration.getSeconds() != 0L ? duration.getSeconds() < 0L : duration.getNanos() < 0;
    }

    public static boolean isPositive(Duration duration)
    {
        checkValid(duration);
        return !isNegative(duration) && !duration.equals(ZERO);
    }

    public static Duration checkNotNegative(Duration duration)
    {
        Preconditions.checkArgument(!isNegative(duration), "duration (%s) must not be negative", toString(duration));
        return duration;
    }

    public static Duration checkPositive(Duration duration)
    {
        Preconditions.checkArgument(isPositive(duration), "duration (%s) must be positive", toString(duration));
        return duration;
    }

    public static Duration checkValid(Duration duration)
    {
        long seconds = duration.getSeconds();
        int nanos = duration.getNanos();
        if(!isValid(seconds, nanos))
            throw new IllegalArgumentException(String.format("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", new Object[] {
                Long.valueOf(seconds), Integer.valueOf(nanos)
            }));
        else
            return duration;
    }

    public static Duration checkValid(com.google.protobuf.Duration.Builder durationBuilder)
    {
        return checkValid(durationBuilder.build());
    }

    public static String toString(Duration duration)
    {
        checkValid(duration);
        long seconds = duration.getSeconds();
        int nanos = duration.getNanos();
        StringBuilder result = new StringBuilder();
        if(seconds < 0L || nanos < 0)
        {
            result.append("-");
            seconds = -seconds;
            nanos = -nanos;
        }
        result.append(seconds);
        if(nanos != 0)
        {
            result.append(".");
            result.append(Timestamps.formatNanos(nanos));
        }
        result.append("s");
        return result.toString();
    }

    public static Duration parse(String value)
        throws ParseException
    {
        if(value.isEmpty() || value.charAt(value.length() - 1) != 's')
            throw new ParseException((new StringBuilder()).append("Invalid duration string: ").append(value).toString(), 0);
        boolean negative = false;
        if(value.charAt(0) == '-')
        {
            negative = true;
            value = value.substring(1);
        }
        String secondValue = value.substring(0, value.length() - 1);
        String nanoValue = "";
        int pointPosition = secondValue.indexOf('.');
        if(pointPosition != -1)
        {
            nanoValue = secondValue.substring(pointPosition + 1);
            secondValue = secondValue.substring(0, pointPosition);
        }
        long seconds = Long.parseLong(secondValue);
        int nanos = nanoValue.isEmpty() ? 0 : Timestamps.parseNanos(nanoValue);
        if(seconds < 0L)
            throw new ParseException((new StringBuilder()).append("Invalid duration string: ").append(value).toString(), 0);
        if(negative)
        {
            seconds = -seconds;
            nanos = -nanos;
        }
        try
        {
            return normalizedDuration(seconds, nanos);
        }
        catch(IllegalArgumentException e)
        {
            ParseException ex = new ParseException("Duration value is out of range.", 0);
            ex.initCause(e);
            throw ex;
        }
    }

    public static Duration parseUnchecked(String value)
    {
        try
        {
            return parse(value);
        }
        catch(ParseException e)
        {
            throw new IllegalArgumentException(e);
        }
    }

    public static Duration fromDays(long days)
    {
        return Duration.newBuilder().setSeconds(LongMath.checkedMultiply(days, 0x15180L)).setNanos(0).build();
    }

    public static Duration fromHours(long hours)
    {
        return Duration.newBuilder().setSeconds(LongMath.checkedMultiply(hours, 3600L)).setNanos(0).build();
    }

    public static Duration fromMinutes(long minutes)
    {
        return Duration.newBuilder().setSeconds(LongMath.checkedMultiply(minutes, 60L)).setNanos(0).build();
    }

    public static Duration fromSeconds(long seconds)
    {
        return normalizedDuration(seconds, 0);
    }

    public static Duration fromMillis(long milliseconds)
    {
        return normalizedDuration(milliseconds / 1000L, (int)((milliseconds % 1000L) * 0xf4240L));
    }

    public static Duration fromMicros(long microseconds)
    {
        return normalizedDuration(microseconds / 0xf4240L, (int)((microseconds % 0xf4240L) * 1000L));
    }

    public static Duration fromNanos(long nanoseconds)
    {
        return normalizedDuration(nanoseconds / 0x3b9aca00L, (int)(nanoseconds % 0x3b9aca00L));
    }

    public static long toDays(Duration duration)
    {
        return checkValid(duration).getSeconds() / 0x15180L;
    }

    public static long toHours(Duration duration)
    {
        return checkValid(duration).getSeconds() / 3600L;
    }

    public static long toMinutes(Duration duration)
    {
        return checkValid(duration).getSeconds() / 60L;
    }

    public static long toSeconds(Duration duration)
    {
        return checkValid(duration).getSeconds();
    }

    public static double toSecondsAsDouble(Duration duration)
    {
        checkValid(duration);
        return (double)duration.getSeconds() + (double)duration.getNanos() / 1000000000D;
    }

    public static long toMillis(Duration duration)
    {
        checkValid(duration);
        return LongMath.checkedAdd(LongMath.checkedMultiply(duration.getSeconds(), 1000L), duration.getNanos() / 0xf4240);
    }

    public static long toMicros(Duration duration)
    {
        checkValid(duration);
        return LongMath.checkedAdd(LongMath.checkedMultiply(duration.getSeconds(), 0xf4240L), duration.getNanos() / 1000);
    }

    public static long toNanos(Duration duration)
    {
        checkValid(duration);
        return LongMath.checkedAdd(LongMath.checkedMultiply(duration.getSeconds(), 0x3b9aca00L), duration.getNanos());
    }

    public static Duration add(Duration d1, Duration d2)
    {
        checkValid(d1);
        checkValid(d2);
        return normalizedDuration(LongMath.checkedAdd(d1.getSeconds(), d2.getSeconds()), IntMath.checkedAdd(d1.getNanos(), d2.getNanos()));
    }

    public static Duration subtract(Duration d1, Duration d2)
    {
        checkValid(d1);
        checkValid(d2);
        return normalizedDuration(LongMath.checkedSubtract(d1.getSeconds(), d2.getSeconds()), IntMath.checkedSubtract(d1.getNanos(), d2.getNanos()));
    }

    static Duration normalizedDuration(long seconds, int nanos)
    {
        if(nanos <= 0xc4653600 || nanos >= 0x3b9aca00)
        {
            seconds = LongMath.checkedAdd(seconds, nanos / 0x3b9aca00);
            nanos %= 0x3b9aca00;
        }
        if(seconds > 0L && nanos < 0)
        {
            nanos += 0x3b9aca00;
            seconds--;
        }
        if(seconds < 0L && nanos > 0)
        {
            nanos -= 0x3b9aca00;
            seconds++;
        }
        Duration duration = Duration.newBuilder().setSeconds(seconds).setNanos(nanos).build();
        return checkValid(duration);
    }

    static final long DURATION_SECONDS_MIN = 0xffffffb686346200L;
    static final long DURATION_SECONDS_MAX = 0x4979cb9e00L;
    private static final long SECONDS_PER_MINUTE = 60L;
    private static final long SECONDS_PER_HOUR = 3600L;
    private static final long SECONDS_PER_DAY = 0x15180L;
    public static final Duration MIN_VALUE = Duration.newBuilder().setSeconds(0xffffffb686346200L).setNanos(0xc4653601).build();
    public static final Duration MAX_VALUE = Duration.newBuilder().setSeconds(0x4979cb9e00L).setNanos(0x3b9ac9ff).build();
    public static final Duration ZERO = Duration.newBuilder().setSeconds(0L).setNanos(0).build();

}

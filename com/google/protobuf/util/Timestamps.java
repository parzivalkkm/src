// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Timestamps.java

package com.google.protobuf.util;

import com.google.common.math.IntMath;
import com.google.common.math.LongMath;
import com.google.protobuf.Duration;
import java.io.Serializable;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

// Referenced classes of package com.google.protobuf.util:
//            Durations

public final class Timestamps
{
    private static final class TimestampComparator extends Enum
        implements Comparator, Serializable
    {

        public static TimestampComparator[] values()
        {
            return (TimestampComparator[])$VALUES.clone();
        }

        public static TimestampComparator valueOf(String name)
        {
            return (TimestampComparator)Enum.valueOf(com/google/protobuf/util/Timestamps$TimestampComparator, name);
        }

        public int compare(com.google.protobuf.Timestamp t1, com.google.protobuf.Timestamp t2)
        {
            Timestamps.checkValid(t1);
            Timestamps.checkValid(t2);
            int secDiff = Long.compare(t1.getSeconds(), t2.getSeconds());
            return secDiff == 0 ? Integer.compare(t1.getNanos(), t2.getNanos()) : secDiff;
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((com.google.protobuf.Timestamp)obj, (com.google.protobuf.Timestamp)obj1);
        }

        public static final TimestampComparator INSTANCE;
        private static final TimestampComparator $VALUES[];

        static 
        {
            INSTANCE = new TimestampComparator("INSTANCE", 0);
            $VALUES = (new TimestampComparator[] {
                INSTANCE
            });
        }

        private TimestampComparator(String s, int i)
        {
            super(s, i);
        }
    }


    private static SimpleDateFormat createTimestampFormat()
    {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
        GregorianCalendar calendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        calendar.setGregorianChange(new Date(0x8000000000000000L));
        sdf.setCalendar(calendar);
        return sdf;
    }

    private Timestamps()
    {
    }

    public static Comparator comparator()
    {
        return TimestampComparator.INSTANCE;
    }

    public static int compare(com.google.protobuf.Timestamp x, com.google.protobuf.Timestamp y)
    {
        return TimestampComparator.INSTANCE.compare(x, y);
    }

    public static boolean isValid(com.google.protobuf.Timestamp timestamp)
    {
        return isValid(timestamp.getSeconds(), timestamp.getNanos());
    }

    public static boolean isValid(long seconds, int nanos)
    {
        if(seconds < 0xfffffff1886e0900L || seconds > 0x3afff4417fL)
            return false;
        return nanos >= 0 && nanos < 0x3b9aca00;
    }

    public static com.google.protobuf.Timestamp checkValid(com.google.protobuf.Timestamp timestamp)
    {
        long seconds = timestamp.getSeconds();
        int nanos = timestamp.getNanos();
        if(!isValid(seconds, nanos))
            throw new IllegalArgumentException(String.format("Timestamp is not valid. See proto definition for valid values. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. Nanos (%s) must be in range [0, +999,999,999].", new Object[] {
                Long.valueOf(seconds), Integer.valueOf(nanos)
            }));
        else
            return timestamp;
    }

    public static com.google.protobuf.Timestamp checkValid(com.google.protobuf.Timestamp.Builder timestampBuilder)
    {
        return checkValid(timestampBuilder.build());
    }

    public static String toString(com.google.protobuf.Timestamp timestamp)
    {
        checkValid(timestamp);
        long seconds = timestamp.getSeconds();
        int nanos = timestamp.getNanos();
        StringBuilder result = new StringBuilder();
        Date date = new Date(seconds * 1000L);
        result.append(((SimpleDateFormat)timestampFormat.get()).format(date));
        if(nanos != 0)
        {
            result.append(".");
            result.append(formatNanos(nanos));
        }
        result.append("Z");
        return result.toString();
    }

    public static com.google.protobuf.Timestamp parse(String value)
        throws ParseException
    {
        int dayOffset = value.indexOf('T');
        if(dayOffset == -1)
            throw new ParseException((new StringBuilder()).append("Failed to parse timestamp: invalid timestamp \"").append(value).append("\"").toString(), 0);
        int timezoneOffsetPosition = value.indexOf('Z', dayOffset);
        if(timezoneOffsetPosition == -1)
            timezoneOffsetPosition = value.indexOf('+', dayOffset);
        if(timezoneOffsetPosition == -1)
            timezoneOffsetPosition = value.indexOf('-', dayOffset);
        if(timezoneOffsetPosition == -1)
            throw new ParseException("Failed to parse timestamp: missing valid timezone offset.", 0);
        String timeValue = value.substring(0, timezoneOffsetPosition);
        String secondValue = timeValue;
        String nanoValue = "";
        int pointPosition = timeValue.indexOf('.');
        if(pointPosition != -1)
        {
            secondValue = timeValue.substring(0, pointPosition);
            nanoValue = timeValue.substring(pointPosition + 1);
        }
        Date date = ((SimpleDateFormat)timestampFormat.get()).parse(secondValue);
        long seconds = date.getTime() / 1000L;
        int nanos = nanoValue.isEmpty() ? 0 : parseNanos(nanoValue);
        if(value.charAt(timezoneOffsetPosition) == 'Z')
        {
            if(value.length() != timezoneOffsetPosition + 1)
                throw new ParseException((new StringBuilder()).append("Failed to parse timestamp: invalid trailing data \"").append(value.substring(timezoneOffsetPosition)).append("\"").toString(), 0);
        } else
        {
            String offsetValue = value.substring(timezoneOffsetPosition + 1);
            long offset = parseTimezoneOffset(offsetValue);
            if(value.charAt(timezoneOffsetPosition) == '+')
                seconds -= offset;
            else
                seconds += offset;
        }
        try
        {
            return normalizedTimestamp(seconds, nanos);
        }
        catch(IllegalArgumentException e)
        {
            ParseException ex = new ParseException((new StringBuilder()).append("Failed to parse timestamp ").append(value).append(" Timestamp is out of range.").toString(), 0);
            ex.initCause(e);
            throw ex;
        }
    }

    public static com.google.protobuf.Timestamp parseUnchecked(String value)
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

    public static com.google.protobuf.Timestamp fromSeconds(long seconds)
    {
        return normalizedTimestamp(seconds, 0);
    }

    public static long toSeconds(com.google.protobuf.Timestamp timestamp)
    {
        return checkValid(timestamp).getSeconds();
    }

    public static com.google.protobuf.Timestamp fromMillis(long milliseconds)
    {
        return normalizedTimestamp(milliseconds / 1000L, (int)((milliseconds % 1000L) * 0xf4240L));
    }

    public static com.google.protobuf.Timestamp fromDate(Date date)
    {
        if(date instanceof Timestamp)
        {
            Timestamp sqlTimestamp = (Timestamp)date;
            long integralSeconds = sqlTimestamp.getTime() / 1000L;
            return com.google.protobuf.Timestamp.newBuilder().setSeconds(integralSeconds).setNanos(sqlTimestamp.getNanos()).build();
        } else
        {
            return fromMillis(date.getTime());
        }
    }

    public static long toMillis(com.google.protobuf.Timestamp timestamp)
    {
        checkValid(timestamp);
        return LongMath.checkedAdd(LongMath.checkedMultiply(timestamp.getSeconds(), 1000L), timestamp.getNanos() / 0xf4240);
    }

    public static com.google.protobuf.Timestamp fromMicros(long microseconds)
    {
        return normalizedTimestamp(microseconds / 0xf4240L, (int)((microseconds % 0xf4240L) * 1000L));
    }

    public static long toMicros(com.google.protobuf.Timestamp timestamp)
    {
        checkValid(timestamp);
        return LongMath.checkedAdd(LongMath.checkedMultiply(timestamp.getSeconds(), 0xf4240L), timestamp.getNanos() / 1000);
    }

    public static com.google.protobuf.Timestamp fromNanos(long nanoseconds)
    {
        return normalizedTimestamp(nanoseconds / 0x3b9aca00L, (int)(nanoseconds % 0x3b9aca00L));
    }

    public static long toNanos(com.google.protobuf.Timestamp timestamp)
    {
        checkValid(timestamp);
        return LongMath.checkedAdd(LongMath.checkedMultiply(timestamp.getSeconds(), 0x3b9aca00L), timestamp.getNanos());
    }

    public static Duration between(com.google.protobuf.Timestamp from, com.google.protobuf.Timestamp to)
    {
        checkValid(from);
        checkValid(to);
        return Durations.normalizedDuration(LongMath.checkedSubtract(to.getSeconds(), from.getSeconds()), IntMath.checkedSubtract(to.getNanos(), from.getNanos()));
    }

    public static com.google.protobuf.Timestamp add(com.google.protobuf.Timestamp start, Duration length)
    {
        checkValid(start);
        Durations.checkValid(length);
        return normalizedTimestamp(LongMath.checkedAdd(start.getSeconds(), length.getSeconds()), IntMath.checkedAdd(start.getNanos(), length.getNanos()));
    }

    public static com.google.protobuf.Timestamp subtract(com.google.protobuf.Timestamp start, Duration length)
    {
        checkValid(start);
        Durations.checkValid(length);
        return normalizedTimestamp(LongMath.checkedSubtract(start.getSeconds(), length.getSeconds()), IntMath.checkedSubtract(start.getNanos(), length.getNanos()));
    }

    static com.google.protobuf.Timestamp normalizedTimestamp(long seconds, int nanos)
    {
        if(nanos <= 0xc4653600 || nanos >= 0x3b9aca00)
        {
            seconds = LongMath.checkedAdd(seconds, nanos / 0x3b9aca00);
            nanos %= 0x3b9aca00;
        }
        if(nanos < 0)
        {
            nanos += 0x3b9aca00;
            seconds = LongMath.checkedSubtract(seconds, 1L);
        }
        com.google.protobuf.Timestamp timestamp = com.google.protobuf.Timestamp.newBuilder().setSeconds(seconds).setNanos(nanos).build();
        return checkValid(timestamp);
    }

    private static long parseTimezoneOffset(String value)
        throws ParseException
    {
        int pos = value.indexOf(':');
        if(pos == -1)
        {
            throw new ParseException((new StringBuilder()).append("Invalid offset value: ").append(value).toString(), 0);
        } else
        {
            String hours = value.substring(0, pos);
            String minutes = value.substring(pos + 1);
            return (Long.parseLong(hours) * 60L + Long.parseLong(minutes)) * 60L;
        }
    }

    static int parseNanos(String value)
        throws ParseException
    {
        int result = 0;
        for(int i = 0; i < 9; i++)
        {
            result *= 10;
            if(i >= value.length())
                continue;
            if(value.charAt(i) < '0' || value.charAt(i) > '9')
                throw new ParseException("Invalid nanoseconds.", 0);
            result += value.charAt(i) - 48;
        }

        return result;
    }

    static String formatNanos(int nanos)
    {
        if(nanos % 0xf4240 == 0)
            return String.format(Locale.ENGLISH, "%1$03d", new Object[] {
                Integer.valueOf(nanos / 0xf4240)
            });
        if(nanos % 1000 == 0)
            return String.format(Locale.ENGLISH, "%1$06d", new Object[] {
                Integer.valueOf(nanos / 1000)
            });
        else
            return String.format(Locale.ENGLISH, "%1$09d", new Object[] {
                Integer.valueOf(nanos)
            });
    }

    static final long TIMESTAMP_SECONDS_MIN = 0xfffffff1886e0900L;
    static final long TIMESTAMP_SECONDS_MAX = 0x3afff4417fL;
    static final int NANOS_PER_SECOND = 0x3b9aca00;
    static final int NANOS_PER_MILLISECOND = 0xf4240;
    static final int NANOS_PER_MICROSECOND = 1000;
    static final int MILLIS_PER_SECOND = 1000;
    static final int MICROS_PER_SECOND = 0xf4240;
    public static final com.google.protobuf.Timestamp MIN_VALUE = com.google.protobuf.Timestamp.newBuilder().setSeconds(0xfffffff1886e0900L).setNanos(0).build();
    public static final com.google.protobuf.Timestamp MAX_VALUE = com.google.protobuf.Timestamp.newBuilder().setSeconds(0x3afff4417fL).setNanos(0x3b9ac9ff).build();
    public static final com.google.protobuf.Timestamp EPOCH = com.google.protobuf.Timestamp.newBuilder().setSeconds(0L).setNanos(0).build();
    private static final ThreadLocal timestampFormat = new ThreadLocal() {

        protected SimpleDateFormat initialValue()
        {
            return Timestamps.createTimestampFormat();
        }

        protected volatile Object initialValue()
        {
            return initialValue();
        }

    }
;


}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RollingCalendar.java

package ch.qos.logback.core.rolling.helper;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.spi.ContextAwareBase;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

// Referenced classes of package ch.qos.logback.core.rolling.helper:
//            PeriodicityType

public class RollingCalendar extends GregorianCalendar
{

    public RollingCalendar(String datePattern)
    {
        periodicityType = PeriodicityType.ERRONEOUS;
        this.datePattern = datePattern;
        periodicityType = computePeriodicityType();
    }

    public RollingCalendar(String datePattern, TimeZone tz, Locale locale)
    {
        super(tz, locale);
        periodicityType = PeriodicityType.ERRONEOUS;
        this.datePattern = datePattern;
        periodicityType = computePeriodicityType();
    }

    public PeriodicityType getPeriodicityType()
    {
        return periodicityType;
    }

    public PeriodicityType computePeriodicityType()
    {
        GregorianCalendar calendar = new GregorianCalendar(GMT_TIMEZONE, Locale.getDefault());
        Instant epoch = Instant.ofEpochMilli(0L);
        ZoneId gmtZone = ZoneId.of("UTC");
        if(datePattern != null)
        {
            PeriodicityType aperiodicitytype[] = PeriodicityType.VALID_ORDERED_LIST;
            int j = aperiodicitytype.length;
            for(int k = 0; k < j; k++)
            {
                PeriodicityType i = aperiodicitytype[k];
                DateTimeFormatter dtf = DateTimeFormatter.ofPattern(datePattern).withZone(gmtZone);
                String r0 = dtf.format(epoch);
                Instant next = innerGetEndOfThisPeriod(calendar, i, epoch);
                String r1 = dtf.format(next);
                if(r0 != null && r1 != null && !r0.equals(r1))
                    return i;
            }

        }
        return PeriodicityType.ERRONEOUS;
    }

    public boolean isCollisionFree()
    {
        static class _cls1
        {

            static final int $SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType[];

            static 
            {
                $SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType = new int[PeriodicityType.values().length];
                try
                {
                    $SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType[PeriodicityType.TOP_OF_HOUR.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType[PeriodicityType.TOP_OF_DAY.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType[PeriodicityType.TOP_OF_WEEK.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType[PeriodicityType.TOP_OF_MILLISECOND.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType[PeriodicityType.TOP_OF_SECOND.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType[PeriodicityType.TOP_OF_MINUTE.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType[PeriodicityType.HALF_DAY.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$rolling$helper$PeriodicityType[PeriodicityType.TOP_OF_MONTH.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
            }
        }

        switch(_cls1..SwitchMap.ch.qos.logback.core.rolling.helper.PeriodicityType[periodicityType.ordinal()])
        {
        case 1: // '\001'
            return !collision(0x2932e00L);

        case 2: // '\002'
            if(collision(0x240c8400L))
                return false;
            if(collision(0x9fa52400L))
                return false;
            return !collision(0x757b12c00L);

        case 3: // '\003'
            if(collision(0xaf183800L))
                return false;
            return !collision(0x75cd78800L);
        }
        return true;
    }

    private boolean collision(long delta)
    {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(datePattern);
        simpleDateFormat.setTimeZone(GMT_TIMEZONE);
        Date epoch0 = new Date(0L);
        String r0 = simpleDateFormat.format(epoch0);
        Date epoch12 = new Date(delta);
        String r12 = simpleDateFormat.format(epoch12);
        return r0.equals(r12);
    }

    public void printPeriodicity(ContextAwareBase cab)
    {
        switch(_cls1..SwitchMap.ch.qos.logback.core.rolling.helper.PeriodicityType[periodicityType.ordinal()])
        {
        case 4: // '\004'
            cab.addInfo("Roll-over every millisecond.");
            break;

        case 5: // '\005'
            cab.addInfo("Roll-over every second.");
            break;

        case 6: // '\006'
            cab.addInfo("Roll-over every minute.");
            break;

        case 1: // '\001'
            cab.addInfo("Roll-over at the top of every hour.");
            break;

        case 7: // '\007'
            cab.addInfo("Roll-over at midday and midnight.");
            break;

        case 2: // '\002'
            cab.addInfo("Roll-over at midnight.");
            break;

        case 3: // '\003'
            cab.addInfo("Rollover at the start of week.");
            break;

        case 8: // '\b'
            cab.addInfo("Rollover at start of every month.");
            break;

        default:
            cab.addInfo("Unknown periodicity.");
            break;
        }
    }

    public long periodBarriersCrossed(long start, long end)
    {
        if(start > end)
            throw new IllegalArgumentException("Start cannot come before end");
        long startFloored = getStartOfCurrentPeriodWithGMTOffsetCorrection(start, getTimeZone());
        long endFloored = getStartOfCurrentPeriodWithGMTOffsetCorrection(end, getTimeZone());
        long diff = endFloored - startFloored;
        switch(_cls1..SwitchMap.ch.qos.logback.core.rolling.helper.PeriodicityType[periodicityType.ordinal()])
        {
        case 4: // '\004'
            return diff;

        case 5: // '\005'
            return diff / 1000L;

        case 6: // '\006'
            return diff / 60000L;

        case 1: // '\001'
            return diff / 0x36ee80L;

        case 2: // '\002'
            return diff / 0x5265c00L;

        case 3: // '\003'
            return diff / 0x240c8400L;

        case 8: // '\b'
            return (long)diffInMonths(start, end);

        case 7: // '\007'
        default:
            throw new IllegalStateException("Unknown periodicity type.");
        }
    }

    public static int diffInMonths(long startTime, long endTime)
    {
        if(startTime > endTime)
        {
            throw new IllegalArgumentException("startTime cannot be larger than endTime");
        } else
        {
            Calendar startCal = Calendar.getInstance();
            startCal.setTimeInMillis(startTime);
            Calendar endCal = Calendar.getInstance();
            endCal.setTimeInMillis(endTime);
            int yearDiff = endCal.get(1) - startCal.get(1);
            int monthDiff = endCal.get(2) - startCal.get(2);
            return yearDiff * 12 + monthDiff;
        }
    }

    private static Instant innerGetEndOfThisPeriod(Calendar cal, PeriodicityType periodicityType, Instant instant)
    {
        return innerGetEndOfNextNthPeriod(cal, periodicityType, instant, 1);
    }

    private static Instant innerGetEndOfNextNthPeriod(Calendar cal, PeriodicityType periodicityType, Instant instant, int numPeriods)
    {
        cal.setTimeInMillis(instant.toEpochMilli());
        switch(_cls1..SwitchMap.ch.qos.logback.core.rolling.helper.PeriodicityType[periodicityType.ordinal()])
        {
        case 4: // '\004'
            cal.add(14, numPeriods);
            break;

        case 5: // '\005'
            cal.set(14, 0);
            cal.add(13, numPeriods);
            break;

        case 6: // '\006'
            cal.set(13, 0);
            cal.set(14, 0);
            cal.add(12, numPeriods);
            break;

        case 1: // '\001'
            cal.set(12, 0);
            cal.set(13, 0);
            cal.set(14, 0);
            cal.add(11, numPeriods);
            break;

        case 2: // '\002'
            cal.set(11, 0);
            cal.set(12, 0);
            cal.set(13, 0);
            cal.set(14, 0);
            cal.add(5, numPeriods);
            break;

        case 3: // '\003'
            cal.set(7, cal.getFirstDayOfWeek());
            cal.set(11, 0);
            cal.set(12, 0);
            cal.set(13, 0);
            cal.set(14, 0);
            cal.add(3, numPeriods);
            break;

        case 8: // '\b'
            cal.set(5, 1);
            cal.set(11, 0);
            cal.set(12, 0);
            cal.set(13, 0);
            cal.set(14, 0);
            cal.add(2, numPeriods);
            break;

        case 7: // '\007'
        default:
            throw new IllegalStateException("Unknown periodicity type.");
        }
        return Instant.ofEpochMilli(cal.getTimeInMillis());
    }

    public Instant getEndOfNextNthPeriod(Instant instant, int periods)
    {
        return innerGetEndOfNextNthPeriod(this, periodicityType, instant, periods);
    }

    public Instant getNextTriggeringDate(Instant instant)
    {
        return getEndOfNextNthPeriod(instant, 1);
    }

    public long getStartOfCurrentPeriodWithGMTOffsetCorrection(long now, TimeZone timezone)
    {
        Calendar aCal = Calendar.getInstance(timezone);
        aCal.setTimeInMillis(now);
        Instant instant = Instant.ofEpochMilli(aCal.getTimeInMillis());
        Instant toppedInstant = getEndOfNextNthPeriod(instant, 0);
        Calendar secondCalendar = Calendar.getInstance(timezone);
        secondCalendar.setTimeInMillis(toppedInstant.toEpochMilli());
        long gmtOffset = secondCalendar.get(15) + secondCalendar.get(16);
        return toppedInstant.toEpochMilli() + gmtOffset;
    }

    private static final long serialVersionUID = 0xad99a0e20fafa44fL;
    static final TimeZone GMT_TIMEZONE = TimeZone.getTimeZone("GMT");
    PeriodicityType periodicityType;
    String datePattern;

}

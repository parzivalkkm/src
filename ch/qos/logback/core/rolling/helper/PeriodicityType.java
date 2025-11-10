// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PeriodicityType.java

package ch.qos.logback.core.rolling.helper;


public final class PeriodicityType extends Enum
{

    public static PeriodicityType[] values()
    {
        return (PeriodicityType[])$VALUES.clone();
    }

    public static PeriodicityType valueOf(String name)
    {
        return (PeriodicityType)Enum.valueOf(ch/qos/logback/core/rolling/helper/PeriodicityType, name);
    }

    private PeriodicityType(String s, int i)
    {
        super(s, i);
    }

    private static PeriodicityType[] $values()
    {
        return (new PeriodicityType[] {
            ERRONEOUS, TOP_OF_MILLISECOND, TOP_OF_SECOND, TOP_OF_MINUTE, TOP_OF_HOUR, HALF_DAY, TOP_OF_DAY, TOP_OF_WEEK, TOP_OF_MONTH
        });
    }

    public static final PeriodicityType ERRONEOUS = new PeriodicityType("ERRONEOUS", 0);
    public static final PeriodicityType TOP_OF_MILLISECOND;
    public static final PeriodicityType TOP_OF_SECOND;
    public static final PeriodicityType TOP_OF_MINUTE;
    public static final PeriodicityType TOP_OF_HOUR;
    public static final PeriodicityType HALF_DAY = new PeriodicityType("HALF_DAY", 5);
    public static final PeriodicityType TOP_OF_DAY;
    public static final PeriodicityType TOP_OF_WEEK;
    public static final PeriodicityType TOP_OF_MONTH;
    static PeriodicityType VALID_ORDERED_LIST[];
    private static final PeriodicityType $VALUES[] = $values();

    static 
    {
        TOP_OF_MILLISECOND = new PeriodicityType("TOP_OF_MILLISECOND", 1);
        TOP_OF_SECOND = new PeriodicityType("TOP_OF_SECOND", 2);
        TOP_OF_MINUTE = new PeriodicityType("TOP_OF_MINUTE", 3);
        TOP_OF_HOUR = new PeriodicityType("TOP_OF_HOUR", 4);
        TOP_OF_DAY = new PeriodicityType("TOP_OF_DAY", 6);
        TOP_OF_WEEK = new PeriodicityType("TOP_OF_WEEK", 7);
        TOP_OF_MONTH = new PeriodicityType("TOP_OF_MONTH", 8);
        VALID_ORDERED_LIST = (new PeriodicityType[] {
            TOP_OF_MILLISECOND, TOP_OF_SECOND, TOP_OF_MINUTE, TOP_OF_HOUR, TOP_OF_DAY, TOP_OF_WEEK, TOP_OF_MONTH
        });
    }
}

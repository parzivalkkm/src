// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DateTickUnit.java

package org.jfree.chart.axis;

import java.io.Serializable;
import java.text.DateFormat;
import java.util.*;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.axis:
//            TickUnit, DateTickUnitType

public class DateTickUnit extends TickUnit
    implements Serializable
{

    public DateTickUnit(DateTickUnitType unitType, int multiple)
    {
        this(unitType, multiple, DateFormat.getDateInstance(3));
    }

    public DateTickUnit(DateTickUnitType unitType, int multiple, DateFormat formatter)
    {
        this(unitType, multiple, unitType, multiple, formatter);
    }

    public DateTickUnit(DateTickUnitType unitType, int multiple, DateTickUnitType rollUnitType, int rollMultiple, DateFormat formatter)
    {
        super(getMillisecondCount(unitType, multiple));
        if(formatter == null)
            throw new IllegalArgumentException("Null 'formatter' argument.");
        if(multiple <= 0)
            throw new IllegalArgumentException("Requires 'multiple' > 0.");
        if(rollMultiple <= 0)
        {
            throw new IllegalArgumentException("Requires 'rollMultiple' > 0.");
        } else
        {
            this.unitType = unitType;
            count = multiple;
            this.rollUnitType = rollUnitType;
            rollCount = rollMultiple;
            this.formatter = formatter;
            unit = unitTypeToInt(unitType);
            rollUnit = unitTypeToInt(rollUnitType);
            return;
        }
    }

    public DateTickUnitType getUnitType()
    {
        return unitType;
    }

    public int getMultiple()
    {
        return count;
    }

    public DateTickUnitType getRollUnitType()
    {
        return rollUnitType;
    }

    public int getRollMultiple()
    {
        return rollCount;
    }

    public String valueToString(double milliseconds)
    {
        return formatter.format(new Date((long)milliseconds));
    }

    public String dateToString(Date date)
    {
        return formatter.format(date);
    }

    public Date addToDate(Date base, TimeZone zone)
    {
        Calendar calendar = Calendar.getInstance(zone);
        calendar.setTime(base);
        calendar.add(unitType.getCalendarField(), count);
        return calendar.getTime();
    }

    public Date rollDate(Date base)
    {
        return rollDate(base, TimeZone.getDefault());
    }

    public Date rollDate(Date base, TimeZone zone)
    {
        Calendar calendar = Calendar.getInstance(zone);
        calendar.setTime(base);
        calendar.add(rollUnitType.getCalendarField(), rollCount);
        return calendar.getTime();
    }

    public int getCalendarField()
    {
        return unitType.getCalendarField();
    }

    private static long getMillisecondCount(DateTickUnitType unit, int count)
    {
        if(unit.equals(DateTickUnitType.YEAR))
            return 0x757b12c00L * (long)count;
        if(unit.equals(DateTickUnitType.MONTH))
            return 0x9fa52400L * (long)count;
        if(unit.equals(DateTickUnitType.DAY))
            return 0x5265c00L * (long)count;
        if(unit.equals(DateTickUnitType.HOUR))
            return 0x36ee80L * (long)count;
        if(unit.equals(DateTickUnitType.MINUTE))
            return 60000L * (long)count;
        if(unit.equals(DateTickUnitType.SECOND))
            return 1000L * (long)count;
        if(unit.equals(DateTickUnitType.MILLISECOND))
            return (long)count;
        else
            throw new IllegalArgumentException("The 'unit' argument has a value that is not recognised.");
    }

    private static DateTickUnitType intToUnitType(int unit)
    {
        switch(unit)
        {
        case 0: // '\0'
            return DateTickUnitType.YEAR;

        case 1: // '\001'
            return DateTickUnitType.MONTH;

        case 2: // '\002'
            return DateTickUnitType.DAY;

        case 3: // '\003'
            return DateTickUnitType.HOUR;

        case 4: // '\004'
            return DateTickUnitType.MINUTE;

        case 5: // '\005'
            return DateTickUnitType.SECOND;

        case 6: // '\006'
            return DateTickUnitType.MILLISECOND;
        }
        throw new IllegalArgumentException("Unrecognised 'unit' value " + unit + ".");
    }

    private static int unitTypeToInt(DateTickUnitType unitType)
    {
        if(unitType == null)
            throw new IllegalArgumentException("Null 'unitType' argument.");
        if(unitType.equals(DateTickUnitType.YEAR))
            return 0;
        if(unitType.equals(DateTickUnitType.MONTH))
            return 1;
        if(unitType.equals(DateTickUnitType.DAY))
            return 2;
        if(unitType.equals(DateTickUnitType.HOUR))
            return 3;
        if(unitType.equals(DateTickUnitType.MINUTE))
            return 4;
        if(unitType.equals(DateTickUnitType.SECOND))
            return 5;
        if(unitType.equals(DateTickUnitType.MILLISECOND))
            return 6;
        else
            throw new IllegalArgumentException("The 'unitType' is not recognised");
    }

    private static DateFormat notNull(DateFormat formatter)
    {
        if(formatter == null)
            return DateFormat.getDateInstance(3);
        else
            return formatter;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DateTickUnit))
            return false;
        if(!super.equals(obj))
            return false;
        DateTickUnit that = (DateTickUnit)obj;
        if(!unitType.equals(that.unitType))
            return false;
        if(count != that.count)
            return false;
        return ObjectUtilities.equal(formatter, that.formatter);
    }

    public int hashCode()
    {
        int result = 19;
        result = 37 * result + unitType.hashCode();
        result = 37 * result + count;
        result = 37 * result + formatter.hashCode();
        return result;
    }

    public String toString()
    {
        return "DateTickUnit[" + unitType.toString() + ", " + count + "]";
    }

    /**
     * @deprecated Method DateTickUnit is deprecated
     */

    public DateTickUnit(int unit, int count, DateFormat formatter)
    {
        this(unit, count, unit, count, formatter);
    }

    /**
     * @deprecated Method DateTickUnit is deprecated
     */

    public DateTickUnit(int unit, int count)
    {
        this(unit, count, null);
    }

    /**
     * @deprecated Method DateTickUnit is deprecated
     */

    public DateTickUnit(int unit, int count, int rollUnit, int rollCount, DateFormat formatter)
    {
        this(intToUnitType(unit), count, intToUnitType(rollUnit), rollCount, notNull(formatter));
    }

    /**
     * @deprecated Method getUnit is deprecated
     */

    public int getUnit()
    {
        return unit;
    }

    /**
     * @deprecated Method getCount is deprecated
     */

    public int getCount()
    {
        return count;
    }

    /**
     * @deprecated Method getRollUnit is deprecated
     */

    public int getRollUnit()
    {
        return rollUnit;
    }

    /**
     * @deprecated Method getRollCount is deprecated
     */

    public int getRollCount()
    {
        return rollCount;
    }

    /**
     * @deprecated Method addToDate is deprecated
     */

    public Date addToDate(Date base)
    {
        return addToDate(base, TimeZone.getDefault());
    }

    private static final long serialVersionUID = 0x9ad73b6740499d73L;
    private DateTickUnitType unitType;
    private int count;
    private DateTickUnitType rollUnitType;
    private int rollCount;
    private DateFormat formatter;
    /**
     * @deprecated Field YEAR is deprecated
     */
    public static final int YEAR = 0;
    /**
     * @deprecated Field MONTH is deprecated
     */
    public static final int MONTH = 1;
    /**
     * @deprecated Field DAY is deprecated
     */
    public static final int DAY = 2;
    /**
     * @deprecated Field HOUR is deprecated
     */
    public static final int HOUR = 3;
    /**
     * @deprecated Field MINUTE is deprecated
     */
    public static final int MINUTE = 4;
    /**
     * @deprecated Field SECOND is deprecated
     */
    public static final int SECOND = 5;
    /**
     * @deprecated Field MILLISECOND is deprecated
     */
    public static final int MILLISECOND = 6;
    /**
     * @deprecated Field unit is deprecated
     */
    private int unit;
    /**
     * @deprecated Field rollUnit is deprecated
     */
    private int rollUnit;
}

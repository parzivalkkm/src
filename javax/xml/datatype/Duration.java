// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.datatype;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import javax.xml.namespace.QName;

// Referenced classes of package javax.xml.datatype:
//            DatatypeConstants

public abstract class Duration
{

    public Duration()
    {
    }

    public QName getXMLSchemaType()
    {
        boolean flag = isSet(DatatypeConstants.YEARS);
        boolean flag1 = isSet(DatatypeConstants.MONTHS);
        boolean flag2 = isSet(DatatypeConstants.DAYS);
        boolean flag3 = isSet(DatatypeConstants.HOURS);
        boolean flag4 = isSet(DatatypeConstants.MINUTES);
        boolean flag5 = isSet(DatatypeConstants.SECONDS);
        if(flag && flag1 && flag2 && flag3 && flag4 && flag5)
            return DatatypeConstants.DURATION;
        if(!flag && !flag1 && flag2 && flag3 && flag4 && flag5)
            return DatatypeConstants.DURATION_DAYTIME;
        if(flag && flag1 && !flag2 && !flag3 && !flag4 && !flag5)
            return DatatypeConstants.DURATION_YEARMONTH;
        else
            throw new IllegalStateException("javax.xml.datatype.Duration#getXMLSchemaType(): this Duration does not match one of the XML Schema date/time datatypes: year set = " + flag + " month set = " + flag1 + " day set = " + flag2 + " hour set = " + flag3 + " minute set = " + flag4 + " second set = " + flag5);
    }

    public abstract int getSign();

    public int getYears()
    {
        return getField(DatatypeConstants.YEARS).intValue();
    }

    public int getMonths()
    {
        return getField(DatatypeConstants.MONTHS).intValue();
    }

    public int getDays()
    {
        return getField(DatatypeConstants.DAYS).intValue();
    }

    public int getHours()
    {
        return getField(DatatypeConstants.HOURS).intValue();
    }

    public int getMinutes()
    {
        return getField(DatatypeConstants.MINUTES).intValue();
    }

    public int getSeconds()
    {
        return getField(DatatypeConstants.SECONDS).intValue();
    }

    public long getTimeInMillis(Calendar calendar)
    {
        Calendar calendar1 = (Calendar)calendar.clone();
        addTo(calendar1);
        return getCalendarTimeInMillis(calendar1) - getCalendarTimeInMillis(calendar);
    }

    public long getTimeInMillis(Date date)
    {
        GregorianCalendar gregoriancalendar = new GregorianCalendar();
        gregoriancalendar.setTime(date);
        addTo(gregoriancalendar);
        return getCalendarTimeInMillis(gregoriancalendar) - date.getTime();
    }

    public abstract Number getField(DatatypeConstants.Field field);

    public abstract boolean isSet(DatatypeConstants.Field field);

    public abstract Duration add(Duration duration);

    public abstract void addTo(Calendar calendar);

    public void addTo(Date date)
    {
        if(date == null)
        {
            throw new NullPointerException("Cannot call " + getClass().getName() + "#addTo(Date date) with date == null.");
        } else
        {
            GregorianCalendar gregoriancalendar = new GregorianCalendar();
            gregoriancalendar.setTime(date);
            addTo(((Calendar) (gregoriancalendar)));
            date.setTime(getCalendarTimeInMillis(gregoriancalendar));
            return;
        }
    }

    public Duration subtract(Duration duration)
    {
        return add(duration.negate());
    }

    public Duration multiply(int i)
    {
        return multiply(new BigDecimal(String.valueOf(i)));
    }

    public abstract Duration multiply(BigDecimal bigdecimal);

    public abstract Duration negate();

    public abstract Duration normalizeWith(Calendar calendar);

    public abstract int compare(Duration duration);

    public boolean isLongerThan(Duration duration)
    {
        return compare(duration) == 1;
    }

    public boolean isShorterThan(Duration duration)
    {
        return compare(duration) == -1;
    }

    public boolean equals(Object obj)
    {
        if(obj == null)
            throw new NullPointerException();
        if(!(obj instanceof Duration))
            return false;
        else
            return compare((Duration)obj) == 0;
    }

    public abstract int hashCode();

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        if(getSign() < 0)
            stringbuffer.append('-');
        stringbuffer.append('P');
        BigInteger biginteger = (BigInteger)getField(DatatypeConstants.YEARS);
        if(biginteger != null)
            stringbuffer.append(biginteger + "Y");
        BigInteger biginteger1 = (BigInteger)getField(DatatypeConstants.MONTHS);
        if(biginteger1 != null)
            stringbuffer.append(biginteger1 + "M");
        BigInteger biginteger2 = (BigInteger)getField(DatatypeConstants.DAYS);
        if(biginteger2 != null)
            stringbuffer.append(biginteger2 + "D");
        BigInteger biginteger3 = (BigInteger)getField(DatatypeConstants.HOURS);
        BigInteger biginteger4 = (BigInteger)getField(DatatypeConstants.MINUTES);
        BigDecimal bigdecimal = (BigDecimal)getField(DatatypeConstants.SECONDS);
        if(biginteger3 != null || biginteger4 != null || bigdecimal != null)
        {
            stringbuffer.append('T');
            if(biginteger3 != null)
                stringbuffer.append(biginteger3 + "H");
            if(biginteger4 != null)
                stringbuffer.append(biginteger4 + "M");
            if(bigdecimal != null)
                stringbuffer.append(toString(bigdecimal) + "S");
        }
        return stringbuffer.toString();
    }

    private String toString(BigDecimal bigdecimal)
    {
        String s = bigdecimal.unscaledValue().toString();
        int i = bigdecimal.scale();
        if(i == 0)
            return s;
        int j = s.length() - i;
        if(j == 0)
            return "0." + s;
        StringBuffer stringbuffer;
        if(j > 0)
        {
            stringbuffer = new StringBuffer(s);
            stringbuffer.insert(j, '.');
        } else
        {
            stringbuffer = new StringBuffer((3 - j) + s.length());
            stringbuffer.append("0.");
            for(int k = 0; k < -j; k++)
                stringbuffer.append('0');

            stringbuffer.append(s);
        }
        return stringbuffer.toString();
    }

    private static long getCalendarTimeInMillis(Calendar calendar)
    {
        return calendar.getTime().getTime();
    }
}

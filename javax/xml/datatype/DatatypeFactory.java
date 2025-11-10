// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.datatype;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.GregorianCalendar;

// Referenced classes of package javax.xml.datatype:
//            DatatypeConfigurationException, FactoryFinder, Duration, XMLGregorianCalendar

public abstract class DatatypeFactory
{

    protected DatatypeFactory()
    {
    }

    public static DatatypeFactory newInstance()
        throws DatatypeConfigurationException
    {
        try
        {
            return (DatatypeFactory)FactoryFinder.find("javax.xml.datatype.DatatypeFactory", "org.apache.xerces.jaxp.datatype.DatatypeFactoryImpl");
        }
        catch(FactoryFinder.ConfigurationError configurationerror)
        {
            throw new DatatypeConfigurationException(configurationerror.getMessage(), configurationerror.getException());
        }
    }

    public abstract Duration newDuration(String s);

    public abstract Duration newDuration(long l);

    public abstract Duration newDuration(boolean flag, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, BigInteger biginteger4, BigDecimal bigdecimal);

    public Duration newDuration(boolean flag, int i, int j, int k, int l, int i1, int j1)
    {
        BigInteger biginteger = i == 0x80000000 ? null : BigInteger.valueOf(i);
        BigInteger biginteger1 = j == 0x80000000 ? null : BigInteger.valueOf(j);
        BigInteger biginteger2 = k == 0x80000000 ? null : BigInteger.valueOf(k);
        BigInteger biginteger3 = l == 0x80000000 ? null : BigInteger.valueOf(l);
        BigInteger biginteger4 = i1 == 0x80000000 ? null : BigInteger.valueOf(i1);
        BigDecimal bigdecimal = j1 == 0x80000000 ? null : BigDecimal.valueOf(j1);
        return newDuration(flag, biginteger, biginteger1, biginteger2, biginteger3, biginteger4, bigdecimal);
    }

    public Duration newDurationDayTime(String s)
    {
        return newDuration(s);
    }

    public Duration newDurationDayTime(long l)
    {
        return newDuration(l);
    }

    public Duration newDurationDayTime(boolean flag, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3)
    {
        return newDuration(flag, ((BigInteger) (null)), ((BigInteger) (null)), biginteger, biginteger1, biginteger2, biginteger3 == null ? null : new BigDecimal(biginteger3));
    }

    public Duration newDurationDayTime(boolean flag, int i, int j, int k, int l)
    {
        return newDurationDayTime(flag, BigInteger.valueOf(i), BigInteger.valueOf(j), BigInteger.valueOf(k), BigInteger.valueOf(l));
    }

    public Duration newDurationYearMonth(String s)
    {
        return newDuration(s);
    }

    public Duration newDurationYearMonth(long l)
    {
        return newDuration(l);
    }

    public Duration newDurationYearMonth(boolean flag, BigInteger biginteger, BigInteger biginteger1)
    {
        return newDuration(flag, biginteger, biginteger1, ((BigInteger) (null)), ((BigInteger) (null)), ((BigInteger) (null)), ((BigDecimal) (null)));
    }

    public Duration newDurationYearMonth(boolean flag, int i, int j)
    {
        return newDurationYearMonth(flag, BigInteger.valueOf(i), BigInteger.valueOf(j));
    }

    public abstract XMLGregorianCalendar newXMLGregorianCalendar();

    public abstract XMLGregorianCalendar newXMLGregorianCalendar(String s);

    public abstract XMLGregorianCalendar newXMLGregorianCalendar(GregorianCalendar gregoriancalendar);

    public abstract XMLGregorianCalendar newXMLGregorianCalendar(BigInteger biginteger, int i, int j, int k, int l, int i1, BigDecimal bigdecimal, 
            int j1);

    public XMLGregorianCalendar newXMLGregorianCalendar(int i, int j, int k, int l, int i1, int j1, int k1, 
            int l1)
    {
        BigInteger biginteger = i == 0x80000000 ? null : BigInteger.valueOf(i);
        BigDecimal bigdecimal = null;
        if(k1 != 0x80000000)
        {
            if(k1 < 0 || k1 > 1000)
                throw new IllegalArgumentException("javax.xml.datatype.DatatypeFactory#newXMLGregorianCalendar(int year, int month, int day, int hour, int minute, int second, int millisecond, int timezone)with invalid millisecond: " + k1);
            bigdecimal = BigDecimal.valueOf(k1).movePointLeft(3);
        }
        return newXMLGregorianCalendar(biginteger, j, k, l, i1, j1, bigdecimal, l1);
    }

    public XMLGregorianCalendar newXMLGregorianCalendarDate(int i, int j, int k, int l)
    {
        return newXMLGregorianCalendar(i, j, k, 0x80000000, 0x80000000, 0x80000000, 0x80000000, l);
    }

    public XMLGregorianCalendar newXMLGregorianCalendarTime(int i, int j, int k, int l)
    {
        return newXMLGregorianCalendar(0x80000000, 0x80000000, 0x80000000, i, j, k, 0x80000000, l);
    }

    public XMLGregorianCalendar newXMLGregorianCalendarTime(int i, int j, int k, BigDecimal bigdecimal, int l)
    {
        return newXMLGregorianCalendar(((BigInteger) (null)), 0x80000000, 0x80000000, i, j, k, bigdecimal, l);
    }

    public XMLGregorianCalendar newXMLGregorianCalendarTime(int i, int j, int k, int l, int i1)
    {
        BigDecimal bigdecimal = null;
        if(l != 0x80000000)
        {
            if(l < 0 || l > 1000)
                throw new IllegalArgumentException("javax.xml.datatype.DatatypeFactory#newXMLGregorianCalendarTime(int hours, int minutes, int seconds, int milliseconds, int timezone)with invalid milliseconds: " + l);
            bigdecimal = BigDecimal.valueOf(l).movePointLeft(3);
        }
        return newXMLGregorianCalendarTime(i, j, k, bigdecimal, i1);
    }

    public static final String DATATYPEFACTORY_PROPERTY = "javax.xml.datatype.DatatypeFactory";
    public static final String DATATYPEFACTORY_IMPLEMENTATION_CLASS = "org.apache.xerces.jaxp.datatype.DatatypeFactoryImpl";
}

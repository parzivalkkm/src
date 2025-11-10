// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.datatype;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import javax.xml.namespace.QName;

// Referenced classes of package javax.xml.datatype:
//            Duration

public abstract class XMLGregorianCalendar
    implements Cloneable
{

    public XMLGregorianCalendar()
    {
    }

    public abstract void clear();

    public abstract void reset();

    public abstract void setYear(BigInteger biginteger);

    public abstract void setYear(int i);

    public abstract void setMonth(int i);

    public abstract void setDay(int i);

    public abstract void setTimezone(int i);

    public void setTime(int i, int j, int k)
    {
        setTime(i, j, k, ((BigDecimal) (null)));
    }

    public abstract void setHour(int i);

    public abstract void setMinute(int i);

    public abstract void setSecond(int i);

    public abstract void setMillisecond(int i);

    public abstract void setFractionalSecond(BigDecimal bigdecimal);

    public void setTime(int i, int j, int k, BigDecimal bigdecimal)
    {
        setHour(i);
        setMinute(j);
        setSecond(k);
        setFractionalSecond(bigdecimal);
    }

    public void setTime(int i, int j, int k, int l)
    {
        setHour(i);
        setMinute(j);
        setSecond(k);
        setMillisecond(l);
    }

    public abstract BigInteger getEon();

    public abstract int getYear();

    public abstract BigInteger getEonAndYear();

    public abstract int getMonth();

    public abstract int getDay();

    public abstract int getTimezone();

    public abstract int getHour();

    public abstract int getMinute();

    public abstract int getSecond();

    public int getMillisecond()
    {
        BigDecimal bigdecimal = getFractionalSecond();
        if(bigdecimal == null)
            return 0x80000000;
        else
            return getFractionalSecond().movePointRight(3).intValue();
    }

    public abstract BigDecimal getFractionalSecond();

    public abstract int compare(XMLGregorianCalendar xmlgregoriancalendar);

    public abstract XMLGregorianCalendar normalize();

    public boolean equals(Object obj)
    {
        if(obj == null)
            throw new NullPointerException("Cannot test null for equality with this XMLGregorianCalendar");
        boolean flag = false;
        if(obj instanceof XMLGregorianCalendar)
            flag = compare((XMLGregorianCalendar)obj) == 0;
        return flag;
    }

    public int hashCode()
    {
        int i = getTimezone();
        if(i == 0x80000000)
            i = 0;
        XMLGregorianCalendar xmlgregoriancalendar = this;
        if(i != 0)
            xmlgregoriancalendar = normalize();
        return xmlgregoriancalendar.getYear() + xmlgregoriancalendar.getMonth() + xmlgregoriancalendar.getDay() + xmlgregoriancalendar.getHour() + xmlgregoriancalendar.getMinute() + xmlgregoriancalendar.getSecond();
    }

    public abstract String toXMLFormat();

    public abstract QName getXMLSchemaType();

    public String toString()
    {
        return toXMLFormat();
    }

    public abstract boolean isValid();

    public abstract void add(Duration duration);

    public abstract GregorianCalendar toGregorianCalendar();

    public abstract GregorianCalendar toGregorianCalendar(TimeZone timezone, Locale locale, XMLGregorianCalendar xmlgregoriancalendar);

    public abstract TimeZone getTimeZone(int i);

    public abstract Object clone();
}

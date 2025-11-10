// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DateObjectDescription.java

package org.jfree.xml.factory.objects;

import java.util.Date;
import java.util.GregorianCalendar;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class DateObjectDescription extends AbstractObjectDescription
{

    public DateObjectDescription()
    {
        super(java.util.Date.class);
        setParameterDefinition("year", java.lang.Integer.class);
        setParameterDefinition("month", java.lang.Integer.class);
        setParameterDefinition("day", java.lang.Integer.class);
    }

    public Object createObject()
    {
        int y = getIntParameter("year");
        int m = getIntParameter("month");
        int d = getIntParameter("day");
        return (new GregorianCalendar(y, m, d)).getTime();
    }

    private int getIntParameter(String param)
    {
        Integer p = (Integer)getParameter(param);
        if(p == null)
            return 0;
        else
            return p.intValue();
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        if(o instanceof Date)
        {
            GregorianCalendar gc = new GregorianCalendar();
            gc.setTime((Date)o);
            int year = gc.get(1);
            int month = gc.get(2);
            int day = gc.get(5);
            setParameter("year", new Integer(year));
            setParameter("month", new Integer(month));
            setParameter("day", new Integer(day));
        } else
        {
            throw new ObjectFactoryException("Is no instance of java.util.Date");
        }
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleDateFormatObjectDescription.java

package org.jfree.xml.factory.objects;

import java.text.SimpleDateFormat;

// Referenced classes of package org.jfree.xml.factory.objects:
//            BeanObjectDescription, ObjectFactoryException

public class SimpleDateFormatObjectDescription extends BeanObjectDescription
{

    public SimpleDateFormatObjectDescription()
    {
        this(java.text.SimpleDateFormat.class);
    }

    public SimpleDateFormatObjectDescription(Class className)
    {
        this(className, true);
    }

    public SimpleDateFormatObjectDescription(Class className, boolean init)
    {
        super(className, false);
        setParameterDefinition("2DigitYearStart", java.util.Date.class);
        setParameterDefinition("calendar", java.util.Calendar.class);
        setParameterDefinition("dateFormatSymbols", java.text.DateFormatSymbols.class);
        setParameterDefinition("lenient", Boolean.TYPE);
        setParameterDefinition("numberFormat", java.text.NumberFormat.class);
        setParameterDefinition("localizedPattern", java.lang.String.class);
        setParameterDefinition("pattern", java.lang.String.class);
        ignoreParameter("localizedPattern");
        ignoreParameter("pattern");
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        super.setParameterFromObject(o);
        SimpleDateFormat format = (SimpleDateFormat)o;
        setParameter("localizedPattern", format.toLocalizedPattern());
        setParameter("pattern", format.toPattern());
    }

    public Object createObject()
    {
        SimpleDateFormat format = (SimpleDateFormat)super.createObject();
        if(getParameter("pattern") != null)
            format.applyPattern((String)getParameter("pattern"));
        if(getParameter("localizedPattern") != null)
            format.applyLocalizedPattern((String)getParameter("localizedPattern"));
        return format;
    }
}

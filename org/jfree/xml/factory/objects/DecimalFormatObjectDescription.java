// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DecimalFormatObjectDescription.java

package org.jfree.xml.factory.objects;

import java.text.DecimalFormat;

// Referenced classes of package org.jfree.xml.factory.objects:
//            BeanObjectDescription, ObjectFactoryException

public class DecimalFormatObjectDescription extends BeanObjectDescription
{

    public DecimalFormatObjectDescription()
    {
        this(java.text.DecimalFormat.class);
    }

    public DecimalFormatObjectDescription(Class className)
    {
        super(className, false);
        setParameterDefinition("localizedPattern", java.lang.String.class);
        setParameterDefinition("pattern", java.lang.String.class);
        setParameterDefinition("decimalFormatSymbols", java.text.DecimalFormatSymbols.class);
        setParameterDefinition("decimalSeparatorAlwaysShown", Boolean.TYPE);
        setParameterDefinition("groupingSize", Integer.TYPE);
        setParameterDefinition("groupingUsed", Boolean.TYPE);
        setParameterDefinition("maximumFractionDigits", Integer.TYPE);
        setParameterDefinition("maximumIntegerDigits", Integer.TYPE);
        setParameterDefinition("minimumFractionDigits", Integer.TYPE);
        setParameterDefinition("minimumIntegerDigits", Integer.TYPE);
        setParameterDefinition("multiplier", Integer.TYPE);
        setParameterDefinition("negativePrefix", java.lang.String.class);
        setParameterDefinition("negativeSuffix", java.lang.String.class);
        setParameterDefinition("parseIntegerOnly", Boolean.TYPE);
        setParameterDefinition("positivePrefix", java.lang.String.class);
        setParameterDefinition("positiveSuffix", java.lang.String.class);
        ignoreParameter("localizedPattern");
        ignoreParameter("pattern");
    }

    /**
     * @deprecated Method DecimalFormatObjectDescription is deprecated
     */

    public DecimalFormatObjectDescription(Class className, boolean init)
    {
        this(className);
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        super.setParameterFromObject(o);
        DecimalFormat format = (DecimalFormat)o;
        setParameter("localizedPattern", format.toLocalizedPattern());
        setParameter("pattern", format.toPattern());
    }

    public Object createObject()
    {
        DecimalFormat format = (DecimalFormat)super.createObject();
        if(getParameter("pattern") != null)
            format.applyPattern((String)getParameter("pattern"));
        if(getParameter("localizedPattern") != null)
            format.applyLocalizedPattern((String)getParameter("localizedPattern"));
        return format;
    }
}

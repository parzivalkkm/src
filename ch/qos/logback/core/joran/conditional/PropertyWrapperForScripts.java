// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyWrapperForScripts.java

package ch.qos.logback.core.joran.conditional;

import ch.qos.logback.core.spi.PropertyContainer;
import ch.qos.logback.core.util.OptionHelper;

public class PropertyWrapperForScripts
{

    public PropertyWrapperForScripts()
    {
    }

    public void setPropertyContainers(PropertyContainer local, PropertyContainer context)
    {
        this.local = local;
        this.context = context;
    }

    public boolean isNull(String k)
    {
        String val = OptionHelper.propertyLookup(k, local, context);
        return val == null;
    }

    public boolean isDefined(String k)
    {
        String val = OptionHelper.propertyLookup(k, local, context);
        return val != null;
    }

    public String p(String k)
    {
        return property(k);
    }

    public String property(String k)
    {
        String val = OptionHelper.propertyLookup(k, local, context);
        if(val != null)
            return val;
        else
            return "";
    }

    PropertyContainer local;
    PropertyContainer context;
}

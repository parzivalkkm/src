// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResourceExistsPropertyDefiner.java

package ch.qos.logback.core.property;

import ch.qos.logback.core.PropertyDefinerBase;
import ch.qos.logback.core.util.Loader;
import ch.qos.logback.core.util.OptionHelper;
import java.net.URL;

public class ResourceExistsPropertyDefiner extends PropertyDefinerBase
{

    public ResourceExistsPropertyDefiner()
    {
    }

    public String getResource()
    {
        return resourceStr;
    }

    public void setResource(String resource)
    {
        resourceStr = resource;
    }

    public String getPropertyValue()
    {
        if(OptionHelper.isNullOrEmpty(resourceStr))
        {
            addError("The \"resource\" property must be set.");
            return null;
        } else
        {
            URL resourceURL = Loader.getResourceBySelfClassLoader(resourceStr);
            return booleanAsStr(resourceURL != null);
        }
    }

    String resourceStr;
}

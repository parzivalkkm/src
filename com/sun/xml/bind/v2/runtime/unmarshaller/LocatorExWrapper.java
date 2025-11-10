// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocatorExWrapper.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import javax.xml.bind.ValidationEventLocator;
import javax.xml.bind.helpers.ValidationEventLocatorImpl;
import org.xml.sax.Locator;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            LocatorEx

class LocatorExWrapper
    implements LocatorEx
{

    public LocatorExWrapper(Locator locator)
    {
        this.locator = locator;
    }

    public ValidationEventLocator getLocation()
    {
        return new ValidationEventLocatorImpl(locator);
    }

    public String getPublicId()
    {
        return locator.getPublicId();
    }

    public String getSystemId()
    {
        return locator.getSystemId();
    }

    public int getLineNumber()
    {
        return locator.getLineNumber();
    }

    public int getColumnNumber()
    {
        return locator.getColumnNumber();
    }

    private final Locator locator;
}

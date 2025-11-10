// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;

import org.xml.sax.Locator;

public class LocatorImpl
    implements Locator
{

    public LocatorImpl()
    {
    }

    public LocatorImpl(Locator locator)
    {
        setPublicId(locator.getPublicId());
        setSystemId(locator.getSystemId());
        setLineNumber(locator.getLineNumber());
        setColumnNumber(locator.getColumnNumber());
    }

    public String getPublicId()
    {
        return publicId;
    }

    public String getSystemId()
    {
        return systemId;
    }

    public int getLineNumber()
    {
        return lineNumber;
    }

    public int getColumnNumber()
    {
        return columnNumber;
    }

    public void setPublicId(String s)
    {
        publicId = s;
    }

    public void setSystemId(String s)
    {
        systemId = s;
    }

    public void setLineNumber(int i)
    {
        lineNumber = i;
    }

    public void setColumnNumber(int i)
    {
        columnNumber = i;
    }

    private String publicId;
    private String systemId;
    private int lineNumber;
    private int columnNumber;
}

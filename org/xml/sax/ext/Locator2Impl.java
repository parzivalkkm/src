// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.ext;

import org.xml.sax.Locator;
import org.xml.sax.helpers.LocatorImpl;

// Referenced classes of package org.xml.sax.ext:
//            Locator2

public class Locator2Impl extends LocatorImpl
    implements Locator2
{

    public Locator2Impl()
    {
    }

    public Locator2Impl(Locator locator)
    {
        super(locator);
        if(locator instanceof Locator2)
        {
            Locator2 locator2 = (Locator2)locator;
            version = locator2.getXMLVersion();
            encoding = locator2.getEncoding();
        }
    }

    public String getXMLVersion()
    {
        return version;
    }

    public String getEncoding()
    {
        return encoding;
    }

    public void setXMLVersion(String s)
    {
        version = s;
    }

    public void setEncoding(String s)
    {
        encoding = s;
    }

    private String encoding;
    private String version;
}

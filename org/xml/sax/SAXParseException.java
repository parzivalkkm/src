// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax;


// Referenced classes of package org.xml.sax:
//            SAXException, Locator

public class SAXParseException extends SAXException
{

    public SAXParseException(String s, Locator locator)
    {
        super(s);
        if(locator != null)
            init(locator.getPublicId(), locator.getSystemId(), locator.getLineNumber(), locator.getColumnNumber());
        else
            init(null, null, -1, -1);
    }

    public SAXParseException(String s, Locator locator, Exception exception)
    {
        super(s, exception);
        if(locator != null)
            init(locator.getPublicId(), locator.getSystemId(), locator.getLineNumber(), locator.getColumnNumber());
        else
            init(null, null, -1, -1);
    }

    public SAXParseException(String s, String s1, String s2, int i, int j)
    {
        super(s);
        init(s1, s2, i, j);
    }

    public SAXParseException(String s, String s1, String s2, int i, int j, Exception exception)
    {
        super(s, exception);
        init(s1, s2, i, j);
    }

    private void init(String s, String s1, int i, int j)
    {
        publicId = s;
        systemId = s1;
        lineNumber = i;
        columnNumber = j;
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

    private String publicId;
    private String systemId;
    private int lineNumber;
    private int columnNumber;
    static final long serialVersionUID = 0xb193069484371e28L;
}

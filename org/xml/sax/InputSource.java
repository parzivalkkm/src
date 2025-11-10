// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax;

import java.io.InputStream;
import java.io.Reader;

public class InputSource
{

    public InputSource()
    {
    }

    public InputSource(String s)
    {
        setSystemId(s);
    }

    public InputSource(InputStream inputstream)
    {
        setByteStream(inputstream);
    }

    public InputSource(Reader reader)
    {
        setCharacterStream(reader);
    }

    public void setPublicId(String s)
    {
        publicId = s;
    }

    public String getPublicId()
    {
        return publicId;
    }

    public void setSystemId(String s)
    {
        systemId = s;
    }

    public String getSystemId()
    {
        return systemId;
    }

    public void setByteStream(InputStream inputstream)
    {
        byteStream = inputstream;
    }

    public InputStream getByteStream()
    {
        return byteStream;
    }

    public void setEncoding(String s)
    {
        encoding = s;
    }

    public String getEncoding()
    {
        return encoding;
    }

    public void setCharacterStream(Reader reader)
    {
        characterStream = reader;
    }

    public Reader getCharacterStream()
    {
        return characterStream;
    }

    private String publicId;
    private String systemId;
    private InputStream byteStream;
    private String encoding;
    private Reader characterStream;
}

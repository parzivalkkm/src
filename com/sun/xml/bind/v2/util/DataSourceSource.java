// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DataSourceSource.java

package com.sun.xml.bind.v2.util;

import java.io.*;
import javax.activation.*;
import javax.xml.transform.stream.StreamSource;

public final class DataSourceSource extends StreamSource
{

    public DataSourceSource(DataHandler dh)
        throws MimeTypeParseException
    {
        this(dh.getDataSource());
    }

    public DataSourceSource(DataSource source)
        throws MimeTypeParseException
    {
        this.source = source;
        String ct = source.getContentType();
        if(ct == null)
        {
            charset = null;
        } else
        {
            MimeType mimeType = new MimeType(ct);
            charset = mimeType.getParameter("charset");
        }
    }

    public void setReader(Reader reader)
    {
        throw new UnsupportedOperationException();
    }

    public void setInputStream(InputStream inputStream)
    {
        throw new UnsupportedOperationException();
    }

    public Reader getReader()
    {
        try
        {
            if(charset == null)
                return null;
        }
        catch(IOException e)
        {
            throw new RuntimeException(e);
        }
        if(r == null)
            r = new InputStreamReader(source.getInputStream(), charset);
        return r;
    }

    public InputStream getInputStream()
    {
        try
        {
            if(charset != null)
                return null;
        }
        catch(IOException e)
        {
            throw new RuntimeException(e);
        }
        if(is == null)
            is = source.getInputStream();
        return is;
    }

    public DataSource getDataSource()
    {
        return source;
    }

    private final DataSource source;
    private final String charset;
    private Reader r;
    private InputStream is;
}

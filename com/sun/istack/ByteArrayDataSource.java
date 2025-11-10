// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteArrayDataSource.java

package com.sun.istack;

import java.io.*;
import javax.activation.DataSource;

public final class ByteArrayDataSource
    implements DataSource
{

    public ByteArrayDataSource(byte buf[], String contentType)
    {
        this(buf, buf.length, contentType);
    }

    public ByteArrayDataSource(byte buf[], int length, String contentType)
    {
        this.buf = buf;
        len = length;
        this.contentType = contentType;
    }

    public String getContentType()
    {
        if(contentType == null)
            return "application/octet-stream";
        else
            return contentType;
    }

    public InputStream getInputStream()
    {
        return new ByteArrayInputStream(buf, 0, len);
    }

    public String getName()
    {
        return null;
    }

    public OutputStream getOutputStream()
    {
        throw new UnsupportedOperationException();
    }

    private final String contentType;
    private final byte buf[];
    private final int len;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StreamingDataHandler.java

package org.jvnet.staxex;

import java.io.*;
import java.net.URL;
import javax.activation.DataHandler;
import javax.activation.DataSource;

public abstract class StreamingDataHandler extends DataHandler
    implements Closeable
{

    public StreamingDataHandler(Object o, String s)
    {
        super(o, s);
    }

    public StreamingDataHandler(URL url)
    {
        super(url);
    }

    public StreamingDataHandler(DataSource dataSource)
    {
        super(dataSource);
    }

    public abstract InputStream readOnce()
        throws IOException;

    public abstract void moveTo(File file)
        throws IOException;

    public abstract void close()
        throws IOException;

    public String getHrefCid()
    {
        return hrefCid;
    }

    public void setHrefCid(String cid)
    {
        hrefCid = cid;
    }

    private String hrefCid;
}

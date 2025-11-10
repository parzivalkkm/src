// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DataHandler.java

package javax.activation;

import java.io.*;

// Referenced classes of package javax.activation:
//            DataSource, DataHandler

class DataHandlerDataSource
    implements DataSource
{

    public DataHandlerDataSource(DataHandler dh)
    {
        dataHandler = null;
        dataHandler = dh;
    }

    public InputStream getInputStream()
        throws IOException
    {
        return dataHandler.getInputStream();
    }

    public OutputStream getOutputStream()
        throws IOException
    {
        return dataHandler.getOutputStream();
    }

    public String getContentType()
    {
        return dataHandler.getContentType();
    }

    public String getName()
    {
        return dataHandler.getName();
    }

    DataHandler dataHandler;
}

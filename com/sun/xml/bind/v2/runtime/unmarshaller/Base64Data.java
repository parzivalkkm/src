// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Base64Data.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.v2.runtime.output.Pcdata;
import com.sun.xml.bind.v2.runtime.output.UTF8XmlOutput;
import com.sun.xml.bind.v2.util.ByteArrayOutputStreamEx;
import java.io.*;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

public final class Base64Data extends Pcdata
{

    public Base64Data()
    {
    }

    public void set(byte data[], int len, String mimeType)
    {
        this.data = data;
        dataLen = len;
        dataHandler = null;
        this.mimeType = mimeType;
    }

    public void set(byte data[], String mimeType)
    {
        set(data, data.length, mimeType);
    }

    public void set(DataHandler data)
    {
        if(!$assertionsDisabled && data == null)
        {
            throw new AssertionError();
        } else
        {
            dataHandler = data;
            this.data = null;
            return;
        }
    }

    public DataHandler getDataHandler()
    {
        if(dataHandler == null)
            dataHandler = new DataHandler(new DataSource() {

                public String getContentType()
                {
                    return getMimeType();
                }

                public InputStream getInputStream()
                {
                    return new ByteArrayInputStream(data, 0, dataLen);
                }

                public String getName()
                {
                    return null;
                }

                public OutputStream getOutputStream()
                {
                    throw new UnsupportedOperationException();
                }

                final Base64Data this$0;

            
            {
                this.this$0 = Base64Data.this;
                super();
            }
            }
);
        return dataHandler;
    }

    public byte[] getExact()
    {
        get();
        if(dataLen != data.length)
        {
            byte buf[] = new byte[dataLen];
            System.arraycopy(data, 0, buf, 0, dataLen);
            data = buf;
        }
        return data;
    }

    public InputStream getInputStream()
        throws IOException
    {
        if(dataHandler != null)
            return dataHandler.getInputStream();
        else
            return new ByteArrayInputStream(data, 0, dataLen);
    }

    public boolean hasData()
    {
        return data != null;
    }

    public byte[] get()
    {
        if(data == null)
            try
            {
                ByteArrayOutputStreamEx baos = new ByteArrayOutputStreamEx(1024);
                InputStream is = dataHandler.getDataSource().getInputStream();
                baos.readFrom(is);
                is.close();
                data = baos.getBuffer();
                dataLen = baos.size();
            }
            catch(IOException e)
            {
                dataLen = 0;
            }
        return data;
    }

    public int getDataLen()
    {
        return dataLen;
    }

    public String getMimeType()
    {
        if(mimeType == null)
            return "application/octet-stream";
        else
            return mimeType;
    }

    public int length()
    {
        get();
        return ((dataLen + 2) / 3) * 4;
    }

    public char charAt(int index)
    {
        int offset = index % 4;
        int base = (index / 4) * 3;
        switch(offset)
        {
        case 0: // '\0'
            return DatatypeConverterImpl.encode(data[base] >> 2);

        case 1: // '\001'
            byte b1;
            if(base + 1 < dataLen)
                b1 = data[base + 1];
            else
                b1 = 0;
            return DatatypeConverterImpl.encode((data[base] & 3) << 4 | b1 >> 4 & 0xf);

        case 2: // '\002'
            if(base + 1 < dataLen)
            {
                byte b1 = data[base + 1];
                byte b2;
                if(base + 2 < dataLen)
                    b2 = data[base + 2];
                else
                    b2 = 0;
                return DatatypeConverterImpl.encode((b1 & 0xf) << 2 | b2 >> 6 & 3);
            } else
            {
                return '=';
            }

        case 3: // '\003'
            if(base + 2 < dataLen)
                return DatatypeConverterImpl.encode(data[base + 2] & 0x3f);
            else
                return '=';
        }
        throw new IllegalStateException();
    }

    public CharSequence subSequence(int start, int end)
    {
        StringBuilder buf = new StringBuilder();
        get();
        for(int i = start; i < end; i++)
            buf.append(charAt(i));

        return buf;
    }

    public String toString()
    {
        get();
        return DatatypeConverterImpl._printBase64Binary(data, 0, dataLen);
    }

    public void writeTo(char buf[], int start)
    {
        get();
        DatatypeConverterImpl._printBase64Binary(data, 0, dataLen, buf, start);
    }

    public void writeTo(UTF8XmlOutput output)
        throws IOException
    {
        get();
        output.text(data, dataLen);
    }

    public void writeTo(XMLStreamWriter output)
        throws IOException, XMLStreamException
    {
        get();
        DatatypeConverterImpl._printBase64Binary(data, 0, dataLen, output);
    }

    private DataHandler dataHandler;
    private byte data[];
    private int dataLen;
    private String mimeType;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/unmarshaller/Base64Data.desiredAssertionStatus();



}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Base64Data.java

package org.jvnet.staxex;

import java.io.*;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package org.jvnet.staxex:
//            StreamingDataHandler, ByteArrayOutputStreamEx, Base64EncoderStream, Base64Encoder

public class Base64Data
    implements CharSequence, Cloneable
{
    private static final class FilterDataHandler extends StreamingDataHandler
    {

        public InputStream readOnce()
            throws IOException
        {
            return getDataSource().getInputStream();
        }

        public void moveTo(File dst)
            throws IOException
        {
            byte buf[];
            InputStream in;
            OutputStream out;
            buf = new byte[8192];
            in = null;
            out = null;
            in = getDataSource().getInputStream();
            out = new FileOutputStream(dst);
            do
            {
                int amountRead = in.read(buf);
                if(amountRead == -1)
                    break;
                out.write(buf, 0, amountRead);
            } while(true);
            if(in != null)
                try
                {
                    in.close();
                }
                catch(IOException ioexception) { }
            if(out != null)
                try
                {
                    out.close();
                }
                catch(IOException ioexception1) { }
            break MISSING_BLOCK_LABEL_123;
            Exception exception;
            exception;
            if(in != null)
                try
                {
                    in.close();
                }
                catch(IOException ioexception2) { }
            if(out != null)
                try
                {
                    out.close();
                }
                catch(IOException ioexception3) { }
            throw exception;
        }

        public void close()
            throws IOException
        {
        }

        FilterDataHandler(DataHandler dh)
        {
            super(dh.getDataSource());
        }
    }

    private final class Base64StreamingDataHandler extends StreamingDataHandler
    {

        public InputStream readOnce()
            throws IOException
        {
            return getDataSource().getInputStream();
        }

        public void moveTo(File dst)
            throws IOException
        {
            FileOutputStream fout = new FileOutputStream(dst);
            fout.write(data, 0, dataLen);
            fout.close();
            break MISSING_BLOCK_LABEL_42;
            Exception exception;
            exception;
            fout.close();
            throw exception;
        }

        public void close()
            throws IOException
        {
        }

        final Base64Data this$0;

        Base64StreamingDataHandler(DataSource source)
        {
            this$0 = Base64Data.this;
            super(source);
        }
    }

    private final class Base64DataSource
        implements DataSource
    {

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

        private Base64DataSource()
        {
            this$0 = Base64Data.this;
            super();
        }

    }


    public Base64Data()
    {
    }

    public Base64Data(Base64Data that)
    {
        that.get();
        if(that.dataCloneByRef)
        {
            data = that.data;
        } else
        {
            data = new byte[that.dataLen];
            System.arraycopy(that.data, 0, data, 0, that.dataLen);
        }
        dataCloneByRef = true;
        dataLen = that.dataLen;
        dataHandler = null;
        mimeType = that.mimeType;
    }

    public void set(byte data[], int len, String mimeType, boolean cloneByRef)
    {
        this.data = data;
        dataLen = len;
        dataCloneByRef = cloneByRef;
        dataHandler = null;
        this.mimeType = mimeType;
    }

    public void set(byte data[], int len, String mimeType)
    {
        set(data, len, mimeType, false);
    }

    public void set(byte data[], String mimeType)
    {
        set(data, data.length, mimeType, false);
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
            dataHandler = new Base64StreamingDataHandler(new Base64DataSource());
        else
        if(!(dataHandler instanceof StreamingDataHandler))
            dataHandler = new FilterDataHandler(dataHandler);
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
                dataCloneByRef = true;
            }
            catch(IOException e)
            {
                dataLen = 0;
            }
        return data;
    }

    public int getDataLen()
    {
        get();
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
            return Base64Encoder.encode(data[base] >> 2);

        case 1: // '\001'
            byte b1;
            if(base + 1 < dataLen)
                b1 = data[base + 1];
            else
                b1 = 0;
            return Base64Encoder.encode((data[base] & 3) << 4 | b1 >> 4 & 0xf);

        case 2: // '\002'
            if(base + 1 < dataLen)
            {
                byte b1 = data[base + 1];
                byte b2;
                if(base + 2 < dataLen)
                    b2 = data[base + 2];
                else
                    b2 = 0;
                return Base64Encoder.encode((b1 & 0xf) << 2 | b2 >> 6 & 3);
            } else
            {
                return '=';
            }

        case 3: // '\003'
            if(base + 2 < dataLen)
                return Base64Encoder.encode(data[base + 2] & 0x3f);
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
        return Base64Encoder.print(data, 0, dataLen);
    }

    public void writeTo(char buf[], int start)
    {
        get();
        Base64Encoder.print(data, 0, dataLen, buf, start);
    }

    public void writeTo(XMLStreamWriter output)
        throws IOException, XMLStreamException
    {
        if(data == null)
        {
            try
            {
                InputStream is = dataHandler.getDataSource().getInputStream();
                ByteArrayOutputStream outStream = new ByteArrayOutputStream();
                Base64EncoderStream encWriter = new Base64EncoderStream(output, outStream);
                byte buffer[] = new byte[CHUNK_SIZE];
                int b;
                while((b = is.read(buffer)) != -1) 
                    encWriter.write(buffer, 0, b);
                outStream.close();
                encWriter.close();
            }
            catch(IOException e)
            {
                dataLen = 0;
                throw e;
            }
        } else
        {
            String s = Base64Encoder.print(data, 0, dataLen);
            output.writeCharacters(s);
        }
    }

    public Base64Data clone()
    {
        try
        {
            Base64Data clone = (Base64Data)super.clone();
            clone.get();
            if(clone.dataCloneByRef)
            {
                data = clone.data;
            } else
            {
                data = new byte[clone.dataLen];
                System.arraycopy(clone.data, 0, data, 0, clone.dataLen);
            }
            dataCloneByRef = true;
            dataLen = clone.dataLen;
            dataHandler = null;
            mimeType = clone.mimeType;
            return clone;
        }
        catch(CloneNotSupportedException ex)
        {
            Logger.getLogger(org/jvnet/staxex/Base64Data.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    static String getProperty(final String propName)
    {
        if(System.getSecurityManager() == null)
            return System.getProperty(propName);
        else
            return (String)AccessController.doPrivileged(new PrivilegedAction() {

                public Object run()
                {
                    return System.getProperty(propName);
                }

                final String val$propName;

            
            {
                propName = s;
                super();
            }
            }
);
    }

    public String getHrefCid()
    {
        if(hrefCid == null && dataHandler != null && (dataHandler instanceof StreamingDataHandler))
            hrefCid = ((StreamingDataHandler)dataHandler).getHrefCid();
        return hrefCid;
    }

    public void setHrefCid(String cid)
    {
        hrefCid = cid;
        if(dataHandler != null && (dataHandler instanceof StreamingDataHandler))
            ((StreamingDataHandler)dataHandler).setHrefCid(cid);
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private DataHandler dataHandler;
    private byte data[];
    private String hrefCid;
    private int dataLen;
    private boolean dataCloneByRef;
    private String mimeType;
    private static final Logger logger;
    private static final int CHUNK_SIZE;
    static final boolean $assertionsDisabled = !org/jvnet/staxex/Base64Data.desiredAssertionStatus();

    static 
    {
        logger = Logger.getLogger(org/jvnet/staxex/Base64Data.getName());
        int bufSize = 1024;
        try
        {
            String bufSizeStr = getProperty("org.jvnet.staxex.Base64DataStreamWriteBufferSize");
            if(bufSizeStr != null)
                bufSize = Integer.parseInt(bufSizeStr);
        }
        catch(Exception e)
        {
            logger.log(Level.INFO, "Error reading org.jvnet.staxex.Base64DataStreamWriteBufferSize property", e);
        }
        CHUNK_SIZE = bufSize;
    }


}

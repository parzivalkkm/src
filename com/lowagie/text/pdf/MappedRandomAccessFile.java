// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.*;
import java.lang.reflect.Method;
import java.nio.*;
import java.nio.channels.FileChannel;
import java.security.AccessController;
import java.security.PrivilegedAction;

public class MappedRandomAccessFile
{

    public MappedRandomAccessFile(String s, String s1)
        throws FileNotFoundException, IOException
    {
        mappedByteBuffer = null;
        channel = null;
        if(s1.equals("rw"))
            init((new RandomAccessFile(s, s1)).getChannel(), java.nio.channels.FileChannel.MapMode.READ_WRITE);
        else
            init((new FileInputStream(s)).getChannel(), java.nio.channels.FileChannel.MapMode.READ_ONLY);
    }

    private void init(FileChannel filechannel, java.nio.channels.FileChannel.MapMode mapmode)
        throws IOException
    {
        channel = filechannel;
        mappedByteBuffer = filechannel.map(mapmode, 0L, filechannel.size());
        mappedByteBuffer.load();
    }

    public FileChannel getChannel()
    {
        return channel;
    }

    public int read()
    {
        try
        {
            byte byte0 = mappedByteBuffer.get();
            int i = byte0 & 0xff;
            return i;
        }
        catch(BufferUnderflowException bufferunderflowexception)
        {
            return -1;
        }
    }

    public int read(byte abyte0[], int i, int j)
    {
        int k = mappedByteBuffer.position();
        int l = mappedByteBuffer.limit();
        if(k == l)
            return -1;
        int i1 = (k + j) - i;
        if(i1 > l)
            j = l - k;
        mappedByteBuffer.get(abyte0, i, j);
        return j;
    }

    public long getFilePointer()
    {
        return (long)mappedByteBuffer.position();
    }

    public void seek(long l)
    {
        mappedByteBuffer.position((int)l);
    }

    public long length()
    {
        return (long)mappedByteBuffer.limit();
    }

    public void close()
        throws IOException
    {
        clean(mappedByteBuffer);
        mappedByteBuffer = null;
        if(channel != null)
            channel.close();
        channel = null;
    }

    protected void finalize()
        throws Throwable
    {
        close();
        super.finalize();
    }

    public static boolean clean(ByteBuffer bytebuffer)
    {
        if(bytebuffer == null || !bytebuffer.isDirect())
        {
            return false;
        } else
        {
            Boolean boolean1 = (Boolean)AccessController.doPrivileged(new PrivilegedAction(bytebuffer) {

                public Object run()
                {
                    Boolean boolean2 = Boolean.FALSE;
                    try
                    {
                        Method method = buffer.getClass().getMethod("cleaner", (Class[])null);
                        method.setAccessible(true);
                        Object obj = method.invoke(buffer, (Object[])null);
                        Method method1 = obj.getClass().getMethod("clean", (Class[])null);
                        method1.invoke(obj, (Object[])null);
                        boolean2 = Boolean.TRUE;
                    }
                    catch(Exception exception) { }
                    return boolean2;
                }

            
            {
                super();
            }
            }
);
            return boolean1.booleanValue();
        }
    }

    private MappedByteBuffer mappedByteBuffer;
    private FileChannel channel;
}

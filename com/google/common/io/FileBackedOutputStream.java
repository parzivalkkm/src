// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileBackedOutputStream.java

package com.google.common.io;

import java.io.*;

// Referenced classes of package com.google.common.io:
//            ByteSource

public final class FileBackedOutputStream extends OutputStream
{
    private static class MemoryOutput extends ByteArrayOutputStream
    {

        byte[] getBuffer()
        {
            return buf;
        }

        int getCount()
        {
            return count;
        }

        private MemoryOutput()
        {
        }

    }


    synchronized File getFile()
    {
        return file;
    }

    public FileBackedOutputStream(int fileThreshold)
    {
        this(fileThreshold, false);
    }

    public FileBackedOutputStream(int fileThreshold, boolean resetOnFinalize)
    {
        this.fileThreshold = fileThreshold;
        this.resetOnFinalize = resetOnFinalize;
        memory = new MemoryOutput();
        out = memory;
        if(resetOnFinalize)
            source = new ByteSource() {

                public InputStream openStream()
                    throws IOException
                {
                    return openInputStream();
                }

                protected void finalize()
                {
                    try
                    {
                        reset();
                    }
                    catch(Throwable t)
                    {
                        t.printStackTrace(System.err);
                    }
                }

                final FileBackedOutputStream this$0;

            
            {
                this.this$0 = FileBackedOutputStream.this;
                super();
            }
            }
;
        else
            source = new ByteSource() {

                public InputStream openStream()
                    throws IOException
                {
                    return openInputStream();
                }

                final FileBackedOutputStream this$0;

            
            {
                this.this$0 = FileBackedOutputStream.this;
                super();
            }
            }
;
    }

    public ByteSource asByteSource()
    {
        return source;
    }

    private synchronized InputStream openInputStream()
        throws IOException
    {
        if(file != null)
            return new FileInputStream(file);
        else
            return new ByteArrayInputStream(memory.getBuffer(), 0, memory.getCount());
    }

    public synchronized void reset()
        throws IOException
    {
        close();
        if(memory == null)
            memory = new MemoryOutput();
        else
            memory.reset();
        out = memory;
        if(file != null)
        {
            File deleteMe = file;
            file = null;
            if(!deleteMe.delete())
                throw new IOException((new StringBuilder()).append("Could not delete: ").append(deleteMe).toString());
        }
        break MISSING_BLOCK_LABEL_186;
        Exception exception;
        exception;
        if(memory == null)
            memory = new MemoryOutput();
        else
            memory.reset();
        out = memory;
        if(file != null)
        {
            File deleteMe = file;
            file = null;
            if(!deleteMe.delete())
                throw new IOException((new StringBuilder()).append("Could not delete: ").append(deleteMe).toString());
        }
        throw exception;
    }

    public synchronized void write(int b)
        throws IOException
    {
        update(1);
        out.write(b);
    }

    public synchronized void write(byte b[])
        throws IOException
    {
        write(b, 0, b.length);
    }

    public synchronized void write(byte b[], int off, int len)
        throws IOException
    {
        update(len);
        out.write(b, off, len);
    }

    public synchronized void close()
        throws IOException
    {
        out.close();
    }

    public synchronized void flush()
        throws IOException
    {
        out.flush();
    }

    private void update(int len)
        throws IOException
    {
        if(file == null && memory.getCount() + len > fileThreshold)
        {
            File temp = File.createTempFile("FileBackedOutputStream", null);
            if(resetOnFinalize)
                temp.deleteOnExit();
            FileOutputStream transfer = new FileOutputStream(temp);
            transfer.write(memory.getBuffer(), 0, memory.getCount());
            transfer.flush();
            out = transfer;
            file = temp;
            memory = null;
        }
    }

    private final int fileThreshold;
    private final boolean resetOnFinalize;
    private final ByteSource source;
    private OutputStream out;
    private MemoryOutput memory;
    private File file;

}

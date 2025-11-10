// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeferredFileOutputStream.java

package org.apache.commons.io.output;

import java.io.*;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

// Referenced classes of package org.apache.commons.io.output:
//            ThresholdingOutputStream, AbstractByteArrayOutputStream, ByteArrayOutputStream

public class DeferredFileOutputStream extends ThresholdingOutputStream
{

    public DeferredFileOutputStream(int threshold, File outputFile)
    {
        this(threshold, outputFile, null, null, null, 1024);
    }

    public DeferredFileOutputStream(int threshold, int initialBufferSize, File outputFile)
    {
        this(threshold, outputFile, null, null, null, initialBufferSize);
        if(initialBufferSize < 0)
            throw new IllegalArgumentException("Initial buffer size must be atleast 0.");
        else
            return;
    }

    public DeferredFileOutputStream(int threshold, String prefix, String suffix, File directory)
    {
        this(threshold, null, prefix, suffix, directory, 1024);
        if(prefix == null)
            throw new IllegalArgumentException("Temporary file prefix is missing");
        else
            return;
    }

    public DeferredFileOutputStream(int threshold, int initialBufferSize, String prefix, String suffix, File directory)
    {
        this(threshold, null, prefix, suffix, directory, initialBufferSize);
        if(prefix == null)
            throw new IllegalArgumentException("Temporary file prefix is missing");
        if(initialBufferSize < 0)
            throw new IllegalArgumentException("Initial buffer size must be atleast 0.");
        else
            return;
    }

    private DeferredFileOutputStream(int threshold, File outputFile, String prefix, String suffix, File directory, int initialBufferSize)
    {
        super(threshold);
        closed = false;
        this.outputFile = outputFile;
        this.prefix = prefix;
        this.suffix = suffix;
        this.directory = directory;
        memoryOutputStream = new ByteArrayOutputStream(initialBufferSize);
        currentOutputStream = memoryOutputStream;
    }

    protected OutputStream getStream()
        throws IOException
    {
        return currentOutputStream;
    }

    protected void thresholdReached()
        throws IOException
    {
        if(prefix != null)
            outputFile = File.createTempFile(prefix, suffix, directory);
        FileUtils.forceMkdirParent(outputFile);
        FileOutputStream fos = new FileOutputStream(outputFile);
        try
        {
            memoryOutputStream.writeTo(fos);
        }
        catch(IOException e)
        {
            fos.close();
            throw e;
        }
        currentOutputStream = fos;
        memoryOutputStream = null;
    }

    public boolean isInMemory()
    {
        return !isThresholdExceeded();
    }

    public byte[] getData()
    {
        if(memoryOutputStream != null)
            return memoryOutputStream.toByteArray();
        else
            return null;
    }

    public File getFile()
    {
        return outputFile;
    }

    public void close()
        throws IOException
    {
        super.close();
        closed = true;
    }

    public void writeTo(OutputStream out)
        throws IOException
    {
        FileInputStream fis;
        Throwable throwable;
        if(!closed)
            throw new IOException("Stream not closed");
        if(isInMemory())
        {
            memoryOutputStream.writeTo(out);
            break MISSING_BLOCK_LABEL_131;
        }
        fis = new FileInputStream(outputFile);
        throwable = null;
        try
        {
            IOUtils.copy(fis, out);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(fis != null)
            if(throwable != null)
                try
                {
                    fis.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                fis.close();
        break MISSING_BLOCK_LABEL_131;
        Exception exception;
        exception;
        if(fis != null)
            if(throwable != null)
                try
                {
                    fis.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                fis.close();
        throw exception;
    }

    private ByteArrayOutputStream memoryOutputStream;
    private OutputStream currentOutputStream;
    private File outputFile;
    private final String prefix;
    private final String suffix;
    private final File directory;
    private boolean closed;
}

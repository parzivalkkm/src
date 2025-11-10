// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileDeferredOutputStream.java

package org.jf.dexlib2.writer.io;

import com.google.common.io.ByteStreams;
import java.io.*;

// Referenced classes of package org.jf.dexlib2.writer.io:
//            DeferredOutputStream, DeferredOutputStreamFactory

public class FileDeferredOutputStream extends DeferredOutputStream
{
    private static class NakedBufferedOutputStream extends BufferedOutputStream
    {

        public int getCount()
        {
            return count;
        }

        public void resetBuffer()
        {
            count = 0;
        }

        public byte[] getBuffer()
        {
            return buf;
        }

        public NakedBufferedOutputStream(OutputStream outputStream)
        {
            super(outputStream);
        }

        public NakedBufferedOutputStream(OutputStream outputStream, int i)
        {
            super(outputStream, i);
        }
    }


    public FileDeferredOutputStream(File backingFile)
        throws FileNotFoundException
    {
        this(backingFile, 4096);
    }

    public FileDeferredOutputStream(File backingFile, int bufferSize)
        throws FileNotFoundException
    {
        this.backingFile = backingFile;
        output = new NakedBufferedOutputStream(new FileOutputStream(backingFile), bufferSize);
    }

    public void writeTo(OutputStream dest)
        throws IOException
    {
        byte outBuf[] = output.getBuffer();
        int count = output.getCount();
        output.resetBuffer();
        output.close();
        if(count != writtenBytes)
        {
            java.io.InputStream fis = new FileInputStream(backingFile);
            ByteStreams.copy(fis, dest);
            backingFile.delete();
        }
        dest.write(outBuf, 0, count);
    }

    public void write(int i)
        throws IOException
    {
        output.write(i);
        writtenBytes++;
    }

    public void write(byte bytes[])
        throws IOException
    {
        output.write(bytes);
        writtenBytes += bytes.length;
    }

    public void write(byte bytes[], int off, int len)
        throws IOException
    {
        output.write(bytes, off, len);
        writtenBytes += len;
    }

    public void flush()
        throws IOException
    {
        output.flush();
    }

    public void close()
        throws IOException
    {
        output.close();
    }

    public static DeferredOutputStreamFactory getFactory(File containingDirectory)
    {
        return getFactory(containingDirectory, 4096);
    }

    public static DeferredOutputStreamFactory getFactory(final File containingDirectory, final int bufferSize)
    {
        return new DeferredOutputStreamFactory() {

            public DeferredOutputStream makeDeferredOutputStream()
                throws IOException
            {
                File tempFile = File.createTempFile("dexlibtmp", null, containingDirectory);
                return new FileDeferredOutputStream(tempFile, bufferSize);
            }

            final File val$containingDirectory;
            final int val$bufferSize;

            
            {
                containingDirectory = file;
                bufferSize = i;
                super();
            }
        }
;
    }

    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private final File backingFile;
    private final NakedBufferedOutputStream output;
    private int writtenBytes;
}

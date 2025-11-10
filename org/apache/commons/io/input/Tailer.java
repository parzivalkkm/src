// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tailer.java

package org.apache.commons.io.input;

import java.io.*;
import java.nio.charset.Charset;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

// Referenced classes of package org.apache.commons.io.input:
//            TailerListenerAdapter, TailerListener

public class Tailer
    implements Runnable
{

    public Tailer(File file, TailerListener listener)
    {
        this(file, listener, 1000L);
    }

    public Tailer(File file, TailerListener listener, long delayMillis)
    {
        this(file, listener, delayMillis, false);
    }

    public Tailer(File file, TailerListener listener, long delayMillis, boolean end)
    {
        this(file, listener, delayMillis, end, 8192);
    }

    public Tailer(File file, TailerListener listener, long delayMillis, boolean end, boolean reOpen)
    {
        this(file, listener, delayMillis, end, reOpen, 8192);
    }

    public Tailer(File file, TailerListener listener, long delayMillis, boolean end, int bufSize)
    {
        this(file, listener, delayMillis, end, false, bufSize);
    }

    public Tailer(File file, TailerListener listener, long delayMillis, boolean end, boolean reOpen, int bufSize)
    {
        this(file, DEFAULT_CHARSET, listener, delayMillis, end, reOpen, bufSize);
    }

    public Tailer(File file, Charset charset, TailerListener listener, long delayMillis, boolean end, boolean reOpen, 
            int bufSize)
    {
        run = true;
        this.file = file;
        this.delayMillis = delayMillis;
        this.end = end;
        inbuf = new byte[bufSize];
        this.listener = listener;
        listener.init(this);
        this.reOpen = reOpen;
        this.charset = charset;
    }

    public static Tailer create(File file, TailerListener listener, long delayMillis, boolean end, int bufSize)
    {
        return create(file, listener, delayMillis, end, false, bufSize);
    }

    public static Tailer create(File file, TailerListener listener, long delayMillis, boolean end, boolean reOpen, int bufSize)
    {
        return create(file, DEFAULT_CHARSET, listener, delayMillis, end, reOpen, bufSize);
    }

    public static Tailer create(File file, Charset charset, TailerListener listener, long delayMillis, boolean end, boolean reOpen, int bufSize)
    {
        Tailer tailer = new Tailer(file, charset, listener, delayMillis, end, reOpen, bufSize);
        Thread thread = new Thread(tailer);
        thread.setDaemon(true);
        thread.start();
        return tailer;
    }

    public static Tailer create(File file, TailerListener listener, long delayMillis, boolean end)
    {
        return create(file, listener, delayMillis, end, 8192);
    }

    public static Tailer create(File file, TailerListener listener, long delayMillis, boolean end, boolean reOpen)
    {
        return create(file, listener, delayMillis, end, reOpen, 8192);
    }

    public static Tailer create(File file, TailerListener listener, long delayMillis)
    {
        return create(file, listener, delayMillis, false);
    }

    public static Tailer create(File file, TailerListener listener)
    {
        return create(file, listener, 1000L, false);
    }

    public File getFile()
    {
        return file;
    }

    protected boolean getRun()
    {
        return run;
    }

    public long getDelay()
    {
        return delayMillis;
    }

    public void run()
    {
        RandomAccessFile reader = null;
        long last;
        long position;
        last = 0L;
        position = 0L;
        while(getRun() && reader == null) 
        {
            try
            {
                reader = new RandomAccessFile(file, "r");
            }
            catch(FileNotFoundException e)
            {
                listener.fileNotFound();
            }
            if(reader == null)
            {
                Thread.sleep(delayMillis);
            } else
            {
                position = end ? file.length() : 0L;
                last = file.lastModified();
                reader.seek(position);
            }
        }
_L4:
        boolean newer;
        long length;
        if(!getRun())
            break; /* Loop/switch isn't completed */
        newer = FileUtils.isFileNewer(file, last);
        length = file.length();
        if(length >= position) goto _L2; else goto _L1
_L1:
        listener.fileRotated();
        RandomAccessFile save;
        Throwable throwable;
        save = reader;
        throwable = null;
        try
        {
            reader = new RandomAccessFile(file, "r");
            try
            {
                readLines(save);
            }
            catch(IOException ioe)
            {
                listener.handle(ioe);
            }
            position = 0L;
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(save != null)
            if(throwable != null)
                try
                {
                    save.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                save.close();
        continue; /* Loop/switch isn't completed */
        Exception exception;
        exception;
        if(save != null)
            if(throwable != null)
                try
                {
                    save.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                save.close();
        throw exception;
        FileNotFoundException e;
        e;
        listener.fileNotFound();
        Thread.sleep(delayMillis);
        continue; /* Loop/switch isn't completed */
_L2:
        if(length > position)
        {
            position = readLines(reader);
            last = file.lastModified();
        } else
        if(newer)
        {
            position = 0L;
            reader.seek(position);
            position = readLines(reader);
            last = file.lastModified();
        }
        if(reOpen && reader != null)
            reader.close();
        Thread.sleep(delayMillis);
        if(getRun() && reOpen)
        {
            reader = new RandomAccessFile(file, "r");
            reader.seek(position);
        }
        if(true) goto _L4; else goto _L3
_L3:
        InterruptedException e;
        try
        {
            if(reader != null)
                reader.close();
        }
        // Misplaced declaration of an exception variable
        catch(InterruptedException e)
        {
            listener.handle(e);
        }
        stop();
        break MISSING_BLOCK_LABEL_559;
        e;
        Thread.currentThread().interrupt();
        listener.handle(e);
        try
        {
            if(reader != null)
                reader.close();
        }
        // Misplaced declaration of an exception variable
        catch(InterruptedException e)
        {
            listener.handle(e);
        }
        stop();
        break MISSING_BLOCK_LABEL_559;
        e;
        listener.handle(e);
        try
        {
            if(reader != null)
                reader.close();
        }
        // Misplaced declaration of an exception variable
        catch(InterruptedException e)
        {
            listener.handle(e);
        }
        stop();
        break MISSING_BLOCK_LABEL_559;
        Exception exception1;
        exception1;
        try
        {
            if(reader != null)
                reader.close();
        }
        catch(IOException e)
        {
            listener.handle(e);
        }
        stop();
        throw exception1;
    }

    public void stop()
    {
        run = false;
    }

    private long readLines(RandomAccessFile reader)
        throws IOException
    {
        ByteArrayOutputStream lineBuf;
        Throwable throwable;
        lineBuf = new ByteArrayOutputStream(64);
        throwable = null;
        long l;
        try
        {
            long pos = reader.getFilePointer();
            long rePos = pos;
            boolean seenCR = false;
            int num;
            while(getRun() && (num = reader.read(inbuf)) != -1) 
            {
                for(int i = 0; i < num; i++)
                {
                    byte ch = inbuf[i];
                    switch(ch)
                    {
                    case 10: // '\n'
                        seenCR = false;
                        listener.handle(new String(lineBuf.toByteArray(), charset));
                        lineBuf.reset();
                        rePos = pos + (long)i + 1L;
                        break;

                    case 13: // '\r'
                        if(seenCR)
                            lineBuf.write(13);
                        seenCR = true;
                        break;

                    default:
                        if(seenCR)
                        {
                            seenCR = false;
                            listener.handle(new String(lineBuf.toByteArray(), charset));
                            lineBuf.reset();
                            rePos = pos + (long)i + 1L;
                        }
                        lineBuf.write(ch);
                        break;
                    }
                }

                pos = reader.getFilePointer();
            }
            reader.seek(rePos);
            if(listener instanceof TailerListenerAdapter)
                ((TailerListenerAdapter)listener).endOfFileReached();
            l = rePos;
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(lineBuf != null)
            if(throwable != null)
                try
                {
                    lineBuf.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                lineBuf.close();
        return l;
        Exception exception;
        exception;
        if(lineBuf != null)
            if(throwable != null)
                try
                {
                    lineBuf.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                lineBuf.close();
        throw exception;
    }

    private static final int DEFAULT_DELAY_MILLIS = 1000;
    private static final String RAF_MODE = "r";
    private static final Charset DEFAULT_CHARSET = Charset.defaultCharset();
    private final byte inbuf[];
    private final File file;
    private final Charset charset;
    private final long delayMillis;
    private final boolean end;
    private final TailerListener listener;
    private final boolean reOpen;
    private volatile boolean run;

}

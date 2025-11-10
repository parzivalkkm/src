// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MagicNumberFileFilter.java

package org.apache.commons.io.filefilter;

import java.io.*;
import java.nio.charset.Charset;
import java.util.Arrays;

// Referenced classes of package org.apache.commons.io.filefilter:
//            AbstractFileFilter

public class MagicNumberFileFilter extends AbstractFileFilter
    implements Serializable
{

    public MagicNumberFileFilter(byte magicNumber[])
    {
        this(magicNumber, 0L);
    }

    public MagicNumberFileFilter(String magicNumber)
    {
        this(magicNumber, 0L);
    }

    public MagicNumberFileFilter(String magicNumber, long offset)
    {
        if(magicNumber == null)
            throw new IllegalArgumentException("The magic number cannot be null");
        if(magicNumber.isEmpty())
            throw new IllegalArgumentException("The magic number must contain at least one byte");
        if(offset < 0L)
        {
            throw new IllegalArgumentException("The offset cannot be negative");
        } else
        {
            magicNumbers = magicNumber.getBytes(Charset.defaultCharset());
            byteOffset = offset;
            return;
        }
    }

    public MagicNumberFileFilter(byte magicNumber[], long offset)
    {
        if(magicNumber == null)
            throw new IllegalArgumentException("The magic number cannot be null");
        if(magicNumber.length == 0)
            throw new IllegalArgumentException("The magic number must contain at least one byte");
        if(offset < 0L)
        {
            throw new IllegalArgumentException("The offset cannot be negative");
        } else
        {
            magicNumbers = new byte[magicNumber.length];
            System.arraycopy(magicNumber, 0, magicNumbers, 0, magicNumber.length);
            byteOffset = offset;
            return;
        }
    }

    public boolean accept(File file)
    {
        if(file == null || !file.isFile() || !file.canRead()) goto _L2; else goto _L1
_L1:
        RandomAccessFile randomAccessFile;
        Throwable throwable;
        randomAccessFile = new RandomAccessFile(file, "r");
        throwable = null;
        byte fileBytes[];
        boolean flag;
        fileBytes = new byte[magicNumbers.length];
        randomAccessFile.seek(byteOffset);
        int read = randomAccessFile.read(fileBytes);
        if(read == magicNumbers.length)
            break MISSING_BLOCK_LABEL_102;
        flag = false;
        if(randomAccessFile != null)
            if(throwable != null)
                try
                {
                    randomAccessFile.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                randomAccessFile.close();
        return flag;
        try
        {
            flag = Arrays.equals(magicNumbers, fileBytes);
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(randomAccessFile != null)
            if(throwable != null)
                try
                {
                    randomAccessFile.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                randomAccessFile.close();
        return flag;
        Exception exception;
        exception;
        if(randomAccessFile != null)
            if(throwable != null)
                try
                {
                    randomAccessFile.close();
                }
                catch(Throwable throwable4)
                {
                    throwable.addSuppressed(throwable4);
                }
            else
                randomAccessFile.close();
        throw exception;
        IOException ioexception;
        ioexception;
_L2:
        return false;
    }

    public String toString()
    {
        StringBuilder builder = new StringBuilder(super.toString());
        builder.append("(");
        builder.append(new String(magicNumbers, Charset.defaultCharset()));
        builder.append(",");
        builder.append(byteOffset);
        builder.append(")");
        return builder.toString();
    }

    private static final long serialVersionUID = 0xf8660f93da39d554L;
    private final byte magicNumbers[];
    private final long byteOffset;
}

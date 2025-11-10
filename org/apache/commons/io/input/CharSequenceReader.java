// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharSequenceReader.java

package org.apache.commons.io.input;

import java.io.Reader;
import java.io.Serializable;
import java.util.Objects;
import org.apache.commons.io.IOUtils;

public class CharSequenceReader extends Reader
    implements Serializable
{

    public CharSequenceReader(CharSequence charSequence)
    {
        this(charSequence, 0);
    }

    public CharSequenceReader(CharSequence charSequence, int start)
    {
        this(charSequence, start, 0x7fffffff);
    }

    public CharSequenceReader(CharSequence charSequence, int start, int end)
    {
        if(start < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("Start index is less than zero: ").append(start).toString());
        if(end < start)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("End index is less than start ").append(start).append(": ").append(end).toString());
        } else
        {
            this.charSequence = charSequence == null ? "" : charSequence;
            this.start = start;
            this.end = Integer.valueOf(end);
            idx = start;
            mark = start;
            return;
        }
    }

    private int start()
    {
        return Math.min(charSequence.length(), start);
    }

    private int end()
    {
        return Math.min(charSequence.length(), end != null ? end.intValue() : 0x7fffffff);
    }

    public void close()
    {
        idx = start;
        mark = start;
    }

    public void mark(int readAheadLimit)
    {
        mark = idx;
    }

    public boolean markSupported()
    {
        return true;
    }

    public int read()
    {
        if(idx >= end())
            return -1;
        else
            return charSequence.charAt(idx++);
    }

    public int read(char array[], int offset, int length)
    {
        if(idx >= end())
            return -1;
        Objects.requireNonNull(array, "array");
        if(length < 0 || offset < 0 || offset + length > array.length)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Array Size=").append(array.length).append(", offset=").append(offset).append(", length=").append(length).toString());
        int count;
        if(charSequence instanceof String)
        {
            count = Math.min(length, end() - idx);
            ((String)charSequence).getChars(idx, idx + count, array, offset);
            idx += count;
            return count;
        }
        if(charSequence instanceof StringBuilder)
        {
            count = Math.min(length, end() - idx);
            ((StringBuilder)charSequence).getChars(idx, idx + count, array, offset);
            idx += count;
            return count;
        }
        if(charSequence instanceof StringBuffer)
        {
            count = Math.min(length, end() - idx);
            ((StringBuffer)charSequence).getChars(idx, idx + count, array, offset);
            idx += count;
            return count;
        }
        count = 0;
        for(int i = 0; i < length; i++)
        {
            int c = read();
            if(c == -1)
                return count;
            array[offset + i] = (char)c;
            count++;
        }

        return count;
    }

    public void reset()
    {
        idx = mark;
    }

    public long skip(long n)
    {
        if(n < 0L)
            throw new IllegalArgumentException((new StringBuilder()).append("Number of characters to skip is less than zero: ").append(n).toString());
        if(idx >= end())
        {
            return -1L;
        } else
        {
            int dest = (int)Math.min(end(), (long)idx + n);
            int count = dest - idx;
            idx = dest;
            return (long)count;
        }
    }

    public String toString()
    {
        CharSequence subSequence = charSequence.subSequence(start(), end());
        return subSequence.toString();
    }

    private static final long serialVersionUID = 0x33aef9076e3a9d04L;
    private final CharSequence charSequence;
    private int idx;
    private int mark;
    private final int start;
    private final Integer end;
}

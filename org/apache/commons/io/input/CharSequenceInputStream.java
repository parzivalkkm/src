// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharSequenceInputStream.java

package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.*;
import java.util.Objects;
import org.apache.commons.io.IOUtils;

public class CharSequenceInputStream extends InputStream
{

    public CharSequenceInputStream(CharSequence cs, Charset charset, int bufferSize)
    {
        encoder = charset.newEncoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
        float maxBytesPerChar = encoder.maxBytesPerChar();
        if((float)bufferSize < maxBytesPerChar)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Buffer size ").append(bufferSize).append(" is less than maxBytesPerChar ").append(maxBytesPerChar).toString());
        } else
        {
            bbuf = ByteBuffer.allocate(bufferSize);
            bbuf.flip();
            cbuf = CharBuffer.wrap(cs);
            mark_cbuf = -1;
            mark_bbuf = -1;
            return;
        }
    }

    public CharSequenceInputStream(CharSequence cs, String charset, int bufferSize)
    {
        this(cs, Charset.forName(charset), bufferSize);
    }

    public CharSequenceInputStream(CharSequence cs, Charset charset)
    {
        this(cs, charset, 2048);
    }

    public CharSequenceInputStream(CharSequence cs, String charset)
    {
        this(cs, charset, 2048);
    }

    private void fillBuffer()
        throws CharacterCodingException
    {
        bbuf.compact();
        CoderResult result = encoder.encode(cbuf, bbuf, true);
        if(result.isError())
            result.throwException();
        bbuf.flip();
    }

    public int read(byte array[], int off, int len)
        throws IOException
    {
        Objects.requireNonNull(array, "array");
        if(len < 0 || off + len > array.length)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Array Size=").append(array.length).append(", offset=").append(off).append(", length=").append(len).toString());
        if(len == 0)
            return 0;
        if(!bbuf.hasRemaining() && !cbuf.hasRemaining())
            return -1;
        int bytesRead = 0;
label0:
        do
        {
            do
            {
                if(len <= 0)
                    break label0;
                if(!bbuf.hasRemaining())
                    break;
                int chunk = Math.min(bbuf.remaining(), len);
                bbuf.get(array, off, chunk);
                off += chunk;
                len -= chunk;
                bytesRead += chunk;
            } while(true);
            fillBuffer();
        } while(bbuf.hasRemaining() || cbuf.hasRemaining());
        return bytesRead != 0 || cbuf.hasRemaining() ? bytesRead : -1;
    }

    public int read()
        throws IOException
    {
        do
        {
            if(bbuf.hasRemaining())
                return bbuf.get() & 0xff;
            fillBuffer();
        } while(bbuf.hasRemaining() || cbuf.hasRemaining());
        return -1;
    }

    public int read(byte b[])
        throws IOException
    {
        return read(b, 0, b.length);
    }

    public long skip(long n)
        throws IOException
    {
        long skipped;
        for(skipped = 0L; n > 0L && available() > 0; skipped++)
        {
            read();
            n--;
        }

        return skipped;
    }

    public int available()
        throws IOException
    {
        return bbuf.remaining() + cbuf.remaining();
    }

    public void close()
        throws IOException
    {
    }

    public synchronized void mark(int readlimit)
    {
        mark_cbuf = cbuf.position();
        mark_bbuf = bbuf.position();
        cbuf.mark();
        bbuf.mark();
    }

    public synchronized void reset()
        throws IOException
    {
        if(mark_cbuf != -1)
        {
            if(cbuf.position() != 0)
            {
                encoder.reset();
                cbuf.rewind();
                bbuf.rewind();
                bbuf.limit(0);
                for(; cbuf.position() < mark_cbuf; fillBuffer())
                {
                    bbuf.rewind();
                    bbuf.limit(0);
                }

            }
            if(cbuf.position() != mark_cbuf)
                throw new IllegalStateException((new StringBuilder()).append("Unexpected CharBuffer postion: actual=").append(cbuf.position()).append(" expected=").append(mark_cbuf).toString());
            bbuf.position(mark_bbuf);
            mark_cbuf = -1;
            mark_bbuf = -1;
        }
    }

    public boolean markSupported()
    {
        return true;
    }

    private static final int BUFFER_SIZE = 2048;
    private static final int NO_MARK = -1;
    private final CharsetEncoder encoder;
    private final CharBuffer cbuf;
    private final ByteBuffer bbuf;
    private int mark_cbuf;
    private int mark_bbuf;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReaderInputStream.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import com.google.common.primitives.UnsignedBytes;
import java.io.*;
import java.nio.*;
import java.nio.charset.*;
import java.util.Arrays;

final class ReaderInputStream extends InputStream
{

    ReaderInputStream(Reader reader, Charset charset, int bufferSize)
    {
        this(reader, charset.newEncoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE), bufferSize);
    }

    ReaderInputStream(Reader reader, CharsetEncoder encoder, int bufferSize)
    {
        singleByte = new byte[1];
        this.reader = (Reader)Preconditions.checkNotNull(reader);
        this.encoder = (CharsetEncoder)Preconditions.checkNotNull(encoder);
        Preconditions.checkArgument(bufferSize > 0, "bufferSize must be positive: %s", bufferSize);
        encoder.reset();
        charBuffer = CharBuffer.allocate(bufferSize);
        charBuffer.flip();
        byteBuffer = ByteBuffer.allocate(bufferSize);
    }

    public void close()
        throws IOException
    {
        reader.close();
    }

    public int read()
        throws IOException
    {
        return read(singleByte) != 1 ? -1 : UnsignedBytes.toInt(singleByte[0]);
    }

    public int read(byte b[], int off, int len)
        throws IOException
    {
        Preconditions.checkPositionIndexes(off, off + len, b.length);
        if(len == 0)
            return 0;
        int totalBytesRead = 0;
        boolean doneEncoding = endOfInput;
label0:
        do
        {
            if(draining)
            {
                totalBytesRead += drain(b, off + totalBytesRead, len - totalBytesRead);
                if(totalBytesRead == len || doneFlushing)
                    return totalBytesRead <= 0 ? -1 : totalBytesRead;
                draining = false;
                byteBuffer.clear();
            }
            CoderResult result;
label1:
            do
                do
                {
                    if(doneFlushing)
                        result = CoderResult.UNDERFLOW;
                    else
                    if(doneEncoding)
                        result = encoder.flush(byteBuffer);
                    else
                        result = encoder.encode(charBuffer, byteBuffer, endOfInput);
                    if(result.isOverflow())
                    {
                        startDraining(true);
                        continue label0;
                    }
                    if(!result.isUnderflow())
                        continue label1;
                    if(doneEncoding)
                    {
                        doneFlushing = true;
                        startDraining(false);
                        continue label0;
                    }
                    if(endOfInput)
                        doneEncoding = true;
                    else
                        readMoreChars();
                } while(true);
            while(!result.isError());
            result.throwException();
            return 0;
        } while(true);
    }

    private static CharBuffer grow(CharBuffer buf)
    {
        char copy[] = Arrays.copyOf(buf.array(), buf.capacity() * 2);
        CharBuffer bigger = CharBuffer.wrap(copy);
        bigger.position(buf.position());
        bigger.limit(buf.limit());
        return bigger;
    }

    private void readMoreChars()
        throws IOException
    {
        if(availableCapacity(charBuffer) == 0)
            if(charBuffer.position() > 0)
                charBuffer.compact().flip();
            else
                charBuffer = grow(charBuffer);
        int limit = charBuffer.limit();
        int numChars = reader.read(charBuffer.array(), limit, availableCapacity(charBuffer));
        if(numChars == -1)
            endOfInput = true;
        else
            charBuffer.limit(limit + numChars);
    }

    private static int availableCapacity(Buffer buffer)
    {
        return buffer.capacity() - buffer.limit();
    }

    private void startDraining(boolean overflow)
    {
        byteBuffer.flip();
        if(overflow && byteBuffer.remaining() == 0)
            byteBuffer = ByteBuffer.allocate(byteBuffer.capacity() * 2);
        else
            draining = true;
    }

    private int drain(byte b[], int off, int len)
    {
        int remaining = Math.min(len, byteBuffer.remaining());
        byteBuffer.get(b, off, remaining);
        return remaining;
    }

    private final Reader reader;
    private final CharsetEncoder encoder;
    private final byte singleByte[];
    private CharBuffer charBuffer;
    private ByteBuffer byteBuffer;
    private boolean endOfInput;
    private boolean draining;
    private boolean doneFlushing;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NioByteString.java

package com.google.protobuf;

import java.io.*;
import java.nio.*;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;

// Referenced classes of package com.google.protobuf:
//            ByteString, RopeByteString, Internal, ByteBufferWriter, 
//            ByteOutput, Utf8, CodedInputStream

final class NioByteString extends ByteString.LeafByteString
{

    NioByteString(ByteBuffer buffer)
    {
        Internal.checkNotNull(buffer, "buffer");
        this.buffer = buffer.slice().order(ByteOrder.nativeOrder());
    }

    private Object writeReplace()
    {
        return ByteString.copyFrom(buffer.slice());
    }

    private void readObject(ObjectInputStream in)
        throws IOException
    {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    public byte byteAt(int index)
    {
        try
        {
            return buffer.get(index);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            throw e;
        }
        catch(IndexOutOfBoundsException e)
        {
            throw new ArrayIndexOutOfBoundsException(e.getMessage());
        }
    }

    public byte internalByteAt(int index)
    {
        return byteAt(index);
    }

    public int size()
    {
        return buffer.remaining();
    }

    public ByteString substring(int beginIndex, int endIndex)
    {
        try
        {
            ByteBuffer slice = slice(beginIndex, endIndex);
            return new NioByteString(slice);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            throw e;
        }
        catch(IndexOutOfBoundsException e)
        {
            throw new ArrayIndexOutOfBoundsException(e.getMessage());
        }
    }

    protected void copyToInternal(byte target[], int sourceOffset, int targetOffset, int numberToCopy)
    {
        ByteBuffer slice = buffer.slice();
        slice.position(sourceOffset);
        slice.get(target, targetOffset, numberToCopy);
    }

    public void copyTo(ByteBuffer target)
    {
        target.put(buffer.slice());
    }

    public void writeTo(OutputStream out)
        throws IOException
    {
        out.write(toByteArray());
    }

    boolean equalsRange(ByteString other, int offset, int length)
    {
        return substring(0, length).equals(other.substring(offset, offset + length));
    }

    void writeToInternal(OutputStream out, int sourceOffset, int numberToWrite)
        throws IOException
    {
        if(buffer.hasArray())
        {
            int bufferOffset = buffer.arrayOffset() + buffer.position() + sourceOffset;
            out.write(buffer.array(), bufferOffset, numberToWrite);
            return;
        } else
        {
            ByteBufferWriter.write(slice(sourceOffset, sourceOffset + numberToWrite), out);
            return;
        }
    }

    void writeTo(ByteOutput output)
        throws IOException
    {
        output.writeLazy(buffer.slice());
    }

    public ByteBuffer asReadOnlyByteBuffer()
    {
        return buffer.asReadOnlyBuffer();
    }

    public List asReadOnlyByteBufferList()
    {
        return Collections.singletonList(asReadOnlyByteBuffer());
    }

    protected String toStringInternal(Charset charset)
    {
        byte bytes[];
        int offset;
        int length;
        if(buffer.hasArray())
        {
            bytes = buffer.array();
            offset = buffer.arrayOffset() + buffer.position();
            length = buffer.remaining();
        } else
        {
            bytes = toByteArray();
            offset = 0;
            length = bytes.length;
        }
        return new String(bytes, offset, length, charset);
    }

    public boolean isValidUtf8()
    {
        return Utf8.isValidUtf8(buffer);
    }

    protected int partialIsValidUtf8(int state, int offset, int length)
    {
        return Utf8.partialIsValidUtf8(state, buffer, offset, offset + length);
    }

    public boolean equals(Object other)
    {
        if(other == this)
            return true;
        if(!(other instanceof ByteString))
            return false;
        ByteString otherString = (ByteString)other;
        if(size() != otherString.size())
            return false;
        if(size() == 0)
            return true;
        if(other instanceof NioByteString)
            return buffer.equals(((NioByteString)other).buffer);
        if(other instanceof RopeByteString)
            return other.equals(this);
        else
            return buffer.equals(otherString.asReadOnlyByteBuffer());
    }

    protected int partialHash(int h, int offset, int length)
    {
        for(int i = offset; i < offset + length; i++)
            h = h * 31 + buffer.get(i);

        return h;
    }

    public InputStream newInput()
    {
        return new InputStream() {

            public void mark(int readlimit)
            {
                buf.mark();
            }

            public boolean markSupported()
            {
                return true;
            }

            public void reset()
                throws IOException
            {
                try
                {
                    buf.reset();
                }
                catch(InvalidMarkException e)
                {
                    throw new IOException(e);
                }
            }

            public int available()
                throws IOException
            {
                return buf.remaining();
            }

            public int read()
                throws IOException
            {
                if(!buf.hasRemaining())
                    return -1;
                else
                    return buf.get() & 0xff;
            }

            public int read(byte bytes[], int off, int len)
                throws IOException
            {
                if(!buf.hasRemaining())
                {
                    return -1;
                } else
                {
                    len = Math.min(len, buf.remaining());
                    buf.get(bytes, off, len);
                    return len;
                }
            }

            private final ByteBuffer buf;
            final NioByteString this$0;

            
            {
                this.this$0 = NioByteString.this;
                super();
                buf = buffer.slice();
            }
        }
;
    }

    public CodedInputStream newCodedInput()
    {
        return CodedInputStream.newInstance(buffer, true);
    }

    private ByteBuffer slice(int beginIndex, int endIndex)
    {
        if(beginIndex < buffer.position() || endIndex > buffer.limit() || beginIndex > endIndex)
        {
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", new Object[] {
                Integer.valueOf(beginIndex), Integer.valueOf(endIndex)
            }));
        } else
        {
            ByteBuffer slice = buffer.slice();
            slice.position(beginIndex - buffer.position());
            slice.limit(endIndex - buffer.position());
            return slice;
        }
    }

    private final ByteBuffer buffer;

}

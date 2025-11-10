// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KryoObjectInput.java

package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.Kryo;
import java.io.IOException;
import java.io.ObjectInput;

// Referenced classes of package com.esotericsoftware.kryo.io:
//            KryoDataInput, Input

public class KryoObjectInput extends KryoDataInput
    implements ObjectInput
{

    public KryoObjectInput(Kryo kryo, Input input)
    {
        super(input);
        this.kryo = kryo;
    }

    public Object readObject()
        throws ClassNotFoundException, IOException
    {
        return kryo.readClassAndObject(input);
    }

    public int read()
        throws IOException
    {
        return input.read();
    }

    public int read(byte b[])
        throws IOException
    {
        return input.read(b);
    }

    public int read(byte b[], int off, int len)
        throws IOException
    {
        return input.read(b, off, len);
    }

    public long skip(long n)
        throws IOException
    {
        return input.skip(n);
    }

    public int available()
        throws IOException
    {
        return 0;
    }

    public void close()
        throws IOException
    {
        input.close();
    }

    private final Kryo kryo;
}

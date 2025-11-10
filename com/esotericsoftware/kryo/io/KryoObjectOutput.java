// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KryoObjectOutput.java

package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.Kryo;
import java.io.IOException;
import java.io.ObjectOutput;

// Referenced classes of package com.esotericsoftware.kryo.io:
//            KryoDataOutput, Output

public class KryoObjectOutput extends KryoDataOutput
    implements ObjectOutput
{

    public KryoObjectOutput(Kryo kryo, Output output)
    {
        super(output);
        this.kryo = kryo;
    }

    public void writeObject(Object object)
        throws IOException
    {
        kryo.writeClassAndObject(output, object);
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

    private final Kryo kryo;
}

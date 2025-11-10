// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteOutput.java

package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;

public abstract class ByteOutput
{

    public ByteOutput()
    {
    }

    public abstract void write(byte byte0)
        throws IOException;

    public abstract void write(byte abyte0[], int i, int j)
        throws IOException;

    public abstract void writeLazy(byte abyte0[], int i, int j)
        throws IOException;

    public abstract void write(ByteBuffer bytebuffer)
        throws IOException;

    public abstract void writeLazy(ByteBuffer bytebuffer)
        throws IOException;
}

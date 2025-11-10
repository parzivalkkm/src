// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteArrayDataOutput.java

package com.google.common.io;

import java.io.DataOutput;

public interface ByteArrayDataOutput
    extends DataOutput
{

    public abstract void write(int i);

    public abstract void write(byte abyte0[]);

    public abstract void write(byte abyte0[], int i, int j);

    public abstract void writeBoolean(boolean flag);

    public abstract void writeByte(int i);

    public abstract void writeShort(int i);

    public abstract void writeChar(int i);

    public abstract void writeInt(int i);

    public abstract void writeLong(long l);

    public abstract void writeFloat(float f);

    public abstract void writeDouble(double d);

    public abstract void writeChars(String s);

    public abstract void writeUTF(String s);

    /**
     * @deprecated Method writeBytes is deprecated
     */

    public abstract void writeBytes(String s);

    public abstract byte[] toByteArray();
}

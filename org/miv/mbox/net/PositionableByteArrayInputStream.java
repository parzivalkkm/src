// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PositionableByteArrayInputStream.java

package org.miv.mbox.net;

import java.io.ByteArrayInputStream;

public class PositionableByteArrayInputStream extends ByteArrayInputStream
{

    public PositionableByteArrayInputStream(byte buf[])
    {
        super(buf);
    }

    public PositionableByteArrayInputStream(byte buf[], int offset, int length)
    {
        super(buf, offset, length);
    }

    public int getPos()
    {
        return pos;
    }

    public void setPos(int pos, int count)
    {
        this.pos = pos;
        this.count = count;
    }

    public void changeBuffer(byte buf[])
    {
        this.buf = buf;
    }
}

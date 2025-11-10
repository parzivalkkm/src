// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DependenceTag.java

package soot.jimple.toolkits.pointer;

import soot.tagkit.Tag;

public class DependenceTag
    implements Tag
{

    public DependenceTag()
    {
        read = -1;
        write = -1;
        callsNative = false;
    }

    public boolean setCallsNative()
    {
        boolean ret = !callsNative;
        callsNative = true;
        return ret;
    }

    protected void setRead(short s)
    {
        read = s;
    }

    protected void setWrite(short s)
    {
        write = s;
    }

    public String getName()
    {
        return "DependenceTag";
    }

    public byte[] getValue()
    {
        byte ret[] = new byte[5];
        ret[0] = (byte)(read >> 8 & 0xff);
        ret[1] = (byte)(read & 0xff);
        ret[2] = (byte)(write >> 8 & 0xff);
        ret[3] = (byte)(write & 0xff);
        ret[4] = (byte)(callsNative ? 1 : 0);
        return ret;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder();
        if(callsNative)
            buf.append("SECallsNative\n");
        if(read >= 0)
            buf.append("SEReads : ").append(read).append('\n');
        if(write >= 0)
            buf.append("SEWrites: ").append(write).append('\n');
        return buf.toString();
    }

    public static final String NAME = "DependenceTag";
    protected short read;
    protected short write;
    protected boolean callsNative;
}

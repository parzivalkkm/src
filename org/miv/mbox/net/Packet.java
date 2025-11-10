// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Packet.java

package org.miv.mbox.net;

import java.io.Serializable;

public class Packet
    implements Serializable
{

    public Packet(String from, String to, Object data[])
    {
        this.from = from;
        this.to = to;
        this.data = data;
    }

    public String getFrom()
    {
        return from;
    }

    public String getTo()
    {
        return to;
    }

    public Object[] getMessage()
    {
        return data;
    }

    private static final long serialVersionUID = 0x39e1536a0c1574b0L;
    public String from;
    public String to;
    public Object data[];
}

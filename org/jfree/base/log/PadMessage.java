// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PadMessage.java

package org.jfree.base.log;

import java.util.Arrays;

public class PadMessage
{

    public PadMessage(Object message, int length)
    {
        text = message;
        this.length = length;
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append(text);
        if(b.length() < length)
        {
            char pad[] = new char[length - b.length()];
            Arrays.fill(pad, ' ');
            b.append(pad);
        }
        return b.toString();
    }

    private final Object text;
    private final int length;
}

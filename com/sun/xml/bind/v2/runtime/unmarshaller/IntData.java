// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntData.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.v2.runtime.output.Pcdata;
import com.sun.xml.bind.v2.runtime.output.UTF8XmlOutput;
import java.io.IOException;

public class IntData extends Pcdata
{

    public IntData()
    {
    }

    public void reset(int i)
    {
        data = i;
        if(i == 0x80000000)
            length = 11;
        else
            length = i >= 0 ? stringSizeOfInt(i) : stringSizeOfInt(-i) + 1;
    }

    private static int stringSizeOfInt(int x)
    {
        int i = 0;
        do
        {
            if(x <= sizeTable[i])
                return i + 1;
            i++;
        } while(true);
    }

    public String toString()
    {
        return String.valueOf(data);
    }

    public int length()
    {
        return length;
    }

    public char charAt(int index)
    {
        return toString().charAt(index);
    }

    public CharSequence subSequence(int start, int end)
    {
        return toString().substring(start, end);
    }

    public void writeTo(UTF8XmlOutput output)
        throws IOException
    {
        output.text(data);
    }

    private int data;
    private int length;
    private static final int sizeTable[] = {
        9, 99, 999, 9999, 0x1869f, 0xf423f, 0x98967f, 0x5f5e0ff, 0x3b9ac9ff, 0x7fffffff
    };

}

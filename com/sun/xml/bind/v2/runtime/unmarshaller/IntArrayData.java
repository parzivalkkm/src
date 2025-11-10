// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntArrayData.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.v2.runtime.output.Pcdata;
import com.sun.xml.bind.v2.runtime.output.UTF8XmlOutput;
import java.io.IOException;

public final class IntArrayData extends Pcdata
{

    public IntArrayData(int data[], int start, int len)
    {
        set(data, start, len);
    }

    public IntArrayData()
    {
    }

    public void set(int data[], int start, int len)
    {
        this.data = data;
        this.start = start;
        this.len = len;
        literal = null;
    }

    public int length()
    {
        return getLiteral().length();
    }

    public char charAt(int index)
    {
        return getLiteral().charAt(index);
    }

    public CharSequence subSequence(int start, int end)
    {
        return getLiteral().subSequence(start, end);
    }

    private StringBuilder getLiteral()
    {
        if(literal != null)
            return literal;
        literal = new StringBuilder();
        int p = start;
        for(int i = len; i > 0; i--)
        {
            if(literal.length() > 0)
                literal.append(' ');
            literal.append(data[p++]);
        }

        return literal;
    }

    public String toString()
    {
        return literal.toString();
    }

    public void writeTo(UTF8XmlOutput output)
        throws IOException
    {
        int p = start;
        for(int i = len; i > 0; i--)
        {
            if(i != len)
                output.write(32);
            output.text(data[p++]);
        }

    }

    private int data[];
    private int start;
    private int len;
    private StringBuilder literal;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;


public class X509NameTokenizer
{

    public X509NameTokenizer(String s)
    {
        this(s, ',');
    }

    public X509NameTokenizer(String s, char c)
    {
        buf = new StringBuffer();
        value = s;
        index = -1;
        seperator = c;
    }

    public boolean hasMoreTokens()
    {
        return index != value.length();
    }

    public String nextToken()
    {
        if(index == value.length())
            return null;
        int i = index + 1;
        boolean flag = false;
        boolean flag1 = false;
        buf.setLength(0);
        for(; i != value.length(); i++)
        {
            char c = value.charAt(i);
            if(c == '"')
            {
                if(!flag1)
                    flag = !flag;
                else
                    buf.append(c);
                flag1 = false;
                continue;
            }
            if(flag1 || flag)
            {
                buf.append(c);
                flag1 = false;
                continue;
            }
            if(c == '\\')
            {
                flag1 = true;
                continue;
            }
            if(c == seperator)
                break;
            buf.append(c);
        }

        index = i;
        return buf.toString().trim();
    }

    private String value;
    private int index;
    private char seperator;
    private StringBuffer buf;
}

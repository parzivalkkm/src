// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;


public class OIDTokenizer
{

    public OIDTokenizer(String s)
    {
        oid = s;
        index = 0;
    }

    public boolean hasMoreTokens()
    {
        return index != -1;
    }

    public String nextToken()
    {
        if(index == -1)
            return null;
        int i = oid.indexOf('.', index);
        if(i == -1)
        {
            String s = oid.substring(index);
            index = -1;
            return s;
        } else
        {
            String s1 = oid.substring(index, i);
            index = i + 1;
            return s1;
        }
    }

    private String oid;
    private int index;
}

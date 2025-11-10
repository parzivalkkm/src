// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.ls;


public class LSException extends RuntimeException
{

    public LSException(short word0, String s)
    {
        super(s);
        code = word0;
    }

    public short code;
    public static final short PARSE_ERR = 81;
    public static final short SERIALIZE_ERR = 82;
}

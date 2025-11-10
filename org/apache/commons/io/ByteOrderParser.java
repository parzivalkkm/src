// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteOrderParser.java

package org.apache.commons.io;

import java.nio.ByteOrder;

public final class ByteOrderParser
{

    private ByteOrderParser()
    {
    }

    public static ByteOrder parseByteOrder(String value)
    {
        if(ByteOrder.BIG_ENDIAN.toString().equals(value))
            return ByteOrder.BIG_ENDIAN;
        if(ByteOrder.LITTLE_ENDIAN.toString().equals(value))
            return ByteOrder.LITTLE_ENDIAN;
        else
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported byte order setting: ").append(value).append(", expeced one of ").append(ByteOrder.LITTLE_ENDIAN).append(", ").append(ByteOrder.BIG_ENDIAN).toString());
    }
}

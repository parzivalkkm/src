// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParseRequest.java

package com.google.common.primitives;


final class ParseRequest
{

    private ParseRequest(String rawValue, int radix)
    {
        this.rawValue = rawValue;
        this.radix = radix;
    }

    static ParseRequest fromString(String stringValue)
    {
        if(stringValue.length() == 0)
            throw new NumberFormatException("empty string");
        char firstChar = stringValue.charAt(0);
        String rawValue;
        int radix;
        if(stringValue.startsWith("0x") || stringValue.startsWith("0X"))
        {
            rawValue = stringValue.substring(2);
            radix = 16;
        } else
        if(firstChar == '#')
        {
            rawValue = stringValue.substring(1);
            radix = 16;
        } else
        if(firstChar == '0' && stringValue.length() > 1)
        {
            rawValue = stringValue.substring(1);
            radix = 8;
        } else
        {
            rawValue = stringValue;
            radix = 10;
        }
        return new ParseRequest(rawValue, radix);
    }

    final String rawValue;
    final int radix;
}

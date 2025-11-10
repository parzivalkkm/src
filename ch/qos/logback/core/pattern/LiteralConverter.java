// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LiteralConverter.java

package ch.qos.logback.core.pattern;


// Referenced classes of package ch.qos.logback.core.pattern:
//            Converter

public final class LiteralConverter extends Converter
{

    public LiteralConverter(String literal)
    {
        this.literal = literal;
    }

    public String convert(Object o)
    {
        return literal;
    }

    String literal;
}

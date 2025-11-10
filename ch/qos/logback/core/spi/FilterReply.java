// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilterReply.java

package ch.qos.logback.core.spi;


public final class FilterReply extends Enum
{

    public static FilterReply[] values()
    {
        return (FilterReply[])$VALUES.clone();
    }

    public static FilterReply valueOf(String name)
    {
        return (FilterReply)Enum.valueOf(ch/qos/logback/core/spi/FilterReply, name);
    }

    private FilterReply(String s, int i)
    {
        super(s, i);
    }

    private static FilterReply[] $values()
    {
        return (new FilterReply[] {
            DENY, NEUTRAL, ACCEPT
        });
    }

    public static final FilterReply DENY = new FilterReply("DENY", 0);
    public static final FilterReply NEUTRAL = new FilterReply("NEUTRAL", 1);
    public static final FilterReply ACCEPT = new FilterReply("ACCEPT", 2);
    private static final FilterReply $VALUES[] = $values();

}

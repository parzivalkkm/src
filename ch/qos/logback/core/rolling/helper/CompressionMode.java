// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompressionMode.java

package ch.qos.logback.core.rolling.helper;


public final class CompressionMode extends Enum
{

    public static CompressionMode[] values()
    {
        return (CompressionMode[])$VALUES.clone();
    }

    public static CompressionMode valueOf(String name)
    {
        return (CompressionMode)Enum.valueOf(ch/qos/logback/core/rolling/helper/CompressionMode, name);
    }

    private CompressionMode(String s, int i)
    {
        super(s, i);
    }

    private static CompressionMode[] $values()
    {
        return (new CompressionMode[] {
            NONE, GZ, ZIP
        });
    }

    public static final CompressionMode NONE = new CompressionMode("NONE", 0);
    public static final CompressionMode GZ = new CompressionMode("GZ", 1);
    public static final CompressionMode ZIP = new CompressionMode("ZIP", 2);
    private static final CompressionMode $VALUES[] = $values();

}

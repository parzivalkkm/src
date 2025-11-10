// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Format.java

package org.jf.dexlib2;


public final class Format extends Enum
{

    public static Format[] values()
    {
        return (Format[])$VALUES.clone();
    }

    public static Format valueOf(String name)
    {
        return (Format)Enum.valueOf(org/jf/dexlib2/Format, name);
    }

    private Format(String s, int i, int size)
    {
        this(s, i, size, false);
    }

    private Format(String s, int i, int size, boolean isPayloadFormat)
    {
        super(s, i);
        this.size = size;
        this.isPayloadFormat = isPayloadFormat;
    }

    public static final Format Format10t;
    public static final Format Format10x;
    public static final Format Format11n;
    public static final Format Format11x;
    public static final Format Format12x;
    public static final Format Format20bc;
    public static final Format Format20t;
    public static final Format Format21c;
    public static final Format Format21ih;
    public static final Format Format21lh;
    public static final Format Format21s;
    public static final Format Format21t;
    public static final Format Format22b;
    public static final Format Format22c;
    public static final Format Format22cs;
    public static final Format Format22s;
    public static final Format Format22t;
    public static final Format Format22x;
    public static final Format Format23x;
    public static final Format Format30t;
    public static final Format Format31c;
    public static final Format Format31i;
    public static final Format Format31t;
    public static final Format Format32x;
    public static final Format Format35c;
    public static final Format Format35mi;
    public static final Format Format35ms;
    public static final Format Format3rc;
    public static final Format Format3rmi;
    public static final Format Format3rms;
    public static final Format Format45cc;
    public static final Format Format4rcc;
    public static final Format Format51l;
    public static final Format ArrayPayload;
    public static final Format PackedSwitchPayload;
    public static final Format SparseSwitchPayload;
    public static final Format UnresolvedOdexInstruction;
    public final int size;
    public final boolean isPayloadFormat;
    private static final Format $VALUES[];

    static 
    {
        Format10t = new Format("Format10t", 0, 2);
        Format10x = new Format("Format10x", 1, 2);
        Format11n = new Format("Format11n", 2, 2);
        Format11x = new Format("Format11x", 3, 2);
        Format12x = new Format("Format12x", 4, 2);
        Format20bc = new Format("Format20bc", 5, 4);
        Format20t = new Format("Format20t", 6, 4);
        Format21c = new Format("Format21c", 7, 4);
        Format21ih = new Format("Format21ih", 8, 4);
        Format21lh = new Format("Format21lh", 9, 4);
        Format21s = new Format("Format21s", 10, 4);
        Format21t = new Format("Format21t", 11, 4);
        Format22b = new Format("Format22b", 12, 4);
        Format22c = new Format("Format22c", 13, 4);
        Format22cs = new Format("Format22cs", 14, 4);
        Format22s = new Format("Format22s", 15, 4);
        Format22t = new Format("Format22t", 16, 4);
        Format22x = new Format("Format22x", 17, 4);
        Format23x = new Format("Format23x", 18, 4);
        Format30t = new Format("Format30t", 19, 6);
        Format31c = new Format("Format31c", 20, 6);
        Format31i = new Format("Format31i", 21, 6);
        Format31t = new Format("Format31t", 22, 6);
        Format32x = new Format("Format32x", 23, 6);
        Format35c = new Format("Format35c", 24, 6);
        Format35mi = new Format("Format35mi", 25, 6);
        Format35ms = new Format("Format35ms", 26, 6);
        Format3rc = new Format("Format3rc", 27, 6);
        Format3rmi = new Format("Format3rmi", 28, 6);
        Format3rms = new Format("Format3rms", 29, 6);
        Format45cc = new Format("Format45cc", 30, 8);
        Format4rcc = new Format("Format4rcc", 31, 8);
        Format51l = new Format("Format51l", 32, 10);
        ArrayPayload = new Format("ArrayPayload", 33, -1, true);
        PackedSwitchPayload = new Format("PackedSwitchPayload", 34, -1, true);
        SparseSwitchPayload = new Format("SparseSwitchPayload", 35, -1, true);
        UnresolvedOdexInstruction = new Format("UnresolvedOdexInstruction", 36, -1);
        $VALUES = (new Format[] {
            Format10t, Format10x, Format11n, Format11x, Format12x, Format20bc, Format20t, Format21c, Format21ih, Format21lh, 
            Format21s, Format21t, Format22b, Format22c, Format22cs, Format22s, Format22t, Format22x, Format23x, Format30t, 
            Format31c, Format31i, Format31t, Format32x, Format35c, Format35mi, Format35ms, Format3rc, Format3rmi, Format3rms, 
            Format45cc, Format4rcc, Format51l, ArrayPayload, PackedSwitchPayload, SparseSwitchPayload, UnresolvedOdexInstruction
        });
    }
}

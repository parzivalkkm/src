// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuiltInRestrictedAlphabets.java

package com.sun.xml.fastinfoset.alphabet;

import com.sun.xml.fastinfoset.EncodingConstants;
import org.jvnet.fastinfoset.RestrictedAlphabet;

public final class BuiltInRestrictedAlphabets
{

    public BuiltInRestrictedAlphabets()
    {
    }

    public static final char table[][];

    static 
    {
        table = new char[2][];
        table[0] = "0123456789-+.E ".toCharArray();
        table[1] = "0123456789-:TZ ".toCharArray();
    }
}

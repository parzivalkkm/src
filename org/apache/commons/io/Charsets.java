// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Charsets.java

package org.apache.commons.io;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Charsets
{

    public Charsets()
    {
    }

    public static SortedMap requiredCharsets()
    {
        TreeMap m = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        m.put(StandardCharsets.ISO_8859_1.name(), StandardCharsets.ISO_8859_1);
        m.put(StandardCharsets.US_ASCII.name(), StandardCharsets.US_ASCII);
        m.put(StandardCharsets.UTF_16.name(), StandardCharsets.UTF_16);
        m.put(StandardCharsets.UTF_16BE.name(), StandardCharsets.UTF_16BE);
        m.put(StandardCharsets.UTF_16LE.name(), StandardCharsets.UTF_16LE);
        m.put(StandardCharsets.UTF_8.name(), StandardCharsets.UTF_8);
        return Collections.unmodifiableSortedMap(m);
    }

    public static Charset toCharset(Charset charset)
    {
        return charset != null ? charset : Charset.defaultCharset();
    }

    public static Charset toCharset(String charsetName)
    {
        return charsetName != null ? Charset.forName(charsetName) : Charset.defaultCharset();
    }

    /**
     * @deprecated Field ISO_8859_1 is deprecated
     */
    public static final Charset ISO_8859_1;
    /**
     * @deprecated Field US_ASCII is deprecated
     */
    public static final Charset US_ASCII;
    /**
     * @deprecated Field UTF_16 is deprecated
     */
    public static final Charset UTF_16;
    /**
     * @deprecated Field UTF_16BE is deprecated
     */
    public static final Charset UTF_16BE;
    /**
     * @deprecated Field UTF_16LE is deprecated
     */
    public static final Charset UTF_16LE;
    /**
     * @deprecated Field UTF_8 is deprecated
     */
    public static final Charset UTF_8;

    static 
    {
        ISO_8859_1 = StandardCharsets.ISO_8859_1;
        US_ASCII = StandardCharsets.US_ASCII;
        UTF_16 = StandardCharsets.UTF_16;
        UTF_16BE = StandardCharsets.UTF_16BE;
        UTF_16LE = StandardCharsets.UTF_16LE;
        UTF_8 = StandardCharsets.UTF_8;
    }
}

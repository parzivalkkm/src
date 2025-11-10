// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfiniteCircularInputStream.java

package org.apache.commons.io.input;

import java.io.InputStream;

public class InfiniteCircularInputStream extends InputStream
{

    public InfiniteCircularInputStream(byte repeatedContent[])
    {
        position = -1;
        this.repeatedContent = repeatedContent;
    }

    public int read()
    {
        position = (position + 1) % repeatedContent.length;
        return repeatedContent[position] & 0xff;
    }

    private final byte repeatedContent[];
    private int position;
}

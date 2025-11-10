// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReaderException.java

package org.yaml.snakeyaml.reader;

import org.yaml.snakeyaml.error.YAMLException;

public class ReaderException extends YAMLException
{

    public ReaderException(String name, int position, int codePoint, String message)
    {
        super(message);
        this.name = name;
        this.codePoint = codePoint;
        this.position = position;
    }

    public String getName()
    {
        return name;
    }

    public int getCodePoint()
    {
        return codePoint;
    }

    public int getPosition()
    {
        return position;
    }

    public String toString()
    {
        String s = new String(Character.toChars(codePoint));
        return (new StringBuilder()).append("unacceptable code point '").append(s).append("' (0x").append(Integer.toHexString(codePoint).toUpperCase()).append(") ").append(getMessage()).append("\nin \"").append(name).append("\", position ").append(position).toString();
    }

    private static final long serialVersionUID = 0x78e2e9569edcc7fbL;
    private final String name;
    private final int codePoint;
    private final int position;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleKey.java

package org.yaml.snakeyaml.scanner;

import org.yaml.snakeyaml.error.Mark;

final class SimpleKey
{

    public SimpleKey(int tokenNumber, boolean required, int index, int line, int column, Mark mark)
    {
        this.tokenNumber = tokenNumber;
        this.required = required;
        this.index = index;
        this.line = line;
        this.column = column;
        this.mark = mark;
    }

    public int getTokenNumber()
    {
        return tokenNumber;
    }

    public int getColumn()
    {
        return column;
    }

    public Mark getMark()
    {
        return mark;
    }

    public int getIndex()
    {
        return index;
    }

    public int getLine()
    {
        return line;
    }

    public boolean isRequired()
    {
        return required;
    }

    public String toString()
    {
        return (new StringBuilder()).append("SimpleKey - tokenNumber=").append(tokenNumber).append(" required=").append(required).append(" index=").append(index).append(" line=").append(line).append(" column=").append(column).toString();
    }

    private final int tokenNumber;
    private final boolean required;
    private final int index;
    private final int line;
    private final int column;
    private final Mark mark;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextFormatParseLocation.java

package com.google.protobuf;

import java.util.Arrays;

public final class TextFormatParseLocation
{

    static TextFormatParseLocation create(int line, int column)
    {
        if(line == -1 && column == -1)
            return EMPTY;
        if(line < 0 || column < 0)
            throw new IllegalArgumentException(String.format("line and column values must be >= 0: line %d, column: %d", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column)
            }));
        else
            return new TextFormatParseLocation(line, column);
    }

    private TextFormatParseLocation(int line, int column)
    {
        this.line = line;
        this.column = column;
    }

    public int getLine()
    {
        return line;
    }

    public int getColumn()
    {
        return column;
    }

    public String toString()
    {
        return String.format("ParseLocation{line=%d, column=%d}", new Object[] {
            Integer.valueOf(line), Integer.valueOf(column)
        });
    }

    public boolean equals(Object o)
    {
        if(o == this)
            return true;
        if(!(o instanceof TextFormatParseLocation))
        {
            return false;
        } else
        {
            TextFormatParseLocation that = (TextFormatParseLocation)o;
            return line == that.getLine() && column == that.getColumn();
        }
    }

    public int hashCode()
    {
        int values[] = {
            line, column
        };
        return Arrays.hashCode(values);
    }

    public static final TextFormatParseLocation EMPTY = new TextFormatParseLocation(-1, -1);
    private final int line;
    private final int column;

}

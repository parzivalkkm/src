// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Mark.java

package org.yaml.snakeyaml.error;

import java.io.Serializable;
import org.yaml.snakeyaml.scanner.Constant;

public final class Mark
    implements Serializable
{

    private static int[] toCodePoints(char str[])
    {
        int codePoints[] = new int[Character.codePointCount(str, 0, str.length)];
        int i = 0;
        for(int c = 0; i < str.length; c++)
        {
            int cp = Character.codePointAt(str, i);
            codePoints[c] = cp;
            i += Character.charCount(cp);
        }

        return codePoints;
    }

    public Mark(String name, int index, int line, int column, char str[], int pointer)
    {
        this(name, index, line, column, toCodePoints(str), pointer);
    }

    public Mark(String name, int index, int line, int column, int buffer[], int pointer)
    {
        this.name = name;
        this.index = index;
        this.line = line;
        this.column = column;
        this.buffer = buffer;
        this.pointer = pointer;
    }

    private boolean isLineBreak(int c)
    {
        return Constant.NULL_OR_LINEBR.has(c);
    }

    public String get_snippet(int indent, int max_length)
    {
        float half = (float)max_length / 2.0F - 1.0F;
        int start = pointer;
        String head = "";
        do
        {
            if(start <= 0 || isLineBreak(buffer[start - 1]))
                break;
            start--;
            if((float)(pointer - start) <= half)
                continue;
            head = " ... ";
            start += 5;
            break;
        } while(true);
        String tail = "";
        int end = pointer;
        do
        {
            if(end >= buffer.length || isLineBreak(buffer[end]))
                break;
            if((float)(++end - pointer) <= half)
                continue;
            tail = " ... ";
            end -= 5;
            break;
        } while(true);
        StringBuilder result = new StringBuilder();
        for(int i = 0; i < indent; i++)
            result.append(" ");

        result.append(head);
        for(int i = start; i < end; i++)
            result.appendCodePoint(buffer[i]);

        result.append(tail);
        result.append("\n");
        for(int i = 0; i < ((indent + pointer) - start) + head.length(); i++)
            result.append(" ");

        result.append("^");
        return result.toString();
    }

    public String get_snippet()
    {
        return get_snippet(4, 75);
    }

    public String toString()
    {
        String snippet = get_snippet();
        String builder = (new StringBuilder()).append(" in ").append(name).append(", line ").append(line + 1).append(", column ").append(column + 1).append(":\n").append(snippet).toString();
        return builder;
    }

    public String getName()
    {
        return name;
    }

    public int getLine()
    {
        return line;
    }

    public int getColumn()
    {
        return column;
    }

    public int getIndex()
    {
        return index;
    }

    public int[] getBuffer()
    {
        return buffer;
    }

    public int getPointer()
    {
        return pointer;
    }

    private final String name;
    private final int index;
    private final int line;
    private final int column;
    private final int buffer[];
    private final int pointer;
}

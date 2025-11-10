// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Position.java

package polyglot.util;

import java.io.Serializable;

public class Position
    implements Serializable
{

    public static Position compilerGenerated(int depth)
    {
        Position p = new Position();
        StackTraceElement stack[] = (new Exception()).getStackTrace();
        if(depth < stack.length)
            return new Position(stack[depth].getFileName() + " (compiler generated)", stack[depth].getLineNumber());
        else
            return COMPILER_GENERATED;
    }

    public static Position compilerGenerated()
    {
        return compilerGenerated(2);
    }

    protected Position()
    {
    }

    public Position(String file)
    {
        this(file, -1, -1);
    }

    public Position(String file, int line)
    {
        this(file, line, -1);
    }

    public Position(String file, int line, int column)
    {
        this(file, line, column, -2, -2);
    }

    public Position(String file, int line, int column, int endLine, int endColumn)
    {
        this.file = file;
        this.line = line;
        this.column = column;
        this.endLine = endLine;
        this.endColumn = endColumn;
    }

    public Position(Position start, Position end)
    {
        this(start.file(), start.line, start.column, end.endLine, end.endColumn);
    }

    public int line()
    {
        return line;
    }

    public int column()
    {
        return column;
    }

    public int endLine()
    {
        if(endLine == -1 || line != -1 && endLine < line)
            return line;
        else
            return endLine;
    }

    public int endColumn()
    {
        if(endColumn == -1 || column != -1 && endLine() == line() && endColumn < column)
            return column;
        else
            return endColumn;
    }

    public String file()
    {
        return file;
    }

    public String nameAndLineString()
    {
        String s = file;
        if(line != -1)
        {
            s = s + ":" + line;
            if(endLine != line && endLine != -1 && endLine != -2)
                s = s + "-" + endLine;
        }
        return s;
    }

    public String toString()
    {
        String s = file;
        if(line != -1)
        {
            s = s + ":" + line;
            if(column != -1)
            {
                s = s + "," + column;
                if(line == endLine && endColumn != -1 && endColumn != -2)
                    s = s + "-" + endColumn;
                if(line != endLine && endColumn != -1 && endColumn != -2)
                    s = s + "-" + endLine + ":" + endColumn;
            }
        }
        return s;
    }

    static final long serialVersionUID = 0xc052c65980aa65ebL;
    private String file;
    private int line;
    private int column;
    private int endLine;
    private int endColumn;
    public static final int UNKNOWN = -1;
    public static final int END_UNUSED = -2;
    public static final Position COMPILER_GENERATED = new Position("Compiler Generated");

}

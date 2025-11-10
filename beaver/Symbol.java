// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Symbol.java

package beaver;


public class Symbol
    implements Cloneable
{

    public static int makePosition(int line, int column)
    {
        return line << 12 | column;
    }

    public static int getLine(int position)
    {
        return position >>> 12;
    }

    public static int getColumn(int position)
    {
        return position & 0xfff;
    }

    public Symbol(short id)
    {
        this.id = id;
        value = null;
    }

    public Symbol(short id, Object value)
    {
        this.id = id;
        this.value = value;
    }

    public Symbol(short id, int start, int end)
    {
        this.id = id;
        value = null;
        this.start = start;
        this.end = end;
    }

    public Symbol(short id, int left, int right, Object value)
    {
        this.id = id;
        this.value = value;
        start = left;
        end = right;
    }

    public Symbol(short id, int start_line, int start_column, int length)
    {
        this.id = id;
        value = null;
        start = makePosition(start_line, start_column);
        end = makePosition(start_line, (start_column + length) - 1);
    }

    public Symbol(short id, int start_line, int start_column, int length, Object value)
    {
        this.id = id;
        this.value = value;
        start = makePosition(start_line, start_column);
        end = makePosition(start_line, (start_column + length) - 1);
    }

    public Symbol(Object value)
    {
        this.value = value;
    }

    protected Symbol()
    {
        value = this;
    }

    public short getId()
    {
        return id;
    }

    public int getStart()
    {
        return start;
    }

    public int getEnd()
    {
        return end;
    }

    public Symbol clone()
        throws CloneNotSupportedException
    {
        Symbol copy = (Symbol)super.clone();
        copy.value = copy;
        return copy;
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private static final int COLUMN_FIELD_BITS = 12;
    private static final int COLUMN_FIELD_MASK = 4095;
    public Object value;
    protected short id;
    protected int start;
    protected int end;
}

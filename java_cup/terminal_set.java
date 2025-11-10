// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   terminal_set.java

package java_cup;

import java.util.BitSet;

// Referenced classes of package java_cup:
//            terminal, internal_error

public class terminal_set
{

    public terminal_set()
    {
        _elements = new BitSet(terminal.number());
    }

    public terminal_set(terminal_set other)
        throws internal_error
    {
        not_null(other);
        _elements = (BitSet)other._elements.clone();
    }

    protected void not_null(Object obj)
        throws internal_error
    {
        if(obj == null)
            throw new internal_error("Null object used in set operation");
        else
            return;
    }

    public boolean empty()
    {
        return equals(EMPTY);
    }

    public boolean contains(terminal sym)
        throws internal_error
    {
        not_null(sym);
        return _elements.get(sym.index());
    }

    public boolean contains(int indx)
    {
        return _elements.get(indx);
    }

    public boolean is_subset_of(terminal_set other)
        throws internal_error
    {
        not_null(other);
        BitSet copy_other = (BitSet)other._elements.clone();
        copy_other.or(_elements);
        return copy_other.equals(other._elements);
    }

    public boolean is_superset_of(terminal_set other)
        throws internal_error
    {
        not_null(other);
        return other.is_subset_of(this);
    }

    public boolean add(terminal sym)
        throws internal_error
    {
        not_null(sym);
        boolean result = _elements.get(sym.index());
        if(!result)
            _elements.set(sym.index());
        return result;
    }

    public void remove(terminal sym)
        throws internal_error
    {
        not_null(sym);
        _elements.clear(sym.index());
    }

    public boolean add(terminal_set other)
        throws internal_error
    {
        not_null(other);
        BitSet copy = (BitSet)_elements.clone();
        _elements.or(other._elements);
        return !_elements.equals(copy);
    }

    public boolean intersects(terminal_set other)
        throws internal_error
    {
        not_null(other);
        return _elements.intersects(other._elements);
    }

    public boolean equals(terminal_set other)
    {
        if(other == null)
            return false;
        else
            return _elements.equals(other._elements);
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof terminal_set))
            return false;
        else
            return equals((terminal_set)other);
    }

    public String toString()
    {
        String result = "{";
        boolean comma_flag = false;
        for(int t = 0; t < terminal.number(); t++)
            if(_elements.get(t))
            {
                if(comma_flag)
                    result = (new StringBuilder(String.valueOf(result))).append(", ").toString();
                else
                    comma_flag = true;
                result = (new StringBuilder(String.valueOf(result))).append(terminal.find(t).name()).toString();
            }

        result = (new StringBuilder(String.valueOf(result))).append("}").toString();
        return result;
    }

    public static final terminal_set EMPTY = new terminal_set();
    protected BitSet _elements;

}

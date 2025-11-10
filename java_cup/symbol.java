// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   symbol.java

package java_cup;


public abstract class symbol
{

    public symbol(String nm, String tp)
    {
        _use_count = 0;
        if(nm == null)
            nm = "";
        if(tp == null)
            tp = "Object";
        _name = nm;
        _stack_type = tp;
    }

    public symbol(String nm)
    {
        this(nm, null);
    }

    public String name()
    {
        return _name;
    }

    public String stack_type()
    {
        return _stack_type;
    }

    public int use_count()
    {
        return _use_count;
    }

    public void note_use()
    {
        _use_count++;
    }

    public int index()
    {
        return _index;
    }

    public abstract boolean is_non_term();

    public String toString()
    {
        return name();
    }

    protected String _name;
    protected String _stack_type;
    protected int _use_count;
    protected int _index;
}

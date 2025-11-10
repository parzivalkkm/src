// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   terminal.java

package java_cup;

import java.util.Enumeration;
import java.util.Hashtable;

// Referenced classes of package java_cup:
//            symbol, internal_error

public class terminal extends symbol
{

    public terminal(String nm, String tp, int precedence_side, int precedence_num)
    {
        super(nm, tp);
        Object conflict = _all.put(nm, this);
        if(conflict != null)
            (new internal_error((new StringBuilder("Duplicate terminal (")).append(nm).append(") created").toString())).crash();
        _index = next_index++;
        _precedence_num = precedence_num;
        _precedence_side = precedence_side;
        _all_by_index.put(new Integer(_index), this);
    }

    public terminal(String nm, String tp)
    {
        this(nm, tp, -1, -1);
    }

    public terminal(String nm)
    {
        this(nm, null);
    }

    public static void clear()
    {
        _all.clear();
        _all_by_index.clear();
        next_index = 0;
        EOF = new terminal("EOF");
        error = new terminal("error");
    }

    public static Enumeration all()
    {
        return _all.elements();
    }

    public static terminal find(String with_name)
    {
        if(with_name == null)
            return null;
        else
            return (terminal)_all.get(with_name);
    }

    public static terminal find(int indx)
    {
        Integer the_indx = new Integer(indx);
        return (terminal)_all_by_index.get(the_indx);
    }

    public static int number()
    {
        return _all.size();
    }

    public boolean is_non_term()
    {
        return false;
    }

    public String toString()
    {
        return (new StringBuilder(String.valueOf(super.toString()))).append("[").append(index()).append("]").toString();
    }

    public int precedence_num()
    {
        return _precedence_num;
    }

    public int precedence_side()
    {
        return _precedence_side;
    }

    public void set_precedence(int p, int new_prec)
    {
        _precedence_side = p;
        _precedence_num = new_prec;
    }

    private int _precedence_num;
    private int _precedence_side;
    protected static Hashtable _all = new Hashtable();
    protected static Hashtable _all_by_index = new Hashtable();
    protected static int next_index = 0;
    public static terminal EOF = new terminal("EOF");
    public static terminal error = new terminal("error");

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   non_terminal.java

package java_cup;

import java.util.Enumeration;
import java.util.Hashtable;

// Referenced classes of package java_cup:
//            symbol, terminal_set, internal_error, production, 
//            symbol_part

public class non_terminal extends symbol
{

    public non_terminal(String nm, String tp)
    {
        super(nm, tp);
        is_embedded_action = false;
        _productions = new Hashtable(11);
        _first_set = new terminal_set();
        Object conflict = _all.put(nm, this);
        if(conflict != null)
            (new internal_error((new StringBuilder("Duplicate non-terminal (")).append(nm).append(") created").toString())).crash();
        _index = next_index++;
        _all_by_index.put(new Integer(_index), this);
    }

    public non_terminal(String nm)
    {
        this(nm, null);
    }

    public static void clear()
    {
        _all.clear();
        _all_by_index.clear();
        next_index = 0;
        next_nt = 0;
    }

    public static Enumeration all()
    {
        return _all.elements();
    }

    public static non_terminal find(String with_name)
    {
        if(with_name == null)
            return null;
        else
            return (non_terminal)_all.get(with_name);
    }

    public static non_terminal find(int indx)
    {
        Integer the_indx = new Integer(indx);
        return (non_terminal)_all_by_index.get(the_indx);
    }

    public static int number()
    {
        return _all.size();
    }

    static non_terminal create_new(String prefix)
        throws internal_error
    {
        return create_new(prefix, null);
    }

    static non_terminal create_new()
        throws internal_error
    {
        return create_new(null);
    }

    static non_terminal create_new(String prefix, String type)
        throws internal_error
    {
        if(prefix == null)
            prefix = "NT$";
        return new non_terminal((new StringBuilder(String.valueOf(prefix))).append(next_nt++).toString(), type);
    }

    public static void compute_nullability()
        throws internal_error
    {
        boolean change = true;
        while(change) 
        {
            change = false;
            for(Enumeration e = all(); e.hasMoreElements();)
            {
                non_terminal nt = (non_terminal)e.nextElement();
                if(!nt.nullable() && nt.looks_nullable())
                {
                    nt._nullable = true;
                    change = true;
                }
            }

        }
        production prod;
        for(Enumeration e = production.all(); e.hasMoreElements(); prod.set_nullable(prod.check_nullable()))
            prod = (production)e.nextElement();

    }

    public static void compute_first_sets()
        throws internal_error
    {
        boolean change = true;
        while(change) 
        {
            change = false;
            for(Enumeration n = all(); n.hasMoreElements();)
            {
                non_terminal nt = (non_terminal)n.nextElement();
                for(Enumeration p = nt.productions(); p.hasMoreElements();)
                {
                    production prod = (production)p.nextElement();
                    terminal_set prod_first = prod.check_first_set();
                    if(!prod_first.is_subset_of(nt._first_set))
                    {
                        change = true;
                        nt._first_set.add(prod_first);
                    }
                }

            }

        }
    }

    public Enumeration productions()
    {
        return _productions.elements();
    }

    public int num_productions()
    {
        return _productions.size();
    }

    public void add_production(production prod)
        throws internal_error
    {
        if(prod == null || prod.lhs() == null || prod.lhs().the_symbol() != this)
        {
            throw new internal_error("Attempt to add invalid production to non terminal production table");
        } else
        {
            _productions.put(prod, prod);
            return;
        }
    }

    public boolean nullable()
    {
        return _nullable;
    }

    public terminal_set first_set()
    {
        return _first_set;
    }

    public boolean is_non_term()
    {
        return true;
    }

    protected boolean looks_nullable()
        throws internal_error
    {
        for(Enumeration e = productions(); e.hasMoreElements();)
            if(((production)e.nextElement()).check_nullable())
                return true;

        return false;
    }

    public String toString()
    {
        return (new StringBuilder(String.valueOf(super.toString()))).append("[").append(index()).append("]").append(nullable() ? "*" : "").toString();
    }

    protected static Hashtable _all = new Hashtable();
    protected static Hashtable _all_by_index = new Hashtable();
    protected static int next_index = 0;
    protected static int next_nt = 0;
    public static final non_terminal START_nt = new non_terminal("$START");
    public boolean is_embedded_action;
    protected Hashtable _productions;
    protected boolean _nullable;
    protected terminal_set _first_set;

}

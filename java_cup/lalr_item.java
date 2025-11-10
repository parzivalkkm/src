// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   lalr_item.java

package java_cup;

import java.util.Stack;

// Referenced classes of package java_cup:
//            lr_item_core, internal_error, terminal_set, production, 
//            production_part, symbol_part, symbol, terminal, 
//            non_terminal

public class lalr_item extends lr_item_core
{

    public lalr_item(production prod, int pos, terminal_set look)
        throws internal_error
    {
        super(prod, pos);
        _lookahead = look;
        _propagate_items = new Stack();
        needs_propagation = true;
    }

    public lalr_item(production prod, terminal_set look)
        throws internal_error
    {
        this(prod, 0, look);
    }

    public lalr_item(production prod)
        throws internal_error
    {
        this(prod, 0, new terminal_set());
    }

    public terminal_set lookahead()
    {
        return _lookahead;
    }

    public Stack propagate_items()
    {
        return _propagate_items;
    }

    public void add_propagate(lalr_item prop_to)
    {
        _propagate_items.push(prop_to);
        needs_propagation = true;
    }

    public void propagate_lookaheads(terminal_set incoming)
        throws internal_error
    {
        boolean change = false;
        if(!needs_propagation && (incoming == null || incoming.empty()))
            return;
        if(incoming != null)
            change = lookahead().add(incoming);
        if(change || needs_propagation)
        {
            needs_propagation = false;
            for(int i = 0; i < propagate_items().size(); i++)
                ((lalr_item)propagate_items().elementAt(i)).propagate_lookaheads(lookahead());

        }
    }

    public lalr_item shift()
        throws internal_error
    {
        if(dot_at_end())
        {
            throw new internal_error("Attempt to shift past end of an lalr_item");
        } else
        {
            lalr_item result = new lalr_item(the_production(), dot_pos() + 1, new terminal_set(lookahead()));
            add_propagate(result);
            return result;
        }
    }

    public terminal_set calc_lookahead(terminal_set lookahead_after)
        throws internal_error
    {
        if(dot_at_end())
            throw new internal_error("Attempt to calculate a lookahead set with a completed item");
        terminal_set result = new terminal_set();
        for(int pos = dot_pos() + 1; pos < the_production().rhs_length(); pos++)
        {
            production_part part = the_production().rhs(pos);
            if(!part.is_action())
            {
                symbol sym = ((symbol_part)part).the_symbol();
                if(!sym.is_non_term())
                {
                    result.add((terminal)sym);
                    return result;
                }
                result.add(((non_terminal)sym).first_set());
                if(!((non_terminal)sym).nullable())
                    return result;
            }
        }

        result.add(lookahead_after);
        return result;
    }

    public boolean lookahead_visible()
        throws internal_error
    {
        if(dot_at_end())
            return true;
        for(int pos = dot_pos() + 1; pos < the_production().rhs_length(); pos++)
        {
            production_part part = the_production().rhs(pos);
            if(!part.is_action())
            {
                symbol sym = ((symbol_part)part).the_symbol();
                if(!sym.is_non_term())
                    return false;
                if(!((non_terminal)sym).nullable())
                    return false;
            }
        }

        return true;
    }

    public boolean equals(lalr_item other)
    {
        if(other == null)
            return false;
        else
            return super.equals(other);
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof lalr_item))
            return false;
        else
            return equals((lalr_item)other);
    }

    public int hashCode()
    {
        return super.hashCode();
    }

    public String toString()
    {
        String result = "";
        result = (new StringBuilder(String.valueOf(result))).append("[").toString();
        result = (new StringBuilder(String.valueOf(result))).append(super.toString()).toString();
        result = (new StringBuilder(String.valueOf(result))).append(", ").toString();
        if(lookahead() != null)
        {
            result = (new StringBuilder(String.valueOf(result))).append("{").toString();
            for(int t = 0; t < terminal.number(); t++)
                if(lookahead().contains(t))
                    result = (new StringBuilder(String.valueOf(result))).append(terminal.find(t).name()).append(" ").toString();

            result = (new StringBuilder(String.valueOf(result))).append("}").toString();
        } else
        {
            result = (new StringBuilder(String.valueOf(result))).append("NULL LOOKAHEAD!!").toString();
        }
        result = (new StringBuilder(String.valueOf(result))).append("]").toString();
        return result;
    }

    protected terminal_set _lookahead;
    protected Stack _propagate_items;
    protected boolean needs_propagation;
}

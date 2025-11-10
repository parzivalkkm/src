// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   lr_item_core.java

package java_cup;


// Referenced classes of package java_cup:
//            internal_error, production, production_part, symbol_part, 
//            symbol, non_terminal

public class lr_item_core
{

    public lr_item_core(production prod, int pos)
        throws internal_error
    {
        _symbol_after_dot = null;
        symbol after_dot = null;
        if(prod == null)
            throw new internal_error("Attempt to create an lr_item_core with a null production");
        _the_production = prod;
        if(pos < 0 || pos > _the_production.rhs_length())
            throw new internal_error("Attempt to create an lr_item_core with a bad dot position");
        _dot_pos = pos;
        _core_hash_cache = 13 * _the_production.hashCode() + pos;
        if(_dot_pos < _the_production.rhs_length())
        {
            production_part part = _the_production.rhs(_dot_pos);
            if(!part.is_action())
                _symbol_after_dot = ((symbol_part)part).the_symbol();
        }
    }

    public lr_item_core(production prod)
        throws internal_error
    {
        this(prod, 0);
    }

    public production the_production()
    {
        return _the_production;
    }

    public int dot_pos()
    {
        return _dot_pos;
    }

    public boolean dot_at_end()
    {
        return _dot_pos >= _the_production.rhs_length();
    }

    public symbol symbol_after_dot()
    {
        return _symbol_after_dot;
    }

    public non_terminal dot_before_nt()
    {
        symbol sym = symbol_after_dot();
        if(sym != null && sym.is_non_term())
            return (non_terminal)sym;
        else
            return null;
    }

    public lr_item_core shift_core()
        throws internal_error
    {
        if(dot_at_end())
            throw new internal_error("Attempt to shift past end of an lr_item_core");
        else
            return new lr_item_core(_the_production, _dot_pos + 1);
    }

    public boolean core_equals(lr_item_core other)
    {
        return other != null && _the_production.equals(other._the_production) && _dot_pos == other._dot_pos;
    }

    public boolean equals(lr_item_core other)
    {
        return core_equals(other);
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof lr_item_core))
            return false;
        else
            return equals((lr_item_core)other);
    }

    public int core_hashCode()
    {
        return _core_hash_cache;
    }

    public int hashCode()
    {
        return _core_hash_cache;
    }

    protected int obj_hash()
    {
        return super.hashCode();
    }

    public String to_simple_string()
        throws internal_error
    {
        String result;
        if(_the_production.lhs() != null && _the_production.lhs().the_symbol() != null && _the_production.lhs().the_symbol().name() != null)
            result = _the_production.lhs().the_symbol().name();
        else
            result = "$$NULL$$";
        result = (new StringBuilder(String.valueOf(result))).append(" ::= ").toString();
        for(int i = 0; i < _the_production.rhs_length(); i++)
        {
            if(i == _dot_pos)
                result = (new StringBuilder(String.valueOf(result))).append("(*) ").toString();
            if(_the_production.rhs(i) == null)
            {
                result = (new StringBuilder(String.valueOf(result))).append("$$NULL$$ ").toString();
            } else
            {
                production_part part = _the_production.rhs(i);
                if(part == null)
                    result = (new StringBuilder(String.valueOf(result))).append("$$NULL$$ ").toString();
                else
                if(part.is_action())
                    result = (new StringBuilder(String.valueOf(result))).append("{ACTION} ").toString();
                else
                if(((symbol_part)part).the_symbol() != null && ((symbol_part)part).the_symbol().name() != null)
                    result = (new StringBuilder(String.valueOf(result))).append(((symbol_part)part).the_symbol().name()).append(" ").toString();
                else
                    result = (new StringBuilder(String.valueOf(result))).append("$$NULL$$ ").toString();
            }
        }

        if(_dot_pos == _the_production.rhs_length())
            result = (new StringBuilder(String.valueOf(result))).append("(*) ").toString();
        return result;
    }

    public String toString()
    {
        try
        {
            return to_simple_string();
        }
        catch(internal_error e)
        {
            e.crash();
        }
        return null;
    }

    protected production _the_production;
    protected int _dot_pos;
    protected int _core_hash_cache;
    protected symbol _symbol_after_dot;
}

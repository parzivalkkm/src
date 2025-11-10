// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   symbol_part.java

package java_cup;


// Referenced classes of package java_cup:
//            production_part, internal_error, symbol

public class symbol_part extends production_part
{

    public symbol_part(symbol sym, String lab)
        throws internal_error
    {
        super(lab);
        if(sym == null)
        {
            throw new internal_error("Attempt to construct a symbol_part with a null symbol");
        } else
        {
            _the_symbol = sym;
            return;
        }
    }

    public symbol_part(symbol sym)
        throws internal_error
    {
        this(sym, null);
    }

    public symbol the_symbol()
    {
        return _the_symbol;
    }

    public boolean is_action()
    {
        return false;
    }

    public boolean equals(symbol_part other)
    {
        return other != null && super.equals(other) && the_symbol().equals(other.the_symbol());
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof symbol_part))
            return false;
        else
            return equals((symbol_part)other);
    }

    public int hashCode()
    {
        return super.hashCode() ^ (the_symbol() != null ? the_symbol().hashCode() : 0);
    }

    public String toString()
    {
        if(the_symbol() != null)
            return (new StringBuilder(String.valueOf(super.toString()))).append(the_symbol()).toString();
        else
            return (new StringBuilder(String.valueOf(super.toString()))).append("$$MISSING-SYMBOL$$").toString();
    }

    protected symbol _the_symbol;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   lalr_transition.java

package java_cup;


// Referenced classes of package java_cup:
//            internal_error, symbol, lalr_state

public class lalr_transition
{

    public lalr_transition(symbol on_sym, lalr_state to_st, lalr_transition nxt)
        throws internal_error
    {
        if(on_sym == null)
            throw new internal_error("Attempt to create transition on null symbol");
        if(to_st == null)
        {
            throw new internal_error("Attempt to create transition to null state");
        } else
        {
            _on_symbol = on_sym;
            _to_state = to_st;
            _next = nxt;
            return;
        }
    }

    public lalr_transition(symbol on_sym, lalr_state to_st)
        throws internal_error
    {
        this(on_sym, to_st, null);
    }

    public symbol on_symbol()
    {
        return _on_symbol;
    }

    public lalr_state to_state()
    {
        return _to_state;
    }

    public lalr_transition next()
    {
        return _next;
    }

    public String toString()
    {
        String result = (new StringBuilder("transition on ")).append(on_symbol().name()).append(" to state [").toString();
        result = (new StringBuilder(String.valueOf(result))).append(_to_state.index()).toString();
        result = (new StringBuilder(String.valueOf(result))).append("]").toString();
        return result;
    }

    protected symbol _on_symbol;
    protected lalr_state _to_state;
    protected lalr_transition _next;
}

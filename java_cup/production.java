// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   production.java

package java_cup;

import java.util.Enumeration;
import java.util.Hashtable;

// Referenced classes of package java_cup:
//            internal_error, terminal_set, production_part, non_terminal, 
//            symbol_part, symbol, terminal, action_part, 
//            emit, action_production

public class production
{

    public production(non_terminal lhs_sym, production_part rhs_parts[], int rhs_l, String action_str)
        throws internal_error
    {
        _rhs_prec = -1;
        _rhs_assoc = -1;
        _num_reductions = 0;
        _nullable_known = false;
        _nullable = false;
        _first_set = new terminal_set();
        int rightlen = rhs_l;
        if(rhs_l >= 0)
            _rhs_length = rhs_l;
        else
        if(rhs_parts != null)
            _rhs_length = rhs_parts.length;
        else
            _rhs_length = 0;
        if(lhs_sym == null)
            throw new internal_error("Attempt to construct a production with a null LHS");
        if(rhs_l > 0)
            if(rhs_parts[rhs_l - 1].is_action())
                rightlen = rhs_l - 1;
            else
                rightlen = rhs_l;
        String declare_str = declare_labels(rhs_parts, rightlen, action_str);
        if(action_str == null)
            action_str = declare_str;
        else
            action_str = (new StringBuilder(String.valueOf(declare_str))).append(action_str).toString();
        lhs_sym.note_use();
        _lhs = new symbol_part(lhs_sym);
        _rhs_length = merge_adjacent_actions(rhs_parts, _rhs_length);
        action_part tail_action = strip_trailing_action(rhs_parts, _rhs_length);
        if(tail_action != null)
            _rhs_length--;
        _rhs = new production_part[_rhs_length];
        for(int i = 0; i < _rhs_length; i++)
        {
            _rhs[i] = rhs_parts[i];
            if(!_rhs[i].is_action())
            {
                ((symbol_part)_rhs[i]).the_symbol().note_use();
                if(((symbol_part)_rhs[i]).the_symbol() instanceof terminal)
                {
                    _rhs_prec = ((terminal)((symbol_part)_rhs[i]).the_symbol()).precedence_num();
                    _rhs_assoc = ((terminal)((symbol_part)_rhs[i]).the_symbol()).precedence_side();
                }
            }
        }

        if(action_str == null)
            action_str = "";
        if(tail_action != null && tail_action.code_string() != null)
            action_str = (new StringBuilder(String.valueOf(action_str))).append("\t\t").append(tail_action.code_string()).toString();
        _action = new action_part(action_str);
        remove_embedded_actions();
        _index = next_index++;
        _all.put(new Integer(_index), this);
        lhs_sym.add_production(this);
    }

    public production(non_terminal lhs_sym, production_part rhs_parts[], int rhs_l)
        throws internal_error
    {
        this(lhs_sym, rhs_parts, rhs_l, null);
    }

    public production(non_terminal lhs_sym, production_part rhs_parts[], int rhs_l, String action_str, int prec_num, int prec_side)
        throws internal_error
    {
        this(lhs_sym, rhs_parts, rhs_l, action_str);
        set_precedence_num(prec_num);
        set_precedence_side(prec_side);
    }

    public production(non_terminal lhs_sym, production_part rhs_parts[], int rhs_l, int prec_num, int prec_side)
        throws internal_error
    {
        this(lhs_sym, rhs_parts, rhs_l, null);
        set_precedence_num(prec_num);
        set_precedence_side(prec_side);
    }

    public static Enumeration all()
    {
        return _all.elements();
    }

    public static production find(int indx)
    {
        return (production)_all.get(new Integer(indx));
    }

    public static void clear()
    {
        _all.clear();
        next_index = 0;
    }

    public static int number()
    {
        return _all.size();
    }

    public symbol_part lhs()
    {
        return _lhs;
    }

    public int precedence_num()
    {
        return _rhs_prec;
    }

    public int precedence_side()
    {
        return _rhs_assoc;
    }

    public void set_precedence_num(int prec_num)
    {
        _rhs_prec = prec_num;
    }

    public void set_precedence_side(int prec_side)
    {
        _rhs_assoc = prec_side;
    }

    public production_part rhs(int indx)
        throws internal_error
    {
        if(indx >= 0 && indx < _rhs_length)
            return _rhs[indx];
        else
            throw new internal_error("Index out of range for right hand side of production");
    }

    public int rhs_length()
    {
        return _rhs_length;
    }

    public action_part action()
    {
        return _action;
    }

    public int index()
    {
        return _index;
    }

    public int num_reductions()
    {
        return _num_reductions;
    }

    public void note_reduction_use()
    {
        _num_reductions++;
    }

    public boolean nullable_known()
    {
        return _nullable_known;
    }

    public boolean nullable()
    {
        return _nullable;
    }

    public terminal_set first_set()
    {
        return _first_set;
    }

    protected static boolean is_id_start(char c)
    {
        return c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c == '_';
    }

    protected static boolean is_id_char(char c)
    {
        return is_id_start(c) || c >= '0' && c <= '9';
    }

    protected String make_declaration(String labelname, String stack_type, int offset)
    {
        String ret;
        if(emit.lr_values())
        {
            if(!emit.locations())
                ret = (new StringBuilder("\t\tint ")).append(labelname).append("left = ((java_cup.runtime.Symbol)").append(emit.pre("stack")).append(offset != 0 ? (new StringBuilder(".elementAt(")).append(emit.pre("top")).append("-").append(offset).append(")").toString() : ".peek()").append(").left;\n").append("\t\tint ").append(labelname).append("right = ((java_cup.runtime.Symbol)").append(emit.pre("stack")).append(offset != 0 ? (new StringBuilder(".elementAt(")).append(emit.pre("top")).append("-").append(offset).append(")").toString() : ".peek()").append(").right;\n").toString();
            else
                ret = (new StringBuilder("\t\tLocation ")).append(labelname).append("xleft = ((java_cup.runtime.ComplexSymbolFactory.ComplexSymbol)").append(emit.pre("stack")).append(offset != 0 ? (new StringBuilder(".elementAt(")).append(emit.pre("top")).append("-").append(offset).append(")").toString() : ".peek()").append(").xleft;\n").append("\t\tLocation ").append(labelname).append("xright = ((java_cup.runtime.ComplexSymbolFactory.ComplexSymbol)").append(emit.pre("stack")).append(offset != 0 ? (new StringBuilder(".elementAt(")).append(emit.pre("top")).append("-").append(offset).append(")").toString() : ".peek()").append(").xright;\n").toString();
        } else
        {
            ret = "";
        }
        return (new StringBuilder(String.valueOf(ret))).append("\t\t").append(stack_type).append(" ").append(labelname).append(" = (").append(stack_type).append(")((").append("java_cup.runtime.Symbol) ").append(emit.pre("stack")).append(offset != 0 ? (new StringBuilder(".elementAt(")).append(emit.pre("top")).append("-").append(offset).append(")").toString() : ".peek()").append(").value;\n").toString();
    }

    protected String declare_labels(production_part rhs[], int rhs_len, String final_action)
    {
        String declaration = "";
        for(int pos = 0; pos < rhs_len; pos++)
            if(!rhs[pos].is_action())
            {
                symbol_part part = (symbol_part)rhs[pos];
                String label;
                if((label = part.label()) != null || emit._xmlactions)
                {
                    if(label == null)
                        label = (new StringBuilder(String.valueOf(part.the_symbol().name()))).append(pos).toString();
                    declaration = (new StringBuilder(String.valueOf(declaration))).append(make_declaration(label, part.the_symbol().stack_type(), rhs_len - pos - 1)).toString();
                }
            }

        return declaration;
    }

    protected int merge_adjacent_actions(production_part rhs_parts[], int len)
    {
        if(rhs_parts == null || len == 0)
            return 0;
        int merge_cnt = 0;
        int to_loc = -1;
        for(int from_loc = 0; from_loc < len; from_loc++)
        {
            if((to_loc < 0 || !rhs_parts[to_loc].is_action() || !rhs_parts[from_loc].is_action()) && ++to_loc != from_loc)
                rhs_parts[to_loc] = null;
            if(to_loc != from_loc)
                if(rhs_parts[to_loc] != null && rhs_parts[to_loc].is_action() && rhs_parts[from_loc].is_action())
                {
                    rhs_parts[to_loc] = new action_part((new StringBuilder(String.valueOf(((action_part)rhs_parts[to_loc]).code_string()))).append(((action_part)rhs_parts[from_loc]).code_string()).toString());
                    merge_cnt++;
                } else
                {
                    rhs_parts[to_loc] = rhs_parts[from_loc];
                }
        }

        return len - merge_cnt;
    }

    protected action_part strip_trailing_action(production_part rhs_parts[], int len)
    {
        if(rhs_parts == null || len == 0)
            return null;
        if(rhs_parts[len - 1].is_action())
        {
            action_part result = (action_part)rhs_parts[len - 1];
            rhs_parts[len - 1] = null;
            return result;
        } else
        {
            return null;
        }
    }

    protected void remove_embedded_actions()
        throws internal_error
    {
        int lastLocation = -1;
        for(int act_loc = 0; act_loc < rhs_length(); act_loc++)
            if(rhs(act_loc).is_action())
            {
                String declare_str = declare_labels(_rhs, act_loc, "");
                non_terminal new_nt = non_terminal.create_new(null, lhs().the_symbol().stack_type());
                new_nt.is_embedded_action = true;
                production new_prod = new action_production(this, new_nt, null, 0, (new StringBuilder(String.valueOf(declare_str))).append(((action_part)rhs(act_loc)).code_string()).toString(), lastLocation != -1 ? act_loc - lastLocation : -1);
                _rhs[act_loc] = new symbol_part(new_nt);
                lastLocation = act_loc;
            }

    }

    public boolean check_nullable()
        throws internal_error
    {
        if(nullable_known())
            return nullable();
        if(rhs_length() == 0)
            return set_nullable(true);
        for(int pos = 0; pos < rhs_length(); pos++)
        {
            production_part part = rhs(pos);
            if(!part.is_action())
            {
                symbol sym = ((symbol_part)part).the_symbol();
                if(!sym.is_non_term())
                    return set_nullable(false);
                if(!((non_terminal)sym).nullable())
                    return false;
            }
        }

        return set_nullable(true);
    }

    boolean set_nullable(boolean v)
    {
        _nullable_known = true;
        _nullable = v;
        return v;
    }

    public terminal_set check_first_set()
        throws internal_error
    {
        for(int part = 0; part < rhs_length(); part++)
        {
            if(rhs(part).is_action())
                continue;
            symbol sym = ((symbol_part)rhs(part)).the_symbol();
            if(sym.is_non_term())
            {
                _first_set.add(((non_terminal)sym).first_set());
                if(!((non_terminal)sym).nullable())
                    break;
                continue;
            }
            _first_set.add((terminal)sym);
            break;
        }

        return first_set();
    }

    public boolean equals(production other)
    {
        if(other == null)
            return false;
        return other._index == _index;
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof production))
            return false;
        else
            return equals((production)other);
    }

    public int hashCode()
    {
        return _index * 13;
    }

    public String toString()
    {
        String result;
        try
        {
            result = (new StringBuilder("production [")).append(index()).append("]: ").toString();
            result = (new StringBuilder(String.valueOf(result))).append(lhs() == null ? "$$NULL-LHS$$" : lhs().toString()).toString();
            result = (new StringBuilder(String.valueOf(result))).append(" :: = ").toString();
            for(int i = 0; i < rhs_length(); i++)
                result = (new StringBuilder(String.valueOf(result))).append(rhs(i)).append(" ").toString();

            result = (new StringBuilder(String.valueOf(result))).append(";").toString();
            if(action() != null && action().code_string() != null)
                result = (new StringBuilder(String.valueOf(result))).append(" {").append(action().code_string()).append("}").toString();
            if(nullable_known())
                if(nullable())
                    result = (new StringBuilder(String.valueOf(result))).append("[NULLABLE]").toString();
                else
                    result = (new StringBuilder(String.valueOf(result))).append("[NOT NULLABLE]").toString();
        }
        catch(internal_error e)
        {
            e.crash();
            result = null;
        }
        return result;
    }

    public String to_simple_string()
        throws internal_error
    {
        String result = lhs() == null ? "NULL_LHS" : lhs().the_symbol().name();
        result = (new StringBuilder(String.valueOf(result))).append(" ::= ").toString();
        for(int i = 0; i < rhs_length(); i++)
            if(!rhs(i).is_action())
                result = (new StringBuilder(String.valueOf(result))).append(((symbol_part)rhs(i)).the_symbol().name()).append(" ").toString();

        return result;
    }

    protected static Hashtable _all = new Hashtable();
    protected static int next_index;
    protected symbol_part _lhs;
    protected int _rhs_prec;
    protected int _rhs_assoc;
    protected production_part _rhs[];
    protected int _rhs_length;
    protected action_part _action;
    protected int _index;
    protected int _num_reductions;
    protected boolean _nullable_known;
    protected boolean _nullable;
    protected terminal_set _first_set;

}

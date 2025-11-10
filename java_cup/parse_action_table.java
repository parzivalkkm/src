// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   parse_action_table.java

package java_cup;

import java.util.Enumeration;

// Referenced classes of package java_cup:
//            lalr_state, parse_action_row, internal_error, parse_action, 
//            reduce_action, production, emit, ErrorManager

public class parse_action_table
{

    public parse_action_table()
    {
        _num_states = lalr_state.number();
        under_state = new parse_action_row[_num_states];
        for(int i = 0; i < _num_states; i++)
            under_state[i] = new parse_action_row();

    }

    public int num_states()
    {
        return _num_states;
    }

    public void check_reductions()
        throws internal_error
    {
        for(int row = 0; row < num_states(); row++)
        {
            for(int col = 0; col < parse_action_row.size(); col++)
            {
                parse_action act = under_state[row].under_term[col];
                if(act != null && act.kind() == 2)
                    ((reduce_action)act).reduce_with().note_reduction_use();
            }

        }

        for(Enumeration p = production.all(); p.hasMoreElements();)
        {
            production prod = (production)p.nextElement();
            if(prod.num_reductions() == 0 && !emit.nowarn)
                ErrorManager.getManager().emit_warning((new StringBuilder("*** Production \"")).append(prod.to_simple_string()).append("\" never reduced").toString());
        }

    }

    public String toString()
    {
        String result = "-------- ACTION_TABLE --------\n";
        for(int row = 0; row < num_states(); row++)
        {
            result = (new StringBuilder(String.valueOf(result))).append("From state #").append(row).append("\n").toString();
            int cnt = 0;
            for(int col = 0; col < parse_action_row.size(); col++)
                if(under_state[row].under_term[col].kind() != 0)
                {
                    result = (new StringBuilder(String.valueOf(result))).append(" [term ").append(col).append(":").append(under_state[row].under_term[col]).append("]").toString();
                    if(++cnt == 2)
                    {
                        result = (new StringBuilder(String.valueOf(result))).append("\n").toString();
                        cnt = 0;
                    }
                }

            if(cnt != 0)
                result = (new StringBuilder(String.valueOf(result))).append("\n").toString();
        }

        result = (new StringBuilder(String.valueOf(result))).append("------------------------------").toString();
        return result;
    }

    protected int _num_states;
    public parse_action_row under_state[];
}

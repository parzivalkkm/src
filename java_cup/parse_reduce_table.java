// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   parse_reduce_table.java

package java_cup;


// Referenced classes of package java_cup:
//            lalr_state, parse_reduce_row

public class parse_reduce_table
{

    public parse_reduce_table()
    {
        _num_states = lalr_state.number();
        under_state = new parse_reduce_row[_num_states];
        for(int i = 0; i < _num_states; i++)
            under_state[i] = new parse_reduce_row();

    }

    public int num_states()
    {
        return _num_states;
    }

    public String toString()
    {
        String result = "-------- REDUCE_TABLE --------\n";
        for(int row = 0; row < num_states(); row++)
        {
            result = (new StringBuilder(String.valueOf(result))).append("From state #").append(row).append("\n").toString();
            int cnt = 0;
            for(int col = 0; col < parse_reduce_row.size(); col++)
            {
                lalr_state goto_st = under_state[row].under_non_term[col];
                if(goto_st != null)
                {
                    result = (new StringBuilder(String.valueOf(result))).append(" [non term ").append(col).append("->").toString();
                    result = (new StringBuilder(String.valueOf(result))).append("state ").append(goto_st.index()).append("]").toString();
                    if(++cnt == 3)
                    {
                        result = (new StringBuilder(String.valueOf(result))).append("\n").toString();
                        cnt = 0;
                    }
                }
            }

            if(cnt != 0)
                result = (new StringBuilder(String.valueOf(result))).append("\n").toString();
        }

        result = (new StringBuilder(String.valueOf(result))).append("-----------------------------").toString();
        return result;
    }

    protected int _num_states;
    public parse_reduce_row under_state[];
}

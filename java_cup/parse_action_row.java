// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   parse_action_row.java

package java_cup;


// Referenced classes of package java_cup:
//            terminal, parse_action, production, reduce_action

public class parse_action_row
{

    public parse_action_row()
    {
        if(_size <= 0)
            _size = terminal.number();
        under_term = new parse_action[size()];
        for(int i = 0; i < _size; i++)
            under_term[i] = new parse_action();

    }

    public static int size()
    {
        return _size;
    }

    public static void clear()
    {
        _size = 0;
        reduction_count = null;
    }

    public void compute_default()
    {
        if(reduction_count == null)
            reduction_count = new int[production.number()];
        for(int i = 0; i < production.number(); i++)
            reduction_count[i] = 0;

        int max_prod = -1;
        int max_red = 0;
        for(int i = 0; i < size(); i++)
            if(under_term[i].kind() == 2)
            {
                int prod = ((reduce_action)under_term[i]).reduce_with().index();
                reduction_count[prod]++;
                if(reduction_count[prod] > max_red)
                {
                    max_red = reduction_count[prod];
                    max_prod = prod;
                }
            }

        default_reduce = max_prod;
    }

    protected static int _size = 0;
    protected static int reduction_count[] = null;
    public parse_action under_term[];
    public int default_reduce;

}

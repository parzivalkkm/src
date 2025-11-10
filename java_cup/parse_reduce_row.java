// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   parse_reduce_row.java

package java_cup;


// Referenced classes of package java_cup:
//            non_terminal, lalr_state

public class parse_reduce_row
{

    public parse_reduce_row()
    {
        if(_size <= 0)
            _size = non_terminal.number();
        under_non_term = new lalr_state[size()];
    }

    public static int size()
    {
        return _size;
    }

    public static void clear()
    {
        _size = 0;
    }

    protected static int _size = 0;
    public lalr_state under_non_term[];

}

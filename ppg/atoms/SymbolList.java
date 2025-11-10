// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SymbolList.java

package ppg.atoms;

import java.util.Vector;

public class SymbolList
{

    public SymbolList(int which, String type, Vector syms)
    {
        variety = which;
        this.type = type;
        symbols = syms;
    }

    public boolean dropSymbol(String gs)
    {
        for(int i = 0; i < symbols.size(); i++)
            if(gs.equals(symbols.elementAt(i)))
            {
                symbols.removeElementAt(i);
                return true;
            }

        return false;
    }

    public Object clone()
    {
        String newType = type != null ? type.toString() : null;
        Vector newSyms = new Vector();
        for(int i = 0; i < symbols.size(); i++)
            newSyms.addElement(((String)symbols.elementAt(i)).toString());

        return new SymbolList(variety, newType, newSyms);
    }

    public String toString()
    {
        String result = "";
        if(symbols.size() > 0)
        {
            switch(variety)
            {
            case 0: // '\0'
                result = "terminal ";
                break;

            case 1: // '\001'
                result = "non terminal ";
                break;
            }
            if(type != null)
                result = result + type + " ";
            int size = symbols.size();
            for(int i = 0; i < size; i++)
            {
                result = result + (String)symbols.elementAt(i);
                if(i < size - 1)
                    result = result + ", ";
            }

            result = result + ";";
        }
        return result;
    }

    public static final int TERMINAL = 0;
    public static final int NONTERMINAL = 1;
    private int variety;
    private String type;
    private Vector symbols;
}

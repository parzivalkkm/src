// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Precedence.java

package ppg.atoms;

import java.util.Vector;

// Referenced classes of package ppg.atoms:
//            GrammarSymbol

public class Precedence
{

    public Precedence(int type, Vector syms)
    {
        this.type = type;
        symbols = syms;
    }

    public Object clone()
    {
        Vector newSyms = new Vector();
        for(int i = 0; i < symbols.size(); i++)
            newSyms.addElement(((GrammarSymbol)symbols.elementAt(i)).clone());

        return new Precedence(type, newSyms);
    }

    public String toString()
    {
        String result = "precedence ";
        switch(type)
        {
        case 0: // '\0'
            result = result + "left ";
            break;

        case 1: // '\001'
            result = result + "right ";
            break;

        case 2: // '\002'
            result = result + "nonassoc ";
            break;
        }
        for(int i = 0; i < symbols.size(); i++)
        {
            result = result + symbols.elementAt(i);
            if(i < symbols.size() - 1)
                result = result + ", ";
        }

        return result + ";";
    }

    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int NONASSOC = 2;
    private int type;
    private Vector symbols;
}

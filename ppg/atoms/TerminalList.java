// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TerminalList.java

package ppg.atoms;

import java.util.Vector;

public class TerminalList
{

    public TerminalList(String type, Vector syms)
    {
        this.type = type;
        symbols = syms;
    }

    public String toString()
    {
        String result = "TERMINAL ";
        if(type != null)
            result = result + type;
        for(int i = 0; i < symbols.size(); i++)
        {
            result = result + (String)symbols.elementAt(i);
            if(i < symbols.size() - 1)
                result = result + ", ";
        }

        return result + ";";
    }

    private String type;
    private Vector symbols;
}

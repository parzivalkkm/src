// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Nonterminal.java

package ppg.atoms;


// Referenced classes of package ppg.atoms:
//            GrammarSymbol

public class Nonterminal extends GrammarSymbol
{

    public Nonterminal(String name, String label)
    {
        this.name = name;
        this.label = label;
    }

    public Nonterminal(String name)
    {
        this.name = name;
        label = null;
    }

    public Object clone()
    {
        return new Nonterminal(name, label);
    }

    public boolean equals(Object o)
    {
        if(o instanceof Nonterminal)
            return name.equals(((Nonterminal)o).getName());
        if(o instanceof String)
            return name.equals(o);
        else
            return false;
    }
}

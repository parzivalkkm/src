// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Terminal.java

package ppg.atoms;


// Referenced classes of package ppg.atoms:
//            GrammarSymbol

public class Terminal extends GrammarSymbol
{

    public Terminal(String name, String label)
    {
        this.name = name;
        this.label = label;
    }

    public Terminal(String name)
    {
        this.name = name;
        label = null;
    }

    public Object clone()
    {
        return new Terminal(name, label);
    }

    public boolean equals(Object o)
    {
        if(o instanceof Terminal)
            return name.equals(((Terminal)o).getName());
        if(o instanceof String)
            return name.equals(o);
        else
            return false;
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DropCmd.java

package ppg.cmds;

import java.util.Vector;
import ppg.atoms.Production;
import ppg.util.CodeWriter;

// Referenced classes of package ppg.cmds:
//            Command

public class DropCmd
    implements Command
{

    public DropCmd(Vector symbols)
    {
        sym = symbols;
        prod = null;
    }

    public DropCmd(Production productions)
    {
        prod = productions;
        sym = null;
    }

    public boolean isProdDrop()
    {
        return prod != null;
    }

    public boolean isSymbolDrop()
    {
        return sym != null;
    }

    public Production getProduction()
    {
        return prod;
    }

    public Vector getSymbols()
    {
        return sym;
    }

    public void unparse(CodeWriter cw)
    {
        cw.write("DropCmd");
        cw.allowBreak(0);
        if(prod != null)
        {
            prod.unparse(cw);
        } else
        {
            for(int i = 0; i < sym.size(); i++)
                cw.write((String)sym.elementAt(i));

        }
    }

    private Production prod;
    private Vector sym;
}

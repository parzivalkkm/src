// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OverrideCmd.java

package ppg.cmds;

import ppg.atoms.Nonterminal;
import ppg.atoms.Production;
import ppg.util.CodeWriter;

// Referenced classes of package ppg.cmds:
//            Command

public class OverrideCmd
    implements Command
{

    public OverrideCmd(Production p)
    {
        prod = p;
    }

    public Nonterminal getLHS()
    {
        return prod.getLHS();
    }

    public Production getProduction()
    {
        return prod;
    }

    public void unparse(CodeWriter cw)
    {
        cw.write("OverrideCmd");
        cw.allowBreak(0);
        prod.unparse(cw);
    }

    private Production prod;
}

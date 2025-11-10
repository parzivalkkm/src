// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransferCmd.java

package ppg.cmds;

import java.util.Vector;
import ppg.atoms.Nonterminal;
import ppg.atoms.Production;
import ppg.util.CodeWriter;

// Referenced classes of package ppg.cmds:
//            Command

public class TransferCmd
    implements Command
{

    public TransferCmd(String nt, Vector tlist)
    {
        nonterminal = new Nonterminal(nt);
        transferList = tlist;
    }

    public Nonterminal getSource()
    {
        return nonterminal;
    }

    public Vector getTransferList()
    {
        return transferList;
    }

    public void unparse(CodeWriter cw)
    {
        cw.write("TransferCmd");
        cw.allowBreak(2);
        cw.write(nonterminal + " to ");
        for(int i = 0; i < transferList.size(); i++)
        {
            Production prod = (Production)transferList.elementAt(i);
            prod.unparse(cw);
        }

    }

    private Nonterminal nonterminal;
    private Vector transferList;
}

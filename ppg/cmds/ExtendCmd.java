// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtendCmd.java

package ppg.cmds;

import ppg.atoms.Production;
import ppg.util.CodeWriter;

// Referenced classes of package ppg.cmds:
//            Command

public class ExtendCmd
    implements Command
{

    public ExtendCmd(Production p)
    {
        prod = p;
    }

    public Production getProduction()
    {
        return prod;
    }

    public void unparse(CodeWriter cw)
    {
        cw.write("ExtendCmd");
        cw.allowBreak(2);
        prod.unparse(cw);
    }

    private Production prod;
}

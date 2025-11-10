// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrecedenceModifier.java

package ppg.atoms;

import ppg.util.CodeWriter;
import ppg.util.Equatable;

// Referenced classes of package ppg.atoms:
//            GrammarPart

public class PrecedenceModifier extends GrammarPart
    implements Equatable
{

    public String getTerminalName()
    {
        return terminalName;
    }

    public PrecedenceModifier(String terminalName)
    {
        this.terminalName = terminalName;
    }

    public Object clone()
    {
        return new PrecedenceModifier(getTerminalName());
    }

    public void unparse(CodeWriter cw)
    {
        cw.begin(0);
        cw.write("%prec ");
        cw.write(getTerminalName());
        cw.end();
    }

    public String toString()
    {
        return "%prec " + getTerminalName();
    }

    protected String terminalName;
}

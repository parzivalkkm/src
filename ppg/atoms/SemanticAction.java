// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SemanticAction.java

package ppg.atoms;

import ppg.util.CodeWriter;

// Referenced classes of package ppg.atoms:
//            GrammarPart

public class SemanticAction extends GrammarPart
{

    public SemanticAction(String actionCode)
    {
        action = actionCode;
    }

    public Object clone()
    {
        return new SemanticAction(action.toString());
    }

    public void unparse(CodeWriter cw)
    {
        cw.begin(0);
        cw.write("{:");
        cw.allowBreak(-1);
        cw.write(action);
        cw.allowBreak(0);
        cw.write(":}");
        cw.end();
    }

    public String toString()
    {
        return "{:" + action + ":}\n";
    }

    private String action;
}

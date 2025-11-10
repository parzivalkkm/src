// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TTableswitch.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TTableswitch extends Token
{

    public TTableswitch()
    {
        super.setText("tableswitch");
    }

    public TTableswitch(int line, int pos)
    {
        super.setText("tableswitch");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TTableswitch(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTTableswitch(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TTableswitch text.");
    }
}

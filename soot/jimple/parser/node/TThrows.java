// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TThrows.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TThrows extends Token
{

    public TThrows()
    {
        super.setText("throws");
    }

    public TThrows(int line, int pos)
    {
        super.setText("throws");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TThrows(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTThrows(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TThrows text.");
    }
}

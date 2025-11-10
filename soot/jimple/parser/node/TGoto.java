// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TGoto.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TGoto extends Token
{

    public TGoto()
    {
        super.setText("goto");
    }

    public TGoto(int line, int pos)
    {
        super.setText("goto");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TGoto(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTGoto(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TGoto text.");
    }
}

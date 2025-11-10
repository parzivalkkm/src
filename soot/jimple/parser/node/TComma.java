// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TComma.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TComma extends Token
{

    public TComma()
    {
        super.setText(",");
    }

    public TComma(int line, int pos)
    {
        super.setText(",");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TComma(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTComma(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TComma text.");
    }
}

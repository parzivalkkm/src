// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFrom.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TFrom extends Token
{

    public TFrom()
    {
        super.setText("from");
    }

    public TFrom(int line, int pos)
    {
        super.setText("from");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TFrom(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTFrom(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TFrom text.");
    }
}
